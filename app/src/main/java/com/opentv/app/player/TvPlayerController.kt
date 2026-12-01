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
import androidx.media3.common.TrackSelectionOverride
import androidx.media3.common.Tracks
import androidx.media3.common.VideoSize
import androidx.media3.common.text.CueGroup
import androidx.media3.common.util.UnstableApi
import androidx.media3.datasource.DefaultHttpDataSource
import androidx.media3.exoplayer.DefaultLoadControl
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.exoplayer.source.DefaultMediaSourceFactory
import androidx.media3.exoplayer.upstream.DefaultLoadErrorHandlingPolicy
import com.opentv.app.data.TvDiagnostics
import com.opentv.app.model.EmbeddedSubtitleTrack
import com.opentv.app.model.PlayerUiState
import com.opentv.app.model.VideoQualityOption
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/**
 * Reusable Warm Media3 ExoPlayer Controller:
 * - Strictly valid TV buffer invariants (minBufferMs=6000 >= rebuffer=2500 >= playback=1000)
 * - HTTP/HTTPS cross-protocol redirects + 8s/12s fast TV timeouts
 * - Real adaptive track discovery & user-selectable resolution cap (Auto / 4K / 1080P / 720P / 480P)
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
    private var preferredMaxHeight: Int = 0 // 0 = auto highest
    private var embeddedTextTrackRefs: List<Pair<Tracks.Group, Int>> = emptyList()

    val exoPlayer: ExoPlayer

    private val stallWatchdog = Runnable {
        if (currentIsLive && _state.value.isBuffering && _state.value.errorMessage == null) {
            TvDiagnostics.log("CDN", "Live stream stalled > 18s, triggering fast-fail route switch")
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
            mainHandler.postDelayed(this, 200L)
        }
    }

    init {
        // Buffer sizing matters far more than timeout tuning for these MacCMS/IPTV origins: they
        // routinely stall for several seconds mid-segment, and a shallow 25s ceiling turned every
        // hiccup into a visible rebuffer loop. Playback still *starts* after 2.5s (so zapping stays
        // snappy), but loading now continues until 60s is banked, and 20s is retained as the floor
        // before loading resumes. Invariant required by DefaultLoadControl:
        // minBufferMs >= bufferForPlaybackAfterRebufferMs >= bufferForPlaybackMs.
        val loadControl = DefaultLoadControl.Builder()
            .setBufferDurationsMs(
                20_000, // minBufferMs: keep loading until this much is banked
                60_000, // maxBufferMs: deep reservoir to ride out multi-second origin stalls
                2_500,  // bufferForPlaybackMs: start playing fast
                5_000   // bufferForPlaybackAfterRebufferMs: don't re-stall a second later
            )
            .setBackBuffer(30_000, true)
            .setPrioritizeTimeOverSizeThresholds(true)
            .build()

        // Transient 404/timeouts on individual HLS segments are normal for these origins. Let the
        // player retry them internally instead of surfacing a fatal error the user cannot recover
        // from without manually hunting for another route.
        val loadErrorPolicy = DefaultLoadErrorHandlingPolicy(5)

        val httpFactory = DefaultHttpDataSource.Factory()
            .setAllowCrossProtocolRedirects(true)
            .setConnectTimeoutMs(15_000)
            .setReadTimeoutMs(20_000)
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
                    .setLoadErrorHandlingPolicy(loadErrorPolicy)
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
                            mainHandler.postDelayed(stallWatchdog, 18_000L)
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

            override fun onTracksChanged(tracks: Tracks) {
                val detectedHeights = linkedMapOf<Int, Int>() // height -> max bitrate
                val textRefs = mutableListOf<Pair<Tracks.Group, Int>>()
                val textTracks = mutableListOf<EmbeddedSubtitleTrack>()
                var selectedTextIdx = -1

                for (group in tracks.groups) {
                    if (group.type == C.TRACK_TYPE_VIDEO) {
                        for (i in 0 until group.length) {
                            val fmt = group.getTrackFormat(i)
                            val h = fmt.height
                            if (h > 0) {
                                val br = fmt.bitrate.coerceAtLeast(0)
                                val prev = detectedHeights[h] ?: 0
                                if (br >= prev) detectedHeights[h] = br
                            }
                        }
                    } else if (group.type == C.TRACK_TYPE_TEXT) {
                        for (i in 0 until group.length) {
                            val fmt = group.getTrackFormat(i)
                            val idx = textRefs.size
                            textRefs.add(group to i)
                            val lang = fmt.language?.trim().orEmpty()
                            val label = fmt.label?.trim()?.takeIf { it.isNotEmpty() }
                                ?: if (lang.isNotEmpty()) "内嵌字幕 ($lang)" else "内嵌字幕 #${idx + 1}"
                            textTracks.add(EmbeddedSubtitleTrack(index = idx, label = label, language = lang))
                            if (group.isTrackSelected(i)) {
                                selectedTextIdx = idx
                            }
                        }
                    }
                }
                embeddedTextTrackRefs = textRefs

                val sortedHeights = detectedHeights.keys.sortedDescending()
                val hasMulti = sortedHeights.size > 1
                val options = mutableListOf<VideoQualityOption>()
                if (hasMulti) {
                    options.add(
                        VideoQualityOption(maxHeight = 0, label = "自动最高画质", detail = "自适应最优码率")
                    )
                    for (h in sortedHeights) {
                        val br = detectedHeights[h] ?: 0
                        val mbps = if (br > 0) "%.1f Mbps".format(br / 1_000_000f) else ""
                        options.add(
                            VideoQualityOption(
                                maxHeight = h,
                                label = labelForHeight(h),
                                detail = mbps
                            )
                        )
                    }
                } else {
                    val onlyHeight = sortedHeights.firstOrNull() ?: _state.value.videoHeight
                    val badge = if (onlyHeight > 0) labelForHeight(onlyHeight) else "原画高清"
                    options.add(
                        VideoQualityOption(
                            maxHeight = 0,
                            label = "原画直出 · $badge",
                            detail = "当前片源为单码率直链，已锁定最高画质"
                        )
                    )
                }

                val isTextDisabled = exoPlayer.trackSelectionParameters.disabledTrackTypes.contains(C.TRACK_TYPE_TEXT)
                _state.update { cur ->
                    cur.copy(
                        hasMultiQualityTracks = hasMulti,
                        availableQualities = options,
                        selectedMaxHeight = if (hasMulti) preferredMaxHeight else 0,
                        embeddedSubtitleTracks = textTracks,
                        selectedEmbeddedSubtitleIndex = if (isTextDisabled) -2 else selectedTextIdx
                    )
                }
            }

            override fun onCues(cueGroup: CueGroup) {
                val lines = cueGroup.cues.mapNotNull { cue ->
                    cue.text?.toString()?.trim()?.takeIf { it.isNotEmpty() }
                }
                _state.update { it.copy(embeddedSubtitleCues = lines) }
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

    private fun labelForHeight(height: Int): String = when {
        height >= 2160 -> "4K 超清 (${height}P)"
        height >= 1440 -> "2K 臻彩 (${height}P)"
        height >= 1080 -> "1080P 蓝光"
        height >= 720 -> "720P 高清"
        height >= 540 -> "540P 标清"
        else -> "${height}P 流畅"
    }

    fun applyVideoQualityCap(maxHeight: Int, preferHighest: Boolean = true) {
        preferredMaxHeight = maxHeight.coerceAtLeast(0)
        val builder = exoPlayer.trackSelectionParameters.buildUpon()
        if (preferredMaxHeight <= 0) {
            builder.clearVideoSizeConstraints()
                .setForceHighestSupportedBitrate(preferHighest)
        } else {
            val maxW = when {
                preferredMaxHeight >= 2160 -> 3840
                preferredMaxHeight >= 1440 -> 2560
                preferredMaxHeight >= 1080 -> 1920
                preferredMaxHeight >= 720 -> 1280
                else -> 854
            }
            builder.setMaxVideoSize(maxW, preferredMaxHeight)
                .setForceHighestSupportedBitrate(false)
        }
        exoPlayer.trackSelectionParameters = builder.build()
        _state.update { it.copy(selectedMaxHeight = preferredMaxHeight) }
    }

    fun selectEmbeddedSubtitleTrack(trackIndex: Int) {
        val builder = exoPlayer.trackSelectionParameters.buildUpon()
        when {
            trackIndex == -2 -> {
                builder.setTrackTypeDisabled(C.TRACK_TYPE_TEXT, true)
                    .clearOverridesOfType(C.TRACK_TYPE_TEXT)
                _state.update { it.copy(selectedEmbeddedSubtitleIndex = -2, embeddedSubtitleCues = emptyList()) }
            }
            trackIndex < 0 -> {
                builder.setTrackTypeDisabled(C.TRACK_TYPE_TEXT, false)
                    .clearOverridesOfType(C.TRACK_TYPE_TEXT)
                _state.update { it.copy(selectedEmbeddedSubtitleIndex = -1) }
            }
            else -> {
                val ref = embeddedTextTrackRefs.getOrNull(trackIndex) ?: return
                builder.setTrackTypeDisabled(C.TRACK_TYPE_TEXT, false)
                    .clearOverridesOfType(C.TRACK_TYPE_TEXT)
                    .addOverride(TrackSelectionOverride(ref.first.mediaTrackGroup, ref.second))
                _state.update { it.copy(selectedEmbeddedSubtitleIndex = trackIndex) }
            }
        }
        exoPlayer.trackSelectionParameters = builder.build()
    }

    fun play(
        url: String,
        isLive: Boolean,
        highestQuality: Boolean = true,
        playbackRate: Float = 1.0f,
        startPositionMs: Long = 0L
    ) {
        currentIsLive = isLive
        embeddedTextTrackRefs = emptyList()
        TvDiagnostics.log("PLAY", "[${if (isLive) "LIVE" else "VOD"}] ${url.take(120)}")
        mainHandler.removeCallbacks(stallWatchdog)
        mainHandler.removeCallbacks(progressTicker)

        _state.value = PlayerUiState(
            isBuffering = true,
            isPlaying = false,
            errorMessage = null,
            selectedMaxHeight = preferredMaxHeight,
            hasMultiQualityTracks = false,
            availableQualities = listOf(
                VideoQualityOption(0, "自动最高画质", "正在探测视频轨道...")
            )
        )

        // Reset any previous subtitle override when loading a new video
        val cleanTrackParams = exoPlayer.trackSelectionParameters.buildUpon()
            .setTrackTypeDisabled(C.TRACK_TYPE_TEXT, false)
            .clearOverridesOfType(C.TRACK_TYPE_TEXT)
            .build()
        exoPlayer.trackSelectionParameters = cleanTrackParams

        applyVideoQualityCap(preferredMaxHeight, preferHighest = highestQuality)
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
            mainHandler.postDelayed(stallWatchdog, 18_000L)
        } else {
            mainHandler.postDelayed(progressTicker, 200L)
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
        _state.value = PlayerUiState(selectedMaxHeight = preferredMaxHeight)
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
