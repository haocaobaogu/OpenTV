package com.opentv.app.ui

import android.app.Application
import android.os.SystemClock
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.opentv.app.OpenTvApplication
import com.opentv.app.core.di.AppContainer
import com.opentv.app.core.drama.DramaApiException
import com.opentv.app.core.drama.DramaChannel
import com.opentv.app.core.drama.DramaFavoriteRecord
import com.opentv.app.core.drama.DramaItem
import com.opentv.app.core.drama.DramaState
import com.opentv.app.core.drama.DramaWatchRecord
import com.opentv.app.core.media.TmdbMediaResolver
import com.opentv.app.core.search.PinyinUtils
import com.opentv.app.data.OpenTvRepository
import com.opentv.app.data.TvDiagnostics
import com.opentv.app.data.VodStreamProber
import com.opentv.app.model.AppSettings
import com.opentv.app.model.AspectMode
import com.opentv.app.model.ChildLockState
import com.opentv.app.model.DeviceDiagnostics
import com.opentv.app.model.DoubanHotShelf
import com.opentv.app.model.EpgNowNext
import com.opentv.app.model.FmStation
import com.opentv.app.model.LiveChannel
import com.opentv.app.model.LiveSource
import com.opentv.app.model.NavTab
import com.opentv.app.model.PlayerUiState
import com.opentv.app.model.SettingsCategory
import com.opentv.app.model.SubtitleCue
import com.opentv.app.model.SubtitleSearchItem
import com.opentv.app.model.SubtitleStyleSettings
import com.opentv.app.model.UpdateInfo
import com.opentv.app.model.VodCategory
import com.opentv.app.model.VodFavoriteRecord
import com.opentv.app.model.VodFeedbackKind
import com.opentv.app.model.VodItem
import com.opentv.app.model.VodPlayerPanel
import com.opentv.app.model.VodQuickFeedback
import com.opentv.app.model.VodSite
import com.opentv.app.model.VodStreamProbeResult
import com.opentv.app.model.VodWatchRecord
import com.opentv.app.player.DoubleBackExitGuard
import com.opentv.app.player.PlaybackMode
import com.opentv.app.player.SubtitleParser
import com.opentv.app.player.TvPlayerController
import com.opentv.app.ui.search.UnifiedSearchScope
import com.opentv.app.ui.search.UnifiedSearchState
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

enum class HoldFavoriteEndResult { SHORT_PRESS, HOLD_CANCELLED, HOLD_COMPLETED }

data class HoldFavoriteHudState(
    val visible: Boolean = false,
    val holdSessionId: Int = 0,
    val durationMs: Int = 2720,
    val completed: Boolean = false,
    val isAdding: Boolean = true,
    val targetTitle: String = ""
)

data class OpenTvUiState(
    val activeTab: NavTab = NavTab.LIVE,
    val isTopNavFocused: Boolean = false,
    val topNavFocusRequestToken: Int = 0,
    val contentFocusRequestToken: Int = 0,

    val liveSources: List<LiveSource> = emptyList(),
    val channels: List<LiveChannel> = emptyList(),
    val selectedCategory: String = "全部",
    val previewLiveChannelId: String? = null,
    val favoriteChannelIds: Set<String> = emptySet(),
    val lastWatchedChannelId: String? = null,
    val isSyncingLive: Boolean = false,
    val isSyncingVod: Boolean = false,
    val liveFetchedAt: String = "",
    val liveStreamCount: Int = 0,
    val activeLiveChannel: LiveChannel? = null,
    val activeLiveRouteIdx: Int = 0,
    val isFullscreenLive: Boolean = false,
    val showLiveDrawer: Boolean = false,
    val showLiveMenu: Boolean = false,
    val showOsd: Boolean = false,
    val isLiveToolbarFocused: Boolean = false,
    val isLiveSearchOpen: Boolean = false,
    val liveSearchQuery: String = "",

    val vodSites: List<VodSite> = emptyList(),
    val activeVodSiteId: String = "",
    val vodCategories: List<VodCategory> = emptyList(),
    val activeVodTypeId: String = "",
    val vodItems: List<VodItem> = emptyList(),
    val doubanShelves: List<DoubanHotShelf> = emptyList(),
    val doubanHotItems: List<VodItem> = emptyList(),
    val isLoadingDoubanHot: Boolean = false,
    val spotlightVodId: String? = null,
    val vodPage: Int = 1,
    val vodPageCount: Int = 1,
    val isLoadingVod: Boolean = false,
    val isLoadingMoreVod: Boolean = false,
    val isVodSearchOpen: Boolean = false,
    val isVodSourcePickerOpen: Boolean = false,
    val vodSearchAggregateMode: Boolean = true,
    val vodSearchQuery: String = "",
    val submittedVodSearch: String = "",
    val vodSearchSiteFilter: String = "全部",
    val vodSearchResults: List<VodItem> = emptyList(),
    val isSearchingVod: Boolean = false,
    val recentSearches: List<String> = emptyList(),

    val selectedVodItem: VodItem? = null,
    val selectedVodBackdropUrl: String = "",
    val selectedVodVariants: List<VodItem> = emptyList(),
    val isSearchingVodVariants: Boolean = false,
    val vodVariantProbes: Map<String, VodStreamProbeResult> = emptyMap(),
    val isProbingVodQuality: Boolean = false,
    val activeVodEpisodeIdx: Int = 0,
    val vodHistory: List<VodWatchRecord> = emptyList(),
    val vodFavorites: List<VodFavoriteRecord> = emptyList(),
    val isFullscreenVod: Boolean = false,
    val isVodToolbarFocused: Boolean = false,
    val activeVodPanel: VodPlayerPanel = VodPlayerPanel.NONE,
    val vodQuickFeedback: VodQuickFeedback? = null,
    val subtitleSearchQuery: String = "",
    val subtitleSearchResults: List<SubtitleSearchItem> = emptyList(),
    val isSearchingSubtitles: Boolean = false,
    val isLoadingSubtitle: Boolean = false,
    val activeExternalSubtitle: SubtitleSearchItem? = null,
    val externalSubtitleCues: List<SubtitleCue> = emptyList(),
    val subtitleOffsetMs: Long = 0L,

    val fmQuery: String = "",
    val fmCategory: String = "全部",
    val fmLocalProvince: String = "",
    val fmLocalStations: List<FmStation> = emptyList(),
    val isFmSearchOpen: Boolean = false,
    val fmStations: List<FmStation> = OpenTvRepository.BUILTIN_FM_STATIONS,
    val fmOnlineStations: List<FmStation> = emptyList(),
    val fmFavoriteIds: Set<String> = emptySet(),
    val activeFmStation: FmStation? = null,
    val activeFmRouteIdx: Int = 0,
    val isSearchingFm: Boolean = false,
    val fmErrorMessage: String? = null,
    val fmHeroStationId: String? = null,
    val fmSleepMinutes: Int = 0,
    val fmSleepRemainingSec: Int = 0,

    val settingsCategory: SettingsCategory = SettingsCategory.PLAYBACK,
    val settings: AppSettings = AppSettings(),
    val childLock: ChildLockState = ChildLockState(),
    val showChildLockModal: Boolean = false,
    val showExitConfirmDialog: Boolean = false,
    val showUpdateDialog: Boolean = false,
    val updateInfo: UpdateInfo? = null,
    val checkingUpdate: Boolean = false,
    val isDownloadingUpdate: Boolean = false,
    val updateDownloadPercent: Int = 0,
    val updateDownloadText: String = "",
    val downloadedApkPath: String? = null,
    val diagnostics: DeviceDiagnostics? = null,
    val toastMessage: String? = null,
    val drama: DramaState = DramaState()
) {
    val vodHasMore: Boolean
        get() = vodPage < vodPageCount
}

class OpenTvViewModel(application: Application) : AndroidViewModel(application) {

    private val container: AppContainer =
        (application as? OpenTvApplication)?.container ?: AppContainer(application)
    private val repo = container.repository
    private val dramaRepo = container.dramaRepository
    private val liveRouteRacer = container.liveRouteRacer
    private val epgRepo = container.epgRepository
    private val _uiState = MutableStateFlow(OpenTvUiState())
    val uiState: StateFlow<OpenTvUiState> = _uiState.asStateFlow()

    private val _activeLiveEpg = MutableStateFlow<EpgNowNext?>(null)
    val activeLiveEpg: StateFlow<EpgNowNext?> = _activeLiveEpg.asStateFlow()

    private val _numericChannelBuffer = MutableStateFlow("")
    val numericChannelBuffer: StateFlow<String> = _numericChannelBuffer.asStateFlow()

    private val _unifiedSearchState = MutableStateFlow(UnifiedSearchState())
    val unifiedSearchState: StateFlow<UnifiedSearchState> = _unifiedSearchState.asStateFlow()

    private val _settingsState = MutableStateFlow(AppSettings())
    val settingsState: StateFlow<AppSettings> = _settingsState.asStateFlow()

    private var unifiedVodSearchJob: Job? = null
    private var hasBootstrappedVod = false
    private var hasBootstrappedDrama = false
    private var hasBootstrappedFm = false

    val playerController: TvPlayerController = TvPlayerController(
        context = application,
        onStreamFatalError = { reason -> handlePlaybackError(reason) },
        onPlaybackEnded = { handlePlaybackEnded() },
        onStreamReady = { handleStreamReady() },
        onFrequentRebuffer = { handleFrequentLiveRebuffer() },
        onVideoSizeResolved = { w, h -> handleVideoSizeResolved(w, h) }
    )

    val playerState: StateFlow<PlayerUiState> = playerController.state

    private val _fmSleepRemainingSec = MutableStateFlow(0)
    val fmSleepRemainingSec: StateFlow<Int> = _fmSleepRemainingSec.asStateFlow()

    private val _holdFavoriteHud = MutableStateFlow(HoldFavoriteHudState())
    val holdFavoriteHud: StateFlow<HoldFavoriteHudState> = _holdFavoriteHud.asStateFlow()

    private var toastJob: Job? = null
    private var holdFavoriteJob: Job? = null
    private var holdFavoriteSessionCounter: Int = 0
    private var holdFavoriteCompleted: Boolean = false
    private var holdFavoriteVisualShown: Boolean = false
    private var vodQuickFeedbackJob: Job? = null
    private var osdHideJob: Job? = null
    private var zapDebounceJob: Job? = null
    private var liveRaceJob: Job? = null
    private var epgLookupJob: Job? = null
    private var numericZapJob: Job? = null
    private var liveStartedAtMs: Long = 0L
    private var childLockTickerJob: Job? = null
    private var vodProgressSaveJob: Job? = null
    private var vodLoadJob: Job? = null
    private var vodProbeJob: Job? = null
    private var vodVariantSearchJob: Job? = null
    private var vodVariantPreloadJob: Job? = null
    private var vodQualityProbeJob: Job? = null
    private var userManuallyPickedDetailVariant: Boolean = false
    private var vodSearchJob: Job? = null
    private var spotlightDebounceJob: Job? = null
    private var vodSyncJob: Job? = null
    private var liveSyncJob: Job? = null
    private var startupCloudRetryJob: Job? = null
    private var hasCloudVodLoaded: Boolean = false
    private var hasRetriedStartupCloudSync: Boolean = false
    private var subtitleSearchJob: Job? = null
    private var subtitleDownloadJob: Job? = null
    private var fmSearchJob: Job? = null
    private var fmLocalJob: Job? = null
    private var fmSleepJob: Job? = null
    private var scheduledRefreshJob: Job? = null
    private var dramaLoadJob: Job? = null
    private var dramaSearchJob: Job? = null
    private var dramaDetailJob: Job? = null
    private var dramaResolveJob: Job? = null
    private var dramaPreloadJob: Job? = null
    private val healthyLiveRouteMap = HashMap<String, Int>()
    private var failedLiveChannelId: String? = null
    private val failedLiveRouteIndices = HashSet<Int>()
    private val failedVodSiteIds = HashSet<String>()
    private val backExitGuard = DoubleBackExitGuard(minRepeatIntervalMs = 250L, confirmWindowMs = 3000L)

    init {
        viewModelScope.launch {
            val loaded = withContext(Dispatchers.IO) {
                repo.migrateLegacyPrefsIfNeeded()
                coroutineScope {
                    val settingsDef = async { repo.loadSettingsAsync() }
                    val sourcesDef = async { repo.loadLiveSources() }
                    val cachedChannelsDef = async { repo.loadCachedLiveChannelsAsync() }
                    val favsDef = async { repo.loadFavoritesAsync() }
                    val fmFavsDef = async { repo.loadFmFavoritesAsync() }
                    val pinDef = async { repo.loadChildLockPinAsync() }
                    val lastChDef = async { repo.loadLastLiveChannelIdAsync() }
                    val vodHistDef = async { repo.loadVodHistoryAsync() }
                    val vodFavsDef = async { repo.loadVodFavoritesAsync() }
                    val dramaFavsDef = async { dramaRepo.loadFavorites() }
                    val searchHistDef = async { repo.loadSearchHistoryAsync() }
                    val disabledVodDef = async { repo.loadDisabledVodSiteIds() }
                    val cachedVodDef = async { repo.loadCachedVodSites() }
                    val hasCloudSyncedDef = async { repo.hasSyncedCloudSources() }
                    val diagDef = async { TvDiagnostics.collectDiagnostics() }

                    val cachedVodSites = cachedVodDef.await()
                    val hasCloudSynced = hasCloudSyncedDef.await()
                    val vodSites = mergeVodSites(
                        cloudSites = cachedVodSites,
                        disabledVodIds = disabledVodDef.await()
                    )
                    val cachedCh = cachedChannelsDef.await()
                    val lastId = lastChDef.await()
                    val initialCh = cachedCh.find { it.id == lastId } ?: cachedCh.firstOrNull()
                    val rawSettings = settingsDef.await()
                    val loadedSettings = if (rawSettings.aspectMode == AspectMode.CINEMA_21_9) {
                        rawSettings.copy(aspectMode = AspectMode.CONTAIN)
                    } else {
                        rawSettings
                    }
                    val loadedSources = sourcesDef.await()
                    val loadedFavs = favsDef.await()
                    val loadedFmFavs = fmFavsDef.await()
                    val loadedPin = pinDef.await()
                    val loadedVodHist = vodHistDef.await()
                    val loadedVodFavs = vodFavsDef.await()
                    val loadedDramaFavs = dramaFavsDef.await()
                    val loadedSearchHist = searchHistDef.await()
                    val loadedActiveVodSite = vodSites.firstOrNull { it.enabled } ?: vodSites.firstOrNull()
                    val loadedDiag = diagDef.await()

                    object {
                        val settings = loadedSettings
                        val sources = loadedSources
                        val channels = cachedCh
                        val initialChannel = initialCh
                        val favs = loadedFavs
                        val fmFavs = loadedFmFavs
                        val pin = loadedPin
                        val lastCh = lastId
                        val vodHist = loadedVodHist
                        val vodFavs = loadedVodFavs
                        val dramaFavs = loadedDramaFavs
                        val searchHist = loadedSearchHist
                        val vodSites = vodSites
                        val activeVodSite = loadedActiveVodSite
                        val hasCloudVodCache = hasCloudSynced && cachedVodSites.isNotEmpty()
                        val diag = loadedDiag
                    }
                }
            }

            hasCloudVodLoaded = loaded.hasCloudVodCache
            _settingsState.value = loaded.settings
            playerController.setLoudnessBalanceEnabled(loaded.settings.loudnessBalance)
            playerController.setAutoFrameRateEnabled(loaded.settings.afrEnabled)
            playerController.setAudioPassthroughEnabled(loaded.settings.audioPassthrough)
            playerController.setUdpxyBaseUrl(loaded.settings.udpxyBaseUrl)
            playerController.setVideoEnhanceMode(loaded.settings.videoEnhanceMode)

            _uiState.update {
                it.copy(
                    settings = loaded.settings,
                    liveSources = loaded.sources,
                    channels = loaded.channels,
                    activeLiveChannel = it.activeLiveChannel ?: loaded.initialChannel,
                    previewLiveChannelId = it.previewLiveChannelId ?: loaded.initialChannel?.id,
                    vodSites = loaded.vodSites,
                    activeVodSiteId = loaded.activeVodSite?.id.orEmpty(),
                    favoriteChannelIds = loaded.favs,
                    fmFavoriteIds = loaded.fmFavs,
                    lastWatchedChannelId = loaded.lastCh,
                    vodHistory = loaded.vodHist,
                    vodFavorites = loaded.vodFavs,
                    drama = it.drama.copy(
                        favorites = loaded.dramaFavs,
                        favoriteIds = loaded.dramaFavs.map { f -> f.seriesId }.toSet()
                    ),
                    recentSearches = loaded.searchHist,
                    childLock = ChildLockState(pin = loaded.pin),
                    diagnostics = loaded.diag
                )
            }

            // Priority 1: Always sync cloud live & VOD sources via GitHub proxy acceleration on boot
            syncLiveChannels(force = true, silent = true, isStartupBoot = true)
            syncVodSites(force = true, silent = true, isStartupBoot = true)
            startScheduledUpstreamRefreshLoop()

            // Background EPG + staggered lazy prewarm after first frame settles
            launch(Dispatchers.IO) {
                delay(1800L)
                runCatching { epgRepo.syncIfStale() }
                _uiState.value.activeLiveChannel?.let { ch -> refreshLiveEpg(ch) }
            }
            launch {
                delay(3500L)
                ensureVodBootstrapped()
            }
            if (loaded.settings.autoCheckUpdate) {
                launch {
                    delay(6500L)
                    checkForUpdate(silent = true)
                }
            }
        }

        viewModelScope.launch {
            playerController.state
                .map { it.isPlaying }
                .distinctUntilChanged()
                .collect { playing ->
                    val st = _uiState.value
                    if (
                        playing &&
                        st.showOsd &&
                        !st.showLiveDrawer &&
                        !st.showLiveMenu &&
                        st.activeVodPanel == VodPlayerPanel.NONE &&
                        osdHideJob?.isActive != true
                    ) {
                        revealOsd(2500L)
                    }
                }
        }
    }

    private fun ensureVodBootstrapped() {
        if (hasBootstrappedVod) return
        hasBootstrappedVod = true
        if (!_uiState.value.isSyncingVod && !hasCloudVodLoaded) {
            syncVodSites(force = false, silent = true)
        }
        loadDoubanHot()
        if (_uiState.value.vodItems.isEmpty() && !_uiState.value.isLoadingVod) {
            val sites = _uiState.value.vodSites
            val active = sites.find { it.id == _uiState.value.activeVodSiteId && it.enabled }
                ?: sites.firstOrNull { it.enabled }
                ?: sites.firstOrNull()
            active?.let { loadVodBySite(it, typeId = "") }
        }
    }

    private fun scheduleStartupCloudRetry() {
        if (hasRetriedStartupCloudSync || startupCloudRetryJob?.isActive == true) return
        hasRetriedStartupCloudSync = true
        startupCloudRetryJob = viewModelScope.launch {
            delay(3_000L)
            TvDiagnostics.log("SYNC", "Retrying startup cloud source sync after network settle")
            syncLiveChannels(force = true, silent = true)
            syncVodSites(force = true, silent = true)
        }
    }

    private fun ensureFmBootstrapped() {
        if (hasBootstrappedFm) return
        hasBootstrappedFm = true
        ensureLocalProvinceFmLoaded()
    }

    private fun startScheduledUpstreamRefreshLoop() {
        scheduledRefreshJob?.cancel()
        scheduledRefreshJob = viewModelScope.launch {
            while (true) {
                val now = System.currentTimeMillis()
                val nextSlot = OpenTvRepository.nextUpstreamSlotMs(now)
                val waitMs = (nextSlot - now).coerceAtLeast(60_000L)
                TvDiagnostics.log("SCHED", "Next 04:25/16:25 refresh check in ${waitMs / 60_000L} min")
                delay(waitMs)
                syncLiveChannels(force = true, silent = true)
                syncVodSites(force = true, silent = true)
            }
        }
    }

    private fun normalizeVodApiKey(api: String): String =
        api.trim().lowercase().removePrefix("https://").removePrefix("http://").trimEnd('/')

    private fun mergeVodSites(
        cloudSites: List<VodSite>,
        disabledVodIds: Set<String>
    ): List<VodSite> {
        // Cloud manifest sites are the authoritative default; CURATED_EXTRA_VOD_SITES is strictly offline fallback.
        val sourceList = if (cloudSites.isNotEmpty()) cloudSites else OpenTvRepository.CURATED_EXTRA_VOD_SITES
        val seenKeys = mutableSetOf<String>()
        val seenRoots = mutableSetOf<String>()
        val result = mutableListOf<VodSite>()
        for (site in sourceList) {
            if (OpenTvRepository.isUnsafeContent("${site.id} ${site.name} ${site.api}")) continue
            val key = normalizeVodApiKey(site.api)
            val rootHost = OpenTvRepository.canonicalVodRootHost(site.api)
            if (key.isNotEmpty() && seenKeys.add(key) && (rootHost.isEmpty() || seenRoots.add(rootHost))) {
                result.add(site.copy(enabled = site.id !in disabledVodIds))
            }
        }
        if (result.isNotEmpty() && result.none { it.enabled }) {
            result[0] = result[0].copy(enabled = true)
        }
        return result
    }

    fun syncCloudSources(silent: Boolean = false) {
        syncLiveChannels(force = true, silent = silent)
        syncVodSites(force = true, silent = silent)
    }

    fun toggleVodSite(siteId: String) {
        val current = _uiState.value.vodSites
        val target = current.find { it.id == siteId } ?: return
        val enabledCount = current.count { it.enabled }
        if (target.enabled && enabledCount <= 1) {
            showToast("请至少保留一个启用的点播源")
            return
        }
        val willEnable = !target.enabled
        val next = current.map { if (it.id == siteId) it.copy(enabled = willEnable) else it }
        repo.saveDisabledVodSiteIds(next.filterNot { it.enabled }.map { it.id }.toSet())
        val nextActiveId = if (_uiState.value.activeVodSiteId == siteId && !willEnable) {
            next.firstOrNull { it.enabled }?.id ?: _uiState.value.activeVodSiteId
        } else {
            _uiState.value.activeVodSiteId
        }
        val activeChanged = nextActiveId != _uiState.value.activeVodSiteId
        _uiState.update { st ->
            st.copy(
                vodSites = next,
                activeVodSiteId = nextActiveId,
                vodSearchResults = if (!willEnable) st.vodSearchResults.filterNot { it.siteId == siteId } else st.vodSearchResults
            )
        }
        if (activeChanged) {
            next.find { it.id == nextActiveId }?.let { loadVodBySite(it, typeId = "") }
        }
        showToast(if (willEnable) "已启用「${target.name}」" else "已停用「${target.name}」")
    }

    fun setTopNavFocused(focused: Boolean) {
        if (_uiState.value.isTopNavFocused != focused) {
            _uiState.update { it.copy(isTopNavFocused = focused) }
        }
    }

    fun requestTopNavFocus() {
        _uiState.update {
            it.copy(
                isTopNavFocused = true,
                topNavFocusRequestToken = it.topNavFocusRequestToken + 1
            )
        }
    }

    fun returnFocusToContent() {
        _uiState.update {
            it.copy(
                isTopNavFocused = false,
                contentFocusRequestToken = it.contentFocusRequestToken + 1
            )
        }
    }

    fun selectTab(tab: NavTab, focusContent: Boolean = true) {
        backExitGuard.reset()
        val prevState = _uiState.value
        if (prevState.isFullscreenLive || prevState.isFullscreenVod || prevState.drama.isFullscreen) {
            exitFullscreenPlayer()
        }
        if (tab != NavTab.LIVE && prevState.activeFmStation == null) {
            loadedLiveUrl = null
            playerController.stop()
        }
        _uiState.update {
            it.copy(
                activeTab = tab,
                isTopNavFocused = !focusContent,
                contentFocusRequestToken = if (focusContent) it.contentFocusRequestToken + 1 else it.contentFocusRequestToken,
                selectedVodItem = null,
                selectedVodVariants = emptyList(),
                isLiveSearchOpen = false,
                liveSearchQuery = "",
                isVodSearchOpen = false,
                isVodSourcePickerOpen = false,
                isFmSearchOpen = false,
                drama = it.drama.copy(
                    isSearchOpen = false,
                    selectedDrama = null,
                    detail = null,
                    detailError = null,
                    isFullscreen = false,
                    showEpisodeDrawer = false,
                    showQualityDrawer = false
                ),
                showChildLockModal = false,
                showExitConfirmDialog = false,
                showUpdateDialog = false
            )
        }
        if (tab == NavTab.VOD || tab == NavTab.FAVORITES) {
            ensureVodBootstrapped()
        }
        if (tab == NavTab.DRAMA) {
            bootstrapDramaIfNeeded()
        }
        if (tab == NavTab.FM) {
            ensureFmBootstrapped()
        }
        if (tab == NavTab.SETTINGS) {
            refreshDiagnostics()
        }
    }

    fun openChildLockModal() {
        _uiState.update { it.copy(showChildLockModal = true, showExitConfirmDialog = false) }
    }

    fun closeChildLockModal() {
        _uiState.update { it.copy(showChildLockModal = false) }
    }

    fun dismissExitConfirmDialog() {
        _uiState.update { it.copy(showExitConfirmDialog = false) }
    }

    fun showToast(msg: String, durationMs: Long = 2400L) {
        toastJob?.cancel()
        _uiState.update { it.copy(toastMessage = msg) }
        toastJob = viewModelScope.launch {
            delay(durationMs)
            _uiState.update { it.copy(toastMessage = null) }
        }
    }

    fun revealOsd(durationMs: Long = 5000L) {
        osdHideJob?.cancel()
        _uiState.update { it.copy(showOsd = true) }
        osdHideJob = viewModelScope.launch {
            delay(durationMs)
            if (playerController.state.value.isBuffering) {
                playerController.state.first { !it.isBuffering }
                delay(1200L)
            }
            val st = _uiState.value
            val paused = !playerController.state.value.isPlaying
            if (!paused && !st.showLiveDrawer && !st.showLiveMenu && st.activeVodPanel == VodPlayerPanel.NONE &&
                !st.drama.showEpisodeDrawer && !st.drama.showQualityDrawer
            ) {
                _uiState.update { it.copy(showOsd = false, isVodToolbarFocused = false, isLiveToolbarFocused = false) }
            }
        }
    }

    fun hideOsd() {
        backExitGuard.reset()
        osdHideJob?.cancel()
        _uiState.update { it.copy(showOsd = false, isVodToolbarFocused = false, isLiveToolbarFocused = false) }
    }

    fun focusLiveToolbar() {
        _uiState.update { it.copy(isLiveToolbarFocused = true, showOsd = true) }
        revealOsd(7000L)
    }

    fun blurLiveToolbar() {
        _uiState.update { it.copy(isLiveToolbarFocused = false) }
    }

    fun focusVodToolbar() {
        _uiState.update { it.copy(isVodToolbarFocused = true) }
        revealOsd(7500L)
    }

    fun blurVodToolbar() {
        _uiState.update { it.copy(isVodToolbarFocused = false) }
    }

    fun showVodQuickFeedback(kind: VodFeedbackKind, detail: String = "", durationMs: Long = 850L) {
        vodQuickFeedbackJob?.cancel()
        _uiState.update { it.copy(vodQuickFeedback = VodQuickFeedback(kind, detail)) }
        vodQuickFeedbackJob = viewModelScope.launch {
            delay(durationMs)
            _uiState.update { it.copy(vodQuickFeedback = null) }
        }
    }

    fun toggleVodPlayPauseWithFeedback() {
        val wasPlaying = playerController.state.value.isPlaying
        playerController.togglePlayPause()
        showVodQuickFeedback(
            kind = if (wasPlaying) VodFeedbackKind.PAUSE else VodFeedbackKind.PLAY,
            durationMs = if (wasPlaying) 500L else 420L
        )
        revealOsd(4200L)
    }

    fun selectSettingsCategory(cat: SettingsCategory) {
        _uiState.update { it.copy(settingsCategory = cat) }
        if (cat == SettingsCategory.SYSTEM) {
            refreshDiagnostics()
        }
    }

    fun focusPreviewChannel(channelId: String) {
        if (_uiState.value.previewLiveChannelId != channelId) {
            _uiState.update { it.copy(previewLiveChannelId = channelId) }
        }
    }

    fun focusSpotlightVod(vodId: String) {
        if (_uiState.value.spotlightVodId == vodId) return
        spotlightDebounceJob?.cancel()
        if (_uiState.value.spotlightVodId == null) {
            _uiState.update { it.copy(spotlightVodId = vodId) }
            return
        }
        spotlightDebounceJob = viewModelScope.launch {
            delay(180L)
            _uiState.update { it.copy(spotlightVodId = vodId) }
        }
    }

    fun openLiveSearch() {
        _uiState.update {
            it.copy(
                isLiveSearchOpen = true,
                isTopNavFocused = false
            )
        }
    }

    fun updateLiveSearchQuery(query: String) {
        _uiState.update { it.copy(liveSearchQuery = query) }
    }

    fun closeLiveSearch() {
        _uiState.update {
            it.copy(
                isLiveSearchOpen = false,
                liveSearchQuery = "",
                contentFocusRequestToken = it.contentFocusRequestToken + 1
            )
        }
    }

    fun openContextualSearch() {
        if (_uiState.value.activeTab == NavTab.DRAMA) {
            openDramaSearch()
        } else {
            openUnifiedSearch()
        }
    }

    fun openUnifiedSearch() {
        ensureVodBootstrapped()
        _uiState.update { it.copy(isTopNavFocused = false) }
        _unifiedSearchState.update { it.copy(isOpen = true) }
    }

    fun closeUnifiedSearch() {
        unifiedVodSearchJob?.cancel()
        _unifiedSearchState.update { it.copy(isOpen = false, isSearchingVod = false) }
        _uiState.update { it.copy(contentFocusRequestToken = it.contentFocusRequestToken + 1) }
    }

    fun setUnifiedSearchScope(scope: UnifiedSearchScope) {
        _unifiedSearchState.update { it.copy(scope = scope) }
    }

    fun clearUnifiedSearch() {
        unifiedVodSearchJob?.cancel()
        _unifiedSearchState.update {
            it.copy(
                query = "",
                submittedQuery = "",
                isSearchingVod = false,
                liveMatches = emptyList(),
                fmMatches = emptyList(),
                vodMatches = emptyList()
            )
        }
    }

    fun updateUnifiedSearchQuery(query: String) {
        val clean = query.trim()
        val st = _uiState.value
        val liveMatches = if (clean.isEmpty()) emptyList() else {
            st.channels.filter { PinyinUtils.matchesQuery(it.name, clean) || it.number.toString() == clean }.take(30)
        }
        val allFm = (st.fmStations + st.fmLocalStations + st.fmOnlineStations).distinctBy { it.id }
        val fmMatches = if (clean.isEmpty()) emptyList() else {
            allFm.filter {
                PinyinUtils.matchesQuery(it.name, clean) ||
                    it.region.contains(clean, ignoreCase = true) ||
                    it.frequencyLabel.contains(clean, ignoreCase = true)
            }.take(24)
        }
        _unifiedSearchState.update {
            it.copy(
                query = query,
                liveMatches = liveMatches,
                fmMatches = fmMatches
            )
        }
    }

    fun submitUnifiedSearch(keyword: String) {
        val clean = keyword.trim()
        if (clean.isEmpty()) {
            clearUnifiedSearch()
            return
        }
        if (OpenTvRepository.isUnsafeContent(clean)) {
            showToast("当前关键词受内容安全策略保护，请换个关键词试试")
            return
        }
        updateUnifiedSearchQuery(clean)
        val nextRecent = (listOf(clean) + _uiState.value.recentSearches.filterNot { it == clean }).take(12)
        viewModelScope.launch(Dispatchers.IO) { repo.saveSearchHistoryAsync(nextRecent) }
        _uiState.update { it.copy(recentSearches = nextRecent) }

        unifiedVodSearchJob?.cancel()
        unifiedVodSearchJob = viewModelScope.launch {
            _unifiedSearchState.update {
                it.copy(
                    query = clean,
                    submittedQuery = clean,
                    isSearchingVod = true,
                    vodMatches = emptyList()
                )
            }
            val accumulated = mutableListOf<VodItem>()
            val seenIds = HashSet<String>()
            repo.searchVodStreaming(_uiState.value.vodSites, clean, page = 1).collect { batch ->
                var added = false
                for (item in batch.items) {
                    if (seenIds.add(item.id)) {
                        accumulated.add(item)
                        added = true
                    }
                }
                if (added) {
                    val snapshot = accumulated.toList()
                    _unifiedSearchState.update { it.copy(vodMatches = snapshot) }
                }
            }
            _unifiedSearchState.update { it.copy(isSearchingVod = false) }
        }
    }

    fun openVodSearch() {
        _uiState.update {
            it.copy(
                isVodSearchOpen = true,
                isVodSourcePickerOpen = false,
                isTopNavFocused = false
            )
        }
    }

    fun closeVodSearch() {
        vodSearchJob?.cancel()
        _uiState.update {
            it.copy(
                isVodSearchOpen = false,
                vodSearchQuery = "",
                submittedVodSearch = "",
                vodSearchSiteFilter = "全部",
                vodSearchResults = emptyList(),
                isSearchingVod = false,
                contentFocusRequestToken = it.contentFocusRequestToken + 1
            )
        }
    }

    fun openVodSourcePicker() {
        _uiState.update { it.copy(isVodSourcePickerOpen = true) }
    }

    fun closeVodSourcePicker() {
        _uiState.update { it.copy(isVodSourcePickerOpen = false) }
    }

    fun setVodSearchAggregateMode(enabled: Boolean) {
        _uiState.update { it.copy(vodSearchAggregateMode = enabled) }
    }
    fun updateVodSearchQuery(q: String) {
        _uiState.update { it.copy(vodSearchQuery = q) }
    }

    fun selectVodSearchSiteFilter(siteName: String) {
        _uiState.update { it.copy(vodSearchSiteFilter = siteName) }
    }

    fun clearVodSearch() {
        vodSearchJob?.cancel()
        _uiState.update {
            it.copy(
                vodSearchQuery = "",
                submittedVodSearch = "",
                vodSearchSiteFilter = "全部",
                vodSearchResults = emptyList(),
                isSearchingVod = false
            )
        }
    }

    fun removeSearchHistoryItem(keyword: String) {
        val next = _uiState.value.recentSearches.filterNot { it == keyword }
        repo.saveSearchHistory(next)
        _uiState.update { it.copy(recentSearches = next) }
    }

    fun clearSearchHistory() {
        repo.clearSearchHistory()
        _uiState.update { it.copy(recentSearches = emptyList()) }
        showToast("已清空搜索历史")
    }

    fun searchVod(keyword: String) {
        vodSearchJob?.cancel()
        val clean = keyword.trim()
        if (clean.isEmpty()) {
            clearVodSearch()
            return
        }
        if (OpenTvRepository.isUnsafeContent(clean)) {
            showToast("当前关键词受内容安全策略保护，请换个影视名称试试")
            return
        }
        val nextRecent = (listOf(clean) + _uiState.value.recentSearches.filterNot { it == clean }).take(12)
        repo.saveSearchHistory(nextRecent)
        vodSearchJob = viewModelScope.launch {
            _uiState.update {
                it.copy(
                    isVodSearchOpen = true,
                    vodSearchQuery = clean,
                    submittedVodSearch = clean,
                    vodSearchSiteFilter = "全部",
                    vodSearchResults = emptyList(),
                    recentSearches = nextRecent,
                    isSearchingVod = true
                )
            }
            val accumulated = mutableListOf<VodItem>()
            val seenIds = HashSet<String>()
            repo.searchVodStreaming(_uiState.value.vodSites, clean, page = 1).collect { batch ->
                var added = false
                for (item in batch.items) {
                    if (seenIds.add(item.id)) {
                        accumulated.add(item)
                        added = true
                    }
                }
                if (added) {
                    val snapshot = accumulated.toList()
                    _uiState.update { it.copy(vodSearchResults = snapshot) }
                }
            }
            _uiState.update { it.copy(isSearchingVod = false) }
            if (accumulated.isEmpty()) {
                showToast("未找到「$clean」相关影视")
            }
        }
    }

    fun syncLiveChannels(
        force: Boolean = false,
        silent: Boolean = false,
        isStartupBoot: Boolean = false
    ) {
        if (!force && _uiState.value.isSyncingLive) return
        liveSyncJob?.cancel()
        liveSyncJob = viewModelScope.launch {
            _uiState.update { it.copy(isSyncingLive = true) }

            val cacheSnapshot = withContext(Dispatchers.IO) {
                val ch = repo.loadCachedLiveChannelsAsync()
                val at = repo.liveCacheTimestampMs()
                val rawCachedSources = repo.loadCachedLiveSources()
                val synced = repo.hasSyncedCloudSources()
                val hasBadSources = rawCachedSources.any {
                    it.id == OpenTvRepository.DEFAULT_LIVE_SOURCE_ID ||
                        OpenTvRepository.isBloatedMvLiveSource(it.name, it.url)
                }
                object {
                    val channels: List<LiveChannel> = ch
                    val timestamp: Long = at
                    val dirty: Boolean = hasBadSources
                    val cloudSynced: Boolean = synced
                }
            }
            val cachedChannels = cacheSnapshot.channels
            val cachedAtMs = cacheSnapshot.timestamp
            val dirtyLiveCache = cacheSnapshot.dirty
            val syncedBefore = cacheSnapshot.cloudSynced

            val cacheFresh = cachedChannels.isNotEmpty() &&
                syncedBefore &&
                !dirtyLiveCache &&
                !OpenTvRepository.isCacheStaleForSchedule(cachedAtMs)
            if (cachedChannels.isNotEmpty() && _uiState.value.channels.isEmpty()) {
                val availableCats = buildAvailableCategories(cachedChannels, _uiState.value.favoriteChannelIds)
                val resumed = cachedChannels.find { it.id == _uiState.value.lastWatchedChannelId }
                    ?: cachedChannels.firstOrNull()
                val fetchedAt = if (cachedAtMs > 0L) {
                    java.text.SimpleDateFormat("MM-dd HH:mm", java.util.Locale.CHINA)
                        .format(java.util.Date(cachedAtMs))
                } else ""
                val streamCount = cachedChannels.sumOf { it.routes.size }
                _uiState.update {
                    it.copy(
                        channels = cachedChannels,
                        selectedCategory = if (it.selectedCategory in availableCats) it.selectedCategory else "全部",
                        activeLiveChannel = resumed,
                        previewLiveChannelId = it.previewLiveChannelId ?: resumed?.id,
                        liveFetchedAt = fetchedAt,
                        liveStreamCount = streamCount
                    )
                }
            }
            if (!force && cacheFresh) {
                _uiState.update { it.copy(isSyncingLive = false) }
                return@launch
            }

            val sourcesFresh = syncedBefore &&
                !dirtyLiveCache &&
                !OpenTvRepository.isCacheStaleForSchedule(repo.liveSourcesCacheTimestampMs())
            val declared = if (force || !sourcesFresh) {
                repo.fetchNiubihuLiveSourcesPublic(force = force)
            } else emptyList()
            val resolvedSources = withContext(Dispatchers.IO) {
                if (declared.isNotEmpty()) {
                    val merged = repo.mergeLiveSourcesWithBuiltins(declared)
                    repo.saveCachedLiveSources(merged)
                    merged
                } else {
                    repo.loadLiveSources()
                }
            }
            if (resolvedSources.none { it.enabled }) {
                _uiState.update { it.copy(isSyncingLive = false) }
                TvDiagnostics.log("SYNC", "No enabled live sources — keeping cached channels")
                if (!silent) showToast("没有启用的直播源")
                return@launch
            }

            val (channels, updatedSources) = repo.syncLiveSources(resolvedSources)
            if (channels.isEmpty()) {
                _uiState.update { it.copy(liveSources = updatedSources, isSyncingLive = false) }
                TvDiagnostics.log("SYNC", "Live sync returned 0 channels — keeping cached channels")
                if (isStartupBoot) scheduleStartupCloudRetry()
                if (!silent) showToast("直播源拉取失败，已保留本地缓存")
                return@launch
            }
            withContext(Dispatchers.IO) {
                repo.saveCachedLiveChannelsAsync(channels)
                repo.saveCachedLiveSources(updatedSources)
                repo.markCloudSourcesSynced()
            }
            val streamCount = updatedSources.filter { it.enabled }.sumOf { it.lastCount }
            val fetchedAt = java.text.SimpleDateFormat("MM-dd HH:mm", java.util.Locale.CHINA)
                .format(java.util.Date())
            val availableCats = buildAvailableCategories(channels, _uiState.value.favoriteChannelIds)
            val nextCat = if (_uiState.value.selectedCategory in availableCats) {
                _uiState.value.selectedCategory
            } else {
                "全部"
            }
            val curActiveId = _uiState.value.activeLiveChannel?.id
            val resumedChannel = channels.find { it.id == curActiveId }
                ?: channels.find { it.id == _uiState.value.lastWatchedChannelId }
                ?: channels.firstOrNull()
            _uiState.update {
                it.copy(
                    channels = channels,
                    liveSources = updatedSources,
                    selectedCategory = nextCat,
                    activeLiveChannel = resumedChannel,
                    previewLiveChannelId = channels.find { ch -> ch.id == it.previewLiveChannelId }?.id ?: resumedChannel?.id,
                    isSyncingLive = false,
                    liveFetchedAt = fetchedAt,
                    liveStreamCount = streamCount
                )
            }
            val postState = _uiState.value
            if (resumedChannel != null &&
                postState.activeTab == NavTab.LIVE &&
                !postState.isFullscreenLive &&
                !postState.isFullscreenVod
            ) {
                val curLoaded = loadedLiveUrl
                val playbackHealthy = curLoaded != null &&
                    curLoaded in resumedChannel.routes &&
                    playerState.value.errorMessage == null &&
                    playerState.value.isPlaying
                if (!playbackHealthy) {
                    previewLiveInLobby(resumedChannel, 0)
                }
            }
            if (!silent) showToast("已同步 ${channels.size} 个高清直播频道")
        }
    }

    fun selectCategory(category: String) {
        _uiState.update { it.copy(selectedCategory = category) }
    }

    fun syncVodSites(
        force: Boolean = false,
        silent: Boolean = true,
        isStartupBoot: Boolean = false
    ) {
        if (!force && _uiState.value.isSyncingVod) return
        if (force) vodSyncJob?.cancel()

        vodSyncJob = viewModelScope.launch {
            val (cached, cloudSyncedBefore) = withContext(Dispatchers.IO) {
                repo.loadCachedVodSites() to repo.hasSyncedCloudSources()
            }
            val cacheFresh = cached.isNotEmpty() &&
                cloudSyncedBefore &&
                !OpenTvRepository.isCacheStaleForSchedule(repo.vodCacheTimestampMs())
            if (!force && cacheFresh) {
                TvDiagnostics.log(
                    "VOD_CACHE",
                    "Hit: ${cached.size} sites, age=${repo.vodCacheAgeMs() / 60000L}min"
                )
                return@launch
            }

            _uiState.update { it.copy(isSyncingVod = true) }
            val (fastSites, fromCloudManifest) = repo.fetchCloudVodSitesFast(force = force)
            if (fastSites.isNotEmpty()) {
                val disabled = withContext(Dispatchers.IO) { repo.loadDisabledVodSiteIds() }
                // Preserve cloud manifest's quality ranking when fetched from manifest.json;
                // only pre-sort by local cached latency for raw 1.json fallback.
                val preRanked = if (fromCloudManifest) {
                    fastSites
                } else {
                    val cachedLatency = cached.associate { it.id to it.latencyMs }
                    fastSites
                        .map { s -> cachedLatency[s.id]?.let { lat -> s.copy(latencyMs = lat) } ?: s }
                        .sortedBy { if (it.latencyMs > 0) it.latencyMs else Int.MAX_VALUE }
                }
                val mergedFast = mergeVodSites(cloudSites = preRanked, disabledVodIds = disabled)
                withContext(Dispatchers.IO) {
                    repo.saveCachedVodSites(mergedFast)
                    repo.markCloudSourcesSynced()
                }
                val prevActive = _uiState.value.activeVodSiteId
                val preferCloudDefault = !hasCloudVodLoaded
                val nextActive = if (preferCloudDefault) {
                    mergedFast.firstOrNull { it.enabled } ?: mergedFast.firstOrNull()
                } else {
                    mergedFast.find { it.id == prevActive && it.enabled }
                        ?: mergedFast.firstOrNull { it.enabled }
                        ?: mergedFast.firstOrNull()
                }
                hasCloudVodLoaded = true
                _uiState.update {
                    it.copy(
                        vodSites = mergedFast,
                        activeVodSiteId = nextActive?.id ?: it.activeVodSiteId,
                        isSyncingVod = false
                    )
                }
                val curState = _uiState.value
                val shouldRefreshCatalog = curState.vodItems.isEmpty() ||
                    nextActive?.id != prevActive ||
                    (!curState.isFullscreenVod && curState.submittedVodSearch.isBlank())
                if (nextActive != null && shouldRefreshCatalog) {
                    val targetTypeId = if (nextActive.id == prevActive) curState.activeVodTypeId else ""
                    loadVodBySite(nextActive, typeId = targetTypeId)
                }
                TvDiagnostics.log("VOD_STORE", "Cloud loaded ${mergedFast.size} VOD sites (manifest=$fromCloudManifest); probing latencies in background")
                if (!silent) showToast("已同步云端 ${mergedFast.size} 个点播源")

                // Phase 2: Non-blocking background probe to refresh local latency & filter dead sites
                vodProbeJob?.cancel()
                vodProbeJob = viewModelScope.launch {
                    val probed = repo.probeAndRankVodSites(fastSites)
                    if (probed.isNotEmpty()) {
                        val orderedProbed = if (fromCloudManifest) {
                            val latencyById = probed.associate { it.id to it.latencyMs }
                            val updated = fastSites.map { s -> s.copy(latencyMs = latencyById[s.id] ?: s.latencyMs) }
                            updated.filter { it.latencyMs > 0 } + updated.filter { it.latencyMs <= 0 }
                        } else {
                            probed
                        }
                        val latestDisabled = withContext(Dispatchers.IO) {
                            repo.saveCachedVodSites(orderedProbed)
                            repo.loadDisabledVodSiteIds()
                        }
                        val mergedRanked = mergeVodSites(cloudSites = orderedProbed, disabledVodIds = latestDisabled)
                        val cur = _uiState.value
                        val keepActive = mergedRanked.find { it.id == cur.activeVodSiteId && it.enabled }
                            ?: mergedRanked.firstOrNull { it.enabled }
                            ?: mergedRanked.firstOrNull()
                        _uiState.update {
                            it.copy(
                                vodSites = mergedRanked,
                                activeVodSiteId = keepActive?.id ?: it.activeVodSiteId
                            )
                        }
                        if (keepActive != null && _uiState.value.vodItems.isEmpty() && !_uiState.value.isLoadingVod) {
                            loadVodBySite(keepActive, typeId = "")
                        }
                    }
                }
            } else {
                _uiState.update { it.copy(isSyncingVod = false) }
                TvDiagnostics.log("VOD_STORE", "Cloud VOD sync empty — keeping cached sites")
                if (isStartupBoot) scheduleStartupCloudRetry()
                if (!silent) showToast("点播源拉取失败，已保留本地缓存")
            }
        }
    }

    fun buildAvailableCategories(
        channels: List<LiveChannel> = _uiState.value.channels,
        favorites: Set<String> = _uiState.value.favoriteChannelIds
    ): List<String> {
        val cats = LinkedHashSet<String>()
        cats.add("全部")
        cats.add("我的收藏")
        OpenTvRepository.CATEGORY_ORDER.forEach { cat ->
            if (channels.any { it.category == cat }) cats.add(cat)
        }
        channels.forEach { cats.add(it.category) }
        return cats.toList()
    }

    fun filteredChannels(): List<LiveChannel> {
        val st = _uiState.value
        return when (st.selectedCategory) {
            "全部" -> st.channels
            "我的收藏" -> st.channels.filter { it.id in st.favoriteChannelIds }
            else -> st.channels.filter { it.category == st.selectedCategory }
        }
    }

    private var loadedLiveUrl: String? = null

    fun previewLiveInLobby(channel: LiveChannel, routeIdx: Int = -1) {
        val st = _uiState.value
        if (st.activeTab != NavTab.LIVE || st.isFullscreenLive || st.isFullscreenVod) return
        val resolvedIdx = if (routeIdx >= 0) routeIdx else preferredLiveRouteIdx(channel)
        val safeIdx = resolvedIdx.coerceIn(0, (channel.routes.size - 1).coerceAtLeast(0))
        if (failedLiveChannelId != channel.id) {
            failedLiveChannelId = channel.id
            failedLiveRouteIndices.clear()
        }
        val url = channel.routes.getOrNull(safeIdx) ?: return
        val currentUri = playerController.exoPlayer.currentMediaItem?.localConfiguration?.uri?.toString()
        val pbState = playerController.exoPlayer.playbackState
        val playerActive = pbState == androidx.media3.common.Player.STATE_BUFFERING ||
            pbState == androidx.media3.common.Player.STATE_READY
        val alreadyLoaded = st.activeLiveChannel?.id == channel.id &&
            st.activeLiveRouteIdx == safeIdx &&
            loadedLiveUrl == url &&
            currentUri == url &&
            playerActive &&
            playerState.value.errorMessage == null
        if (alreadyLoaded) return

        loadedLiveUrl = url
        liveStartedAtMs = SystemClock.elapsedRealtime()
        _uiState.update {
            it.copy(
                activeLiveChannel = channel,
                previewLiveChannelId = channel.id,
                activeLiveRouteIdx = safeIdx
            )
        }
        playerController.play(
            url = url,
            isLive = true,
            highestQuality = st.settings.highestQuality,
            playbackRate = 1.0f,
            headers = channel.headers
        )
        refreshLiveEpg(channel)
        prewarmAdjacentLive(channel)
    }

    fun enterLiveFullscreen(channel: LiveChannel) {
        val st = _uiState.value
        val expectedUrl = channel.routes.getOrNull(st.activeLiveRouteIdx)
        val currentUri = playerController.exoPlayer.currentMediaItem?.localConfiguration?.uri?.toString()
        val pbState = playerController.exoPlayer.playbackState
        val playerActive = pbState == androidx.media3.common.Player.STATE_BUFFERING ||
            pbState == androidx.media3.common.Player.STATE_READY
        val alreadyPreviewing = st.activeLiveChannel?.id == channel.id &&
            expectedUrl != null &&
            loadedLiveUrl == expectedUrl &&
            currentUri == expectedUrl &&
            playerActive &&
            playerState.value.errorMessage == null
        if (alreadyPreviewing) {
            backExitGuard.reset()
            repo.saveLastLiveChannelId(channel.id)
            _uiState.update {
                it.copy(
                    lastWatchedChannelId = channel.id,
                    isFullscreenLive = true,
                    isFullscreenVod = false,
                    showLiveDrawer = false,
                    showLiveMenu = false,
                    activeVodPanel = VodPlayerPanel.NONE
                )
            }
            revealOsd(5000L)
        } else {
            playLiveChannel(channel, if (st.activeLiveChannel?.id == channel.id) st.activeLiveRouteIdx else 0)
        }
    }

    fun playLiveChannel(
        channel: LiveChannel,
        routeIdx: Int = -1,
        keepDrawerOpen: Boolean = false
    ) {
        backExitGuard.reset()
        zapDebounceJob?.cancel()
        val resolvedIdx = if (routeIdx >= 0) routeIdx else preferredLiveRouteIdx(channel)
        val safeIdx = resolvedIdx.coerceIn(0, (channel.routes.size - 1).coerceAtLeast(0))
        if (failedLiveChannelId != channel.id) {
            failedLiveChannelId = channel.id
            failedLiveRouteIndices.clear()
        }
        val url = channel.routes.getOrNull(safeIdx) ?: return
        loadedLiveUrl = url
        liveStartedAtMs = SystemClock.elapsedRealtime()
        repo.saveLastLiveChannelId(channel.id)
        _uiState.update {
            it.copy(
                activeLiveChannel = channel,
                previewLiveChannelId = channel.id,
                lastWatchedChannelId = channel.id,
                activeLiveRouteIdx = safeIdx,
                isFullscreenLive = true,
                isFullscreenVod = false,
                isLiveToolbarFocused = false,
                isLiveSearchOpen = false,
                liveSearchQuery = "",
                showLiveDrawer = if (keepDrawerOpen) it.showLiveDrawer else false,
                showLiveMenu = false,
                activeVodPanel = VodPlayerPanel.NONE
            )
        }
        if (routeIdx < 0 && channel.routes.size > 1) {
            liveRaceJob?.cancel()
            liveRaceJob = viewModelScope.launch {
                val winnerIdx = liveRouteRacer.pickBestRouteIndex(channel, _uiState.value.settings.udpxyBaseUrl)
                val winUrl = channel.routes.getOrNull(winnerIdx) ?: url
                loadedLiveUrl = winUrl
                liveStartedAtMs = SystemClock.elapsedRealtime()
                _uiState.update { cur ->
                    if (cur.activeLiveChannel?.id == channel.id) cur.copy(activeLiveRouteIdx = winnerIdx) else cur
                }
                playerController.play(
                    url = winUrl,
                    isLive = true,
                    highestQuality = _uiState.value.settings.highestQuality,
                    playbackRate = 1.0f,
                    headers = channel.headers
                )
            }
        } else {
            playerController.play(
                url = url,
                isLive = true,
                highestQuality = _uiState.value.settings.highestQuality,
                playbackRate = 1.0f,
                headers = channel.headers
            )
        }
        refreshLiveEpg(channel)
        prewarmAdjacentLive(channel)
        revealOsd(4200L)
    }

    private fun refreshLiveEpg(channel: LiveChannel) {
        epgLookupJob?.cancel()
        epgLookupJob = viewModelScope.launch {
            _activeLiveEpg.value = epgRepo.getNowNext(channel.name)
        }
    }

    private fun prewarmAdjacentLive(channel: LiveChannel) {
        val list = filteredChannels().ifEmpty { _uiState.value.channels }
        val idx = list.indexOfFirst { it.id == channel.id }
        if (idx >= 0) {
            viewModelScope.launch(Dispatchers.IO) {
                liveRouteRacer.prewarmAdjacentChannels(list, idx, _uiState.value.settings.udpxyBaseUrl)
            }
        }
    }

    fun pushNumericChannelDigit(digit: Int) {
        if (digit !in 0..9) return
        val next = (_numericChannelBuffer.value + digit.toString()).take(4)
        _numericChannelBuffer.value = next
        numericZapJob?.cancel()
        numericZapJob = viewModelScope.launch {
            delay(1450L)
            commitNumericChannelZap()
        }
    }

    fun commitNumericChannelZap(): Boolean {
        numericZapJob?.cancel()
        val raw = _numericChannelBuffer.value
        _numericChannelBuffer.value = ""
        val num = raw.toIntOrNull() ?: return false
        val list = _uiState.value.channels
        val target = list.find { it.number == num }
        if (target == null) {
            showToast("未找到 $num 号频道")
            return false
        }
        playLiveChannel(target)
        return true
    }

    private fun preferredLiveRouteIdx(channel: LiveChannel): Int {
        val saved = healthyLiveRouteMap[channel.id] ?: 0
        return saved.coerceIn(0, (channel.routes.size - 1).coerceAtLeast(0))
    }

    fun zapLiveChannel(delta: Int) {
        backExitGuard.reset()
        val st = _uiState.value
        val list = filteredChannels().ifEmpty { st.channels }
        if (list.isEmpty()) return
        val curIdx = list.indexOfFirst { it.id == st.activeLiveChannel?.id }
        val nextIdx = if (curIdx < 0) 0 else (curIdx + delta + list.size) % list.size
        val target = list[nextIdx]
        val routeIdx = preferredLiveRouteIdx(target)

        _uiState.update {
            it.copy(
                activeLiveChannel = target,
                previewLiveChannelId = target.id,
                lastWatchedChannelId = target.id,
                activeLiveRouteIdx = routeIdx
            )
        }
        revealOsd(4500L)

        zapDebounceJob?.cancel()
        zapDebounceJob = viewModelScope.launch {
            delay(60L)
            withContext(Dispatchers.IO) {
                repo.saveLastLiveChannelId(target.id)
            }
            val bestIdx = if (target.routes.size > 1 && healthyLiveRouteMap[target.id] == null) {
                liveRouteRacer.pickBestRouteIndex(target, _uiState.value.settings.udpxyBaseUrl)
            } else routeIdx
            val url = target.routes.getOrNull(bestIdx) ?: target.routes.firstOrNull() ?: return@launch
            loadedLiveUrl = url
            liveStartedAtMs = SystemClock.elapsedRealtime()
            _uiState.update { cur ->
                if (cur.activeLiveChannel?.id == target.id) cur.copy(activeLiveRouteIdx = bestIdx) else cur
            }
            playerController.play(
                url = url,
                isLive = true,
                highestQuality = _uiState.value.settings.highestQuality,
                playbackRate = 1.0f,
                mode = PlaybackMode.LIVE,
                headers = target.headers
            )
            refreshLiveEpg(target)
            prewarmAdjacentLive(target)
        }
    }

    fun switchLiveRoute(delta: Int) {
        val st = _uiState.value
        val ch = st.activeLiveChannel ?: return
        if (ch.routes.size <= 1) {
            showToast("当前频道仅有一条可用线路")
            return
        }
        val nextIdx = (st.activeLiveRouteIdx + delta + ch.routes.size) % ch.routes.size
        playLiveChannel(ch, nextIdx)
        showToast("已切换至线路 ${nextIdx + 1}/${ch.routes.size}")
    }

    fun selectLiveRoute(routeIdx: Int) {
        val ch = _uiState.value.activeLiveChannel ?: return
        if (routeIdx !in ch.routes.indices) return
        playLiveChannel(ch, routeIdx)
        showToast("已切换至线路 ${routeIdx + 1}/${ch.routes.size}")
    }

    fun selectVideoQuality(maxHeight: Int) {
        playerController.applyVideoQualityCap(
            maxHeight = maxHeight,
            preferHighest = _uiState.value.settings.highestQuality
        )
        val label = when {
            maxHeight <= 0 -> "自动最高画质"
            maxHeight >= 2160 -> "4K 超清"
            maxHeight >= 1080 -> "1080P 超清"
            maxHeight >= 720 -> "720P 高清"
            else -> "${maxHeight}P 流畅"
        }
        showToast("清晰度已切换：$label")
    }

    fun toggleLiveDrawer() {
        backExitGuard.reset()
        val next = !_uiState.value.showLiveDrawer
        _uiState.update { it.copy(showLiveDrawer = next, showLiveMenu = false, isLiveToolbarFocused = false) }
        if (next) revealOsd(15000L) else revealOsd(3200L)
    }

    fun toggleLiveMenu() {
        backExitGuard.reset()
        val next = !_uiState.value.showLiveMenu
        _uiState.update { it.copy(showLiveMenu = next, showLiveDrawer = false, isLiveToolbarFocused = false) }
        if (next) hideOsd() else revealOsd(3200L)
    }

    fun closeLiveMenu() {
        backExitGuard.reset()
        _uiState.update { it.copy(showLiveMenu = false) }
        revealOsd(3200L)
    }

    fun cycleNextVodSite() {
        val enabled = _uiState.value.vodSites.filter { it.enabled }
        if (enabled.size <= 1) {
            showToast("当前仅启用了 1 个点播源")
            return
        }
        val curIdx = enabled.indexOfFirst { it.id == _uiState.value.activeVodSiteId }
        val next = enabled[(curIdx + 1) % enabled.size]
        showToast("已切换片源：${next.name}")
        selectVodSite(next)
    }

    fun ensureLocalProvinceFmLoaded() {
        val current = _uiState.value
        if (fmLocalJob?.isActive == true || (current.fmLocalProvince.isNotBlank() && current.fmLocalStations.isNotEmpty())) {
            return
        }
        fmLocalJob = viewModelScope.launch {
            val province = repo.detectCurrentProvince()?.trim().orEmpty()
            if (province.isEmpty()) return@launch
            // Only record detected province and load local stations in the background.
            // Never auto-switch fmCategory to local radio; let the user switch manually.
            _uiState.update { st ->
                st.copy(fmLocalProvince = province)
            }

            val fetched = repo.searchOnlineChineseFmStations(province)
                .map { st ->
                    val cleanRegion = if (st.region.isBlank() || st.region == "国内" || st.region.all { it.code < 128 }) {
                        province
                    } else {
                        st.region
                    }
                    st.copy(region = cleanRegion)
                }

            _uiState.update { st ->
                val existingUrls = st.fmStations.flatMap { it.allRoutes }.toHashSet()
                val uniqueLocal = fetched.filter { it.streamUrl !in existingUrls }
                st.copy(
                    fmLocalProvince = province,
                    fmLocalStations = uniqueLocal
                )
            }
        }
    }

    fun filteredFmStations(): List<FmStation> {
        val st = _uiState.value
        val combined = (st.fmStations + st.fmLocalStations + st.fmOnlineStations)
            .distinctBy { it.streamUrl.trim() }
        return OpenTvRepository.filterFmStations(
            stations = combined,
            category = st.fmCategory,
            query = st.fmQuery,
            favoriteIds = st.fmFavoriteIds,
            localProvince = st.fmLocalProvince
        )
    }

    fun playFmNextStation() {
        val list = filteredFmStations().ifEmpty { _uiState.value.fmStations }
        if (list.isEmpty()) return
        val curIdx = list.indexOfFirst { it.id == _uiState.value.activeFmStation?.id }
        val next = list[(curIdx + 1) % list.size]
        playFmStation(next)
    }

    fun playFmPrevStation() {
        val list = filteredFmStations().ifEmpty { _uiState.value.fmStations }
        if (list.isEmpty()) return
        val curIdx = list.indexOfFirst { it.id == _uiState.value.activeFmStation?.id }
        val prevIdx = if (curIdx <= 0) list.lastIndex else curIdx - 1
        playFmStation(list[prevIdx])
    }

    fun toggleFavorite(channel: LiveChannel) {
        val next = _uiState.value.favoriteChannelIds.toMutableSet()
        val added = if (channel.id in next) {
            next.remove(channel.id)
            false
        } else {
            next.add(channel.id)
            true
        }
        repo.saveFavorites(next)
        _uiState.update { it.copy(favoriteChannelIds = next) }
        showToast(if (added) "已收藏 ${channel.name}" else "已取消收藏 ${channel.name}")
    }

    fun selectVodSite(site: VodSite) {
        vodSearchJob?.cancel()
        spotlightDebounceJob?.cancel()
        _uiState.update {
            it.copy(
                activeVodSiteId = site.id,
                activeVodTypeId = "",
                isVodSourcePickerOpen = false,
                isVodSearchOpen = false,
                vodSearchQuery = "",
                submittedVodSearch = "",
                vodSearchSiteFilter = "全部",
                vodSearchResults = emptyList(),
                isSearchingVod = false,
                vodCategories = emptyList(),
                spotlightVodId = null,
                vodPage = 1,
                vodPageCount = 1
            )
        }
        loadVodBySite(site, typeId = "")
    }

    fun selectVodCategory(typeId: String) {
        vodSearchJob?.cancel()
        spotlightDebounceJob?.cancel()
        val active = _uiState.value.vodSites.find { it.id == _uiState.value.activeVodSiteId }
            ?: _uiState.value.vodSites.firstOrNull()
        _uiState.update {
            it.copy(
                activeVodTypeId = typeId,
                isVodSearchOpen = false,
                vodSearchQuery = "",
                submittedVodSearch = "",
                vodSearchSiteFilter = "全部",
                vodSearchResults = emptyList(),
                isSearchingVod = false,
                spotlightVodId = null,
                vodPage = 1,
                vodPageCount = 1
            )
        }
        loadVodBySite(active ?: return, typeId = typeId)
    }

    fun loadVodBySite(
        site: VodSite,
        typeId: String = _uiState.value.activeVodTypeId,
        allowAutoFailover: Boolean = typeId.isBlank()
    ) {
        vodLoadJob?.cancel()
        vodLoadJob = viewModelScope.launch {
            _uiState.update { it.copy(isLoadingVod = true, isLoadingMoreVod = false) }
            val result = repo.fetchVodList(site = site, page = 1, typeId = typeId)
            if (result.items.isNotEmpty() || !allowAutoFailover) {
                _uiState.update { st ->
                    st.copy(
                        activeVodSiteId = site.id,
                        vodItems = result.items,
                        vodCategories = if (result.categories.isNotEmpty()) result.categories else st.vodCategories,
                        vodPage = result.page,
                        vodPageCount = result.pageCount,
                        isLoadingVod = false
                    )
                }
                return@launch
            }

            val enabled = _uiState.value.vodSites.filter { it.enabled && it.id != site.id }.take(3)
            for (fallback in enabled) {
                val fbRes = repo.fetchVodList(site = fallback, page = 1, typeId = "")
                if (fbRes.items.isNotEmpty()) {
                    TvDiagnostics.log("VOD", "${site.name} empty -> auto-switched to ${fallback.name} (${fbRes.items.size} items)")
                    _uiState.update { st ->
                        st.copy(
                            activeVodSiteId = fallback.id,
                            activeVodTypeId = "",
                            vodItems = fbRes.items,
                            vodCategories = fbRes.categories,
                            vodPage = fbRes.page,
                            vodPageCount = fbRes.pageCount,
                            isLoadingVod = false
                        )
                    }
                    return@launch
                }
            }

            _uiState.update { st ->
                st.copy(
                    vodItems = emptyList(),
                    vodPage = 1,
                    vodPageCount = 1,
                    isLoadingVod = false
                )
            }
        }
    }

    fun loadMoreVod() {
        val st = _uiState.value
        if (st.submittedVodSearch.isNotBlank() || st.isLoadingVod || st.isLoadingMoreVod || !st.vodHasMore) return
        val nextPage = st.vodPage + 1
        viewModelScope.launch {
            _uiState.update { it.copy(isLoadingMoreVod = true) }
            val site = st.vodSites.find { it.id == st.activeVodSiteId } ?: st.vodSites.firstOrNull()
            if (site == null) {
                _uiState.update { it.copy(isLoadingMoreVod = false) }
                return@launch
            }
            val result = repo.fetchVodList(site = site, page = nextPage, typeId = st.activeVodTypeId)
            _uiState.update { cur ->
                val seen = cur.vodItems.mapTo(HashSet(cur.vodItems.size)) { it.id }
                val fresh = result.items.filter { seen.add(it.id) }
                cur.copy(
                    vodItems = cur.vodItems + fresh,
                    vodPage = result.page.coerceAtLeast(nextPage),
                    vodPageCount = if (fresh.isEmpty()) nextPage else result.pageCount.coerceAtLeast(nextPage),
                    isLoadingMoreVod = false
                )
            }
        }
    }

    fun loadDoubanHot() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoadingDoubanHot = true) }
            val shelves = repo.fetchDoubanHotShelves()
            val merged = mutableListOf<VodItem>()
            val seen = HashSet<String>()
            shelves.forEach { shelf ->
                shelf.items.forEach { item ->
                    val key = OpenTvRepository.normalizeVodTitle(item.title)
                    if (key.isNotEmpty() && seen.add(key)) {
                        merged.add(item)
                    }
                }
            }
            _uiState.update { st ->
                st.copy(
                    doubanShelves = shelves.ifEmpty { st.doubanShelves },
                    doubanHotItems = merged.ifEmpty { st.doubanHotItems },
                    isLoadingDoubanHot = false
                )
            }
        }
    }

    fun openVodItem(item: VodItem, variants: List<VodItem> = emptyList()) {
        val st = _uiState.value
        val targetKey = OpenTvRepository.normalizeVodTitle(item.title)
        val resolvedVariants = if (variants.isNotEmpty()) {
            variants
        } else {
            val pool = if (st.vodSearchResults.isNotEmpty()) st.vodSearchResults else st.vodItems
            val matches = pool.filter { OpenTvRepository.normalizeVodTitle(it.title) == targetKey && it.episodes.isNotEmpty() }
            val bySite = LinkedHashMap<String, VodItem>()
            if (item.episodes.isNotEmpty()) {
                bySite[item.siteId] = item
            }
            matches.forEach { m ->
                val cur = bySite[m.siteId]
                if (cur == null || m.episodes.size > cur.episodes.size) {
                    bySite[m.siteId] = m
                }
            }
            bySite.values.toList()
        }
        val initialPrimary = if (item.episodes.isNotEmpty()) item else (resolvedVariants.firstOrNull() ?: item)
        val savedEp = findVodHistory(initialPrimary)?.episodeIdx ?: 0
        val safeEp = savedEp.coerceIn(0, (initialPrimary.episodes.size - 1).coerceAtLeast(0))
        failedVodSiteIds.clear()
        initialPrimary.episodes.getOrNull(safeEp)?.url?.let { epUrl ->
            viewModelScope.launch(Dispatchers.IO) { repo.prewarmHostDns(epUrl) }
        }
        vodQualityProbeJob?.cancel()
        userManuallyPickedDetailVariant = false
        val needsLookup = initialPrimary.episodes.isEmpty() || resolvedVariants.size <= 1 || item.doubanId.isNotBlank()
        _uiState.update {
            it.copy(
                selectedVodItem = initialPrimary,
                selectedVodBackdropUrl = "",
                selectedVodVariants = resolvedVariants,
                activeVodEpisodeIdx = safeEp,
                isVodSourcePickerOpen = false,
                isSearchingVodVariants = needsLookup,
                vodVariantProbes = emptyMap(),
                isProbingVodQuality = false
            )
        }

        // Enrich with clean watermark-free 16:9 widescreen backdrop (TMDB / Douban 1600x900) & high-res poster
        val artworkTargetTitle = initialPrimary.title
        val artworkTargetYear = initialPrimary.year
        val artworkDoubanId = initialPrimary.doubanId.ifBlank { item.doubanId }
        val artworkFallbackPoster = initialPrimary.posterUrl
        val tmdbKey = _uiState.value.settings.tmdbApiKey
        viewModelScope.launch(Dispatchers.IO) {
            val art = TmdbMediaResolver.resolveArtwork(
                title = artworkTargetTitle,
                year = artworkTargetYear,
                doubanId = artworkDoubanId,
                tmdbApiKey = tmdbKey,
                fallbackPosterUrl = artworkFallbackPoster
            )
            if (art.backdropUrl.isNotBlank() || (art.posterUrl.isNotBlank() && art.posterUrl != artworkFallbackPoster)) {
                _uiState.update { cur ->
                    val active = cur.selectedVodItem ?: return@update cur
                    if (OpenTvRepository.normalizeVodTitle(active.title) != OpenTvRepository.normalizeVodTitle(artworkTargetTitle)) {
                        return@update cur
                    }
                    cur.copy(
                        selectedVodBackdropUrl = art.backdropUrl.ifBlank { cur.selectedVodBackdropUrl },
                        selectedVodItem = active.copy(
                            posterUrl = art.posterUrl.ifBlank { active.posterUrl },
                            rating = active.rating.ifBlank { art.rating },
                            summary = active.summary.ifBlank { art.overview }
                        )
                    )
                }
            }
        }

        val initialPlayable = resolvedVariants.filter { it.episodes.isNotEmpty() }
        if (initialPlayable.isNotEmpty() && !needsLookup) {
            startVodVariantQualityProbe(
                variants = initialPlayable,
                epIdx = safeEp,
                targetTitle = item.title,
                autoSelectBestInDetail = true
            )
        }

        if (!needsLookup) return
        vodVariantSearchJob?.cancel()
        vodVariantSearchJob = viewModelScope.launch {
            val metaJob = if (item.doubanId.isNotBlank()) {
                launch {
                    val meta = repo.fetchDoubanSubjectDetail(item.doubanId) ?: return@launch
                    _uiState.update { curState ->
                        val cur = curState.selectedVodItem ?: return@update curState
                        if (OpenTvRepository.normalizeVodTitle(cur.title) != targetKey) return@update curState
                        val enrichedCur = cur.copy(
                            director = cur.director.ifBlank { meta.directors },
                            actors = cur.actors.ifBlank { meta.actors },
                            year = cur.year.ifBlank { meta.year },
                            area = cur.area.ifBlank { meta.area },
                            typeName = cur.typeName.ifBlank { meta.types }.let {
                                if (meta.types.isNotBlank() && (cur.typeName == "电影" || cur.typeName == "电视剧")) meta.types else it
                            },
                            rating = cur.rating.ifBlank { meta.rating },
                            duration = cur.duration.ifBlank { meta.duration },
                            summary = cur.summary.ifBlank { meta.shortComment }
                        )
                        val enrichedVariants = curState.selectedVodVariants.map { v ->
                            v.copy(
                                director = v.director.ifBlank { meta.directors },
                                actors = v.actors.ifBlank { meta.actors },
                                year = v.year.ifBlank { meta.year },
                                area = v.area.ifBlank { meta.area },
                                rating = v.rating.ifBlank { meta.rating },
                                duration = v.duration.ifBlank { meta.duration },
                                doubanId = v.doubanId.ifBlank { item.doubanId },
                                summary = v.summary.ifBlank { meta.shortComment }
                            )
                        }
                        curState.copy(selectedVodItem = enrichedCur, selectedVodVariants = enrichedVariants)
                    }
                }
            } else null

            if (initialPrimary.episodes.isEmpty() || resolvedVariants.size <= 1) {
                val enabledSites = _uiState.value.vodSites.filter { it.enabled }
                val res = repo.searchVod(enabledSites, item.title, page = 1)
                val exact = res.items.filter {
                    it.episodes.isNotEmpty() && OpenTvRepository.normalizeVodTitle(it.title) == targetKey
                }
                val fuzzy = if (exact.isNotEmpty()) exact else res.items.filter {
                    val key = OpenTvRepository.normalizeVodTitle(it.title)
                    it.episodes.isNotEmpty() && key.isNotEmpty() && (key.contains(targetKey) || targetKey.contains(key))
                }
                val bySite = LinkedHashMap<String, VodItem>()
                _uiState.value.selectedVodVariants.filter { it.episodes.isNotEmpty() }.forEach { v ->
                    bySite[v.siteId] = v
                }
                fuzzy.forEach { m ->
                    val existing = bySite[m.siteId]
                    if (existing == null || m.episodes.size > existing.episodes.size) {
                        bySite[m.siteId] = m
                    }
                }
                val siteOrderMap = enabledSites.mapIndexed { idx, s -> s.id to idx }.toMap()
                val sortedPlayable = bySite.values.sortedWith(
                    compareByDescending<VodItem> { OpenTvRepository.normalizeVodTitle(it.title) == targetKey }
                        .thenBy { siteOrderMap[it.siteId] ?: Int.MAX_VALUE }
                        .thenByDescending { it.episodes.size }
                )

                metaJob?.join()
                var firstEpToWarm: String? = null
                _uiState.update { curState ->
                    val cur = curState.selectedVodItem ?: return@update curState.copy(isSearchingVodVariants = false)
                    if (OpenTvRepository.normalizeVodTitle(cur.title) != targetKey) {
                        return@update curState.copy(isSearchingVodVariants = false)
                    }
                    val merged = sortedPlayable.map { v ->
                        v.copy(
                            posterUrl = cur.posterUrl.ifBlank { v.posterUrl },
                            director = cur.director.ifBlank { v.director },
                            rating = cur.rating.ifBlank { v.rating },
                            doubanId = cur.doubanId.ifBlank { v.doubanId },
                            duration = cur.duration.ifBlank { v.duration },
                            actors = v.actors.ifBlank { cur.actors },
                            year = v.year.ifBlank { cur.year },
                            area = v.area.ifBlank { cur.area },
                            typeName = if (cur.typeName.isNotBlank() && cur.typeName != "电影" && cur.typeName != "电视剧") cur.typeName else v.typeName.ifBlank { cur.typeName },
                            summary = v.summary.ifBlank { cur.summary }
                        )
                    }
                    val chosen = merged.firstOrNull() ?: cur
                    val chosenSavedEp = findVodHistory(chosen)?.episodeIdx ?: 0
                    val chosenSafeEp = chosenSavedEp.coerceIn(0, (chosen.episodes.size - 1).coerceAtLeast(0))
                    firstEpToWarm = chosen.episodes.getOrNull(chosenSafeEp)?.url
                    curState.copy(
                        selectedVodItem = chosen,
                        selectedVodVariants = merged,
                        activeVodEpisodeIdx = chosenSafeEp,
                        isSearchingVodVariants = false
                    )
                }
                firstEpToWarm?.let { epUrl ->
                    withContext(Dispatchers.IO) { repo.prewarmHostDns(epUrl) }
                }
                val finalPlayable = _uiState.value.selectedVodVariants.filter { it.episodes.isNotEmpty() }
                if (finalPlayable.isNotEmpty()) {
                    startVodVariantQualityProbe(
                        variants = finalPlayable,
                        epIdx = _uiState.value.activeVodEpisodeIdx,
                        targetTitle = item.title,
                        autoSelectBestInDetail = true
                    )
                }
            } else {
                metaJob?.join()
                _uiState.update { it.copy(isSearchingVodVariants = false) }
                val finalPlayable = _uiState.value.selectedVodVariants.filter { it.episodes.isNotEmpty() }
                if (finalPlayable.isNotEmpty()) {
                    startVodVariantQualityProbe(
                        variants = finalPlayable,
                        epIdx = _uiState.value.activeVodEpisodeIdx,
                        targetTitle = item.title,
                        autoSelectBestInDetail = true
                    )
                }
            }
        }
    }

    private fun startVodVariantQualityProbe(
        variants: List<VodItem>,
        epIdx: Int,
        targetTitle: String,
        autoSelectBestInDetail: Boolean
    ) {
        val playable = variants.filter { it.episodes.isNotEmpty() }
        if (playable.isEmpty()) return
        vodQualityProbeJob?.cancel()
        val normalizedTarget = OpenTvRepository.normalizeVodTitle(targetTitle)
        vodQualityProbeJob = viewModelScope.launch {
            val probeStartedAt = System.currentTimeMillis()
            val totalToProbe = playable.distinctBy { it.siteId }.size
            _uiState.update { it.copy(isProbingVodQuality = true) }
            try {
                VodStreamProber.probeVariants(playable, epIdx) { siteId, result ->
                    _uiState.update { curState ->
                        val curItem = curState.selectedVodItem ?: return@update curState
                        if (OpenTvRepository.normalizeVodTitle(curItem.title) != normalizedTarget) {
                            return@update curState
                        }
                        val nextProbes = curState.vodVariantProbes + (siteId to result)
                        val ranked = curState.selectedVodVariants.sortedWith(
                            compareByDescending<VodItem> { v ->
                                val probe = nextProbes[v.siteId]
                                when {
                                    probe == null -> 1
                                    !probe.playable -> -10_000
                                    else -> probe.qualityScore + 100
                                }
                            }.thenByDescending { v -> v.episodes.size }
                        )

                        val elapsed = System.currentTimeMillis() - probeStartedAt
                        val playableProbedCount = nextProbes.values.count { it.playable }
                        val allDone = nextProbes.size >= totalToProbe
                        val settled = elapsed >= 1500L || allDone || playableProbedCount >= 3

                        val shouldAutoSwitch = autoSelectBestInDetail &&
                            settled &&
                            !curState.isFullscreenVod &&
                            !userManuallyPickedDetailVariant
                        val bestPlayable = ranked.firstOrNull { v ->
                            v.episodes.isNotEmpty() && (nextProbes[v.siteId]?.playable == true)
                        }
                        val nextSelected = if (shouldAutoSwitch && bestPlayable != null) {
                            bestPlayable
                        } else {
                            curItem
                        }
                        val nextEp = if (nextSelected.id != curItem.id) {
                            (findVodHistory(nextSelected)?.episodeIdx ?: curState.activeVodEpisodeIdx)
                                .coerceIn(0, (nextSelected.episodes.size - 1).coerceAtLeast(0))
                        } else {
                            curState.activeVodEpisodeIdx
                        }

                        curState.copy(
                            selectedVodItem = nextSelected,
                            selectedVodVariants = ranked,
                            activeVodEpisodeIdx = nextEp,
                            vodVariantProbes = nextProbes
                        )
                    }
                }
                // Final pass after all probes finish in case <3 playable finished before 1500ms
                if (autoSelectBestInDetail && !userManuallyPickedDetailVariant) {
                    _uiState.update { curState ->
                        val curItem = curState.selectedVodItem ?: return@update curState
                        if (OpenTvRepository.normalizeVodTitle(curItem.title) != normalizedTarget || curState.isFullscreenVod) {
                            return@update curState
                        }
                        val bestPlayable = curState.selectedVodVariants.firstOrNull { v ->
                            v.episodes.isNotEmpty() && (curState.vodVariantProbes[v.siteId]?.playable == true)
                        } ?: return@update curState
                        if (bestPlayable.id == curItem.id) return@update curState
                        val nextEp = (findVodHistory(bestPlayable)?.episodeIdx ?: curState.activeVodEpisodeIdx)
                            .coerceIn(0, (bestPlayable.episodes.size - 1).coerceAtLeast(0))
                        curState.copy(selectedVodItem = bestPlayable, activeVodEpisodeIdx = nextEp)
                    }
                }
            } finally {
                _uiState.update { it.copy(isProbingVodQuality = false) }
            }
        }
    }

    fun switchVodDetailVariant(variant: VodItem) {
        userManuallyPickedDetailVariant = true
        val st = _uiState.value
        val savedEp = findVodHistory(variant)?.episodeIdx ?: st.activeVodEpisodeIdx
        val safeEp = savedEp.coerceIn(0, (variant.episodes.size - 1).coerceAtLeast(0))
        _uiState.update {
            it.copy(
                selectedVodItem = variant,
                activeVodEpisodeIdx = safeEp
            )
        }
        if (variant.episodes.isNotEmpty()) {
            playVodEpisode(variant, safeEp, resumeFromHistory = true)
        }
    }

    fun closeVodDetail() {
        vodVariantSearchJob?.cancel()
        vodQualityProbeJob?.cancel()
        _uiState.update {
            it.copy(
                selectedVodItem = null,
                selectedVodVariants = emptyList(),
                isSearchingVodVariants = false,
                vodVariantProbes = emptyMap(),
                isProbingVodQuality = false
            )
        }
    }

    fun playVodEpisode(item: VodItem, epIdx: Int, resumeFromHistory: Boolean = true) {
        loadedLiveUrl = null
        backExitGuard.reset()
        subtitleSearchJob?.cancel()
        subtitleDownloadJob?.cancel()
        saveCurrentVodProgress()
        val safeIdx = epIdx.coerceIn(0, (item.episodes.size - 1).coerceAtLeast(0))
        val ep = item.episodes.getOrNull(safeIdx) ?: return
        val existingRecord = findVodHistory(item)
        val resumePos = if (
            resumeFromHistory &&
            existingRecord != null &&
            existingRecord.episodeIdx == safeIdx &&
            existingRecord.positionMs > 10_000L &&
            (existingRecord.durationMs <= 0L || existingRecord.positionMs < existingRecord.durationMs - 15_000L)
        ) {
            existingRecord.positionMs
        } else {
            0L
        }

        osdHideJob?.cancel()
        _uiState.update {
            it.copy(
                selectedVodItem = item,
                activeVodEpisodeIdx = safeIdx,
                isFullscreenVod = true,
                isFullscreenLive = false,
                showOsd = false,
                isVodToolbarFocused = false,
                activeVodPanel = VodPlayerPanel.NONE,
                subtitleSearchQuery = item.title,
                subtitleSearchResults = emptyList(),
                isSearchingSubtitles = false,
                isLoadingSubtitle = false,
                activeExternalSubtitle = null,
                externalSubtitleCues = emptyList(),
                subtitleOffsetMs = 0L
            )
        }
        recordVodHistory(item, safeIdx, ep.name, resumePos, existingRecord?.durationMs ?: 0L)
        viewModelScope.launch {
            val savedMeta = repo.loadVodWatchMetaAsync(item.id)
            if (savedMeta != null && savedMeta.second != 0L) {
                _uiState.update { cur ->
                    if (cur.selectedVodItem?.id == item.id && cur.subtitleOffsetMs == 0L) {
                        cur.copy(subtitleOffsetMs = savedMeta.second)
                    } else cur
                }
            }
        }
        playerController.play(
            url = ep.url,
            isLive = false,
            highestQuality = _uiState.value.settings.highestQuality,
            playbackRate = _uiState.value.settings.playbackRate,
            startPositionMs = resumePos
        )
        // Prewarm next episode's stream host DNS for instant auto-next
        item.episodes.getOrNull(safeIdx + 1)?.url?.let { nextUrl ->
            viewModelScope.launch(Dispatchers.IO) { repo.prewarmHostDns(nextUrl) }
        }
        // Background preload backup VOD variants for instant failover & zero-wait source switching
        vodVariantPreloadJob?.cancel()
        if (_uiState.value.selectedVodVariants.size <= 1) {
            vodVariantPreloadJob = viewModelScope.launch {
                delay(1_500L)
                val cur = _uiState.value
                if (cur.isFullscreenVod && cur.selectedVodItem?.id == item.id && cur.selectedVodVariants.size <= 1) {
                    loadVodVariantsForCurrent(force = false)
                }
            }
        }
        if (resumePos > 10_000L) {
            val mins = (resumePos / 60_000L).toInt()
            val secs = ((resumePos / 1000L) % 60L).toInt()
            showToast("已为您从上次观看位置 %02d:%02d 继续播放".format(mins, secs))
        }
        startVodProgressSaver()
    }

    fun resumeVodFromHistory(record: VodWatchRecord) {
        val enabledIds = _uiState.value.vodSites.filter { it.enabled }.mapTo(HashSet()) { it.id }
        val loaded = _uiState.value.vodItems.find { it.id == record.itemId && it.siteId in enabledIds }
        if (loaded != null) {
            openVodItem(loaded)
            return
        }
        val seed = VodItem(
            id = record.itemId,
            title = record.title,
            siteId = record.siteId,
            siteName = record.siteName,
            posterUrl = record.posterUrl,
            remarks = record.episodeName,
            year = "",
            area = "",
            typeName = "",
            actors = "",
            summary = "",
            episodes = emptyList()
        )
        openVodItem(seed)
    }

    private fun startVodProgressSaver() {
        vodProgressSaveJob?.cancel()
        vodProgressSaveJob = viewModelScope.launch {
            while (true) {
                delay(5000L)
                if (!_uiState.value.isFullscreenVod) break
                saveCurrentVodProgress(updateUiState = false)
            }
        }
    }

    private fun saveCurrentVodProgress(updateUiState: Boolean = true) {
        val st = _uiState.value
        val item = st.selectedVodItem ?: return
        if (!st.isFullscreenVod) return
        val ep = item.episodes.getOrNull(st.activeVodEpisodeIdx) ?: return
        val ps = playerController.progressState.value
        if (ps.currentPositionMs > 3_000L) {
            recordVodHistory(item, st.activeVodEpisodeIdx, ep.name, ps.currentPositionMs, ps.durationMs, updateUiState = updateUiState)
        }
    }

    private fun findVodHistory(item: VodItem): VodWatchRecord? {
        val hist = _uiState.value.vodHistory
        val exact = hist.find { it.itemId == item.id }
        if (exact != null) return exact
        val key = OpenTvRepository.normalizeVodTitle(item.title)
        if (key.isEmpty()) return null
        return hist.find { OpenTvRepository.normalizeVodTitle(it.title) == key }
    }

    private fun recordVodHistory(
        item: VodItem,
        epIdx: Int,
        epName: String,
        posMs: Long,
        durMs: Long,
        updateUiState: Boolean = true
    ) {
        val record = VodWatchRecord(
            itemId = item.id,
            title = item.title,
            siteId = item.siteId,
            siteName = item.siteName,
            posterUrl = item.posterUrl,
            episodeIdx = epIdx,
            episodeName = epName,
            positionMs = posMs,
            durationMs = durMs,
            updatedAt = System.currentTimeMillis()
        )
        val next = OpenTvRepository.deduplicateVodHistory(listOf(record) + _uiState.value.vodHistory)
        viewModelScope.launch(Dispatchers.IO) {
            repo.saveVodHistory(next)
        }
        if (updateUiState) {
            _uiState.update { it.copy(vodHistory = next) }
        }
    }

    fun openVodPanel(panel: VodPlayerPanel) {
        backExitGuard.reset()
        osdHideJob?.cancel()
        val st = _uiState.value
        val defaultSubQuery = st.subtitleSearchQuery.ifBlank { st.selectedVodItem?.title.orEmpty() }
        _uiState.update {
            it.copy(
                activeVodPanel = panel,
                showOsd = false,
                isVodToolbarFocused = false,
                subtitleSearchQuery = if (panel == VodPlayerPanel.SUBTITLE_SEARCH) defaultSubQuery else it.subtitleSearchQuery
            )
        }
        if (panel == VodPlayerPanel.SOURCES && st.selectedVodVariants.size <= 1 && !st.isSearchingVodVariants) {
            loadVodVariantsForCurrent(force = false)
        } else if (panel == VodPlayerPanel.SOURCES && st.selectedVodVariants.isNotEmpty() && st.vodVariantProbes.isEmpty() && !st.isProbingVodQuality) {
            st.selectedVodItem?.let { cur ->
                startVodVariantQualityProbe(
                    variants = st.selectedVodVariants,
                    epIdx = st.activeVodEpisodeIdx,
                    targetTitle = cur.title,
                    autoSelectBestInDetail = false
                )
            }
        }
        if (panel == VodPlayerPanel.SUBTITLE_SEARCH &&
            defaultSubQuery.isNotBlank() &&
            st.subtitleSearchResults.isEmpty() &&
            !st.isSearchingSubtitles
        ) {
            searchSubtitles(defaultSubQuery)
        }
    }

    fun loadVodVariantsForCurrent(force: Boolean = false) {
        val current = _uiState.value.selectedVodItem ?: return
        if (_uiState.value.isSearchingVodVariants && !force) return
        vodVariantSearchJob?.cancel()
        vodVariantSearchJob = viewModelScope.launch {
            _uiState.update { it.copy(isSearchingVodVariants = true) }
            val sites = _uiState.value.vodSites.filter { it.enabled }
            val res = repo.searchVod(sites, current.title, page = 1)
            val targetKey = OpenTvRepository.normalizeVodTitle(current.title)
            val bySite = LinkedHashMap<String, VodItem>()
            // Always keep current item and existing variants first
            bySite[current.siteId] = current
            _uiState.value.selectedVodVariants.forEach { v ->
                val cur = bySite[v.siteId]
                if (cur == null || v.episodes.size > cur.episodes.size) {
                    bySite[v.siteId] = v
                }
            }
            res.items.filter { item ->
                val key = OpenTvRepository.normalizeVodTitle(item.title)
                key == targetKey || key.contains(targetKey) || targetKey.contains(key)
            }.forEach { match ->
                val cur = bySite[match.siteId]
                if (cur == null || match.episodes.size > cur.episodes.size) {
                    bySite[match.siteId] = match
                }
            }
            val sorted = bySite.values.sortedWith(
                compareByDescending<VodItem> { it.siteId == current.siteId }
                    .thenByDescending { it.episodes.size }
            )
            _uiState.update {
                it.copy(
                    selectedVodVariants = sorted,
                    isSearchingVodVariants = false
                )
            }
            startVodVariantQualityProbe(
                variants = sorted,
                epIdx = _uiState.value.activeVodEpisodeIdx,
                targetTitle = current.title,
                autoSelectBestInDetail = false
            )
        }
    }

    fun switchVodSourceInPlayer(variant: VodItem) {
        val st = _uiState.value
        if (variant.episodes.isEmpty()) {
            showToast("「${variant.siteName}」暂无可播剧集")
            return
        }
        val progressSnapshot = playerController.progressState.value
        val currentPos = progressSnapshot.currentPositionMs.coerceAtLeast(0L)
        val targetEpIdx = st.activeVodEpisodeIdx.coerceIn(0, variant.episodes.lastIndex)
        val ep = variant.episodes[targetEpIdx]
        backExitGuard.reset()
        loadedLiveUrl = null
        osdHideJob?.cancel()
        _uiState.update {
            it.copy(
                selectedVodItem = variant,
                activeVodEpisodeIdx = targetEpIdx,
                activeVodPanel = VodPlayerPanel.NONE,
                showOsd = false,
                isVodToolbarFocused = false
            )
        }
        recordVodHistory(variant, targetEpIdx, ep.name, currentPos, progressSnapshot.durationMs)
        playerController.play(
            url = ep.url,
            isLive = false,
            highestQuality = st.settings.highestQuality,
            playbackRate = st.settings.playbackRate,
            startPositionMs = currentPos
        )
        variant.episodes.getOrNull(targetEpIdx + 1)?.url?.let { nextUrl ->
            viewModelScope.launch(Dispatchers.IO) { repo.prewarmHostDns(nextUrl) }
        }
        showToast("已切至「${variant.siteName}」继续播放")
        startVodProgressSaver()
    }

    fun closeVodPanel() {
        _uiState.update { it.copy(activeVodPanel = VodPlayerPanel.NONE) }
        hideOsd()
    }

    fun openVodEpisodeDrawer() = openVodPanel(VodPlayerPanel.EPISODES)

    fun closeVodEpisodeDrawer() = closeVodPanel()

    fun toggleVodEpisodeDrawer() {
        if (_uiState.value.activeVodPanel == VodPlayerPanel.EPISODES) closeVodPanel() else openVodPanel(VodPlayerPanel.EPISODES)
    }

    fun updateSubtitleSearchQuery(query: String) {
        _uiState.update { it.copy(subtitleSearchQuery = query) }
    }

    fun searchSubtitles(keyword: String) {
        val clean = keyword.trim()
        if (clean.isEmpty()) {
            showToast("请输入影片名搜索字幕")
            return
        }
        if (OpenTvRepository.isUnsafeContent(clean)) {
            showToast("当前关键词受内容安全策略保护")
            return
        }
        subtitleSearchJob?.cancel()
        subtitleSearchJob = viewModelScope.launch {
            _uiState.update {
                it.copy(
                    subtitleSearchQuery = clean,
                    isSearchingSubtitles = true
                )
            }
            val list = repo.searchSubtitles(clean)
            _uiState.update {
                it.copy(
                    subtitleSearchResults = list,
                    isSearchingSubtitles = false
                )
            }
            if (list.isEmpty()) {
                showToast("未找到「$clean」相关在线字幕，可缩短片名重试")
            }
        }
    }

    fun loadExternalSubtitle(sub: SubtitleSearchItem) {
        subtitleDownloadJob?.cancel()
        subtitleDownloadJob = viewModelScope.launch {
            _uiState.update { it.copy(isLoadingSubtitle = true) }
            val bytes = repo.downloadSubtitleBytes(sub.url)
            val cues = if (bytes != null) {
                withContext(Dispatchers.Default) {
                    SubtitleParser.parseBytes(bytes, sub.ext)
                }
            } else {
                emptyList()
            }
            if (cues.isEmpty()) {
                _uiState.update { it.copy(isLoadingSubtitle = false) }
                showToast("该字幕加载或解析失败，请尝试切换下一条")
                return@launch
            }

            playerController.selectEmbeddedSubtitleTrack(-2)
            val curStyle = _uiState.value.settings.subtitleStyle
            if (!curStyle.enabled) {
                updateSettings(_uiState.value.settings.copy(subtitleStyle = curStyle.copy(enabled = true)))
            }
            _uiState.update {
                it.copy(
                    isLoadingSubtitle = false,
                    activeExternalSubtitle = sub,
                    externalSubtitleCues = cues,
                    subtitleOffsetMs = 0L
                )
            }
            _uiState.value.selectedVodItem?.let { curVod ->
                viewModelScope.launch(Dispatchers.IO) {
                    repo.saveVodWatchMetaAsync(curVod.id, subtitleUrl = sub.url, subtitleOffsetMs = 0L)
                }
            }
            showToast("已加载字幕：${sub.title.take(18)}（${cues.size} 条）")
        }
    }

    fun selectEmbeddedSubtitle(trackIndex: Int) {
        subtitleDownloadJob?.cancel()
        playerController.selectEmbeddedSubtitleTrack(trackIndex)
        val curStyle = _uiState.value.settings.subtitleStyle
        if (trackIndex != -2 && !curStyle.enabled) {
            updateSettings(_uiState.value.settings.copy(subtitleStyle = curStyle.copy(enabled = true)))
        }
        _uiState.update {
            it.copy(
                activeExternalSubtitle = null,
                externalSubtitleCues = emptyList(),
                subtitleOffsetMs = 0L,
                isLoadingSubtitle = false
            )
        }
        if (trackIndex == -2) {
            showToast("已关闭字幕显示")
        } else {
            val label = playerState.value.embeddedSubtitleTracks.getOrNull(trackIndex)?.label ?: "内嵌字幕"
            showToast("已切换：$label")
        }
    }

    fun adjustSubtitleOffset(deltaMs: Long) {
        val next = (_uiState.value.subtitleOffsetMs + deltaMs).coerceIn(-30_000L, 30_000L)
        _uiState.update { it.copy(subtitleOffsetMs = next) }
        _uiState.value.selectedVodItem?.let { curVod ->
            viewModelScope.launch(Dispatchers.IO) {
                repo.saveVodWatchMetaAsync(curVod.id, subtitleOffsetMs = next)
            }
        }
        val secStr = if (next >= 0L) "+${"%.1f".format(next / 1000f)}s" else "${"%.1f".format(next / 1000f)}s"
        showToast("字幕时间同步：$secStr")
    }

    fun resetSubtitleOffset() {
        _uiState.update { it.copy(subtitleOffsetMs = 0L) }
        _uiState.value.selectedVodItem?.let { curVod ->
            viewModelScope.launch(Dispatchers.IO) {
                repo.saveVodWatchMetaAsync(curVod.id, subtitleOffsetMs = 0L)
            }
        }
        showToast("字幕时间同步已归零")
    }

    fun selectAudioTrack(trackIndex: Int) {
        playerController.selectAudioTrack(trackIndex)
        val label = playerState.value.availableAudioTracks.getOrNull(trackIndex)?.label ?: "音轨 #${trackIndex + 1}"
        _uiState.value.selectedVodItem?.let { curVod ->
            viewModelScope.launch(Dispatchers.IO) {
                repo.saveVodWatchMetaAsync(curVod.id, audioTrackId = label)
            }
        }
        showToast("已切换音轨：$label")
    }

    fun forceSoftwareDecode() {
        playerController.forceSoftwareFallbackForCurrent()
        showToast("已切换至软件解码重试")
    }

    fun retryCurrentPlayback() {
        val st = _uiState.value
        if (st.isFullscreenLive || st.activeTab == NavTab.LIVE) {
            st.activeLiveChannel?.let { playLiveChannel(it, st.activeLiveRouteIdx) }
        } else if (st.isFullscreenVod) {
            val item = st.selectedVodItem ?: return
            playVodEpisode(item, st.activeVodEpisodeIdx, resumeFromHistory = true)
        }
    }

    fun triggerFastRouteRace() {
        val st = _uiState.value
        if (st.isFullscreenLive || st.activeTab == NavTab.LIVE) {
            val ch = st.activeLiveChannel ?: return
            if (ch.routes.size > 1) {
                switchLiveRoute(1)
            } else {
                playLiveChannel(ch, 0)
            }
        } else if (st.isFullscreenVod) {
            val curItem = st.selectedVodItem ?: return
            val nextVar = st.selectedVodVariants.firstOrNull { it.siteId != curItem.siteId && it.episodes.isNotEmpty() }
            if (nextVar != null) {
                switchVodSourceInPlayer(nextVar)
            } else {
                openVodPanel(VodPlayerPanel.SOURCES)
            }
        }
    }

    fun updateSubtitleStyle(transform: (SubtitleStyleSettings) -> SubtitleStyleSettings) {
        val cur = _uiState.value.settings
        val nextStyle = transform(cur.subtitleStyle)
        updateSettings(cur.copy(subtitleStyle = nextStyle))
    }

    fun resetSubtitleStyle() {
        updateSettings(_uiState.value.settings.copy(subtitleStyle = SubtitleStyleSettings()))
        showToast("已恢复默认字幕样式")
    }

    fun cyclePlaybackRate() {
        val rates = listOf(1.0f, 1.25f, 1.5f, 2.0f, 0.75f)
        val cur = _uiState.value.settings.playbackRate
        val idx = rates.indexOfFirst { kotlin.math.abs(it - cur) < 0.05f }
        val next = rates[(idx + 1) % rates.size]
        updateSettings(_uiState.value.settings.copy(playbackRate = next))
        playerController.setPlaybackRate(next)
        if (_uiState.value.isFullscreenVod || _uiState.value.drama.isFullscreen) {
            showVodQuickFeedback(VodFeedbackKind.RATE, "${next}x")
        } else {
            showToast("${next}x 倍速播放")
        }
    }

    fun cycleAspectMode() {
        val next = _uiState.value.settings.aspectMode.nextForLive()
        updateSettings(_uiState.value.settings.copy(aspectMode = next))
        showToast("直播画面比例：${next.label}")
    }

    fun cycleVodAspectMode() {
        val next = _uiState.value.settings.vodAspectMode.next()
        updateSettings(_uiState.value.settings.copy(vodAspectMode = next))
        if (_uiState.value.isFullscreenVod || _uiState.value.drama.isFullscreen) {
            showVodQuickFeedback(VodFeedbackKind.ASPECT, next.shortLabel)
        } else {
            showToast("点播画面比例：${next.label}")
        }
    }

    fun openFmSearch() {
        _uiState.update { it.copy(isFmSearchOpen = true, isTopNavFocused = false) }
    }

    fun closeFmSearch() {
        fmSearchJob?.cancel()
        _uiState.update {
            it.copy(
                isFmSearchOpen = false,
                fmQuery = "",
                fmOnlineStations = emptyList(),
                isSearchingFm = false,
                fmErrorMessage = null
            )
        }
    }

    fun updateFmQuery(q: String) {
        _uiState.update { st ->
            st.copy(
                fmQuery = q,
                fmOnlineStations = if (q.isBlank()) emptyList() else st.fmOnlineStations,
                fmErrorMessage = null
            )
        }
    }

    fun clearFmQuery() {
        fmSearchJob?.cancel()
        _uiState.update {
            it.copy(
                fmQuery = "",
                fmOnlineStations = emptyList(),
                isSearchingFm = false,
                fmErrorMessage = null
            )
        }
    }

    fun selectFmCategory(category: String) {
        _uiState.update { it.copy(fmCategory = category, fmErrorMessage = null) }
    }

    fun searchFmOnline(keyword: String) {
        val clean = keyword.trim()
        if (clean.isEmpty()) {
            clearFmQuery()
            return
        }
        if (OpenTvRepository.isUnsafeContent(clean)) {
            showToast("当前关键词受内容安全策略保护")
            return
        }
        fmSearchJob?.cancel()
        fmSearchJob = viewModelScope.launch {
            _uiState.update {
                it.copy(
                    fmQuery = clean,
                    fmCategory = "全部",
                    isSearchingFm = true,
                    fmErrorMessage = null
                )
            }
            val online = repo.searchOnlineChineseFmStations(clean)
            _uiState.update {
                it.copy(
                    fmOnlineStations = online,
                    isSearchingFm = false
                )
            }
            val totalMatches = filteredFmStations().size
            if (totalMatches == 0) {
                showToast("未找到包含「$clean」的电台，请换个城市或频率试试")
            } else if (online.isNotEmpty()) {
                showToast("已为你匹配到 $totalMatches 个相关电台")
            }
        }
    }

    fun playFmStation(station: FmStation, routeIdx: Int = 0) {
        val routes = station.allRoutes
        if (routes.isEmpty()) {
            showToast("「${station.name}」暂无可用广播流")
            return
        }
        val safeIdx = routeIdx.coerceIn(0, routes.lastIndex)
        loadedLiveUrl = null
        repo.saveLastFmStationId(station.id)
        _uiState.update {
            it.copy(
                activeFmStation = station,
                activeFmRouteIdx = safeIdx,
                fmErrorMessage = null
            )
        }
        playerController.play(
            url = routes[safeIdx],
            isLive = true,
            highestQuality = true,
            playbackRate = 1.0f,
            mode = PlaybackMode.FM
        )
    }

    fun toggleFmPlayPause() {
        val st = _uiState.value
        val active = st.activeFmStation
        if (active == null) {
            val lastId = repo.loadLastFmStationId()
            val candidate = st.fmStations.firstOrNull { it.id == lastId }
                ?: filteredFmStations().firstOrNull()
                ?: st.fmStations.firstOrNull()
            if (candidate != null) playFmStation(candidate)
            return
        }
        if (playerState.value.isPlaying) {
            playerController.pause()
        } else {
            val routes = active.allRoutes
            val url = routes.getOrNull(st.activeFmRouteIdx) ?: routes.firstOrNull()
            if (url != null) {
                playerController.play(
                    url = url,
                    isLive = true,
                    highestQuality = true,
                    playbackRate = 1.0f,
                    mode = PlaybackMode.FM
                )
            }
        }
    }

    fun stopFm() {
        fmSleepJob?.cancel()
        _fmSleepRemainingSec.value = 0
        playerController.stop()
        _uiState.update {
            it.copy(
                activeFmStation = null,
                activeFmRouteIdx = 0,
                fmErrorMessage = null,
                fmSleepMinutes = 0,
                fmSleepRemainingSec = 0
            )
        }
    }

    fun toggleFmFavorite(station: FmStation) {
        val next = _uiState.value.fmFavoriteIds.toMutableSet()
        val added = if (station.id in next) {
            next.remove(station.id)
            false
        } else {
            next.add(station.id)
            true
        }
        repo.saveFmFavorites(next)
        _uiState.update { it.copy(fmFavoriteIds = next) }
        showToast(if (added) "已收藏 ${station.name}" else "已取消收藏 ${station.name}")
    }

    fun toggleVodFavorite(item: VodItem) {
        val current = _uiState.value.vodFavorites
        val key = OpenTvRepository.normalizeVodTitle(item.title)
        val matchesItem = { r: VodFavoriteRecord ->
            r.itemId == item.id || (key.isNotEmpty() && OpenTvRepository.normalizeVodTitle(r.title) == key)
        }
        val exists = current.any(matchesItem)
        val next = if (exists) {
            current.filterNot(matchesItem)
        } else {
            val record = VodFavoriteRecord(
                itemId = item.id,
                title = item.title,
                siteId = item.siteId,
                siteName = item.siteName,
                posterUrl = item.posterUrl,
                typeName = item.typeName,
                year = item.year,
                remarks = item.remarks,
                savedAt = System.currentTimeMillis()
            )
            OpenTvRepository.deduplicateVodFavorites(listOf(record) + current)
        }
        viewModelScope.launch(Dispatchers.IO) { repo.saveVodFavorites(next) }
        _uiState.update { it.copy(vodFavorites = next) }
        showToast(if (!exists) "已收藏《${item.title}》" else "已取消收藏《${item.title}》")
    }

    fun playFavoriteLiveChannel(channel: LiveChannel) {
        backExitGuard.reset()
        zapDebounceJob?.cancel()
        val safeIdx = preferredLiveRouteIdx(channel)
        val url = channel.routes.getOrNull(safeIdx) ?: return
        loadedLiveUrl = url
        viewModelScope.launch(Dispatchers.IO) { repo.saveLastLiveChannelId(channel.id) }
        _uiState.update { st ->
            val nextCategory = if (st.selectedCategory == "全部" || st.selectedCategory == "我的收藏" || channel.category == st.selectedCategory) {
                st.selectedCategory
            } else {
                "全部"
            }
            st.copy(
                activeTab = NavTab.LIVE,
                isTopNavFocused = false,
                selectedCategory = nextCategory,
                activeLiveChannel = channel,
                previewLiveChannelId = channel.id,
                lastWatchedChannelId = channel.id,
                activeLiveRouteIdx = safeIdx,
                isFullscreenLive = false,
                isFullscreenVod = false,
                selectedVodItem = null,
                selectedVodVariants = emptyList(),
                isVodSearchOpen = false,
                isVodSourcePickerOpen = false,
                contentFocusRequestToken = st.contentFocusRequestToken + 1
            )
        }
        playerController.play(
            url = url,
            isLive = true,
            highestQuality = _uiState.value.settings.highestQuality,
            playbackRate = 1.0f
        )
        showToast("正在直播：${channel.name}")
    }

    fun playFavoriteVod(record: VodFavoriteRecord) {
        selectTab(NavTab.VOD)
        val favKey = OpenTvRepository.normalizeVodTitle(record.title)
        val historyEp = _uiState.value.vodHistory.find {
            it.itemId == record.itemId || (favKey.isNotEmpty() && OpenTvRepository.normalizeVodTitle(it.title) == favKey)
        }?.episodeIdx ?: 0
        val enabledIds = _uiState.value.vodSites.filter { it.enabled }.mapTo(HashSet()) { it.id }
        val loaded = _uiState.value.vodItems.find { it.id == record.itemId && it.siteId in enabledIds }
        if (loaded != null) {
            _uiState.update { it.copy(spotlightVodId = loaded.id) }
            playVodEpisode(loaded, historyEp, resumeFromHistory = true)
            return
        }
        viewModelScope.launch {
            showToast("正在前往点播播放《${record.title}》...")
            val sites = _uiState.value.vodSites.filter { it.enabled }.sortedByDescending { it.id == record.siteId }
            val res = repo.searchVod(sites, record.title, page = 1)
            val matched = res.items.find { it.id == record.itemId }
                ?: res.items.find { it.title == record.title }
                ?: res.items.firstOrNull()
            if (matched != null) {
                _uiState.update { it.copy(spotlightVodId = matched.id) }
                playVodEpisode(matched, historyEp, resumeFromHistory = true)
            } else {
                showToast("暂未找到《${record.title}》可用片源，可在点播中手动搜索")
            }
        }
    }

    fun playFavoriteFmStation(station: FmStation) {
        selectTab(NavTab.FM)
        _uiState.update { it.copy(fmCategory = "全部") }
        playFmStation(station, routeIdx = 0)
    }

    fun setFmSleepTimer(minutes: Int) {
        fmSleepJob?.cancel()
        if (minutes <= 0) {
            _fmSleepRemainingSec.value = 0
            _uiState.update { it.copy(fmSleepMinutes = 0, fmSleepRemainingSec = 0) }
            showToast("已关闭 FM 定时助眠")
            return
        }
        val totalSec = minutes * 60
        _fmSleepRemainingSec.value = totalSec
        _uiState.update { it.copy(fmSleepMinutes = minutes, fmSleepRemainingSec = 0) }
        showToast("已开启 FM 定时关机：${minutes} 分钟后自动停止")
        fmSleepJob = viewModelScope.launch {
            var remaining = totalSec
            while (remaining > 0) {
                delay(1000L)
                remaining -= 1
                _fmSleepRemainingSec.value = remaining
            }
            stopFm()
            showToast("定时助眠时间到，已自动关闭 FM 电台")
        }
    }

    fun cycleFmSleepTimer() {
        val options = listOf(0, 15, 30, 60)
        val curIdx = options.indexOf(_uiState.value.fmSleepMinutes)
        val nextMins = options[(curIdx + 1) % options.size]
        setFmSleepTimer(nextMins)
    }

    fun switchFmRoute(station: FmStation? = null) {
        val st = _uiState.value
        val target = station ?: st.activeFmStation ?: return
        val routes = target.allRoutes
        if (routes.size <= 1) {
            showToast("当前电台仅 1 条线路")
            return
        }
        val curIdx = if (st.activeFmStation?.id == target.id) st.activeFmRouteIdx else 0
        val nextIdx = (curIdx + 1) % routes.size
        playFmStation(target, nextIdx)
        showToast("已切换至线路 ${nextIdx + 1}/${routes.size}")
    }

    fun toggleLiveSource(sourceId: String) {
        val current = _uiState.value.liveSources
        val target = current.find { it.id == sourceId } ?: return
        val enabledCount = current.count { it.enabled }
        if (target.enabled && enabledCount <= 1) {
            showToast("请至少保留一个启用的直播源")
            return
        }
        val willEnable = !target.enabled
        val next = current.map { if (it.id == sourceId) it.copy(enabled = willEnable) else it }

        repo.saveDisabledLiveSourceIds(next.filterNot { it.enabled }.map { it.id }.toSet())
        _uiState.update { it.copy(liveSources = next, isSyncingLive = true) }
        liveSyncJob?.cancel()
        liveSyncJob = viewModelScope.launch {
            val (channels, updatedSources) = repo.syncLiveSources(next)
            val synced = updatedSources.map { s ->
                next.find { it.id == s.id }?.let { local -> s.copy(enabled = local.enabled) } ?: s
            }
            if (channels.isEmpty()) {
                _uiState.update { it.copy(liveSources = synced, isSyncingLive = false) }
                showToast(if (willEnable) "已启用「${target.name}」，但当前暂无可用频道" else "已停用「${target.name}」，剩余源暂无可用频道")
                return@launch
            }
            withContext(Dispatchers.IO) {
                repo.saveCachedLiveChannelsAsync(channels)
                repo.saveCachedLiveSources(synced)
            }
            val availableCats = buildAvailableCategories(channels, _uiState.value.favoriteChannelIds)
            val nextCat = if (_uiState.value.selectedCategory in availableCats) {
                _uiState.value.selectedCategory
            } else {
                "全部"
            }
            val curActiveId = _uiState.value.activeLiveChannel?.id
            val nextActive = channels.find { it.id == curActiveId }
                ?: channels.find { it.id == _uiState.value.lastWatchedChannelId }
                ?: channels.firstOrNull()
            val streamCount = synced.filter { it.enabled }.sumOf { it.lastCount }
            val fetchedAt = java.text.SimpleDateFormat("MM-dd HH:mm", java.util.Locale.CHINA)
                .format(java.util.Date())
            _uiState.update {
                it.copy(
                    channels = channels,
                    liveSources = synced,
                    selectedCategory = nextCat,
                    activeLiveChannel = nextActive,
                    previewLiveChannelId = channels.find { ch -> ch.id == it.previewLiveChannelId }?.id ?: nextActive?.id,
                    isSyncingLive = false,
                    liveFetchedAt = fetchedAt,
                    liveStreamCount = streamCount
                )
            }
            showToast(if (willEnable) "已启用「${target.name}」· 当前 ${channels.size} 个频道" else "已停用「${target.name}」· 剩余 ${channels.size} 个频道")
        }
    }

    fun updateSettings(next: AppSettings) {
        repo.saveSettings(next)
        viewModelScope.launch(Dispatchers.IO) { repo.saveSettingsAsync(next) }
        playerController.setLoudnessBalanceEnabled(next.loudnessBalance)
        playerController.setAutoFrameRateEnabled(next.afrEnabled)
        playerController.setAudioPassthroughEnabled(next.audioPassthrough)
        playerController.setUdpxyBaseUrl(next.udpxyBaseUrl)
        playerController.setVideoEnhanceMode(next.videoEnhanceMode)
        _settingsState.value = next
        _uiState.update { it.copy(settings = next) }
    }

    fun cycleVideoEnhanceMode() {
        val cur = _uiState.value.settings
        val nextMode = cur.videoEnhanceMode.next()
        updateSettings(cur.copy(videoEnhanceMode = nextMode))
        showToast("画质增强：${nextMode.label}")
    }

    fun clearFavorites() {
        repo.saveFavorites(emptySet())
        _uiState.update { it.copy(favoriteChannelIds = emptySet()) }
        showToast("已清空全部收藏频道")
    }

    fun resetSettings() {
        val def = AppSettings()
        updateSettings(def)
        showToast("已恢复默认设置")
    }

    fun startChildLockTimer(minutes: Int) {
        childLockTickerJob?.cancel()
        if (minutes <= 0) {
            _uiState.update {
                it.copy(
                    childLock = it.childLock.copy(timerMinutes = 0, lockDeadlineMs = null),
                    showChildLockModal = false
                )
            }
            showToast("已关闭护眼定时锁屏")
            return
        }
        val deadline = System.currentTimeMillis() + minutes * 60_000L
        _uiState.update {
            it.copy(
                childLock = it.childLock.copy(timerMinutes = minutes, lockDeadlineMs = deadline),
                showChildLockModal = false
            )
        }
        showToast("已开启 $minutes 分钟护眼定时锁屏")
        childLockTickerJob = viewModelScope.launch {
            while (true) {
                delay(1000L)
                val dl = _uiState.value.childLock.lockDeadlineMs ?: break
                if (System.currentTimeMillis() >= dl) {
                    lockChildScreenNow()
                    break
                }
            }
        }
    }

    fun lockChildScreenNow() {
        playerController.pause()
        _uiState.update {
            it.copy(
                childLock = it.childLock.copy(isLocked = true, lockDeadlineMs = null),
                showChildLockModal = false,
                showExitConfirmDialog = false,
                showUpdateDialog = false
            )
        }
    }

    fun unlockChildScreen(pinInput: String): Boolean {
        if (pinInput == _uiState.value.childLock.pin) {
            _uiState.update { it.copy(childLock = it.childLock.copy(isLocked = false)) }
            showToast("儿童锁已解锁")
            return true
        }
        return false
    }

    fun dismissUpdateDialog() {
        val downloading = _uiState.value.isDownloadingUpdate
        _uiState.update { it.copy(showUpdateDialog = false) }
        if (downloading) {
            showToast("正在后台下载更新，完成后将自动拉起安装")
        }
    }

    fun checkForUpdate(silent: Boolean = false) {
        if (_uiState.value.checkingUpdate) return
        viewModelScope.launch {
            _uiState.update { it.copy(checkingUpdate = true) }
            val info = repo.checkForUpdate()
            val canOfferPopup = info.hasUpdate && info.downloadUrl.isNotBlank()
            _uiState.update {
                val resetPath = if (it.updateInfo?.latestVersion != info.latestVersion) null else it.downloadedApkPath
                it.copy(
                    updateInfo = info,
                    checkingUpdate = false,
                    downloadedApkPath = resetPath,
                    showUpdateDialog = if (canOfferPopup && !it.childLock.isLocked) true else it.showUpdateDialog
                )
            }
            if (!silent && !canOfferPopup) {
                showToast(
                    if (info.hasUpdate) "发现新版本 OpenTV v${info.latestVersion}" else "当前已是最新版本 v${info.currentVersion}"
                )
            }
        }
    }

    fun downloadAndInstallUpdate(onInstallApk: (String) -> Unit) {
        val st = _uiState.value
        val existingPath = st.downloadedApkPath
        if (!existingPath.isNullOrBlank() && java.io.File(existingPath).exists()) {
            onInstallApk(existingPath)
            return
        }
        val upd = st.updateInfo ?: return
        if (st.isDownloadingUpdate || upd.downloadUrl.isBlank()) return

        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    isDownloadingUpdate = true,
                    updateDownloadPercent = 0,
                    updateDownloadText = "正在连接国内加速镜像下载 OpenTV v${upd.latestVersion}..."
                )
            }
            showToast("开始下载 OpenTV v${upd.latestVersion} 安装包...")

            val file = repo.downloadUpdateApk(upd.downloadUrl) { downloaded, total ->
                val dlMb = downloaded / (1024f * 1024f)
                val pct = if (total > 0L) ((downloaded * 100L) / total).toInt().coerceIn(0, 100) else 0
                val text = if (total > 0L) {
                    val totMb = total / (1024f * 1024f)
                    "正在下载 v${upd.latestVersion} · $pct% (${"%.1f".format(dlMb)} / ${"%.1f".format(totMb)} MB)"
                } else {
                    "正在下载 v${upd.latestVersion} · 已下载 ${"%.1f".format(dlMb)} MB"
                }
                _uiState.update {
                    it.copy(updateDownloadPercent = pct, updateDownloadText = text)
                }
            }

            if (file != null && file.exists()) {
                _uiState.update {
                    it.copy(
                        isDownloadingUpdate = false,
                        updateDownloadPercent = 100,
                        updateDownloadText = "v${upd.latestVersion} 已下载完成，正在拉起系统安装器...",
                        downloadedApkPath = file.absolutePath
                    )
                }
                showToast("安装包下载完成，正在调起安装界面")
                onInstallApk(file.absolutePath)
            } else {
                _uiState.update {
                    it.copy(
                        isDownloadingUpdate = false,
                        updateDownloadPercent = 0,
                        updateDownloadText = "安装包下载失败，请检查电视网络后重试"
                    )
                }
                showToast("安装包下载失败，请检查网络连接后重试")
            }
        }
    }

    fun refreshDiagnostics() {
        viewModelScope.launch(Dispatchers.IO) {
            val diag = TvDiagnostics.collectDiagnostics()
            _uiState.update { it.copy(diagnostics = diag) }
        }
    }

    fun updateFmHeroStationId(stationId: String?) {
        if (_uiState.value.fmHeroStationId != stationId) {
            _uiState.update { it.copy(fmHeroStationId = stationId) }
        }
    }

    private data class HoldFavoriteTarget(
        val title: String,
        val isAdding: Boolean,
        val toggleAction: () -> Unit
    )

    private fun resolveHoldFavoriteTarget(): HoldFavoriteTarget? {
        val st = _uiState.value
        val pState = playerState.value
        if (st.childLock.isLocked ||
            st.showChildLockModal ||
            st.showExitConfirmDialog ||
            st.showUpdateDialog ||
            pState.errorMessage != null ||
            st.isTopNavFocused ||
            st.isLiveSearchOpen ||
            st.isVodSearchOpen ||
            st.isFmSearchOpen ||
            st.isVodSourcePickerOpen ||
            st.showLiveDrawer ||
            st.showLiveMenu ||
            st.isLiveToolbarFocused ||
            st.isVodToolbarFocused ||
            st.activeVodPanel != VodPlayerPanel.NONE ||
            st.drama.selectedDrama != null ||
            st.drama.isSearchOpen
        ) {
            return null
        }

        if (st.isFullscreenVod) {
            val item = st.selectedVodItem ?: return null
            val key = OpenTvRepository.normalizeVodTitle(item.title)
            val alreadyFav = st.vodFavorites.any {
                it.itemId == item.id || (key.isNotEmpty() && OpenTvRepository.normalizeVodTitle(it.title) == key)
            }
            return HoldFavoriteTarget(
                title = item.title,
                isAdding = !alreadyFav,
                toggleAction = { toggleVodFavorite(item) }
            )
        }

        if (st.isFullscreenLive) {
            val ch = st.activeLiveChannel ?: return null
            val alreadyFav = ch.id in st.favoriteChannelIds
            return HoldFavoriteTarget(
                title = ch.name,
                isAdding = !alreadyFav,
                toggleAction = { toggleFavorite(ch) }
            )
        }

        if (st.drama.isFullscreen) {
            if (st.drama.showEpisodeDrawer || st.drama.showQualityDrawer) return null
            val item = st.drama.detail?.drama ?: st.drama.selectedDrama ?: return null
            val alreadyFav = item.id in st.drama.favoriteIds
            return HoldFavoriteTarget(
                title = item.title,
                isAdding = !alreadyFav,
                toggleAction = { toggleDramaFavorite(item) }
            )
        }

        if (st.selectedVodItem != null) {
            return null
        }

        return when (st.activeTab) {
            NavTab.LIVE -> {
                val ch = st.channels.find { it.id == st.previewLiveChannelId }
                    ?: st.activeLiveChannel
                    ?: return null
                val alreadyFav = ch.id in st.favoriteChannelIds
                HoldFavoriteTarget(
                    title = ch.name,
                    isAdding = !alreadyFav,
                    toggleAction = { toggleFavorite(ch) }
                )
            }
            NavTab.VOD -> {
                val hotPool = st.doubanHotItems.ifEmpty { st.vodItems }
                val item = hotPool.find { it.id == st.spotlightVodId }
                    ?: hotPool.firstOrNull()
                    ?: return null
                val key = OpenTvRepository.normalizeVodTitle(item.title)
                val alreadyFav = st.vodFavorites.any {
                    it.itemId == item.id || (key.isNotEmpty() && OpenTvRepository.normalizeVodTitle(it.title) == key)
                }
                HoldFavoriteTarget(
                    title = item.title,
                    isAdding = !alreadyFav,
                    toggleAction = { toggleVodFavorite(item) }
                )
            }
            NavTab.DRAMA -> {
                val item = st.drama.focusedDrama ?: return null
                val alreadyFav = item.id in st.drama.favoriteIds
                HoldFavoriteTarget(
                    title = item.title,
                    isAdding = !alreadyFav,
                    toggleAction = { toggleDramaFavorite(item) }
                )
            }
            NavTab.FM -> {
                val allFm = (st.fmStations + st.fmLocalStations + st.fmOnlineStations)
                val station = st.fmHeroStationId?.let { hid -> allFm.find { it.id == hid } }
                    ?: st.activeFmStation
                    ?: return null
                val alreadyFav = station.id in st.fmFavoriteIds
                HoldFavoriteTarget(
                    title = station.name,
                    isAdding = !alreadyFav,
                    toggleAction = { toggleFmFavorite(station) }
                )
            }
            else -> null
        }
    }

    fun hasHoldFavoriteTarget(): Boolean = resolveHoldFavoriteTarget() != null

    fun beginHoldFavorite() {
        val target = resolveHoldFavoriteTarget() ?: return
        holdFavoriteJob?.cancel()
        holdFavoriteCompleted = false
        holdFavoriteVisualShown = false
        _holdFavoriteHud.value = HoldFavoriteHudState(visible = false)

        holdFavoriteJob = viewModelScope.launch {
            val graceMs = 280L
            val animDurationMs = 2720
            delay(graceMs)
            holdFavoriteVisualShown = true
            val sessionId = ++holdFavoriteSessionCounter
            _holdFavoriteHud.value = HoldFavoriteHudState(
                visible = true,
                holdSessionId = sessionId,
                durationMs = animDurationMs,
                completed = false,
                isAdding = target.isAdding,
                targetTitle = target.title
            )
            delay(animDurationMs.toLong())
            holdFavoriteCompleted = true
            target.toggleAction()
            _holdFavoriteHud.value = HoldFavoriteHudState(
                visible = true,
                holdSessionId = sessionId,
                durationMs = animDurationMs,
                completed = true,
                isAdding = target.isAdding,
                targetTitle = target.title
            )
            delay(900L)
            _holdFavoriteHud.value = HoldFavoriteHudState(visible = false)
        }
    }

    fun endHoldFavorite(): HoldFavoriteEndResult {
        if (holdFavoriteCompleted) {
            holdFavoriteCompleted = false
            holdFavoriteVisualShown = false
            return HoldFavoriteEndResult.HOLD_COMPLETED
        }
        val wasShown = holdFavoriteVisualShown
        holdFavoriteJob?.cancel()
        holdFavoriteJob = null
        holdFavoriteVisualShown = false
        _holdFavoriteHud.value = HoldFavoriteHudState(visible = false)
        return if (wasShown) HoldFavoriteEndResult.HOLD_CANCELLED else HoldFavoriteEndResult.SHORT_PRESS
    }

    fun exitFullscreenPlayer() {
        backExitGuard.reset()
        toastJob?.cancel()
        holdFavoriteJob?.cancel()
        holdFavoriteCompleted = false
        holdFavoriteVisualShown = false
        _holdFavoriteHud.value = HoldFavoriteHudState(visible = false)
        vodQuickFeedbackJob?.cancel()
        vodVariantPreloadJob?.cancel()
        vodQualityProbeJob?.cancel()
        saveCurrentVodProgress()
        vodProgressSaveJob?.cancel()
        zapDebounceJob?.cancel()
        subtitleSearchJob?.cancel()
        subtitleDownloadJob?.cancel()
        val keepLivePreview = _uiState.value.isFullscreenLive &&
            _uiState.value.activeTab == NavTab.LIVE &&
            _uiState.value.activeLiveChannel != null
        if (!keepLivePreview) {
            loadedLiveUrl = null
            playerController.stop()
        }
        _uiState.update {
            it.copy(
                isFullscreenLive = false,
                isFullscreenVod = false,
                isLiveToolbarFocused = false,
                isLiveSearchOpen = false,
                liveSearchQuery = "",
                showLiveDrawer = false,
                showLiveMenu = false,
                activeVodPanel = VodPlayerPanel.NONE,
                showOsd = false,
                toastMessage = null,
                vodQuickFeedback = null,
                activeExternalSubtitle = null,
                externalSubtitleCues = emptyList(),
                subtitleOffsetMs = 0L,
                isSearchingSubtitles = false,
                isLoadingSubtitle = false,
                isProbingVodQuality = false,
                drama = it.drama.copy(
                    isFullscreen = false,
                    showEpisodeDrawer = false,
                    showQualityDrawer = false,
                    isResolvingEpisode = false,
                    episodeError = null
                )
            )
        }
    }

    fun handleBackPress(): Boolean {
        val st = _uiState.value
        if (st.childLock.isLocked) {
            showToast("小熊休息中 · 请点击「家长解锁」输入密码")
            return true
        }
        if (st.showExitConfirmDialog) {
            _uiState.update { it.copy(showExitConfirmDialog = false) }
            return true
        }
        if (st.showUpdateDialog) {
            dismissUpdateDialog()
            return true
        }
        if (_unifiedSearchState.value.isOpen) {
            closeUnifiedSearch()
            return true
        }
        if (st.isTopNavFocused) {
            returnFocusToContent()
            return true
        }
        if (st.showChildLockModal) {
            _uiState.update { it.copy(showChildLockModal = false) }
            return true
        }
        if (st.showLiveMenu) {
            closeLiveMenu()
            return true
        }
        if (st.showLiveDrawer) {
            backExitGuard.reset()
            _uiState.update { it.copy(showLiveDrawer = false) }
            return true
        }
        if (st.isFullscreenLive && st.isLiveToolbarFocused) {
            blurLiveToolbar()
            hideOsd()
            return true
        }
        if (st.activeVodPanel != VodPlayerPanel.NONE) {
            closeVodPanel()
            return true
        }
        if (st.drama.showEpisodeDrawer || st.drama.showQualityDrawer) {
            closeDramaDrawers()
            return true
        }
        if ((st.isFullscreenVod || st.drama.isFullscreen) && st.showOsd) {
            hideOsd()
            return true
        }
        if (st.isFullscreenLive || st.isFullscreenVod || st.drama.isFullscreen) {
            when (backExitGuard.onBackPressed(SystemClock.elapsedRealtime())) {
                DoubleBackExitGuard.Result.CONFIRM_EXIT -> {
                    if (st.drama.isFullscreen) exitDramaPlayer() else exitFullscreenPlayer()
                }
                DoubleBackExitGuard.Result.ARM_AND_PROMPT -> showToast("再按一次返回键退出播放", durationMs = 3000L)
                DoubleBackExitGuard.Result.IGNORE_BOUNCE -> Unit
            }
            return true
        }
        if (st.activeTab == NavTab.LIVE && (st.isLiveSearchOpen || st.liveSearchQuery.isNotBlank())) {
            closeLiveSearch()
            return true
        }
        if (st.activeTab == NavTab.FM && (st.isFmSearchOpen || st.fmQuery.isNotBlank())) {
            closeFmSearch()
            return true
        }
        if (st.activeFmStation != null && st.activeTab == NavTab.FM) {
            stopFm()
            return true
        }
        if (st.isVodSourcePickerOpen) {
            closeVodSourcePicker()
            return true
        }
        if (st.selectedVodItem != null) {
            closeVodDetail()
            return true
        }
        if (st.activeTab == NavTab.VOD && st.submittedVodSearch.isNotBlank()) {
            clearVodSearch()
            return true
        }
        if (st.activeTab == NavTab.VOD && st.isVodSearchOpen) {
            closeVodSearch()
            return true
        }
        if (st.drama.selectedDrama != null) {
            closeDramaDetail()
            return true
        }
        if (st.activeTab == NavTab.DRAMA && st.drama.submittedQuery.isNotBlank()) {
            clearDramaSearch()
            return true
        }
        if (st.activeTab == NavTab.DRAMA && st.drama.isSearchOpen) {
            closeDramaSearch()
            return true
        }
        _uiState.update { it.copy(showExitConfirmDialog = true) }
        return true
    }

    private fun handleStreamReady() {
        val st = _uiState.value
        if (st.activeTab == NavTab.LIVE) {
            val ch = st.activeLiveChannel
            if (ch != null && st.activeLiveRouteIdx in ch.routes.indices) {
                healthyLiveRouteMap[ch.id] = st.activeLiveRouteIdx
                failedLiveRouteIndices.remove(st.activeLiveRouteIdx)
                val url = ch.routes[st.activeLiveRouteIdx]
                val elapsed = (SystemClock.elapsedRealtime() - liveStartedAtMs).toInt().coerceIn(1, 30_000)
                val pState = playerState.value
                viewModelScope.launch(Dispatchers.IO) {
                    liveRouteRacer.recordSuccess(ch.id, url, elapsed, pState.videoWidth, pState.videoHeight)
                }
            }
        }
    }

    private fun handleVideoSizeResolved(width: Int, height: Int) {
        if (width <= 0 || height <= 0) return
        val st = _uiState.value
        if (st.activeTab == NavTab.LIVE) {
            val ch = st.activeLiveChannel ?: return
            val url = ch.routes.getOrNull(st.activeLiveRouteIdx) ?: return
            viewModelScope.launch(Dispatchers.IO) {
                liveRouteRacer.recordVideoResolution(ch.id, url, width, height)
            }
        }
    }

    private fun failoverToNextLiveRoute(
        ch: LiveChannel,
        st: OpenTvUiState,
        reasonPrefix: String
    ): Boolean {
        if (ch.routes.size <= 1) return false
        if (st.activeLiveRouteIdx in ch.routes.indices) {
            val badUrl = ch.routes[st.activeLiveRouteIdx]
            viewModelScope.launch(Dispatchers.IO) {
                liveRouteRacer.recordFailure(ch.id, badUrl)
            }
        }
        if (failedLiveChannelId != ch.id) {
            failedLiveChannelId = ch.id
            failedLiveRouteIndices.clear()
        }
        failedLiveRouteIndices.add(st.activeLiveRouteIdx)
        val nextIdx = (1 until ch.routes.size)
            .map { (st.activeLiveRouteIdx + it) % ch.routes.size }
            .firstOrNull { it !in failedLiveRouteIndices }
            ?: return false
        if (st.isFullscreenLive) {
            showToast("$reasonPrefix，自动切至线路 ${nextIdx + 1}/${ch.routes.size}")
            playLiveChannel(ch, nextIdx, keepDrawerOpen = true)
        } else {
            previewLiveInLobby(ch, nextIdx)
        }
        return true
    }

    private fun handleFrequentLiveRebuffer() {
        val st = _uiState.value
        if (!st.settings.autoFailover) return
        if (st.activeTab == NavTab.LIVE) {
            val ch = st.activeLiveChannel ?: return
            failoverToNextLiveRoute(ch, st, "当前线路卡顿")
            return
        }
        if (st.isFullscreenVod) {
            val curItem = st.selectedVodItem ?: return
            if (st.selectedVodVariants.size > 1) {
                saveCurrentVodProgress(updateUiState = false)
                failedVodSiteIds.add(curItem.siteId)
                val nextVariant = st.selectedVodVariants.firstOrNull {
                    it.siteId !in failedVodSiteIds && it.episodes.isNotEmpty()
                }
                if (nextVariant != null) {
                    val targetEpIdx = st.activeVodEpisodeIdx.coerceIn(0, nextVariant.episodes.lastIndex)
                    showToast("当前片源多次卡顿，自动切至「${nextVariant.siteName}」继续播放")
                    playVodEpisode(nextVariant, targetEpIdx, resumeFromHistory = true)
                }
            }
        }
    }

    private fun handlePlaybackError(reason: String) {
        val st = _uiState.value
        if (st.activeTab == NavTab.LIVE) {
            val ch = st.activeLiveChannel
            if (ch != null && st.settings.autoFailover &&
                failoverToNextLiveRoute(ch, st, "线路 ${st.activeLiveRouteIdx + 1} 不可用")
            ) {
                return
            }
            if (ch != null && st.activeLiveRouteIdx in ch.routes.indices) {
                val badUrl = ch.routes[st.activeLiveRouteIdx]
                viewModelScope.launch(Dispatchers.IO) {
                    liveRouteRacer.recordFailure(ch.id, badUrl)
                }
            }
        }
        if (st.isFullscreenVod && st.settings.autoFailover) {
            val curItem = st.selectedVodItem
            if (curItem != null && st.selectedVodVariants.size > 1) {
                failedVodSiteIds.add(curItem.siteId)
                val nextVariant = st.selectedVodVariants.firstOrNull {
                    it.siteId !in failedVodSiteIds && it.episodes.isNotEmpty()
                }
                if (nextVariant != null) {
                    val targetEpIdx = st.activeVodEpisodeIdx.coerceIn(0, nextVariant.episodes.lastIndex)
                    showToast("当前片源异常，自动切至「${nextVariant.siteName}」继续播放")
                    playVodEpisode(nextVariant, targetEpIdx, resumeFromHistory = true)
                    return
                }
            }
        }
        if (st.activeFmStation != null && st.activeTab == NavTab.FM) {
            val station = st.activeFmStation
            val routes = station.allRoutes
            if (routes.size > 1 && st.activeFmRouteIdx < routes.lastIndex) {
                val nextIdx = st.activeFmRouteIdx + 1
                showToast("${station.name} 正在切换备用线路 (${nextIdx + 1}/${routes.size})")
                playFmStation(station, nextIdx)
                return
            }
            _uiState.update {
                it.copy(fmErrorMessage = "「${station.name}」当前电台流暂不可用，请切换其他频率")
            }
        }
        if (st.drama.isFullscreen) {
            val d = st.drama
            val dramaItem = d.selectedDrama ?: d.detail?.drama
            val stream = d.activeStream
            if (dramaItem != null && !d.usingBackupUrl && stream != null && stream.backupUrl.isNotBlank()) {
                showToast("主线路播放异常，自动切换备用线路")
                playDramaEpisode(
                    drama = dramaItem,
                    episodeIdx = d.activeEpisodeIdx,
                    preferredDefinition = stream.definition,
                    useBackupUrl = true
                )
                return
            }
            _uiState.update {
                it.copy(
                    drama = it.drama.copy(
                        episodeError = reason.ifBlank { "当前剧集播放异常" },
                        isResolvingEpisode = false
                    )
                )
            }
        }
        TvDiagnostics.log("UI", "Playback stopped with error: $reason")
    }

    private fun handlePlaybackEnded() {
        val st = _uiState.value
        if (st.drama.isFullscreen) {
            val eps = st.drama.detail?.episodes.orEmpty()
            val nextIdx = st.drama.activeEpisodeIdx + 1
            val dramaItem = st.drama.selectedDrama ?: st.drama.detail?.drama
            if (dramaItem != null && nextIdx in eps.indices) {
                showToast("自动连播：${eps[nextIdx].title}")
                playDramaEpisode(dramaItem, nextIdx)
            } else {
                showToast("本剧已全部播放完毕")
            }
            return
        }
        if (st.isFullscreenVod && st.settings.autoPlayNextEpisode) {
            val item = st.selectedVodItem
            if (item != null && st.activeVodEpisodeIdx + 1 < item.episodes.size) {
                val nextEp = st.activeVodEpisodeIdx + 1
                showToast("自动连播：${item.episodes[nextEp].name}")
                playVodEpisode(item, nextEp)
            }
        }
    }

    // ==================== Short Drama (短剧) ====================

    fun bootstrapDramaIfNeeded() {
        if (hasBootstrappedDrama) return
        hasBootstrappedDrama = true
        viewModelScope.launch(Dispatchers.IO) {
            val records = dramaRepo.loadWatchRecords()
            val history = if (records.isNotEmpty()) {
                records.associate { it.seriesId to it.episodeIdx }
            } else {
                dramaRepo.loadWatchHistory()
            }
            _uiState.update {
                it.copy(
                    drama = it.drama.copy(
                        watchHistory = history,
                        watchRecords = records
                    )
                )
            }
        }
        selectDramaChannel(_uiState.value.drama.activeChannelLabel)
    }

    fun selectDramaChannel(label: String) {
        val channel = DramaChannel.ALL.firstOrNull { it.label == label } ?: DramaChannel.ALL.first()
        dramaLoadJob?.cancel()
        if (channel.isHistory) {
            _uiState.update {
                it.copy(
                    drama = it.drama.copy(
                        activeChannelLabel = channel.label,
                        cursor = "",
                        hasMore = false,
                        isLoading = false,
                        isLoadingMore = false,
                        errorMessage = null,
                        submittedQuery = "",
                        searchResults = emptyList()
                    )
                )
            }
            return
        }
        _uiState.update {
            it.copy(
                drama = it.drama.copy(
                    activeChannelLabel = channel.label,
                    items = if (it.drama.activeChannelLabel == channel.label) it.drama.items else emptyList(),
                    cursor = "",
                    hasMore = false,
                    isLoading = true,
                    isLoadingMore = false,
                    errorMessage = null,
                    submittedQuery = "",
                    searchResults = emptyList()
                )
            )
        }
        dramaLoadJob = viewModelScope.launch {
            try {
                val page = withContext(Dispatchers.IO) {
                    if (channel.isRank) dramaRepo.hotRank() else dramaRepo.discover(channel.wire)
                }
                _uiState.update {
                    it.copy(
                        drama = it.drama.copy(
                            items = page.items,
                            cursor = page.cursor,
                            hasMore = page.hasMore,
                            isLoading = false,
                            errorMessage = if (page.items.isEmpty()) "当前频道暂无短剧" else null
                        )
                    )
                }
            } catch (e: DramaApiException) {
                _uiState.update {
                    it.copy(
                        drama = it.drama.copy(
                            isLoading = false,
                            errorMessage = e.userMessage
                        )
                    )
                }
            } catch (e: kotlinx.coroutines.CancellationException) {
                throw e
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        drama = it.drama.copy(
                            isLoading = false,
                            errorMessage = e.message ?: "加载短剧失败"
                        )
                    )
                }
            }
        }
    }

    fun clearDramaHistory() {
        viewModelScope.launch(Dispatchers.IO) {
            dramaRepo.clearWatchRecords()
        }
        _uiState.update {
            it.copy(
                drama = it.drama.copy(
                    watchHistory = emptyMap(),
                    watchRecords = emptyList()
                )
            )
        }
        showToast("已清空短剧观看历史")
    }

    fun focusDramaItem(item: DramaItem?) {
        val current = _uiState.value.drama.focusedDrama
        if (current?.id == item?.id) return
        _uiState.update {
            it.copy(drama = it.drama.copy(focusedDrama = item))
        }
    }

    fun toggleDramaFavorite(item: DramaItem) {
        if (item.id.isBlank()) return
        val existing = _uiState.value.drama.favorites
        val alreadyFav = existing.any { it.seriesId == item.id }
        val updated = if (alreadyFav) {
            existing.filterNot { it.seriesId == item.id }
        } else {
            val record = DramaFavoriteRecord(
                seriesId = item.id,
                title = item.title,
                coverUrl = item.coverUrl,
                kind = item.kind,
                category = item.category,
                episodeCount = item.episodeCount,
                savedAtMs = System.currentTimeMillis()
            )
            (listOf(record) + existing).take(200)
        }
        val updatedIds = updated.map { it.seriesId }.toSet()
        _uiState.update {
            it.copy(
                drama = it.drama.copy(
                    favorites = updated,
                    favoriteIds = updatedIds
                )
            )
        }
        viewModelScope.launch(Dispatchers.IO) {
            dramaRepo.saveFavorites(updated)
        }
        showToast(if (alreadyFav) "已取消收藏「${item.title}」" else "已收藏短剧「${item.title}」")
    }

    fun openFavoriteDrama(record: DramaFavoriteRecord) {
        selectTab(NavTab.DRAMA)
        openDramaDetail(record.toDramaItem())
    }

    fun refreshDramas() {
        selectDramaChannel(_uiState.value.drama.activeChannelLabel)
    }

    fun loadMoreDramas() {
        val d = _uiState.value.drama
        if (d.isLoading || d.isLoadingMore || !d.hasMore || d.cursor.isBlank()) return
        val channel = DramaChannel.ALL.firstOrNull { it.label == d.activeChannelLabel } ?: DramaChannel.ALL.first()
        val isSearch = d.submittedQuery.isNotBlank()
        _uiState.update { it.copy(drama = it.drama.copy(isLoadingMore = true)) }
        viewModelScope.launch {
            try {
                val page = withContext(Dispatchers.IO) {
                    when {
                        isSearch -> dramaRepo.search(d.submittedQuery, d.cursor)
                        channel.isRank -> dramaRepo.hotRank(d.cursor)
                        else -> dramaRepo.discover(channel.wire, d.cursor)
                    }
                }
                _uiState.update { cur ->
                    val existing = if (isSearch) cur.drama.searchResults else cur.drama.items
                    val seen = existing.mapTo(HashSet(existing.size)) { it.id }
                    val fresh = page.items.filter { seen.add(it.id) }
                    cur.copy(
                        drama = if (isSearch) {
                            cur.drama.copy(
                                searchResults = existing + fresh,
                                cursor = page.cursor,
                                hasMore = page.hasMore && fresh.isNotEmpty(),
                                isLoadingMore = false
                            )
                        } else {
                            cur.drama.copy(
                                items = existing + fresh,
                                cursor = page.cursor,
                                hasMore = page.hasMore && fresh.isNotEmpty(),
                                isLoadingMore = false
                            )
                        }
                    )
                }
            } catch (_: Exception) {
                _uiState.update { it.copy(drama = it.drama.copy(isLoadingMore = false)) }
            }
        }
    }

    fun openDramaSearch() {
        _uiState.update {
            it.copy(
                isTopNavFocused = false,
                drama = it.drama.copy(isSearchOpen = true)
            )
        }
    }

    fun closeDramaSearch() {
        _uiState.update {
            it.copy(drama = it.drama.copy(isSearchOpen = false))
        }
    }

    fun updateDramaSearchQuery(q: String) {
        _uiState.update {
            it.copy(drama = it.drama.copy(searchQuery = q))
        }
    }

    fun submitDramaSearch(q: String) {
        val clean = q.trim()
        if (clean.isEmpty()) {
            clearDramaSearch()
            return
        }
        if (OpenTvRepository.isUnsafeContent(clean)) {
            showToast("当前关键词受内容安全策略保护")
            return
        }
        dramaSearchJob?.cancel()
        _uiState.update {
            it.copy(
                drama = it.drama.copy(
                    isSearchOpen = false,
                    searchQuery = clean,
                    submittedQuery = clean,
                    isSearching = true,
                    searchResults = emptyList(),
                    errorMessage = null
                )
            )
        }
        dramaSearchJob = viewModelScope.launch {
            try {
                val page = withContext(Dispatchers.IO) { dramaRepo.search(clean) }
                _uiState.update {
                    it.copy(
                        drama = it.drama.copy(
                            searchResults = page.items,
                            cursor = page.cursor,
                            hasMore = page.hasMore,
                            isSearching = false,
                            errorMessage = if (page.items.isEmpty()) "未找到相关短剧" else null
                        )
                    )
                }
            } catch (e: DramaApiException) {
                _uiState.update {
                    it.copy(
                        drama = it.drama.copy(
                            isSearching = false,
                            errorMessage = e.userMessage
                        )
                    )
                }
            } catch (e: kotlinx.coroutines.CancellationException) {
                throw e
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        drama = it.drama.copy(
                            isSearching = false,
                            errorMessage = e.message ?: "搜索失败"
                        )
                    )
                }
            }
        }
    }

    fun clearDramaSearch() {
        dramaSearchJob?.cancel()
        _uiState.update {
            it.copy(
                drama = it.drama.copy(
                    isSearchOpen = false,
                    searchQuery = "",
                    submittedQuery = "",
                    searchResults = emptyList(),
                    isSearching = false,
                    errorMessage = null
                )
            )
        }
    }

    fun openDramaDetail(drama: DramaItem) {
        dramaDetailJob?.cancel()
        val lastEpIdx = _uiState.value.drama.watchHistory[drama.id] ?: 0
        _uiState.update {
            it.copy(
                drama = it.drama.copy(
                    selectedDrama = drama,
                    detail = null,
                    isLoadingDetail = true,
                    detailError = null,
                    activeEpisodeIdx = lastEpIdx
                )
            )
        }
        dramaDetailJob = viewModelScope.launch {
            try {
                val detail = withContext(Dispatchers.IO) { dramaRepo.getSeriesDetail(drama.id) }
                val safeEpIdx = lastEpIdx.coerceIn(0, (detail.episodes.size - 1).coerceAtLeast(0))
                _uiState.update {
                    it.copy(
                        drama = it.drama.copy(
                            selectedDrama = detail.drama,
                            detail = detail,
                            isLoadingDetail = false,
                            detailError = null,
                            activeEpisodeIdx = safeEpIdx
                        )
                    )
                }
            } catch (e: DramaApiException) {
                _uiState.update {
                    it.copy(
                        drama = it.drama.copy(
                            isLoadingDetail = false,
                            detailError = e.userMessage
                        )
                    )
                }
            } catch (e: kotlinx.coroutines.CancellationException) {
                throw e
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        drama = it.drama.copy(
                            isLoadingDetail = false,
                            detailError = e.message ?: "获取剧集详情失败"
                        )
                    )
                }
            }
        }
    }

    fun closeDramaDetail() {
        dramaDetailJob?.cancel()
        _uiState.update {
            it.copy(
                drama = it.drama.copy(
                    selectedDrama = null,
                    detail = null,
                    isLoadingDetail = false,
                    detailError = null
                )
            )
        }
    }

    fun playDramaEpisode(
        drama: DramaItem,
        episodeIdx: Int,
        preferredDefinition: String? = null,
        useBackupUrl: Boolean = false
    ) {
        dramaResolveJob?.cancel()
        dramaPreloadJob?.cancel()
        backExitGuard.reset()
        loadedLiveUrl = null
        val curDetail = _uiState.value.drama.detail?.takeIf { it.drama.id == drama.id }
        _uiState.update {
            it.copy(
                isFullscreenLive = false,
                isFullscreenVod = false,
                drama = it.drama.copy(
                    selectedDrama = curDetail?.drama ?: drama,
                    isFullscreen = true,
                    activeEpisodeIdx = episodeIdx.coerceAtLeast(0),
                    isResolvingEpisode = true,
                    episodeError = null,
                    usingBackupUrl = useBackupUrl,
                    showEpisodeDrawer = false,
                    showQualityDrawer = false
                )
            )
        }
        revealOsd(4000L)

        dramaResolveJob = viewModelScope.launch {
            try {
                val detail = curDetail ?: withContext(Dispatchers.IO) {
                    dramaRepo.getSeriesDetail(drama.id)
                }
                if (detail.episodes.isEmpty()) {
                    _uiState.update {
                        it.copy(
                            drama = it.drama.copy(
                                selectedDrama = detail.drama,
                                detail = detail,
                                isResolvingEpisode = false,
                                episodeError = "该剧暂未开播或暂无可用分集"
                            )
                        )
                    }
                    return@launch
                }
                val safeIdx = episodeIdx.coerceIn(0, detail.episodes.lastIndex)
                val episode = detail.episodes[safeIdx]
                if (!episode.playable) {
                    _uiState.update {
                        it.copy(
                            drama = it.drama.copy(
                                selectedDrama = detail.drama,
                                detail = detail,
                                activeEpisodeIdx = safeIdx,
                                isResolvingEpisode = false,
                                episodeError = "第 ${episode.number} 集暂不可播"
                            )
                        )
                    }
                    return@launch
                }

                val bundle = withContext(Dispatchers.IO) { dramaRepo.resolvePlayback(episode.id) }
                val stream = bundle.bestStream(preferredDefinition)
                if (stream == null) {
                    val err = if (bundle.allUndecodable) {
                        "当前分集编码 (ByteVC2) 暂不支持硬解，请尝试下一集"
                    } else {
                        "未获取到可用的播放地址"
                    }
                    _uiState.update {
                        it.copy(
                            drama = it.drama.copy(
                                selectedDrama = detail.drama,
                                detail = detail,
                                activeEpisodeIdx = safeIdx,
                                activeBundle = bundle,
                                activeStream = null,
                                isResolvingEpisode = false,
                                episodeError = err
                            )
                        )
                    }
                    return@launch
                }

                val targetUrl = if (useBackupUrl && stream.backupUrl.isNotBlank()) {
                    stream.backupUrl
                } else {
                    stream.url
                }
                val keyHex = if (stream.protected) bundle.contentKeyHex else null

                val record = DramaWatchRecord(
                    seriesId = detail.drama.id,
                    title = detail.drama.title,
                    coverUrl = detail.drama.coverUrl,
                    kind = detail.drama.kind,
                    category = detail.drama.category,
                    episodeCount = detail.episodes.size.coerceAtLeast(detail.drama.episodeCount),
                    episodeIdx = safeIdx,
                    episodeNumber = episode.number,
                    watchedAtMs = System.currentTimeMillis()
                )
                val updatedRecords = withContext(Dispatchers.IO) {
                    dramaRepo.saveWatchRecord(record)
                }
                val updatedHistory = _uiState.value.drama.watchHistory.toMutableMap().apply {
                    put(detail.drama.id, safeIdx)
                }

                _uiState.update {
                    it.copy(
                        drama = it.drama.copy(
                            selectedDrama = detail.drama,
                            detail = detail,
                            activeEpisodeIdx = safeIdx,
                            activeBundle = bundle,
                            activeStream = stream,
                            usingBackupUrl = useBackupUrl,
                            isResolvingEpisode = false,
                            episodeError = null,
                            watchHistory = updatedHistory,
                            watchRecords = updatedRecords
                        )
                    )
                }

                playerController.play(
                    url = targetUrl,
                    isLive = false,
                    highestQuality = _uiState.value.settings.highestQuality,
                    playbackRate = _uiState.value.settings.playbackRate,
                    startPositionMs = 0L,
                    mode = PlaybackMode.VOD,
                    contentKeyHex = keyHex
                )
                revealOsd(4200L)

                val nextEp = detail.episodes.getOrNull(safeIdx + 1)
                if (nextEp != null && nextEp.playable) {
                    dramaPreloadJob = viewModelScope.launch(Dispatchers.IO) {
                        runCatching { dramaRepo.resolvePlayback(nextEp.id) }
                    }
                }
            } catch (e: DramaApiException) {
                _uiState.update {
                    it.copy(
                        drama = it.drama.copy(
                            isResolvingEpisode = false,
                            episodeError = e.userMessage
                        )
                    )
                }
            } catch (e: kotlinx.coroutines.CancellationException) {
                throw e
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        drama = it.drama.copy(
                            isResolvingEpisode = false,
                            episodeError = e.message ?: "播放解析失败"
                        )
                    )
                }
            }
        }
    }

    fun playNextDramaEpisode() {
        val d = _uiState.value.drama
        val detail = d.detail ?: return
        val dramaItem = d.selectedDrama ?: detail.drama
        val nextIdx = d.activeEpisodeIdx + 1
        if (nextIdx !in detail.episodes.indices) {
            showToast("已经是最后一集")
            return
        }
        playDramaEpisode(dramaItem, nextIdx, preferredDefinition = d.activeStream?.definition)
    }

    fun playPrevDramaEpisode() {
        val d = _uiState.value.drama
        val detail = d.detail ?: return
        val dramaItem = d.selectedDrama ?: detail.drama
        val prevIdx = d.activeEpisodeIdx - 1
        if (prevIdx !in detail.episodes.indices) {
            showToast("已经是第一集")
            return
        }
        playDramaEpisode(dramaItem, prevIdx, preferredDefinition = d.activeStream?.definition)
    }

    fun switchDramaDefinition(definition: String) {
        val d = _uiState.value.drama
        val bundle = d.activeBundle ?: return
        val stream = bundle.bestStream(definition) ?: return
        val keyHex = if (stream.protected) bundle.contentKeyHex else null
        val curPos = playerController.exoPlayer.currentPosition.coerceAtLeast(0L)
        _uiState.update {
            it.copy(
                drama = it.drama.copy(
                    activeStream = stream,
                    usingBackupUrl = false,
                    showQualityDrawer = false
                )
            )
        }
        playerController.play(
            url = stream.url,
            isLive = false,
            highestQuality = true,
            playbackRate = _uiState.value.settings.playbackRate,
            startPositionMs = curPos,
            mode = PlaybackMode.VOD,
            contentKeyHex = keyHex
        )
        showToast("已切换画质：${stream.displayLabel}")
    }

    fun toggleDramaEpisodeDrawer() {
        _uiState.update {
            val next = !it.drama.showEpisodeDrawer
            it.copy(
                drama = it.drama.copy(
                    showEpisodeDrawer = next,
                    showQualityDrawer = false
                ),
                showOsd = true
            )
        }
        revealOsd(12_000L)
    }

    fun toggleDramaQualityDrawer() {
        _uiState.update {
            val next = !it.drama.showQualityDrawer
            it.copy(
                drama = it.drama.copy(
                    showQualityDrawer = next,
                    showEpisodeDrawer = false
                ),
                showOsd = true
            )
        }
        revealOsd(12_000L)
    }

    fun closeDramaDrawers() {
        _uiState.update {
            it.copy(
                drama = it.drama.copy(
                    showEpisodeDrawer = false,
                    showQualityDrawer = false
                )
            )
        }
    }

    fun exitDramaPlayer() {
        backExitGuard.reset()
        dramaResolveJob?.cancel()
        dramaPreloadJob?.cancel()
        playerController.stop()
        _uiState.update {
            it.copy(
                showOsd = false,
                vodQuickFeedback = null,
                drama = it.drama.copy(
                    isFullscreen = false,
                    isResolvingEpisode = false,
                    episodeError = null,
                    showEpisodeDrawer = false,
                    showQualityDrawer = false
                )
            )
        }
    }

    override fun onCleared() {
        playerController.release()
        super.onCleared()
    }
}
