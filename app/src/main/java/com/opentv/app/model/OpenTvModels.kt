package com.opentv.app.model

enum class NavTab(val label: String, val subtitle: String) {
    LIVE("电视直播", "高清多源直播 · 极速切台与断流容灾"),
    VOD("影视点播", "GitHub 云端每日优选片源 · 融合全网秒搜与高清秒播"),
    DRAMA("短剧", "免登录免广告 · 真人短剧与漫剧大屏连播"),
    FM("FM 电台", "全国热门广播电台 · 调频刻度与定时助眠"),
    FAVORITES("我的收藏", "电视直播 · 影视电影 · FM 电台一站式收藏与直达播放"),
    SETTINGS("系统设置", "播放画质 · 云端线路仓库 · 家长童锁与版本更新");

    companion object {
        val SIDEBAR_TABS: List<NavTab> = listOf(LIVE, VOD, DRAMA, FM, FAVORITES, SETTINGS)
    }
}

enum class VodPlayerPanel {
    NONE,
    EPISODES,
    SOURCES,
    QUALITY,
    AUDIO,
    SUBTITLE_SEARCH,
    SUBTITLE_STYLE
}

enum class VodFeedbackKind {
    PLAY,
    PAUSE,
    RATE,
    ASPECT
}

data class VodQuickFeedback(
    val kind: VodFeedbackKind,
    val detail: String = ""
)

enum class SettingsCategory(val label: String, val subtitle: String) {
    PLAYBACK("播放与画质", "清晰度、画面比例与倍速控制"),
    SOURCES("线路仓库", "GitHub 云端自动维护点播与直播源"),
    PARENTAL("家长与童锁", "可爱小熊儿童锁与护眼定时休息"),
    SYSTEM("系统与更新", "应用内一键更新、硬件解码自检与维护")
}

enum class AspectMode(val label: String, val shortLabel: String) {
    CONTAIN("原始比例", "原始"),
    STRETCH_16_9("强制 16:9", "16:9"),
    COVER("全屏铺满", "铺满"),
    CINEMA_21_9("21:9 宽荧幕", "21:9");

    fun next(): AspectMode = when (this) {
        CONTAIN -> STRETCH_16_9
        STRETCH_16_9 -> COVER
        COVER -> CINEMA_21_9
        CINEMA_21_9 -> CONTAIN
    }

    fun nextForLive(): AspectMode = when (this) {
        CONTAIN -> STRETCH_16_9
        STRETCH_16_9 -> COVER
        COVER, CINEMA_21_9 -> CONTAIN
    }

    companion object {
        val LIVE_MODES: List<AspectMode> = listOf(CONTAIN, STRETCH_16_9, COVER)
    }
}

data class VideoQualityOption(
    val maxHeight: Int,
    val label: String,
    val detail: String = ""
)

data class SubtitleCue(
    val startMs: Long,
    val endMs: Long,
    val text: String,
    val colorArgb: Long? = null,
    val isBold: Boolean = false,
    val isItalic: Boolean = false,
    val isTopAligned: Boolean = false
)

data class SubtitleSearchItem(
    val id: String,
    val title: String,
    val fileName: String,
    val url: String,
    val ext: String,
    val language: String,
    val durationMs: Long = 0L,
    val score: Int = 0
)

data class EmbeddedSubtitleTrack(
    val index: Int,
    val label: String,
    val language: String = ""
)

data class AudioTrackOption(
    val index: Int,
    val label: String,
    val language: String = "",
    val codec: String = "",
    val channels: Int = 2
)

enum class PlayerErrorCategory {
    NETWORK_TIMEOUT,
    FORBIDDEN_OR_BLOCKED,
    SOURCE_NOT_FOUND,
    DECODER_FAILED,
    BEHIND_LIVE,
    UNKNOWN
}

data class PlayerErrorInfo(
    val category: PlayerErrorCategory,
    val userTitle: String,
    val detail: String,
    val canSwitchSoftware: Boolean = false,
    val canSwitchRoute: Boolean = true
)

data class EpgNowNext(
    val currentTitle: String = "",
    val currentStartMs: Long = 0L,
    val currentEndMs: Long = 0L,
    val nextTitle: String = "",
    val nextStartMs: Long = 0L,
    val nextEndMs: Long = 0L
) {
    val progressFraction: Float
        get() {
            val total = currentEndMs - currentStartMs
            if (total <= 0L) return 0f
            val elapsed = System.currentTimeMillis() - currentStartMs
            return (elapsed.toFloat() / total.toFloat()).coerceIn(0f, 1f)
        }
}

data class SubtitleStyleSettings(
    val enabled: Boolean = true,
    val fontSizeSp: Int = 24,
    val textColorArgb: Long = 0xFFFFFFFFL,
    val bgAlpha: Float = 0.45f,
    val bottomMarginDp: Int = 48,
    val hasOutline: Boolean = true,
    val isBold: Boolean = true
)

data class LiveSource(
    val id: String,
    val name: String,
    val url: String,
    val description: String,
    val enabled: Boolean = true,
    val builtin: Boolean = true,
    val lastCount: Int = 0,
    val lastOk: Boolean? = null,
    val latencyMs: Int = 0,
    val userAgent: String = "",
    val logoTemplate: String = ""
)

data class LiveChannel(
    val id: String,
    val name: String,
    val category: String,
    val routes: List<String>,
    val number: Int,
    val logoUrl: String = "",
    val catchupType: String = "",
    val catchupSource: String = "",
    val headers: Map<String, String> = emptyMap()
)

data class VodSite(
    val id: String,
    val name: String,
    val api: String,
    val description: String,
    val enabled: Boolean = true,
    val builtin: Boolean = true,
    val latencyMs: Int = 0,
    val sampleCount: Int = 0,
    val categories: List<String> = emptyList()
)

data class VodCategory(
    val id: String,
    val name: String
)

data class VodEpisode(
    val name: String,
    val url: String
)

data class VodItem(
    val id: String,
    val title: String,
    val siteId: String,
    val siteName: String,
    val posterUrl: String,
    val remarks: String,
    val year: String,
    val area: String,
    val typeName: String,
    val actors: String,
    val summary: String,
    val episodes: List<VodEpisode>,
    val director: String = "",
    val rating: String = "",
    val doubanId: String = "",
    val duration: String = ""
)

data class DoubanSubjectMeta(
    val directors: String = "",
    val actors: String = "",
    val year: String = "",
    val area: String = "",
    val types: String = "",
    val rating: String = "",
    val duration: String = "",
    val episodesCount: String = "",
    val shortComment: String = ""
)

data class DoubanHotShelf(
    val id: String,
    val title: String,
    val subtitle: String,
    val accentHex: Long,
    val items: List<VodItem>
)

data class VodAggregatedGroup(
    val normalizedKey: String,
    val primary: VodItem,
    val variants: List<VodItem>
) {
    val maxEpisodes: Int
        get() = variants.maxOfOrNull { it.episodes.size } ?: primary.episodes.size
}

data class VodStreamProbeResult(
    val url: String,
    val width: Int = 0,
    val height: Int = 0,
    val bitrateKbps: Int = 0,
    val codec: String = "",
    val latencyMs: Int = 0,
    val playable: Boolean = false,
    val fps: Float = 0f,
    val effectiveBitrateKbps: Int = 0,
    val bpp: Float = 0f,
    val isHdr: Boolean = false,
    val isEncrypted: Boolean = false,
    val sampleCount: Int = 0,
    val isLowBitrateWarning: Boolean = false,
    val downloadSpeedKbps: Int = 0
) {
    val qualityTier: String
        get() = when {
            width >= 3200 || height >= 1800 -> "4K"
            width >= 2400 || height >= 1400 -> "2K"
            width >= 1800 || height >= 1000 -> "1080P"
            width >= 1200 || height >= 680 -> "720P"
            width > 0 || height > 0 -> "标清"
            isEncrypted && bitrateKbps >= 3000 -> "加密高清"
            isEncrypted && bitrateKbps > 0 -> "加密流"
            else -> ""
        }

    val bitrateLabel: String
        get() = when {
            bitrateKbps >= 1000 -> String.format(java.util.Locale.US, "%.1fM", bitrateKbps / 1000f)
            bitrateKbps > 0 -> "${bitrateKbps}K"
            else -> ""
        }

    val computedCodecMultiplier: Float
        get() = when {
            codec.contains("AV1", ignoreCase = true) -> 1.45f
            codec.contains("HEVC", ignoreCase = true) || codec.contains("H265", ignoreCase = true) -> 1.35f
            codec.contains("VP9", ignoreCase = true) -> 1.25f
            else -> 1.0f
        }

    val computedEffectiveBitrateKbps: Int
        get() = if (effectiveBitrateKbps > 0) effectiveBitrateKbps
        else (bitrateKbps * computedCodecMultiplier).toInt()

    val computedBpp: Float
        get() {
            if (bpp > 0f) return bpp
            if (width <= 0 || height <= 0 || computedEffectiveBitrateKbps <= 0) return 0f
            val effFps = if (fps > 1f) fps.coerceIn(20f, 60f) else 24f
            return (computedEffectiveBitrateKbps * 1000f) / (width.toFloat() * height.toFloat() * effFps)
        }

    val isFakeHd: Boolean
        get() = isLowBitrateWarning ||
            ((width >= 1800 || height >= 1000) && bitrateKbps > 0 && computedEffectiveBitrateKbps < 1500)

    val clarityLabel: String
        get() = buildList {
            if (qualityTier.isNotEmpty()) add(qualityTier)
            if (bitrateLabel.isNotEmpty()) add(bitrateLabel)
            if (codec.isNotEmpty()) add(codec)
            if (isHdr) add("HDR")
            if (isFakeHd) add("低码率")
        }.joinToString(" · ")

    val qualityScore: Int
        get() {
            if (!playable) return -1
            val effKbps = computedEffectiveBitrateKbps
            val curBpp = computedBpp
            val clarityFromBitrate = bitrateDrivenClarity(effKbps)

            val resCeiling = when {
                width >= 3200 || height >= 1800 -> 4400
                width >= 2400 || height >= 1400 -> 3800
                width >= 1800 || height >= 1000 -> 3400
                width >= 1200 || height >= 680 -> 2600
                width > 0 || height > 0 -> 1700
                else -> 0
            }

            var base = when {
                resCeiling > 0 && bitrateKbps > 0 -> {
                    var score = minOf(resCeiling, clarityFromBitrate + 300)
                    if (curBpp in 0.0001f..0.032f) {
                        val penalty = (((0.032f - curBpp) / 0.032f) * 650f).toInt().coerceIn(0, 650)
                        score -= penalty
                    }
                    val bppBonus = (curBpp * 3800f).toInt().coerceIn(0, 380)
                    score + bppBonus
                }
                resCeiling > 0 -> (resCeiling * 0.72f).toInt()
                bitrateKbps > 0 -> clarityFromBitrate
                else -> 500
            }

            if (isHdr) base += 180
            if (fps >= 48f) base += 100
            // Fluency / bandwidth headroom MUST come before raw bitrate so stalling high-bitrate CDNs never win
            val headroom = if (downloadSpeedKbps > 0 && bitrateKbps > 0) {
                downloadSpeedKbps.toFloat() / bitrateKbps.toFloat()
            } else -1f
            when {
                headroom in 0f..0.99f -> base -= 1500
                headroom in 1.0f..1.45f -> base -= 650
                headroom >= 2.5f -> base += 320
                headroom >= 1.8f -> base += 160
            }
            val canSmoothlyStream = headroom < 0f || headroom >= 1.5f
            if (canSmoothlyStream && latencyMs < 2400) {
                if (effKbps >= 3800) base += 280
                else if (effKbps >= 2600) base += 160
            }
            if (isFakeHd) base -= 260
            val latencyPenalty = (latencyMs / 20).coerceIn(0, 420)
            return (base - latencyPenalty).coerceAtLeast(100)
        }

    companion object {
        internal fun bitrateDrivenClarity(effectiveKbps: Int): Int {
            if (effectiveKbps <= 0) return 400
            val pts = arrayOf(
                0 to 400,
                600 to 1200,
                1200 to 1900,
                2200 to 2600,
                3500 to 3150,
                6000 to 3650,
                10000 to 4200,
                16000 to 4500
            )
            if (effectiveKbps >= pts.last().first) return pts.last().second
            for (i in 0 until pts.lastIndex) {
                val (x0, y0) = pts[i]
                val (x1, y1) = pts[i + 1]
                if (effectiveKbps in x0..x1) {
                    val ratio = (effectiveKbps - x0).toFloat() / (x1 - x0).toFloat()
                    return y0 + ((y1 - y0) * ratio).toInt()
                }
            }
            return 4500
        }
    }
}

data class VodPageResult(
    val items: List<VodItem>,
    val categories: List<VodCategory> = emptyList(),
    val page: Int = 1,
    val pageCount: Int = 1
)

data class VodWatchRecord(
    val itemId: String,
    val title: String,
    val siteId: String,
    val siteName: String,
    val posterUrl: String,
    val episodeIdx: Int,
    val episodeName: String,
    val positionMs: Long,
    val durationMs: Long,
    val updatedAt: Long
)

data class VodFavoriteRecord(
    val itemId: String,
    val title: String,
    val siteId: String,
    val siteName: String,
    val posterUrl: String,
    val typeName: String = "",
    val year: String = "",
    val remarks: String = "",
    val savedAt: Long = System.currentTimeMillis()
)

data class FmStation(
    val id: String,
    val name: String,
    val frequencyLabel: String,
    val frequencyMhz: Float? = null,
    val category: String,
    val region: String,
    val description: String,
    val streamUrl: String,
    val fallbackUrls: List<String> = emptyList(),
    val logoUrl: String = "",
    val isOnlineResult: Boolean = false
) {
    val allRoutes: List<String>
        get() = buildList {
            if (streamUrl.isNotBlank()) add(streamUrl)
            fallbackUrls.forEach { url ->
                if (url.isNotBlank() && url != streamUrl) add(url)
            }
        }
}

data class UpdateInfo(
    val currentVersion: String,
    val latestVersion: String,
    val hasUpdate: Boolean,
    val releaseName: String,
    val releaseNotes: String,
    val downloadUrl: String,
    val releaseUrl: String
)

data class CodecCapability(
    val name: String,
    val hardware: Boolean,
    val maxResolution: String
)

data class DeviceDiagnostics(
    val appVersion: String,
    val deviceModel: String,
    val osVersion: String,
    val lanUrl: String?,
    val codecs: List<CodecCapability>,
    val recentLogs: List<String>
)

enum class VideoEnhanceMode(val label: String, val shortLabel: String) {
    OFF("关闭", "原画"),
    STANDARD("标准锐化 (CAS)", "锐化"),
    VIVID_HD("超清增强 (CAS+)", "超清");

    fun next(): VideoEnhanceMode = when (this) {
        OFF -> STANDARD
        STANDARD -> VIVID_HD
        VIVID_HD -> OFF
    }
}

enum class InteractionModePreference(val label: String, val shortLabel: String) {
    AUTO("自动识别 (推荐)", "自动"),
    TOUCH_TABLET("平板触控优先", "平板触控"),
    TV_REMOTE("电视遥控优先", "TV 遥控");

    fun next(): InteractionModePreference = when (this) {
        AUTO -> TOUCH_TABLET
        TOUCH_TABLET -> TV_REMOTE
        TV_REMOTE -> AUTO
    }
}

data class AppSettings(
    val highestQuality: Boolean = true,
    val aspectMode: AspectMode = AspectMode.CONTAIN,
    val vodAspectMode: AspectMode = AspectMode.CONTAIN,
    val playbackRate: Float = 1.0f,
    val autoFailover: Boolean = true,
    val autoPlayNextEpisode: Boolean = true,
    val autoCheckUpdate: Boolean = true,
    val loudnessBalance: Boolean = true,
    val alwaysOnClock: Boolean = true,
    val subtitleStyle: SubtitleStyleSettings = SubtitleStyleSettings(),
    val afrEnabled: Boolean = false,
    val audioPassthrough: Boolean = false,
    val udpxyBaseUrl: String = "",
    val hdrToneMappingCompat: Boolean = false,
    val interactionMode: InteractionModePreference = InteractionModePreference.AUTO,
    val videoEnhanceMode: VideoEnhanceMode = VideoEnhanceMode.STANDARD,
    val tmdbApiKey: String = ""
)

data class ChildLockState(
    val pin: String = "1234",
    val timerMinutes: Int = 0,
    val lockDeadlineMs: Long? = null,
    val isLocked: Boolean = false
)

data class PlayerUiState(
    val isPlaying: Boolean = false,
    val isBuffering: Boolean = false,
    val errorMessage: String? = null,
    val playerError: PlayerErrorInfo? = null,
    val videoWidth: Int = 0,
    val videoHeight: Int = 0,
    val currentPositionMs: Long = 0L,
    val durationMs: Long = 0L,
    val bufferedPositionMs: Long = 0L,
    val selectedMaxHeight: Int = 0,
    val hasMultiQualityTracks: Boolean = false,
    val availableQualities: List<VideoQualityOption> = emptyList(),
    val availableAudioTracks: List<AudioTrackOption> = emptyList(),
    val selectedAudioTrackIndex: Int = -1,
    val hdrFormatLabel: String = "",
    val isSoftwareDecoderActive: Boolean = false,
    val embeddedSubtitleTracks: List<EmbeddedSubtitleTrack> = emptyList(),
    val selectedEmbeddedSubtitleIndex: Int = -1,
    val embeddedSubtitleCues: List<String> = emptyList()
) {
    val qualityBadge: String
        get() = when {
            videoHeight >= 2160 || videoWidth >= 3840 -> "4K"
            videoHeight >= 1440 || videoWidth >= 2560 -> "2K"
            videoHeight >= 1080 || videoWidth >= 1920 -> "1080P"
            videoHeight >= 720 || videoWidth >= 1280 -> "720P"
            videoHeight > 0 -> "${videoHeight}P"
            else -> "高清"
        }

    val selectedQualityLabel: String
        get() = when {
            selectedMaxHeight == 0 && !hasMultiQualityTracks -> "原画 ($qualityBadge)"
            selectedMaxHeight == 0 -> "自动最高 ($qualityBadge)"
            selectedMaxHeight >= 2160 -> "4K 超清"
            selectedMaxHeight >= 1440 -> "2K 臻彩"
            selectedMaxHeight >= 1080 -> "1080P 蓝光"
            selectedMaxHeight >= 720 -> "720P 高清"
            selectedMaxHeight >= 540 -> "540P 标清"
            selectedMaxHeight >= 480 -> "480P 流畅"
            else -> "${selectedMaxHeight}P"
        }
}
