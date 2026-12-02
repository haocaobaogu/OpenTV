package com.opentv.app.player

import android.content.Context
import android.media.audiofx.LoudnessEnhancer
import android.os.Handler
import android.os.Looper
import androidx.annotation.OptIn
import androidx.media3.common.AudioAttributes
import androidx.media3.common.C
import androidx.media3.common.MediaItem
import androidx.media3.common.MimeTypes
import androidx.media3.common.PlaybackException
import androidx.media3.common.PlaybackParameters
import androidx.media3.common.Player
import androidx.media3.common.Timeline
import androidx.media3.common.TrackSelectionOverride
import androidx.media3.common.Tracks
import androidx.media3.common.VideoSize
import androidx.media3.common.text.CueGroup
import androidx.media3.common.util.UnstableApi
import androidx.media3.datasource.DefaultHttpDataSource
import androidx.media3.datasource.HttpDataSource
import androidx.media3.exoplayer.DefaultLoadControl
import androidx.media3.exoplayer.DefaultRenderersFactory
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.exoplayer.LoadControl
import androidx.media3.exoplayer.SeekParameters
import androidx.media3.exoplayer.analytics.AnalyticsListener
import androidx.media3.exoplayer.analytics.PlayerId
import androidx.media3.exoplayer.hls.HlsMediaSource
import androidx.media3.exoplayer.mediacodec.MediaCodecSelector
import androidx.media3.exoplayer.source.DefaultMediaSourceFactory
import androidx.media3.exoplayer.source.MediaSource
import androidx.media3.exoplayer.source.TrackGroupArray
import androidx.media3.exoplayer.trackselection.AdaptiveTrackSelection
import androidx.media3.exoplayer.trackselection.DefaultTrackSelector
import androidx.media3.exoplayer.trackselection.ExoTrackSelection
import androidx.media3.exoplayer.upstream.Allocator
import androidx.media3.exoplayer.upstream.DefaultAllocator
import androidx.media3.exoplayer.upstream.DefaultLoadErrorHandlingPolicy
import androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy
import com.opentv.app.data.TvDiagnostics
import com.opentv.app.model.EmbeddedSubtitleTrack
import com.opentv.app.model.PlayerUiState
import com.opentv.app.model.VideoQualityOption
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

enum class PlaybackMode {
    LIVE,
    VOD,
    FM
}

@OptIn(UnstableApi::class)
private class TvAdaptiveLoadControl : LoadControl {
    private val sharedAllocator = DefaultAllocator(true, C.DEFAULT_BUFFER_SEGMENT_SIZE)

    private val liveControl = DefaultLoadControl.Builder()
        .setAllocator(sharedAllocator)
        .setBufferDurationsMs(4_000, 18_000, 400, 1_200)
        .setBackBuffer(0, false)
        .setPrioritizeTimeOverSizeThresholds(true)
        .build()

    private val vodControl = DefaultLoadControl.Builder()
        .setAllocator(sharedAllocator)
        .setBufferDurationsMs(20_000, 90_000, 600, 1_500)
        .setBackBuffer(20_000, true)
        .setPrioritizeTimeOverSizeThresholds(true)
        .build()

    private val fmControl = DefaultLoadControl.Builder()
        .setAllocator(sharedAllocator)
        .setBufferDurationsMs(6_000, 24_000, 500, 1_200)
        .setBackBuffer(0, false)
        .setPrioritizeTimeOverSizeThresholds(true)
        .build()

    @Volatile
    var mode: PlaybackMode = PlaybackMode.LIVE

    private fun delegate(): DefaultLoadControl = when (mode) {
        PlaybackMode.LIVE -> liveControl
        PlaybackMode.VOD -> vodControl
        PlaybackMode.FM -> fmControl
    }

    override fun onPrepared(playerId: PlayerId) {
        liveControl.onPrepared(playerId)
        vodControl.onPrepared(playerId)
        fmControl.onPrepared(playerId)
    }

    override fun onTracksSelected(
        parameters: LoadControl.Parameters,
        trackGroups: TrackGroupArray,
        trackSelections: Array<ExoTrackSelection?>
    ) {
        delegate().onTracksSelected(parameters, trackGroups, trackSelections)
    }

    override fun onStopped(playerId: PlayerId) {
        liveControl.onStopped(playerId)
        vodControl.onStopped(playerId)
        fmControl.onStopped(playerId)
    }

    override fun onReleased(playerId: PlayerId) {
        liveControl.onReleased(playerId)
        vodControl.onReleased(playerId)
        fmControl.onReleased(playerId)
    }

    override fun getAllocator(): Allocator = sharedAllocator

    override fun getBackBufferDurationUs(playerId: PlayerId): Long =
        delegate().getBackBufferDurationUs(playerId)

    override fun retainBackBufferFromKeyframe(playerId: PlayerId): Boolean =
        delegate().retainBackBufferFromKeyframe(playerId)

    override fun shouldContinueLoading(parameters: LoadControl.Parameters): Boolean =
        delegate().shouldContinueLoading(parameters)

    override fun shouldStartPlayback(parameters: LoadControl.Parameters): Boolean =
        delegate().shouldStartPlayback(parameters)

    override fun shouldContinuePreloading(
        timeline: Timeline,
        mediaPeriodId: MediaSource.MediaPeriodId,
        bufferedDurationUs: Long
    ): Boolean = delegate().shouldContinuePreloading(timeline, mediaPeriodId, bufferedDurationUs)
}

@OptIn(UnstableApi::class)
private class FastTvLoadErrorHandlingPolicy(
    private val modeProvider: () -> PlaybackMode
) : DefaultLoadErrorHandlingPolicy() {
    override fun getMinimumLoadableRetryCount(dataType: Int): Int {
        return when (modeProvider()) {
            PlaybackMode.LIVE, PlaybackMode.FM -> 2
            PlaybackMode.VOD -> 3
        }
    }

    override fun getRetryDelayMsFor(loadErrorInfo: LoadErrorHandlingPolicy.LoadErrorInfo): Long {
        val ex = loadErrorInfo.exception
        if (ex is HttpDataSource.InvalidResponseCodeException && ex.responseCode in setOf(403, 404, 410, 451)) {
            return C.TIME_UNSET
        }
        return when (modeProvider()) {
            PlaybackMode.LIVE, PlaybackMode.FM -> when (loadErrorInfo.errorCount) {
                1 -> 150L
                2 -> 400L
                else -> C.TIME_UNSET
            }
            PlaybackMode.VOD -> when (loadErrorInfo.errorCount) {
                1 -> 250L
                2 -> 600L
                3 -> 1_200L
                else -> C.TIME_UNSET
            }
        }
    }
}

@OptIn(UnstableApi::class)
class TvPlayerController(
    context: Context,
    private val onStreamFatalError: (String) -> Unit,
    private val onPlaybackEnded: () -> Unit,
    private val onStreamReady: () -> Unit = {}
) {
    private val mainHandler = Handler(Looper.getMainLooper())
    private val _state = MutableStateFlow(PlayerUiState())
    val state: StateFlow<PlayerUiState> = _state.asStateFlow()

    private val defaultUserAgent =
        "Mozilla/5.0 (Linux; Android TV) AppleWebKit/537.36 Chrome/126.0.0.0 Safari/537.36"

    private val loadControl = TvAdaptiveLoadControl()
    @Volatile
    private var currentMode: PlaybackMode = PlaybackMode.LIVE
    private val loadErrorPolicy = FastTvLoadErrorHandlingPolicy { currentMode }

    private val liveHttpFactory = DefaultHttpDataSource.Factory()
        .setAllowCrossProtocolRedirects(true)
        .setConnectTimeoutMs(3_500)
        .setReadTimeoutMs(6_000)
        .setDefaultRequestProperties(mapOf("Connection" to "keep-alive"))
        .setUserAgent(defaultUserAgent)

    private val vodHttpFactory = DefaultHttpDataSource.Factory()
        .setAllowCrossProtocolRedirects(true)
        .setConnectTimeoutMs(5_000)
        .setReadTimeoutMs(10_000)
        .setDefaultRequestProperties(mapOf("Connection" to "keep-alive"))
        .setUserAgent(defaultUserAgent)

    private val liveHlsMediaSourceFactory = HlsMediaSource.Factory(liveHttpFactory)
        .setAllowChunklessPreparation(true)
        .setLoadErrorHandlingPolicy(loadErrorPolicy)

    private val vodHlsMediaSourceFactory = HlsMediaSource.Factory(vodHttpFactory)
        .setAllowChunklessPreparation(true)
        .setLoadErrorHandlingPolicy(loadErrorPolicy)

    private val liveDefaultMediaSourceFactory = DefaultMediaSourceFactory(context.applicationContext)
        .setDataSourceFactory(liveHttpFactory)
        .setLoadErrorHandlingPolicy(loadErrorPolicy)

    private val vodDefaultMediaSourceFactory = DefaultMediaSourceFactory(context.applicationContext)
        .setDataSourceFactory(vodHttpFactory)
        .setLoadErrorHandlingPolicy(loadErrorPolicy)

    private var loudnessEnhancer: LoudnessEnhancer? = null
    private var loudnessEnabled: Boolean = true
    private data class PlayRequest(
        val url: String,
        val isLive: Boolean,
        val highestQuality: Boolean,
        val playbackRate: Float,
        val startPositionMs: Long,
        val mode: PlaybackMode,
        val userAgent: String?
    )

    private var preferredMaxHeight: Int = 0
    private var embeddedTextTrackRefs: List<Pair<Tracks.Group, Int>> = emptyList()
    private var activeVideoDecoderName: String = "none"
    @Volatile
    private var preferSoftwareForLive: Boolean = false
    @Volatile
    private var preferSoftwareForVod: Boolean = false
    private var lastRenderedFrameCount: Int = -1
    private var lastPlayRequest: PlayRequest? = null

    private fun shouldPreferSoftwareVideo(): Boolean = when (currentMode) {
        PlaybackMode.LIVE -> preferSoftwareForLive
        PlaybackMode.VOD -> preferSoftwareForVod
        PlaybackMode.FM -> false
    }

    val exoPlayer: ExoPlayer

    private fun stallTimeoutMs(): Long = when (currentMode) {
        PlaybackMode.LIVE -> 5_000L
        PlaybackMode.FM -> 5_500L
        PlaybackMode.VOD -> 0L
    }

    private val stallWatchdog = Runnable {
        if ((currentMode == PlaybackMode.LIVE || currentMode == PlaybackMode.FM) &&
            _state.value.isBuffering &&
            _state.value.errorMessage == null
        ) {
            TvDiagnostics.log("CDN", "$currentMode stream stalled > ${stallTimeoutMs()}ms, triggering failover")
            _state.update { it.copy(isBuffering = false, errorMessage = "当前线路连接超时") }
            onStreamFatalError("当前线路连接超时")
        }
    }

    private val videoFreezeWatchdog = object : Runnable {
        override fun run() {
            if (shouldPreferSoftwareVideo() || currentMode == PlaybackMode.FM) return
            if (exoPlayer.playbackState == Player.STATE_READY &&
                exoPlayer.isPlaying &&
                exoPlayer.videoFormat != null
            ) {
                val rendered = exoPlayer.videoDecoderCounters?.renderedOutputBufferCount ?: 0
                if (lastRenderedFrameCount >= 0 && rendered == lastRenderedFrameCount) {
                    when (currentMode) {
                        PlaybackMode.LIVE -> preferSoftwareForLive = true
                        PlaybackMode.VOD -> preferSoftwareForVod = true
                        PlaybackMode.FM -> Unit
                    }
                    TvDiagnostics.log(
                        "VIDEO",
                        "Decoder $activeVideoDecoderName stalled at frame $rendered, switching to software decoder"
                    )
                    val req = lastPlayRequest
                    if (req != null) {
                        val resumePos = if (req.mode == PlaybackMode.VOD) {
                            exoPlayer.currentPosition.coerceAtLeast(0L)
                        } else {
                            0L
                        }
                        play(
                            url = req.url,
                            isLive = req.isLive,
                            highestQuality = req.highestQuality,
                            playbackRate = req.playbackRate,
                            startPositionMs = resumePos,
                            mode = req.mode,
                            userAgent = req.userAgent
                        )
                    }
                    return
                }
                lastRenderedFrameCount = rendered
            }
            mainHandler.postDelayed(this, 2_500L)
        }
    }

    private val progressTicker = object : Runnable {
        override fun run() {
            val dur = exoPlayer.duration
            val safeDur = if (dur > 0L && dur != C.TIME_UNSET) dur else 0L
            val curPos = exoPlayer.currentPosition.coerceAtLeast(0L)
            val bufPos = exoPlayer.bufferedPosition.coerceAtLeast(0L)
            val prev = _state.value
            if (curPos != prev.currentPositionMs || safeDur != prev.durationMs || bufPos != prev.bufferedPositionMs) {
                _state.update {
                    it.copy(
                        currentPositionMs = curPos,
                        durationMs = safeDur,
                        bufferedPositionMs = bufPos
                    )
                }
            }
            mainHandler.postDelayed(this, 500L)
        }
    }

    init {
        val appCtx = context.applicationContext
        val renderersFactory = DefaultRenderersFactory(appCtx)
            .setExtensionRendererMode(DefaultRenderersFactory.EXTENSION_RENDERER_MODE_ON)
            .setEnableDecoderFallback(true)
            .setMediaCodecSelector { mimeType, requiresSecureDecoder, requiresTunnelingDecoder ->
                val infos = MediaCodecSelector.DEFAULT.getDecoderInfos(
                    mimeType,
                    requiresSecureDecoder,
                    requiresTunnelingDecoder
                )
                if (shouldPreferSoftwareVideo() && mimeType.startsWith("video/")) {
                    infos.sortedByDescending { it.softwareOnly }
                } else {
                    infos
                }
            }

        val trackSelector = DefaultTrackSelector(
            appCtx,
            AdaptiveTrackSelection.Factory(3_000, 12_000, 12_000, 0.80f)
        )

        val audioAttributes = AudioAttributes.Builder()
            .setUsage(C.USAGE_MEDIA)
            .setContentType(C.AUDIO_CONTENT_TYPE_MOVIE)
            .build()

        exoPlayer = ExoPlayer.Builder(appCtx, renderersFactory)
            .setTrackSelector(trackSelector)
            .setLoadControl(loadControl)
            .setMediaSourceFactory(liveDefaultMediaSourceFactory)
            .setAudioAttributes(audioAttributes, true)
            .setHandleAudioBecomingNoisy(true)
            .setWakeMode(C.WAKE_MODE_NETWORK)
            .build()
        exoPlayer.videoChangeFrameRateStrategy = C.VIDEO_CHANGE_FRAME_RATE_STRATEGY_OFF

        exoPlayer.addAnalyticsListener(object : AnalyticsListener {
            override fun onVideoDecoderInitialized(
                eventTime: AnalyticsListener.EventTime,
                decoderName: String,
                initializedTimestampMs: Long,
                initializationDurationMs: Long
            ) {
                activeVideoDecoderName = decoderName
                TvDiagnostics.log("VDEC", "init=$decoderName")
            }
        })

        exoPlayer.addListener(object : Player.Listener {
            override fun onPlaybackStateChanged(playbackState: Int) {
                when (playbackState) {
                    Player.STATE_BUFFERING -> {
                        _state.update { it.copy(isBuffering = true, errorMessage = null) }
                        val timeout = stallTimeoutMs()
                        if (timeout > 0L) {
                            mainHandler.removeCallbacks(stallWatchdog)
                            mainHandler.postDelayed(stallWatchdog, timeout)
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
                        onStreamReady()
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
                val detectedHeights = linkedMapOf<Int, Int>()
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
                    } else if (group.type == C.TRACK_TYPE_AUDIO) {
                        for (i in 0 until group.length) {
                            if (group.isTrackSelected(i)) {
                                val fmt = group.getTrackFormat(i)
                                TvDiagnostics.log(
                                    "AUDIO",
                                    "Selected ${fmt.sampleMimeType ?: "unknown"} ${fmt.sampleRate}Hz ${fmt.channelCount}ch"
                                )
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
                .setForceHighestSupportedBitrate(false)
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
        startPositionMs: Long = 0L,
        mode: PlaybackMode = if (isLive) PlaybackMode.LIVE else PlaybackMode.VOD,
        userAgent: String? = null
    ) {
        currentMode = mode
        loadControl.mode = mode
        embeddedTextTrackRefs = emptyList()
        activeVideoDecoderName = "none"
        lastRenderedFrameCount = -1
        lastPlayRequest = PlayRequest(
            url = url,
            isLive = isLive,
            highestQuality = highestQuality,
            playbackRate = playbackRate,
            startPositionMs = startPositionMs,
            mode = mode,
            userAgent = userAgent
        )
        TvDiagnostics.log("PLAY", "[$mode] ${url.take(120)}")
        mainHandler.removeCallbacks(stallWatchdog)
        mainHandler.removeCallbacks(progressTicker)
        mainHandler.removeCallbacks(videoFreezeWatchdog)

        val resolvedUa = userAgent?.takeIf { it.isNotBlank() } ?: defaultUserAgent
        if (mode == PlaybackMode.VOD) {
            vodHttpFactory.setUserAgent(resolvedUa)
        } else {
            liveHttpFactory.setUserAgent(resolvedUa)
        }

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

        val cleanTrackParams = exoPlayer.trackSelectionParameters.buildUpon()
            .setTrackTypeDisabled(C.TRACK_TYPE_TEXT, false)
            .clearOverridesOfType(C.TRACK_TYPE_TEXT)
            .build()
        exoPlayer.trackSelectionParameters = cleanTrackParams

        applyVideoQualityCap(preferredMaxHeight, preferHighest = highestQuality)
        exoPlayer.playbackParameters = PlaybackParameters(playbackRate.coerceIn(0.5f, 2.5f))
        exoPlayer.setSeekParameters(if (mode == PlaybackMode.VOD) SeekParameters.CLOSEST_SYNC else SeekParameters.DEFAULT)
        val mediaSource = if (url.contains(".m3u8", ignoreCase = true)) {
            val hlsItem = MediaItem.Builder()
                .setUri(url)
                .setMimeType(MimeTypes.APPLICATION_M3U8)
                .build()
            val hlsFactory = if (mode == PlaybackMode.VOD) vodHlsMediaSourceFactory else liveHlsMediaSourceFactory
            hlsFactory.createMediaSource(hlsItem)
        } else {
            val factory = if (mode == PlaybackMode.VOD) vodDefaultMediaSourceFactory else liveDefaultMediaSourceFactory
            factory.createMediaSource(MediaItem.fromUri(url))
        }
        val startPos = if (mode == PlaybackMode.VOD && startPositionMs > 5_000L) startPositionMs else C.TIME_UNSET
        exoPlayer.setMediaSource(mediaSource, startPos)
        exoPlayer.prepare()
        exoPlayer.playWhenReady = true

        val timeout = stallTimeoutMs()
        if (timeout > 0L) {
            mainHandler.postDelayed(stallWatchdog, timeout)
        } else {
            mainHandler.postDelayed(progressTicker, 500L)
        }
        if (mode != PlaybackMode.FM && !shouldPreferSoftwareVideo()) {
            mainHandler.postDelayed(videoFreezeWatchdog, 2_500L)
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
        mainHandler.removeCallbacks(videoFreezeWatchdog)
        lastRenderedFrameCount = -1
        exoPlayer.stop()
        exoPlayer.clearMediaItems()
        _state.value = PlayerUiState(selectedMaxHeight = preferredMaxHeight)
    }

    fun release() {
        mainHandler.removeCallbacks(stallWatchdog)
        mainHandler.removeCallbacks(progressTicker)
        mainHandler.removeCallbacks(videoFreezeWatchdog)
        lastRenderedFrameCount = -1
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
