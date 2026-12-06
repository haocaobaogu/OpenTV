package com.opentv.app.model

enum class NavTab(val label: String, val subtitle: String) {
    LIVE("电视直播", "高清多源直播 · 极速切台与断流容灾"),
    VOD("影视点播", "GitHub 云端每日优选片源 · 融合全网秒搜与高清秒播"),
    FM("FM 电台", "全国热门广播电台 · 调频刻度与定时助眠"),
    FAVORITES("我的收藏", "电视直播 · 影视电影 · FM 电台一站式收藏与直达播放"),
    SETTINGS("系统设置", "播放画质 · 云端线路仓库 · 家长童锁与版本更新");

    companion object {
        val SIDEBAR_TABS: List<NavTab> = listOf(LIVE, VOD, FM, FAVORITES, SETTINGS)
    }
}

enum class VodPlayerPanel {
    NONE,
    EPISODES,
    SOURCES,
    QUALITY,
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
}

data class VideoQualityOption(
    val maxHeight: Int,
    val label: String,
    val detail: String = ""
)

data class SubtitleCue(
    val startMs: Long,
    val endMs: Long,
    val text: String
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
    val logoUrl: String = ""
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
    val playable: Boolean = false
) {
    val qualityTier: String
        get() = when {
            width >= 3200 || height >= 1800 -> "4K"
            width >= 1800 || height >= 1000 -> "1080P"
            width >= 1200 || height >= 680 -> "720P"
            width > 0 || height > 0 -> "标清"
            else -> ""
        }

    val bitrateLabel: String
        get() = when {
            bitrateKbps >= 1000 -> String.format(java.util.Locale.US, "%.1fM", bitrateKbps / 1000f)
            bitrateKbps > 0 -> "${bitrateKbps}K"
            else -> ""
        }

    val qualityScore: Int
        get() {
            if (!playable) return -1
            val resScore = when {
                width >= 3200 || height >= 1800 -> 4000
                width >= 1800 || height >= 1000 -> 3000
                width >= 1200 || height >= 680 -> 2000
                width > 0 || height > 0 -> 1000
                else -> 500
            }
            val hevcBoost = if (codec.contains("HEVC", ignoreCase = true) || codec.contains("H265", ignoreCase = true)) 1.25f else 1.0f
            val bitrateScore = ((bitrateKbps * hevcBoost).toInt() / 12).coerceIn(0, 900)
            val latencyPenalty = (latencyMs / 25).coerceIn(0, 300)
            return resScore + bitrateScore - latencyPenalty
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
    val subtitleStyle: SubtitleStyleSettings = SubtitleStyleSettings()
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
    val videoWidth: Int = 0,
    val videoHeight: Int = 0,
    val currentPositionMs: Long = 0L,
    val durationMs: Long = 0L,
    val bufferedPositionMs: Long = 0L,
    val selectedMaxHeight: Int = 0,
    val hasMultiQualityTracks: Boolean = false,
    val availableQualities: List<VideoQualityOption> = emptyList(),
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
