package com.opentv.app.player

import android.content.Context
import android.media.audiofx.LoudnessEnhancer
import android.os.Handler
import android.os.Looper
import androidx.annotation.OptIn
import androidx.media3.common.AudioAttributes
import androidx.media3.common.C
import androidx.media3.common.MediaItem
import androidx.media3.common.PlaybackException
import androidx.media3.common.PlaybackParameters
import androidx.media3.common.Player
import androidx.media3.common.VideoSize
import androidx.media3.common.util.UnstableApi
import androidx.media3.datasource.DefaultHttpDataSource
import androidx.media3.exoplayer.DefaultLoadControl
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.exoplayer.source.DefaultMediaSourceFactory
import com.opentv.app.data.TvDiagnostics
import com.opentv.app.model.PlayerUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/**
 * Reusable Warm Media3 ExoPlayer Controller:
 * - Strictly valid TV buffer invariants (minBufferMs=6000 >= rebuffer=2500 >= playback=1000)
 * - HTTP/HTTPS cross-protocol redirects + 8s/12s fast TV timeouts
 * - Gentle cross-channel loudness balance (safe fallback on older Android 9 TV HALs)
 * - 9-second live CDN stall watchdog to auto-failover dead IPTV nodes
 */
@OptIn(UnstableApi::class)
class TvPlayerController(
    context: Context,
    private val onStreamFatalError: (String) -> Unit,
    private val onPlaybackEnded: () -> Unit
) {
    private val mainHandler = Handler(Looper.getMainLooper())
    private val _state = MutableStateFlow(PlayerUiState())
    val state: StateFlow<PlayerUiState> = _state.asStateFlow()

    private var loudnessEnhancer: LoudnessEnhancer? = null
    private var loudnessEnabled: Boolean = true
    private var currentIsLive: Boolean = true

    val exoPlayer: ExoPlayer

    private val stallWatchdog = Runnable {
        if (currentIsLive && _state.value.isBuffering && _state.value.errorMessage == null) {
            TvDiagnostics.log("CDN", "Live stream stalled > 9s, triggering fast-fail route switch")
            _state.update { it.copy(isBuffering = false, errorMessage = "当前线路连接超时") }
            onStreamFatalError("当前线路连接超时")
        }
    }

    private val progressTicker = object : Runnable {
        override fun run() {
            val dur = exoPlayer.duration
            val safeDur = if (dur > 0L && dur != C.TIME_UNSET) dur else 0L
            _state.update {
                it.copy(
                    currentPositionMs = exoPlayer.currentPosition.coerceAtLeast(0L),
                    durationMs = safeDur,
                    bufferedPositionMs = exoPlayer.bufferedPosition.coerceAtLeast(0L)
                )
            }
            mainHandler.postDelayed(this, 350L)
        }
    }

    init {
        val loadControl = DefaultLoadControl.Builder()
            .setBufferDurationsMs(6000, 25000, 1000, 2500)
            .setPrioritizeTimeOverSizeThresholds(true)
            .build()

        val httpFactory = DefaultHttpDataSource.Factory()
            .setAllowCrossProtocolRedirects(true)
            .setConnectTimeoutMs(8000)
            .setReadTimeoutMs(12000)
            .setUserAgent("Mozilla/5.0 (Linux; Android TV) AppleWebKit/537.36 Chrome/126.0.0.0 Safari/537.36")

        val audioAttributes = AudioAttributes.Builder()
            .setUsage(C.USAGE_MEDIA)
            .setContentType(C.AUDIO_CONTENT_TYPE_MOVIE)
            .build()

        exoPlayer = ExoPlayer.Builder(context.applicationContext)
            .setLoadControl(loadControl)
            .setMediaSourceFactory(
                DefaultMediaSourceFactory(context.applicationContext)
                    .setDataSourceFactory(httpFactory)
            )
            .setAudioAttributes(audioAttributes, true)
            .setHandleAudioBecomingNoisy(true)
            .build()

        exoPlayer.addListener(object : Player.Listener {
            override fun onPlaybackStateChanged(playbackState: Int) {
                when (playbackState) {
                    Player.STATE_BUFFERING -> {
                        _state.update { it.copy(isBuffering = true, errorMessage = null) }
                        if (currentIsLive) {
                            mainHandler.removeCallbacks(stallWatchdog)
                            mainHandler.postDelayed(stallWatchdog, 9000L)
                        }
                    }
                    Player.STATE_READY -> {
                        mainHandler.removeCallbacks(stallWatchdog)
                        _state.update {
                            it.copy(
                                isBuffering = false,
                                isPlaying = exoPlayer.playWhenReady,
                                errorMessage = null
                            )
                        }
                    }
                    Player.STATE_ENDED -> {
                        mainHandler.removeCallbacks(stallWatchdog)
                        _state.update { it.copy(isBuffering = false, isPlaying = false) }
                        onPlaybackEnded()
                    }
                    Player.STATE_IDLE -> Unit
                }
            }

            override fun onIsPlayingChanged(isPlaying: Boolean) {
                if (isPlaying) {
                    mainHandler.removeCallbacks(stallWatchdog)
                }
                _state.update { it.copy(isPlaying = isPlaying) }
            }

            override fun onVideoSizeChanged(videoSize: VideoSize) {
                if (videoSize.width > 0 && videoSize.height > 0) {
                    TvDiagnostics.log("VIDEO", "Hardware decoded ${videoSize.width}x${videoSize.height}")
                    _state.update {
                        it.copy(videoWidth = videoSize.width, videoHeight = videoSize.height)
                    }
                }
            }

            override fun onAudioSessionIdChanged(audioSessionId: Int) {
                attachLoudness(audioSessionId)
            }

            override fun onPlayerError(error: PlaybackException) {
                mainHandler.removeCallbacks(stallWatchdog)
                val reason = error.errorCodeName ?: "视频流加载失败"
                TvDiagnostics.log("EXO_ERR", "$reason: ${error.cause?.message ?: error.message ?: ""}")
                _state.update {
                    it.copy(isBuffering = false, isPlaying = false, errorMessage = reason)
                }
                onStreamFatalError(reason)
            }
        })
    }

    fun play(
        url: String,
        isLive: Boolean,
        highestQuality: Boolean = true,
        playbackRate: Float = 1.0f,
        startPositionMs: Long = 0L
    ) {
        currentIsLive = isLive
        TvDiagnostics.log("PLAY", "[${if (isLive) "LIVE" else "VOD"}] ${url.take(120)}")
        mainHandler.removeCallbacks(stallWatchdog)
        mainHandler.removeCallbacks(progressTicker)

        _state.value = PlayerUiState(isBuffering = true, isPlaying = false, errorMessage = null)

        val params = exoPlayer.trackSelectionParameters.buildUpon()
            .setForceHighestSupportedBitrate(highestQuality)
            .build()
        exoPlayer.trackSelectionParameters = params
        exoPlayer.playbackParameters = PlaybackParameters(playbackRate.coerceIn(0.5f, 2.5f))
        exoPlayer.stop()
        exoPlayer.clearMediaItems()
        exoPlayer.setMediaItem(MediaItem.fromUri(url))
        if (!isLive && startPositionMs > 5_000L) {
            exoPlayer.seekTo(startPositionMs)
        }
        exoPlayer.prepare()
        exoPlayer.playWhenReady = true

        if (isLive) {
            mainHandler.postDelayed(stallWatchdog, 9000L)
        } else {
            mainHandler.postDelayed(progressTicker, 350L)
        }
    }

    fun togglePlayPause() {
        if (exoPlayer.isPlaying) exoPlayer.pause() else exoPlayer.play()
    }

    fun pause() {
        exoPlayer.pause()
    }

    fun seekTo(positionMs: Long) {
        exoPlayer.seekTo(positionMs.coerceAtLeast(0L))
    }

    fun seekBy(deltaMs: Long) {
        val dur = exoPlayer.duration
        if (dur <= 0L || dur == C.TIME_UNSET) return
        val next = (exoPlayer.currentPosition + deltaMs).coerceIn(0L, dur)
        exoPlayer.seekTo(next)
    }

    fun setPlaybackRate(rate: Float) {
        exoPlayer.playbackParameters = PlaybackParameters(rate.coerceIn(0.5f, 2.5f))
    }

    fun setLoudnessBalanceEnabled(enabled: Boolean) {
        loudnessEnabled = enabled
        runCatching { loudnessEnhancer?.enabled = enabled }
    }

    fun stop() {
        mainHandler.removeCallbacks(stallWatchdog)
        mainHandler.removeCallbacks(progressTicker)
        exoPlayer.stop()
        exoPlayer.clearMediaItems()
        _state.value = PlayerUiState()
    }

    fun release() {
        mainHandler.removeCallbacks(stallWatchdog)
        mainHandler.removeCallbacks(progressTicker)
        runCatching { loudnessEnhancer?.release() }
        loudnessEnhancer = null
        runCatching { exoPlayer.release() }
    }

    private fun attachLoudness(audioSessionId: Int) {
        if (audioSessionId <= 0 || audioSessionId == C.AUDIO_SESSION_ID_UNSET) return
        runCatching {
            loudnessEnhancer?.release()
            loudnessEnhancer = LoudnessEnhancer(audioSessionId).apply {
                setTargetGain(200)
                enabled = loudnessEnabled
            }
        }
    }
}
