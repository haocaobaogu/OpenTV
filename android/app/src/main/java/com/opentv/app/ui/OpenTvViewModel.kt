package com.opentv.app.ui

import android.app.Application
import android.content.Context
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.opentv.app.data.OpenTvRepository
import com.opentv.app.model.*
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.Calendar

class OpenTvViewModel(application: Application) : AndroidViewModel(application) {
    val repo = OpenTvRepository()
    private val prefs = application.getSharedPreferences("opentv_prefs_v15", Context.MODE_PRIVATE)

    private val _uiState = MutableStateFlow(
        OpenTvUiState(
            liveSources = repo.defaultLiveSources,
            vodSites = repo.defaultVodSites,
            favoriteChannelNames = loadSavedFavChannels(),
            settings = loadSavedSettings()
        )
    )
    val uiState: StateFlow<OpenTvUiState> = _uiState.asStateFlow()

    init {
        syncLive()
        startChildLockTicker()
        if (_uiState.value.settings.autoCheckUpdate) {
            checkForUpdates(silent = true)
        }
    }

    private fun loadSavedFavChannels(): Set<String> {
        return prefs.getStringSet("fav_channels", emptySet())?.toSet() ?: emptySet()
    }

    private fun saveFavChannels(set: Set<String>) {
        prefs.edit().putStringSet("fav_channels", set).apply()
    }

    private fun loadSavedSettings(): AppSettings {
        return AppSettings(
            defaultHighestQuality = prefs.getBoolean("default_highest_quality", true),
            autoPlayNextEpisode = prefs.getBoolean("auto_play_next", true),
            autoFailover = prefs.getBoolean("auto_failover", true),
            autoCheckUpdate = prefs.getBoolean("auto_check_update", true),
            aspectMode = prefs.getInt("aspect_mode", 0),
            subtitleFontScale = prefs.getInt("sub_font_scale", 1),
            subtitleLanguage = prefs.getString("sub_lang", "zh") ?: "zh",
            preferredQualityLabel = prefs.getString("quality_label", "最高画质") ?: "最高画质"
        )
    }

    private fun saveSettings(s: AppSettings) {
        prefs.edit()
            .putBoolean("default_highest_quality", s.defaultHighestQuality)
            .putBoolean("auto_play_next", s.autoPlayNextEpisode)
            .putBoolean("auto_failover", s.autoFailover)
            .putBoolean("auto_check_update", s.autoCheckUpdate)
            .putInt("aspect_mode", s.aspectMode)
            .putInt("sub_font_scale", s.subtitleFontScale)
            .putString("sub_lang", s.subtitleLanguage)
            .putString("quality_label", s.preferredQualityLabel)
            .apply()
    }

    private fun startChildLockTicker() {
        viewModelScope.launch {
            while (true) {
                delay(1000)
                val lock = _uiState.value.childLock
                val now = System.currentTimeMillis()
                if (lock.timerEndMs != null && !lock.isLocked) {
                    val rem = ((lock.timerEndMs - now) / 1000L).toInt()
                    if (rem <= 0) {
                        _uiState.update {
                            it.copy(
                                childLock = it.childLock.copy(
                                    isLocked = true,
                                    timerEndMs = null,
                                    remainingSeconds = null,
                                    lockReason = "护眼定时时间到啦，让眼睛休息一下吧"
                                )
                            )
                        }
                    } else {
                        _uiState.update {
                            it.copy(childLock = it.childLock.copy(remainingSeconds = rem))
                        }
                    }
                } else if (lock.bedtimeEnabled && !lock.isLocked) {
                    val hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
                    val inBedtime = if (lock.bedtimeStartHour > lock.bedtimeEndHour) {
                        hour >= lock.bedtimeStartHour || hour < lock.bedtimeEndHour
                    } else {
                        hour in lock.bedtimeStartHour until lock.bedtimeEndHour
                    }
                    if (inBedtime) {
                        _uiState.update {
                            it.copy(
                                childLock = it.childLock.copy(
                                    isLocked = true,
                                    lockReason = "已经是夜间休息时间啦，晚安好梦"
                                )
                            )
                        }
                    }
                }
            }
        }
    }

    fun switchTab(tab: TvTab) {
        _uiState.update {
            it.copy(
                activeTab = tab,
                isLiveFullscreen = false,
                showChannelOverlay = false,
                showMenuOverlay = false,
                showEpisodeDrawer = false,
                showSubtitleModal = false
            )
        }
        if (tab == TvTab.VOD && _uiState.value.vodItems.isEmpty()) {
            loadVodSite(_uiState.value.activeVodSiteId)
        }
        if (tab == TvTab.MUSIC && _uiState.value.musicResults.isEmpty()) {
            searchMusic("周杰伦")
        }
    }

    fun enterLiveFullscreen(channel: Channel? = null, routeIndex: Int = 0) {
        val state = _uiState.value
        val target = channel ?: state.activeChannel ?: visibleChannels().firstOrNull() ?: state.channels.firstOrNull()
        if (target == null) {
            _uiState.update { it.copy(osdNotice = "正在加载直播频道，请稍候...") }
            return
        }
        val safeRoute = routeIndex.coerceIn(0, (target.routes.size - 1).coerceAtLeast(0))
        _uiState.update {
            it.copy(
                activeTab = TvTab.LIVE,
                activeChannel = target,
                activeRouteIndex = safeRoute,
                isLiveFullscreen = true,
                showChannelOverlay = false,
                showMenuOverlay = false,
                osdNotice = "${target.name} · ${target.routes.getOrNull(safeRoute)?.label ?: "线路 1"}"
            )
        }
    }

    fun exitLiveFullscreen() {
        _uiState.update {
            it.copy(
                isLiveFullscreen = false,
                showChannelOverlay = false,
                showMenuOverlay = false
            )
        }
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
                    osdNotice = "已同步 ${channels.size} 个高清频道"
                )
            }
        }
    }

    fun toggleChannelFavorite(channelName: String) {
        val current = _uiState.value.favoriteChannelNames
        val added = !current.contains(channelName)
        val updated = if (added) current + channelName else current - channelName
        saveFavChannels(updated)
        _uiState.update {
            it.copy(
                favoriteChannelNames = updated,
                osdNotice = if (added) "★ 已收藏频道：$channelName" else "已取消收藏：$channelName"
            )
        }
    }

    fun toggleVodFavorite(item: VodItem) {
        val list = _uiState.value.favoriteVodItems
        val exists = list.any { it.name == item.name }
        val updated = if (exists) list.filterNot { it.name == item.name } else listOf(item) + list
        _uiState.update {
            it.copy(
                favoriteVodItems = updated,
                osdNotice = if (!exists) "★ 已收藏影片：${item.name}" else "已取消收藏：${item.name}"
            )
        }
    }

    fun loadVodSite(siteId: String) {
        val site = _uiState.value.vodSites.find { it.id == siteId } ?: return
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    activeVodSiteId = siteId,
                    vodFilterFavoritesOnly = false,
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

    fun setVodFavoritesFilter(onlyFav: Boolean) {
        _uiState.update { it.copy(vodFilterFavoritesOnly = onlyFav) }
    }

    fun loadMoreVodIfNeeded() {
        val state = _uiState.value
        if (state.isLoadingVod || state.isLoadingMoreVod || state.vodFilterFavoritesOnly) return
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
                    vodFilterFavoritesOnly = false,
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
                activeTab = TvTab.VOD,
                activeVodItem = item,
                activeVodRouteIndex = routeIndex,
                activeEpisodeIndex = epIndex,
                showEpisodeDrawer = false,
                activeSubtitleTitle = null,
                activeSubtitleCues = emptyList(),
                subtitleQuery = item.name,
                osdNotice = "${item.name} · ${item.routes.getOrNull(routeIndex)?.episodes?.getOrNull(epIndex)?.name.orEmpty()}"
            )
        }
    }

    fun exitVodPlayer() {
        _uiState.update {
            it.copy(
                activeVodItem = null,
                showEpisodeDrawer = false,
                showSubtitleModal = false
            )
        }
    }

    fun toggleEpisodeDrawer(show: Boolean? = null) {
        _uiState.update { it.copy(showEpisodeDrawer = show ?: !it.showEpisodeDrawer) }
    }

    fun stepEpisode(delta: Int) {
        val item = _uiState.value.activeVodItem ?: return
        val eps = item.routes.getOrNull(_uiState.value.activeVodRouteIndex)?.episodes ?: return
        if (eps.size <= 1) return
        val next = (_uiState.value.activeEpisodeIndex + delta + eps.size) % eps.size
        playVodItem(item, _uiState.value.activeVodRouteIndex, next)
    }

    fun onVodEnded() {
        val state = _uiState.value
        if (!state.settings.autoPlayNextEpisode) return
        val item = state.activeVodItem ?: return
        val eps = item.routes.getOrNull(state.activeVodRouteIndex)?.episodes ?: return
        if (state.activeEpisodeIndex + 1 < eps.size) {
            playVodItem(item, state.activeVodRouteIndex, state.activeEpisodeIndex + 1)
        }
    }

    fun selectCategory(cat: String) {
        _uiState.update { it.copy(selectedCategory = cat) }
    }

    fun selectChannel(channel: Channel, routeIndex: Int = 0) {
        _uiState.update {
            it.copy(
                activeTab = TvTab.LIVE,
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
        if (state.activeTab == TvTab.LIVE) {
            val ch = state.activeChannel ?: return
            if (ch.routes.size <= 1) return
            val next = (state.activeRouteIndex + delta + ch.routes.size) % ch.routes.size
            selectChannel(ch, next)
        } else if (state.activeTab == TvTab.VOD) {
            val item = state.activeVodItem ?: return
            if (item.routes.size <= 1) return
            val next = (state.activeVodRouteIndex + delta + item.routes.size) % item.routes.size
            playVodItem(item, next, 0)
        }
    }

    fun onPlaybackError() {
        val state = _uiState.value
        if (!state.settings.autoFailover) return
        if (state.activeTab == TvTab.LIVE) {
            val ch = state.activeChannel ?: return
            if (state.activeRouteIndex + 1 < ch.routes.size) {
                val next = state.activeRouteIndex + 1
                _uiState.update {
                    it.copy(
                        activeRouteIndex = next,
                        osdNotice = "线路 ${state.activeRouteIndex + 1} 异常，已自动切至线路 ${next + 1}"
                    )
                }
            }
        }
    }

    fun toggleChannelOverlay(show: Boolean? = null) {
        _uiState.update {
            val next = show ?: !it.showChannelOverlay
            it.copy(
                showChannelOverlay = next,
                showMenuOverlay = false
            )
        }
    }

    fun toggleMenuOverlay(show: Boolean? = null) {
        _uiState.update {
            val next = show ?: !it.showMenuOverlay
            it.copy(
                showMenuOverlay = next,
                showChannelOverlay = false
            )
        }
    }

    // --- Subtitles ---
    fun openSubtitleModal(initialQuery: String? = null) {
        val q = (initialQuery ?: _uiState.value.activeVodItem?.name ?: _uiState.value.subtitleQuery).trim()
        _uiState.update {
            it.copy(
                showSubtitleModal = true,
                showEpisodeDrawer = false,
                subtitleQuery = q,
                subtitleLang = it.settings.subtitleLanguage
            )
        }
        if (q.isNotEmpty()) {
            searchSubtitles(q, _uiState.value.settings.subtitleLanguage)
        }
    }

    fun closeSubtitleModal() {
        _uiState.update { it.copy(showSubtitleModal = false) }
    }

    fun searchSubtitles(query: String, lang: String = _uiState.value.subtitleLang) {
        val clean = query.trim()
        if (clean.isEmpty()) return
        viewModelScope.launch {
            _uiState.update { it.copy(subtitleQuery = clean, subtitleLang = lang, subtitleSearching = true) }
            val items = repo.searchSubtitles(clean, lang)
            _uiState.update { it.copy(subtitleResults = items, subtitleSearching = false) }
        }
    }

    fun applyOnlineSubtitle(item: SubtitleSearchItem) {
        viewModelScope.launch {
            _uiState.update { it.copy(osdNotice = "正在加载字幕：${item.title}...") }
            val cues = runCatching { repo.fetchAndParseSubtitle(item.downloadUrl) }.getOrDefault(emptyList())
            if (cues.isEmpty()) {
                _uiState.update { it.copy(osdNotice = "该字幕解析失败，请换一条尝试") }
            } else {
                _uiState.update {
                    it.copy(
                        activeSubtitleTitle = "${item.languageLabel} · ${item.title}",
                        activeSubtitleCues = cues,
                        subtitlesEnabled = true,
                        subtitleOffsetMs = 0L,
                        showSubtitleModal = false,
                        osdNotice = "已加载字幕（${cues.size} 条台词）"
                    )
                }
            }
        }
    }

    fun adjustSubtitleOffset(deltaMs: Long) {
        _uiState.update {
            val next = if (deltaMs == 0L) 0L else it.subtitleOffsetMs + deltaMs
            it.copy(subtitleOffsetMs = next, osdNotice = "字幕时间偏移：${next / 1000f}s")
        }
    }

    fun toggleSubtitlesEnabled() {
        _uiState.update { it.copy(subtitlesEnabled = !it.subtitlesEnabled) }
    }

    // --- Music & KTV Mode ---
    fun setMusicSubMode(subMode: MusicSubMode) {
        _uiState.update { it.copy(musicSubMode = subMode) }
        val kw = _uiState.value.musicKeyword.ifBlank { "周杰伦" }
        searchMusic(kw, preferMv = subMode == MusicSubMode.KTV)
    }

    fun searchMusic(keyword: String, preferMv: Boolean = _uiState.value.musicSubMode == MusicSubMode.KTV) {
        val kw = keyword.trim().ifEmpty { "周杰伦" }
        viewModelScope.launch {
            _uiState.update { it.copy(musicKeyword = kw, musicSearching = true) }
            val list = repo.searchMusicTracks(kw, preferMv)
            _uiState.update {
                it.copy(
                    musicResults = list,
                    musicSearching = false,
                    osdNotice = if (list.isEmpty()) "未找到相关曲目，请换关键词" else "找到 ${list.size} 首${if (preferMv) "高清 MV" else "音乐"}"
                )
            }
        }
    }

    fun playMusicTrack(track: MusicTrack, openStage: Boolean = true) {
        _uiState.update { cur ->
            val nextQueue = if (cur.musicQueue.any { it.id == track.id }) cur.musicQueue else listOf(track) + cur.musicQueue
            cur.copy(
                activeMusicTrack = track,
                musicQueue = nextQueue,
                musicFullscreenStage = openStage,
                osdNotice = "正在播放：${track.title} - ${track.artist}"
            )
        }
    }

    fun addMusicToQueue(track: MusicTrack) {
        _uiState.update { cur ->
            val exists = cur.musicQueue.any { it.id == track.id }
            val next = if (exists) cur.musicQueue else cur.musicQueue + track
            cur.copy(musicQueue = next, osdNotice = "已加入点歌队列：${track.title}")
        }
    }

    fun playNextMusic() {
        val cur = _uiState.value
        val queue = cur.musicQueue
        if (queue.isEmpty()) return
        val idx = queue.indexOfFirst { it.id == cur.activeMusicTrack?.id }
        val next = queue[(idx + 1) % queue.size]
        playMusicTrack(next, cur.musicFullscreenStage)
    }

    fun toggleKtvVocalMode() {
        _uiState.update {
            val next = !it.ktvVocalReduced
            it.copy(
                ktvVocalReduced = next,
                osdNotice = if (next) "已切换至伴唱模式" else "已切换至原唱模式"
            )
        }
    }

    fun setMusicFullscreenStage(full: Boolean) {
        _uiState.update { it.copy(musicFullscreenStage = full) }
    }

    // --- Sources & Settings ---
    fun toggleLiveSource(id: String) {
        _uiState.update {
            it.copy(liveSources = it.liveSources.map { s -> if (s.id == id) s.copy(enabled = !s.enabled) else s })
        }
        syncLive()
    }

    fun toggleVodSite(id: String) {
        _uiState.update {
            it.copy(vodSites = it.vodSites.map { s -> if (s.id == id) s.copy(enabled = !s.enabled) else s })
        }
    }

    fun selectSettingsSection(section: SettingsSection) {
        _uiState.update { it.copy(settingsSection = section) }
    }

    fun updateSettings(transform: (AppSettings) -> AppSettings, notice: String? = null) {
        val next = transform(_uiState.value.settings)
        saveSettings(next)
        _uiState.update { it.copy(settings = next, osdNotice = notice ?: it.osdNotice) }
    }

    fun resetSettings() {
        val def = AppSettings()
        saveSettings(def)
        _uiState.update { it.copy(settings = def, osdNotice = "已恢复所有默认设置") }
    }

    fun clearAllFavorites() {
        saveFavChannels(emptySet())
        _uiState.update {
            it.copy(
                favoriteChannelNames = emptySet(),
                favoriteVodItems = emptyList(),
                osdNotice = "已清空全部直播与影视收藏"
            )
        }
    }

    // --- Child Lock ---
    fun toggleChildLockModal(show: Boolean) {
        _uiState.update { it.copy(showChildLockModal = show) }
    }

    fun startChildLockTimer(minutes: Int) {
        val endMs = System.currentTimeMillis() + minutes * 60_000L
        _uiState.update {
            it.copy(
                showChildLockModal = false,
                childLock = it.childLock.copy(
                    isLocked = false,
                    timerEndMs = endMs,
                    remainingSeconds = minutes * 60
                ),
                osdNotice = "已开启护眼童锁定时：$minutes 分钟"
            )
        }
    }

    fun cancelChildLockTimer() {
        _uiState.update {
            it.copy(
                childLock = it.childLock.copy(timerEndMs = null, remainingSeconds = null),
                osdNotice = "已取消童锁倒计时"
            )
        }
    }

    fun toggleBedtimeLock() {
        _uiState.update {
            val next = !it.childLock.bedtimeEnabled
            it.copy(
                childLock = it.childLock.copy(bedtimeEnabled = next),
                osdNotice = if (next) "已开启夜间休眠锁（21:00 - 07:00）" else "已关闭夜间休眠锁"
            )
        }
    }

    fun lockNow() {
        _uiState.update {
            it.copy(
                showChildLockModal = false,
                childLock = it.childLock.copy(isLocked = true, lockReason = "护眼休息时间到啦，闭眼远眺一下吧")
            )
        }
    }

    fun unlockChildLock(extend15Min: Boolean = false) {
        val endMs = if (extend15Min) System.currentTimeMillis() + 15 * 60_000L else null
        _uiState.update {
            it.copy(
                childLock = it.childLock.copy(
                    isLocked = false,
                    timerEndMs = endMs,
                    remainingSeconds = if (extend15Min) 15 * 60 else null,
                    bedtimeEnabled = false
                ),
                osdNotice = if (extend15Min) "家长验证通过，已延长观看 15 分钟" else "家长验证通过，已解除童锁"
            )
        }
    }

    // --- Auto Update ---
    fun toggleUpdateModal(show: Boolean) {
        _uiState.update { it.copy(showUpdateModal = show) }
        if (show) checkForUpdates(silent = false)
    }

    fun checkForUpdates(silent: Boolean) {
        viewModelScope.launch {
            _uiState.update { it.copy(checkingUpdate = true) }
            val info = repo.checkGitHubUpdate("1.5.2")
            _uiState.update {
                it.copy(
                    checkingUpdate = false,
                    updateInfo = info,
                    osdNotice = when {
                        info.hasUpdate -> "发现新版本 OpenTV v${info.latestVersion}"
                        !silent -> "当前已是最新版本 OpenTV v${info.currentVersion}"
                        else -> it.osdNotice
                    }
                )
            }
        }
    }

    fun visibleChannels(): List<Channel> {
        val s = _uiState.value
        return when (s.selectedCategory) {
            "全部" -> s.channels
            "我的收藏" -> s.channels.filter { s.favoriteChannelNames.contains(it.name) }
            else -> s.channels.filter { it.category == s.selectedCategory }
        }
    }

    fun currentStreamUrl(): String? {
        val s = _uiState.value
        return when {
            s.childLock.isLocked -> null
            s.activeTab == TvTab.LIVE && s.isLiveFullscreen -> s.activeChannel?.routes?.getOrNull(s.activeRouteIndex)?.url
            s.activeTab == TvTab.VOD -> s.activeVodItem?.routes?.getOrNull(s.activeVodRouteIndex)?.episodes?.getOrNull(s.activeEpisodeIndex)?.url
            s.activeTab == TvTab.MUSIC -> s.activeMusicTrack?.streamUrl
            else -> null
        }
    }
}
