package com.opentv.app.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.opentv.app.data.OpenTvRepository
import com.opentv.app.model.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class OpenTvViewModel : ViewModel() {
    private val repo = OpenTvRepository()

    private val _uiState = MutableStateFlow(
        OpenTvUiState(
            liveSources = repo.defaultLiveSources,
            vodSites = repo.defaultVodSites
        )
    )
    val uiState: StateFlow<OpenTvUiState> = _uiState.asStateFlow()

    init {
        syncLive()
    }

    fun syncLive() {
        viewModelScope.launch {
            _uiState.update { it.copy(isSyncingLive = true, osdNotice = "正在自动同步最新直播源...") }
            val (channels, categories) = repo.syncLiveSources(_uiState.value.liveSources)
            val current = _uiState.value.activeChannel
            val next = channels.find { it.name == current?.name } ?: channels.firstOrNull()
            _uiState.update {
                it.copy(
                    isSyncingLive = false,
                    channels = channels,
                    categories = categories,
                    activeChannel = next,
                    activeRouteIndex = 0,
                    osdNotice = "已同步 ${channels.size} 个频道"
                )
            }
        }
    }

    fun switchMode(mode: TvMode) {
        _uiState.update {
            it.copy(
                mode = mode,
                showMenuOverlay = false,
                showChannelOverlay = false,
                showVodBrowser = mode == TvMode.VOD && it.activeVodItem == null
            )
        }
        if (mode == TvMode.VOD && _uiState.value.vodItems.isEmpty()) {
            loadVodSite(_uiState.value.activeVodSiteId)
        }
    }

    fun loadVodSite(siteId: String) {
        val site = _uiState.value.vodSites.find { it.id == siteId } ?: return
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    activeVodSiteId = siteId,
                    isLoadingVod = true,
                    isLoadingMoreVod = false,
                    vodKeyword = "",
                    vodPage = 1,
                    vodPageCount = 1
                )
            }
            val result = repo.fetchVodList(site, page = 1)
            _uiState.update {
                it.copy(
                    vodItems = result.items,
                    vodPage = result.page,
                    vodPageCount = result.pageCount,
                    isLoadingVod = false
                )
            }
        }
    }

    fun loadMoreVodIfNeeded() {
        val state = _uiState.value
        if (state.isLoadingVod || state.isLoadingMoreVod) return
        if (state.vodKeyword.isNotBlank()) return
        if (state.vodPage >= state.vodPageCount) return
        val site = state.vodSites.find { it.id == state.activeVodSiteId } ?: return
        val nextPage = state.vodPage + 1

        viewModelScope.launch {
            _uiState.update { it.copy(isLoadingMoreVod = true) }
            val result = repo.fetchVodList(site, page = nextPage)
            _uiState.update { cur ->
                if (cur.activeVodSiteId != site.id || cur.vodKeyword.isNotBlank()) {
                    cur.copy(isLoadingMoreVod = false)
                } else {
                    val seen = cur.vodItems.mapTo(HashSet(cur.vodItems.size)) { "${it.siteName}_${it.vodId}" }
                    val fresh = result.items.filter { seen.add("${it.siteName}_${it.vodId}") }
                    cur.copy(
                        vodItems = cur.vodItems + fresh,
                        vodPage = result.page,
                        vodPageCount = result.pageCount,
                        isLoadingMoreVod = false
                    )
                }
            }
        }
    }

    fun searchVod(keyword: String) {
        val kw = keyword.trim()
        if (kw.isEmpty()) return
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    vodKeyword = kw,
                    isLoadingVod = true,
                    isLoadingMoreVod = false,
                    vodPage = 1,
                    vodPageCount = 1
                )
            }
            val list = repo.searchVodAcrossSites(_uiState.value.vodSites, kw)
            _uiState.update { it.copy(vodItems = list, isLoadingVod = false) }
        }
    }

    fun playVodItem(item: VodItem, routeIndex: Int = 0, epIndex: Int = 0) {
        _uiState.update {
            it.copy(
                mode = TvMode.VOD,
                activeVodItem = item,
                activeVodRouteIndex = routeIndex,
                activeEpisodeIndex = epIndex,
                showVodBrowser = false,
                osdNotice = "${item.name} · ${item.routes.getOrNull(routeIndex)?.episodes?.getOrNull(epIndex)?.name.orEmpty()}"
            )
        }
    }

    fun stepEpisode(delta: Int) {
        val item = _uiState.value.activeVodItem ?: return
        val eps = item.routes.getOrNull(_uiState.value.activeVodRouteIndex)?.episodes ?: return
        if (eps.size <= 1) return
        val next = (_uiState.value.activeEpisodeIndex + delta + eps.size) % eps.size
        playVodItem(item, _uiState.value.activeVodRouteIndex, next)
    }

    fun selectCategory(cat: String) {
        _uiState.update { it.copy(selectedCategory = cat) }
    }

    fun selectChannel(channel: Channel, routeIndex: Int = 0) {
        _uiState.update {
            it.copy(
                mode = TvMode.LIVE,
                activeChannel = channel,
                activeRouteIndex = routeIndex.coerceIn(0, (channel.routes.size - 1).coerceAtLeast(0)),
                showChannelOverlay = false,
                osdNotice = "${channel.name} · ${channel.routes.getOrNull(routeIndex)?.label ?: "线路 1"}"
            )
        }
    }

    fun stepChannel(delta: Int) {
        val list = visibleChannels()
        if (list.isEmpty()) return
        val cur = list.indexOfFirst { it.id == _uiState.value.activeChannel?.id }
        val next = if (cur == -1) 0 else (cur + delta + list.size) % list.size
        selectChannel(list[next], 0)
    }

    fun stepRoute(delta: Int) {
        val state = _uiState.value
        if (state.mode == TvMode.LIVE) {
            val ch = state.activeChannel ?: return
            if (ch.routes.size <= 1) return
            val next = (state.activeRouteIndex + delta + ch.routes.size) % ch.routes.size
            selectChannel(ch, next)
        } else {
            val item = state.activeVodItem ?: return
            if (item.routes.size <= 1) return
            val next = (state.activeVodRouteIndex + delta + item.routes.size) % item.routes.size
            playVodItem(item, next, 0)
        }
    }

    fun onPlaybackError() {
        val state = _uiState.value
        if (state.mode == TvMode.LIVE) {
            val ch = state.activeChannel ?: return
            if (state.activeRouteIndex + 1 < ch.routes.size) {
                val next = state.activeRouteIndex + 1
                _uiState.update {
                    it.copy(
                        activeRouteIndex = next,
                        osdNotice = "线路 ${state.activeRouteIndex + 1} 失败，已自动切至线路 ${next + 1}"
                    )
                }
            }
        }
    }

    fun toggleChannelOverlay(show: Boolean? = null) {
        _uiState.update { it.copy(showChannelOverlay = show ?: !it.showChannelOverlay, showMenuOverlay = false) }
    }

    fun toggleMenuOverlay(show: Boolean? = null) {
        _uiState.update { it.copy(showMenuOverlay = show ?: !it.showMenuOverlay, showChannelOverlay = false) }
    }

    fun toggleVodBrowser(show: Boolean) {
        _uiState.update { it.copy(showVodBrowser = show) }
    }

    fun toggleLiveSource(id: String) {
        _uiState.update {
            it.copy(liveSources = it.liveSources.map { s -> if (s.id == id) s.copy(enabled = !s.enabled) else s })
        }
        syncLive()
    }

    fun visibleChannels(): List<Channel> {
        val s = _uiState.value
        return if (s.selectedCategory == "全部") s.channels else s.channels.filter { it.category == s.selectedCategory }
    }

    fun currentStreamUrl(): String? {
        val s = _uiState.value
        return if (s.mode == TvMode.LIVE) {
            s.activeChannel?.routes?.getOrNull(s.activeRouteIndex)?.url
        } else {
            s.activeVodItem?.routes?.getOrNull(s.activeVodRouteIndex)?.episodes?.getOrNull(s.activeEpisodeIndex)?.url
        }
    }
}
