package com.opentv.app.model

enum class TvMode { LIVE, VOD }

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

data class OpenTvUiState(
    val mode: TvMode = TvMode.LIVE,
    val isSyncingLive: Boolean = true,
    val channels: List<Channel> = emptyList(),
    val categories: List<String> = emptyList(),
    val selectedCategory: String = "全部",
    val activeChannel: Channel? = null,
    val activeRouteIndex: Int = 0,
    val liveSources: List<LiveSource> = emptyList(),
    val vodSites: List<VodSite> = emptyList(),
    val activeVodSiteId: String = "vod-liangzi",
    val vodKeyword: String = "",
    val vodItems: List<VodItem> = emptyList(),
    val vodPage: Int = 1,
    val vodPageCount: Int = 1,
    val isLoadingVod: Boolean = false,
    val isLoadingMoreVod: Boolean = false,
    val activeVodItem: VodItem? = null,
    val activeVodRouteIndex: Int = 0,
    val activeEpisodeIndex: Int = 0,
    val showChannelOverlay: Boolean = false,
    val showMenuOverlay: Boolean = false,
    val showVodBrowser: Boolean = false,
    val osdNotice: String? = null
)
