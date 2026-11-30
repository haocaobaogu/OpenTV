package com.opentv.app.model

enum class NavTab(val label: String, val subtitle: String) {
    LIVE("电视直播", "高清多源直播 · 极速切台与断流容灾"),
    VOD("影视点播", "GitHub 云端每日优选片源 · 融合全网秒搜与高清秒播"),
    KTV("家庭 KTV", "客厅沉浸大屏歌词 · 海量曲库实时同步"),
    SETTINGS("系统设置", "播放画质 · 云端线路仓库 · 家长童锁与版本更新");

    companion object {
        val SIDEBAR_TABS: List<NavTab> = listOf(LIVE, VOD, KTV, SETTINGS)
    }
}

enum class VodPlayerPanel {
    NONE,
    EPISODES,
    QUALITY,
    SUBTITLE_SEARCH,
    SUBTITLE_STYLE
}

enum class SettingsCategory(val label: String, val subtitle: String) {
    PLAYBACK("播放与画质", "清晰度、画面比例与倍速控制"),
    SOURCES("线路仓库", "GitHub 云端自动维护点播与直播源"),
    PARENTAL("家长与童锁", "可爱小熊儿童锁与护眼定时休息"),
    SYSTEM("系统与更新", "应用内一键更新、硬件解码自检与维护")
}

enum class AspectMode(val label: String) {
    CONTAIN("适应屏幕"),
    COVER("全屏裁切"),
    STRETCH_16_9("强制 16:9");

    fun next(): AspectMode = when (this) {
        CONTAIN -> COVER
        COVER -> STRETCH_16_9
        STRETCH_16_9 -> CONTAIN
    }
}

data class VideoQualityOption(
    val maxHeight: Int, // 0 = auto highest quality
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
    val latencyMs: Int = 0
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
    val sampleCount: Int = 0
)

data class CloudSourceManifest(
    val updatedAt: String,
    val vodSites: List<VodSite>,
    val liveSources: List<LiveSource>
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
    val episodes: List<VodEpisode>
)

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

data class KtvLyricLine(
    val timeMs: Long,
    val text: String
)

data class KtvSong(
    val id: String,
    val source: String,       // "audius" | "jamendo" | "wikimedia" | "radio"
    val title: String,
    val artist: String,
    val album: String,
    val urlId: String,        // direct full-track audio or 24h radio stream URL
    val lyricId: String,      // optional direct LRC URL (LRCLIB is queried automatically)
    val picUrl: String = "",
    val durationSec: Int = 0,
    val fallbackUrls: List<String> = emptyList(),
    val isLiveStream: Boolean = false
) {
    val sourceLabel: String
        get() = when (source) {
            "audius" -> "Audius 完整"
            "jamendo" -> "Jamendo 完整"
            "wikimedia" -> "公共乐库"
            "radio" -> "24h 电台"
            else -> source.uppercase()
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
    val selectedMaxHeight: Int = 0, // 0 = auto highest
    val hasMultiQualityTracks: Boolean = false,
    val availableQualities: List<VideoQualityOption> = emptyList(),
    val embeddedSubtitleTracks: List<EmbeddedSubtitleTrack> = emptyList(),
    val selectedEmbeddedSubtitleIndex: Int = -1, // -1 = auto, -2 = disabled, >=0 = explicit track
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
