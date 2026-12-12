package com.opentv.app.player

import android.app.ActivityManager
import android.content.Context
import android.media.audiofx.LoudnessEnhancer
import android.os.Build
import android.os.Handler
import android.os.Looper
import androidx.annotation.OptIn
import androidx.compose.runtime.Immutable
import androidx.media3.common.AudioAttributes
import androidx.media3.common.C
import androidx.media3.common.Format
import androidx.media3.common.MediaItem
import androidx.media3.common.MimeTypes
import androidx.media3.common.PlaybackException
import androidx.media3.common.PlaybackParameters
import androidx.media3.common.Player
import androidx.media3.common.Timeline
import androidx.media3.common.TrackSelectionOverride
import androidx.media3.common.TrackSelectionParameters
import androidx.media3.common.Tracks
import androidx.media3.common.VideoSize
import androidx.media3.common.text.CueGroup
import androidx.media3.common.util.UnstableApi
import androidx.media3.datasource.HttpDataSource
import androidx.media3.datasource.okhttp.OkHttpDataSource
import androidx.media3.exoplayer.DefaultLoadControl
import androidx.media3.exoplayer.DefaultRenderersFactory
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.exoplayer.LoadControl
import androidx.media3.exoplayer.SeekParameters
import androidx.media3.exoplayer.analytics.AnalyticsListener
import androidx.media3.exoplayer.analytics.PlayerId
import androidx.media3.exoplayer.dash.DashMediaSource
import androidx.media3.exoplayer.hls.HlsMediaSource
import androidx.media3.exoplayer.mediacodec.MediaCodecSelector
import androidx.media3.exoplayer.rtsp.RtspMediaSource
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
import com.opentv.app.core.network.OpenTvHttpClient
import com.opentv.app.data.TvDiagnostics
import com.opentv.app.model.AudioTrackOption
import com.opentv.app.model.EmbeddedSubtitleTrack
import com.opentv.app.model.PlayerErrorCategory
import com.opentv.app.model.PlayerErrorInfo
import com.opentv.app.model.PlayerUiState
import com.opentv.app.model.VideoEnhanceMode
import com.opentv.app.model.VideoQualityOption
import kotlin.math.abs
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

enum class PlaybackMode {
    LIVE,
    VOD,
    FM
}

@Immutable
data class PlaybackProgressState(
    val currentPositionMs: Long = 0L,
    val durationMs: Long = 0L,
    val bufferedPositionMs: Long = 0L,
    val previewSeekPositionMs: Long? = null,
    val scrubDeltaMs: Long = 0L
)

@OptIn(UnstableApi::class)
private class TvAdaptiveLoadControl(memoryClassMb: Int) : LoadControl {
    private val sharedAllocator = DefaultAllocator(true, C.DEFAULT_BUFFER_SEGMENT_SIZE)

    private val liveControl = DefaultLoadControl.Builder()
        .setAllocator(sharedAllocator)
        .setBufferDurationsMs(15_000, 45_000, 1_000, 2_200)
        .setBackBuffer(0, false)
        .setPrioritizeTimeOverSizeThresholds(true)
        .build()

    private val vodControl = if (memoryClassMb <= 128) {
        DefaultLoadControl.Builder()
            .setAllocator(sharedAllocator)
            .setBufferDurationsMs(30_000, 75_000, 1_000, 2_500)
            .setBackBuffer(15_000, true)
            .setPrioritizeTimeOverSizeThresholds(true)
            .build()
    } else {
        DefaultLoadControl.Builder()
            .setAllocator(sharedAllocator)
            .setBufferDurationsMs(50_000, 120_000, 1_000, 3_000)
            .setBackBuffer(25_000, true)
            .setPrioritizeTimeOverSizeThresholds(true)
            .build()
    }

    private val fmControl = DefaultLoadControl.Builder()
        .setAllocator(sharedAllocator)
        .setBufferDurationsMs(8_000, 28_000, 1_000, 2_500)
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
            PlaybackMode.LIVE, PlaybackMode.FM -> 3
            PlaybackMode.VOD -> 5
        }
    }

    override fun getRetryDelayMsFor(loadErrorInfo: LoadErrorHandlingPolicy.LoadErrorInfo): Long {
        val ex = loadErrorInfo.exception
        if (ex is HttpDataSource.InvalidResponseCodeException && ex.responseCode in setOf(403, 404, 410, 451)) {
            return C.TIME_UNSET
        }
        return when (modeProvider()) {
            PlaybackMode.LIVE, PlaybackMode.FM -> when (loadErrorInfo.errorCount) {
                1 -> 200L
                2 -> 500L
                3 -> 1_000L
                else -> C.TIME_UNSET
            }
            PlaybackMode.VOD -> when (loadErrorInfo.errorCount) {
                1 -> 250L
                2 -> 500L
                3 -> 1_000L
                4 -> 1_800L
                5 -> 2_800L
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
    private val onStreamReady: () -> Unit = {},
    private val onFrequentRebuffer: () -> Unit = {},
    private val onVideoSizeResolved: (Int, Int) -> Unit = { _, _ -> }
) {
    private val appContext = context.applicationContext
    private val mainHandler = Handler(Looper.getMainLooper())
    private val _state = MutableStateFlow(PlayerUiState())
    val state: StateFlow<PlayerUiState> = _state.asStateFlow()

    private val _progressState = MutableStateFlow(PlaybackProgressState())
    val progressState: StateFlow<PlaybackProgressState> = _progressState.asStateFlow()

    private val _subtitleCues = MutableStateFlow<List<String>>(emptyList())
    val subtitleCues: StateFlow<List<String>> = _subtitleCues.asStateFlow()

    private val defaultUserAgent =
        "Mozilla/5.0 (Linux; Android TV) AppleWebKit/537.36 Chrome/126.0.0.0 Safari/537.36"

    private val memoryClassMb: Int =
        (context.getSystemService(Context.ACTIVITY_SERVICE) as? ActivityManager)?.memoryClass ?: 256
    private val loadControl = TvAdaptiveLoadControl(memoryClassMb)
    @Volatile
    private var currentMode: PlaybackMode = PlaybackMode.LIVE
    private val loadErrorPolicy = FastTvLoadErrorHandlingPolicy { currentMode }

    private val liveHttpFactory = OkHttpDataSource.Factory(OpenTvHttpClient.liveClient)
        .setDefaultRequestProperties(
            mapOf(
                "Accept" to "*/*"
            )
        )
        .setUserAgent(defaultUserAgent)

    private val vodHttpFactory = OkHttpDataSource.Factory(OpenTvHttpClient.vodClient)
        .setDefaultRequestProperties(
            mapOf(
                "Accept" to "*/*"
            )
        )
        .setUserAgent(defaultUserAgent)

    @Volatile
    private var vodActiveUserAgent: String = defaultUserAgent
    @Volatile
    private var vodActiveHeaders: Map<String, String> = mapOf("Accept" to "*/*")

    private val vodPrefetchEngine = HlsSegmentPrefetchEngine(
        httpClient = OpenTvHttpClient.vodClient,
        maxCacheBytes = if (memoryClassMb <= 128) {
            HlsSegmentPrefetchEngine.LOW_RAM_MAX_CACHE_BYTES
        } else {
            HlsSegmentPrefetchEngine.DEFAULT_MAX_CACHE_BYTES
        },
        headersProvider = { vodActiveHeaders },
        userAgentProvider = { vodActiveUserAgent }
    )

    private val vodPrefetchHttpFactory = PrefetchingHlsDataSource.Factory(vodHttpFactory, vodPrefetchEngine)

    private val liveHlsMediaSourceFactory = HlsMediaSource.Factory(liveHttpFactory)
        .setAllowChunklessPreparation(true)
        .setTimestampAdjusterInitializationTimeoutMs(5_000L)
        .setLoadErrorHandlingPolicy(loadErrorPolicy)

    private val vodHlsPlaylistParserFactory = AdFilteringHlsPlaylistParserFactory(
        onAdsStripped = { count, secs ->
            TvDiagnostics.log("AD_FILTER", "Stripped $count ad segments (${"%.1f".format(secs)}s)")
        },
        onMediaPlaylistParsed = { playlist ->
            vodPrefetchEngine.registerMediaPlaylist(playlist)
        }
    )

    private val vodHlsMediaSourceFactory = HlsMediaSource.Factory(vodPrefetchHttpFactory)
        .setAllowChunklessPreparation(true)
        .setPlaylistParserFactory(vodHlsPlaylistParserFactory)
        .setLoadErrorHandlingPolicy(loadErrorPolicy)

    private val liveDashMediaSourceFactory = DashMediaSource.Factory(liveHttpFactory)
        .setLoadErrorHandlingPolicy(loadErrorPolicy)

    private val vodDashMediaSourceFactory = DashMediaSource.Factory(vodHttpFactory)
        .setLoadErrorHandlingPolicy(loadErrorPolicy)

    private val rtspMediaSourceFactory = RtspMediaSource.Factory()
        .setForceUseRtpTcp(true)

    private val liveDefaultMediaSourceFactory = DefaultMediaSourceFactory(context.applicationContext)
        .setDataSourceFactory(liveHttpFactory)
        .setLoadErrorHandlingPolicy(loadErrorPolicy)

    private val vodDefaultMediaSourceFactory = DefaultMediaSourceFactory(context.applicationContext)
        .setDataSourceFactory(vodHttpFactory)
        .setLoadErrorHandlingPolicy(loadErrorPolicy)

    private var loudnessEnhancer: LoudnessEnhancer? = null
    private var loudnessEnabled: Boolean = true
    private var videoEnhanceMode: VideoEnhanceMode = VideoEnhanceMode.OFF
    private var udpxyBaseUrl: String = ""
    private var afrEnabled: Boolean = false
    private var audioPassthroughEnabled: Boolean = false

    private data class PlayRequest(
        val url: String,
        val isLive: Boolean,
        val highestQuality: Boolean,
        val playbackRate: Float,
        val startPositionMs: Long,
        val mode: PlaybackMode,
        val userAgent: String?,
        val headers: Map<String, String> = emptyMap(),
        val contentKeyHex: String? = null
    )

    private var preferredMaxHeight: Int = 0
    private var embeddedTextTrackRefs: List<Pair<Tracks.Group, Int>> = emptyList()
    private var audioTrackRefs: List<Pair<Tracks.Group, Int>> = emptyList()
    private var activeVideoDecoderName: String = "none"
    private val softwareFallbackUrls = java.util.Collections.synchronizedSet(LinkedHashSet<String>())
    private var lastRenderedFrameCount: Int = -1
    private var lastPlayRequest: PlayRequest? = null
    private var pendingScrubTargetMs: Long? = null
    private var scrubOriginPositionMs: Long? = null
    private var behindLiveRecoveryCount: Int = 0
    private var lastBehindLiveRecoveryMs: Long = 0L
    private var liveHasRenderedFirstFrame: Boolean = false
    private val liveRebufferTimestamps = ArrayDeque<Long>()
    private var vodHasRenderedFirstFrame: Boolean = false
    private val vodRebufferTimestamps = ArrayDeque<Long>()
    private var lastUserSeekElapsedMs: Long = 0L
    private var vodSilentRecoveryCount: Int = 0
    private var lastVodSilentRecoveryMs: Long = 0L

    private fun shouldPreferSoftwareVideo(): Boolean {
        if (currentMode == PlaybackMode.FM) return false
        val url = lastPlayRequest?.url ?: return false
        return url in softwareFallbackUrls
    }

    val exoPlayer: ExoPlayer

    private fun stallTimeoutMs(): Long = when (currentMode) {
        PlaybackMode.LIVE -> 7_000L
        PlaybackMode.FM -> 7_500L
        PlaybackMode.VOD -> 15_000L
    }

    private val stallWatchdog: Runnable = Runnable {
        if (exoPlayer.playWhenReady &&
            _state.value.isBuffering &&
            _state.value.errorMessage == null
        ) {
            if (currentMode == PlaybackMode.VOD && vodHasRenderedFirstFrame) {
                val nowElapsed = android.os.SystemClock.elapsedRealtime()
                if (nowElapsed - lastVodSilentRecoveryMs > 60_000L) {
                    vodSilentRecoveryCount = 0
                }
                if (vodSilentRecoveryCount < 1) {
                    vodSilentRecoveryCount += 1
                    lastVodSilentRecoveryMs = nowElapsed
                    val resumePos = exoPlayer.currentPosition.coerceAtLeast(0L)
                    TvDiagnostics.log(
                        "VOD_RECOVER",
                        "VOD stalled > ${stallTimeoutMs()}ms at ${resumePos}ms, performing silent reconnect"
                    )
                    vodPrefetchEngine.clearCacheAndInFlight()
                    exoPlayer.seekTo(resumePos)
                    exoPlayer.prepare()
                    exoPlayer.playWhenReady = true
                    mainHandler.postDelayed(stallWatchdog, stallTimeoutMs())
                    return@Runnable
                }
            }
            TvDiagnostics.log("CDN", "$currentMode stream stalled > ${stallTimeoutMs()}ms, triggering failover")
            val msg = if (currentMode == PlaybackMode.VOD) "当前片源缓冲超时" else "当前线路连接超时"
            val errInfo = PlayerErrorInfo(
                category = PlayerErrorCategory.NETWORK_TIMEOUT,
                userTitle = msg,
                detail = "网络响应超过 ${stallTimeoutMs() / 1000} 秒，建议切换备用线路或重试",
                canSwitchSoftware = false,
                canSwitchRoute = true
            )
            _state.update { it.copy(isBuffering = false, errorMessage = msg, playerError = errInfo) }
            onStreamFatalError(msg)
        }
    }

    private val scrubCommitRunnable = Runnable {
        commitPendingScrub()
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
                    val req = lastPlayRequest
                    if (req != null) {
                        synchronized(softwareFallbackUrls) {
                            if (softwareFallbackUrls.size >= 32) {
                                softwareFallbackUrls.clear()
                            }
                            softwareFallbackUrls.add(req.url)
                        }
                        TvDiagnostics.log(
                            "VIDEO",
                            "Decoder $activeVideoDecoderName stalled at frame $rendered, switching to software decoder for stream"
                        )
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
            val prev = _progressState.value
            if (curPos != prev.currentPositionMs || safeDur != prev.durationMs || bufPos != prev.bufferedPositionMs) {
                _progressState.update {
                    it.copy(
                        currentPositionMs = curPos,
                        durationMs = safeDur,
                        bufferedPositionMs = bufPos
                    )
                }
            }
            mainHandler.postDelayed(this, 300L)
        }
    }

    init {
        val appCtx = context.applicationContext
        val renderersFactory = DefaultRenderersFactory(appCtx)
            .setExtensionRendererMode(DefaultRenderersFactory.EXTENSION_RENDERER_MODE_ON)
            .setEnableDecoderFallback(true)
            .apply {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                    forceEnableMediaCodecAsynchronousQueueing()
                }
            }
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
                val isSw = decoderName.contains("c2.android", ignoreCase = true) ||
                    decoderName.contains("OMX.google", ignoreCase = true) ||
                    decoderName.contains("ffmpeg", ignoreCase = true)
                _state.update { it.copy(isSoftwareDecoderActive = isSw) }
                TvDiagnostics.log("VDEC", "init=$decoderName sw=$isSw")
            }
        })

        exoPlayer.addListener(object : Player.Listener {
            override fun onPlaybackStateChanged(playbackState: Int) {
                when (playbackState) {
                    Player.STATE_BUFFERING -> {
                        _state.update { it.copy(isBuffering = true, errorMessage = null, playerError = null) }
                        val nowElapsed = android.os.SystemClock.elapsedRealtime()
                        if (currentMode == PlaybackMode.LIVE && liveHasRenderedFirstFrame) {
                            while (liveRebufferTimestamps.isNotEmpty() && nowElapsed - liveRebufferTimestamps.first() > 35_000L) {
                                liveRebufferTimestamps.removeFirst()
                            }
                            liveRebufferTimestamps.addLast(nowElapsed)
                            if (liveRebufferTimestamps.size >= 3) {
                                liveRebufferTimestamps.clear()
                                mainHandler.removeCallbacks(stallWatchdog)
                                TvDiagnostics.log("LIVE", "Frequent rebuffering (3x/35s) — switching route")
                                onFrequentRebuffer()
                                return
                            }
                        } else if (currentMode == PlaybackMode.VOD &&
                            vodHasRenderedFirstFrame &&
                            nowElapsed - lastUserSeekElapsedMs > 8_000L
                        ) {
                            while (vodRebufferTimestamps.isNotEmpty() && nowElapsed - vodRebufferTimestamps.first() > 75_000L) {
                                vodRebufferTimestamps.removeFirst()
                            }
                            vodRebufferTimestamps.addLast(nowElapsed)
                            if (vodRebufferTimestamps.size >= 3) {
                                vodRebufferTimestamps.clear()
                                mainHandler.removeCallbacks(stallWatchdog)
                                TvDiagnostics.log("VOD", "Frequent rebuffering (3x/75s) — switching variant")
                                onFrequentRebuffer()
                                return
                            }
                        }
                        val timeout = stallTimeoutMs()
                        if (timeout > 0L) {
                            mainHandler.removeCallbacks(stallWatchdog)
                            mainHandler.postDelayed(stallWatchdog, timeout)
                        }
                    }
                    Player.STATE_READY -> {
                        mainHandler.removeCallbacks(stallWatchdog)
                        if (currentMode == PlaybackMode.LIVE) {
                            liveHasRenderedFirstFrame = true
                        } else if (currentMode == PlaybackMode.VOD) {
                            vodHasRenderedFirstFrame = true
                        }
                        if (android.os.SystemClock.elapsedRealtime() - lastBehindLiveRecoveryMs > 20_000L) {
                            behindLiveRecoveryCount = 0
                        }
                        _state.update {
                            it.copy(
                                isBuffering = false,
                                isPlaying = exoPlayer.playWhenReady,
                                errorMessage = null,
                                playerError = null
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
                    onVideoSizeResolved(videoSize.width, videoSize.height)
                    _state.update { cur ->
                        val updatedQualities = if (!cur.hasMultiQualityTracks) {
                            val badge = labelForResolution(videoSize.width, videoSize.height)
                            listOf(
                                VideoQualityOption(
                                    maxHeight = 0,
                                    label = "原画直出 · $badge",
                                    detail = "当前片源为单码率直链，已锁定最高画质"
                                )
                            )
                        } else {
                            cur.availableQualities
                        }
                        cur.copy(
                            videoWidth = videoSize.width,
                            videoHeight = videoSize.height,
                            availableQualities = updatedQualities
                        )
                    }
                }
            }

            override fun onTracksChanged(tracks: Tracks) {
                val detectedHeights = linkedMapOf<Int, Int>()
                var maxDetectedWidth = 0
                val textRefs = mutableListOf<Pair<Tracks.Group, Int>>()
                val textTracks = mutableListOf<EmbeddedSubtitleTrack>()
                val audRefs = mutableListOf<Pair<Tracks.Group, Int>>()
                val audTracks = mutableListOf<AudioTrackOption>()
                var selectedTextIdx = -1
                var selectedAudioIdx = -1
                var hdrLabel = ""

                for (group in tracks.groups) {
                    if (group.type == C.TRACK_TYPE_VIDEO) {
                        for (i in 0 until group.length) {
                            val fmt = group.getTrackFormat(i)
                            if (fmt.width > maxDetectedWidth) maxDetectedWidth = fmt.width
                            val h = fmt.height
                            if (h > 0) {
                                val br = fmt.bitrate.coerceAtLeast(0)
                                val prev = detectedHeights[h] ?: 0
                                if (br >= prev) detectedHeights[h] = br
                            }
                            if (group.isTrackSelected(i) || hdrLabel.isEmpty()) {
                                val transfer = fmt.colorInfo?.colorTransfer ?: Format.NO_VALUE
                                val detectedHdr = when (transfer) {
                                    C.COLOR_TRANSFER_ST2084 -> "HDR10"
                                    C.COLOR_TRANSFER_HLG -> "HLG"
                                    else -> ""
                                }
                                if (detectedHdr.isNotEmpty()) hdrLabel = detectedHdr
                            }
                        }
                    } else if (group.type == C.TRACK_TYPE_AUDIO) {
                        for (i in 0 until group.length) {
                            val fmt = group.getTrackFormat(i)
                            val idx = audRefs.size
                            audRefs.add(group to i)
                            val lang = fmt.language?.trim().orEmpty()
                            val mimeShort = when {
                                fmt.sampleMimeType?.contains("ac3", true) == true -> "AC3"
                                fmt.sampleMimeType?.contains("eac3", true) == true -> "EAC3"
                                fmt.sampleMimeType?.contains("dts", true) == true -> "DTS"
                                fmt.sampleMimeType?.contains("mp4a", true) == true -> "AAC"
                                else -> fmt.sampleMimeType?.substringAfterLast('/')?.uppercase().orEmpty()
                            }
                            val chLabel = when (fmt.channelCount) {
                                6 -> "5.1"
                                8 -> "7.1"
                                2 -> "立体声"
                                1 -> "单声道"
                                else -> if (fmt.channelCount > 0) "${fmt.channelCount}ch" else ""
                            }
                            val rawLabel = fmt.label?.trim()?.takeIf { it.isNotEmpty() }
                                ?: lang.takeIf { it.isNotEmpty() }
                                ?: "音轨 #${idx + 1}"
                            val fullLabel = listOfNotNull(
                                rawLabel,
                                mimeShort.takeIf { it.isNotEmpty() },
                                chLabel.takeIf { it.isNotEmpty() }
                            ).distinct().joinToString(" · ")
                            audTracks.add(
                                AudioTrackOption(
                                    index = idx,
                                    label = fullLabel,
                                    language = lang,
                                    codec = mimeShort,
                                    channels = fmt.channelCount
                                )
                            )
                            if (group.isTrackSelected(i)) {
                                selectedAudioIdx = idx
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
                audioTrackRefs = audRefs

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
                    val onlyWidth = if (maxDetectedWidth > 0) maxDetectedWidth else _state.value.videoWidth
                    val onlyHeight = sortedHeights.firstOrNull() ?: _state.value.videoHeight
                    val badge = if (onlyWidth > 0 || onlyHeight > 0) {
                        labelForResolution(onlyWidth, onlyHeight)
                    } else {
                        "原画高清"
                    }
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
                        availableAudioTracks = audTracks,
                        selectedAudioTrackIndex = selectedAudioIdx,
                        hdrFormatLabel = hdrLabel,
                        embeddedSubtitleTracks = textTracks,
                        selectedEmbeddedSubtitleIndex = if (isTextDisabled) -2 else selectedTextIdx
                    )
                }
            }

            override fun onCues(cueGroup: CueGroup) {
                val lines = cueGroup.cues.mapNotNull { cue ->
                    cue.text?.toString()?.trim()?.takeIf { it.isNotEmpty() }
                }
                _subtitleCues.value = lines
            }

            override fun onAudioSessionIdChanged(audioSessionId: Int) {
                attachLoudness(audioSessionId)
            }

            override fun onPlayerError(error: PlaybackException) {
                mainHandler.removeCallbacks(stallWatchdog)
                val nowElapsed = android.os.SystemClock.elapsedRealtime()
                if (nowElapsed - lastBehindLiveRecoveryMs > 60_000L) {
                    behindLiveRecoveryCount = 0
                }
                if (error.errorCode == PlaybackException.ERROR_CODE_BEHIND_LIVE_WINDOW &&
                    currentMode != PlaybackMode.VOD &&
                    behindLiveRecoveryCount < 3
                ) {
                    behindLiveRecoveryCount += 1
                    lastBehindLiveRecoveryMs = nowElapsed
                    TvDiagnostics.log(
                        "LIVE",
                        "Behind live window (#$behindLiveRecoveryCount), seeking back to live edge"
                    )
                    _state.update { it.copy(isBuffering = true, errorMessage = null) }
                    exoPlayer.seekToDefaultPosition()
                    exoPlayer.prepare()
                    exoPlayer.playWhenReady = true
                    val timeout = stallTimeoutMs()
                    if (timeout > 0L) {
                        mainHandler.postDelayed(stallWatchdog, timeout)
                    }
                    return
                }
                val errInfo = mapPlaybackException(error)
                val reason = errInfo.userTitle
                TvDiagnostics.log("EXO_ERR", "${error.errorCodeName}: ${error.cause?.message ?: error.message ?: ""}")
                _state.update {
                    it.copy(isBuffering = false, isPlaying = false, errorMessage = reason, playerError = errInfo)
                }
                onStreamFatalError(reason)
            }
        })
    }

    private fun labelForResolution(width: Int, height: Int): String = when {
        width >= 3840 || height >= 2160 -> "4K 超清"
        width >= 2560 || height >= 1440 -> "2K 臻彩"
        width >= 1920 || height >= 1080 -> "1080P 蓝光"
        width >= 1280 || height >= 720 -> "720P 高清"
        height >= 540 -> "540P 标清"
        height > 0 -> "${height}P 流畅"
        else -> "原画高清"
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
        applyVideoQualityCapToBuilder(builder, preferredMaxHeight, preferHighest)
        exoPlayer.trackSelectionParameters = builder.build()
        _state.update { it.copy(selectedMaxHeight = preferredMaxHeight) }
    }

    private fun applyVideoQualityCapToBuilder(
        builder: androidx.media3.common.TrackSelectionParameters.Builder,
        maxHeight: Int,
        preferHighest: Boolean
    ) {
        if (maxHeight <= 0) {
            builder.clearVideoSizeConstraints()
                .setForceHighestSupportedBitrate(preferHighest)
        } else {
            val maxW = when {
                maxHeight >= 2160 -> 3840
                maxHeight >= 1440 -> 2560
                maxHeight >= 1080 -> 1920
                maxHeight >= 720 -> 1280
                else -> 854
            }
            builder.setMaxVideoSize(maxW, maxHeight)
                .setForceHighestSupportedBitrate(false)
        }
    }

    fun selectEmbeddedSubtitleTrack(trackIndex: Int) {
        val builder = exoPlayer.trackSelectionParameters.buildUpon()
        when {
            trackIndex == -2 -> {
                builder.setTrackTypeDisabled(C.TRACK_TYPE_TEXT, true)
                    .clearOverridesOfType(C.TRACK_TYPE_TEXT)
                _subtitleCues.value = emptyList()
                _state.update { it.copy(selectedEmbeddedSubtitleIndex = -2) }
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

    fun selectAudioTrack(trackIndex: Int) {
        val ref = audioTrackRefs.getOrNull(trackIndex) ?: return
        val builder = exoPlayer.trackSelectionParameters.buildUpon()
            .clearOverridesOfType(C.TRACK_TYPE_AUDIO)
            .addOverride(TrackSelectionOverride(ref.first.mediaTrackGroup, ref.second))
        exoPlayer.trackSelectionParameters = builder.build()
        _state.update { it.copy(selectedAudioTrackIndex = trackIndex) }
    }

    fun setAutoFrameRateEnabled(enabled: Boolean) {
        afrEnabled = enabled
        exoPlayer.videoChangeFrameRateStrategy =
            if (enabled && Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
                C.VIDEO_CHANGE_FRAME_RATE_STRATEGY_ONLY_IF_SEAMLESS
            } else {
                C.VIDEO_CHANGE_FRAME_RATE_STRATEGY_OFF
            }
    }

    fun setAudioPassthroughEnabled(enabled: Boolean) {
        audioPassthroughEnabled = enabled
        val offloadMode = if (enabled) {
            TrackSelectionParameters.AudioOffloadPreferences.AUDIO_OFFLOAD_MODE_ENABLED
        } else {
            TrackSelectionParameters.AudioOffloadPreferences.AUDIO_OFFLOAD_MODE_DISABLED
        }
        val prefs = TrackSelectionParameters.AudioOffloadPreferences.Builder()
            .setAudioOffloadMode(offloadMode)
            .build()
        exoPlayer.trackSelectionParameters = exoPlayer.trackSelectionParameters.buildUpon()
            .setAudioOffloadPreferences(prefs)
            .build()
    }

    fun setUdpxyBaseUrl(url: String) {
        udpxyBaseUrl = url.trim()
    }

    fun forceSoftwareFallbackForCurrent() {
        val req = lastPlayRequest ?: return
        synchronized(softwareFallbackUrls) {
            if (softwareFallbackUrls.size >= 32) softwareFallbackUrls.clear()
            softwareFallbackUrls.add(req.url)
        }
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
            userAgent = req.userAgent,
            headers = req.headers,
            contentKeyHex = req.contentKeyHex
        )
    }

    private fun mapPlaybackException(error: PlaybackException): PlayerErrorInfo {
        val cause = error.cause
        if (cause is HttpDataSource.InvalidResponseCodeException) {
            return when (cause.responseCode) {
                401, 403 -> PlayerErrorInfo(
                    category = PlayerErrorCategory.FORBIDDEN_OR_BLOCKED,
                    userTitle = "访问受限 (HTTP ${cause.responseCode})",
                    detail = "该线路需要特定防盗链或有地区限制，建议切换其他线路",
                    canSwitchSoftware = false,
                    canSwitchRoute = true
                )
                404, 410 -> PlayerErrorInfo(
                    category = PlayerErrorCategory.SOURCE_NOT_FOUND,
                    userTitle = "片源地址失效 (HTTP ${cause.responseCode})",
                    detail = "当前线路资源不存在或已过期，请切换备用片源",
                    canSwitchSoftware = false,
                    canSwitchRoute = true
                )
                else -> PlayerErrorInfo(
                    category = PlayerErrorCategory.NETWORK_TIMEOUT,
                    userTitle = "网络服务异常 (HTTP ${cause.responseCode})",
                    detail = cause.message ?: "服务器返回异常状态码",
                    canSwitchSoftware = false,
                    canSwitchRoute = true
                )
            }
        }
        return when (error.errorCode) {
            PlaybackException.ERROR_CODE_DECODER_INIT_FAILED,
            PlaybackException.ERROR_CODE_DECODING_FAILED,
            PlaybackException.ERROR_CODE_DECODING_FORMAT_UNSUPPORTED,
            PlaybackException.ERROR_CODE_DECODER_QUERY_FAILED -> PlayerErrorInfo(
                category = PlayerErrorCategory.DECODER_FAILED,
                userTitle = "硬件解码失败",
                detail = "当前电视硬件解码器不兼容此编码，可一键切换软件解码尝试恢复",
                canSwitchSoftware = true,
                canSwitchRoute = true
            )
            PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_TIMEOUT,
            PlaybackException.ERROR_CODE_IO_READ_POSITION_OUT_OF_RANGE,
            PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_FAILED -> PlayerErrorInfo(
                category = PlayerErrorCategory.NETWORK_TIMEOUT,
                userTitle = "网络连接超时",
                detail = "无法连接当前流媒体服务器或读取超时，建议更换线路",
                canSwitchSoftware = false,
                canSwitchRoute = true
            )
            PlaybackException.ERROR_CODE_BEHIND_LIVE_WINDOW -> PlayerErrorInfo(
                category = PlayerErrorCategory.BEHIND_LIVE,
                userTitle = "直播窗口已过期",
                detail = "直播缓冲落后过多，请点击重试回到最新直播进度",
                canSwitchSoftware = false,
                canSwitchRoute = true
            )
            else -> PlayerErrorInfo(
                category = PlayerErrorCategory.UNKNOWN,
                userTitle = "播放异常 (${error.errorCodeName})",
                detail = error.cause?.message ?: error.message ?: "请尝试切换线路或软件解码",
                canSwitchSoftware = true,
                canSwitchRoute = true
            )
        }
    }

    fun play(
        url: String,
        isLive: Boolean,
        highestQuality: Boolean = true,
        playbackRate: Float = 1.0f,
        startPositionMs: Long = 0L,
        mode: PlaybackMode = if (isLive) PlaybackMode.LIVE else PlaybackMode.VOD,
        userAgent: String? = null,
        headers: Map<String, String> = emptyMap(),
        contentKeyHex: String? = null
    ) {
        val resolvedUrl = StreamUrlRewriter.rewriteForPlayback(url, udpxyBaseUrl)
        currentMode = mode
        loadControl.mode = mode
        embeddedTextTrackRefs = emptyList()
        audioTrackRefs = emptyList()
        activeVideoDecoderName = "none"
        lastRenderedFrameCount = -1
        behindLiveRecoveryCount = 0
        lastBehindLiveRecoveryMs = 0L
        liveHasRenderedFirstFrame = false
        liveRebufferTimestamps.clear()
        vodHasRenderedFirstFrame = false
        vodRebufferTimestamps.clear()
        lastUserSeekElapsedMs = 0L
        vodSilentRecoveryCount = 0
        lastVodSilentRecoveryMs = 0L
        vodPrefetchEngine.reset()
        lastPlayRequest = PlayRequest(
            url = url,
            isLive = isLive,
            highestQuality = highestQuality,
            playbackRate = playbackRate,
            startPositionMs = startPositionMs,
            mode = mode,
            userAgent = userAgent,
            headers = headers,
            contentKeyHex = contentKeyHex
        )
        TvDiagnostics.log("PLAY", "[$mode] ${resolvedUrl.take(120)}")
        mainHandler.removeCallbacks(stallWatchdog)
        mainHandler.removeCallbacks(progressTicker)
        mainHandler.removeCallbacks(videoFreezeWatchdog)
        mainHandler.removeCallbacks(scrubCommitRunnable)
        pendingScrubTargetMs = null

        val resolvedUa = headers["User-Agent"]?.takeIf { it.isNotBlank() }
            ?: userAgent?.takeIf { it.isNotBlank() }
            ?: defaultUserAgent
        val requestProps = LinkedHashMap<String, String>().apply {
            put("Accept", "*/*")
            headers.forEach { (k, v) -> if (k.isNotBlank() && v.isNotBlank()) put(k, v) }
        }
        if (mode == PlaybackMode.VOD) {
            vodActiveUserAgent = resolvedUa
            vodActiveHeaders = requestProps.toMap()
            vodHttpFactory.setUserAgent(resolvedUa)
            vodHttpFactory.setDefaultRequestProperties(requestProps)
        } else {
            liveHttpFactory.setUserAgent(resolvedUa)
            liveHttpFactory.setDefaultRequestProperties(requestProps)
        }

        _progressState.value = PlaybackProgressState(
            currentPositionMs = if (mode == PlaybackMode.VOD && startPositionMs > 0L) startPositionMs else 0L
        )
        _subtitleCues.value = emptyList()
        _state.value = PlayerUiState(
            isBuffering = true,
            isPlaying = false,
            errorMessage = null,
            playerError = null,
            selectedMaxHeight = preferredMaxHeight,
            hasMultiQualityTracks = false,
            availableQualities = listOf(
                VideoQualityOption(0, "自动最高画质", "正在探测视频轨道...")
            )
        )

        val trackBuilder = exoPlayer.trackSelectionParameters.buildUpon()
            .setTrackTypeDisabled(C.TRACK_TYPE_TEXT, false)
            .clearOverridesOfType(C.TRACK_TYPE_TEXT)
            .clearOverridesOfType(C.TRACK_TYPE_AUDIO)
        applyVideoQualityCapToBuilder(trackBuilder, preferredMaxHeight, highestQuality)
        exoPlayer.trackSelectionParameters = trackBuilder.build()

        exoPlayer.playbackParameters = PlaybackParameters(playbackRate.coerceIn(0.5f, 2.5f))
        exoPlayer.setSeekParameters(if (mode == PlaybackMode.VOD) SeekParameters.CLOSEST_SYNC else SeekParameters.DEFAULT)

        val protocol = StreamUrlRewriter.detectProtocol(resolvedUrl)
        val mediaSource = when (protocol) {
            StreamProtocol.HLS -> {
                val hlsBuilder = MediaItem.Builder()
                    .setUri(resolvedUrl)
                    .setMimeType(MimeTypes.APPLICATION_M3U8)
                val hlsFactory = if (mode == PlaybackMode.VOD) vodHlsMediaSourceFactory else liveHlsMediaSourceFactory
                hlsFactory.createMediaSource(hlsBuilder.build())
            }
            StreamProtocol.DASH -> {
                val dashItem = MediaItem.Builder()
                    .setUri(resolvedUrl)
                    .setMimeType(MimeTypes.APPLICATION_MPD)
                    .build()
                val dashFactory = if (mode == PlaybackMode.VOD) vodDashMediaSourceFactory else liveDashMediaSourceFactory
                dashFactory.createMediaSource(dashItem)
            }
            StreamProtocol.RTSP -> {
                val rtspItem = MediaItem.Builder()
                    .setUri(resolvedUrl)
                    .setMimeType(MimeTypes.APPLICATION_RTSP)
                    .build()
                rtspMediaSourceFactory.createMediaSource(rtspItem)
            }
            StreamProtocol.PROGRESSIVE -> {
                if (mode == PlaybackMode.VOD && !contentKeyHex.isNullOrBlank()) {
                    val decryptFactory = DefaultMediaSourceFactory(appContext)
                        .setDataSourceFactory(CencDecryptingDataSource.Factory(vodHttpFactory, contentKeyHex))
                        .setLoadErrorHandlingPolicy(loadErrorPolicy)
                    decryptFactory.createMediaSource(MediaItem.fromUri(resolvedUrl))
                } else {
                    val factory = if (mode == PlaybackMode.VOD) vodDefaultMediaSourceFactory else liveDefaultMediaSourceFactory
                    factory.createMediaSource(MediaItem.fromUri(resolvedUrl))
                }
            }
        }
        val startPos = if (mode == PlaybackMode.VOD && startPositionMs > 5_000L) startPositionMs else C.TIME_UNSET
        exoPlayer.setMediaSource(mediaSource, startPos)
        exoPlayer.prepare()
        exoPlayer.playWhenReady = true

        val timeout = stallTimeoutMs()
        if (timeout > 0L) {
            mainHandler.postDelayed(stallWatchdog, timeout)
        }
        if (mode == PlaybackMode.VOD) {
            mainHandler.postDelayed(progressTicker, 300L)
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
        mainHandler.removeCallbacks(scrubCommitRunnable)
        pendingScrubTargetMs = null
        scrubOriginPositionMs = null
        val dur = exoPlayer.duration
        val safePos = if (dur > 0L && dur != C.TIME_UNSET) {
            positionMs.coerceIn(0L, dur)
        } else {
            positionMs.coerceAtLeast(0L)
        }
        applyAdaptiveSeekParameters(safePos)
        lastUserSeekElapsedMs = android.os.SystemClock.elapsedRealtime()
        exoPlayer.seekTo(safePos)
        _progressState.update {
            it.copy(currentPositionMs = safePos, previewSeekPositionMs = null, scrubDeltaMs = 0L)
        }
    }

    fun seekBy(deltaMs: Long) {
        val dur = exoPlayer.duration
        if (dur <= 0L || dur == C.TIME_UNSET) return
        val next = (exoPlayer.currentPosition + deltaMs).coerceIn(0L, dur)
        seekTo(next)
    }

    fun scrubBy(deltaMs: Long) {
        val rawDur = exoPlayer.duration
        val dur = if (rawDur > 0L && rawDur != C.TIME_UNSET) rawDur else _progressState.value.durationMs
        if (dur <= 0L) return
        val currentPos = exoPlayer.currentPosition.coerceAtLeast(0L)
        if (scrubOriginPositionMs == null || _progressState.value.previewSeekPositionMs == null) {
            scrubOriginPositionMs = currentPos
        }
        val base = _progressState.value.previewSeekPositionMs ?: currentPos
        val target = (base + deltaMs).coerceIn(0L, dur)
        val totalDelta = target - (scrubOriginPositionMs ?: currentPos)
        pendingScrubTargetMs = target
        _progressState.update {
            it.copy(previewSeekPositionMs = target, scrubDeltaMs = totalDelta, durationMs = dur)
        }
        mainHandler.removeCallbacks(scrubCommitRunnable)
        mainHandler.postDelayed(scrubCommitRunnable, 180L)
    }

    fun commitPendingScrub(): Boolean {
        val target = pendingScrubTargetMs ?: return false
        mainHandler.removeCallbacks(scrubCommitRunnable)
        pendingScrubTargetMs = null
        scrubOriginPositionMs = null
        applyAdaptiveSeekParameters(target)
        lastUserSeekElapsedMs = android.os.SystemClock.elapsedRealtime()
        exoPlayer.seekTo(target)
        _progressState.update {
            it.copy(currentPositionMs = target, previewSeekPositionMs = null, scrubDeltaMs = 0L)
        }
        return true
    }

    private fun applyAdaptiveSeekParameters(targetMs: Long) {
        if (currentMode != PlaybackMode.VOD) {
            exoPlayer.setSeekParameters(SeekParameters.DEFAULT)
            return
        }
        val delta = abs(targetMs - exoPlayer.currentPosition)
        exoPlayer.setSeekParameters(
            if (delta <= 15_000L) SeekParameters.EXACT else SeekParameters.CLOSEST_SYNC
        )
    }

    fun setPlaybackRate(rate: Float) {
        exoPlayer.playbackParameters = PlaybackParameters(rate.coerceIn(0.5f, 2.5f))
    }

    fun setLoudnessBalanceEnabled(enabled: Boolean) {
        loudnessEnabled = enabled
        runCatching { loudnessEnhancer?.enabled = enabled }
    }

    fun setVideoEnhanceMode(mode: VideoEnhanceMode) {
        if (videoEnhanceMode == mode) return
        videoEnhanceMode = mode
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.M) return
        runCatching {
            val effects = if (mode == VideoEnhanceMode.OFF) {
                emptyList()
            } else {
                listOf(CinemaSharpnessEffect(mode))
            }
            exoPlayer.setVideoEffects(effects)
            TvDiagnostics.log("GPU_ENHANCE", "Video enhance mode -> ${mode.name}")
        }.onFailure { err ->
            TvDiagnostics.log("GPU_ENHANCE_ERR", "setVideoEffects fallback: ${err.message}")
        }
    }

    fun stop() {
        mainHandler.removeCallbacks(stallWatchdog)
        mainHandler.removeCallbacks(progressTicker)
        mainHandler.removeCallbacks(videoFreezeWatchdog)
        mainHandler.removeCallbacks(scrubCommitRunnable)
        pendingScrubTargetMs = null
        scrubOriginPositionMs = null
        lastRenderedFrameCount = -1
        vodPrefetchEngine.reset()
        exoPlayer.stop()
        exoPlayer.clearMediaItems()
        _progressState.value = PlaybackProgressState()
        _subtitleCues.value = emptyList()
        _state.value = PlayerUiState(selectedMaxHeight = preferredMaxHeight)
    }

    fun release() {
        mainHandler.removeCallbacks(stallWatchdog)
        mainHandler.removeCallbacks(progressTicker)
        mainHandler.removeCallbacks(videoFreezeWatchdog)
        mainHandler.removeCallbacks(scrubCommitRunnable)
        pendingScrubTargetMs = null
        scrubOriginPositionMs = null
        lastRenderedFrameCount = -1
        vodPrefetchEngine.release()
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
