package com.opentv.app.model

enum class TvTab(val label: String) {
    LIVE("电视直播"),
    VOD("影视点播"),
    MUSIC("音乐模式"),
    SOURCES("线路仓库"),
    SETTINGS("设置")
}

enum class MusicSubMode(val label: String) {
    PLAYER("播放音乐模式"),
    KTV("KTV 模式")
}

enum class SettingsSection(val label: String, val desc: String) {
    PLAYBACK("播放与画质", "最高画质锁定、画面比例与自动连播"),
    SUBTITLES("字幕与搜索", "语言偏好、字号样式与在线搜字幕"),
    NETWORK("网络与电视源", "断流自动换源与频道源管理"),
    CHILD_LOCK("家长与儿童锁", "护眼定时锁屏、夜间休眠与验证"),
    SYSTEM("系统与更新", "自动检查更新、清理收藏与恢复默认")
}

data class LiveSource(
    val id: String,
    val name: String,
    val url: String,
    val enabled: Boolean = true
)

data class ChannelRoute(
    val url: String,
    val sourceName: String,
    val label: String
)

data class Channel(
    val id: String,
    val name: String,
    val category: String,
    val routes: List<ChannelRoute>
)

data class VodSite(
    val id: String,
    val name: String,
    val api: String,
    val enabled: Boolean = true
)

data class VodEpisode(
    val name: String,
    val url: String
)

data class VodRoute(
    val name: String,
    val isM3u8: Boolean,
    val episodes: List<VodEpisode>
)

data class VodItem(
    val vodId: String,
    val siteName: String,
    val name: String,
    val remarks: String,
    val typeName: String,
    val year: String,
    val routes: List<VodRoute>
)

data class VodPageResult(
    val items: List<VodItem>,
    val page: Int,
    val pageCount: Int
)

data class MusicTrack(
    val id: String,
    val title: String,
    val artist: String,
    val streamUrl: String,
    val isMv: Boolean = false,
    val sourceLabel: String = "高清音源",
    val lyrics: List<String> = emptyList()
)

data class SubtitleSearchItem(
    val id: String,
    val title: String,
    val languageLabel: String,
    val downloadUrl: String,
    val source: String
)

data class SubtitleCue(
    val startMs: Long,
    val endMs: Long,
    val text: String
)

data class AppSettings(
    val defaultHighestQuality: Boolean = true,
    val autoPlayNextEpisode: Boolean = true,
    val autoFailover: Boolean = true,
    val autoCheckUpdate: Boolean = true,
    val aspectMode: Int = 0, // 0=自适应, 1=铺满全屏, 2=16:9
    val subtitleFontScale: Int = 1, // 0=标准, 1=大号, 2=超大
    val subtitleLanguage: String = "zh",
    val preferredQualityLabel: String = "最高画质"
)

data class ChildLockState(
    val isLocked: Boolean = false,
    val timerEndMs: Long? = null,
    val remainingSeconds: Int? = null,
    val bedtimeEnabled: Boolean = false,
    val bedtimeStartHour: Int = 21,
    val bedtimeEndHour: Int = 7,
    val lockReason: String = "护眼休息时间到啦"
)

data class UpdateInfo(
    val currentVersion: String = "1.5.0",
    val latestVersion: String = "1.5.0",
    val hasUpdate: Boolean = false,
    val releaseName: String = "OpenTV v1.5.0",
    val downloadUrl: String = "https://github.com/haocaobaogu/OpenTV/releases/latest",
    val notes: String = ""
)

data class FavoriteBurstState(
    val title: String,
    val added: Boolean,
    val timestamp: Long
)

data class OpenTvUiState(
    val activeTab: TvTab = TvTab.LIVE,
    // Live TV
    val isSyncingLive: Boolean = true,
    val channels: List<Channel> = emptyList(),
    val categories: List<String> = emptyList(),
    val selectedCategory: String = "全部",
    val activeChannel: Channel? = null,
    val activeRouteIndex: Int = 0,
    val showChannelOverlay: Boolean = false,
    val showMenuOverlay: Boolean = false,
    val favoriteChannelNames: Set<String> = emptySet(),
    // VOD
    val liveSources: List<LiveSource> = emptyList(),
    val vodSites: List<VodSite> = emptyList(),
    val activeVodSiteId: String = "vod-modu",
    val vodFilterFavoritesOnly: Boolean = false,
    val vodKeyword: String = "",
    val vodItems: List<VodItem> = emptyList(),
    val favoriteVodItems: List<VodItem> = emptyList(),
    val vodPage: Int = 1,
    val vodPageCount: Int = 1,
    val isLoadingVod: Boolean = false,
    val isLoadingMoreVod: Boolean = false,
    val activeVodItem: VodItem? = null,
    val activeVodRouteIndex: Int = 0,
    val activeEpisodeIndex: Int = 0,
    val showEpisodeDrawer: Boolean = false,
    // Subtitles
    val showSubtitleModal: Boolean = false,
    val subtitleQuery: String = "",
    val subtitleLang: String = "zh",
    val subtitleSearching: Boolean = false,
    val subtitleResults: List<SubtitleSearchItem> = emptyList(),
    val activeSubtitleTitle: String? = null,
    val activeSubtitleCues: List<SubtitleCue> = emptyList(),
    val subtitlesEnabled: Boolean = true,
    val subtitleOffsetMs: Long = 0L,
    // Music / KTV
    val musicSubMode: MusicSubMode = MusicSubMode.PLAYER,
    val musicKeyword: String = "",
    val musicSearching: Boolean = false,
    val musicResults: List<MusicTrack> = emptyList(),
    val musicQueue: List<MusicTrack> = emptyList(),
    val activeMusicTrack: MusicTrack? = null,
    val ktvVocalReduced: Boolean = false,
    val musicFullscreenStage: Boolean = false,
    // Settings, Child Lock, Updates
    val settingsSection: SettingsSection = SettingsSection.PLAYBACK,
    val settings: AppSettings = AppSettings(),
    val childLock: ChildLockState = ChildLockState(),
    val showChildLockModal: Boolean = false,
    val updateInfo: UpdateInfo = UpdateInfo(),
    val checkingUpdate: Boolean = false,
    val showUpdateModal: Boolean = false,
    // Feedback & Animations
    val favoriteBurst: FavoriteBurstState? = null,
    val osdNotice: String? = null
)
