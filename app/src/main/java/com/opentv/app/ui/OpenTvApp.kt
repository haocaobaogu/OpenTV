@file:kotlin.OptIn(
    androidx.compose.foundation.ExperimentalFoundationApi::class,
    androidx.compose.ui.ExperimentalComposeUiApi::class
)

package com.opentv.app.ui

import android.content.Context
import android.net.Uri
import android.os.Build
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.view.inputmethod.InputMethodManager
import android.widget.FrameLayout
import androidx.annotation.OptIn
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.Crossfade
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.focusable
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items as gridItems
import androidx.compose.foundation.lazy.grid.itemsIndexed as gridItemsIndexed
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Star
import com.opentv.app.ui.icons.AspectRatio
import com.opentv.app.ui.icons.Bedtime
import com.opentv.app.ui.icons.ChevronLeft
import com.opentv.app.ui.icons.ChevronRight
import com.opentv.app.ui.icons.FastForward
import com.opentv.app.ui.icons.FastRewind
import com.opentv.app.ui.icons.FavoriteBorder
import com.opentv.app.ui.icons.Fullscreen
import com.opentv.app.ui.icons.GraphicEq
import com.opentv.app.ui.icons.HighQuality
import com.opentv.app.ui.icons.Pause
import com.opentv.app.ui.icons.SkipNext
import com.opentv.app.ui.icons.SkipPrevious
import com.opentv.app.ui.icons.Speed
import com.opentv.app.ui.icons.Stop
import com.opentv.app.ui.icons.Subtitles
import com.opentv.app.ui.icons.SwapHoriz
import com.opentv.app.ui.icons.Tune
import com.opentv.app.ui.icons.Tv
import com.opentv.app.ui.icons.VideoLibrary
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.State
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.layout.positionInParent
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.IntOffset
import kotlin.math.abs
import kotlin.math.roundToInt
import androidx.compose.ui.Alignment
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusProperties
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.focusRestorer
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.onPreviewKeyEvent
import androidx.compose.ui.input.key.type
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.compose.ui.zIndex
import androidx.media3.common.util.UnstableApi
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.AspectRatioFrameLayout
import androidx.media3.ui.PlayerView
import com.opentv.app.data.OpenTvRepository
import com.opentv.app.data.TvDiagnostics
import com.opentv.app.model.AspectMode
import com.opentv.app.model.DoubanHotShelf
import com.opentv.app.model.FmStation
import com.opentv.app.model.LiveChannel
import com.opentv.app.model.NavTab
import com.opentv.app.model.PlayerUiState
import com.opentv.app.model.SettingsCategory
import com.opentv.app.model.SubtitleStyleSettings
import com.opentv.app.model.VodAggregatedGroup
import com.opentv.app.model.VodFavoriteRecord
import com.opentv.app.model.VodFeedbackKind
import com.opentv.app.model.VodItem
import com.opentv.app.model.VodPlayerPanel
import com.opentv.app.model.VodQuickFeedback
import com.opentv.app.model.VodStreamProbeResult
import com.opentv.app.model.VodSite
import com.opentv.app.model.VodWatchRecord
import com.opentv.app.player.PlaybackProgressState
import com.opentv.app.player.SubtitleParser
import com.opentv.app.ui.drama.DramaDetailOverlay
import com.opentv.app.ui.drama.DramaLobbyScreen
import com.opentv.app.ui.drama.FullscreenDramaPlayer
import com.opentv.app.ui.input.LocalInteractionMode
import com.opentv.app.ui.input.rememberInteractionModeState
import com.opentv.app.ui.player.LiveEpgBanner
import com.opentv.app.ui.player.NumericChannelHud
import com.opentv.app.ui.player.PlayerTouchGestureLayer
import com.opentv.app.ui.player.RichVodSubtitleOverlay
import com.opentv.app.ui.player.StructuredPlayerErrorOverlay
import com.opentv.app.ui.player.VodAudioTrackDrawer
import com.opentv.app.ui.search.UnifiedSearchOverlay
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

private const val EPISODE_CHUNK_SIZE = 20

@Composable
fun OpenTvApp(
    viewModel: OpenTvViewModel,
    onOpenExternalUrl: (String) -> Unit,
    onInstallApk: (String) -> Unit,
    onExitApp: () -> Unit,
    onEnterPip: () -> Unit = {},
    isInPipMode: Boolean = false
) {
    val uiState by viewModel.uiState.collectAsState()
    val playerState by viewModel.playerState.collectAsState()
    val unifiedSearch by viewModel.unifiedSearchState.collectAsState()
    val metrics = rememberTvLayoutMetrics()
    val interactionMode = rememberInteractionModeState(uiState.settings.interactionMode)

    CompositionLocalProvider(
        LocalTvMetrics provides metrics,
        LocalInteractionMode provides interactionMode
    ) {
        val showVideoCanvas = !uiState.childLock.isLocked &&
            (uiState.isFullscreenVod ||
                uiState.drama.isFullscreen ||
                (uiState.selectedVodItem == null &&
                    uiState.drama.selectedDrama == null &&
                    !unifiedSearch.isOpen &&
                    (uiState.isFullscreenLive || (uiState.activeTab == NavTab.LIVE && uiState.channels.isNotEmpty()))))

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(TvBgDeep)
        ) {
            if (!showVideoCanvas && !uiState.childLock.isLocked) {
                CinemaAmbientBackdrop(activeTab = uiState.activeTab)
            }

            if (showVideoCanvas) {
                NativeExoVideoSurface(
                    exoPlayer = viewModel.playerController.exoPlayer,
                    aspectMode = if (uiState.isFullscreenVod || uiState.drama.isFullscreen) uiState.settings.vodAspectMode else uiState.settings.aspectMode,
                    videoWidth = playerState.videoWidth,
                    videoHeight = playerState.videoHeight,
                    hideNativeSubtitles = true,
                    modifier = Modifier.fillMaxSize()
                )
            }

            when {
                uiState.childLock.isLocked -> {
                    ChildLockScreen(onUnlock = { pin -> viewModel.unlockChildScreen(pin) })
                }

                uiState.isFullscreenLive -> {
                    if (!isInPipMode) {
                        FullscreenLivePlayer(
                            uiState = uiState,
                            playerState = playerState,
                            viewModel = viewModel,
                            onEnterPip = onEnterPip
                        )
                    }
                }

                uiState.isFullscreenVod -> {
                    if (!isInPipMode) {
                        FullscreenVodPlayer(
                            uiState = uiState,
                            playerState = playerState,
                            viewModel = viewModel,
                            onEnterPip = onEnterPip
                        )
                    }
                }

                uiState.drama.isFullscreen -> {
                    if (!isInPipMode) {
                        FullscreenDramaPlayer(
                            uiState = uiState,
                            playerState = playerState,
                            viewModel = viewModel
                        )
                    }
                }

                unifiedSearch.isOpen -> {
                    UnifiedSearchOverlay(
                        state = unifiedSearch,
                        recentSearches = uiState.recentSearches,
                        onQueryChange = { q -> viewModel.updateUnifiedSearchQuery(q) },
                        onSubmitSearch = { q -> viewModel.submitUnifiedSearch(q) },
                        onClearSearch = { viewModel.clearUnifiedSearch() },
                        onScopeChange = { sc -> viewModel.setUnifiedSearchScope(sc) },
                        onPickLive = { ch ->
                            viewModel.closeUnifiedSearch()
                            viewModel.enterLiveFullscreen(ch)
                        },
                        onPickVod = { item, variants ->
                            viewModel.closeUnifiedSearch()
                            viewModel.openVodItem(item, variants)
                        },
                        onPickFm = { station ->
                            viewModel.closeUnifiedSearch()
                            viewModel.selectTab(NavTab.FM, focusContent = false)
                            viewModel.playFmStation(station)
                        },
                        onClose = { viewModel.closeUnifiedSearch() }
                    )
                }

                uiState.showChildLockModal -> {
                    ChildLockQuickModal(
                        uiState = uiState,
                        onSelectTimer = { viewModel.startChildLockTimer(it) },
                        onLockNow = { viewModel.lockChildScreenNow() },
                        onClose = { viewModel.closeChildLockModal() }
                    )
                }

                uiState.showExitConfirmDialog -> {
                    ExitConfirmDialog(
                        onStay = { viewModel.dismissExitConfirmDialog() },
                        onExit = onExitApp
                    )
                }

                uiState.selectedVodItem != null -> {
                    val detailItem = uiState.selectedVodItem!!
                    val watchRecord = uiState.vodHistory.find {
                        it.itemId == detailItem.id ||
                            OpenTvRepository.normalizeVodTitle(it.title) == OpenTvRepository.normalizeVodTitle(detailItem.title)
                    }
                    val detailKey = OpenTvRepository.normalizeVodTitle(detailItem.title)
                    val isVodFav = uiState.vodFavorites.any {
                        it.itemId == detailItem.id || (detailKey.isNotEmpty() && OpenTvRepository.normalizeVodTitle(it.title) == detailKey)
                    }
                    VodDetailOverlay(
                        item = detailItem,
                        backdropUrl = uiState.selectedVodBackdropUrl,
                        variants = uiState.selectedVodVariants.ifEmpty { listOf(detailItem) },
                        variantProbes = uiState.vodVariantProbes,
                        isProbingQuality = uiState.isProbingVodQuality,
                        watchRecord = watchRecord,
                        isFavorite = isVodFav,
                        isSearchingSources = uiState.isSearchingVodVariants,
                        onToggleFavorite = { viewModel.toggleVodFavorite(detailItem) },
                        onSwitchVariant = { variant -> viewModel.switchVodDetailVariant(variant) },
                        onPlayEpisode = { epIdx -> viewModel.playVodEpisode(detailItem, epIdx) },
                        onFallbackSearch = {
                            viewModel.closeVodDetail()
                            viewModel.openVodSearch()
                            viewModel.searchVod(detailItem.title)
                        },
                        onClose = { viewModel.closeVodDetail() }
                    )
                }

                uiState.drama.selectedDrama != null -> {
                    DramaDetailOverlay(
                        uiState = uiState,
                        viewModel = viewModel
                    )
                }

                else -> {
                    ObsidianMainShell(
                        uiState = uiState,
                        playerState = playerState,
                        viewModel = viewModel,
                        onOpenExternalUrl = onOpenExternalUrl,
                        onInstallApk = onInstallApk
                    )
                }
            }

            if (uiState.showUpdateDialog && uiState.updateInfo?.hasUpdate == true && !uiState.childLock.isLocked) {
                UpdatePromptDialog(
                    uiState = uiState,
                    onDownloadOrInstall = { viewModel.downloadAndInstallUpdate(onInstallApk) },
                    onDismiss = { viewModel.dismissUpdateDialog() },
                    modifier = Modifier
                        .fillMaxSize()
                        .zIndex(25f)
                )
            }

            HoldFavoriteRingOverlay(
                hudStateFlow = viewModel.holdFavoriteHud,
                modifier = Modifier
                    .align(Alignment.Center)
                    .zIndex(30f)
            )

            TvToastHud(message = uiState.toastMessage)
        }
    }
}

@Composable
private fun HoldFavoriteRingOverlay(
    hudStateFlow: StateFlow<HoldFavoriteHudState>,
    modifier: Modifier = Modifier
) {
    val hud by hudStateFlow.collectAsState()
    val progressAnim = remember { Animatable(0f) }
    val sparkAnim = remember { Animatable(0f) }
    val burstScaleAnim = remember { Animatable(1f) }

    LaunchedEffect(hud.visible, hud.holdSessionId) {
        if (hud.visible && !hud.completed) {
            withContext(TvMotionScale) {
                progressAnim.snapTo(0f)
                sparkAnim.snapTo(0f)
                burstScaleAnim.snapTo(1f)
                progressAnim.animateTo(
                    targetValue = 1f,
                    animationSpec = tween(
                        durationMillis = hud.durationMs.coerceAtLeast(300),
                        easing = CubicBezierEasing(0.42f, 0.0f, 0.18f, 1.0f)
                    )
                )
            }
        } else if (!hud.visible) {
            progressAnim.snapTo(0f)
            sparkAnim.snapTo(0f)
            burstScaleAnim.snapTo(1f)
        }
    }

    LaunchedEffect(hud.completed, hud.holdSessionId) {
        if (hud.completed) {
            withContext(TvMotionScale) {
                progressAnim.snapTo(1f)
                sparkAnim.snapTo(0f)
                launch {
                    burstScaleAnim.animateTo(
                        targetValue = 1.14f,
                        animationSpec = spring(dampingRatio = 0.44f, stiffness = 360f)
                    )
                }
                sparkAnim.animateTo(
                    targetValue = 1f,
                    animationSpec = tween(durationMillis = 540, easing = FastOutSlowInEasing)
                )
            }
        }
    }

    val burstScale = burstScaleAnim.value
    val p = progressAnim.value.coerceIn(0f, 1f)
    val heartScale = when {
        hud.completed -> 1.24f * (burstScale / 1.14f)
        hud.visible -> 0.88f + 0.18f * p
        else -> 0.85f
    }
    val accentPink = Color(0xFFFF4D6D)
    val accentRed = Color(0xFFFF2D55)

    TvFadeOverlay(
        visible = hud.visible,
        modifier = modifier
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier.size(144.dp)
            ) {
                if (hud.completed) {
                    val sparkProg = sparkAnim.value.coerceIn(0f, 1f)
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val center = Offset(size.width / 2f, size.height / 2f)
                        val startR = 54.dp.toPx()
                        val endR = 68.dp.toPx()
                        val curR = startR + (endR - startR) * sparkProg
                        val alpha = (1f - sparkProg).coerceIn(0f, 1f)
                        val sparkCount = 8
                        for (i in 0 until sparkCount) {
                            val angle = Math.toRadians(i * (360.0 / sparkCount))
                            val sx = center.x + (kotlin.math.cos(angle) * curR).toFloat()
                            val sy = center.y + (kotlin.math.sin(angle) * curR).toFloat()
                            drawCircle(
                                color = (if (i % 2 == 0) accentPink else Color.White).copy(alpha = alpha),
                                radius = (3.2f - 1.2f * sparkProg).dp.toPx(),
                                center = Offset(sx, sy)
                            )
                        }
                    }
                }

                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(116.dp)
                        .graphicsLayer {
                            scaleX = burstScale
                            scaleY = burstScale
                        }
                        .shadow(22.dp, CircleShape, clip = false)
                        .clip(CircleShape)
                        .background(Color(0xDA090E1A))
                        .border(1.dp, Color(0x2EFFFFFF), CircleShape)
                ) {
                    Canvas(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(10.dp)
                    ) {
                        val strokePx = 5.5.dp.toPx()
                        val radius = (size.minDimension - strokePx) / 2f
                        val center = Offset(size.width / 2f, size.height / 2f)
                        val sweep = p * 360f
                        drawCircle(
                            color = Color.White.copy(alpha = 0.14f),
                            radius = radius,
                            center = center,
                            style = Stroke(width = strokePx)
                        )
                        drawArc(
                            brush = Brush.sweepGradient(
                                colors = listOf(accentPink, accentRed, Color(0xFFFF8FA3), accentPink)
                            ),
                            startAngle = -90f,
                            sweepAngle = sweep,
                            useCenter = false,
                            topLeft = Offset(strokePx / 2f, strokePx / 2f),
                            size = Size(size.width - strokePx, size.height - strokePx),
                            style = Stroke(width = strokePx, cap = StrokeCap.Round)
                        )
                        if (!hud.completed && sweep > 3f) {
                            val tipAngle = Math.toRadians((-90.0 + sweep))
                            val tipX = center.x + (kotlin.math.cos(tipAngle) * radius).toFloat()
                            val tipY = center.y + (kotlin.math.sin(tipAngle) * radius).toFloat()
                            drawCircle(
                                color = Color.White.copy(alpha = 0.92f),
                                radius = 3.2.dp.toPx(),
                                center = Offset(tipX, tipY)
                            )
                        }
                    }

                    Icon(
                        imageVector = if (hud.isAdding || !hud.completed) Icons.Rounded.Favorite else Icons.Rounded.FavoriteBorder,
                        contentDescription = null,
                        tint = if (hud.completed) accentRed else accentPink,
                        modifier = Modifier
                            .size(44.dp)
                            .graphicsLayer {
                                scaleX = heartScale
                                scaleY = heartScale
                            }
                    )
                }
            }

            Spacer(Modifier.height(4.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(7.dp),
                modifier = Modifier
                    .clip(CircleShape)
                    .background(Color(0xD8090E1A))
                    .border(1.dp, Color(0x28FFFFFF), CircleShape)
                    .padding(horizontal = 16.dp, vertical = 7.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(6.dp)
                        .clip(CircleShape)
                        .background(if (hud.completed) accentRed else accentPink)
                )
                val statusLabel = when {
                    hud.completed && hud.isAdding -> "已收藏 · ${hud.targetTitle}"
                    hud.completed && !hud.isAdding -> "已取消收藏 · ${hud.targetTitle}"
                    hud.isAdding -> "长按 3 秒收藏 · ${hud.targetTitle}"
                    else -> "长按 3 秒取消收藏 · ${hud.targetTitle}"
                }
                Text(
                    text = statusLabel,
                    color = Color.White,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.widthIn(max = 280.dp)
                )
            }
        }
    }
}

@Composable
private fun ObsidianMainShell(
    uiState: OpenTvUiState,
    playerState: PlayerUiState,
    viewModel: OpenTvViewModel,
    onOpenExternalUrl: (String) -> Unit,
    onInstallApk: (String) -> Unit
) {
    val metrics = LocalTvMetrics.current
    val contentFocusRequester = remember { FocusRequester() }
    val vodTopSearchFocus = remember { FocusRequester() }
    val fmTopSearchFocus = remember { FocusRequester() }

    LaunchedEffect(uiState.contentFocusRequestToken, uiState.activeTab) {
        if (!uiState.isTopNavFocused && uiState.contentFocusRequestToken > 0) {
            withFrameNanos { }
            runCatching { contentFocusRequester.requestFocus() }
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {

        CompositionLocalProvider(LocalContentFocusRequester provides contentFocusRequester) {
            CinemaTabStage(
                activeTab = uiState.activeTab,
                modifier = Modifier.fillMaxSize()
            ) { stageTab ->
                when (stageTab) {
                    NavTab.LIVE -> LiveLobbyScreen(
                        uiState = uiState,
                        playerState = playerState,
                        viewModel = viewModel
                    )
                    NavTab.VOD -> VodScreen(
                        uiState = uiState,
                        viewModel = viewModel,
                        vodTopSearchFocus = vodTopSearchFocus
                    )
                    NavTab.DRAMA -> DramaLobbyScreen(
                        uiState = uiState,
                        viewModel = viewModel
                    )
                    NavTab.FM -> FmRadioScreen(
                        uiState = uiState,
                        playerState = playerState,
                        viewModel = viewModel,
                        fmTopSearchFocus = fmTopSearchFocus
                    )
                    NavTab.FAVORITES -> FavoritesScreen(
                        uiState = uiState,
                        playerState = playerState,
                        viewModel = viewModel
                    )
                    NavTab.SETTINGS -> SettingsScreen(
                        uiState = uiState,
                        viewModel = viewModel,
                        onOpenExternalUrl = onOpenExternalUrl,
                        onInstallApk = onInstallApk
                    )
                }
            }
        }

        TvObsidianTopHeader(
            uiState = uiState,
            viewModel = viewModel,
            vodTopSearchFocus = vodTopSearchFocus,
            fmTopSearchFocus = fmTopSearchFocus,
            onOpenChildLock = { viewModel.openChildLockModal() },
            onMoveDown = {
                viewModel.returnFocusToContent()
                runCatching { contentFocusRequester.requestFocus() }
            },
            modifier = Modifier
                .align(Alignment.TopCenter)
                .zIndex(8f)
        )

        if (uiState.activeTab == NavTab.VOD && uiState.isVodSourcePickerOpen) {
            val enabledSites = remember(uiState.vodSites) { uiState.vodSites.filter { it.enabled } }
            VodSourcePickerDrawer(
                sites = enabledSites,
                activeSiteId = uiState.activeVodSiteId,
                onSelectSite = { site -> viewModel.selectVodSite(site) },
                onClose = { viewModel.closeVodSourcePicker() },
                modifier = Modifier.zIndex(18f)
            )
        }
    }
}

private fun NavTab.shortNavLabel(): String = when (this) {
    NavTab.LIVE -> "直播"
    NavTab.VOD -> "点播"
    NavTab.DRAMA -> "短剧"
    NavTab.FM -> "FM"
    NavTab.FAVORITES -> "收藏"
    NavTab.SETTINGS -> "设置"
}

@Composable
private fun TopFloatingNavPillBar(
    activeTab: NavTab,
    topNavFocusRequestToken: Int,
    onSelectTab: (NavTab, Boolean) -> Unit,
    rightEdgeFocus: FocusRequester? = null,
    settingsFocusRequester: FocusRequester? = null,
    modifier: Modifier = Modifier
) {
    val primaryTabs = remember { listOf(NavTab.LIVE, NavTab.VOD, NavTab.DRAMA, NavTab.FM, NavTab.FAVORITES) }
    val tabFocusRequesters = remember { primaryTabs.associateWith { FocusRequester() } }
    var focusedTab by remember { mutableStateOf<NavTab?>(null) }
    val interactionMode = LocalInteractionMode.current
    val density = LocalDensity.current

    // Measure each tab's (x, width) in parent coordinates for a silky spring-gliding capsule indicator
    val tabBounds = remember { androidx.compose.runtime.mutableStateMapOf<NavTab, Pair<Float, Float>>() }
    var pillHeightPx by remember { mutableIntStateOf(0) }
    val indicatorTab = focusedTab ?: activeTab.takeIf { it in primaryTabs }
    val targetBounds = indicatorTab?.let { tabBounds[it] }

    val pillX = remember { Animatable(0f) }
    val pillW = remember { Animatable(0f) }
    var hasInitializedPill by remember { mutableStateOf(false) }

    LaunchedEffect(targetBounds) {
        if (targetBounds != null) {
            val (tx, tw) = targetBounds
            if (!hasInitializedPill) {
                pillX.snapTo(tx)
                pillW.snapTo(tw)
                hasInitializedPill = true
            } else {
                val springSpec = spring<Float>(
                    dampingRatio = 0.78f,
                    stiffness = 460f
                )
                withContext(TvMotionScale) {
                    launch { pillX.animateTo(tx, springSpec) }
                    launch { pillW.animateTo(tw, springSpec) }
                }
            }
        }
    }

    LaunchedEffect(topNavFocusRequestToken) {
        if (topNavFocusRequestToken > 0) {
            withFrameNanos { }
            if (activeTab == NavTab.SETTINGS && settingsFocusRequester != null) {
                runCatching { settingsFocusRequester.requestFocus() }
            } else {
                val targetTab = if (activeTab in primaryTabs) activeTab else NavTab.LIVE
                runCatching { tabFocusRequesters[targetTab]?.requestFocus() }
            }
        }
    }

    val isSolidWhitePill = focusedTab != null || (interactionMode.isTouchMode && activeTab in primaryTabs)
    val pillVisibleAlpha by animateFloatAsState(
        targetValue = if (indicatorTab != null) 1f else 0f,
        animationSpec = tween(durationMillis = 180, easing = FastOutSlowInEasing),
        label = "nav_sliding_pill_alpha"
    )
    val pillVisibleScale by animateFloatAsState(
        targetValue = if (indicatorTab != null) 1f else 0.90f,
        animationSpec = spring(dampingRatio = 0.78f, stiffness = 460f),
        label = "nav_sliding_pill_scale"
    )
    val slidingPillColor by animateColorAsState(
        targetValue = if (isSolidWhitePill) Color.White else Color(0x2EFFFFFF),
        animationSpec = tween(durationMillis = 180, easing = FastOutSlowInEasing),
        label = "nav_sliding_pill_bg"
    )

    Box(
        contentAlignment = Alignment.CenterStart,
        modifier = modifier
            .focusRestorer()
            .clip(CircleShape)
            .background(Color(0xC20A101D))
            .border(1.dp, Color(0x2EFFFFFF), CircleShape)
            .padding(4.dp)
    ) {
        // Silky Spring-Gliding Active Capsule Indicator (smoothly fades/scales when moving to Settings)
        if (pillW.value > 1f && pillHeightPx > 0 && pillVisibleAlpha > 0.01f) {
            Box(
                modifier = Modifier
                    .graphicsLayer {
                        translationX = pillX.value
                        alpha = pillVisibleAlpha
                        scaleX = pillVisibleScale
                        scaleY = pillVisibleScale
                    }
                    .width(with(density) { pillW.value.toDp() })
                    .height(with(density) { pillHeightPx.toDp() })
                    .clip(CircleShape)
                    .background(slidingPillColor, CircleShape)
            )
        }

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            primaryTabs.forEach { tab ->
                val isIndicatorTarget = tab == indicatorTab
                val isOnWhite = isIndicatorTarget && isSolidWhitePill
                val fgColor by animateColorAsState(
                    targetValue = when {
                        isOnWhite -> TvBgDeep
                        isIndicatorTarget -> Color.White
                        else -> Color(0xA6FFFFFF)
                    },
                    animationSpec = tween(durationMillis = 160, easing = FastOutSlowInEasing),
                    label = "nav_tab_fg_${tab.name}"
                )

                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .onGloballyPositioned { coords ->
                            val x = coords.positionInParent().x
                            val w = coords.size.width.toFloat()
                            if (w > 0f) {
                                tabBounds[tab] = x to w
                                if (coords.size.height > pillHeightPx) {
                                    pillHeightPx = coords.size.height
                                }
                            }
                        }
                        .clip(CircleShape)
                        .focusRequester(tabFocusRequesters.getValue(tab))
                        .let { mod ->
                            if (tab == NavTab.FAVORITES && rightEdgeFocus != null) {
                                mod.focusProperties { right = rightEdgeFocus }
                            } else {
                                mod
                            }
                        }
                        .onFocusChanged { fs ->
                            if (fs.isFocused) {
                                focusedTab = tab
                            } else if (focusedTab == tab) {
                                focusedTab = null
                            }
                        }
                        .clickable {
                            onSelectTab(tab, true)
                        }
                        .padding(horizontal = 13.dp, vertical = 7.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        NavTabIcon(
                            tab = tab,
                            tint = fgColor,
                            modifier = Modifier.size(15.dp)
                        )
                        Text(
                            text = tab.shortNavLabel(),
                            color = fgColor,
                            fontSize = 13.5.sp,
                            fontWeight = if (isIndicatorTarget) FontWeight.Bold else FontWeight.Medium,
                            maxLines = 1
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun NavTabIcon(
    tab: NavTab,
    tint: Color,
    modifier: Modifier = Modifier
) {

    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val sw = w * 0.082f
        val stroke = Stroke(width = sw, cap = StrokeCap.Round, join = StrokeJoin.Round)
        when (tab) {
            NavTab.LIVE -> {

                drawRoundRect(
                    color = tint.copy(alpha = 0.12f),
                    topLeft = Offset(w * 0.10f, h * 0.18f),
                    size = Size(w * 0.80f, h * 0.54f),
                    cornerRadius = CornerRadius(w * 0.14f, w * 0.14f)
                )
                drawRoundRect(
                    color = tint,
                    topLeft = Offset(w * 0.10f, h * 0.18f),
                    size = Size(w * 0.80f, h * 0.54f),
                    cornerRadius = CornerRadius(w * 0.14f, w * 0.14f),
                    style = stroke
                )

                drawLine(
                    color = tint,
                    start = Offset(w * 0.34f, h * 0.85f),
                    end = Offset(w * 0.66f, h * 0.85f),
                    strokeWidth = sw,
                    cap = StrokeCap.Round
                )

                drawCircle(color = tint, radius = w * 0.065f, center = Offset(w * 0.50f, h * 0.45f))
                drawArc(
                    color = tint.copy(alpha = 0.85f),
                    startAngle = -42f,
                    sweepAngle = 84f,
                    useCenter = false,
                    topLeft = Offset(w * 0.34f, h * 0.29f),
                    size = Size(w * 0.32f, h * 0.32f),
                    style = Stroke(width = sw * 0.82f, cap = StrokeCap.Round)
                )
                drawArc(
                    color = tint.copy(alpha = 0.85f),
                    startAngle = 138f,
                    sweepAngle = 84f,
                    useCenter = false,
                    topLeft = Offset(w * 0.34f, h * 0.29f),
                    size = Size(w * 0.32f, h * 0.32f),
                    style = Stroke(width = sw * 0.82f, cap = StrokeCap.Round)
                )
            }
            NavTab.VOD -> {

                drawRoundRect(
                    color = tint.copy(alpha = 0.12f),
                    topLeft = Offset(w * 0.12f, h * 0.14f),
                    size = Size(w * 0.76f, h * 0.72f),
                    cornerRadius = CornerRadius(w * 0.18f, w * 0.18f)
                )
                drawRoundRect(
                    color = tint,
                    topLeft = Offset(w * 0.12f, h * 0.14f),
                    size = Size(w * 0.76f, h * 0.72f),
                    cornerRadius = CornerRadius(w * 0.18f, w * 0.18f),
                    style = stroke
                )
                val playPath = Path().apply {
                    moveTo(w * 0.42f, h * 0.36f)
                    lineTo(w * 0.65f, h * 0.50f)
                    lineTo(w * 0.42f, h * 0.64f)
                    close()
                }
                drawPath(playPath, color = tint)
            }
            NavTab.DRAMA -> {
                drawRoundRect(
                    color = tint.copy(alpha = 0.14f),
                    topLeft = Offset(w * 0.24f, h * 0.10f),
                    size = Size(w * 0.52f, h * 0.80f),
                    cornerRadius = CornerRadius(w * 0.14f, w * 0.14f)
                )
                drawRoundRect(
                    color = tint,
                    topLeft = Offset(w * 0.24f, h * 0.10f),
                    size = Size(w * 0.52f, h * 0.80f),
                    cornerRadius = CornerRadius(w * 0.14f, w * 0.14f),
                    style = stroke
                )
                val reelPlay = Path().apply {
                    moveTo(w * 0.43f, h * 0.37f)
                    lineTo(w * 0.62f, h * 0.50f)
                    lineTo(w * 0.43f, h * 0.63f)
                    close()
                }
                drawPath(reelPlay, color = tint)
            }
            NavTab.FM -> {

                drawRoundRect(
                    color = tint.copy(alpha = 0.18f),
                    topLeft = Offset(w * 0.12f, h * 0.34f),
                    size = Size(w * 0.76f, h * 0.52f),
                    cornerRadius = CornerRadius(w * 0.14f, w * 0.14f)
                )
                drawRoundRect(
                    color = tint,
                    topLeft = Offset(w * 0.12f, h * 0.34f),
                    size = Size(w * 0.76f, h * 0.52f),
                    cornerRadius = CornerRadius(w * 0.14f, w * 0.14f),
                    style = stroke
                )

                drawLine(tint, Offset(w * 0.28f, h * 0.34f), Offset(w * 0.68f, h * 0.12f), sw, StrokeCap.Round)

                drawCircle(
                    color = tint,
                    radius = w * 0.11f,
                    center = Offset(w * 0.34f, h * 0.60f),
                    style = stroke
                )

                drawLine(tint, Offset(w * 0.56f, h * 0.50f), Offset(w * 0.74f, h * 0.50f), sw, StrokeCap.Round)
                drawLine(tint, Offset(w * 0.56f, h * 0.62f), Offset(w * 0.74f, h * 0.62f), sw, StrokeCap.Round)
                drawLine(tint, Offset(w * 0.56f, h * 0.74f), Offset(w * 0.70f, h * 0.74f), sw, StrokeCap.Round)
            }
            NavTab.FAVORITES -> {
                val heart = Path().apply {
                    moveTo(w * 0.50f, h * 0.84f)
                    cubicTo(w * 0.16f, h * 0.62f, w * 0.12f, h * 0.34f, w * 0.28f, h * 0.22f)
                    cubicTo(w * 0.38f, h * 0.14f, w * 0.48f, h * 0.22f, w * 0.50f, h * 0.31f)
                    cubicTo(w * 0.52f, h * 0.22f, w * 0.62f, h * 0.14f, w * 0.72f, h * 0.22f)
                    cubicTo(w * 0.88f, h * 0.34f, w * 0.84f, h * 0.62f, w * 0.50f, h * 0.84f)
                    close()
                }
                drawPath(heart, color = tint.copy(alpha = 0.18f))
                drawPath(heart, color = tint, style = stroke)
            }
            NavTab.SETTINGS -> {

                val cx = w * 0.50f
                val cy = h * 0.50f
                val rRing = w * 0.27f
                val rToothInner = w * 0.31f
                val rToothOuter = w * 0.41f
                drawCircle(
                    color = tint.copy(alpha = 0.14f),
                    radius = rRing,
                    center = Offset(cx, cy)
                )
                drawCircle(
                    color = tint,
                    radius = rRing,
                    center = Offset(cx, cy),
                    style = stroke
                )
                drawCircle(
                    color = tint,
                    radius = w * 0.11f,
                    center = Offset(cx, cy),
                    style = stroke
                )
                for (i in 0 until 6) {
                    val rad = Math.toRadians(i * 60.0)
                    val dx = kotlin.math.cos(rad).toFloat()
                    val dy = kotlin.math.sin(rad).toFloat()
                    drawLine(
                        color = tint,
                        start = Offset(cx + dx * rToothInner, cy + dy * rToothInner),
                        end = Offset(cx + dx * rToothOuter, cy + dy * rToothOuter),
                        strokeWidth = sw * 1.18f,
                        cap = StrokeCap.Round
                    )
                }
            }
        }
    }
}

@Composable
private fun TvShieldLockIcon(
    tint: Color,
    modifier: Modifier = Modifier
) {

    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val sw = 1.65.dp.toPx()
        val shield = Path().apply {
            moveTo(w * 0.50f, h * 0.08f)
            lineTo(w * 0.84f, h * 0.22f)
            lineTo(w * 0.84f, h * 0.50f)
            cubicTo(w * 0.84f, h * 0.74f, w * 0.66f, h * 0.87f, w * 0.50f, h * 0.93f)
            cubicTo(w * 0.34f, h * 0.87f, w * 0.16f, h * 0.74f, w * 0.16f, h * 0.50f)
            lineTo(w * 0.16f, h * 0.22f)
            close()
        }
        drawPath(shield, color = tint.copy(alpha = 0.18f))
        drawPath(shield, color = tint, style = Stroke(width = sw, cap = StrokeCap.Round, join = StrokeJoin.Round))

        drawCircle(color = tint, radius = w * 0.09f, center = Offset(w * 0.50f, h * 0.45f))
        drawLine(
            color = tint,
            start = Offset(w * 0.50f, h * 0.52f),
            end = Offset(w * 0.50f, h * 0.66f),
            strokeWidth = sw,
            cap = StrokeCap.Round
        )
    }
}

@Composable
private fun LiveHeaderClock() {
    var clockText by remember { mutableStateOf("") }
    LaunchedEffect(Unit) {
        val fmt = SimpleDateFormat("HH:mm:ss", Locale.getDefault())
        while (true) {
            clockText = fmt.format(Date())
            delay(1_000L)
        }
    }
    Text(
        text = clockText.ifBlank { "--:--:--" },
        color = Color(0xEBFFFFFF),
        fontSize = 15.sp,
        fontFamily = FontFamily.Monospace,
        fontWeight = FontWeight.SemiBold,
        modifier = Modifier.padding(start = 2.dp)
    )
}

@Composable
private fun TvObsidianTopHeader(
    uiState: OpenTvUiState,
    viewModel: OpenTvViewModel,
    vodTopSearchFocus: FocusRequester,
    fmTopSearchFocus: FocusRequester,
    onOpenChildLock: () -> Unit,
    onMoveDown: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val activeTab = uiState.activeTab
    val hasUpdate = uiState.updateInfo?.hasUpdate == true
    val childLockDeadlineMs = uiState.childLock.lockDeadlineMs
    val metrics = LocalTvMetrics.current

    var remainingMinutes by remember(childLockDeadlineMs) { mutableIntStateOf(0) }
    val rightSearchPillFocus = remember { FocusRequester() }
    val childLockFocus = remember { FocusRequester() }
    val settingsFocus = remember { FocusRequester() }
    val liveSearchInputFocus = remember { FocusRequester() }
    val vodSearchInputFocus = remember { FocusRequester() }
    val dramaSearchInputFocus = remember { FocusRequester() }

    LaunchedEffect(activeTab, uiState.isLiveSearchOpen) {
        if (activeTab == NavTab.LIVE && uiState.isLiveSearchOpen) {
            delay(60L)
            runCatching { liveSearchInputFocus.requestFocus() }
        }
    }

    LaunchedEffect(activeTab, uiState.isVodSearchOpen) {
        if (activeTab == NavTab.VOD && uiState.isVodSearchOpen) {
            delay(60L)
            runCatching { vodSearchInputFocus.requestFocus() }
        }
    }

    LaunchedEffect(activeTab, uiState.drama.isSearchOpen) {
        if (activeTab == NavTab.DRAMA && uiState.drama.isSearchOpen) {
            delay(60L)
            runCatching { dramaSearchInputFocus.requestFocus() }
        }
    }

    LaunchedEffect(activeTab, uiState.isFmSearchOpen) {
        if (activeTab == NavTab.FM && uiState.isFmSearchOpen) {
            delay(60L)
            runCatching { fmTopSearchFocus.requestFocus() }
        }
    }

    LaunchedEffect(childLockDeadlineMs) {
        if (childLockDeadlineMs == null) {
            remainingMinutes = 0
            return@LaunchedEffect
        }
        while (true) {
            val left = ((childLockDeadlineMs - System.currentTimeMillis()).coerceAtLeast(0L) + 59_999L) / 60_000L
            remainingMinutes = left.toInt()
            if (left <= 0L) break
            delay(15_000L)
        }
    }

    val isLiveTab = activeTab == NavTab.LIVE
    val isLiveSearch = isLiveTab && uiState.isLiveSearchOpen
    val isVodTab = activeTab == NavTab.VOD
    val isVodSearch = isVodTab && uiState.isVodSearchOpen
    val isDramaTab = activeTab == NavTab.DRAMA
    val isDramaSearch = isDramaTab && uiState.drama.isSearchOpen
    val isFmTab = activeTab == NavTab.FM
    val isFmSearch = isFmTab && uiState.isFmSearchOpen

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        modifier = modifier
            .fillMaxWidth()
            .height(metrics.headerHeight)
            .onFocusChanged { fs ->
                viewModel.setTopNavFocused(fs.hasFocus)
            }
            .onPreviewKeyEvent { ev ->
                if (!isVodSearch && !isDramaSearch && onMoveDown != null && ev.type == KeyEventType.KeyDown && ev.key == Key.DirectionDown) {
                    onMoveDown()
                    true
                } else {
                    false
                }
            }
            .background(
                if (isLiveSearch || isVodSearch || isDramaSearch || isFmSearch) {
                    Brush.verticalGradient(
                        0.0f to Color(0xF5080A0F),
                        1.0f to Color(0xE8080A0F)
                    )
                } else {
                    Brush.verticalGradient(
                        0.0f to Color(0xCC080A0F),
                        0.72f to Color(0x55080A0F),
                        1.0f to Color.Transparent
                    )
                }
            )
            .padding(horizontal = metrics.horizontalPadding)
    ) {
        val hasRightSearchPill = !isLiveSearch && !isVodSearch && !isDramaSearch && !isFmSearch && (isLiveTab || isVodTab || isDramaTab || isFmTab)
        TopFloatingNavPillBar(
            activeTab = activeTab,
            topNavFocusRequestToken = uiState.topNavFocusRequestToken,
            onSelectTab = { tab, focusContent -> viewModel.selectTab(tab, focusContent) },
            rightEdgeFocus = if (hasRightSearchPill) rightSearchPillFocus else childLockFocus,
            settingsFocusRequester = settingsFocus
        )

        if (isLiveSearch) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier.weight(1f)
            ) {
                TvSearchInputBar(
                    query = uiState.liveSearchQuery,
                    onQueryChange = { viewModel.updateLiveSearchQuery(it) },
                    onSearch = { viewModel.updateLiveSearchQuery(it) },
                    onClear = { viewModel.closeLiveSearch() },
                    placeholder = "搜索电视频道...",
                    actionLabel = "搜索",
                    isSearching = false,
                    compact = true,
                    inputBoxModifier = Modifier.focusRequester(liveSearchInputFocus),
                    modifier = Modifier
                        .widthIn(max = 310.dp)
                        .fillMaxWidth()
                )
            }
        } else if (isVodSearch) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier.weight(1f)
            ) {
                TvSearchInputBar(
                    query = uiState.vodSearchQuery,
                    onQueryChange = { viewModel.updateVodSearchQuery(it) },
                    onSearch = { viewModel.searchVod(it) },
                    onClear = { viewModel.clearVodSearch() },
                    placeholder = "搜索影片、演员...",
                    actionLabel = "搜索",
                    isSearching = uiState.isSearchingVod,
                    compact = true,
                    inputBoxModifier = Modifier.focusRequester(vodSearchInputFocus),
                    modifier = Modifier
                        .widthIn(max = 320.dp)
                        .fillMaxWidth()
                )
            }
        } else if (isDramaSearch) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier.weight(1f)
            ) {
                TvSearchInputBar(
                    query = uiState.drama.searchQuery,
                    onQueryChange = { viewModel.updateDramaSearchQuery(it) },
                    onSearch = { viewModel.submitDramaSearch(it) },
                    onClear = { viewModel.clearDramaSearch() },
                    placeholder = "搜索短剧、漫剧...",
                    actionLabel = "搜索",
                    isSearching = uiState.drama.isSearching,
                    compact = true,
                    accentColor = TvAccentRose,
                    inputBoxModifier = Modifier.focusRequester(dramaSearchInputFocus),
                    modifier = Modifier
                        .widthIn(max = 320.dp)
                        .fillMaxWidth()
                )
            }
        } else if (isFmSearch) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier.weight(1f)
            ) {
                TvSearchInputBar(
                    query = uiState.fmQuery,
                    onQueryChange = { viewModel.updateFmQuery(it) },
                    onSearch = { viewModel.searchFmOnline(it) },
                    onClear = { viewModel.closeFmSearch() },
                    placeholder = "搜索电台、城市、频点...",
                    actionLabel = "搜索",
                    isSearching = uiState.isSearchingFm,
                    compact = true,
                    accentColor = Color(0xFF38BDF8),
                    inputBoxModifier = Modifier.focusRequester(fmTopSearchFocus),
                    modifier = Modifier
                        .widthIn(max = 310.dp)
                        .fillMaxWidth()
                )
            }
        } else if (isVodTab) {
            val activeVodSite = remember(uiState.vodSites, uiState.activeVodSiteId) {
                uiState.vodSites.find { it.id == uiState.activeVodSiteId } ?: uiState.vodSites.firstOrNull()
            }
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.End),
                modifier = Modifier.weight(1f)
            ) {
                TvFocusCard(
                    onClick = { viewModel.openVodSearch() },
                    shape = CircleShape,
                    containerColor = Color(0x18FFFFFF),
                    focusedColor = Color.White,
                    focusScale = 1.03f,
                    modifier = Modifier
                        .widthIn(min = 176.dp, max = 224.dp)
                        .focusRequester(rightSearchPillFocus)
                ) { isFocused ->
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(7.dp),
                        modifier = Modifier.padding(horizontal = 13.dp, vertical = 7.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Search,
                            contentDescription = "搜索",
                            tint = if (isFocused) TvBgDeep else Color(0xB8FFFFFF),
                            modifier = Modifier.size(15.dp)
                        )
                        Text(
                            text = "搜索影片、演员...",
                            color = if (isFocused) TvBgDeep else Color(0xB8FFFFFF),
                            fontSize = 12.5.sp,
                            fontWeight = if (isFocused) FontWeight.SemiBold else FontWeight.Normal,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }

                TvFocusCard(
                    onClick = { viewModel.openVodSourcePicker() },
                    shape = CircleShape,
                    containerColor = Color(0x14FFFFFF),
                    focusedColor = Color.White,
                    focusScale = 1.04f,
                    modifier = Modifier.focusProperties { left = rightSearchPillFocus }
                ) { isFocused ->
                    Text(
                        text = "${activeVodSite?.name?.take(6) ?: "默认"} ▾",
                        color = if (isFocused) TvBgDeep else Color(0xEBFFFFFF),
                        fontSize = 12.5.sp,
                        fontWeight = FontWeight.Medium,
                        maxLines = 1,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp)
                    )
                }
            }
        } else if (isDramaTab) {
            Box(
                contentAlignment = Alignment.CenterEnd,
                modifier = Modifier.weight(1f)
            ) {
                TvFocusCard(
                    onClick = { viewModel.openDramaSearch() },
                    shape = CircleShape,
                    containerColor = Color(0x18FFFFFF),
                    focusedColor = Color.White,
                    focusScale = 1.03f,
                    modifier = Modifier
                        .widthIn(min = 176.dp, max = 224.dp)
                        .focusRequester(rightSearchPillFocus)
                ) { isFocused ->
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(7.dp),
                        modifier = Modifier.padding(horizontal = 13.dp, vertical = 7.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Search,
                            contentDescription = "搜索短剧",
                            tint = if (isFocused) TvBgDeep else Color(0xB8FFFFFF),
                            modifier = Modifier.size(15.dp)
                        )
                        Text(
                            text = "搜索短剧、漫剧...",
                            color = if (isFocused) TvBgDeep else Color(0xB8FFFFFF),
                            fontSize = 12.5.sp,
                            fontWeight = if (isFocused) FontWeight.SemiBold else FontWeight.Normal,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
        } else if (isFmTab) {
            Box(
                contentAlignment = Alignment.CenterEnd,
                modifier = Modifier.weight(1f)
            ) {
                TvFocusCard(
                    onClick = { viewModel.openFmSearch() },
                    shape = CircleShape,
                    containerColor = Color(0x18FFFFFF),
                    focusedColor = Color.White,
                    focusScale = 1.03f,
                    modifier = Modifier
                        .widthIn(min = 176.dp, max = 224.dp)
                        .focusRequester(rightSearchPillFocus)
                ) { isFocused ->
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(7.dp),
                        modifier = Modifier.padding(horizontal = 13.dp, vertical = 7.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Search,
                            contentDescription = "搜索电台",
                            tint = if (isFocused) TvBgDeep else Color(0xB8FFFFFF),
                            modifier = Modifier.size(15.dp)
                        )
                        Text(
                            text = "搜索电台、城市...",
                            color = if (isFocused) TvBgDeep else Color(0xB8FFFFFF),
                            fontSize = 12.5.sp,
                            fontWeight = if (isFocused) FontWeight.SemiBold else FontWeight.Normal,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
        } else if (isLiveTab) {
            Box(
                contentAlignment = Alignment.CenterEnd,
                modifier = Modifier.weight(1f)
            ) {
                TvFocusCard(
                    onClick = { viewModel.openLiveSearch() },
                    shape = CircleShape,
                    containerColor = Color(0x18FFFFFF),
                    focusedColor = Color.White,
                    focusScale = 1.03f,
                    modifier = Modifier
                        .widthIn(min = 160.dp, max = 204.dp)
                        .focusRequester(rightSearchPillFocus)
                ) { isFocused ->
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(7.dp),
                        modifier = Modifier.padding(horizontal = 13.dp, vertical = 7.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Search,
                            contentDescription = "搜索频道",
                            tint = if (isFocused) TvBgDeep else Color(0xB8FFFFFF),
                            modifier = Modifier.size(15.dp)
                        )
                        Text(
                            text = "搜索频道...",
                            color = if (isFocused) TvBgDeep else Color(0xB8FFFFFF),
                            fontSize = 12.5.sp,
                            fontWeight = if (isFocused) FontWeight.SemiBold else FontWeight.Normal,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
        } else {
            Spacer(Modifier.weight(1f))
        }

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            val hasTimer = childLockDeadlineMs != null && remainingMinutes > 0
            var childLockFocused by remember { mutableStateOf(false) }
            val childLockScale by animateFloatAsState(
                targetValue = if (childLockFocused) 1.06f else 1f,
                animationSpec = spring(dampingRatio = 0.72f, stiffness = 460f),
                label = "childLockPillScale"
            )
            val childLockBg by animateColorAsState(
                targetValue = when {
                    childLockFocused -> Color.White
                    hasTimer -> TvAccentAmber.copy(alpha = 0.20f)
                    else -> Color(0x9E0A101D)
                },
                animationSpec = tween(durationMillis = 180, easing = FastOutSlowInEasing),
                label = "childLockPillBg"
            )
            val childLockBorder by animateColorAsState(
                targetValue = when {
                    childLockFocused -> Color.White
                    hasTimer -> TvAccentAmber.copy(alpha = 0.55f)
                    else -> Color(0x2EFFFFFF)
                },
                animationSpec = tween(durationMillis = 180, easing = FastOutSlowInEasing),
                label = "childLockPillBorder"
            )
            val childLockIconTint by animateColorAsState(
                targetValue = when {
                    childLockFocused -> TvBgDeep
                    hasTimer -> TvAccentAmber
                    else -> Color(0xFFC4B5FD)
                },
                animationSpec = tween(durationMillis = 160, easing = FastOutSlowInEasing),
                label = "childLockIconTint"
            )
            val childLockTextColor by animateColorAsState(
                targetValue = when {
                    childLockFocused -> TvBgDeep
                    hasTimer -> TvAccentAmber
                    else -> Color(0xE6FFFFFF)
                },
                animationSpec = tween(durationMillis = 160, easing = FastOutSlowInEasing),
                label = "childLockTextColor"
            )
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(5.dp),
                modifier = Modifier
                    .focusRequester(childLockFocus)
                    .graphicsLayer {
                        scaleX = childLockScale
                        scaleY = childLockScale
                    }
                    .clip(CircleShape)
                    .background(childLockBg, CircleShape)
                    .border(width = 1.dp, color = childLockBorder, shape = CircleShape)
                    .onFocusChanged { childLockFocused = it.isFocused }
                    .clickable(onClick = onOpenChildLock)
                    .padding(horizontal = 12.dp, vertical = 7.dp)
            ) {
                TvShieldLockIcon(
                    tint = childLockIconTint,
                    modifier = Modifier.size(15.dp)
                )
                Text(
                    text = if (hasTimer) "童锁 ${remainingMinutes}m" else "童锁",
                    color = childLockTextColor,
                    fontSize = 12.5.sp,
                    fontWeight = if (childLockFocused || hasTimer) FontWeight.Bold else FontWeight.Medium,
                    maxLines = 1
                )
            }

            val isSettingsActive = activeTab == NavTab.SETTINGS
            var settingsFocused by remember { mutableStateOf(false) }
            val settingsHighlighted = settingsFocused || isSettingsActive
            val settingsScale by animateFloatAsState(
                targetValue = if (settingsFocused) 1.06f else 1f,
                animationSpec = spring(dampingRatio = 0.72f, stiffness = 460f),
                label = "settingsPillScale"
            )
            val settingsBg by animateColorAsState(
                targetValue = if (settingsHighlighted) Color.White else Color(0x9E0A101D),
                animationSpec = tween(durationMillis = 180, easing = FastOutSlowInEasing),
                label = "settingsPillBg"
            )
            val settingsBorder by animateColorAsState(
                targetValue = if (settingsHighlighted) Color.White else Color(0x2EFFFFFF),
                animationSpec = tween(durationMillis = 180, easing = FastOutSlowInEasing),
                label = "settingsPillBorder"
            )
            val settingsFg by animateColorAsState(
                targetValue = if (settingsHighlighted) TvBgDeep else Color(0xE6FFFFFF),
                animationSpec = tween(durationMillis = 160, easing = FastOutSlowInEasing),
                label = "settingsPillFg"
            )
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(5.dp),
                modifier = Modifier
                    .focusRequester(settingsFocus)
                    .graphicsLayer {
                        scaleX = settingsScale
                        scaleY = settingsScale
                    }
                    .clip(CircleShape)
                    .background(settingsBg, CircleShape)
                    .border(width = 1.dp, color = settingsBorder, shape = CircleShape)
                    .onFocusChanged { settingsFocused = it.isFocused }
                    .clickable(onClick = { viewModel.selectTab(NavTab.SETTINGS, true) })
                    .padding(horizontal = 12.dp, vertical = 7.dp)
            ) {
                Box(contentAlignment = Alignment.TopEnd) {
                    NavTabIcon(
                        tab = NavTab.SETTINGS,
                        tint = settingsFg,
                        modifier = Modifier.size(15.dp)
                    )
                    if (hasUpdate) {
                        Box(
                            modifier = Modifier
                                .size(5.dp)
                                .clip(CircleShape)
                                .background(if (settingsHighlighted) Color(0xFF0284C7) else TvAccentBlue)
                        )
                    }
                }
                Text(
                    text = "设置",
                    color = settingsFg,
                    fontSize = 12.5.sp,
                    fontWeight = if (settingsHighlighted) FontWeight.Bold else FontWeight.Medium,
                    maxLines = 1
                )
            }

            LiveHeaderClock()
        }
    }
}

@Composable
private fun liveCategoryTint(category: String): Color {
    return when {
        category.contains("超清") || category.contains("4K", ignoreCase = true) -> Color(0xFFFACC15)
        category.contains("卫视") -> Color(0xFFE879F9)
        category.contains("体育") -> Color(0xFF34D399)
        category.contains("影视") || category.contains("电影") -> Color(0xFFF59E0B)
        category.contains("少儿") -> Color(0xFFFBBF24)
        category.contains("港澳台") -> Color(0xFF2DD4BF)
        category.contains("地方") -> Color(0xFF60A5FA)
        category.contains("教育") -> Color(0xFF818CF8)
        category.contains("新闻") || category.contains("央视") -> Color(0xFF38BDF8)
        else -> Color(0xFFFB7185)
    }
}

internal fun buildLiveLobbyVisibleChannels(
    channels: List<LiveChannel>,
    favoriteIds: Set<String>,
    searchQuery: String,
    pinnedChannelId: String?,
    maxCurated: Int = 16
): List<LiveChannel> {
    val trimmedQuery = searchQuery.trim()
    if (trimmedQuery.isNotBlank()) {
        return channels.filter { ch ->
            ch.name.contains(trimmedQuery, ignoreCase = true) ||
                ch.category.contains(trimmedQuery, ignoreCase = true) ||
                String.format("%03d", ch.number).contains(trimmedQuery)
        }
    }
    val favs = channels.filter { it.id in favoriteIds }
    val curated = (favs + channels).distinctBy { it.id }.take(maxCurated)
    val pinned = if (!pinnedChannelId.isNullOrBlank() && curated.none { it.id == pinnedChannelId }) {
        channels.find { it.id == pinnedChannelId }
    } else {
        null
    }
    return if (pinned != null) {
        listOf(pinned) + curated.take((maxCurated - 1).coerceAtLeast(0))
    } else {
        curated
    }
}

@Composable
private fun LiveLobbyScreen(
    uiState: OpenTvUiState,
    playerState: PlayerUiState,
    viewModel: OpenTvViewModel
) {
    val liveSearchQuery = uiState.liveSearchQuery.trim()
    val curatedChannels = remember(uiState.channels, uiState.favoriteChannelIds) {
        val favs = uiState.channels.filter { it.id in uiState.favoriteChannelIds }
        (favs + uiState.channels).distinctBy { it.id }.take(16)
    }
    var lastPinnedChannelId by remember { mutableStateOf<String?>(null) }
    val currentLiveId = uiState.previewLiveChannelId ?: uiState.activeLiveChannel?.id
    val effectivePinnedId = remember(
        currentLiveId,
        lastPinnedChannelId,
        uiState.channels,
        curatedChannels,
        liveSearchQuery
    ) {
        if (liveSearchQuery.isNotBlank()) {
            null
        } else {
            val isNonCurated: (String?) -> Boolean = { id ->
                !id.isNullOrBlank() &&
                    uiState.channels.any { it.id == id } &&
                    curatedChannels.none { it.id == id }
            }
            when {
                isNonCurated(currentLiveId) -> currentLiveId
                isNonCurated(lastPinnedChannelId) -> lastPinnedChannelId
                else -> null
            }
        }
    }
    SideEffect {
        if (lastPinnedChannelId != effectivePinnedId) {
            lastPinnedChannelId = effectivePinnedId
        }
    }
    val visibleChannels = remember(uiState.channels, uiState.favoriteChannelIds, liveSearchQuery, effectivePinnedId) {
        buildLiveLobbyVisibleChannels(
            channels = uiState.channels,
            favoriteIds = uiState.favoriteChannelIds,
            searchQuery = liveSearchQuery,
            pinnedChannelId = effectivePinnedId
        )
    }
    val heroChannel = remember(uiState.channels, uiState.previewLiveChannelId, uiState.activeLiveChannel) {
        uiState.channels.find { it.id == uiState.previewLiveChannelId }
            ?: uiState.activeLiveChannel
            ?: uiState.channels.firstOrNull()
    }

    LaunchedEffect(heroChannel?.id, heroChannel?.routes?.firstOrNull(), uiState.activeTab, uiState.isFullscreenLive, uiState.isFullscreenVod) {
        val ch = heroChannel ?: return@LaunchedEffect
        if (uiState.activeTab == NavTab.LIVE && !uiState.isFullscreenLive && !uiState.isFullscreenVod) {
            delay(420L)
            val routeIdx = if (uiState.activeLiveChannel?.id == ch.id) uiState.activeLiveRouteIdx else 0
            viewModel.previewLiveInLobby(ch, routeIdx)
        }
    }

    val metrics = LocalTvMetrics.current
    val entryFocus = LocalContentFocusRequester.current
    val heroPrimaryFocus = remember { FocusRequester() }

    val playingVisibleIdx = remember(visibleChannels, heroChannel?.id, uiState.activeLiveChannel?.id) {
        val targetId = heroChannel?.id ?: uiState.activeLiveChannel?.id
        visibleChannels.indexOfFirst { it.id == targetId }.coerceAtLeast(0)
    }

    var hasAutoFocused by remember { mutableStateOf(false) }
    var lastInteractionTick by remember { mutableIntStateOf(0) }

    LaunchedEffect(visibleChannels.size, uiState.isTopNavFocused, uiState.topNavFocusRequestToken) {
        if (visibleChannels.isNotEmpty() && !hasAutoFocused && (!uiState.isTopNavFocused || uiState.topNavFocusRequestToken == 0)) {
            hasAutoFocused = true
            if (uiState.isTopNavFocused) {
                viewModel.returnFocusToContent()
            }
            delay(80L)
            runCatching { entryFocus?.requestFocus() }
        }
    }

    LaunchedEffect(
        heroChannel?.id,
        uiState.activeTab,
        uiState.isFullscreenLive,
        uiState.isFullscreenVod,
        uiState.isTopNavFocused,
        uiState.isLiveSearchOpen,
        liveSearchQuery,
        uiState.selectedCategory,
        uiState.activeLiveRouteIdx,
        lastInteractionTick
    ) {
        val ch = heroChannel ?: return@LaunchedEffect
        if (uiState.activeTab == NavTab.LIVE &&
            !uiState.isFullscreenLive &&
            !uiState.isFullscreenVod &&
            !uiState.isTopNavFocused &&
            !uiState.isLiveSearchOpen &&
            liveSearchQuery.isBlank()
        ) {
            delay(10_000L)
            viewModel.enterLiveFullscreen(ch)
        }
    }

    val dockCardWidth = if (metrics.isCompact) 186.dp else 208.dp
    val dockCardHeight = if (metrics.isCompact) 94.dp else 104.dp
    val dockStageHeight = if (metrics.isCompact) 114.dp else 126.dp

    Box(
        modifier = Modifier
            .fillMaxSize()
            .onPreviewKeyEvent { ev ->
                if (ev.type == KeyEventType.KeyDown) {
                    lastInteractionTick++
                }
                false
            }
    ) {
        // 1. Subtle Multi-Stop Top Scrim (keeps upper-left station watermark unobstructed)
        Box(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .fillMaxWidth()
                .height(116.dp)
                .background(
                    Brush.verticalGradient(
                        0.0f to Color(0xAD060A12),
                        0.55f to Color(0x3D060A12),
                        1.0f to Color.Transparent
                    )
                )
        )

        // 2. Unified Bottom HUD: Hero Info + Action Pills + Category Strip + Editorial Channel Rail
        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .background(
                    Brush.verticalGradient(
                        0.0f to Color.Transparent,
                        0.26f to Color(0x70060A12),
                        0.56f to Color(0xC7060A12),
                        0.86f to Color(0xF0050910),
                        1.0f to Color(0xFA050910)
                    )
                )
                .padding(top = 72.dp, bottom = 14.dp)
        ) {
            if (heroChannel != null) {
                val isFav = heroChannel.id in uiState.favoriteChannelIds
                LiveHeroPreviewStage(
                    channel = heroChannel,
                    activeRouteIdx = uiState.activeLiveRouteIdx,
                    playerState = playerState,
                    isFavorite = isFav,
                    primaryActionModifier = if (visibleChannels.isEmpty() && entryFocus != null) {
                        Modifier.focusRequester(entryFocus)
                    } else {
                        Modifier.focusRequester(heroPrimaryFocus)
                    },
                    onEnterFullscreen = { viewModel.enterLiveFullscreen(heroChannel) },
                    onOpenGuide = {
                        viewModel.enterLiveFullscreen(heroChannel)
                        viewModel.toggleLiveDrawer()
                    },
                    onSwitchRoute = {
                        val nextIdx = if (heroChannel.routes.isNotEmpty()) {
                            (uiState.activeLiveRouteIdx + 1) % heroChannel.routes.size
                        } else 0
                        viewModel.previewLiveInLobby(heroChannel, nextIdx)
                        viewModel.showToast("已切换至 ${heroChannel.name} · 线路 ${nextIdx + 1}/${heroChannel.routes.size}")
                    },
                    onToggleFav = { viewModel.toggleFavorite(heroChannel) },
                    onMoveUp = { viewModel.requestTopNavFocus() },
                    onMoveDown = if (visibleChannels.isNotEmpty() && entryFocus != null) {
                        { runCatching { entryFocus.requestFocus() } }
                    } else null,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = metrics.horizontalPadding)
                )
            }

            Spacer(Modifier.height(12.dp))

            if (liveSearchQuery.isNotBlank()) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = metrics.horizontalPadding, vertical = 4.dp)
                ) {
                    Text(
                        text = "搜索结果 \"$liveSearchQuery\" · ${visibleChannels.size} 个频道",
                        color = TvAccentBlue,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(Color(0x2638BDF8))
                            .border(1.dp, Color(0x4D38BDF8), CircleShape)
                            .padding(horizontal = 12.dp, vertical = 6.dp)
                    )
                    LiveCategoryPill(
                        label = "清除搜索",
                        selected = false,
                        onClick = { viewModel.closeLiveSearch() },
                        modifier = Modifier.onPreviewKeyEvent { ev ->
                            if (ev.type == KeyEventType.KeyDown && ev.key == Key.DirectionDown && entryFocus != null) {
                                runCatching { entryFocus.requestFocus() }
                                true
                            } else false
                        }
                    )
                }
            } else {
                // Curated Quick-Access Header (distinct from Fullscreen 4-Column EPG Matrix)
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = metrics.horizontalPadding, vertical = 2.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .width(3.dp)
                                .height(14.dp)
                                .clip(CircleShape)
                                .background(TvAccentBlue)
                        )
                        Text(
                            text = "快捷直达 · 收藏与精选频道",
                            color = Color.White,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "精选 ${visibleChannels.size} 台",
                            color = Color(0x99CBD5E1),
                            fontSize = 11.5.sp,
                            fontWeight = FontWeight.Medium,
                            modifier = Modifier
                                .clip(CircleShape)
                                .background(Color(0x18FFFFFF))
                                .padding(horizontal = 8.dp, vertical = 2.dp)
                        )
                    }
                    Text(
                        text = if (LocalInteractionMode.current.isTouchMode) {
                            "左右滑动浏览 · 长按收藏 · 点击预览/全屏"
                        } else {
                            "全屏按 OK 展开全部分类节目单"
                        },
                        color = Color(0x80CBD5E1),
                        fontSize = 11.5.sp
                    )
                }
            }

            Spacer(Modifier.height(6.dp))

            // Uniform GPU Cinema Channel Rail (YouTube TV / Apple TV Sports editorial style)
            when {
                uiState.isSyncingLive && uiState.channels.isEmpty() -> {
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                        contentPadding = PaddingValues(
                            horizontal = metrics.horizontalPadding,
                            vertical = 10.dp
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(dockStageHeight)
                    ) {
                        items(8, key = { "live_skel_$it" }) {
                            CinemaSkeletonCard(
                                modifier = Modifier
                                    .width(dockCardWidth)
                                    .height(dockCardHeight)
                            )
                        }
                    }
                }

                visibleChannels.isEmpty() -> {
                    Box(
                        contentAlignment = Alignment.CenterStart,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(dockStageHeight)
                            .padding(horizontal = metrics.horizontalPadding)
                    ) {
                        Column(
                            horizontalAlignment = Alignment.Start,
                            verticalArrangement = Arrangement.Center,
                            modifier = Modifier
                                .width(360.dp)
                                .height(dockCardHeight)
                                .clip(RoundedCornerShape(14.dp))
                                .background(Color(0xC7101622))
                                .border(1.dp, Color(0x38FFFFFF), RoundedCornerShape(14.dp))
                                .padding(horizontal = 20.dp)
                        ) {
                            Text(
                                text = when {
                                    liveSearchQuery.isNotBlank() -> "未找到匹配「$liveSearchQuery」的频道"
                                    uiState.selectedCategory == "我的收藏" -> "暂无收藏频道"
                                    else -> "当前分类暂无可用频道"
                                },
                                color = Color.White,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(Modifier.height(4.dp))
                            Text(
                                text = when {
                                    liveSearchQuery.isNotBlank() -> "请更换关键词或按返回键退出搜索"
                                    uiState.selectedCategory == "我的收藏" -> "长按任意频道 OK 键即可快速收藏"
                                    else -> "请左右切换上方分类标签浏览其他频道"
                                },
                                color = Color(0x88F8FAFC),
                                fontSize = 12.sp,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }

                uiState.drama.selectedDrama != null -> {
                    DramaDetailOverlay(
                        uiState = uiState,
                        viewModel = viewModel
                    )
                }

                else -> {
                    AppleDockCarousel(
                        items = visibleChannels,
                        selectedIndex = playingVisibleIdx,
                        cardWidth = dockCardWidth,
                        cardHeight = dockCardHeight,
                        stageHeight = dockStageHeight,
                        startPadding = metrics.horizontalPadding,
                        itemSpacing = 16.dp,
                        spec = LiveAppleDockSpec,
                        looping = false,
                        itemKey = { it.id },
                        focusRequester = entryFocus,
                        onMoveUp = {
                            runCatching { heroPrimaryFocus.requestFocus() }
                        },
                        onSelectSettled = { _, channel ->
                            viewModel.focusPreviewChannel(channel.id)
                        },
                        onActivate = { _, channel ->
                            if (uiState.activeLiveChannel?.id == channel.id) {
                                viewModel.enterLiveFullscreen(channel)
                            } else {
                                viewModel.previewLiveInLobby(channel, 0)
                            }
                        },
                        onLongPress = { _, channel ->
                            viewModel.toggleFavorite(channel)
                        }
                    ) { channel, _, isActive, isDockFocused ->
                        val isCurrentlyPreviewing = uiState.activeLiveChannel?.id == channel.id
                        LiveDockChannelCard(
                            channel = channel,
                            isActive = isActive,
                            isDockFocused = isDockFocused,
                            cardWidth = dockCardWidth,
                            cardHeight = dockCardHeight,
                            isFavorite = channel.id in uiState.favoriteChannelIds,
                            isPlaying = isCurrentlyPreviewing,
                            isBuffering = isCurrentlyPreviewing && playerState.isBuffering && playerState.errorMessage == null
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun LiveHeroPreviewStage(
    channel: LiveChannel,
    activeRouteIdx: Int,
    playerState: PlayerUiState,
    isFavorite: Boolean,
    primaryActionModifier: Modifier = Modifier,
    onEnterFullscreen: () -> Unit,
    onOpenGuide: (() -> Unit)? = null,
    onSwitchRoute: () -> Unit,
    onToggleFav: () -> Unit,
    onMoveUp: (() -> Unit)? = null,
    onMoveDown: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val metrics = LocalTvMetrics.current
    val interactionMode = LocalInteractionMode.current
    val cinemaShadow = androidx.compose.ui.graphics.Shadow(
        color = Color(0xA6000000),
        offset = Offset(0f, 3f),
        blurRadius = 14f
    )
    val routeTotal = channel.routes.size.coerceAtLeast(1)

    Column(
        horizontalAlignment = Alignment.Start,
        modifier = modifier.then(
            if (interactionMode.isTouchMode) {
                Modifier.pointerInput(channel.id) {
                    detectTapGestures { onEnterFullscreen() }
                }
            } else {
                Modifier
            }
        )
    ) {
        // Crisp Channel Title
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxWidth(0.78f)
        ) {
            TvChannelLogo(
                url = channel.logoUrl,
                name = channel.name,
                height = 42.dp,
                maxWidth = 112.dp
            )
            Text(
                text = channel.name,
                color = Color.White,
                fontSize = if (metrics.isCompact) 32.sp else 38.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = (-0.5).sp,
                style = TextStyle(shadow = cinemaShadow),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f, fill = false)
            )
            if (playerState.isBuffering && playerState.errorMessage == null) {
                CinemaFluidSpinner(size = 16.dp)
            }
        }

        Spacer(Modifier.height(10.dp))

        // 3. Refined Action Pills
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier.onPreviewKeyEvent { ev ->
                if (ev.type == KeyEventType.KeyDown) {
                    when {
                        onMoveUp != null && ev.key == Key.DirectionUp -> {
                            onMoveUp()
                            true
                        }
                        onMoveDown != null && ev.key == Key.DirectionDown -> {
                            onMoveDown()
                            true
                        }
                        else -> false
                    }
                } else false
            }
        ) {
            LiveHeroActionPill(
                label = "全屏观看",
                icon = Icons.Rounded.Fullscreen,
                primary = true,
                onClick = onEnterFullscreen,
                modifier = primaryActionModifier
            )
            if (onOpenGuide != null) {
                LiveHeroActionPill(
                    label = "节目单",
                    icon = Icons.Rounded.Tv,
                    onClick = onOpenGuide
                )
            }
            if (channel.routes.size > 1) {
                LiveHeroActionPill(
                    label = "换线路 ${activeRouteIdx + 1}/$routeTotal",
                    icon = Icons.Rounded.SwapHoriz,
                    onClick = onSwitchRoute
                )
            }
        }
    }
}

@Composable
private fun LiveQualitySplitBadge(
    qualityLabel: String,
    modifier: Modifier = Modifier
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
            .clip(CircleShape)
            .border(1.dp, Color(0x99F5C26B), CircleShape)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp),
            modifier = Modifier
                .background(
                    Brush.horizontalGradient(
                        colors = listOf(Color(0xFFEF4444), Color(0xFFDC2626))
                    )
                )
                .padding(horizontal = 10.dp, vertical = 4.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(6.dp)
                    .clip(CircleShape)
                    .background(Color.White)
            )
            Text(
                text = "LIVE",
                color = Color.White,
                fontSize = 11.5.sp,
                fontWeight = FontWeight.Black,
                letterSpacing = 0.8.sp
            )
        }
        Text(
            text = qualityLabel,
            color = Color(0xFFFDE68A),
            fontSize = 11.5.sp,
            fontFamily = FontFamily.Monospace,
            fontWeight = FontWeight.ExtraBold,
            letterSpacing = 0.4.sp,
            modifier = Modifier
                .background(
                    Brush.horizontalGradient(
                        colors = listOf(Color(0xEB231A0C), Color(0xF2151008))
                    )
                )
                .padding(horizontal = 10.dp, vertical = 4.dp)
        )
    }
}

@Composable
private fun LiveHeroActionPill(
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    primary: Boolean = false,
    isFavorite: Boolean = false,
    isLoading: Boolean = false
) {
    var isFocused by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(
        targetValue = if (isFocused) 1.07f else 1f,
        animationSpec = tween(durationMillis = 160, easing = FastOutSlowInEasing),
        label = "live_hero_pill_scale"
    )
    val bgColor = when {
        primary -> Color.White
        isFocused && isFavorite -> Color(0x47FF3B30)
        isFocused -> Color(0x36FFFFFF)
        isFavorite -> Color(0x2EFF3B30)
        else -> Color(0x1CFFFFFF)
    }
    val borderColor = when {
        isFocused && primary -> Color(0xFF38BDF8)
        isFocused -> Color(0xF5FFFFFF)
        isFavorite -> Color(0x73FF3B30)
        primary -> Color.Transparent
        else -> Color(0x26FFFFFF)
    }
    val borderWidth = if (isFocused) 2.5.dp else 1.dp
    val textColor = when {
        primary -> Color(0xFF0A0E17)
        isFocused -> Color(0xFF0A0E17)
        isFavorite -> Color(0xFFFFD1CF)
        else -> Color(0xF0F8FAFC)
    }
    val effectiveBg = when {
        primary -> Color.White
        isFocused -> Color.White
        isFavorite -> Color(0x2EFF3B30)
        else -> Color(0x1EFFFFFF)
    }
    val iconColor = when {
        primary -> Color(0xFF0A0E17)
        isFocused && isFavorite -> Color(0xFFFF3B30)
        isFocused -> Color(0xFF0A0E17)
        isFavorite -> Color(0xFFFF453A)
        else -> Color(0xF0F8FAFC)
    }
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(7.dp),
        modifier = modifier
            .height(40.dp)
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
                shadowElevation = if (isFocused) 14.dp.toPx() else if (primary) 6.dp.toPx() else 0f
                shape = CircleShape
                clip = true
                spotShadowColor = if (isFocused && primary) TvAccentBlue else Color.White
            }
            .background(effectiveBg, CircleShape)
            .border(
                width = borderWidth,
                color = borderColor,
                shape = CircleShape
            )
            .onFocusChanged { isFocused = it.isFocused }
            .clickable(onClick = onClick)
            .padding(horizontal = if (primary) 22.dp else 18.dp)
    ) {
        if (isLoading) {
            val phase by rememberTvMotionPhase(active = true, periodMs = 900L)
            val arcColor = if (primary || isFocused) Color(0xFF0284C7) else TvAccentBlue
            val trackColor = if (primary || isFocused) Color(0x280A0E17) else Color(0x33FFFFFF)
            Canvas(modifier = Modifier.size(15.dp)) {
                val strokePx = 2.2.dp.toPx()
                val inset = strokePx / 2f
                val arcSize = Size(size.width - strokePx, size.height - strokePx)
                val topLeft = Offset(inset, inset)
                drawArc(
                    color = trackColor,
                    startAngle = 0f,
                    sweepAngle = 360f,
                    useCenter = false,
                    topLeft = topLeft,
                    size = arcSize,
                    style = Stroke(width = strokePx)
                )
                val startAngle = (phase / (2f * kotlin.math.PI.toFloat())) * 360f
                drawArc(
                    color = arcColor,
                    startAngle = startAngle,
                    sweepAngle = 250f,
                    useCenter = false,
                    topLeft = topLeft,
                    size = arcSize,
                    style = Stroke(width = strokePx, cap = StrokeCap.Round)
                )
            }
        } else {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = iconColor,
                modifier = Modifier.size(15.dp)
            )
        }
        Text(
            text = label,
            color = textColor,
            fontSize = 13.5.sp,
            fontWeight = if (primary) FontWeight.Bold else FontWeight.SemiBold,
            maxLines = 1
        )
    }
}

@Composable
private fun LiveCategoryPill(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    var isFocused by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(
        targetValue = if (isFocused) 1.05f else 1f,
        animationSpec = tween(durationMillis = 150, easing = FastOutSlowInEasing),
        label = "live_cat_scale"
    )
    val bgColor = when {
        selected -> Color.White
        isFocused -> Color(0x38FFFFFF)
        else -> Color.Transparent
    }
    val borderColor = when {
        isFocused && selected -> Color(0xFF38BDF8)
        isFocused -> Color(0xEBFFFFFF)
        else -> Color.Transparent
    }
    val textColor = when {
        selected -> Color(0xFF0A0E17)
        isFocused -> Color.White
        else -> Color(0xADFFFFFF)
    }

    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .height(32.dp)
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .clip(CircleShape)
            .background(bgColor)
            .border(
                width = if (isFocused) 2.dp else 0.dp,
                color = borderColor,
                shape = CircleShape
            )
            .onFocusChanged { isFocused = it.isFocused }
            .clickable(onClick = onClick)
            .padding(horizontal = 15.dp)
    ) {
        Text(
            text = label,
            color = textColor,
            fontSize = 13.5.sp,
            fontWeight = if (selected) FontWeight.Bold else FontWeight.SemiBold,
            maxLines = 1
        )
    }
}

@Composable
private fun LiveSignalBars(
    color: Color,
    animated: Boolean,
    modifier: Modifier = Modifier
) {
    val phase by rememberTvMotionPhase(active = animated, periodMs = 920L)
    val phaseOffsets = remember { floatArrayOf(0.0f, 1.85f, 3.45f) }
    val secondaryOffsets = remember { floatArrayOf(0.4f, 1.3f, 2.2f) }
    Canvas(modifier = modifier) {
        val barCount = phaseOffsets.size
        val gap = size.width * 0.20f
        val barWidth = ((size.width - gap * (barCount - 1)) / barCount).coerceAtLeast(1.8.dp.toPx())
        val tick = phase
        for (idx in 0 until barCount) {
            val ratio = if (animated) {
                val primary = kotlin.math.sin((tick * 2f + phaseOffsets[idx]).toDouble()).toFloat()
                val harmonic = kotlin.math.cos((tick * 3f - secondaryOffsets[idx]).toDouble()).toFloat()
                (0.24f + 0.76f * kotlin.math.abs(primary * 0.68f + harmonic * 0.32f)).coerceIn(0.20f, 1.0f)
            } else {
                0.35f
            }
            val h = size.height * ratio
            drawRoundRect(
                color = color,
                topLeft = Offset(idx * (barWidth + gap), size.height - h),
                size = Size(barWidth, h),
                cornerRadius = CornerRadius(barWidth / 2f, barWidth / 2f)
            )
        }
    }
}

@Composable
private fun LiveDockChannelCard(
    channel: LiveChannel,
    isActive: Boolean,
    isDockFocused: Boolean,
    cardWidth: Dp,
    cardHeight: Dp,
    isFavorite: Boolean,
    isPlaying: Boolean,
    isBuffering: Boolean
) {
    val tint = liveCategoryTint(channel.category)
    val cardShape = RoundedCornerShape(14.dp)
    val isFocusedCard = isActive && isDockFocused
    val borderColor = when {
        isFocusedCard -> Color.White
        isPlaying -> Color(0xB838BDF8)
        isActive -> Color(0x55FFFFFF)
        else -> Color(0x20FFFFFF)
    }
    val borderWidth = if (isFocusedCard) 2.dp else if (isPlaying) 1.5.dp else 1.dp
    val surfaceColor = when {
        isFocusedCard -> Color(0xF5192438)
        isPlaying -> Color(0xEA121D30)
        else -> Color(0xDC0D1320)
    }

    Box(
        modifier = Modifier
            .width(cardWidth)
            .height(cardHeight)
            .clip(cardShape)
            .background(surfaceColor)
            .border(width = borderWidth, color = borderColor, shape = cardShape)
    ) {
        // Subtle editorial top hairline accent when playing or focused
        if (isFocusedCard || isPlaying) {
            Box(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .fillMaxWidth()
                    .height(2.dp)
                    .background(if (isPlaying) TvAccentBlue else tint.copy(alpha = 0.85f))
            )
        }

        Column(
            verticalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 15.dp, vertical = 12.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                if (channel.logoUrl.isNotBlank()) {
                    TvChannelLogo(
                        url = channel.logoUrl,
                        name = channel.name,
                        height = 28.dp,
                        maxWidth = 80.dp
                    )
                } else {
                    Text(
                        text = channel.category,
                        color = if (isPlaying) Color.White else Color(0xBBF8FAFC),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        maxLines = 1,
                        modifier = Modifier
                            .clip(RoundedCornerShape(5.dp))
                            .background(if (isPlaying) Color(0x3638BDF8) else Color(0x18FFFFFF))
                            .padding(horizontal = 6.dp, vertical = 1.5.dp)
                    )
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    if (isBuffering) {
                        CinemaFluidSpinner(size = 13.dp)
                    } else if (isPlaying) {
                        LiveSignalBars(
                            color = TvAccentBlue,
                            animated = true,
                            modifier = Modifier.size(width = 14.dp, height = 11.dp)
                        )
                    }
                    Icon(
                        imageVector = if (isFavorite) Icons.Rounded.Favorite else Icons.Rounded.FavoriteBorder,
                        contentDescription = if (isFavorite) "已收藏" else "收藏",
                        tint = if (isFavorite) Color(0xFFFF453A) else Color(0x47FFFFFF),
                        modifier = Modifier.size(14.dp)
                    )
                }
            }

            Text(
                text = channel.name,
                color = Color.White,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = (-0.2).sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Text(
                text = when {
                    isPlaying && isFocusedCard -> if (LocalInteractionMode.current.isTouchMode) "正在预览 · 点击全屏" else "正在预览 · 按 OK 全屏"
                    isPlaying -> "正在播放 · ${channel.category}"
                    isFocusedCard -> if (LocalInteractionMode.current.isTouchMode) "点击预览 · ${channel.routes.size} 路" else "按 OK 切换 · ${channel.routes.size} 路"
                    else -> "${channel.category} · ${channel.routes.size} 路信号"
                },
                color = if (isFocusedCard || isPlaying) Color(0xFFBAE6FD) else Color(0x8AF8FAFC),
                fontSize = 12.sp,
                fontWeight = if (isFocusedCard || isPlaying) FontWeight.SemiBold else FontWeight.Medium,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun FullscreenLivePlayer(
    uiState: OpenTvUiState,
    playerState: PlayerUiState,
    viewModel: OpenTvViewModel,
    onEnterPip: () -> Unit = {}
) {
    val activeChannel = uiState.activeLiveChannel
    val liveEpg by viewModel.activeLiveEpg.collectAsState()
    val numericDigits by viewModel.numericChannelBuffer.collectAsState()
    val retryFocus = remember { FocusRequester() }
    val interactionMode = LocalInteractionMode.current
    var isScreenLocked by remember { mutableStateOf(false) }

    LaunchedEffect(playerState.errorMessage) {
        if (playerState.errorMessage != null) {
            isScreenLocked = false
            delay(80L)
            if (interactionMode.isTvRemoteUi) {
                runCatching { retryFocus.requestFocus() }
            }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Transparent)
    ) {
        PlayerTouchGestureLayer(
            enabled = interactionMode.isTouchMode &&
                !uiState.showLiveDrawer &&
                !uiState.showLiveMenu &&
                playerState.errorMessage == null,
            isLocked = isScreenLocked,
            onToggleLock = {
                isScreenLocked = !isScreenLocked
                if (isScreenLocked) {
                    viewModel.hideOsd()
                } else {
                    viewModel.revealOsd(5500L)
                }
            },
            showLockButton = uiState.showOsd && !uiState.showLiveDrawer && !uiState.showLiveMenu,
            enableSeek = false,
            enableVerticalGestures = true,
            enableSpeedBoost = false,
            onSingleTap = {
                if (uiState.showOsd) viewModel.hideOsd() else viewModel.revealOsd(6500L)
            },
            onDoubleTapCenter = {
                viewModel.toggleLiveDrawer()
            }
        )

        if (uiState.settings.alwaysOnClock && !uiState.showOsd && !uiState.showLiveDrawer && !uiState.showLiveMenu) {
            LiveCornerClock(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(top = 24.dp, end = 34.dp)
            )
        }

        // Tablet Touch Top Bar (Back, Favorite, PiP, Clock)
        TvFadeOverlay(
            visible = interactionMode.isTouchMode &&
                !isScreenLocked &&
                uiState.showOsd &&
                !uiState.showLiveDrawer &&
                !uiState.showLiveMenu &&
                playerState.errorMessage == null,
            modifier = Modifier
                .align(Alignment.TopCenter)
                .zIndex(22f)
        ) {
            val isFav = activeChannel != null && activeChannel.id in uiState.favoriteChannelIds
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.verticalGradient(
                            0.0f to Color(0xD804070E),
                            0.72f to Color(0x6604070E),
                            1.0f to Color.Transparent
                        )
                    )
                    .padding(start = 24.dp, end = 24.dp, top = 18.dp, bottom = 26.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    TvBackButton(
                        label = "返回",
                        onClick = { viewModel.exitFullscreenPlayer() }
                    )
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(Color(0x33EF4444))
                            .border(1.dp, Color(0x66EF4444), CircleShape)
                            .padding(horizontal = 10.dp, vertical = 4.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(7.dp)
                                .clip(CircleShape)
                                .background(Color(0xFFEF4444))
                        )
                        Text(
                            text = "LIVE",
                            color = Color.White,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    if (playerState.videoHeight > 0) {
                        Text(
                            text = playerState.qualityBadge,
                            color = TvAccentBlue,
                            fontSize = 11.5.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier
                                .clip(CircleShape)
                                .background(Color(0x2838BDF8))
                                .padding(horizontal = 9.dp, vertical = 3.dp)
                        )
                    }
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    if (activeChannel != null) {
                        TvToolbarPillButton(
                            label = if (isFav) "已收藏" else "收藏",
                            accent = if (isFav) TvAccentAmber else null,
                            onClick = {
                                viewModel.toggleFavorite(activeChannel)
                                viewModel.revealOsd(6500L)
                            }
                        )
                    }
                    if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                        TvToolbarPillButton(
                            label = "小窗",
                            onClick = onEnterPip
                        )
                    }
                    LiveCornerClock()
                }
            }
        }

        CinemaBufferingOverlay(
            visible = playerState.isBuffering && playerState.errorMessage == null,
            title = activeChannel?.name ?: "正在连接直播",
            subtitle = if (activeChannel != null) {
                "线路 ${uiState.activeLiveRouteIdx + 1}/${activeChannel.routes.size}"
            } else "",
            isLive = true
        )

        if (playerState.errorMessage != null) {
            StructuredPlayerErrorOverlay(
                title = "${activeChannel?.name ?: "直播频道"} 暂时无法播放",
                errorInfo = playerState.playerError,
                fallbackMessage = playerState.errorMessage.orEmpty(),
                canSwitchRoute = activeChannel != null && activeChannel.routes.size > 1,
                retryFocus = retryFocus,
                onRetry = {
                    if (activeChannel != null) {
                        viewModel.playLiveChannel(activeChannel, uiState.activeLiveRouteIdx)
                    }
                },
                onSwitchRoute = { viewModel.switchLiveRoute(1) },
                onForceSoftware = { viewModel.forceSoftwareDecode() },
                onOpenSources = { viewModel.toggleLiveMenu() },
                secondaryButtonLabel = "换源 / 画质"
            )
        }

        if (numericDigits.isNotEmpty()) {
            NumericChannelHud(
                digits = numericDigits,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(top = 34.dp, start = 40.dp)
            )
        }

        TvFadeOverlay(
            visible = !isScreenLocked && uiState.showOsd && !uiState.showLiveDrawer && !uiState.showLiveMenu && playerState.errorMessage == null,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .zIndex(22f)
        ) {
            val cinemaTextShadow = androidx.compose.ui.graphics.Shadow(
                color = Color(0xCC000000),
                offset = Offset(0f, 1.5f),
                blurRadius = 8f
            )
            val isFav = activeChannel != null && activeChannel.id in uiState.favoriteChannelIds
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.verticalGradient(
                            0.0f to Color.Transparent,
                            0.24f to Color(0x5A04070E),
                            0.68f to Color(0xBD04070E),
                            1.0f to Color(0xEB04070E)
                        )
                    )
                    .padding(start = 40.dp, end = 40.dp, top = 42.dp, bottom = 24.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            if (activeChannel != null) {
                                TvChannelLogo(
                                    url = activeChannel.logoUrl,
                                    name = activeChannel.name,
                                    height = 30.dp,
                                    maxWidth = 84.dp
                                )
                            }
                            Text(
                                text = activeChannel?.name ?: "电视直播",
                                color = Color.White,
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Bold,
                                style = TextStyle(shadow = cinemaTextShadow),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            if (activeChannel != null) {
                                Text(
                                    text = "线路 ${uiState.activeLiveRouteIdx + 1}/${activeChannel.routes.size}",
                                    color = Color(0xEEFFFFFF),
                                    fontSize = 12.sp,
                                    modifier = Modifier
                                        .clip(CircleShape)
                                        .background(Color(0x28FFFFFF))
                                        .padding(horizontal = 10.dp, vertical = 3.dp)
                                )
                            }
                            if (playerState.hdrFormatLabel.isNotEmpty()) {
                                Text(
                                    text = playerState.hdrFormatLabel,
                                    color = TvAccentAmber,
                                    fontSize = 11.5.sp,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier
                                        .clip(CircleShape)
                                        .background(Color(0x2CFBBF24))
                                        .padding(horizontal = 8.dp, vertical = 2.dp)
                                )
                            }
                        }
                        if (liveEpg != null) {
                            Spacer(Modifier.height(6.dp))
                            LiveEpgBanner(epg = liveEpg)
                        }
                    }

                    Spacer(Modifier.width(16.dp))

                    if (interactionMode.isTouchMode) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            TvToolbarPillButton(
                                label = "上一台",
                                onClick = {
                                    viewModel.zapLiveChannel(-1)
                                    viewModel.revealOsd(6500L)
                                }
                            )
                            TvToolbarPillButton(
                                label = "下一台",
                                onClick = {
                                    viewModel.zapLiveChannel(1)
                                    viewModel.revealOsd(6500L)
                                }
                            )
                            if (activeChannel != null && activeChannel.routes.size > 1) {
                                TvToolbarPillButton(
                                    label = "换源",
                                    onClick = {
                                        viewModel.switchLiveRoute(1)
                                        viewModel.revealOsd(6500L)
                                    }
                                )
                            }
                            TvToolbarPillButton(
                                label = "频道列表",
                                accent = TvAccentBlue,
                                onClick = { viewModel.toggleLiveDrawer() }
                            )
                            TvToolbarPillButton(
                                label = "设置",
                                onClick = { viewModel.toggleLiveMenu() }
                            )
                        }
                    } else {
                        Text(
                            text = "上下换台 · 左右换源 · OK 节目单 · 长按OK收藏",
                            color = Color(0x99CBD5E1),
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium,
                            style = TextStyle(shadow = cinemaTextShadow),
                            maxLines = 1
                        )
                    }
                }
            }
        }

        AnimatedVisibility(
            visible = uiState.showLiveDrawer,
            enter = fadeIn(tween(180)) + scaleIn(tween(220, easing = FastOutSlowInEasing), initialScale = 0.96f),
            exit = fadeOut(tween(140)) + scaleOut(tween(140), targetScale = 0.96f),
            modifier = Modifier
                .fillMaxSize()
                .zIndex(35f)
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0x8804070E))
                    .pointerInput(Unit) {
                        detectTapGestures { viewModel.toggleLiveDrawer() }
                    }
            ) {
                Box(
                    modifier = Modifier.pointerInput(Unit) {
                        detectTapGestures { }
                    }
                ) {
                    LiveChannelDrawer(uiState = uiState, viewModel = viewModel)
                }
            }
        }

        if (uiState.showLiveMenu) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0x5504070E))
                    .zIndex(34f)
                    .pointerInput(Unit) {
                        detectTapGestures { viewModel.toggleLiveMenu() }
                    }
            )
        }

        TvSlideDrawerContainer(
            visible = uiState.showLiveMenu,
            fromRight = true,
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .zIndex(35f)
        ) {
            LivePlayerMenuDrawer(
                uiState = uiState,
                playerState = playerState,
                viewModel = viewModel
            )
        }
    }
}

@Composable
private fun LivePlayerMenuDrawer(
    uiState: OpenTvUiState,
    playerState: PlayerUiState,
    viewModel: OpenTvViewModel
) {
    val activeChannel = uiState.activeLiveChannel
    val firstControlFocus = remember { FocusRequester() }

    LaunchedEffect(uiState.showLiveMenu) {
        if (uiState.showLiveMenu) {
            delay(90L)
            runCatching { firstControlFocus.requestFocus() }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxHeight()
            .width(444.dp)
            .padding(top = 16.dp, bottom = 16.dp, end = 16.dp)
            .clip(Shape24)
            .background(TvGlassBrush)
            .border(1.dp, TvGlassBorder, Shape24)
            .padding(24.dp)
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Text(
                text = "直播设置",
                color = Color.White,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(2.dp))
            Text(
                text = "${activeChannel?.name ?: "直播频道"} · 线路与画面比例",
                color = TvTextSecondary,
                fontSize = 12.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }

        Spacer(Modifier.height(16.dp))

        Column(
            verticalArrangement = Arrangement.spacedBy(18.dp),
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
        ) {
            if (activeChannel != null) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.SwapHoriz,
                            contentDescription = null,
                            tint = TvAccentBlue,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = "切换直播源 / 线路（共 ${activeChannel.routes.size} 路）",
                            color = TvAccentBlue,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    activeChannel.routes.forEachIndexed { idx, routeUrl ->
                        val isCurrent = idx == uiState.activeLiveRouteIdx
                        val hostLabel = remember(routeUrl) {
                            runCatching { Uri.parse(routeUrl).host?.removePrefix("www.") ?: "" }.getOrDefault("")
                        }
                        val mod = if (idx == 0) {
                            Modifier.fillMaxWidth().focusRequester(firstControlFocus)
                        } else {
                            Modifier.fillMaxWidth()
                        }
                        TvFocusCard(
                            onClick = { viewModel.selectLiveRoute(idx) },
                            shape = Shape14,
                            containerColor = if (isCurrent) Color(0x3038BDF8) else Color(0x16FFFFFF),
                            focusedColor = Color.White,
                            selected = isCurrent,
                            focusScale = 1.03f,
                            modifier = mod
                        ) { isFocused ->
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 14.dp, vertical = 11.dp)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Text(
                                        text = String.format("%02d", idx + 1),
                                        color = if (isFocused) TvBgDeep else if (isCurrent) TvAccentBlue else TvTextSecondary,
                                        fontSize = 11.sp,
                                        fontFamily = FontFamily.Monospace,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(6.dp))
                                            .background(
                                                if (isFocused) Color(0x220F172A)
                                                else if (isCurrent) Color(0x2838BDF8)
                                                else Color(0x18FFFFFF)
                                            )
                                            .padding(horizontal = 6.dp, vertical = 2.dp)
                                    )
                                    Text(
                                        text = if (hostLabel.isNotBlank()) "线路 ${idx + 1} · $hostLabel" else "线路 ${idx + 1}",
                                        color = if (isFocused) TvBgDeep else Color.White,
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    if (isCurrent) {
                                        Box(
                                            modifier = Modifier
                                                .size(7.dp)
                                                .clip(CircleShape)
                                                .background(if (isFocused) Color(0xFF059669) else TvAccentEmerald)
                                        )
                                    }
                                    Text(
                                        text = if (isCurrent) "当前播放" else "切换",
                                        color = if (isFocused) TvBgDeep else if (isCurrent) TvAccentEmerald else TvTextSecondary,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "画面比例",
                    color = TvAccentBlue,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    AspectMode.LIVE_MODES.forEach { mode ->
                        val active = uiState.settings.aspectMode == mode
                        TvFocusCard(
                            onClick = {
                                viewModel.updateSettings(uiState.settings.copy(aspectMode = mode))
                                viewModel.showToast("直播画面比例：${mode.label}")
                            },
                            shape = Shape12,
                            containerColor = if (active) Color.White else Color(0x14FFFFFF),
                            focusedColor = Color.White,
                            selected = active,
                            focusScale = 1.04f,
                            modifier = Modifier
                                .weight(1f)
                                .height(40.dp)
                        ) { isFocused ->
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier.fillMaxSize()
                            ) {
                                Text(
                                    text = mode.shortLabel,
                                    color = if (isFocused || active) TvBgDeep else Color.White,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    textAlign = TextAlign.Center,
                                    maxLines = 1
                                )
                            }
                        }
                    }
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "快捷播放控制",
                    color = TvAccentBlue,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold
                )
                if (activeChannel != null) {
                    val isFav = activeChannel.id in uiState.favoriteChannelIds
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        TvActionButton(
                            label = if (isFav) "取消收藏" else "收藏本台",
                            icon = if (isFav) Icons.Rounded.Favorite else Icons.Rounded.FavoriteBorder,
                            onClick = { viewModel.toggleFavorite(activeChannel) },
                            modifier = Modifier.weight(1f)
                        )
                        TvActionButton(
                            label = "重新加载线路",
                            onClick = { viewModel.playLiveChannel(activeChannel, uiState.activeLiveRouteIdx) },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
                SettingsToggleRow(
                    title = "断流自动换源",
                    subtitle = "播放卡死自动切换备用线路",
                    enabled = uiState.settings.autoFailover,
                    onToggle = {
                        viewModel.updateSettings(uiState.settings.copy(autoFailover = !uiState.settings.autoFailover))
                    }
                )
                SettingsToggleRow(
                    title = "跨台音量均衡",
                    subtitle = "保持各频道响度一致",
                    enabled = uiState.settings.loudnessBalance,
                    onToggle = {
                        viewModel.updateSettings(uiState.settings.copy(loudnessBalance = !uiState.settings.loudnessBalance))
                    }
                )
                SettingsToggleRow(
                    title = "右上角常驻时钟",
                    subtitle = "全屏看直播柔和显示时间",
                    enabled = uiState.settings.alwaysOnClock,
                    onToggle = {
                        viewModel.updateSettings(uiState.settings.copy(alwaysOnClock = !uiState.settings.alwaysOnClock))
                    }
                )
            }
        }
    }
}

@Composable
private fun LiveCornerClock(modifier: Modifier = Modifier) {
    var clockText by remember { mutableStateOf("") }
    LaunchedEffect(Unit) {
        val fmt = SimpleDateFormat("HH:mm:ss", Locale.getDefault())
        while (true) {
            clockText = fmt.format(Date())
            delay(1_000L)
        }
    }
    Text(
        text = clockText,
        color = Color(0xEBFFFFFF),
        fontSize = 18.sp,
        fontFamily = FontFamily.Monospace,
        fontWeight = FontWeight.SemiBold,
        style = TextStyle(
            shadow = androidx.compose.ui.graphics.Shadow(
                color = Color(0xCC000000),
                offset = Offset(0f, 1.5f),
                blurRadius = 6f
            )
        ),
        modifier = modifier.padding(horizontal = 4.dp, vertical = 2.dp)
    )
}

private fun liveCategoryAccent(category: String): Pair<Color, Color> = when (category) {
    "央视", "央视频超清" -> Color(0xFFEF4444) to Color(0xFFF59E0B)
    "卫视" -> Color(0xFF38BDF8) to Color(0xFF818CF8)
    "体育竞技" -> Color(0xFF10B981) to Color(0xFF34D399)
    "影视剧场" -> Color(0xFFF59E0B) to Color(0xFFFB7185)
    "少儿" -> Color(0xFFFB7185) to Color(0xFFF472B6)
    "新闻资讯" -> Color(0xFF06B6D4) to Color(0xFF38BDF8)
    "港澳台" -> Color(0xFFA78BFA) to Color(0xFF38BDF8)
    "我的收藏" -> Color(0xFFF59E0B) to Color(0xFFFDE047)
    else -> Color(0xFF38BDF8) to Color(0xFF60A5FA)
}

@Composable
private fun LiveChannelDrawer(
    uiState: OpenTvUiState,
    viewModel: OpenTvViewModel
) {
    val metrics = LocalTvMetrics.current
    val categories = remember(uiState.channels, uiState.favoriteChannelIds) {
        viewModel.buildAvailableCategories(uiState.channels, uiState.favoriteChannelIds)
    }
    val list = remember(uiState.channels, uiState.selectedCategory, uiState.favoriteChannelIds) {
        when (uiState.selectedCategory) {
            "全部" -> uiState.channels
            "我的收藏" -> uiState.channels.filter { it.id in uiState.favoriteChannelIds }
            else -> uiState.channels.filter { it.category == uiState.selectedCategory }
        }
    }
    val categoryListState = rememberLazyListState()
    val channelGridState = rememberLazyGridState()
    val coroutineScope = rememberCoroutineScope()
    val activeFocusRequester = remember { FocusRequester() }
    val firstChannelFocus = remember { FocusRequester() }
    val categoryFocusRequesters = remember(categories) {
        categories.associateWith { FocusRequester() }
    }
    val activeIdx = remember(list, uiState.activeLiveChannel) {
        list.indexOfFirst { it.id == uiState.activeLiveChannel?.id }.coerceAtLeast(0)
    }
    val selectedCatIdx = remember(categories, uiState.selectedCategory) {
        categories.indexOf(uiState.selectedCategory).coerceAtLeast(0)
    }

    LaunchedEffect(uiState.showLiveDrawer) {
        if (uiState.showLiveDrawer) {
            categoryListState.scrollToItem((selectedCatIdx - 2).coerceAtLeast(0))
            if (list.isNotEmpty()) {
                channelGridState.scrollToItem((activeIdx - 4).coerceAtLeast(0))
                delay(90L)
                runCatching { activeFocusRequester.requestFocus() }
            } else {
                delay(90L)
                runCatching { categoryFocusRequesters[uiState.selectedCategory]?.requestFocus() }
            }
        }
    }

    LaunchedEffect(uiState.selectedCategory) {
        if (uiState.showLiveDrawer && list.isNotEmpty()) {
            val hasPlaying = list.any { it.id == uiState.activeLiveChannel?.id }
            channelGridState.scrollToItem(if (hasPlaying) (activeIdx - 4).coerceAtLeast(0) else 0)
        }
    }

    val cardHeight = if (metrics.isCompact) 54.dp else 58.dp

    Column(
        modifier = Modifier
            .fillMaxWidth(0.92f)
            .fillMaxHeight(0.78f)
            .clip(Shape24)
            .background(
                Brush.verticalGradient(
                    0.0f to Color(0xEB0A111E),
                    1.0f to Color(0xF5050811)
                )
            )
            .border(1.dp, TvGlassBorder, Shape24)
            .padding(
                horizontal = if (metrics.isCompact) 20.dp else 26.dp,
                vertical = if (metrics.isCompact) 18.dp else 22.dp
            )
    ) {
        // Single-Row Category Filter Ribbon + Quiet Count
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 12.dp)
        ) {
            LazyRow(
                state = categoryListState,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(vertical = 4.dp),
                modifier = Modifier.weight(1f)
            ) {
                items(categories, key = { "epg_matrix_cat_$it" }) { cat ->
                    val active = cat == uiState.selectedCategory
                    val (catColor, _) = remember(cat) { liveCategoryAccent(cat) }
                    TvFocusCard(
                        onClick = {
                            viewModel.selectCategory(cat)
                            if (list.isNotEmpty()) {
                                coroutineScope.launch {
                                    val hasPlaying = list.any { it.id == uiState.activeLiveChannel?.id }
                                    val targetIdx = if (hasPlaying) activeIdx else 0
                                    channelGridState.scrollToItem((targetIdx - 4).coerceAtLeast(0))
                                    withFrameNanos { }
                                    runCatching {
                                        if (hasPlaying) activeFocusRequester.requestFocus() else firstChannelFocus.requestFocus()
                                    }
                                }
                            }
                        },
                        shape = CircleShape,
                        containerColor = if (active) catColor.copy(alpha = 0.24f) else Color(0x16FFFFFF),
                        focusedColor = Color.White,
                        selected = active,
                        focusScale = 1.05f,
                        modifier = Modifier
                            .focusRequester(categoryFocusRequesters.getValue(cat))
                            .onFocusChanged { fs ->
                                if (fs.isFocused && uiState.selectedCategory != cat) {
                                    viewModel.selectCategory(cat)
                                }
                            }
                            .onPreviewKeyEvent { ev ->
                                if (ev.type == KeyEventType.KeyDown) {
                                    when (ev.key) {
                                        Key.DirectionDown -> {
                                            if (list.isNotEmpty()) {
                                                coroutineScope.launch {
                                                    val hasPlaying = list.any { it.id == uiState.activeLiveChannel?.id }
                                                    val targetIdx = if (hasPlaying) activeIdx else 0
                                                    channelGridState.scrollToItem((targetIdx - 4).coerceAtLeast(0))
                                                    withFrameNanos { }
                                                    runCatching {
                                                        if (hasPlaying) activeFocusRequester.requestFocus() else firstChannelFocus.requestFocus()
                                                    }
                                                }
                                            }
                                            true
                                        }
                                        Key.DirectionUp -> true
                                        else -> false
                                    }
                                } else false
                            }
                    ) { isFocused ->
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            modifier = Modifier.padding(horizontal = 13.dp, vertical = 6.5.dp)
                        ) {
                            if (active && !isFocused) {
                                Box(
                                    modifier = Modifier
                                        .size(5.dp)
                                        .clip(CircleShape)
                                        .background(catColor)
                                )
                            }
                            Text(
                                text = cat,
                                color = if (isFocused) TvBgDeep else if (active) Color.White else Color(0xC2CBD5E1),
                                fontSize = 12.5.sp,
                                fontWeight = if (active || isFocused) FontWeight.Bold else FontWeight.Medium,
                                maxLines = 1
                            )
                        }
                    }
                }
            }

            Text(
                text = "${list.size} 个频道",
                color = Color(0x88CBD5E1),
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium
            )
        }

        // 4-Column Compact Channel Grid
        if (list.isEmpty()) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ) {
                Text(
                    text = if (uiState.selectedCategory == "我的收藏") {
                        if (LocalInteractionMode.current.isTouchMode) {
                            "暂无收藏频道，长按频道卡片或在全屏顶部点击「收藏」即可添加"
                        } else {
                            "暂无收藏频道，全屏播放时长按 OK 键可收藏当前台"
                        }
                    } else "该分类暂无可用频道",
                    color = TvTextSecondary,
                    fontSize = 14.sp
                )
            }
        } else {
            LazyVerticalGrid(
                state = channelGridState,
                columns = GridCells.Fixed(4),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                contentPadding = PaddingValues(vertical = 4.dp),
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .focusRestorer()
            ) {
                gridItemsIndexed(list, key = { _, ch -> "epg_grid_${ch.id}" }) { idx, ch ->
                    val playing = uiState.activeLiveChannel?.id == ch.id
                    val isFav = ch.id in uiState.favoriteChannelIds

                    var itemMod: Modifier = Modifier
                        .fillMaxWidth()
                        .height(cardHeight)
                    if (idx == 0) {
                        itemMod = itemMod.focusRequester(firstChannelFocus)
                    }
                    if (idx == activeIdx) {
                        itemMod = itemMod.focusRequester(activeFocusRequester)
                    }
                    if (idx < 4) {
                        itemMod = itemMod.onPreviewKeyEvent { ev ->
                            if (ev.type == KeyEventType.KeyDown && ev.key == Key.DirectionUp) {
                                coroutineScope.launch {
                                    categoryListState.animateScrollToItem((selectedCatIdx - 2).coerceAtLeast(0))
                                    withFrameNanos { }
                                    runCatching { categoryFocusRequesters[uiState.selectedCategory]?.requestFocus() }
                                }
                                true
                            } else false
                        }
                    }

                    TvFocusCard(
                        onClick = {
                            if (playing) {
                                viewModel.toggleLiveDrawer()
                            } else {
                                viewModel.playLiveChannel(ch, 0)
                            }
                        },
                        shape = Shape12,
                        containerColor = if (playing) Color(0xFF14243D) else Color(0xB80E1525),
                        focusedColor = Color(0xFFF8FAFC),
                        selected = playing,
                        focusScale = 1.035f,
                        modifier = itemMod
                    ) { isFocused ->
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(horizontal = 13.dp)
                        ) {
                            TvChannelLogo(
                                url = ch.logoUrl,
                                name = ch.name,
                                height = 22.dp,
                                maxWidth = 56.dp,
                                onLightBackground = isFocused
                            )
                            Text(
                                text = ch.name,
                                color = if (isFocused) TvBgDeep else Color.White,
                                fontSize = if (metrics.isCompact) 13.5.sp else 14.5.sp,
                                fontWeight = if (playing || isFocused) FontWeight.Bold else FontWeight.SemiBold,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.weight(1f)
                            )
                            if (playing) {
                                LiveSignalBars(
                                    color = if (isFocused) Color(0xFF0284C7) else TvAccentEmerald,
                                    animated = true,
                                    modifier = Modifier.size(width = 12.dp, height = 9.dp)
                                )
                            }
                            if (isFav) {
                                Icon(
                                    imageVector = Icons.Rounded.Favorite,
                                    contentDescription = "已收藏",
                                    tint = if (isFocused) Color(0xFFD97706) else TvAccentAmber,
                                    modifier = Modifier.size(12.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun VodScreen(
    uiState: OpenTvUiState,
    viewModel: OpenTvViewModel,
    vodTopSearchFocus: FocusRequester
) {
    if (uiState.isVodSearchOpen) {
        VodLumeSearchScreen(uiState = uiState, viewModel = viewModel)
    } else {
        VodLumeHomeScreen(
            uiState = uiState,
            viewModel = viewModel,
            vodTopSearchFocus = vodTopSearchFocus
        )
    }
}

@Composable
private fun VodAmbientCinemaBackdrop(
    posterUrl: String,
    title: String,
    modifier: Modifier = Modifier
) {
    Box(modifier = modifier.fillMaxSize().background(TvBgDeep)) {
        if (posterUrl.isNotBlank()) {
            TvPosterImage(
                url = posterUrl,
                title = title,
                maxDim = 960,
                contentScale = ContentScale.Crop,
                showFallbackText = false,
                modifier = Modifier
                    .fillMaxSize()
                    .graphicsLayer {
                        scaleX = 1.18f
                        scaleY = 1.18f
                        alpha = 0.24f
                    }
            )
        }
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.horizontalGradient(
                        0.0f to TvBgDeep,
                        0.36f to TvBgDeep.copy(alpha = 0.90f),
                        0.68f to TvBgDeep.copy(alpha = 0.56f),
                        1.0f to TvBgDeep.copy(alpha = 0.72f)
                    )
                )
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        0.0f to Color(0x88060A12),
                        0.26f to Color(0x38060A12),
                        0.58f to Color(0x9E060A12),
                        0.85f to Color(0xEB050910),
                        1.0f to Color(0xFA050910)
                    )
                )
        )
    }
}

@Composable
private fun VodLumeHomeScreen(
    uiState: OpenTvUiState,
    viewModel: OpenTvViewModel,
    vodTopSearchFocus: FocusRequester
) {
    val metrics = LocalTvMetrics.current
    val entryFocus = LocalContentFocusRequester.current
    val coroutineScope = rememberCoroutineScope()
    val listState = rememberLazyListState()

    val activeSite = remember(uiState.vodSites, uiState.activeVodSiteId) {
        uiState.vodSites.find { it.id == uiState.activeVodSiteId } ?: uiState.vodSites.firstOrNull()
    }
    val hotFeedItems = remember(uiState.doubanHotItems, uiState.vodItems) {
        uiState.doubanHotItems.ifEmpty { uiState.vodItems }
    }
    val displayShelves = remember(uiState.doubanShelves, hotFeedItems, activeSite?.name) {
        if (uiState.doubanShelves.isNotEmpty()) {
            uiState.doubanShelves
        } else if (hotFeedItems.isNotEmpty()) {
            listOf(
                DoubanHotShelf(
                    id = "fallback_hot",
                    title = "正在热播",
                    subtitle = activeSite?.name.orEmpty(),
                    accentHex = 0xFFF59E0BL,
                    items = hotFeedItems
                )
            )
        } else {
            emptyList()
        }
    }
    val spotlightItem = remember(displayShelves, hotFeedItems, uiState.spotlightVodId) {
        displayShelves.asSequence().flatMap { it.items.asSequence() }.find { it.id == uiState.spotlightVodId }
            ?: hotFeedItems.find { it.id == uiState.spotlightVodId }
            ?: displayShelves.firstOrNull()?.items?.firstOrNull()
            ?: hotFeedItems.firstOrNull()
    }
    val hasHistory = uiState.vodHistory.isNotEmpty()
    var historySelectedIdx by remember { mutableIntStateOf(0) }
    var isCatalogFocused by remember(hasHistory) { mutableStateOf(!hasHistory) }
    var heroShowsHistory by remember(hasHistory) { mutableStateOf(hasHistory) }
    val activeHistoryRecord = if (hasHistory) {
        uiState.vodHistory.getOrNull(historySelectedIdx.coerceIn(0, uiState.vodHistory.lastIndex))
            ?: uiState.vodHistory.firstOrNull()
    } else {
        null
    }
    val historyMatchedItem = remember(activeHistoryRecord, hotFeedItems, uiState.vodItems) {
        activeHistoryRecord?.let { rec ->
            val recKey = OpenTvRepository.normalizeVodTitle(rec.title)
            (hotFeedItems + uiState.vodItems).find {
                it.id == rec.itemId || (recKey.isNotEmpty() && OpenTvRepository.normalizeVodTitle(it.title) == recKey)
            }
        }
    }
    val shelfFocusRequesters = remember(displayShelves.map { it.id }) {
        List(displayShelves.size) { FocusRequester() }
    }
    val firstShelfFocus = if (hasHistory) {
        shelfFocusRequesters.firstOrNull()
    } else {
        entryFocus ?: shelfFocusRequesters.firstOrNull()
    }

    LaunchedEffect(
        displayShelves.isNotEmpty(),
        hasHistory,
        uiState.isLoadingVod,
        uiState.isTopNavFocused,
        uiState.contentFocusRequestToken
    ) {
        if (!uiState.isTopNavFocused && (hasHistory || displayShelves.isNotEmpty())) {
            listState.scrollToItem(0)
            if (hasHistory) heroShowsHistory = true
            delay(100L)
            runCatching { (entryFocus ?: firstShelfFocus)?.requestFocus() }
        }
    }

    when {
        (uiState.isLoadingVod || uiState.isLoadingDoubanHot) && displayShelves.isEmpty() && !hasHistory -> {
            Column(modifier = Modifier.fillMaxSize()) {
                Spacer(Modifier.height(metrics.headerHeight + 12.dp))
                LazyVerticalGrid(
                    columns = GridCells.Fixed(metrics.vodGridColumns),
                    horizontalArrangement = Arrangement.spacedBy(14.dp),
                    verticalArrangement = Arrangement.spacedBy(22.dp),
                    contentPadding = PaddingValues(start = metrics.horizontalPadding, end = metrics.horizontalPadding, top = 8.dp, bottom = 40.dp),
                    modifier = Modifier.weight(1f).fillMaxWidth()
                ) {
                    items(12, key = { "vod_skel_$it" }) {
                        CinemaSkeletonCard(
                            modifier = Modifier
                                .fillMaxWidth()
                                .aspectRatio(0.67f)
                        )
                    }
                }
            }
        }

        displayShelves.isEmpty() && !hasHistory -> {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "当前片源（${activeSite?.name ?: "默认"}）暂未返回内容",
                        color = TvTextSecondary,
                        fontSize = 15.sp
                    )
                    Spacer(Modifier.height(16.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        TvActionButton(
                            label = "切换片源 ▾",
                            primary = true,
                            onClick = { viewModel.openVodSourcePicker() },
                            modifier = if (entryFocus != null) Modifier.focusRequester(entryFocus) else Modifier
                        )
                        TvActionButton(
                            label = "全网搜片",
                            onClick = { viewModel.openVodSearch() }
                        )
                    }
                }
            }
        }

        else -> {
            val historyCardWidth = if (metrics.isCompact) 216.dp else 248.dp
            val historyCardHeight = if (metrics.isCompact) 122.dp else 138.dp
            val historyStageHeight = historyCardHeight + 18.dp

            val dockPosterWidth = if (metrics.isCompact) 122.dp else 140.dp
            val dockPosterHeight = if (metrics.isCompact) 170.dp else 196.dp
            val dockCardHeight = dockPosterHeight + 28.dp
            val dockStageHeight = dockCardHeight + 18.dp
            val useHistoryHero = heroShowsHistory && activeHistoryRecord != null
            val heroPosterUrl = if (useHistoryHero) {
                activeHistoryRecord!!.posterUrl.ifBlank { historyMatchedItem?.posterUrl.orEmpty() }
            } else {
                spotlightItem?.posterUrl ?: activeHistoryRecord?.posterUrl.orEmpty()
            }
            val heroTitleText = if (useHistoryHero) {
                activeHistoryRecord!!.title
            } else {
                spotlightItem?.title ?: activeHistoryRecord?.title.orEmpty()
            }

            Box(modifier = Modifier.fillMaxSize()) {
                if (heroTitleText.isNotBlank()) {
                    var settledHero by remember { mutableStateOf(heroPosterUrl to heroTitleText) }
                    LaunchedEffect(heroPosterUrl, heroTitleText) {
                        val nextPair = heroPosterUrl to heroTitleText
                        if (settledHero != nextPair) {
                            delay(150L)
                            settledHero = nextPair
                        }
                    }
                    Crossfade(
                        targetState = settledHero,
                        animationSpec = tween(durationMillis = 360),
                        label = "vod_dock_backdrop"
                    ) { (posterUrl, title) ->
                        VodAmbientCinemaBackdrop(
                            posterUrl = posterUrl,
                            title = title
                        )
                    }
                }

                LazyColumn(
                    state = listState,
                    contentPadding = PaddingValues(top = metrics.headerHeight + 12.dp, bottom = 36.dp),
                    verticalArrangement = Arrangement.spacedBy(20.dp),
                    modifier = Modifier
                        .fillMaxSize()
                        .focusRestorer()
                ) {
                    if (hasHistory) {
                        item(key = "vod_history_rail_section") {
                            Column(modifier = Modifier.fillMaxWidth()) {
                                VodSectionHeader(
                                    title = "历史记录",
                                    accentColor = TvAccentBlue,
                                    subtitle = "继续上次观看进度",
                                    modifier = Modifier.padding(horizontal = metrics.horizontalPadding)
                                )
                                Spacer(Modifier.height(4.dp))
                                AppleDockCarousel(
                                    items = uiState.vodHistory,
                                    selectedIndex = historySelectedIdx.coerceIn(0, uiState.vodHistory.lastIndex),
                                    cardWidth = historyCardWidth,
                                    cardHeight = historyCardHeight,
                                    stageHeight = historyStageHeight,
                                    startPadding = metrics.horizontalPadding,
                                    itemSpacing = 16.dp,
                                    spec = VodAppleDockSpec,
                                    looping = false,
                                    itemKey = { OpenTvRepository.normalizeVodTitle(it.title).ifBlank { it.itemId } },
                                    focusRequester = entryFocus,
                                    onDockFocusChanged = { focused ->
                                        if (focused) {
                                            isCatalogFocused = false
                                            heroShowsHistory = true
                                            coroutineScope.launch { listState.animateScrollToItem(0) }
                                        }
                                    },
                                    onMoveUp = {
                                        coroutineScope.launch { listState.animateScrollToItem(0) }
                                        viewModel.requestTopNavFocus()
                                    },
                                    onMoveDown = {
                                        firstShelfFocus?.let { target ->
                                            coroutineScope.launch {
                                                listState.animateScrollToItem(1)
                                                withFrameNanos { }
                                                runCatching { target.requestFocus() }
                                            }
                                        }
                                    },
                                    onSelectSettled = { realIdx, _ ->
                                        historySelectedIdx = realIdx
                                        if (!isCatalogFocused) {
                                            heroShowsHistory = true
                                        }
                                    },
                                    onActivate = { _, record ->
                                        viewModel.resumeVodFromHistory(record)
                                    }
                                ) { record, _, isActive, isDockFocused ->
                                    VodHistoryBigPosterCard(
                                        record = record,
                                        isActive = isActive,
                                        posterWidth = historyCardWidth,
                                        posterHeight = historyCardHeight,
                                        dockHasFocus = isDockFocused
                                    )
                                }
                            }
                        }
                    }

                    itemsIndexed(displayShelves, key = { _, shelf -> "vod_shelf_${shelf.id}" }) { shelfIdx, shelf ->
                        val lazyIdx = if (hasHistory) shelfIdx + 1 else shelfIdx
                        val shelfRequester = if (!hasHistory && shelfIdx == 0) {
                            entryFocus ?: shelfFocusRequesters[0]
                        } else {
                            shelfFocusRequesters[shelfIdx]
                        }
                        var shelfSelectedIdx by remember(shelf.id) { mutableIntStateOf(0) }
                        val headerSubtitle = buildString {
                            if (shelf.subtitle.isNotBlank()) append(shelf.subtitle)
                            if (shelf.items.isNotEmpty()) {
                                if (isNotEmpty()) append(" · ")
                                append("${shelf.items.size}部")
                            }
                        }

                        Column(modifier = Modifier.fillMaxWidth()) {
                            VodSectionHeader(
                                title = shelf.title,
                                accentColor = Color(shelf.accentHex),
                                subtitle = headerSubtitle,
                                modifier = Modifier.padding(horizontal = metrics.horizontalPadding)
                            )
                            Spacer(Modifier.height(4.dp))
                            AppleDockCarousel(
                                items = shelf.items,
                                selectedIndex = shelfSelectedIdx.coerceIn(0, (shelf.items.size - 1).coerceAtLeast(0)),
                                cardWidth = dockPosterWidth,
                                cardHeight = dockCardHeight,
                                stageHeight = dockStageHeight,
                                startPadding = metrics.horizontalPadding,
                                itemSpacing = 16.dp,
                                spec = VodAppleDockSpec,
                                looping = false,
                                itemKey = { "${shelf.id}_${it.id}" },
                                focusRequester = shelfRequester,
                                onDockFocusChanged = { focused ->
                                    isCatalogFocused = focused
                                    if (focused) {
                                        heroShowsHistory = false
                                        shelf.items.getOrNull(shelfSelectedIdx)?.let { active ->
                                            viewModel.focusSpotlightVod(active.id)
                                        }
                                        coroutineScope.launch { listState.animateScrollToItem(lazyIdx) }
                                    }
                                },
                                onMoveUp = {
                                    when {
                                        shelfIdx == 0 && hasHistory -> {
                                            coroutineScope.launch {
                                                listState.animateScrollToItem(0)
                                                heroShowsHistory = true
                                                withFrameNanos { }
                                                runCatching { entryFocus?.requestFocus() }
                                            }
                                        }
                                        shelfIdx == 0 -> {
                                            coroutineScope.launch { listState.animateScrollToItem(0) }
                                            viewModel.requestTopNavFocus()
                                        }
                                        else -> {
                                            val prevFocus = if (!hasHistory && shelfIdx - 1 == 0) {
                                                entryFocus ?: shelfFocusRequesters[0]
                                            } else {
                                                shelfFocusRequesters[shelfIdx - 1]
                                            }
                                            coroutineScope.launch {
                                                listState.animateScrollToItem(lazyIdx - 1)
                                                withFrameNanos { }
                                                runCatching { prevFocus.requestFocus() }
                                            }
                                        }
                                    }
                                },
                                onMoveDown = if (shelfIdx < displayShelves.lastIndex) {
                                    {
                                        coroutineScope.launch {
                                            listState.animateScrollToItem(lazyIdx + 1)
                                            withFrameNanos { }
                                            runCatching { shelfFocusRequesters[shelfIdx + 1].requestFocus() }
                                        }
                                    }
                                } else {
                                    null
                                },
                                onSelectSettled = { realIdx, item ->
                                    shelfSelectedIdx = realIdx
                                    if (isCatalogFocused) {
                                        heroShowsHistory = false
                                    }
                                    viewModel.focusSpotlightVod(item.id)
                                    if (uiState.doubanShelves.isEmpty() && realIdx >= uiState.vodItems.size - 6 && uiState.vodHasMore && !uiState.isLoadingMoreVod) {
                                        viewModel.loadMoreVod()
                                    }
                                },
                                onActivate = { _, item ->
                                    viewModel.openVodItem(item)
                                },
                                onLongPress = { _, item ->
                                    viewModel.toggleVodFavorite(item)
                                }
                            ) { item, _, isActive, isDockFocused ->
                                VodDockPosterCard(
                                    item = item,
                                    isActive = isActive,
                                    posterWidth = dockPosterWidth,
                                    posterHeight = dockPosterHeight,
                                    dockHasFocus = isDockFocused
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun VodDockPosterCard(
    item: VodItem,
    isActive: Boolean,
    posterWidth: Dp,
    posterHeight: Dp,
    dockHasFocus: Boolean
) {
    val cardShape = RoundedCornerShape(12.dp)
    val isFocusedCard = isActive && dockHasFocus
    val borderColor = when {
        isFocusedCard -> Color.White
        isActive -> Color(0x66FFFFFF)
        else -> Color(0x22FFFFFF)
    }
    val borderWidth = if (isFocusedCard) 2.dp else 1.dp

    Column(
        horizontalAlignment = Alignment.Start,
        modifier = Modifier.width(posterWidth)
    ) {
        Box(
            modifier = Modifier
                .width(posterWidth)
                .height(posterHeight)
                .clip(cardShape)
                .background(Color(0xFF0E1422))
                .border(width = borderWidth, color = borderColor, shape = cardShape)
        ) {
            TvPosterImage(
                url = item.posterUrl,
                title = item.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            0.0f to Color(0x1805080F),
                            0.55f to Color.Transparent,
                            1.0f to Color(0xAA05080F)
                        )
                    )
            )
            val badgeShape = RoundedCornerShape(6.dp)
            val badgeHeight = 20.dp
            if (item.rating.isNotBlank()) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(3.dp),
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(7.dp)
                        .height(badgeHeight)
                        .clip(badgeShape)
                        .background(Color(0xD4141008))
                        .border(0.6.dp, Color(0x66FBBF24), badgeShape)
                        .padding(horizontal = 6.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Star,
                        contentDescription = null,
                        tint = Color(0xFFFBBF24),
                        modifier = Modifier.size(10.dp)
                    )
                    Text(
                        text = item.rating,
                        color = Color(0xFFFDE68A),
                        fontSize = 10.5.sp,
                        lineHeight = 12.sp,
                        fontFamily = FontFamily.Monospace,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1
                    )
                }
            }
            if (item.remarks.isNotBlank()) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(7.dp)
                        .height(badgeHeight)
                        .clip(badgeShape)
                        .background(Color(0xC2090E1A))
                        .border(0.6.dp, Color(0x28FFFFFF), badgeShape)
                        .padding(horizontal = 6.dp)
                ) {
                    Text(
                        text = item.remarks,
                        color = Color(0xF5FFFFFF),
                        fontSize = 10.5.sp,
                        lineHeight = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }

        Box(
            contentAlignment = Alignment.CenterStart,
            modifier = Modifier
                .fillMaxWidth()
                .height(28.dp)
                .padding(top = 6.dp, start = 2.dp, end = 2.dp)
        ) {
            Text(
                text = item.title,
                color = if (isFocusedCard) Color.White else Color(0xDBFFFFFF),
                fontSize = 13.sp,
                fontWeight = if (isFocusedCard) FontWeight.Bold else FontWeight.SemiBold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun VodSectionHeader(
    title: String,
    accentColor: Color,
    subtitle: String = "",
    modifier: Modifier = Modifier
) {
    val metrics = LocalTvMetrics.current
    val shadow = androidx.compose.ui.graphics.Shadow(
        color = Color(0x99000000),
        offset = Offset(0f, 1.5f),
        blurRadius = 6f
    )
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        modifier = modifier
    ) {
        Box(
            modifier = Modifier
                .width(3.5.dp)
                .height(if (metrics.isCompact) 17.dp else 19.dp)
                .clip(CircleShape)
                .background(accentColor)
        )
        Text(
            text = title,
            color = Color.White,
            fontSize = if (metrics.isCompact) 19.sp else 21.sp,
            fontWeight = FontWeight.ExtraBold,
            letterSpacing = (-0.3).sp,
            style = TextStyle(shadow = shadow),
            maxLines = 1
        )
        if (subtitle.isNotBlank()) {
            Text(
                text = subtitle,
                color = Color(0x99CBD5E1),
                fontSize = if (metrics.isCompact) 12.sp else 12.5.sp,
                fontWeight = FontWeight.Medium,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.padding(top = 2.dp)
            )
        }
    }
}

@Composable
private fun VodHistoryBigPosterCard(
    record: VodWatchRecord,
    isActive: Boolean,
    posterWidth: Dp,
    posterHeight: Dp,
    dockHasFocus: Boolean
) {
    val cardShape = RoundedCornerShape(14.dp)
    val isFocusedCard = isActive && dockHasFocus
    val borderColor = when {
        isFocusedCard -> Color.White
        isActive -> Color(0x66FFFFFF)
        else -> Color(0x26FFFFFF)
    }
    val borderWidth = if (isFocusedCard) 2.dp else 1.dp
    val progress = if (record.durationMs > 0L) {
        (record.positionMs.toFloat() / record.durationMs.toFloat()).coerceIn(0.05f, 1f)
    } else {
        0.18f
    }
    val captionText = when {
        record.durationMs > 0L -> {
            val pct = (progress * 100f).toInt().coerceIn(1, 100)
            "${record.episodeName} · 已看 $pct%"
        }
        record.positionMs > 10_000L -> "${record.episodeName} · ${formatDurationMs(record.positionMs)}"
        else -> record.episodeName
    }

    Box(
        modifier = Modifier
            .width(posterWidth)
            .height(posterHeight)
            .clip(cardShape)
            .background(Color(0xFF0E1422))
            .border(width = borderWidth, color = borderColor, shape = cardShape)
    ) {
        TvPosterImage(
            url = record.posterUrl,
            title = record.title,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        0.0f to Color(0x1805080F),
                        0.45f to Color(0x4405080F),
                        1.0f to Color(0xE605080F)
                    )
                )
        )

        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(10.dp)
                .size(34.dp)
                .clip(CircleShape)
                .background(if (isFocusedCard) Color.White else Color(0xB3080D18))
                .border(1.dp, Color(0x38FFFFFF), CircleShape)
        ) {
            Icon(
                imageVector = Icons.Rounded.PlayArrow,
                contentDescription = null,
                tint = if (isFocusedCard) TvBgDeep else Color.White,
                modifier = Modifier.size(20.dp)
            )
        }

        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .fillMaxWidth()
                .padding(start = 12.dp, end = 12.dp, bottom = 12.dp)
        ) {
            Text(
                text = record.title,
                color = Color.White,
                fontSize = 14.5.sp,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            if (captionText.isNotBlank()) {
                Spacer(Modifier.height(2.dp))
                Text(
                    text = captionText,
                    color = Color(0xCCFFFFFF),
                    fontSize = 11.5.sp,
                    fontWeight = FontWeight.Medium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Spacer(Modifier.height(7.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(3.5.dp)
                    .clip(CircleShape)
                    .background(Color(0x3DFFFFFF))
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxHeight()
                        .fillMaxWidth(progress)
                        .clip(CircleShape)
                        .background(TvAccentBlue)
                )
            }
        }
    }
}

@Composable
private fun VodLumePosterCard(
    item: VodItem,
    badgeText: String,
    subtitleText: String,
    onFocused: () -> Unit,
    onClick: () -> Unit,
    cardFocusRequester: FocusRequester? = null,
    modifier: Modifier = Modifier
) {
    var focused by remember { mutableStateOf(false) }
    Column(modifier = modifier.fillMaxWidth()) {
        TvFocusCard(
            onClick = onClick,
            shape = Shape14,
            containerColor = Color(0xFF0E1320),
            focusedColor = Color(0xFF141C2E),
            focusScale = 1.05f,
            onFocused = onFocused,
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(0.72f)
                .then(if (cardFocusRequester != null) Modifier.focusRequester(cardFocusRequester) else Modifier)
                .onFocusChanged { focused = it.isFocused }
        ) { isFocused ->
            Box(modifier = Modifier.fillMaxSize()) {
                TvPosterImage(
                    url = item.posterUrl,
                    title = item.title,
                    modifier = Modifier.fillMaxSize()
                )
                if (!isFocused) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(Color(0x18080A0F))
                    )
                }
                if (badgeText.isNotBlank()) {
                    Text(
                        text = badgeText,
                        color = Color(0xF5FFFFFF),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(8.dp)
                            .clip(Shape10)
                            .background(Color(0xBD080A0F))
                            .padding(horizontal = 7.dp, vertical = 3.dp)
                    )
                }
            }
        }
        Spacer(Modifier.height(6.dp))
        Text(
            text = item.title,
            color = if (focused) Color.White else Color(0xDCFFFFFF),
            fontSize = 13.5.sp,
            fontWeight = FontWeight.SemiBold,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        Spacer(Modifier.height(2.dp))
        Text(
            text = subtitleText,
            color = if (focused) Color(0xD8FFFFFF) else Color(0x88CBD5E1),
            fontSize = 12.sp,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
private fun VodLumeSearchScreen(
    uiState: OpenTvUiState,
    viewModel: OpenTvViewModel
) {
    val metrics = LocalTvMetrics.current
    val submittedQ = uiState.submittedVodSearch.trim()
    val hasResultsState = submittedQ.isNotEmpty()

    val quickKeywords = remember {
        listOf("流浪地球", "庆余年", "狂飙", "斗罗大陆", "仙逆", "凡人修仙传", "三体", "唐朝诡事录", "封神")
    }

    val allMatches = uiState.vodSearchResults
    val siteCounts = remember(allMatches) {
        allMatches.groupingBy { it.siteName }.eachCount().entries.sortedByDescending { it.value }
    }
    val filteredMatches = remember(allMatches, uiState.vodSearchSiteFilter) {
        if (uiState.vodSearchSiteFilter == "全部") allMatches
        else allMatches.filter { it.siteName == uiState.vodSearchSiteFilter }
    }
    val aggregatedGroups = remember(filteredMatches) {
        OpenTvRepository.aggregateVodItems(filteredMatches)
    }
    val siteLatencyMap = remember(uiState.vodSites) {
        uiState.vodSites.associate { it.id to it.latencyMs }
    }
    val resultsEntryFocus = remember { FocusRequester() }

    LaunchedEffect(submittedQ, uiState.isSearchingVod, filteredMatches.size) {
        if (submittedQ.isNotEmpty() && !uiState.isSearchingVod && filteredMatches.isNotEmpty()) {
            delay(70L)
            runCatching { resultsEntryFocus.requestFocus() }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(TvBgDeep)
            .padding(top = metrics.headerHeight)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(1.dp)
                .background(Color(0x14FFFFFF))
        )

        if (!hasResultsState) {
            // 2A. Discovery State: Lightweight Back Sub-Bar + 35% / 65% Breathing Layout (3-Col Hot Grid!)
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = metrics.horizontalPadding, vertical = 12.dp)
            ) {
                TvBackButton(
                    label = "返回点播",
                    compact = true,
                    onClick = { viewModel.closeVodSearch() }
                )
                Text(
                    text = if (LocalInteractionMode.current.isTouchMode) {
                        "点击输入框呼出键盘搜索，或直接点选下方历史与热门词"
                    } else {
                        "按 OK 呼出电视输入法，或向下直接选择搜索历史与热门词"
                    },
                    color = Color(0x8ACBD5E1),
                    fontSize = 12.5.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Row(
                horizontalArrangement = Arrangement.spacedBy(28.dp),
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(horizontal = metrics.horizontalPadding, vertical = 8.dp)
            ) {
                // Left Column (35%): Real Persisted Recent Searches
                Column(modifier = Modifier.weight(0.35f).fillMaxHeight()) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp)
                    ) {
                        Text(
                            text = "搜索历史",
                            color = Color(0xF0FFFFFF),
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold
                        )
                        if (uiState.recentSearches.isNotEmpty()) {
                            TvFocusCard(
                                onClick = { viewModel.clearSearchHistory() },
                                shape = Shape10,
                                containerColor = Color(0x12FFFFFF),
                                focusedColor = Color.White,
                                focusScale = 1.04f
                            ) { isFocused ->
                                Text(
                                    text = "清空",
                                    color = if (isFocused) TvBgDeep else Color(0xA6FFFFFF),
                                    fontSize = 12.sp,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }
                        }
                    }

                    if (uiState.recentSearches.isEmpty()) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(130.dp)
                                .clip(Shape16)
                                .background(Color(0x0AFFFFFF))
                                .border(1.dp, Color(0x12FFFFFF), Shape16)
                        ) {
                            Text(
                                text = "暂无搜索历史记录",
                                color = Color(0x70FFFFFF),
                                fontSize = 13.sp
                            )
                        }
                    } else {
                        LazyColumn(
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.fillMaxSize()
                        ) {
                            items(uiState.recentSearches.take(8), key = { "rec_$it" }) { kw ->
                                TvFocusCard(
                                    onClick = { viewModel.searchVod(kw) },
                                    shape = Shape12,
                                    containerColor = Color(0x0DFFFFFF),
                                    focusedColor = Color.White,
                                    focusScale = 1.02f,
                                    modifier = Modifier.fillMaxWidth()
                                ) { isFocused ->
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(horizontal = 14.dp, vertical = 12.dp)
                                    ) {
                                        Text(
                                            text = kw,
                                            color = if (isFocused) TvBgDeep else Color(0xEBFFFFFF),
                                            fontSize = 14.sp,
                                            fontWeight = FontWeight.Medium,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis,
                                            modifier = Modifier.weight(1f)
                                        )
                                        Text(
                                            text = if (LocalInteractionMode.current.isTouchMode) "直达 →" else "OK 搜索",
                                            color = if (isFocused) TvBgDeep.copy(alpha = 0.65f) else TvAccentBlue.copy(alpha = 0.85f),
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.Medium
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                // Right Column (65%): 3-Column Hot Keywords Grid + Active Site Real Categories
                Column(
                    verticalArrangement = Arrangement.spacedBy(20.dp),
                    modifier = Modifier.weight(0.65f).fillMaxHeight()
                ) {
                    Column {
                        Text(
                            text = "热门搜索 & 题材",
                            color = Color(0xF0FFFFFF),
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(bottom = 12.dp)
                        )
                        LazyVerticalGrid(
                            columns = GridCells.Fixed(3),
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp),
                            modifier = Modifier.height(178.dp)
                        ) {
                            gridItemsIndexed(quickKeywords, key = { _, kw -> "qkw_$kw" }) { idx, kw ->
                                val rankColor = when (idx) {
                                    0 -> TvAccentAmber
                                    1 -> TvAccentRose
                                    2 -> TvAccentBlue
                                    else -> Color(0xA8FFFFFF)
                                }
                                TvFocusCard(
                                    onClick = { viewModel.searchVod(kw) },
                                    shape = Shape14,
                                    containerColor = if (idx < 3) rankColor.copy(alpha = 0.13f) else Color(0x0DFFFFFF),
                                    focusedColor = Color.White,
                                    focusScale = 1.03f,
                                    modifier = Modifier.fillMaxWidth()
                                ) { isFocused ->
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(horizontal = 13.dp, vertical = 12.dp)
                                    ) {
                                        Box(
                                            contentAlignment = Alignment.Center,
                                            modifier = Modifier
                                                .size(24.dp)
                                                .clip(Shape10)
                                                .background(
                                                    when {
                                                        isFocused -> TvBgDeep.copy(alpha = 0.14f)
                                                        idx < 3 -> rankColor.copy(alpha = 0.28f)
                                                        else -> Color(0x16FFFFFF)
                                                    }
                                                )
                                        ) {
                                            Text(
                                                text = "${idx + 1}",
                                                color = if (isFocused) TvBgDeep else rankColor,
                                                fontSize = 12.sp,
                                                fontWeight = FontWeight.ExtraBold
                                            )
                                        }
                                        Text(
                                            text = kw,
                                            color = if (isFocused) TvBgDeep else Color.White,
                                            fontSize = 13.5.sp,
                                            fontWeight = FontWeight.SemiBold,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    }
                                }
                            }
                        }
                    }

                    if (uiState.vodCategories.isNotEmpty()) {
                        Column {
                            Text(
                                text = "按当前片源分类直达",
                                color = Color(0xA6FFFFFF),
                                fontSize = 13.5.sp,
                                fontWeight = FontWeight.SemiBold,
                                modifier = Modifier.padding(bottom = 10.dp)
                            )
                            LazyRow(
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                items(uiState.vodCategories.take(12), key = { "scat_${it.id}" }) { cat ->
                                    TvFocusCard(
                                        onClick = { viewModel.selectVodCategory(cat.id) },
                                        shape = CircleShape,
                                        containerColor = Color(0x12FFFFFF),
                                        focusedColor = Color.White,
                                        focusScale = 1.04f
                                    ) { isFocused ->
                                        Text(
                                            text = cat.name,
                                            color = if (isFocused) TvBgDeep else Color(0xE6FFFFFF),
                                            fontSize = 13.sp,
                                            fontWeight = FontWeight.Medium,
                                            modifier = Modifier.padding(horizontal = 15.dp, vertical = 8.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } else {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = metrics.horizontalPadding, vertical = 12.dp)
            ) {
                Text(
                    text = if (uiState.isSearchingVod) {
                        "正在聚合检索「$submittedQ」..."
                    } else {
                        "「$submittedQ」聚合 ${aggregatedGroups.size} 部 · ${allMatches.size} 条源"
                    },
                    color = Color.White,
                    fontSize = 13.5.sp,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1
                )

                if (siteCounts.size > 1) {
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.weight(1f)
                    ) {
                        item(key = "vsf_all") {
                            val active = uiState.vodSearchSiteFilter == "全部"
                            TvFocusCard(
                                onClick = { viewModel.selectVodSearchSiteFilter("全部") },
                                shape = CircleShape,
                                containerColor = if (active) Color.White else Color(0x14FFFFFF),
                                focusedColor = Color.White,
                                selected = active,
                                focusScale = 1.04f
                            ) { isFocused ->
                                Text(
                                    text = "全部 (${allMatches.size})",
                                    color = if (isFocused || active) TvBgDeep else Color(0xD8FFFFFF),
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                )
                            }
                        }
                        items(siteCounts, key = { "vsf_${it.key}" }) { (siteName, count) ->
                            val active = uiState.vodSearchSiteFilter == siteName
                            TvFocusCard(
                                onClick = { viewModel.selectVodSearchSiteFilter(siteName) },
                                shape = CircleShape,
                                containerColor = if (active) Color.White else Color(0x14FFFFFF),
                                focusedColor = Color.White,
                                selected = active,
                                focusScale = 1.04f
                            ) { isFocused ->
                                Text(
                                    text = "$siteName ($count)",
                                    color = if (isFocused || active) TvBgDeep else Color(0xD8FFFFFF),
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    maxLines = 1,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                )
                            }
                        }
                    }
                } else {
                    Spacer(Modifier.weight(1f))
                }

                // Single-Node Smart Aggregation Toggle Pill (fewer D-pad hops)
                val aggActive = uiState.vodSearchAggregateMode
                TvFocusCard(
                    onClick = { viewModel.setVodSearchAggregateMode(!aggActive) },
                    shape = CircleShape,
                    containerColor = if (aggActive) Color(0x2838BDF8) else Color(0x14FFFFFF),
                    focusedColor = Color.White,
                    selected = aggActive,
                    focusScale = 1.04f
                ) { isFocused ->
                    Text(
                        text = if (aggActive) "智能聚合：开" else "智能聚合：关 (平铺对比)",
                        color = when {
                            isFocused -> TvBgDeep
                            aggActive -> TvAccentBlue
                            else -> Color(0xE0FFFFFF)
                        },
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1,
                        modifier = Modifier.padding(horizontal = 13.dp, vertical = 6.dp)
                    )
                }
            }

            when {
                uiState.isSearchingVod && allMatches.isEmpty() -> {
                    val activeSiteCount = remember(uiState.vodSites) {
                        uiState.vodSites.count { it.enabled }.coerceAtMost(6)
                    }
                    Box(modifier = Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            CinemaFluidSpinner(size = 42.dp)
                            Spacer(Modifier.height(14.dp))
                            Text(
                                text = "正在并发检索 $activeSiteCount 个片源...",
                                color = Color(0xCCE2E8F0),
                                fontSize = 14.sp
                            )
                        }
                    }
                }

                filteredMatches.isEmpty() -> {
                    Box(modifier = Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = "暂未找到与「$submittedQ」相关的影视",
                                color = Color.White,
                                fontSize = 17.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                            Spacer(Modifier.height(8.dp))
                            Text(
                                text = "试试缩短关键词，或返回搜索发现页切换其他片名",
                                color = TvTextSecondary,
                                fontSize = 13.sp
                            )
                            Spacer(Modifier.height(16.dp))
                            TvActionButton(
                                label = "重新搜索",
                                onClick = { viewModel.clearVodSearch() }
                            )
                        }
                    }
                }

                uiState.vodSearchAggregateMode && aggregatedGroups.size == 1 -> {
                    // Single-Title 12-Col Smart Aggregation Spotlight (Left 3-Col Poster | Right 9-Col Multi-Source Quick-Play Panel)
                    val group = aggregatedGroups.first()
                    val primary = group.primary
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(24.dp),
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth()
                            .padding(
                                start = metrics.horizontalPadding,
                                end = metrics.horizontalPadding,
                                top = 6.dp,
                                bottom = 28.dp
                            )
                    ) {
                        // Left 3 Cols: Crisp 2:3 Poster + Amber Multi-Source Badge (OK opens Full Detail)
                        Column(modifier = Modifier.weight(0.26f)) {
                            TvFocusCard(
                                onClick = { viewModel.openVodItem(primary, group.variants) },
                                shape = Shape14,
                                containerColor = Color(0xFF0E1320),
                                focusedColor = Color(0xFF141C2E),
                                focusScale = 1.035f,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .aspectRatio(0.67f)
                            ) { _ ->
                                Box(modifier = Modifier.fillMaxSize()) {
                                    TvPosterImage(
                                        url = primary.posterUrl,
                                        title = primary.title,
                                        modifier = Modifier.fillMaxSize()
                                    )
                                    Text(
                                        text = "${group.variants.size} 源可选 · 全${group.maxEpisodes}集",
                                        color = Color(0xFFFEF3C7),
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        maxLines = 1,
                                        modifier = Modifier
                                            .align(Alignment.TopEnd)
                                            .padding(8.dp)
                                            .clip(Shape10)
                                            .background(Color(0xD992400E))
                                            .padding(horizontal = 8.dp, vertical = 4.dp)
                                    )
                                }
                            }
                            Spacer(Modifier.height(10.dp))
                            Text(
                                text = primary.title,
                                color = Color.White,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Spacer(Modifier.height(4.dp))
                            val subMeta = listOf(primary.year, primary.area, primary.typeName)
                                .filter { it.isNotBlank() }
                                .joinToString(" · ")
                            if (subMeta.isNotBlank()) {
                                Text(
                                    text = subMeta,
                                    color = Color(0x99CBD5E1),
                                    fontSize = 12.sp,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }

                        // Right 9 Cols: 「多源聚合快览」Panel (1-Click Play on Any Matched MacCMS Site)
                        Column(
                            modifier = Modifier
                                .weight(0.74f)
                                .fillMaxHeight()
                                .clip(Shape16)
                                .background(Color(0x10FFFFFF))
                                .border(1.dp, Color(0x18FFFFFF), Shape16)
                                .padding(18.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween,
                                modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp)
                            ) {
                                Column {
                                    Text(
                                        text = "多源聚合快览",
                                        color = Color.White,
                                        fontSize = 16.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = if (LocalInteractionMode.current.isTouchMode) {
                                            "已合并 ${group.variants.size} 个片源，点击任意线路立即播放"
                                        } else {
                                            "已合并 ${group.variants.size} 个 MacCMS 片源，选择任意线路按 OK 立即播放"
                                        },
                                        color = Color(0x88CBD5E1),
                                        fontSize = 12.sp
                                    )
                                }
                                TvFocusCard(
                                    onClick = { viewModel.openVodItem(primary, group.variants) },
                                    shape = CircleShape,
                                    containerColor = Color(0x18FFFFFF),
                                    focusedColor = Color.White,
                                    focusScale = 1.04f
                                ) { isFocused ->
                                    Text(
                                        text = "完整选集详情",
                                        color = if (isFocused) TvBgDeep else Color.White,
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp)
                                    )
                                }
                            }

                            LazyColumn(
                                verticalArrangement = Arrangement.spacedBy(10.dp),
                                modifier = Modifier.weight(1f).fillMaxWidth()
                            ) {
                                itemsIndexed(group.variants, key = { _, it -> "spot_${it.id}" }) { idx, variant ->
                                    val latency = siteLatencyMap[variant.siteId] ?: 0
                                    TvFocusCard(
                                        onClick = { viewModel.playVodEpisode(variant, 0) },
                                        shape = Shape12,
                                        containerColor = Color(0x10FFFFFF),
                                        focusedColor = Color.White,
                                        focusScale = 1.02f,
                                        modifier = (if (idx == 0) Modifier.focusRequester(resultsEntryFocus) else Modifier).fillMaxWidth()
                                    ) { isFocused ->
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(14.dp),
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .padding(horizontal = 16.dp, vertical = 13.dp)
                                        ) {
                                            Column(modifier = Modifier.weight(1f)) {
                                                Text(
                                                    text = variant.siteName,
                                                    color = if (isFocused) TvBgDeep else Color.White,
                                                    fontSize = 14.5.sp,
                                                    fontWeight = FontWeight.Bold,
                                                    maxLines = 1,
                                                    overflow = TextOverflow.Ellipsis
                                                )
                                                Spacer(Modifier.height(3.dp))
                                                val epMeta = listOf(
                                                    "${variant.episodes.size} 集",
                                                    variant.remarks.ifBlank { null }
                                                ).filterNotNull().joinToString(" · ")
                                                Text(
                                                    text = epMeta,
                                                    color = if (isFocused) TvBgDeep.copy(alpha = 0.68f) else Color(0x99CBD5E1),
                                                    fontSize = 12.sp,
                                                    maxLines = 1,
                                                    overflow = TextOverflow.Ellipsis
                                                )
                                            }
                                            if (latency > 0) {
                                                Text(
                                                    text = "${latency}ms",
                                                    color = if (isFocused) TvBgDeep.copy(alpha = 0.72f) else Color(0xFF4ADE80),
                                                    fontSize = 12.sp,
                                                    fontFamily = FontFamily.Monospace,
                                                    fontWeight = FontWeight.SemiBold
                                                )
                                            }
                                            Text(
                                                text = "OK 播放",
                                                color = if (isFocused) TvAccentBlue else Color(0xCCFFFFFF),
                                                fontSize = 12.5.sp,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                uiState.vodSearchAggregateMode -> {
                    // Mode A: Smart Multi-Source Aggregated Cards (Multi-Title Grid)
                    LazyVerticalGrid(
                        columns = GridCells.Fixed(metrics.vodGridColumns),
                        horizontalArrangement = Arrangement.spacedBy(14.dp),
                        verticalArrangement = Arrangement.spacedBy(22.dp),
                        contentPadding = PaddingValues(start = metrics.horizontalPadding, end = metrics.horizontalPadding, top = 6.dp, bottom = 40.dp),
                        modifier = Modifier.weight(1f).fillMaxWidth()
                    ) {
                        gridItemsIndexed(aggregatedGroups, key = { _, it -> "agg_${it.normalizedKey}" }) { idx, group ->
                            val badge = if (group.variants.size > 1) {
                                "${group.variants.size} 源可选 · ${group.maxEpisodes}集"
                            } else {
                                group.primary.remarks.ifBlank { "${group.maxEpisodes}集" }
                            }
                            val sub = if (group.variants.size > 1) {
                                group.variants.take(3).joinToString(" / ") { it.siteName }
                            } else {
                                "${group.primary.siteName} · ${group.primary.episodes.size}集"
                            }
                            VodLumePosterCard(
                                item = group.primary,
                                badgeText = badge,
                                subtitleText = sub,
                                onFocused = {},
                                onClick = { viewModel.openVodItem(group.primary, group.variants) },
                                cardFocusRequester = if (idx == 0) resultsEntryFocus else null
                            )
                        }
                    }
                }

                uiState.drama.selectedDrama != null -> {
                    DramaDetailOverlay(
                        uiState = uiState,
                        viewModel = viewModel
                    )
                }

                else -> {
                    // Mode B: Flat All Sources Comparison
                    LazyVerticalGrid(
                        columns = GridCells.Fixed(metrics.vodGridColumns),
                        horizontalArrangement = Arrangement.spacedBy(14.dp),
                        verticalArrangement = Arrangement.spacedBy(22.dp),
                        contentPadding = PaddingValues(start = metrics.horizontalPadding, end = metrics.horizontalPadding, top = 6.dp, bottom = 40.dp),
                        modifier = Modifier.weight(1f).fillMaxWidth()
                    ) {
                        gridItemsIndexed(filteredMatches, key = { _, it -> "flat_${it.id}" }) { idx, item ->
                            VodLumePosterCard(
                                item = item,
                                badgeText = item.remarks,
                                subtitleText = "${item.siteName} · ${item.episodes.size}集",
                                onFocused = {},
                                onClick = { viewModel.openVodItem(item) },
                                cardFocusRequester = if (idx == 0) resultsEntryFocus else null
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun VodSourcePickerDrawer(
    sites: List<VodSite>,
    activeSiteId: String,
    onSelectSite: (VodSite) -> Unit,
    onClose: () -> Unit,
    modifier: Modifier = Modifier
) {
    val activeIdx = remember(sites, activeSiteId) {
        sites.indexOfFirst { it.id == activeSiteId }.coerceAtLeast(0)
    }
    val activeFocusRequester = remember { FocusRequester() }
    val listState = rememberLazyListState()

    LaunchedEffect(activeIdx, sites.size) {
        if (sites.isNotEmpty()) {
            listState.scrollToItem(activeIdx)
            delay(50L)
            runCatching { activeFocusRequester.requestFocus() }
        }
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0x99030509))
            .pointerInput(Unit) {
                detectTapGestures { onClose() }
            }
    ) {
        Column(
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .fillMaxHeight()
                .width(360.dp)
                .padding(top = 16.dp, bottom = 16.dp, end = 16.dp)
                .clip(Shape24)
                .background(TvGlassBrush)
                .border(1.dp, TvGlassBorder, Shape24)
                .pointerInput(Unit) { detectTapGestures { } }
                .padding(horizontal = 22.dp, vertical = 22.dp)
        ) {
            Column(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "切换点播片源",
                    color = Color.White,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "共 ${sites.size} 个可用片源 · 按响应速度排序",
                    color = TvTextSecondary,
                    fontSize = 12.sp
                )
            }

            Spacer(Modifier.height(14.dp))

            LazyColumn(
                state = listState,
                verticalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(vertical = 4.dp),
                modifier = Modifier.weight(1f).fillMaxWidth()
            ) {
                itemsIndexed(sites, key = { _, s -> s.id }) { idx, site ->
                    val isActive = site.id == activeSiteId
                    TvFocusCard(
                        onClick = { onSelectSite(site) },
                        shape = Shape14,
                        containerColor = if (isActive) Color(0x2638BDF8) else Color(0x12FFFFFF),
                        focusedColor = Color.White,
                        selected = isActive,
                        focusScale = 1.025f,
                        modifier = if (idx == activeIdx) {
                            Modifier.fillMaxWidth().focusRequester(activeFocusRequester)
                        } else {
                            Modifier.fillMaxWidth()
                        }
                    ) { isFocused ->
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 14.dp, vertical = 11.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                Text(
                                    text = "#${idx + 1}",
                                    color = if (isFocused) TvBgDeep else TvAccentBlue,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = site.name,
                                    color = if (isFocused) TvBgDeep else Color.White,
                                    fontSize = 14.sp,
                                    fontWeight = if (isActive || isFocused) FontWeight.Bold else FontWeight.Medium,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                if (site.latencyMs > 0) {
                                    Text(
                                        text = "${site.latencyMs}ms",
                                        color = if (isFocused) Color(0xFF0369A1) else TvAccentEmerald,
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        modifier = Modifier
                                            .clip(Shape10)
                                            .background(if (isFocused) Color(0x1A0284C7) else Color(0x1E10B981))
                                            .padding(horizontal = 7.dp, vertical = 2.dp)
                                    )
                                }
                                if (isActive) {
                                    Text(
                                        text = "当前",
                                        color = if (isFocused) TvBgDeep else TvAccentBlue,
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun VodDetailOverlay(
    item: VodItem,
    backdropUrl: String = "",
    variants: List<VodItem>,
    variantProbes: Map<String, VodStreamProbeResult> = emptyMap(),
    isProbingQuality: Boolean = false,
    watchRecord: VodWatchRecord?,
    isFavorite: Boolean,
    isSearchingSources: Boolean,
    onToggleFavorite: () -> Unit,
    onSwitchVariant: (VodItem) -> Unit,
    onPlayEpisode: (Int) -> Unit,
    onFallbackSearch: () -> Unit,
    onClose: () -> Unit
) {
    val metrics = LocalTvMetrics.current
    val playBtnFocus = remember { FocusRequester() }
    val resumeEpIdx = (watchRecord?.episodeIdx ?: 0).coerceIn(0, (item.episodes.size - 1).coerceAtLeast(0))
    var reverseOrder by remember(item.id) { mutableStateOf(false) }
    var chunkIdx by remember(item.id) { mutableIntStateOf(resumeEpIdx / EPISODE_CHUNK_SIZE) }

    val indexedEpisodes = remember(item.episodes, reverseOrder) {
        val base = item.episodes.mapIndexed { idx, ep -> idx to ep }
        if (reverseOrder) base.reversed() else base
    }
    val totalChunks = ((indexedEpisodes.size + EPISODE_CHUNK_SIZE - 1) / EPISODE_CHUNK_SIZE).coerceAtLeast(1)
    val safeChunk = chunkIdx.coerceIn(0, totalChunks - 1)
    val visibleEpisodes = remember(indexedEpisodes, safeChunk) {
        val start = safeChunk * EPISODE_CHUNK_SIZE
        val end = (start + EPISODE_CHUNK_SIZE).coerceAtMost(indexedEpisodes.size)
        if (start < end) indexedEpisodes.subList(start, end) else emptyList()
    }

    LaunchedEffect(item.id, item.episodes.isNotEmpty()) {
        delay(70L)
        runCatching { playBtnFocus.requestFocus() }
    }

    val titleShadow = androidx.compose.ui.graphics.Shadow(
        color = Color(0xD8000000),
        offset = Offset(0f, 3f),
        blurRadius = 14f
    )

    val hasWidescreenBackdrop = backdropUrl.isNotBlank()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(TvBgDeep)
    ) {
        if (hasWidescreenBackdrop) {
            // Vivid Full-Bleed 16:9 Cinema Hero Still (TMDB / Douban 1600x900)
            TvPosterImage(
                url = backdropUrl,
                title = item.title,
                maxDim = 1440,
                contentScale = ContentScale.Crop,
                showFallbackText = false,
                modifier = Modifier
                    .fillMaxSize()
                    .graphicsLayer {
                        alpha = 0.88f
                    }
            )
            // Subtle top vignette so the floating Back button stays crisp
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(110.dp)
                    .align(Alignment.TopCenter)
                    .background(
                        Brush.verticalGradient(
                            0.0f to Color(0xAA04070E),
                            1.0f to Color.Transparent
                        )
                    )
            )
            // Left-side editorial fade (leaves right 60% of the widescreen still bright & unobstructed)
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.horizontalGradient(
                            0.0f to Color(0xE604070E),
                            0.38f to Color(0x9904070E),
                            0.68f to Color(0x2804070E),
                            1.0f to Color(0x1404070E)
                        )
                    )
            )
            // Bottom cinema floor gradient grounding the title, CTA, sources & episodes cleanly
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            0.0f to Color.Transparent,
                            0.32f to Color(0x2404070E),
                            0.60f to Color(0xCC04070E),
                            0.82f to Color(0xF204070E),
                            1.0f to Color(0xFA04070E)
                        )
                    )
            )
        } else {
            // No 16:9 widescreen still available: use subtle dark ambient glow instead of stretching a vertical poster
            VodAmbientCinemaBackdrop(
                posterUrl = item.posterUrl,
                title = item.title
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.horizontalGradient(
                            0.0f to Color(0xF2060912),
                            0.52f to Color(0xC4060912),
                            1.0f to Color(0x70060912)
                        )
                    )
            )
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = metrics.horizontalPadding, vertical = 20.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 10.dp)
            ) {
                TvBackButton(
                    label = "返回",
                    compact = true,
                    onClick = onClose
                )
                if (item.rating.isNotBlank()) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(5.dp),
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(Color(0x99060A14))
                            .border(1.dp, Color(0x66FBBF24), CircleShape)
                            .padding(horizontal = 12.dp, vertical = 5.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Star,
                            contentDescription = null,
                            tint = Color(0xFFFBBF24),
                            modifier = Modifier.size(14.dp)
                        )
                        Text(
                            text = "${item.rating} 分",
                            color = Color(0xFFFDE68A),
                            fontSize = 12.5.sp,
                            fontFamily = FontFamily.Monospace,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            val isSingleMovie = item.episodes.size <= 1
            val posterW = when {
                isSingleMovie && metrics.isCompact -> 150.dp
                isSingleMovie -> 176.dp
                metrics.isCompact -> 108.dp
                else -> 126.dp
            }
            val posterH = when {
                isSingleMovie && metrics.isCompact -> 222.dp
                isSingleMovie -> 262.dp
                metrics.isCompact -> 160.dp
                else -> 186.dp
            }

            // Open cinema breathing space at top when showcasing a 16:9 widescreen backdrop
            if (hasWidescreenBackdrop || isSingleMovie) {
                Spacer(
                    Modifier.weight(
                        when {
                            hasWidescreenBackdrop && isSingleMovie -> 1.0f
                            hasWidescreenBackdrop -> 0.42f
                            else -> 0.45f
                        }
                    )
                )
            }

            Row(
                verticalAlignment = Alignment.Bottom,
                horizontalArrangement = Arrangement.spacedBy(if (metrics.isCompact) 22.dp else 28.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                // Only show the crisp vertical poster card when there is NO 16:9 widescreen still
                if (!hasWidescreenBackdrop && item.posterUrl.isNotBlank()) {
                    Box(
                        modifier = Modifier
                            .width(posterW)
                            .height(posterH)
                            .shadow(26.dp, RoundedCornerShape(18.dp))
                            .clip(RoundedCornerShape(18.dp))
                            .border(1.2.dp, Color(0x40FFFFFF), RoundedCornerShape(18.dp))
                    ) {
                        TvPosterImage(
                            url = item.posterUrl,
                            title = item.title,
                            maxDim = 720,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                }

                Column(
                    modifier = if (hasWidescreenBackdrop) {
                        Modifier.fillMaxWidth(if (isSingleMovie) 0.72f else 0.84f)
                    } else {
                        Modifier.weight(1f)
                    }
                ) {
                    Column(modifier = Modifier.fillMaxWidth()) {
                        Text(
                            text = item.title,
                            color = Color.White,
                            fontSize = when {
                                isSingleMovie && metrics.isCompact -> 34.sp
                                isSingleMovie -> 42.sp
                                metrics.isCompact -> 28.sp
                                else -> 34.sp
                            },
                            fontWeight = FontWeight.ExtraBold,
                            letterSpacing = (-0.8).sp,
                            style = TextStyle(shadow = titleShadow),
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )

                        Spacer(Modifier.height(8.dp))

                        // Gold Douban Rating Pill + Single Clean Dot-Separated Meta Line
                        val filteredTags = listOf(item.year, item.area, item.typeName, item.duration, item.remarks)
                            .map { it.trim() }
                            .filter { it.isNotEmpty() && it !in setOf("正片", "热播电影", "热播剧集") }
                            .distinct()
                        val metaLine = filteredTags.joinToString(" · ")
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            if (item.rating.isNotBlank()) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                                    modifier = Modifier
                                        .clip(CircleShape)
                                        .background(Color(0x2BF59E0B))
                                        .border(1.dp, Color(0x66FBBF24), CircleShape)
                                        .padding(horizontal = 9.dp, vertical = 3.5.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Star,
                                        contentDescription = null,
                                        tint = Color(0xFFFBBF24),
                                        modifier = Modifier.size(12.5.dp)
                                    )
                                    Text(
                                        text = item.rating,
                                        color = Color(0xFFFDE68A),
                                        fontSize = 12.sp,
                                        fontFamily = FontFamily.Monospace,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                            if (metaLine.isNotEmpty()) {
                                Text(
                                    text = metaLine,
                                    color = Color(0xCCFFFFFF),
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Medium,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }

                        val creditsText = remember(item.director, item.actors) {
                            buildList {
                                if (item.director.isNotBlank()) add("导演 ${item.director}")
                                if (item.actors.isNotBlank()) add("主演 ${item.actors}")
                            }.joinToString(" · ")
                        }
                        if (creditsText.isNotEmpty()) {
                            Spacer(Modifier.height(8.dp))
                            Text(
                                text = creditsText,
                                color = Color(0xCCE2E8F0),
                                fontSize = 12.5.sp,
                                lineHeight = 18.sp,
                                maxLines = if (isSingleMovie) 2 else 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }

                        val cleanSummary = remember(item.summary) {
                            item.summary
                                .replace(Regex("<[^>]+>"), " ")
                                .replace("&nbsp;", " ", ignoreCase = true)
                                .replace("&ldquo;", "“", ignoreCase = true)
                                .replace("&rdquo;", "”", ignoreCase = true)
                                .replace("&lsquo;", "‘", ignoreCase = true)
                                .replace("&rsquo;", "’", ignoreCase = true)
                                .replace("&quot;", "\"", ignoreCase = true)
                                .replace("&amp;", "&", ignoreCase = true)
                                .replace(Regex("[\\s\\u3000]+"), " ")
                                .trim()
                        }
                        if (cleanSummary.isNotEmpty()) {
                            Spacer(Modifier.height(8.dp))
                            Text(
                                text = cleanSummary,
                                color = Color(0xB8CBD5E1),
                                fontSize = if (isSingleMovie) 13.sp else 12.5.sp,
                                lineHeight = if (isSingleMovie) 19.5.sp else 18.sp,
                                maxLines = if (isSingleMovie) 4 else 2,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }

                    Spacer(Modifier.height(14.dp))

                    // Mainstream TV Hero CTA Row (right below synopsis, aligned cleanly with poster bottom)
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        val hasPlayable = item.episodes.isNotEmpty()
                        val primaryLabel = when {
                            hasPlayable && watchRecord != null -> {
                                val posText = if (watchRecord.positionMs > 10_000L) " · ${formatDurationMs(watchRecord.positionMs)}" else ""
                                "继续播放 ${watchRecord.episodeName}$posText"
                            }
                            hasPlayable -> "立即播放"
                            isSearchingSources -> "正在匹配片源..."
                            else -> "全网搜片"
                        }
                        val primaryIcon = when {
                            hasPlayable -> Icons.Rounded.PlayArrow
                            isSearchingSources -> Icons.Rounded.Refresh
                            else -> Icons.Rounded.Search
                        }
                        LiveHeroActionPill(
                            label = primaryLabel,
                            icon = primaryIcon,
                            primary = true,
                            isLoading = !hasPlayable && isSearchingSources,
                            onClick = {
                                if (hasPlayable) {
                                    onPlayEpisode(resumeEpIdx)
                                } else if (!isSearchingSources) {
                                    onFallbackSearch()
                                }
                            },
                            modifier = Modifier.focusRequester(playBtnFocus)
                        )
                        LiveHeroActionPill(
                            label = if (isFavorite) "已收藏" else "收藏",
                            icon = if (isFavorite) Icons.Rounded.Favorite else Icons.Rounded.FavoriteBorder,
                            isFavorite = isFavorite,
                            onClick = onToggleFavorite
                        )
                        if (item.episodes.size > 1) {
                            LiveHeroActionPill(
                                label = if (reverseOrder) "倒序排列" else "正序排列",
                                icon = Icons.Rounded.SwapHoriz,
                                onClick = {
                                    reverseOrder = !reverseOrder
                                    chunkIdx = 0
                                }
                            )
                        }
                    }
                }
            }

            // Multi-Source Route Switcher with objective probed quality metrics
            val playableVariants = variants.filter { it.episodes.isNotEmpty() }
            if (playableVariants.size > 1 || (playableVariants.size == 1 && (variantProbes.isNotEmpty() || isProbingQuality))) {
                Spacer(Modifier.height(if (isSingleMovie) 24.dp else 14.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = if (playableVariants.size > 1) "切换片源" else "片源画质",
                        color = Color(0x9EFFFFFF),
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    if (isProbingQuality) {
                        Text(
                            text = "测速中...",
                            color = TvAccentEmerald,
                            fontSize = 11.5.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
                Spacer(Modifier.height(8.dp))
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    items(playableVariants, key = { "var_${it.id}" }) { variant ->
                        val active = variant.id == item.id
                        val probe = variantProbes[variant.siteId]
                        val metricsSummary = when {
                            probe == null && isProbingQuality -> "测速中..."
                            probe == null -> variant.remarks.ifBlank { "待探测" }
                            !probe.playable -> if (probe.latencyMs > 0) "不可用 · ${probe.latencyMs}ms" else "不可用"
                            else -> listOfNotNull(
                                probe.clarityLabel.takeIf { it.isNotBlank() },
                                probe.latencyMs.takeIf { it > 0 }?.let { "${it}ms" }
                            ).joinToString(" · ").ifBlank { "可播放" }
                        }
                        TvFocusCard(
                            onClick = { onSwitchVariant(variant) },
                            shape = Shape14,
                            containerColor = when {
                                active -> Color.White
                                probe != null && !probe.playable -> Color(0x0DFFFFFF)
                                else -> Color(0x16FFFFFF)
                            },
                            focusedColor = Color.White,
                            selected = active,
                            focusScale = 1.04f
                        ) { isFocused ->
                            val darkText = isFocused || active
                            val titleText = if (variant.episodes.size > 1) {
                                "${variant.siteName} · ${variant.episodes.size}集"
                            } else {
                                variant.siteName
                            }
                            Column(
                                verticalArrangement = Arrangement.spacedBy(3.dp),
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                            ) {
                                Text(
                                    text = titleText,
                                    color = if (darkText) TvBgDeep else Color(0xF0FFFFFF),
                                    fontSize = 12.5.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    maxLines = 1
                                )
                                Text(
                                    text = metricsSummary,
                                    color = when {
                                        darkText -> Color(0xFF334155)
                                        probe != null && !probe.playable -> Color(0x88F87171)
                                        probe?.isFakeHd == true -> TvAccentAmber
                                        probe?.qualityTier in setOf("4K", "2K", "1080P", "加密高清") -> TvAccentEmerald
                                        else -> Color(0xB8FFFFFF)
                                    },
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Medium,
                                    maxLines = 1
                                )
                            }
                        }
                    }
                }
            }

            if (item.episodes.size > 1) {
                Spacer(Modifier.height(14.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 8.dp)
                ) {
                    Text(
                        text = "选集 · 共 ${item.episodes.size} 集",
                        color = Color.White,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold
                    )
                    if (totalChunks > 1) {
                        LazyRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            items(totalChunks, key = { "detail_chunk_$it" }) { cIdx ->
                                val startNum = cIdx * EPISODE_CHUNK_SIZE + 1
                                val endNum = ((cIdx + 1) * EPISODE_CHUNK_SIZE).coerceAtMost(indexedEpisodes.size)
                                val active = cIdx == safeChunk
                                TvFocusCard(
                                    onClick = { chunkIdx = cIdx },
                                    shape = Shape10,
                                    containerColor = if (active) Color.White else Color(0x14FFFFFF),
                                    focusedColor = Color.White,
                                    selected = active,
                                    focusScale = 1.045f
                                ) { isFocused ->
                                    Text(
                                        text = "$startNum-$endNum",
                                        color = if (isFocused || active) TvBgDeep else Color(0xE0FFFFFF),
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                    )
                                }
                            }
                        }
                    }
                }

                LazyVerticalGrid(
                    columns = GridCells.Fixed(metrics.episodeGridColumns + 1),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    contentPadding = PaddingValues(top = 4.dp, bottom = 8.dp),
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                ) {
                    gridItems(visibleEpisodes, key = { "${it.first}_${it.second.name}" }) { (origIdx, ep) ->
                        val isLastWatched = watchRecord != null && watchRecord.episodeIdx == origIdx
                        TvFocusCard(
                            onClick = { onPlayEpisode(origIdx) },
                            shape = Shape12,
                            containerColor = if (isLastWatched) Color(0x2838BDF8) else Color(0x12FFFFFF),
                            focusedColor = Color.White,
                            selected = isLastWatched,
                            focusScale = 1.045f
                        ) { isFocused ->
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 10.dp, vertical = 11.dp)
                            ) {
                                if (isLastWatched) {
                                    Box(
                                        modifier = Modifier
                                            .size(6.dp)
                                            .clip(CircleShape)
                                            .background(if (isFocused) TvBgDeep else TvAccentBlue)
                                    )
                                    Spacer(Modifier.width(6.dp))
                                }
                                Text(
                                    text = ep.name,
                                    color = if (isFocused) TvBgDeep else if (isLastWatched) Color.White else Color(0xE6FFFFFF),
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }
                }
            } else if (isSingleMovie) {
                Spacer(Modifier.weight(0.55f))
            }
        }
    }
}

@Composable
private fun FullscreenVodPlayer(
    uiState: OpenTvUiState,
    playerState: PlayerUiState,
    viewModel: OpenTvViewModel,
    onEnterPip: () -> Unit = {}
) {
    val item = uiState.selectedVodItem
    val ep = item?.episodes?.getOrNull(uiState.activeVodEpisodeIdx)
    val panelOpen = uiState.activeVodPanel != VodPlayerPanel.NONE
    val interactionMode = LocalInteractionMode.current
    var isScreenLocked by remember { mutableStateOf(false) }

    val playPauseFocus = remember { FocusRequester() }
    val seekBarFocus = remember { FocusRequester() }
    val errorRetryFocus = remember { FocusRequester() }
    var showAdDisclaimer by remember(item?.id, uiState.activeVodEpisodeIdx) { mutableStateOf(true) }

    LaunchedEffect(item?.id, uiState.activeVodEpisodeIdx) {
        showAdDisclaimer = true
        delay(10_000L)
        showAdDisclaimer = false
    }

    LaunchedEffect(uiState.showOsd, uiState.isVodToolbarFocused, uiState.activeVodPanel, playerState.errorMessage) {
        if (playerState.errorMessage != null) {
            isScreenLocked = false
            withFrameNanos { }
            if (interactionMode.isTvRemoteUi) {
                runCatching { errorRetryFocus.requestFocus() }
            }
        } else if (uiState.showOsd && uiState.isVodToolbarFocused && !panelOpen && interactionMode.isTvRemoteUi) {
            withFrameNanos { }
            runCatching { playPauseFocus.requestFocus() }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Transparent)
    ) {
        PlayerTouchGestureLayer(
            enabled = interactionMode.isTouchMode && !panelOpen && playerState.errorMessage == null,
            isLocked = isScreenLocked,
            onToggleLock = {
                isScreenLocked = !isScreenLocked
                if (isScreenLocked) {
                    viewModel.hideOsd()
                } else {
                    viewModel.revealOsd(6000L)
                }
            },
            showLockButton = uiState.showOsd && !panelOpen,
            enableSeek = true,
            enableVerticalGestures = true,
            enableSpeedBoost = true,
            currentPositionMsProvider = { viewModel.playerController.progressState.value.currentPositionMs },
            durationMsProvider = { viewModel.playerController.progressState.value.durationMs },
            onSingleTap = {
                if (uiState.showOsd) viewModel.hideOsd() else viewModel.revealOsd(6500L)
            },
            onDoubleTapCenter = {
                viewModel.toggleVodPlayPauseWithFeedback()
            },
            onDoubleTapSeek = { deltaMs ->
                viewModel.playerController.seekBy(deltaMs)
            },
            onSeekCommit = { targetMs ->
                viewModel.playerController.seekTo(targetMs)
            },
            onSpeedBoostChanged = { active ->
                viewModel.playerController.setPlaybackRate(
                    if (active) 2.0f else uiState.settings.playbackRate
                )
            }
        )

        // Tablet Touch Top Bar (Back, Title, Favorite, PiP, Clock)
        TvFadeOverlay(
            visible = interactionMode.isTouchMode &&
                !isScreenLocked &&
                uiState.showOsd &&
                !panelOpen &&
                playerState.errorMessage == null,
            modifier = Modifier
                .align(Alignment.TopCenter)
                .zIndex(22f)
        ) {
            val detailKey = item?.let { OpenTvRepository.normalizeVodTitle(it.title) }.orEmpty()
            val isVodFav = item != null && uiState.vodFavorites.any {
                it.itemId == item.id ||
                    (detailKey.isNotEmpty() && OpenTvRepository.normalizeVodTitle(it.title) == detailKey)
            }
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.verticalGradient(
                            0.0f to Color(0xD804070E),
                            0.72f to Color(0x6604070E),
                            1.0f to Color.Transparent
                        )
                    )
                    .padding(start = 24.dp, end = 24.dp, top = 18.dp, bottom = 26.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    TvBackButton(
                        label = "返回",
                        onClick = { viewModel.exitFullscreenPlayer() }
                    )
                    Text(
                        text = "${item?.title.orEmpty()}  ${ep?.name.orEmpty()}".trim(),
                        color = Color.White,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                Spacer(Modifier.width(12.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    if (item != null) {
                        TvToolbarPillButton(
                            label = if (isVodFav) "已收藏" else "收藏",
                            accent = if (isVodFav) TvAccentAmber else null,
                            onClick = {
                                viewModel.toggleVodFavorite(item)
                                viewModel.revealOsd(6500L)
                            }
                        )
                    }
                    if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                        TvToolbarPillButton(
                            label = "小窗",
                            onClick = onEnterPip
                        )
                    }
                    LiveCornerClock()
                }
            }
        }

        RichVodSubtitleOverlay(
            progressStateFlow = viewModel.playerController.progressState,
            embeddedCuesFlow = viewModel.playerController.subtitleCues,
            externalCues = uiState.externalSubtitleCues,
            subtitleOffsetMs = uiState.subtitleOffsetMs,
            style = uiState.settings.subtitleStyle,
            osdVisible = uiState.showOsd && !panelOpen && playerState.errorMessage == null,
            modifier = Modifier.fillMaxSize()
        )

        CinemaBufferingOverlay(
            visible = playerState.isBuffering && playerState.errorMessage == null,
            title = item?.title ?: "影视点播",
            subtitle = ep?.name ?: "",
            isLive = false
        )

        VodCenterFeedbackOverlay(
            quickFeedback = uiState.vodQuickFeedback,
            isPaused = !playerState.isPlaying && !playerState.isBuffering && playerState.errorMessage == null && !panelOpen,
            progressStateFlow = viewModel.playerController.progressState,
            showScrubFeedback = !uiState.isVodToolbarFocused && !panelOpen && playerState.errorMessage == null,
            modifier = Modifier.align(Alignment.Center)
        )

        TvFadeOverlay(
            visible = showAdDisclaimer && !panelOpen && playerState.errorMessage == null,
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(
                    top = if (interactionMode.isTouchMode && uiState.showOsd && !isScreenLocked) 78.dp else 34.dp,
                    start = 36.dp,
                    end = 36.dp
                )
                .zIndex(18f)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(14.dp),
                modifier = Modifier
                    .widthIn(max = 820.dp)
                    .shadow(18.dp, RoundedCornerShape(18.dp))
                    .clip(RoundedCornerShape(18.dp))
                    .background(
                        Brush.horizontalGradient(
                            colors = listOf(Color(0xF02A1A06), Color(0xF0171108), Color(0xF02A1A06))
                        )
                    )
                    .border(1.5.dp, Color(0xD9F59E0B), RoundedCornerShape(18.dp))
                    .padding(horizontal = 20.dp, vertical = 13.dp)
            ) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(Color(0x33F59E0B))
                        .border(1.dp, Color(0x88FBBF24), CircleShape)
                ) {
                    TvShieldLockIcon(
                        tint = Color(0xFFFBBF24),
                        modifier = Modifier.size(21.dp)
                    )
                }
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = "观影安全提示",
                        color = Color(0xFF1A1002),
                        fontSize = 13.5.sp,
                        fontWeight = FontWeight.ExtraBold,
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(Color(0xFFFBBF24))
                            .padding(horizontal = 10.dp, vertical = 3.dp)
                    )
                    Text(
                        text = "片中内嵌字幕或弹窗广告均来自第三方片源，切勿轻信博彩、充值或扫码信息",
                        color = Color.White,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.SemiBold,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }

        if (playerState.errorMessage != null) {
            StructuredPlayerErrorOverlay(
                title = "${item?.title ?: "当前剧集"} 加载失败",
                errorInfo = playerState.playerError,
                fallbackMessage = playerState.errorMessage.orEmpty(),
                canSwitchRoute = uiState.selectedVodVariants.size > 1,
                retryFocus = errorRetryFocus,
                onRetry = {
                    if (item != null) viewModel.playVodEpisode(item, uiState.activeVodEpisodeIdx)
                },
                onSwitchRoute = { viewModel.triggerFastRouteRace() },
                onForceSoftware = { viewModel.forceSoftwareDecode() },
                onOpenSources = { viewModel.openVodPanel(VodPlayerPanel.SOURCES) },
                secondaryButtonLabel = "选择片源"
            )
        }

        TvFadeOverlay(
            visible = !isScreenLocked && uiState.showOsd && !panelOpen && playerState.errorMessage == null,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .zIndex(22f)
        ) {
            val episodeCount = item?.episodes?.size ?: 0
            val hasNextEp = item != null && uiState.activeVodEpisodeIdx + 1 < episodeCount
            val cinemaTextShadow = androidx.compose.ui.graphics.Shadow(
                color = Color(0xCC000000),
                offset = Offset(0f, 1.5f),
                blurRadius = 8f
            )
            val shortAspectLabel = uiState.settings.vodAspectMode.shortLabel
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.verticalGradient(
                            0.0f to Color.Transparent,
                            0.24f to Color(0x6604070E),
                            0.68f to Color(0xC204070E),
                            1.0f to Color(0xEB04070E)
                        )
                    )
                    .padding(start = 40.dp, end = 40.dp, top = 40.dp, bottom = 24.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(
                            text = "${item?.title.orEmpty()}  ${ep?.name.orEmpty()}",
                            color = Color.White,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            style = TextStyle(shadow = cinemaTextShadow),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        if (!item?.siteName.isNullOrBlank()) {
                            Text(
                                text = item?.siteName?.take(6).orEmpty(),
                                color = Color(0xE0FFFFFF),
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Medium,
                                modifier = Modifier
                                    .clip(CircleShape)
                                    .background(Color(0x22FFFFFF))
                                    .padding(horizontal = 9.dp, vertical = 2.dp)
                            )
                        }
                        if (playerState.hdrFormatLabel.isNotEmpty()) {
                            Text(
                                text = playerState.hdrFormatLabel,
                                color = TvAccentAmber,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier
                                    .clip(CircleShape)
                                    .background(Color(0x2CFBBF24))
                                    .padding(horizontal = 9.dp, vertical = 2.dp)
                            )
                        }
                        if (uiState.activeExternalSubtitle != null) {
                            Text(
                                text = "字幕 ${uiState.activeExternalSubtitle.ext.uppercase()}",
                                color = TvAccentBlue,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold,
                                modifier = Modifier
                                    .clip(CircleShape)
                                    .background(Color(0x2E38BDF8))
                                    .padding(horizontal = 9.dp, vertical = 2.dp)
                            )
                        }
                    }
                    Spacer(Modifier.width(14.dp))
                    VodPlayerTimeReadout(
                        progressStateFlow = viewModel.playerController.progressState,
                        shadow = cinemaTextShadow
                    )
                }

                Spacer(Modifier.height(6.dp))

                TvImmersiveSeekBar(
                    progressStateFlow = viewModel.playerController.progressState,
                    onSeekTo = { targetMs ->
                        viewModel.playerController.seekTo(targetMs)
                        viewModel.revealOsd(7000L)
                    },
                    onScrubBy = { deltaMs ->
                        viewModel.playerController.scrubBy(deltaMs)
                        viewModel.revealOsd(7500L)
                    },
                    onScrubbing = { viewModel.revealOsd(7500L) },
                    onCenterClick = {
                        if (viewModel.playerController.commitPendingScrub()) {
                            viewModel.revealOsd(6500L)
                        } else {
                            viewModel.toggleVodPlayPauseWithFeedback()
                        }
                    },
                    onMoveUp = { viewModel.hideOsd() },
                    onMoveDown = { runCatching { playPauseFocus.requestFocus() } },
                    formatTime = ::formatDurationMs,
                    modifier = Modifier
                        .fillMaxWidth()
                        .focusRequester(seekBarFocus)
                )

                Spacer(Modifier.height(10.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        VodTransportIconButton(
                            icon = if (playerState.isPlaying) Icons.Rounded.Pause else Icons.Rounded.PlayArrow,
                            contentDescription = if (playerState.isPlaying) "暂停" else "播放",
                            hitSize = 46.dp,
                            iconSize = 36.dp,
                            onClick = { viewModel.toggleVodPlayPauseWithFeedback() },
                            modifier = Modifier
                                .focusRequester(playPauseFocus)
                                .focusProperties { up = seekBarFocus }
                        )
                        if (hasNextEp) {
                            val nextTargetItem = item!!
                            VodTransportIconButton(
                                icon = Icons.Rounded.SkipNext,
                                contentDescription = "下一集",
                                hitSize = 42.dp,
                                iconSize = 30.dp,
                                onClick = {
                                    viewModel.playVodEpisode(nextTargetItem, uiState.activeVodEpisodeIdx + 1)
                                    viewModel.revealOsd(6500L)
                                },
                                modifier = Modifier.focusProperties { up = seekBarFocus }
                            )
                        }
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        if (episodeCount > 1) {
                            TvToolbarPillButton(
                                label = "选集",
                                icon = Icons.Rounded.VideoLibrary,
                                onClick = { viewModel.openVodPanel(VodPlayerPanel.EPISODES) },
                                modifier = Modifier.focusProperties { up = seekBarFocus }
                            )
                        }
                        TvToolbarPillButton(
                            label = "换源",
                            icon = Icons.Rounded.SwapHoriz,
                            accent = TvAccentEmerald,
                            onClick = { viewModel.openVodPanel(VodPlayerPanel.SOURCES) },
                            modifier = Modifier.focusProperties { up = seekBarFocus }
                        )
                        TvToolbarPillButton(
                            label = "${uiState.settings.playbackRate}x",
                            icon = Icons.Rounded.Speed,
                            onClick = {
                                viewModel.cyclePlaybackRate()
                                viewModel.revealOsd(6500L)
                            },
                            modifier = Modifier.focusProperties { up = seekBarFocus }
                        )
                        TvToolbarPillButton(
                            label = playerState.qualityBadge,
                            icon = Icons.Rounded.HighQuality,
                            onClick = { viewModel.openVodPanel(VodPlayerPanel.QUALITY) },
                            modifier = Modifier.focusProperties { up = seekBarFocus }
                        )
                        TvToolbarPillButton(
                            label = uiState.settings.videoEnhanceMode.shortLabel,
                            accent = if (uiState.settings.videoEnhanceMode != com.opentv.app.model.VideoEnhanceMode.OFF) TvAccentBlue else null,
                            onClick = {
                                viewModel.cycleVideoEnhanceMode()
                                viewModel.revealOsd(6500L)
                            },
                            modifier = Modifier.focusProperties { up = seekBarFocus }
                        )
                        TvToolbarPillButton(
                            label = shortAspectLabel,
                            icon = Icons.Rounded.AspectRatio,
                            onClick = {
                                viewModel.cycleVodAspectMode()
                                viewModel.revealOsd(6500L)
                            },
                            modifier = Modifier.focusProperties { up = seekBarFocus }
                        )
                        TvToolbarPillButton(
                            label = "音轨",
                            icon = Icons.Rounded.GraphicEq,
                            onClick = { viewModel.openVodPanel(VodPlayerPanel.AUDIO) },
                            modifier = Modifier.focusProperties { up = seekBarFocus }
                        )
                        TvToolbarPillButton(
                            label = "字幕",
                            icon = Icons.Rounded.Subtitles,
                            onClick = { viewModel.openVodPanel(VodPlayerPanel.SUBTITLE_SEARCH) },
                            modifier = Modifier.focusProperties { up = seekBarFocus }
                        )
                    }
                }
            }
        }

        if (panelOpen) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0x5504070E))
                    .zIndex(34f)
                    .pointerInput(Unit) {
                        detectTapGestures { viewModel.closeVodPanel() }
                    }
            )
        }

        TvSlideDrawerContainer(
            visible = uiState.activeVodPanel == VodPlayerPanel.EPISODES && item != null,
            fromRight = true,
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .zIndex(35f)
        ) {
            if (item != null) {
                VodEpisodeDrawer(
                    item = item,
                    activeEpisodeIdx = uiState.activeVodEpisodeIdx,
                    onSelectEpisode = { idx -> viewModel.playVodEpisode(item, idx) },
                    onClose = { viewModel.closeVodPanel() }
                )
            }
        }

        TvSlideDrawerContainer(
            visible = uiState.activeVodPanel == VodPlayerPanel.SOURCES && item != null,
            fromRight = true,
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .zIndex(35f)
        ) {
            if (item != null) {
                VodSourceDrawer(
                    uiState = uiState,
                    currentItem = item,
                    viewModel = viewModel
                )
            }
        }

        TvSlideDrawerContainer(
            visible = uiState.activeVodPanel == VodPlayerPanel.QUALITY,
            fromRight = true,
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .zIndex(35f)
        ) {
            VodQualityDrawer(
                uiState = uiState,
                playerState = playerState,
                viewModel = viewModel
            )
        }

        TvSlideDrawerContainer(
            visible = uiState.activeVodPanel == VodPlayerPanel.AUDIO,
            fromRight = true,
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .zIndex(35f)
        ) {
            VodAudioTrackDrawer(
                audioTracks = playerState.availableAudioTracks,
                selectedIndex = playerState.selectedAudioTrackIndex,
                onSelectTrack = { idx -> viewModel.selectAudioTrack(idx) },
                onClose = { viewModel.closeVodPanel() }
            )
        }

        TvSlideDrawerContainer(
            visible = uiState.activeVodPanel == VodPlayerPanel.SUBTITLE_SEARCH,
            fromRight = true,
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .zIndex(35f)
        ) {
            VodSubtitleSearchDrawer(
                uiState = uiState,
                playerState = playerState,
                viewModel = viewModel
            )
        }

        TvSlideDrawerContainer(
            visible = uiState.activeVodPanel == VodPlayerPanel.SUBTITLE_STYLE,
            fromRight = true,
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .zIndex(35f)
        ) {
            VodSubtitleStyleDrawer(
                uiState = uiState,
                viewModel = viewModel
            )
        }
    }
}

@Composable
private fun VodTransportIconButton(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    contentDescription: String,
    hitSize: Dp,
    iconSize: Dp,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    var focused by remember { mutableStateOf(false) }
    val focusScale by animateFloatAsState(
        targetValue = if (focused) 1.24f else 1f,
        label = "vodTransportFocusScale"
    )

    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .size(hitSize)
            .graphicsLayer {
                scaleX = focusScale
                scaleY = focusScale
            }
            .drawBehind {
                if (focused) {
                    val glowRadius = size.minDimension * 0.85f
                    drawCircle(
                        brush = Brush.radialGradient(
                            colors = listOf(Color(0x5538BDF8), Color.Transparent),
                            radius = glowRadius
                        ),
                        radius = glowRadius
                    )
                }
            }
            .onFocusChanged { focused = it.isFocused }
            .clickable(
                interactionSource = remember { androidx.compose.foundation.interaction.MutableInteractionSource() },
                indication = null,
                onClick = onClick
            )
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = Color(0x55000000),
            modifier = Modifier
                .size(iconSize)
                .offset(y = 1.5.dp)
        )
        Icon(
            imageVector = icon,
            contentDescription = contentDescription,
            tint = if (focused) Color.White else Color(0xEBFFFFFF),
            modifier = Modifier.size(iconSize)
        )
    }
}

private enum class VodCenterVisualMode {
    SCRUB,
    PAUSE_STEADY,
    PLAY_PULSE,
    PILL_INFO
}

@Composable
private fun VodScrubCenterBadge(progressStateFlow: StateFlow<PlaybackProgressState>) {
    val progress by progressStateFlow.collectAsState()
    var lastPreviewMs by remember { mutableStateOf(progress.currentPositionMs) }
    var lastDeltaSec by remember { mutableIntStateOf(0) }
    progress.previewSeekPositionMs?.let {
        lastPreviewMs = it
        lastDeltaSec = (progress.scrubDeltaMs / 1000L).toInt()
    }
    val previewMs = progress.previewSeekPositionMs ?: lastPreviewMs
    val deltaSec = if (progress.previewSeekPositionMs != null) (progress.scrubDeltaMs / 1000L).toInt() else lastDeltaSec
    val deltaText = when {
        deltaSec > 0 -> "+${deltaSec}s"
        deltaSec < 0 -> "${deltaSec}s"
        else -> ""
    }
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        modifier = Modifier
            .clip(CircleShape)
            .background(Color(0xC2080D18))
            .border(1.dp, Color(0x38FFFFFF), CircleShape)
            .padding(horizontal = 20.dp, vertical = 11.dp)
    ) {
        Icon(
            imageVector = if (deltaSec >= 0) Icons.Rounded.FastForward else Icons.Rounded.FastRewind,
            contentDescription = null,
            tint = Color.White,
            modifier = Modifier.size(22.dp)
        )
        Text(
            text = formatDurationMs(previewMs),
            color = Color.White,
            fontSize = 17.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.Monospace
        )
        if (deltaText.isNotEmpty()) {
            Text(
                text = deltaText,
                color = if (deltaSec > 0) TvAccentEmerald else TvAccentAmber,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Monospace
            )
        }
    }
}

@Composable
private fun VodCenterFeedbackOverlay(
    quickFeedback: VodQuickFeedback?,
    isPaused: Boolean,
    progressStateFlow: StateFlow<PlaybackProgressState>,
    showScrubFeedback: Boolean,
    modifier: Modifier = Modifier
) {
    val isScrubActive by remember(progressStateFlow) {
        progressStateFlow.map { it.previewSeekPositionMs != null }.distinctUntilChanged()
    }.collectAsState(initial = false)
    val isScrubbing = showScrubFeedback && isScrubActive

    val desiredMode = when {
        isScrubbing -> VodCenterVisualMode.SCRUB
        isPaused || quickFeedback?.kind == VodFeedbackKind.PAUSE -> VodCenterVisualMode.PAUSE_STEADY
        quickFeedback?.kind == VodFeedbackKind.PLAY -> VodCenterVisualMode.PLAY_PULSE
        quickFeedback?.kind == VodFeedbackKind.RATE || quickFeedback?.kind == VodFeedbackKind.ASPECT -> VodCenterVisualMode.PILL_INFO
        else -> null
    }

    var renderedMode by remember { mutableStateOf(desiredMode ?: VodCenterVisualMode.PAUSE_STEADY) }
    var retainedFeedback by remember { mutableStateOf(quickFeedback) }
    if (desiredMode != null) {
        renderedMode = desiredMode
        if (quickFeedback != null) {
            retainedFeedback = quickFeedback
        }
    }

    val alphaAnim = remember { Animatable(0f) }
    val scaleAnim = remember { Animatable(0.86f) }
    val pulseTrigger = if (desiredMode == VodCenterVisualMode.PLAY_PULSE) quickFeedback else null

    LaunchedEffect(desiredMode, pulseTrigger) {
        withContext(TvMotionScale) {
            when (desiredMode) {
                VodCenterVisualMode.PLAY_PULSE -> {
                    alphaAnim.snapTo(0.96f)
                    scaleAnim.snapTo(0.94f)
                    launch {
                        scaleAnim.animateTo(
                            targetValue = 1.26f,
                            animationSpec = tween(durationMillis = 360, easing = FastOutSlowInEasing)
                        )
                    }
                    alphaAnim.animateTo(
                        targetValue = 0f,
                        animationSpec = tween(durationMillis = 360, easing = FastOutSlowInEasing)
                    )
                }
                VodCenterVisualMode.PAUSE_STEADY -> {
                    launch {
                        alphaAnim.animateTo(
                            targetValue = 1f,
                            animationSpec = tween(durationMillis = 190, easing = FastOutSlowInEasing)
                        )
                    }
                    scaleAnim.animateTo(
                        targetValue = 1f,
                        animationSpec = spring(dampingRatio = 0.72f, stiffness = 420f)
                    )
                }
                VodCenterVisualMode.SCRUB, VodCenterVisualMode.PILL_INFO -> {
                    launch {
                        alphaAnim.animateTo(
                            targetValue = 1f,
                            animationSpec = tween(durationMillis = 150, easing = FastOutSlowInEasing)
                        )
                    }
                    scaleAnim.animateTo(
                        targetValue = 1f,
                        animationSpec = spring(dampingRatio = 0.78f, stiffness = 460f)
                    )
                }
                null -> {
                    launch {
                        scaleAnim.animateTo(
                            targetValue = 0.88f,
                            animationSpec = tween(durationMillis = 170, easing = FastOutSlowInEasing)
                        )
                    }
                    alphaAnim.animateTo(
                        targetValue = 0f,
                        animationSpec = tween(durationMillis = 170, easing = FastOutSlowInEasing)
                    )
                }
            }
        }
    }

    val curAlpha = alphaAnim.value.coerceIn(0f, 1f)
    if (curAlpha <= 0.01f && desiredMode == null) return

    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier.graphicsLayer {
            alpha = curAlpha
            val s = scaleAnim.value
            scaleX = s
            scaleY = s
        }
    ) {
        when (renderedMode) {
            VodCenterVisualMode.SCRUB -> {
                VodScrubCenterBadge(progressStateFlow = progressStateFlow)
            }
            VodCenterVisualMode.PAUSE_STEADY, VodCenterVisualMode.PLAY_PULSE -> {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(116.dp)
                        .drawWithCache {
                            val haloBrush = Brush.radialGradient(
                                colors = listOf(Color(0x6E000000), Color.Transparent),
                                radius = size.minDimension * 0.5f
                            )
                            val radius = size.minDimension * 0.5f
                            onDrawBehind {
                                drawCircle(brush = haloBrush, radius = radius)
                            }
                        }
                ) {
                    Icon(
                        imageVector = Icons.Rounded.PlayArrow,
                        contentDescription = null,
                        tint = Color(0x55000000),
                        modifier = Modifier
                            .size(88.dp)
                            .offset(y = 2.dp)
                    )
                    Icon(
                        imageVector = Icons.Rounded.PlayArrow,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(88.dp)
                    )
                }
            }
            VodCenterVisualMode.PILL_INFO -> {
                val info = retainedFeedback
                if (info != null) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(Color(0xC2080D18))
                            .border(1.dp, Color(0x38FFFFFF), CircleShape)
                            .padding(horizontal = 18.dp, vertical = 10.dp)
                    ) {
                        Icon(
                            imageVector = if (info.kind == VodFeedbackKind.RATE) {
                                Icons.Rounded.Speed
                            } else {
                                Icons.Rounded.AspectRatio
                            },
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(20.dp)
                        )
                        Text(
                            text = info.detail,
                            color = Color.White,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.SemiBold,
                            fontFamily = FontFamily.Monospace
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun VodPlayerTimeReadout(
    progressStateFlow: StateFlow<PlaybackProgressState>,
    shadow: androidx.compose.ui.graphics.Shadow
) {
    val progress by progressStateFlow.collectAsState()
    val pos = progress.previewSeekPositionMs ?: progress.currentPositionMs
    Text(
        text = "${formatDurationMs(pos)} / ${formatDurationMs(progress.durationMs)}",
        color = Color(0xF0FFFFFF),
        fontSize = 14.sp,
        fontWeight = FontWeight.SemiBold,
        fontFamily = FontFamily.Monospace,
        style = TextStyle(shadow = shadow)
    )
}

@Composable
private fun VodSourceDrawer(
    uiState: OpenTvUiState,
    currentItem: VodItem,
    viewModel: OpenTvViewModel
) {
    val firstFocus = remember { FocusRequester() }
    val variants = remember(uiState.selectedVodVariants, currentItem) {
        if (uiState.selectedVodVariants.any { it.siteId == currentItem.siteId }) {
            uiState.selectedVodVariants
        } else {
            listOf(currentItem) + uiState.selectedVodVariants
        }
    }
    val siteLatencyMap = remember(uiState.vodSites) {
        uiState.vodSites.associate { it.id to it.latencyMs }
    }

    LaunchedEffect(uiState.activeVodPanel) {
        if (uiState.activeVodPanel == VodPlayerPanel.SOURCES) {
            delay(90L)
            runCatching { firstFocus.requestFocus() }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxHeight()
            .width(456.dp)
            .padding(top = 16.dp, bottom = 16.dp, end = 16.dp)
            .clip(Shape24)
            .background(TvGlassBrush)
            .border(1.dp, TvGlassBorder, Shape24)
            .padding(24.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text("切换播放源", color = Color.White, fontSize = 19.sp, fontWeight = FontWeight.Bold)
                Text(
                    text = "当前：${currentItem.siteName} · 切换后自动续播进度",
                    color = TvTextSecondary,
                    fontSize = 12.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Spacer(Modifier.width(8.dp))
            TvActionButton(
                label = if (uiState.isSearchingVodVariants) "搜索中..." else "全网找源",
                onClick = { viewModel.loadVodVariantsForCurrent(force = true) }
            )
        }

        Spacer(Modifier.height(14.dp))

        if (uiState.isSearchingVodVariants && variants.size <= 1) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.padding(vertical = 8.dp)
            ) {
                CinemaFluidSpinner(
                    size = 16.dp,
                    accentColor = TvAccentEmerald
                )
                Text(
                    text = "正在并发检索其他可用资源站...",
                    color = TvTextSecondary,
                    fontSize = 13.sp
                )
            }
        } else if (uiState.isProbingVodQuality) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.padding(bottom = 8.dp)
            ) {
                CinemaFluidSpinner(
                    size = 14.dp,
                    accentColor = TvAccentEmerald
                )
                Text(
                    text = "正在探测各源真实画质与码率...",
                    color = TvAccentEmerald,
                    fontSize = 12.sp
                )
            }
        }

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier.weight(1f)
        ) {
            itemsIndexed(variants, key = { _, v -> "${v.siteId}_${v.id}" }) { idx, variant ->
                val isActive = variant.siteId == currentItem.siteId
                val siteLatency = siteLatencyMap[variant.siteId] ?: 0
                val probe = uiState.vodVariantProbes[variant.siteId]
                TvFocusCard(
                    onClick = {
                        if (isActive) {
                            viewModel.closeVodPanel()
                        } else {
                            viewModel.switchVodSourceInPlayer(variant)
                        }
                    },
                    shape = Shape14,
                    containerColor = if (isActive) Color(0x2838BDF8) else Color(0x14FFFFFF),
                    focusedColor = Color.White,
                    selected = isActive,
                    focusScale = 1.025f,
                    modifier = if (idx == 0) Modifier.fillMaxWidth().focusRequester(firstFocus) else Modifier.fillMaxWidth()
                ) { isFocused ->
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 13.dp)
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = variant.siteName,
                                color = if (isFocused) TvBgDeep else Color.White,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.SemiBold,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Spacer(Modifier.height(3.dp))
                            val subtitleText = when {
                                probe != null && !probe.playable -> {
                                    val ms = if (probe.latencyMs > 0) " · ${probe.latencyMs}ms" else ""
                                    "${variant.episodes.size} 集 · 线路不可用$ms"
                                }
                                probe != null -> {
                                    val effectiveMs = if (probe.latencyMs > 0) probe.latencyMs else siteLatency
                                    listOfNotNull(
                                        "${variant.episodes.size} 集",
                                        probe.clarityLabel.takeIf { it.isNotBlank() },
                                        effectiveMs.takeIf { it > 0 }?.let { "${it}ms" }
                                    ).joinToString(" · ")
                                }
                                else -> {
                                    val probeStatus = if (uiState.isProbingVodQuality) " · 探测中..." else ""
                                    val latencyLabel = if (siteLatency > 0) " · ${siteLatency}ms" else ""
                                    "${variant.episodes.size} 集${if (variant.remarks.isNotBlank()) " · ${variant.remarks}" else ""}$latencyLabel$probeStatus"
                                }
                            }
                            Text(
                                text = subtitleText,
                                color = when {
                                    isFocused -> Color(0xFF334155)
                                    probe != null && !probe.playable -> Color(0x88F87171)
                                    probe?.isFakeHd == true -> TvAccentAmber
                                    probe?.qualityTier in setOf("4K", "2K", "1080P", "加密高清") -> TvAccentEmerald
                                    else -> TvTextSecondary
                                },
                                fontSize = 12.sp,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        Spacer(Modifier.width(10.dp))
                        Text(
                            text = if (isActive) "播放中" else "切换",
                            color = if (isFocused) TvBgDeep else if (isActive) TvAccentBlue else Color(0xCCFFFFFF),
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun VodQualityDrawer(
    uiState: OpenTvUiState,
    playerState: PlayerUiState,
    viewModel: OpenTvViewModel
) {
    val firstFocus = remember { FocusRequester() }
    LaunchedEffect(uiState.activeVodPanel) {
        if (uiState.activeVodPanel == VodPlayerPanel.QUALITY) {
            delay(90L)
            runCatching { firstFocus.requestFocus() }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxHeight()
            .width(456.dp)
            .padding(top = 16.dp, bottom = 16.dp, end = 16.dp)
            .clip(Shape24)
            .background(TvGlassBrush)
            .border(1.dp, TvGlassBorder, Shape24)
            .padding(24.dp)
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Text("清晰度 / 分辨率", color = Color.White, fontSize = 19.sp, fontWeight = FontWeight.Bold)
            Text(
                text = if (playerState.videoWidth > 0 && playerState.videoHeight > 0) {
                    "当前解码：${playerState.videoWidth}×${playerState.videoHeight} · ${playerState.qualityBadge}"
                } else {
                    "当前画质：${playerState.selectedQualityLabel}"
                },
                color = TvTextSecondary,
                fontSize = 12.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }

        Spacer(Modifier.height(16.dp))

        Column(
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
        ) {

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = if (playerState.hasMultiQualityTracks) "可选清晰度轨道" else "当前视频流清晰度",
                        color = TvAccentBlue,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = if (playerState.hasMultiQualityTracks) "多码率自适应" else "单码率直链",
                        color = if (playerState.hasMultiQualityTracks) TvAccentEmerald else TvTextSecondary,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(Color(0x18FFFFFF))
                            .padding(horizontal = 9.dp, vertical = 2.dp)
                    )
                }

                playerState.availableQualities.forEachIndexed { idx, opt ->
                    val isSelected = playerState.selectedMaxHeight == opt.maxHeight
                    TvFocusCard(
                        onClick = {
                            if (playerState.hasMultiQualityTracks) {
                                viewModel.selectVideoQuality(opt.maxHeight)
                            } else {
                                viewModel.showToast("当前片源为单清晰度直链，已锁定原画（${playerState.qualityBadge}）")
                            }
                        },
                        shape = Shape12,
                        containerColor = if (isSelected) Color(0x2834D399) else Color(0x12FFFFFF),
                        focusedColor = Color.White,
                        selected = isSelected,
                        focusScale = 1.03f,
                        modifier = if (idx == 0) Modifier.fillMaxWidth().focusRequester(firstFocus) else Modifier.fillMaxWidth()
                    ) { isFocused ->
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 14.dp, vertical = 12.dp)
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = opt.label,
                                    color = if (isFocused) TvBgDeep else Color.White,
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.SemiBold
                                )
                                if (opt.detail.isNotBlank()) {
                                    Text(
                                        text = opt.detail,
                                        color = if (isFocused) Color(0xFF334155) else TvTextSecondary,
                                        fontSize = 12.sp
                                    )
                                }
                            }
                            if (isSelected) {
                                Text(
                                    text = "✓ 当前",
                                    color = if (isFocused) TvBgDeep else TvAccentEmerald,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("画面比例", color = TvAccentBlue, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    AspectMode.entries.forEach { mode ->
                        val active = uiState.settings.vodAspectMode == mode
                        TvFocusCard(
                            onClick = {
                                viewModel.updateSettings(uiState.settings.copy(vodAspectMode = mode))
                                viewModel.showToast("点播画面比例：${mode.label}")
                            },
                            shape = Shape12,
                            containerColor = if (active) Color.White else Color(0x14FFFFFF),
                            focusedColor = Color.White,
                            selected = active,
                            focusScale = 1.04f,
                            modifier = Modifier
                                .weight(1f)
                                .height(40.dp)
                        ) { isFocused ->
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier.fillMaxSize()
                            ) {
                                Text(
                                    text = mode.shortLabel,
                                    color = if (isFocused || active) TvBgDeep else Color.White,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    textAlign = TextAlign.Center,
                                    maxLines = 1
                                )
                            }
                        }
                    }
                }
            }

            SettingsToggleRow(
                title = "多码率优先最高画质",
                subtitle = "遇到 4K / 1080P 多清晰度流时自动锁定最高轨道",
                enabled = uiState.settings.highestQuality,
                onToggle = {
                    val next = !uiState.settings.highestQuality
                    viewModel.updateSettings(uiState.settings.copy(highestQuality = next))
                    viewModel.playerController.applyVideoQualityCap(playerState.selectedMaxHeight, preferHighest = next)
                }
            )
        }
    }
}

@Composable
private fun VodSubtitleSearchDrawer(
    uiState: OpenTvUiState,
    playerState: PlayerUiState,
    viewModel: OpenTvViewModel
) {
    val firstFocus = remember { FocusRequester() }

    LaunchedEffect(uiState.activeVodPanel) {
        if (uiState.activeVodPanel == VodPlayerPanel.SUBTITLE_SEARCH) {
            delay(90L)
            runCatching { firstFocus.requestFocus() }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxHeight()
            .width(492.dp)
            .padding(top = 16.dp, bottom = 16.dp, end = 16.dp)
            .clip(Shape24)
            .background(TvGlassBrush)
            .border(1.dp, TvGlassBorder, Shape24)
            .padding(24.dp)
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Text("在线字幕搜索", color = Color.White, fontSize = 19.sp, fontWeight = FontWeight.Bold)
            Text(
                text = uiState.activeExternalSubtitle?.let { "当前：${it.title}" }
                    ?: if (playerState.embeddedSubtitleTracks.isNotEmpty()) "视频含 ${playerState.embeddedSubtitleTracks.size} 条内嵌字幕" else "即搜即载 · 零卡顿切换 SRT / ASS 字幕",
                color = TvTextSecondary,
                fontSize = 12.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }

        Spacer(Modifier.height(14.dp))

        TvSearchInputBar(
            query = uiState.subtitleSearchQuery,
            onQueryChange = { viewModel.updateSubtitleSearchQuery(it) },
            onSearch = { viewModel.searchSubtitles(it) },
            onClear = { viewModel.updateSubtitleSearchQuery("") },
            placeholder = "按确认键输入片名搜索字幕...",
            actionLabel = "搜索",
            isSearching = uiState.isSearchingSubtitles,
            compact = true,
            inputBoxModifier = Modifier.focusRequester(firstFocus),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(10.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            TvToolbarPillButton(
                label = if (uiState.settings.subtitleStyle.enabled) "关闭字幕" else "开启字幕",
                accent = if (uiState.settings.subtitleStyle.enabled) null else TvAccentEmerald,
                onClick = {
                    val next = !uiState.settings.subtitleStyle.enabled
                    viewModel.updateSubtitleStyle { it.copy(enabled = next) }
                    viewModel.showToast(if (next) "字幕显示已开启" else "字幕显示已关闭")
                }
            )
            TvToolbarPillButton(
                label = "样式设置",
                accent = TvAccentBlue,
                onClick = { viewModel.openVodPanel(VodPlayerPanel.SUBTITLE_STYLE) }
            )
            if (uiState.activeExternalSubtitle != null) {
                TvToolbarPillButton(
                    label = "-0.5s",
                    onClick = { viewModel.adjustSubtitleOffset(-500L) }
                )
                TvToolbarPillButton(
                    label = "+0.5s",
                    onClick = { viewModel.adjustSubtitleOffset(500L) }
                )
            }
        }

        if (uiState.activeExternalSubtitle != null && uiState.subtitleOffsetMs != 0L) {
            Spacer(Modifier.height(6.dp))
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                val sec = uiState.subtitleOffsetMs / 1000f
                Text(
                    text = "当前时间同步偏移：${if (sec >= 0) "+" else ""}${"%.1f".format(sec)} 秒",
                    color = TvAccentAmber,
                    fontSize = 12.sp
                )
                TvToolbarPillButton(label = "偏移归零", onClick = { viewModel.resetSubtitleOffset() })
            }
        }

        Spacer(Modifier.height(12.dp))

        if (uiState.isSearchingSubtitles || uiState.isLoadingSubtitle) {
            Box(modifier = Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    CinemaFluidSpinner(size = 36.dp)
                    Spacer(Modifier.height(10.dp))
                    Text(
                        text = if (uiState.isLoadingSubtitle) "正在下载并解析字幕..." else "正在全网匹配中文字幕...",
                        color = TvTextSecondary,
                        fontSize = 13.sp
                    )
                }
            }
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(vertical = 4.dp),
                modifier = Modifier.weight(1f).fillMaxWidth()
            ) {
                if (playerState.embeddedSubtitleTracks.isNotEmpty()) {
                    item(key = "sub_embedded_hdr") {
                        Text(
                            text = "视频内嵌字幕轨道",
                            color = TvAccentBlue,
                            fontSize = 12.5.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(bottom = 2.dp)
                        )
                    }
                    items(playerState.embeddedSubtitleTracks, key = { "emb_${it.index}" }) { track ->
                        val isActive = uiState.activeExternalSubtitle == null &&
                            playerState.selectedEmbeddedSubtitleIndex == track.index
                        TvFocusCard(
                            onClick = { viewModel.selectEmbeddedSubtitle(track.index) },
                            shape = Shape12,
                            containerColor = if (isActive) Color(0x2834D399) else Color(0x12FFFFFF),
                            focusedColor = Color.White,
                            selected = isActive,
                            focusScale = 1.025f,
                            modifier = Modifier.fillMaxWidth()
                        ) { isFocused ->
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween,
                                modifier = Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 10.dp)
                            ) {
                                Text(
                                    text = track.label,
                                    color = if (isFocused) TvBgDeep else Color.White,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    modifier = Modifier.weight(1f)
                                )
                                Text(
                                    text = if (isActive) "✓ 使用中" else "切换",
                                    color = if (isFocused) TvBgDeep else if (isActive) TvAccentEmerald else TvTextSecondary,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }

                item(key = "sub_online_hdr") {
                    Text(
                        text = "在线匹配字幕（共 ${uiState.subtitleSearchResults.size} 条）",
                        color = TvAccentBlue,
                        fontSize = 12.5.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(top = 4.dp, bottom = 2.dp)
                    )
                }

                if (uiState.subtitleSearchResults.isEmpty()) {
                    item(key = "sub_empty") {
                        Text(
                            text = "暂无匹配结果，可尝试去掉年份/集数，只保留核心片名后点击「搜索」",
                            color = TvTextSecondary,
                            fontSize = 12.5.sp,
                            modifier = Modifier.padding(vertical = 18.dp)
                        )
                    }
                } else {
                    items(uiState.subtitleSearchResults, key = { it.id }) { sub ->
                        val isActive = uiState.activeExternalSubtitle?.id == sub.id
                        TvFocusCard(
                            onClick = { viewModel.loadExternalSubtitle(sub) },
                            shape = Shape12,
                            containerColor = if (isActive) Color(0x2838BDF8) else Color(0x12FFFFFF),
                            focusedColor = Color.White,
                            selected = isActive,
                            focusScale = 1.025f,
                            modifier = Modifier.fillMaxWidth()
                        ) { isFocused ->
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 14.dp, vertical = 11.dp)
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = sub.title,
                                        color = if (isFocused) TvBgDeep else Color.White,
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Spacer(Modifier.height(3.dp))
                                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                        Text(
                                            text = sub.ext.uppercase(),
                                            color = if (isFocused) Color(0xFF0284C7) else TvAccentBlue,
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Text(
                                            text = sub.language,
                                            color = if (isFocused) Color(0xFF334155) else TvTextSecondary,
                                            fontSize = 12.sp,
                                            maxLines = 1
                                        )
                                        if (sub.durationMs > 0L) {
                                            Text(
                                                text = "· ${formatDurationMs(sub.durationMs)}",
                                                color = if (isFocused) Color(0xFF475569) else Color(0x88CBD5E1),
                                                fontSize = 12.sp
                                            )
                                        }
                                    }
                                }
                                Spacer(Modifier.width(8.dp))
                                Text(
                                    text = if (isActive) "✓ 已加载" else "加载",
                                    color = if (isFocused) TvBgDeep else if (isActive) TvAccentEmerald else TvAccentBlue,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun VodSubtitleStyleDrawer(
    uiState: OpenTvUiState,
    viewModel: OpenTvViewModel
) {
    val style = uiState.settings.subtitleStyle
    val firstFocus = remember { FocusRequester() }

    LaunchedEffect(uiState.activeVodPanel) {
        if (uiState.activeVodPanel == VodPlayerPanel.SUBTITLE_STYLE) {
            delay(90L)
            runCatching { firstFocus.requestFocus() }
        }
    }

    val fontSizes = remember {
        listOf(18 to "小", 24 to "标准", 30 to "大", 36 to "特大")
    }
    val textColors = remember {
        listOf(
            0xFFFFFFFFL to "纯白",
            0xFFFDE047L to "暖黄",
            0xFF7DD3FCL to "天蓝",
            0xFF86EFACL to "浅绿"
        )
    }
    val bgAlphas = remember {
        listOf(0f to "无背景", 0.45f to "轻柔半透", 0.74f to "影院深黑")
    }
    val bottomMargins = remember {
        listOf(24 to "贴底", 48 to "标准", 84 to "偏高", 124 to "高位")
    }

    Column(
        modifier = Modifier
            .fillMaxHeight()
            .width(476.dp)
            .padding(top = 16.dp, bottom = 16.dp, end = 16.dp)
            .clip(Shape24)
            .background(TvGlassBrush)
            .border(1.dp, TvGlassBorder, Shape24)
            .padding(24.dp)
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Text("字幕样式设置", color = Color.White, fontSize = 19.sp, fontWeight = FontWeight.Bold)
            Text("所有调整即时生效并自动保存", color = TvTextSecondary, fontSize = 12.sp)
        }

        Spacer(Modifier.height(14.dp))

        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .fillMaxWidth()
                .height(82.dp)
                .clip(Shape14)
                .background(
                    Brush.linearGradient(listOf(Color(0xFF1E293B), Color(0xFF0F172A), Color(0xFF1E1B4B)))
                )
                .border(1.dp, Color(0x22FFFFFF), Shape14)
                .padding(horizontal = 12.dp)
        ) {
            if (!style.enabled) {
                Text("字幕显示已关闭", color = TvTextSecondary, fontSize = 13.sp)
            } else {
                val previewBg = if (style.bgAlpha > 0.01f) Color.Black.copy(alpha = style.bgAlpha) else Color.Transparent
                Box(
                    modifier = Modifier
                        .clip(Shape10)
                        .background(previewBg)
                        .padding(horizontal = 12.dp, vertical = 5.dp)
                ) {
                    Text(
                        text = "OpenTV 高清字幕实时预览",
                        textAlign = TextAlign.Center,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        style = TextStyle(
                            color = Color(style.textColorArgb.toInt()),
                            fontSize = (style.fontSizeSp * 0.72f).coerceIn(13f, 26f).sp,
                            fontWeight = if (style.isBold) FontWeight.Bold else FontWeight.Medium,
                            shadow = if (style.hasOutline) {
                                androidx.compose.ui.graphics.Shadow(
                                    color = Color(0xF0000000),
                                    offset = Offset(0f, 1.5f),
                                    blurRadius = 5f
                                )
                            } else null
                        )
                    )
                }
            }
        }

        Spacer(Modifier.height(14.dp))

        Column(
            verticalArrangement = Arrangement.spacedBy(14.dp),
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
        ) {
            SettingsToggleRow(
                title = "显示字幕",
                subtitle = "控制外挂及内嵌字幕总开关",
                enabled = style.enabled,
                onToggle = { viewModel.updateSubtitleStyle { it.copy(enabled = !it.enabled) } },
                modifier = Modifier.focusRequester(firstFocus)
            )

            Column(verticalArrangement = Arrangement.spacedBy(7.dp)) {
                Text("字体大小", color = TvAccentBlue, fontSize = 12.5.sp, fontWeight = FontWeight.Bold)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                    fontSizes.forEach { (spVal, label) ->
                        val active = style.fontSizeSp == spVal
                        TvFocusCard(
                            onClick = { viewModel.updateSubtitleStyle { it.copy(fontSizeSp = spVal) } },
                            shape = Shape12,
                            containerColor = if (active) Color.White else Color(0x14FFFFFF),
                            focusedColor = Color.White,
                            selected = active,
                            focusScale = 1.04f,
                            modifier = Modifier.weight(1f)
                        ) { isFocused ->
                            Text(
                                text = label,
                                color = if (isFocused || active) TvBgDeep else Color.White,
                                fontSize = 12.5.sp,
                                fontWeight = FontWeight.SemiBold,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.fillMaxWidth().padding(vertical = 9.dp)
                            )
                        }
                    }
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(7.dp)) {
                Text("字幕颜色", color = TvAccentBlue, fontSize = 12.5.sp, fontWeight = FontWeight.Bold)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                    textColors.forEach { (argb, label) ->
                        val active = style.textColorArgb == argb
                        TvFocusCard(
                            onClick = { viewModel.updateSubtitleStyle { it.copy(textColorArgb = argb) } },
                            shape = Shape12,
                            containerColor = if (active) Color.White else Color(0x14FFFFFF),
                            focusedColor = Color.White,
                            selected = active,
                            focusScale = 1.04f,
                            modifier = Modifier.weight(1f)
                        ) { isFocused ->
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center,
                                modifier = Modifier.fillMaxWidth().padding(vertical = 9.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(10.dp)
                                        .clip(CircleShape)
                                        .background(Color(argb.toInt()))
                                        .border(1.dp, Color(0x55000000), CircleShape)
                                )
                                Spacer(Modifier.width(5.dp))
                                Text(
                                    text = label,
                                    color = if (isFocused || active) TvBgDeep else Color.White,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                        }
                    }
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(7.dp)) {
                Text("背景遮罩", color = TvAccentBlue, fontSize = 12.5.sp, fontWeight = FontWeight.Bold)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                    bgAlphas.forEach { (alphaVal, label) ->
                        val active = kotlin.math.abs(style.bgAlpha - alphaVal) < 0.08f
                        TvFocusCard(
                            onClick = { viewModel.updateSubtitleStyle { it.copy(bgAlpha = alphaVal) } },
                            shape = Shape12,
                            containerColor = if (active) Color.White else Color(0x14FFFFFF),
                            focusedColor = Color.White,
                            selected = active,
                            focusScale = 1.04f,
                            modifier = Modifier.weight(1f)
                        ) { isFocused ->
                            Text(
                                text = label,
                                color = if (isFocused || active) TvBgDeep else Color.White,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.fillMaxWidth().padding(vertical = 9.dp)
                            )
                        }
                    }
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(7.dp)) {
                Text("底部高度", color = TvAccentBlue, fontSize = 12.5.sp, fontWeight = FontWeight.Bold)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                    bottomMargins.forEach { (marginVal, label) ->
                        val active = style.bottomMarginDp == marginVal
                        TvFocusCard(
                            onClick = { viewModel.updateSubtitleStyle { it.copy(bottomMarginDp = marginVal) } },
                            shape = Shape12,
                            containerColor = if (active) Color.White else Color(0x14FFFFFF),
                            focusedColor = Color.White,
                            selected = active,
                            focusScale = 1.04f,
                            modifier = Modifier.weight(1f)
                        ) { isFocused ->
                            Text(
                                text = label,
                                color = if (isFocused || active) TvBgDeep else Color.White,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.fillMaxWidth().padding(vertical = 9.dp)
                            )
                        }
                    }
                }
            }

            SettingsToggleRow(
                title = "文字描边阴影",
                subtitle = "亮色画面下增强字幕对比度",
                enabled = style.hasOutline,
                onToggle = { viewModel.updateSubtitleStyle { it.copy(hasOutline = !it.hasOutline) } }
            )

            SettingsToggleRow(
                title = "粗体显示",
                subtitle = "客厅远距离观影更清晰易读",
                enabled = style.isBold,
                onToggle = { viewModel.updateSubtitleStyle { it.copy(isBold = !it.isBold) } }
            )

            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                TvActionButton(
                    label = "去搜索字幕",
                    accent = TvAccentBlue,
                    onClick = { viewModel.openVodPanel(VodPlayerPanel.SUBTITLE_SEARCH) },
                    modifier = Modifier.weight(1f)
                )
                TvActionButton(
                    label = "恢复默认",
                    onClick = { viewModel.resetSubtitleStyle() },
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
private fun VodEpisodeDrawer(
    item: VodItem,
    activeEpisodeIdx: Int,
    onSelectEpisode: (Int) -> Unit,
    onClose: () -> Unit
) {
    var reverseOrder by remember(item.id) { mutableStateOf(false) }
    val initialChunk = (activeEpisodeIdx / EPISODE_CHUNK_SIZE).coerceAtLeast(0)
    var chunkIdx by remember(item.id) { mutableIntStateOf(initialChunk) }

    val indexedEpisodes = remember(item.episodes, reverseOrder) {
        val base = item.episodes.mapIndexed { idx, ep -> idx to ep }
        if (reverseOrder) base.reversed() else base
    }
    val totalChunks = ((indexedEpisodes.size + EPISODE_CHUNK_SIZE - 1) / EPISODE_CHUNK_SIZE).coerceAtLeast(1)
    val safeChunk = chunkIdx.coerceIn(0, totalChunks - 1)
    val visibleEpisodes = remember(indexedEpisodes, safeChunk) {
        val start = safeChunk * EPISODE_CHUNK_SIZE
        val end = (start + EPISODE_CHUNK_SIZE).coerceAtMost(indexedEpisodes.size)
        if (start < end) indexedEpisodes.subList(start, end) else emptyList()
    }

    val gridState = rememberLazyGridState()
    val targetEpFocus = remember { FocusRequester() }
    val targetLocalIdx = remember(visibleEpisodes, activeEpisodeIdx) {
        visibleEpisodes.indexOfFirst { it.first == activeEpisodeIdx }.coerceAtLeast(0)
    }

    LaunchedEffect(item.id, safeChunk, reverseOrder) {
        if (visibleEpisodes.isNotEmpty()) {
            gridState.scrollToItem(targetLocalIdx)
            delay(90L)
            runCatching { targetEpFocus.requestFocus() }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxHeight()
            .width(476.dp)
            .padding(top = 16.dp, bottom = 16.dp, end = 16.dp)
            .clip(Shape24)
            .background(TvGlassBrush)
            .border(1.dp, TvGlassBorder, Shape24)
            .padding(24.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "选集 (${item.episodes.size})",
                    color = Color.White,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = item.title,
                    color = TvTextSecondary,
                    fontSize = 12.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            TvActionButton(
                label = if (reverseOrder) "倒序" else "正序",
                onClick = {
                    reverseOrder = !reverseOrder
                    chunkIdx = 0
                }
            )
        }

        if (totalChunks > 1) {
            Spacer(Modifier.height(12.dp))
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(totalChunks, key = { "ep_chunk_$it" }) { cIdx ->
                    val startNum = cIdx * EPISODE_CHUNK_SIZE + 1
                    val endNum = ((cIdx + 1) * EPISODE_CHUNK_SIZE).coerceAtMost(indexedEpisodes.size)
                    val active = cIdx == safeChunk
                    TvFocusCard(
                        onClick = { chunkIdx = cIdx },
                        shape = Shape10,
                        containerColor = if (active) Color.White else Color(0x16FFFFFF),
                        focusedColor = Color.White,
                        selected = active,
                        focusScale = 1.05f
                    ) { isFocused ->
                        Text(
                            text = "$startNum-$endNum",
                            color = if (isFocused || active) TvBgDeep else Color.White,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.padding(horizontal = 11.dp, vertical = 6.dp)
                        )
                    }
                }
            }
        }

        Spacer(Modifier.height(14.dp))

        LazyVerticalGrid(
            state = gridState,
            columns = GridCells.Fixed(3),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            contentPadding = PaddingValues(vertical = 6.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            gridItemsIndexed(
                items = visibleEpisodes,
                key = { _, pair -> "${pair.first}_${pair.second.name}" }
            ) { localIdx, (origIdx, episode) ->
                val isPlaying = origIdx == activeEpisodeIdx
                val cardMod = if (localIdx == targetLocalIdx) {
                    Modifier.fillMaxWidth().focusRequester(targetEpFocus)
                } else {
                    Modifier.fillMaxWidth()
                }
                TvFocusCard(
                    onClick = { onSelectEpisode(origIdx) },
                    shape = Shape12,
                    containerColor = if (isPlaying) Color(0xFF1F2D45) else Color(0x16FFFFFF),
                    focusedColor = Color.White,
                    selected = isPlaying,
                    focusScale = 1.05f,
                    modifier = cardMod
                ) { isFocused ->
                    Text(
                        text = if (isPlaying) "▶ ${episode.name}" else episode.name,
                        color = if (isFocused) TvBgDeep else if (isPlaying) TvAccentBlue else Color.White,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 8.dp, vertical = 12.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun ChildLockQuickModal(
    uiState: OpenTvUiState,
    onSelectTimer: (Int) -> Unit,
    onLockNow: () -> Unit,
    onClose: () -> Unit
) {
    val firstFocus = remember { FocusRequester() }
    LaunchedEffect(Unit) {
        delay(80L)
        runCatching { firstFocus.requestFocus() }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xD8050812)),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .width(616.dp)
                .clip(Shape24)
                .background(TvGlassBrush)
                .border(1.dp, TvGlassBorder, Shape24)
                .padding(32.dp)
        ) {
            Text(
                text = "儿童护眼锁与定时休息",
                color = Color.White,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(6.dp))
            Text(
                text = if (uiState.childLock.lockDeadlineMs != null) {
                    "已开启 ${uiState.childLock.timerMinutes} 分钟护眼定时 · 到点自动进入睡眠锁屏"
                } else {
                    "定时到点将展示可爱星空小熊睡眠锁屏，保护孩子视力与作息"
                },
                color = TvTextSecondary,
                fontSize = 13.5.sp,
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.height(22.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                TvActionButton(
                    label = "30 分钟",
                    onClick = { onSelectTimer(30) },
                    modifier = Modifier.weight(1f).focusRequester(firstFocus)
                )
                TvActionButton(
                    label = "45 分钟",
                    onClick = { onSelectTimer(45) },
                    modifier = Modifier.weight(1f)
                )
                TvActionButton(
                    label = "60 分钟",
                    onClick = { onSelectTimer(60) },
                    modifier = Modifier.weight(1f)
                )
                TvActionButton(
                    label = "关闭定时",
                    onClick = { onSelectTimer(0) },
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(Modifier.height(16.dp))

            TvActionButton(
                label = "立即进入可爱小熊锁屏",
                primary = true,
                onClick = onLockNow,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
private fun ExitConfirmDialog(
    onStay: () -> Unit,
    onExit: () -> Unit
) {
    val stayFocus = remember { FocusRequester() }
    val enterAnim = remember { Animatable(0f) }

    LaunchedEffect(Unit) {
        withFrameNanos { }
        runCatching { stayFocus.requestFocus() }
        withContext(TvMotionScale) {
            enterAnim.animateTo(
                targetValue = 1f,
                animationSpec = tween(durationMillis = 180, easing = FastOutSlowInEasing)
            )
        }
    }

    val a = enterAnim.value.coerceIn(0f, 1f)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xE004070F).copy(alpha = 0.88f * a)),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .size(560.dp)
                .background(
                    Brush.radialGradient(
                        0.0f to Color(0x2838BDF8),
                        0.55f to Color(0x106366F1),
                        1.0f to Color.Transparent
                    )
                )
        )

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .width(420.dp)
                .graphicsLayer {
                    val s = 0.94f + 0.06f * a
                    scaleX = s
                    scaleY = s
                    alpha = a
                }
                .clip(RoundedCornerShape(28.dp))
                .background(
                    Brush.verticalGradient(
                        0.0f to Color(0xF40F172A),
                        1.0f to Color(0xFA070B14)
                    )
                )
                .border(1.dp, Color(0x2BFFFFFF), RoundedCornerShape(28.dp))
                .padding(horizontal = 32.dp, vertical = 30.dp)
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(56.dp)
                    .clip(CircleShape)
                    .background(Color(0xFF0B1222))
                    .border(
                        width = 1.5.dp,
                        brush = Brush.linearGradient(
                            colors = listOf(Color(0x8838BDF8), Color(0x44818CF8))
                        ),
                        shape = CircleShape
                    )
            ) {
                Icon(
                    imageVector = Icons.Rounded.Tv,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(26.dp)
                )
            }

            Spacer(Modifier.height(16.dp))

            Text(
                text = "离开 OpenTV",
                color = Color.White,
                fontSize = 21.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(6.dp))
            Text(
                text = "观看进度与收藏已自动保存",
                color = Color(0x99FFFFFF),
                fontSize = 13.sp,
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.height(26.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                TvFocusCard(
                    onClick = onStay,
                    shape = CircleShape,
                    containerColor = Color(0x22FFFFFF),
                    focusedColor = Color.White,
                    focusScale = 1.04f,
                    modifier = Modifier
                        .weight(1f)
                        .height(46.dp)
                        .focusRequester(stayFocus)
                ) { isFocused ->
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier.fillMaxSize()
                    ) {
                        Text(
                            text = "留下继续看",
                            color = if (isFocused) TvBgDeep else Color.White,
                            fontSize = 14.5.sp,
                            fontWeight = FontWeight.SemiBold,
                            maxLines = 1
                        )
                    }
                }

                TvFocusCard(
                    onClick = onExit,
                    shape = CircleShape,
                    containerColor = Color(0x16FFFFFF),
                    focusedColor = Color(0xFFEF4444),
                    focusScale = 1.04f,
                    modifier = Modifier
                        .weight(1f)
                        .height(46.dp)
                ) { isFocused ->
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier.fillMaxSize()
                    ) {
                        Text(
                            text = "退出应用",
                            color = if (isFocused) Color.White else Color(0xCCFFFFFF),
                            fontSize = 14.5.sp,
                            fontWeight = FontWeight.SemiBold,
                            maxLines = 1
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun UpdatePromptDialog(
    uiState: OpenTvUiState,
    onDownloadOrInstall: () -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier
) {
    val upd = uiState.updateInfo ?: return
    val installFocus = remember { FocusRequester() }
    val enterAnim = remember { Animatable(0f) }

    LaunchedEffect(upd.latestVersion) {
        withFrameNanos { }
        runCatching { installFocus.requestFocus() }
        withContext(TvMotionScale) {
            enterAnim.animateTo(
                targetValue = 1f,
                animationSpec = tween(durationMillis = 190, easing = FastOutSlowInEasing)
            )
        }
    }

    val a = enterAnim.value.coerceIn(0f, 1f)
    val isFailed = uiState.updateDownloadText.contains("失败")
    val isReadyToInstall = !uiState.isDownloadingUpdate && !uiState.downloadedApkPath.isNullOrBlank()
    val primaryLabel = when {
        uiState.isDownloadingUpdate -> "下载中 ${uiState.updateDownloadPercent}%"
        isReadyToInstall -> "立即安装 v${upd.latestVersion}"
        isFailed -> "重新下载并安装"
        else -> "立即下载并安装"
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xE004070F).copy(alpha = 0.88f * a))
            .clickable(enabled = false) { },
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .size(620.dp)
                .background(
                    Brush.radialGradient(
                        0.0f to Color(0x2E38BDF8),
                        0.55f to Color(0x1434D399),
                        1.0f to Color.Transparent
                    )
                )
        )

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .width(520.dp)
                .graphicsLayer {
                    val s = 0.94f + 0.06f * a
                    scaleX = s
                    scaleY = s
                    alpha = a
                }
                .clip(RoundedCornerShape(28.dp))
                .background(
                    Brush.verticalGradient(
                        0.0f to Color(0xF60F172A),
                        1.0f to Color(0xFC070B14)
                    )
                )
                .border(1.dp, Color(0x30FFFFFF), RoundedCornerShape(28.dp))
                .padding(horizontal = 32.dp, vertical = 28.dp)
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(56.dp)
                    .clip(CircleShape)
                    .background(Color(0xFF0B1222))
                    .border(
                        width = 1.5.dp,
                        brush = Brush.linearGradient(
                            colors = listOf(Color(0xFF38BDF8), Color(0xFF34D399))
                        ),
                        shape = CircleShape
                    )
            ) {
                Icon(
                    imageVector = Icons.Rounded.Refresh,
                    contentDescription = null,
                    tint = Color(0xFF38BDF8),
                    modifier = Modifier.size(26.dp)
                )
            }

            Spacer(Modifier.height(14.dp))

            Text(
                text = "发现 OpenTV 新版本",
                color = Color.White,
                fontSize = 21.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(8.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier
                    .clip(CircleShape)
                    .background(Color(0x1838BDF8))
                    .border(1.dp, Color(0x3838BDF8), CircleShape)
                    .padding(horizontal = 14.dp, vertical = 5.dp)
            ) {
                Text(
                    text = "v${upd.currentVersion}",
                    color = TvTextSecondary,
                    fontSize = 12.5.sp,
                    fontFamily = FontFamily.Monospace
                )
                Text(
                    text = "→",
                    color = TvAccentBlue,
                    fontSize = 12.5.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "v${upd.latestVersion}",
                    color = Color(0xFF34D399),
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily.Monospace
                )
            }

            if (upd.releaseNotes.isNotBlank()) {
                Spacer(Modifier.height(14.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 52.dp, max = 140.dp)
                        .clip(Shape16)
                        .background(Color(0x12FFFFFF))
                        .border(1.dp, Color(0x1EFFFFFF), Shape16)
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 16.dp, vertical = 12.dp)
                ) {
                    Text(
                        text = upd.releaseNotes,
                        color = Color(0xD8FFFFFF),
                        fontSize = 13.sp,
                        lineHeight = 19.sp
                    )
                }
            }

            if (uiState.isDownloadingUpdate || uiState.updateDownloadPercent > 0 || isFailed || isReadyToInstall) {
                Spacer(Modifier.height(14.dp))
                Column(
                    verticalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = uiState.updateDownloadText.ifBlank {
                            if (isReadyToInstall) "v${upd.latestVersion} 安装包已就绪，点击下方按钮立即安装" else ""
                        },
                        color = when {
                            isFailed -> Color(0xFFFCA5A5)
                            isReadyToInstall -> Color(0xFF34D399)
                            else -> TvAccentBlue
                        },
                        fontSize = 12.5.sp,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                    if (uiState.isDownloadingUpdate || isReadyToInstall) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(7.dp)
                                .clip(Shape10)
                                .background(Color(0x22FFFFFF))
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxHeight()
                                    .fillMaxWidth((uiState.updateDownloadPercent / 100f).coerceIn(0.04f, 1f))
                                    .clip(Shape10)
                                    .background(
                                        Brush.horizontalGradient(
                                            colors = listOf(Color(0xFF38BDF8), Color(0xFF34D399))
                                        )
                                    )
                            )
                        }
                    }
                }
            }

            Spacer(Modifier.height(22.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                TvFocusCard(
                    onClick = { if (!uiState.isDownloadingUpdate) onDownloadOrInstall() },
                    shape = CircleShape,
                    containerColor = Color(0xFF0EA5E9),
                    focusedColor = Color.White,
                    focusScale = 1.04f,
                    modifier = Modifier
                        .weight(1.35f)
                        .height(48.dp)
                        .focusRequester(installFocus)
                ) { isFocused ->
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier.fillMaxSize()
                    ) {
                        Text(
                            text = primaryLabel,
                            color = if (isFocused) TvBgDeep else Color.White,
                            fontSize = 14.5.sp,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1
                        )
                    }
                }

                TvFocusCard(
                    onClick = onDismiss,
                    shape = CircleShape,
                    containerColor = Color(0x18FFFFFF),
                    focusedColor = Color(0xFF334155),
                    focusScale = 1.04f,
                    modifier = Modifier
                        .weight(0.85f)
                        .height(48.dp)
                ) { isFocused ->
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier.fillMaxSize()
                    ) {
                        Text(
                            text = if (uiState.isDownloadingUpdate) "后台下载" else "稍后再说",
                            color = if (isFocused) Color.White else Color(0xCCFFFFFF),
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold,
                            maxLines = 1
                        )
                    }
                }
            }
        }
    }
}

private data class FmCategoryPalette(
    val bg1: Color,
    val bg2: Color,
    val accent: Color
)

private fun fmCategoryPalette(category: String?): FmCategoryPalette = when (category) {
    "国家电台" -> FmCategoryPalette(Color(0xFF2D1622), Color(0xFF120C16), Color(0xFFFF453A))
    "音乐调频" -> FmCategoryPalette(Color(0xFF182442), Color(0xFF0E1220), Color(0xFF38BDF8))
    "经典怀旧" -> FmCategoryPalette(Color(0xFF302216), Color(0xFF14100D), Color(0xFFFF9F0A))
    "交通都市" -> FmCategoryPalette(Color(0xFF12292A), Color(0xFF0B1318), Color(0xFF30D158))
    "新闻财经" -> FmCategoryPalette(Color(0xFF162538), Color(0xFF0B111C), Color(0xFF64D2FF))
    "粤语港澳" -> FmCategoryPalette(Color(0xFF2A1936), Color(0xFF120D1B), Color(0xFFBF5AF2))
    "故事曲艺" -> FmCategoryPalette(Color(0xFF2B1F28), Color(0xFF130F16), Color(0xFFFF6482))
    else -> FmCategoryPalette(Color(0xFF182442), Color(0xFF0E1220), Color(0xFF38BDF8))
}

private enum class FmCoverMode { DOCK, PLAYER_DOCK, PLAYER }

private fun formatFmSleepMMSS(sec: Int): String {
    val m = sec / 60
    val s = sec % 60
    return String.format(Locale.US, "%02d:%02d", m, s)
}

@Composable
private fun FmWaveBars(
    isPlaying: Boolean,
    color: Color,
    barHeight: Dp = 20.dp,
    barCount: Int = 4,
    modifier: Modifier = Modifier
) {
    val phases = remember(barCount) {
        listOf(0.0f, 1.35f, 2.55f, 0.85f, 2.05f).take(barCount)
    }
    val eqPhase by rememberTvMotionPhase(active = isPlaying, periodMs = 920L)
    val widthDp = (barCount * 5 - 2).coerceAtLeast(10).dp
    Canvas(modifier = modifier.width(widthDp).height(barHeight)) {
        val gap = 2.2.dp.toPx()
        val barW = ((size.width - gap * (phases.size - 1)) / phases.size).coerceAtLeast(2.dp.toPx())
        val tick = eqPhase
        phases.forEachIndexed { idx, phase ->
            val hFrac = if (isPlaying) {
                val a = kotlin.math.sin((tick * 2f + phase).toDouble()).toFloat()
                val b = kotlin.math.cos((tick * 3f - phase * 0.7f).toDouble()).toFloat()
                (0.24f + 0.76f * kotlin.math.abs(a * 0.7f + b * 0.3f)).coerceIn(0.20f, 1.0f)
            } else {
                0.24f
            }
            val barH = size.height * hFrac
            val x = idx * (barW + gap)
            drawRoundRect(
                color = color,
                topLeft = Offset(x, size.height - barH),
                size = Size(barW, barH),
                cornerRadius = CornerRadius(barW / 2f, barW / 2f)
            )
        }
    }
}

@Composable
private fun FmTypographyCover(
    station: FmStation,
    palette: FmCategoryPalette,
    mode: FmCoverMode,
    isPlayingActive: Boolean = false,
    isPlayingAudio: Boolean = false,
    showRings: Boolean = true,
    modifier: Modifier = Modifier
) {
    val hasFreqBand = station.frequencyMhz != null || station.frequencyLabel.startsWith("AM", ignoreCase = true)
    val mainText = remember(station) {
        val mhz = station.frequencyMhz
        when {
            mhz != null -> String.format(Locale.US, "%.1f", mhz)
            station.frequencyLabel.startsWith("AM", ignoreCase = true) ->
                station.frequencyLabel.replace("AM", "", ignoreCase = true).trim()
            else -> ""
        }
    }
    val numSize = when (mode) {
        FmCoverMode.PLAYER -> 46.sp
        FmCoverMode.PLAYER_DOCK -> 24.sp
        FmCoverMode.DOCK -> 30.sp
    }

    Box(
        modifier = modifier
            .background(
                Brush.linearGradient(
                    colors = listOf(palette.bg1, palette.bg2)
                )
            )
            .clipToBounds()
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .drawWithCache {
                    val glowCenter = Offset(size.width * 0.28f, size.height * 0.16f)
                    val glowRadius = size.maxDimension * 0.72f
                    val glowBrush = Brush.radialGradient(
                        colors = listOf(
                            palette.accent.copy(alpha = 0.42f),
                            palette.accent.copy(alpha = 0.12f),
                            Color.Transparent
                        ),
                        center = glowCenter,
                        radius = glowRadius
                    )
                    val center = Offset(size.width / 2f, size.height / 2f)
                    val rBase = size.minDimension / 2f
                    val r1 = rBase * 0.45f
                    val r2 = rBase * 0.70f
                    val r3 = rBase * 0.92f
                    val stroke1 = Stroke(width = 1.dp.toPx())
                    val stroke2 = Stroke(width = 0.9.dp.toPx())
                    val stroke3 = Stroke(width = 0.8.dp.toPx())
                    val c1 = Color.White.copy(alpha = 0.08f)
                    val c2 = Color.White.copy(alpha = 0.07f)
                    val c3 = Color.White.copy(alpha = 0.055f)
                    onDrawBehind {
                        drawCircle(brush = glowBrush, radius = glowRadius, center = glowCenter)
                        if (showRings) {
                            drawCircle(color = c1, radius = r1, center = center, style = stroke1)
                            drawCircle(color = c2, radius = r2, center = center, style = stroke2)
                            drawCircle(color = c3, radius = r3, center = center, style = stroke3)
                        }
                    }
                }
        )

        if (mode == FmCoverMode.DOCK && isPlayingActive) {
            FmWaveBars(
                isPlaying = isPlayingAudio,
                color = palette.accent,
                barHeight = 11.dp,
                barCount = 4,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(top = 10.dp, end = 10.dp)
            )
        }

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = if (mode == FmCoverMode.PLAYER) Arrangement.Center else Arrangement.SpaceBetween,
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 12.dp, vertical = if (mode == FmCoverMode.PLAYER) 12.dp else 13.dp)
        ) {
            if (mode != FmCoverMode.PLAYER) {
                Spacer(Modifier.height(1.dp))
            }
            if (hasFreqBand) {
                Text(
                    text = mainText,
                    color = Color.White.copy(alpha = 0.96f),
                    fontSize = numSize,
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily.Monospace,
                    letterSpacing = (-1.2).sp,
                    maxLines = 1
                )
            } else {
                Canvas(
                    modifier = Modifier
                        .width(if (mode == FmCoverMode.PLAYER) 68.dp else 48.dp)
                        .height(if (mode == FmCoverMode.PLAYER) 32.dp else 22.dp)
                ) {
                    val ratios = floatArrayOf(0.32f, 0.56f, 0.82f, 1.0f, 0.82f, 0.56f, 0.32f)
                    val gap = 3.dp.toPx()
                    val barW = ((size.width - gap * (ratios.size - 1)) / ratios.size).coerceAtLeast(2.dp.toPx())
                    val midY = size.height / 2f
                    ratios.forEachIndexed { idx, r ->
                        val bh = size.height * r
                        val x = idx * (barW + gap)
                        val isCenter = idx in 2..4
                        drawRoundRect(
                            color = if (isCenter) palette.accent.copy(alpha = 0.92f) else Color.White.copy(alpha = 0.72f),
                            topLeft = Offset(x, midY - bh / 2f),
                            size = Size(barW, bh),
                            cornerRadius = CornerRadius(barW / 2f, barW / 2f)
                        )
                    }
                }
            }
            if (mode != FmCoverMode.PLAYER) {
                Text(
                    text = station.name,
                    color = Color.White.copy(alpha = if (hasFreqBand) 0.86f else 0.94f),
                    fontSize = when {
                        mode == FmCoverMode.PLAYER_DOCK -> 11.5.sp
                        hasFreqBand -> 12.5.sp
                        else -> 13.5.sp
                    },
                    fontWeight = if (hasFreqBand) FontWeight.SemiBold else FontWeight.Bold,
                    lineHeight = if (hasFreqBand) 16.sp else 17.5.sp,
                    maxLines = if (hasFreqBand) 1 else 2,
                    overflow = TextOverflow.Ellipsis,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}

@Composable
private fun FmBraunTuner(
    station: FmStation,
    accent: Color,
    isPlaying: Boolean = false,
    modifier: Modifier = Modifier
) {
    val targetNeedleNorm = remember(station) {
        val mhz = station.frequencyMhz
        if (mhz != null) {
            ((mhz - 87.0f) / (108.5f - 87.0f)).coerceIn(0.02f, 0.98f)
        } else {
            0.5f
        }
    }
    val animatedNeedle by animateFloatAsState(
        targetValue = targetNeedleNorm,
        animationSpec = spring(dampingRatio = 0.78f, stiffness = 240f),
        label = "fmBraunNeedle"
    )
    val animatedAccent by animateColorAsState(
        targetValue = accent,
        animationSpec = tween(360),
        label = "fmBraunAccent"
    )
    val wavePhase by rememberTvMotionPhase(
        active = isPlaying && station.frequencyMhz == null,
        periodMs = 2400L
    )

    Column(modifier = modifier) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(46.dp)
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val w = size.width
                val h = size.height
                val padX = 6.dp.toPx()
                val spanW = (w - padX * 2).coerceAtLeast(1f)

                if (station.frequencyMhz == null) {
                    val midY = h * 0.50f
                    drawLine(
                        brush = Brush.horizontalGradient(
                            colors = listOf(
                                Color.Transparent,
                                Color.White.copy(alpha = 0.14f),
                                animatedAccent.copy(alpha = 0.30f),
                                Color.White.copy(alpha = 0.14f),
                                Color.Transparent
                            )
                        ),
                        start = Offset(padX, midY),
                        end = Offset(w - padX, midY),
                        strokeWidth = 1.dp.toPx()
                    )

                    val barCount = 45
                    val barStep = spanW / barCount
                    val barW = (barStep * 0.44f).coerceIn(2.dp.toPx(), 4.dp.toPx())
                    val maxHalfH = h * 0.42f
                    val minHalfH = 2.dp.toPx()

                    for (i in 0 until barCount) {
                        val norm = (i.toFloat() / (barCount - 1)) * 2f - 1f
                        val env = kotlin.math.exp((-norm * norm * 3.2).toDouble()).toFloat()
                        val staticPattern = 0.45f + 0.55f * kotlin.math.abs(
                            kotlin.math.sin((i * 0.62f).toDouble()).toFloat()
                        )
                        val motion = if (isPlaying) {
                            val w1 = kotlin.math.sin((wavePhase * 2f + i * 0.45f).toDouble()).toFloat()
                            val w2 = kotlin.math.cos((wavePhase * 3f - i * 0.30f).toDouble()).toFloat()
                            0.42f + 0.58f * kotlin.math.abs(w1 * 0.65f + w2 * 0.35f)
                        } else {
                            staticPattern
                        }
                        val halfH = (minHalfH + (maxHalfH - minHalfH) * env * motion).coerceAtMost(maxHalfH)
                        val x = padX + i * barStep + (barStep - barW) * 0.5f
                        val centerProximity = (1f - kotlin.math.abs(norm)).coerceIn(0f, 1f)
                        val barColor = if (centerProximity > 0.35f) {
                            animatedAccent.copy(alpha = (0.36f + centerProximity * 0.58f).coerceAtMost(0.95f))
                        } else {
                            Color.White.copy(alpha = 0.18f + centerProximity * 0.25f)
                        }
                        drawRoundRect(
                            color = barColor,
                            topLeft = Offset(x, midY - halfH),
                            size = Size(barW, halfH * 2f),
                            cornerRadius = CornerRadius(barW / 2f, barW / 2f)
                        )
                    }
                } else {
                    val baseY = h * 0.80f
                    val needleX = padX + spanW * animatedNeedle

                    // Illuminated tuning rail baseline
                    drawLine(
                        color = Color.White.copy(alpha = 0.12f),
                        start = Offset(padX, baseY),
                        end = Offset(w - padX, baseY),
                        strokeWidth = 1.dp.toPx()
                    )
                    drawLine(
                        brush = Brush.horizontalGradient(
                            colors = listOf(
                                Color.Transparent,
                                animatedAccent.copy(alpha = 0.55f),
                                Color.Transparent
                            ),
                            startX = (needleX - spanW * 0.18f).coerceAtLeast(0f),
                            endX = (needleX + spanW * 0.18f).coerceAtMost(w)
                        ),
                        start = Offset(padX, baseY),
                        end = Offset(w - padX, baseY),
                        strokeWidth = 1.6.dp.toPx()
                    )

                    val totalSteps = 86 // 0.25 MHz fine ticks across 87.0..108.5
                    for (i in 0..totalSteps) {
                        val freq = 87.0f + i * 0.25f
                        val ratio = (freq - 87.0f) / (108.5f - 87.0f)
                        val x = padX + spanW * ratio
                        val isWhole = kotlin.math.abs(freq - freq.roundToInt()) < 0.01f
                        val isHalf = kotlin.math.abs((freq * 2f) - (freq * 2f).roundToInt()) < 0.01f && !isWhole
                        val isMajor = isWhole && freq.roundToInt() % 2 == 0
                        val prox = (1f - (kotlin.math.abs(x - needleX) / (spanW * 0.09f))).coerceIn(0f, 1f)
                        val topY = when {
                            isMajor -> h * 0.24f - prox * 4.dp.toPx()
                            isWhole -> h * 0.40f - prox * 3.dp.toPx()
                            isHalf -> h * 0.54f - prox * 2.dp.toPx()
                            else -> h * 0.64f
                        }
                        val baseAlpha = when {
                            isMajor -> 0.46f
                            isWhole -> 0.28f
                            isHalf -> 0.18f
                            else -> 0.10f
                        }
                        val tickColor = if (prox > 0.15f) {
                            animatedAccent.copy(alpha = (baseAlpha + prox * 0.5f).coerceAtMost(0.95f))
                        } else {
                            Color.White.copy(alpha = baseAlpha)
                        }
                        drawLine(
                            color = tickColor,
                            start = Offset(x, topY),
                            end = Offset(x, baseY),
                            strokeWidth = if (isMajor || prox > 0.4f) 1.4.dp.toPx() else 1.dp.toPx()
                        )
                    }

                    // Glowing tuning cursor needle
                    drawLine(
                        color = animatedAccent.copy(alpha = 0.30f),
                        start = Offset(needleX, h * 0.08f),
                        end = Offset(needleX, h * 0.92f),
                        strokeWidth = 8.dp.toPx(),
                        cap = StrokeCap.Round
                    )
                    drawLine(
                        color = animatedAccent,
                        start = Offset(needleX, h * 0.08f),
                        end = Offset(needleX, h * 0.92f),
                        strokeWidth = 2.4.dp.toPx(),
                        cap = StrokeCap.Round
                    )
                    drawCircle(
                        color = Color.White,
                        radius = 3.5.dp.toPx(),
                        center = Offset(needleX, h * 0.10f)
                    )
                }
            }
        }

        if (station.frequencyMhz == null) {
            Text(
                text = if (station.frequencyLabel.startsWith("AM", ignoreCase = true)) {
                    "AM 中波频段 · ${station.frequencyLabel}"
                } else {
                    "数字高清音频流"
                },
                color = Color.White.copy(alpha = 0.48f),
                fontSize = 11.5.sp,
                fontWeight = FontWeight.Medium,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        } else {
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 4.dp)
            ) {
                listOf("88", "92", "96", "100", "104", "108 MHz").forEach { mark ->
                    Text(
                        text = mark,
                        color = Color.White.copy(alpha = 0.48f),
                        fontSize = 12.sp,
                        fontFamily = FontFamily.Monospace,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }
    }
}

@Composable
private fun FmDockWall(
    stations: List<FmStation>,
    selectedIdx: Int,
    activeStationId: String?,
    isPlayingAudio: Boolean,
    cardWidth: Dp,
    cardHeight: Dp,
    coverMode: FmCoverMode,
    startPadding: Dp = 36.dp,
    onSelectIndex: (Int) -> Unit,
    onActivateStation: (Int, FmStation) -> Unit,
    entryFocusRequester: FocusRequester? = null,
    onMoveUp: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val stageHeight = cardHeight + 24.dp
    val cardShape = RoundedCornerShape(14.dp)

    AppleDockCarousel(
        items = stations,
        selectedIndex = selectedIdx,
        cardWidth = cardWidth,
        cardHeight = cardHeight,
        stageHeight = stageHeight,
        startPadding = startPadding,
        itemSpacing = 16.dp,
        spec = FmAppleDockSpec,
        looping = false,
        itemKey = { it.id },
        focusRequester = entryFocusRequester,
        onMoveUp = onMoveUp,
        modifier = modifier,
        onSelectSettled = { realIdx, _ ->
            onSelectIndex(realIdx)
        },
        onActivate = { realIdx, station ->
            onSelectIndex(realIdx)
            onActivateStation(realIdx, station)
        }
    ) { station, _, isActive, isDockFocused ->
        val pal = remember(station.category) { fmCategoryPalette(station.category) }
        val isPlayingThis = activeStationId == station.id
        val isFocusedCard = isActive && isDockFocused
        val borderWidth = when {
            isFocusedCard -> 2.dp
            isPlayingThis -> 1.5.dp
            else -> 1.dp
        }
        val borderColor = when {
            isFocusedCard -> Color.White
            isPlayingThis -> pal.accent
            isActive -> Color(0x55FFFFFF)
            else -> Color(0x20FFFFFF)
        }

        Box(
            modifier = Modifier
                .fillMaxSize()
                .clip(cardShape)
                .border(
                    width = borderWidth,
                    color = borderColor,
                    shape = cardShape
                )
        ) {
            FmTypographyCover(
                station = station,
                palette = pal,
                mode = coverMode,
                isPlayingActive = isPlayingThis,
                isPlayingAudio = isPlayingAudio,
                showRings = isFocusedCard || isPlayingThis,
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}

@Composable
private fun FmRadioScreen(
    uiState: OpenTvUiState,
    playerState: PlayerUiState,
    viewModel: OpenTvViewModel,
    fmTopSearchFocus: FocusRequester
) {
    val metrics = LocalTvMetrics.current
    val fmEntryFocus = LocalContentFocusRequester.current
    val fmCategoryFocus = remember { FocusRequester() }
    val fmControlsFocus = remember { FocusRequester() }
    val categories = remember(uiState.fmLocalProvince) {
        if (uiState.fmLocalProvince.isNotBlank()) {
            listOf("全部", OpenTvRepository.FM_LOCAL_CATEGORY) + OpenTvRepository.FM_CATEGORIES.drop(1)
        } else {
            OpenTvRepository.FM_CATEGORIES
        }
    }

    val filteredStations = remember(
        uiState.fmStations,
        uiState.fmLocalStations,
        uiState.fmOnlineStations,
        uiState.fmCategory,
        uiState.fmQuery,
        uiState.fmFavoriteIds,
        uiState.fmLocalProvince
    ) {
        viewModel.filteredFmStations()
    }

    val activeStation = uiState.activeFmStation
    var selectedDockIdx by remember { mutableIntStateOf(0) }

    LaunchedEffect(uiState.fmCategory, uiState.fmQuery, filteredStations.size, activeStation?.id) {
        if (filteredStations.isEmpty()) {
            selectedDockIdx = 0
        } else {
            val activeIdx = activeStation?.let { act -> filteredStations.indexOfFirst { it.id == act.id } } ?: -1
            selectedDockIdx = when {
                activeIdx >= 0 -> activeIdx
                selectedDockIdx in filteredStations.indices -> selectedDockIdx
                else -> {
                    val shIdx = filteredStations.indexOfFirst { it.id == "sh-101" }
                    if (shIdx >= 0) shIdx else (filteredStations.size / 2).coerceIn(0, filteredStations.lastIndex)
                }
            }
        }
    }

    val heroStation = remember(filteredStations, selectedDockIdx, activeStation, uiState.fmStations) {
        filteredStations.getOrNull(selectedDockIdx)
            ?: activeStation
            ?: uiState.fmStations.firstOrNull()
    }
    LaunchedEffect(heroStation?.id) {
        viewModel.updateFmHeroStationId(heroStation?.id)
    }
    val heroPalette = remember(heroStation?.category) { fmCategoryPalette(heroStation?.category) }
    val ambientAccent by animateColorAsState(
        targetValue = heroPalette.accent,
        animationSpec = tween(600),
        label = "fmAmbientGlow"
    )
    val ambientBg1 by animateColorAsState(
        targetValue = heroPalette.bg1,
        animationSpec = tween(600),
        label = "fmAmbientBg1"
    )

    val isHeroActive = heroStation != null && activeStation?.id == heroStation.id
    val isHeroPlaying = isHeroActive && playerState.isPlaying
    val isHeroBuffering = isHeroActive && playerState.isBuffering
    val isHeroFav = heroStation != null && heroStation.id in uiState.fmFavoriteIds
    val heroRoutes = heroStation?.allRoutes ?: emptyList()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(Color(0xFF080C15), Color(0xFF05070D))
                )
            )
    ) {
        // Serene full-bleed ambient radio atmosphere
        Box(
            modifier = Modifier
                .fillMaxSize()
                .drawBehind {
                    val leftBloom = Offset(size.width * 0.24f, size.height * 0.30f)
                    drawCircle(
                        brush = Brush.radialGradient(
                            colors = listOf(
                                ambientBg1.copy(alpha = 0.55f),
                                ambientAccent.copy(alpha = 0.12f),
                                Color.Transparent
                            ),
                            center = leftBloom,
                            radius = size.width * 0.48f
                        ),
                        radius = size.width * 0.48f,
                        center = leftBloom
                    )
                    val rightBloom = Offset(size.width * 0.78f, size.height * 0.24f)
                    drawCircle(
                        brush = Brush.radialGradient(
                            colors = listOf(
                                ambientAccent.copy(alpha = 0.20f),
                                ambientAccent.copy(alpha = 0.05f),
                                Color.Transparent
                            ),
                            center = rightBloom,
                            radius = size.width * 0.44f
                        ),
                        radius = size.width * 0.44f,
                        center = rightBloom
                    )
                }
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = metrics.headerHeight + 4.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = metrics.horizontalPadding, vertical = 4.dp)
            ) {
                TvSilkySegmentedPillBar(
                    items = categories,
                    selectedItem = uiState.fmCategory,
                    labelProvider = { cat ->
                        when {
                            cat == OpenTvRepository.FM_LOCAL_CATEGORY && uiState.fmLocalProvince.isNotBlank() ->
                                "${uiState.fmLocalProvince}本地"
                            cat == "收藏" && uiState.fmFavoriteIds.isNotEmpty() ->
                                "收藏 (${uiState.fmFavoriteIds.size})"
                            else -> cat
                        }
                    },
                    onSelect = { viewModel.selectFmCategory(it) },
                    accentColor = Color.White,
                    useSolidAccentPill = true,
                    scrollable = true,
                    selectedItemFocusRequester = fmCategoryFocus,
                    onMoveUp = { viewModel.requestTopNavFocus() },
                    onMoveDown = {
                        if (heroStation != null) {
                            runCatching { fmControlsFocus.requestFocus() }
                        } else if (filteredStations.isNotEmpty() && fmEntryFocus != null) {
                            runCatching { fmEntryFocus.requestFocus() }
                        }
                    }
                )
            }

            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(horizontal = metrics.horizontalPadding)
            ) {
                if (heroStation != null) {
                    FmRadio3DChassis(
                        station = heroStation,
                        accent = heroPalette.accent,
                        isPlaying = isHeroPlaying,
                        isBuffering = isHeroBuffering,
                        errorMessage = uiState.fmErrorMessage,
                        isCompact = metrics.isCompact
                    ) {
                        val primaryBtnH = if (metrics.isCompact) 38.dp else 40.dp
                        val secBtnSize = if (metrics.isCompact) 36.dp else 38.dp

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(if (metrics.isCompact) 8.dp else 10.dp),
                            modifier = Modifier.onPreviewKeyEvent { ev ->
                                if (ev.type == KeyEventType.KeyDown) {
                                    when (ev.key) {
                                        Key.DirectionUp -> {
                                            runCatching { fmCategoryFocus.requestFocus() }
                                            true
                                        }
                                        Key.DirectionDown -> {
                                            if (filteredStations.isNotEmpty() && fmEntryFocus != null) {
                                                runCatching { fmEntryFocus.requestFocus() }
                                                true
                                            } else false
                                        }
                                        else -> false
                                    }
                                } else false
                            }
                        ) {
                            TvFocusCard(
                                onClick = { viewModel.playFmPrevStation() },
                                shape = CircleShape,
                                containerColor = Color(0x24FFFFFF),
                                focusedColor = Color.White,
                                focusScale = 1.08f
                            ) { isFocused ->
                                Box(
                                    contentAlignment = Alignment.Center,
                                    modifier = Modifier.size(secBtnSize)
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.SkipPrevious,
                                        contentDescription = "上一台",
                                        tint = if (isFocused) Color(0xFF0A0E17) else Color.White,
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                            }

                            TvFocusCard(
                                onClick = {
                                    if (isHeroActive) viewModel.toggleFmPlayPause()
                                    else viewModel.playFmStation(heroStation)
                                },
                                shape = CircleShape,
                                containerColor = if (isHeroPlaying) Color(0xFFFFB443) else Color.White,
                                focusedColor = Color.White,
                                focusScale = 1.07f,
                                modifier = Modifier.focusRequester(fmControlsFocus)
                            ) { _ ->
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                                    modifier = Modifier
                                        .height(primaryBtnH)
                                        .padding(horizontal = if (metrics.isCompact) 16.dp else 20.dp)
                                ) {
                                    if (isHeroBuffering) {
                                        CinemaFluidSpinner(size = 15.dp, accentColor = Color(0xFF0A0E17))
                                    } else {
                                        Icon(
                                            imageVector = if (isHeroPlaying) Icons.Rounded.Pause else Icons.Rounded.PlayArrow,
                                            contentDescription = null,
                                            tint = Color(0xFF0A0E17),
                                            modifier = Modifier.size(20.dp)
                                        )
                                    }
                                    Text(
                                        text = when {
                                            isHeroBuffering -> "缓冲中"
                                            isHeroPlaying -> "暂停"
                                            else -> "收听"
                                        },
                                        color = Color(0xFF0A0E17),
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }

                            TvFocusCard(
                                onClick = { viewModel.playFmNextStation() },
                                shape = CircleShape,
                                containerColor = Color(0x24FFFFFF),
                                focusedColor = Color.White,
                                focusScale = 1.08f
                            ) { isFocused ->
                                Box(
                                    contentAlignment = Alignment.Center,
                                    modifier = Modifier.size(secBtnSize)
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.SkipNext,
                                        contentDescription = "下一台",
                                        tint = if (isFocused) Color(0xFF0A0E17) else Color.White,
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                            }

                            TvFocusCard(
                                onClick = { viewModel.toggleFmFavorite(heroStation) },
                                shape = CircleShape,
                                containerColor = if (isHeroFav) Color(0x36FF453A) else Color(0x22FFFFFF),
                                focusedColor = Color.White,
                                selected = isHeroFav,
                                focusScale = 1.08f
                            ) { isFocused ->
                                Box(
                                    contentAlignment = Alignment.Center,
                                    modifier = Modifier.size(secBtnSize)
                                ) {
                                    Icon(
                                        imageVector = if (isHeroFav) Icons.Rounded.Favorite else Icons.Rounded.FavoriteBorder,
                                        contentDescription = if (isHeroFav) "取消收藏" else "收藏",
                                        tint = when {
                                            isFocused -> if (isHeroFav) Color(0xFFFF453A) else Color(0xFF0A0E17)
                                            isHeroFav -> Color(0xFFFF453A)
                                            else -> Color(0xE8F5F7FA)
                                        },
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            }

                            FmSleepTimerPill(
                                sleepRemainingSecFlow = viewModel.fmSleepRemainingSec,
                                buttonHeight = secBtnSize,
                                onClick = { viewModel.cycleFmSleepTimer() }
                            )

                            if (heroRoutes.size > 1) {
                                val rIdx = if (isHeroActive) uiState.activeFmRouteIdx else 0
                                TvFocusCard(
                                    onClick = { viewModel.switchFmRoute(heroStation) },
                                    shape = CircleShape,
                                    containerColor = Color(0x22FFFFFF),
                                    focusedColor = Color.White,
                                    focusScale = 1.06f
                                ) { isFocused ->
                                    Box(
                                        contentAlignment = Alignment.Center,
                                        modifier = Modifier
                                            .height(secBtnSize)
                                            .padding(horizontal = 12.dp)
                                    ) {
                                        Text(
                                            text = "线路 ${rIdx + 1}/${heroRoutes.size}",
                                            color = if (isFocused) Color(0xFF0A0E17) else Color(0xE8F5F7FA),
                                            fontSize = 12.sp,
                                            fontFamily = FontFamily.Monospace,
                                            fontWeight = FontWeight.SemiBold,
                                            maxLines = 1
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            Box(
                contentAlignment = Alignment.BottomCenter,
                modifier = Modifier.fillMaxWidth()
            ) {
                when {
                    uiState.isSearchingFm -> {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(if (metrics.isCompact) 128.dp else 142.dp)
                                .padding(bottom = 14.dp)
                        ) {
                            CinemaFluidSpinner(size = 32.dp, accentColor = Color(0xFF38BDF8))
                            Spacer(Modifier.height(10.dp))
                            Text(
                                text = "正在检索在线电台...",
                                color = Color(0x94F5F7FA),
                                fontSize = 13.5.sp
                            )
                        }
                    }

                    filteredStations.isEmpty() -> {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(if (metrics.isCompact) 128.dp else 142.dp)
                                .padding(bottom = 14.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.FavoriteBorder,
                                contentDescription = null,
                                tint = Color(0x55F5F7FA),
                                modifier = Modifier.size(32.dp)
                            )
                            Spacer(Modifier.height(10.dp))
                            Text(
                                text = if (uiState.fmCategory == "收藏") {
                                    "暂无收藏电台"
                                } else {
                                    "当前分类暂无电台"
                                },
                                color = Color(0x94F5F7FA),
                                fontSize = 13.5.sp,
                                textAlign = TextAlign.Center
                            )
                        }
                    }

                    uiState.drama.selectedDrama != null -> {
                    DramaDetailOverlay(
                        uiState = uiState,
                        viewModel = viewModel
                    )
                }

                else -> {
                        val dockCardWidth = if (metrics.isCompact) 152.dp else 172.dp
                        val dockCardHeight = if (metrics.isCompact) 96.dp else 108.dp
                        FmDockWall(
                            stations = filteredStations,
                            selectedIdx = selectedDockIdx.coerceIn(0, filteredStations.lastIndex),
                            activeStationId = activeStation?.id,
                            isPlayingAudio = playerState.isPlaying || playerState.isBuffering,
                            cardWidth = dockCardWidth,
                            cardHeight = dockCardHeight,
                            coverMode = FmCoverMode.DOCK,
                            startPadding = metrics.horizontalPadding,
                            onSelectIndex = { idx -> selectedDockIdx = idx },
                            onActivateStation = { idx, station ->
                                val alreadyActive = activeStation?.id == station.id
                                selectedDockIdx = idx
                                if (alreadyActive) {
                                    viewModel.toggleFmPlayPause()
                                } else {
                                    viewModel.playFmStation(station)
                                }
                            },
                            onMoveUp = {
                                runCatching { fmControlsFocus.requestFocus() }
                            },
                            entryFocusRequester = fmEntryFocus,
                            modifier = Modifier.padding(bottom = 14.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun FmSleepTimerPill(
    sleepRemainingSecFlow: StateFlow<Int>,
    buttonHeight: Dp,
    onClick: () -> Unit
) {
    val sleepSec by sleepRemainingSecFlow.collectAsState()
    val hasSleep = sleepSec > 0
    TvFocusCard(
        onClick = onClick,
        shape = CircleShape,
        containerColor = if (hasSleep) Color(0x2EFFFFFF) else Color(0x1AFFFFFF),
        focusedColor = Color.White,
        selected = hasSleep,
        focusScale = 1.08f
    ) { isFocused ->
        if (hasSleep) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                modifier = Modifier
                    .height(buttonHeight)
                    .padding(horizontal = 15.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.Bedtime,
                    contentDescription = "定时关闭",
                    tint = if (isFocused) Color(0xFF0A0E17) else Color(0xE8F5F7FA),
                    modifier = Modifier.size(18.dp)
                )
                Text(
                    text = formatFmSleepMMSS(sleepSec),
                    color = if (isFocused) Color(0xFF0A0E17) else Color(0xE8F5F7FA),
                    fontSize = 13.sp,
                    fontFamily = FontFamily.Monospace,
                    fontWeight = FontWeight.SemiBold
                )
            }
        } else {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier.size(buttonHeight)
            ) {
                Icon(
                    imageVector = Icons.Rounded.Bedtime,
                    contentDescription = "定时关闭",
                    tint = if (isFocused) Color(0xFF0A0E17) else Color(0xE8F5F7FA),
                    modifier = Modifier.size(19.dp)
                )
            }
        }
    }
}

@Composable
private fun FavoritesScreen(
    uiState: OpenTvUiState,
    playerState: PlayerUiState,
    viewModel: OpenTvViewModel
) {
    val metrics = LocalTvMetrics.current
    val entryFocus = LocalContentFocusRequester.current
    val filterFocus = remember { FocusRequester() }
    var selectedFilter by remember { mutableIntStateOf(0) } // 0=All, 1=Live, 2=VOD, 3=Drama, 4=FM

    val favLive = remember(uiState.channels, uiState.favoriteChannelIds) {
        uiState.channels.filter { it.id in uiState.favoriteChannelIds }
    }
    val favVod = uiState.vodFavorites
    val favDrama = uiState.drama.favorites
    val allFmStations = remember(uiState.fmStations, uiState.fmOnlineStations) {
        (uiState.fmStations + uiState.fmOnlineStations).distinctBy { it.id }
    }
    val favFm = remember(allFmStations, uiState.fmFavoriteIds) {
        allFmStations.filter { it.id in uiState.fmFavoriteIds }
    }

    val totalCount = favLive.size + favVod.size + favDrama.size + favFm.size

    LaunchedEffect(selectedFilter, totalCount, uiState.isTopNavFocused, uiState.contentFocusRequestToken) {
        if (!uiState.isTopNavFocused && totalCount > 0) {
            delay(90L)
            runCatching { entryFocus?.requestFocus() }
        } else if (!uiState.isTopNavFocused && totalCount == 0) {
            delay(90L)
            runCatching { filterFocus.requestFocus() }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(
                start = metrics.horizontalPadding,
                end = metrics.horizontalPadding,
                top = metrics.headerHeight + 10.dp,
                bottom = 16.dp
            )
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            listOf(
                Triple(0, "全部", totalCount),
                Triple(1, "电视直播", favLive.size),
                Triple(2, "影视电影", favVod.size),
                Triple(3, "短剧", favDrama.size),
                Triple(4, "在线 FM", favFm.size)
            ).forEach { (idx, label, count) ->
                val isSel = selectedFilter == idx
                LiveCategoryPill(
                    label = if (count > 0) "$label ($count)" else label,
                    selected = isSel,
                    onClick = { selectedFilter = idx },
                    modifier = (if (isSel) Modifier.focusRequester(filterFocus) else Modifier)
                        .onPreviewKeyEvent { ev ->
                            if (ev.type == KeyEventType.KeyDown) {
                                when (ev.key) {
                                    Key.DirectionDown -> {
                                        runCatching { entryFocus?.requestFocus() }
                                        true
                                    }
                                    Key.DirectionUp -> {
                                        viewModel.requestTopNavFocus()
                                        true
                                    }
                                    else -> false
                                }
                            } else false
                        }
                )
            }
        }

        Spacer(Modifier.height(14.dp))

        val showLive = selectedFilter == 0 || selectedFilter == 1
        val showVod = selectedFilter == 0 || selectedFilter == 2
        val showDrama = selectedFilter == 0 || selectedFilter == 3
        val showFm = selectedFilter == 0 || selectedFilter == 4

        val visibleCount = (if (showLive) favLive.size else 0) +
            (if (showVod) favVod.size else 0) +
            (if (showDrama) favDrama.size else 0) +
            (if (showFm) favFm.size else 0)

        if (visibleCount == 0) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        imageVector = Icons.Rounded.FavoriteBorder,
                        contentDescription = null,
                        tint = Color(0x66FFFFFF),
                        modifier = Modifier.size(44.dp)
                    )
                    Spacer(Modifier.height(12.dp))
                    Text(
                        text = when (selectedFilter) {
                            1 -> "暂无收藏的电视直播频道"
                            2 -> "暂无收藏的影视电影"
                            3 -> "暂无收藏的短剧"
                            4 -> "暂无收藏的 FM 电台"
                            else -> if (LocalInteractionMode.current.isTouchMode) {
                                "还没有任何收藏，可在直播、点播、短剧或 FM 页面点击或长按收藏"
                            } else {
                                "还没有任何收藏，可在直播、点播、短剧或 FM 页面点击或长按 OK 收藏"
                            }
                        },
                        color = TvTextSecondary,
                        fontSize = 14.sp
                    )
                    Spacer(Modifier.height(18.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        TvActionButton(
                            label = "去逛电视直播",
                            primary = true,
                            onClick = { viewModel.selectTab(NavTab.LIVE) },
                            modifier = if (entryFocus != null) Modifier.focusRequester(entryFocus) else Modifier
                        )
                        TvActionButton(
                            label = "去逛影视点播",
                            onClick = { viewModel.selectTab(NavTab.VOD) }
                        )
                        TvActionButton(
                            label = "去逛短剧",
                            onClick = { viewModel.selectTab(NavTab.DRAMA) }
                        )
                        TvActionButton(
                            label = "去听 FM 电台",
                            onClick = { viewModel.selectTab(NavTab.FM) }
                        )
                    }
                }
            }
        } else {
            val cols = if (metrics.isCompact) 3 else 4
            val firstFocusKey = remember(showVod, showDrama, showLive, showFm, favVod, favDrama, favLive, favFm) {
                when {
                    showVod && favVod.isNotEmpty() -> "fav_vod_${favVod.first().itemId}"
                    showDrama && favDrama.isNotEmpty() -> "fav_drama_${favDrama.first().seriesId}"
                    showLive && favLive.isNotEmpty() -> "fav_live_${favLive.first().id}"
                    showFm && favFm.isNotEmpty() -> "fav_fm_${favFm.first().id}"
                    else -> null
                }
            }
            LazyVerticalGrid(
                columns = GridCells.Fixed(cols),
                horizontalArrangement = Arrangement.spacedBy(14.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
                contentPadding = PaddingValues(bottom = 24.dp),
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ) {
                if (showVod) {
                    gridItems(favVod, key = { "fav_vod_${it.itemId}" }) { rec ->
                        val mod = if ("fav_vod_${rec.itemId}" == firstFocusKey && entryFocus != null) {
                            Modifier.focusRequester(entryFocus)
                        } else {
                            Modifier
                        }
                        TvFocusCard(
                            onClick = { viewModel.playFavoriteVod(rec) },
                            shape = Shape16,
                            containerColor = Color(0xDC0E1525),
                            focusedColor = Color(0xFFF8FAFC),
                            focusScale = 1.045f,
                            modifier = mod
                                .fillMaxWidth()
                                .height(112.dp)
                        ) { isFocused ->
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp),
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(11.dp)
                            ) {
                                TvPosterImage(
                                    url = rec.posterUrl,
                                    title = rec.title,
                                    maxDim = 240,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .width(62.dp)
                                        .fillMaxHeight()
                                        .clip(RoundedCornerShape(10.dp))
                                )
                                Column(
                                    verticalArrangement = Arrangement.SpaceBetween,
                                    modifier = Modifier
                                        .weight(1f)
                                        .fillMaxHeight()
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        Text(
                                            text = "影视电影",
                                            color = if (isFocused) Color(0xFFBE185D) else Color(0xFFF472B6),
                                            fontSize = 10.5.sp,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier
                                                .clip(RoundedCornerShape(5.dp))
                                                .background(if (isFocused) Color(0x1FBE185D) else Color(0x28F472B6))
                                                .padding(horizontal = 6.dp, vertical = 2.dp)
                                        )
                                        if (rec.year.isNotBlank()) {
                                            Text(
                                                text = rec.year,
                                                color = if (isFocused) Color(0xFF475569) else TvTextSecondary,
                                                fontSize = 10.5.sp
                                            )
                                        }
                                    }
                                    Text(
                                        text = rec.title,
                                        color = if (isFocused) TvBgDeep else Color.White,
                                        fontSize = 14.5.sp,
                                        fontWeight = FontWeight.Bold,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Text(
                                        text = "${rec.siteName}${if (rec.remarks.isNotBlank()) " · ${rec.remarks}" else " · 点击播放"}",
                                        color = if (isFocused) Color(0xFF334155) else TvTextSecondary,
                                        fontSize = 11.5.sp,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                            }
                        }
                    }
                }

                if (showDrama) {
                    gridItems(favDrama, key = { "fav_drama_${it.seriesId}" }) { rec ->
                        val watchedIdx = uiState.drama.watchHistory[rec.seriesId]
                        val mod = if ("fav_drama_${rec.seriesId}" == firstFocusKey && entryFocus != null) {
                            Modifier.focusRequester(entryFocus)
                        } else {
                            Modifier
                        }
                        TvFocusCard(
                            onClick = { viewModel.openFavoriteDrama(rec) },
                            shape = Shape16,
                            containerColor = Color(0xDC0E1525),
                            focusedColor = Color(0xFFF8FAFC),
                            focusScale = 1.045f,
                            modifier = mod
                                .fillMaxWidth()
                                .height(112.dp)
                        ) { isFocused ->
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp),
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(11.dp)
                            ) {
                                TvPosterImage(
                                    url = rec.coverUrl,
                                    title = rec.title,
                                    maxDim = 240,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .width(62.dp)
                                        .fillMaxHeight()
                                        .clip(RoundedCornerShape(10.dp))
                                )
                                Column(
                                    verticalArrangement = Arrangement.SpaceBetween,
                                    modifier = Modifier
                                        .weight(1f)
                                        .fillMaxHeight()
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        Text(
                                            text = rec.kind.ifBlank { "短剧" },
                                            color = if (isFocused) Color(0xFFBE185D) else TvAccentRose,
                                            fontSize = 10.5.sp,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier
                                                .clip(RoundedCornerShape(5.dp))
                                                .background(if (isFocused) Color(0x1FBE185D) else Color(0x28FB7185))
                                                .padding(horizontal = 6.dp, vertical = 2.dp)
                                        )
                                        val subCat = rec.category.takeIf { it.isNotBlank() && it != rec.kind }
                                        if (subCat != null) {
                                            Text(
                                                text = subCat,
                                                color = if (isFocused) Color(0xFF475569) else TvTextSecondary,
                                                fontSize = 10.5.sp,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                        }
                                    }
                                    Text(
                                        text = rec.title,
                                        color = if (isFocused) TvBgDeep else Color.White,
                                        fontSize = 14.5.sp,
                                        fontWeight = FontWeight.Bold,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Text(
                                        text = when {
                                            watchedIdx != null -> "已看到第${watchedIdx + 1}集 · 点击继续"
                                            rec.episodeCount > 0 -> "全${rec.episodeCount}集 · 点击观看"
                                            else -> "点击观看"
                                        },
                                        color = if (isFocused) Color(0xFF334155) else TvTextSecondary,
                                        fontSize = 11.5.sp,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                            }
                        }
                    }
                }

                if (showLive) {
                    gridItems(favLive, key = { "fav_live_${it.id}" }) { ch ->
                        val isPlayingThis = uiState.activeLiveChannel?.id == ch.id && playerState.errorMessage == null
                        val mod = if ("fav_live_${ch.id}" == firstFocusKey && entryFocus != null) {
                            Modifier.focusRequester(entryFocus)
                        } else {
                            Modifier
                        }
                        TvFocusCard(
                            onClick = { viewModel.playFavoriteLiveChannel(ch) },
                            shape = Shape16,
                            containerColor = Color(0xDC0E1525),
                            focusedColor = Color(0xFFF8FAFC),
                            focusScale = 1.045f,
                            modifier = mod
                                .fillMaxWidth()
                                .height(112.dp)
                        ) { isFocused ->
                            Column(
                                verticalArrangement = Arrangement.SpaceBetween,
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(14.dp)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        TvChannelLogo(
                                            url = ch.logoUrl,
                                            name = ch.name,
                                            height = 24.dp,
                                            maxWidth = 72.dp,
                                            onLightBackground = isFocused
                                        )
                                        Text(
                                            text = "电视直播",
                                            color = if (isFocused) Color(0xFF0369A1) else TvAccentBlue,
                                            fontSize = 10.5.sp,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier
                                                .clip(RoundedCornerShape(5.dp))
                                                .background(if (isFocused) Color(0x1F0369A1) else Color(0x2838BDF8))
                                                .padding(horizontal = 6.dp, vertical = 2.dp)
                                        )
                                    }
                                    if (isPlayingThis) {
                                        LiveSignalBars(
                                            color = if (isFocused) Color(0xFF0369A1) else TvAccentBlue,
                                            animated = true,
                                            modifier = Modifier.size(width = 14.dp, height = 11.dp)
                                        )
                                    }
                                }
                                Text(
                                    text = ch.name,
                                    color = if (isFocused) TvBgDeep else Color.White,
                                    fontSize = 15.5.sp,
                                    fontWeight = FontWeight.Bold,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = "${ch.category} · ${ch.routes.size} 路信号 · 点击观看",
                                    color = if (isFocused) Color(0xFF334155) else TvTextSecondary,
                                    fontSize = 11.5.sp,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                    }
                }

                if (showFm) {
                    gridItems(favFm, key = { "fav_fm_${it.id}" }) { station ->
                        val pal = remember(station.category) { fmCategoryPalette(station.category) }
                        val isPlayingThis = uiState.activeFmStation?.id == station.id
                        val mod = if ("fav_fm_${station.id}" == firstFocusKey && entryFocus != null) {
                            Modifier.focusRequester(entryFocus)
                        } else {
                            Modifier
                        }
                        TvFocusCard(
                            onClick = { viewModel.playFavoriteFmStation(station) },
                            shape = Shape16,
                            containerColor = Color(0xDC0E1525),
                            focusedColor = Color(0xFFF8FAFC),
                            focusScale = 1.045f,
                            modifier = mod
                                .fillMaxWidth()
                                .height(112.dp)
                        ) { isFocused ->
                            Column(
                                verticalArrangement = Arrangement.SpaceBetween,
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(14.dp)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        Text(
                                            text = "FM 电台",
                                            color = if (isFocused) Color(0xFFB45309) else pal.accent,
                                            fontSize = 10.5.sp,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier
                                                .clip(RoundedCornerShape(5.dp))
                                                .background(if (isFocused) Color(0x1FB45309) else pal.accent.copy(alpha = 0.22f))
                                                .padding(horizontal = 6.dp, vertical = 2.dp)
                                        )
                                        Text(
                                            text = station.frequencyLabel,
                                            color = if (isFocused) Color(0xFF475569) else TvTextSecondary,
                                            fontSize = 11.sp,
                                            fontFamily = FontFamily.Monospace,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                    if (isPlayingThis) {
                                        FmWaveBars(
                                            isPlaying = playerState.isPlaying || playerState.isBuffering,
                                            color = if (isFocused) Color(0xFFB45309) else pal.accent,
                                            barHeight = 11.dp,
                                            barCount = 4
                                        )
                                    }
                                }
                                Text(
                                    text = station.name,
                                    color = if (isFocused) TvBgDeep else Color.White,
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = "${station.region} · ${station.category} · 点击收听",
                                    color = if (isFocused) Color(0xFF334155) else TvTextSecondary,
                                    fontSize = 11.5.sp,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SettingsScreen(
    uiState: OpenTvUiState,
    viewModel: OpenTvViewModel,
    onOpenExternalUrl: (String) -> Unit,
    onInstallApk: (String) -> Unit
) {
    val metrics = LocalTvMetrics.current
    Row(
        horizontalArrangement = Arrangement.spacedBy(24.dp),
        modifier = Modifier
            .fillMaxSize()
            .padding(
                start = metrics.horizontalPadding,
                end = metrics.horizontalPadding,
                top = metrics.headerHeight + 10.dp,
                bottom = 18.dp
            )
    ) {

        Column(
            verticalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier
                .width(230.dp)
                .fillMaxHeight()
        ) {
            val settingsEntryFocus = LocalContentFocusRequester.current
            SettingsCategory.entries.forEach { cat ->
                val active = uiState.settingsCategory == cat
                val isFirst = cat == SettingsCategory.PLAYBACK
                TvFocusCard(
                    onClick = { viewModel.selectSettingsCategory(cat) },
                    shape = Shape16,
                    containerColor = if (active) Color(0x2838BDF8) else Color(0x0EFFFFFF),
                    focusedColor = Color.White,
                    selected = active,
                    focusScale = 1.03f,
                    modifier = Modifier
                        .fillMaxWidth()
                        .then(
                            if (isFirst) {
                                Modifier
                                    .let { if (settingsEntryFocus != null) it.focusRequester(settingsEntryFocus) else it }
                                    .onPreviewKeyEvent { ev ->
                                        if (ev.type == KeyEventType.KeyDown && ev.key == Key.DirectionUp) {
                                            viewModel.requestTopNavFocus()
                                            true
                                        } else false
                                    }
                            } else {
                                Modifier
                            }
                        )
                ) { isFocused ->
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 14.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = cat.label,
                                color = if (isFocused) TvBgDeep else Color.White,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold
                            )
                            if (cat == SettingsCategory.SYSTEM && uiState.updateInfo?.hasUpdate == true) {
                                Box(
                                    modifier = Modifier
                                        .size(8.dp)
                                        .clip(CircleShape)
                                        .background(if (isFocused) Color(0xFF0284C7) else TvAccentBlue)
                                )
                            }
                        }
                        Spacer(Modifier.height(3.dp))
                        Text(
                            text = cat.subtitle,
                            color = if (isFocused) Color(0xFF334155) else TvTextSecondary,
                            fontSize = 12.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
        }

        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight()
        ) {
            when (uiState.settingsCategory) {
                SettingsCategory.PLAYBACK -> SettingsPlaybackPane(uiState = uiState, viewModel = viewModel)
                SettingsCategory.SOURCES -> SettingsCloudSourcesPane(uiState = uiState, viewModel = viewModel)
                SettingsCategory.PARENTAL -> SettingsParentalPane(uiState = uiState, viewModel = viewModel)
                SettingsCategory.SYSTEM -> SettingsSystemPane(
                    uiState = uiState,
                    viewModel = viewModel,
                    onInstallApk = onInstallApk
                )
            }
        }
    }
}

@Composable
private fun SettingsPlaybackPane(
    uiState: OpenTvUiState,
    viewModel: OpenTvViewModel
) {
    val s = uiState.settings
    val interactionMode = LocalInteractionMode.current
    Column(
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(end = 6.dp, bottom = 28.dp)
    ) {
        SettingsGroupCard(title = "设备与交互模式") {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "交互模式：${s.interactionMode.label}",
                        color = Color.White,
                        fontSize = 14.5.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(Modifier.height(3.dp))
                    Text(
                        text = "当前生效：${if (interactionMode.isTouchMode) "平板触控模式（全屏手势 · 亮度音量滑动 · 锁屏防误触 · 画中画）" else "电视遥控模式（DPAD 焦点导航 · 遥控器快捷按键）"}",
                        color = TvAccentBlue,
                        fontSize = 12.sp
                    )
                }
                Spacer(Modifier.width(12.dp))
                TvSilkySegmentedPillBar(
                    items = com.opentv.app.model.InteractionModePreference.entries,
                    selectedItem = s.interactionMode,
                    labelProvider = { it.shortLabel },
                    onSelect = { pref ->
                        viewModel.updateSettings(s.copy(interactionMode = pref))
                        viewModel.showToast("已切换交互模式：${pref.label}")
                    }
                )
            }
        }
        SettingsGroupCard(title = "GPU 实时画质增强（AI 超清锐化 · CAS）") {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "画质增强：${s.videoEnhanceMode.label}",
                        color = Color.White,
                        fontSize = 14.5.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(Modifier.height(3.dp))
                    Text(
                        text = "基于 GPU 着色器实时对比度自适应锐化，有效提升 1080P/720P 源细节通透度且无白边伪影",
                        color = TvTextSecondary,
                        fontSize = 12.sp
                    )
                }
                Spacer(Modifier.width(12.dp))
                TvSilkySegmentedPillBar(
                    items = com.opentv.app.model.VideoEnhanceMode.entries,
                    selectedItem = s.videoEnhanceMode,
                    labelProvider = { it.shortLabel },
                    onSelect = { mode ->
                        viewModel.updateSettings(s.copy(videoEnhanceMode = mode))
                        viewModel.showToast("画质增强：${mode.label}")
                    }
                )
            }
        }
        SettingsToggleRow(
            title = "默认锁定最高画质 (4K / 1080P)",
            subtitle = "开启后自动优先锁定多码率流中的最高清晰度轨道",
            enabled = s.highestQuality,
            onToggle = { viewModel.updateSettings(s.copy(highestQuality = !s.highestQuality)) }
        )
        SettingsToggleRow(
            title = "跨频道音量均衡 (Loudness Balance)",
            subtitle = "自动平抑不同直播台之间的音量落差，夜间看电视不突兀",
            enabled = s.loudnessBalance,
            onToggle = { viewModel.updateSettings(s.copy(loudnessBalance = !s.loudnessBalance)) }
        )
        SettingsToggleRow(
            title = "直播卡顿 / 死链 9 秒自动切线",
            subtitle = "当前直播节点长时间缓冲或连接失败时自动切换下一条线路",
            enabled = s.autoFailover,
            onToggle = { viewModel.updateSettings(s.copy(autoFailover = !s.autoFailover)) }
        )
        SettingsToggleRow(
            title = "直播右上角常驻简洁时钟",
            subtitle = "全屏看直播时在右上角显示柔和半透明时钟，呼出菜单自动避让",
            enabled = s.alwaysOnClock,
            onToggle = { viewModel.updateSettings(s.copy(alwaysOnClock = !s.alwaysOnClock)) }
        )
        SettingsToggleRow(
            title = "点播剧集自动连播下一集",
            subtitle = "电视剧、动漫本集播放完毕后无缝续播下一集",
            enabled = s.autoPlayNextEpisode,
            onToggle = { viewModel.updateSettings(s.copy(autoPlayNextEpisode = !s.autoPlayNextEpisode)) }
        )
        SettingsToggleRow(
            title = "自动帧率匹配 (AFR)",
            subtitle = "Android 11+ 电视自动匹配 24p/25p/50p 片源刷新率，消除画面微抖动",
            enabled = s.afrEnabled,
            onToggle = { viewModel.updateSettings(s.copy(afrEnabled = !s.afrEnabled)) }
        )
        SettingsToggleRow(
            title = "音频源码透传 (AC3 / EAC3 / DTS)",
            subtitle = "连接回音壁或功放时优先启用音频硬件透传与直通输出",
            enabled = s.audioPassthrough,
            onToggle = { viewModel.updateSettings(s.copy(audioPassthrough = !s.audioPassthrough)) }
        )

        Spacer(Modifier.height(4.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            TvActionButton(
                label = "直播比例：${s.aspectMode.label}",
                onClick = { viewModel.cycleAspectMode() }
            )
            TvActionButton(
                label = "点播比例：${s.vodAspectMode.label}",
                onClick = { viewModel.cycleVodAspectMode() }
            )
            TvActionButton(
                label = "点播倍速：${s.playbackRate}x",
                onClick = { viewModel.cyclePlaybackRate() }
            )
        }
        Spacer(Modifier.height(4.dp))
        SettingsToggleRow(
            title = "组播转 HTTP 代理 (udpxy)",
            subtitle = if (s.udpxyBaseUrl.isNotBlank()) "已配置代理：${s.udpxyBaseUrl}" else "将 rtp:// 或 udp:// 组播源自动转为局域网路由器 udpxy HTTP 流",
            enabled = s.udpxyBaseUrl.isNotBlank(),
            onToggle = {
                val nextUrl = if (s.udpxyBaseUrl.isBlank()) "http://192.168.1.1:4022" else ""
                viewModel.updateSettings(s.copy(udpxyBaseUrl = nextUrl))
            }
        )
    }
}

@Composable
private fun SettingsCloudSourcesPane(
    uiState: OpenTvUiState,
    viewModel: OpenTvViewModel
) {
    var selectedSection by remember { mutableIntStateOf(0) }
    val enabledVodCount = remember(uiState.vodSites) { uiState.vodSites.count { it.enabled } }
    val enabledLiveCount = remember(uiState.liveSources) { uiState.liveSources.count { it.enabled } }
    val isSyncingAny = uiState.isSyncingLive

    Column(modifier = Modifier.fillMaxSize()) {

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier
                .fillMaxWidth()
                .clip(Shape18)
                .background(Color(0xD6111B2E))
                .border(1.dp, Color(0x3838BDF8), Shape18)
                .padding(horizontal = 20.dp, vertical = 16.dp)
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = "直播源与点播源中心",
                        color = Color.White,
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "定时同步最新内容",
                        color = Color(0xFF6EE7B7),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier
                            .clip(Shape10)
                            .background(Color(0x2210B981))
                            .padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }
                Spacer(Modifier.height(5.dp))
                Text(
                    text = buildString {
                        if (uiState.liveFetchedAt.isNotBlank()) {
                            append("上次拉取 ${uiState.liveFetchedAt} · ${uiState.liveStreamCount} 条线路 · ")
                        }
                        append("点播 $enabledVodCount/${uiState.vodSites.size} · 直播 $enabledLiveCount/${uiState.liveSources.size}")
                    },
                    color = Color(0xFF7DD3FC),
                    fontSize = 12.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Spacer(Modifier.width(14.dp))

            TvActionButton(
                label = if (isSyncingAny) "同步中..." else "立即重新拉取直播源",
                primary = true,
                onClick = { viewModel.syncCloudSources(silent = false) }
            )
        }

        Spacer(Modifier.height(12.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            listOf(
                0 to "点播源 (${uiState.vodSites.size})",
                1 to "直播源 (${uiState.liveSources.size})"
            ).forEach { (idx, title) ->
                val active = selectedSection == idx
                TvFocusCard(
                    onClick = { selectedSection = idx },
                    shape = Shape12,
                    containerColor = if (active) Color(0x3038BDF8) else Color(0x14FFFFFF),
                    focusedColor = Color.White,
                    selected = active,
                    focusScale = 1.035f
                ) { focused ->
                    Text(
                        text = title,
                        color = if (focused) TvBgDeep else if (active) Color.White else TvTextSecondary,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                    )
                }
            }
        }

        Spacer(Modifier.height(10.dp))

        if (selectedSection == 0) {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(top = 4.dp, bottom = 28.dp),
                modifier = Modifier.weight(1f).fillMaxWidth()
            ) {
                itemsIndexed(uiState.vodSites, key = { _, s -> s.id }) { idx, site ->
                    TvFocusCard(
                        onClick = { viewModel.toggleVodSite(site.id) },
                        shape = Shape14,
                        containerColor = TvSurface,
                        focusedColor = Color.White,
                        focusScale = 1.018f,
                        modifier = Modifier.fillMaxWidth()
                    ) { isFocused ->
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 18.dp, vertical = 13.dp)
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Text(
                                        text = "#${idx + 1}",
                                        color = if (isFocused) Color(0xFF0284C7) else Color(0xFF7DD3FC),
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = site.name,
                                        color = if (isFocused) TvBgDeep else if (site.enabled) Color.White else TvTextSecondary,
                                        fontSize = 14.5.sp,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                    if (site.latencyMs > 0) {
                                        Text(
                                            text = "${site.latencyMs}ms · 实测可播",
                                            color = if (isFocused) Color(0xFF047857) else TvAccentEmerald,
                                            fontSize = 12.sp,
                                            modifier = Modifier
                                                .clip(Shape10)
                                                .background(if (isFocused) Color(0x18059669) else Color(0x1E10B981))
                                                .padding(horizontal = 7.dp, vertical = 2.dp)
                                        )
                                    }
                                }
                                Spacer(Modifier.height(3.dp))
                                Text(
                                    text = site.description,
                                    color = if (isFocused) Color(0xFF334155) else TvTextSecondary,
                                    fontSize = 12.sp,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                            Spacer(Modifier.width(16.dp))
                            SettingsSwitch(
                                enabled = site.enabled,
                                isFocused = isFocused
                            )
                        }
                    }
                }
            }
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(top = 4.dp, bottom = 28.dp),
                modifier = Modifier.weight(1f).fillMaxWidth()
            ) {
                items(uiState.liveSources, key = { it.id }) { src ->
                    TvFocusCard(
                        onClick = { viewModel.toggleLiveSource(src.id) },
                        shape = Shape14,
                        containerColor = TvSurface,
                        focusedColor = Color.White,
                        focusScale = 1.018f,
                        modifier = Modifier.fillMaxWidth()
                    ) { isFocused ->
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 18.dp, vertical = 13.dp)
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Text(
                                        text = src.name,
                                        color = if (isFocused) TvBgDeep else if (src.enabled) Color.White else TvTextSecondary,
                                        fontSize = 14.5.sp,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                    if (src.lastCount > 0) {
                                        Text(
                                            text = "${src.lastCount} 条线路",
                                            color = if (isFocused) Color(0xFF047857) else TvAccentEmerald,
                                            fontSize = 12.sp,
                                            modifier = Modifier
                                                .clip(Shape10)
                                                .background(if (isFocused) Color(0x18059669) else Color(0x1E10B981))
                                                .padding(horizontal = 7.dp, vertical = 2.dp)
                                        )
                                    }
                                    if (src.latencyMs > 0) {
                                        Text(
                                            text = "${src.latencyMs}ms",
                                            color = if (isFocused) Color(0xFF0369A1) else Color(0xFF93C5FD),
                                            fontSize = 12.sp
                                        )
                                    }
                                }
                                Spacer(Modifier.height(3.dp))
                                Text(
                                    text = src.description,
                                    color = if (isFocused) Color(0xFF334155) else TvTextSecondary,
                                    fontSize = 12.sp,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                            Spacer(Modifier.width(16.dp))
                            SettingsSwitch(
                                enabled = src.enabled,
                                isFocused = isFocused
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SettingsParentalPane(
    uiState: OpenTvUiState,
    viewModel: OpenTvViewModel
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(14.dp),
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        SettingsGroupCard(title = "可爱星空小熊儿童锁（默认家长密码 1234）") {
            val timerLabel = if (uiState.childLock.lockDeadlineMs != null) {
                "当前已开启 ${uiState.childLock.timerMinutes} 分钟护眼定时，到点自动进入睡眠锁屏"
            } else {
                "可随时设置定时休息，或点击顶部状态栏「儿童锁」按钮快速开启"
            }
            Text(text = timerLabel, color = TvTextSecondary, fontSize = 13.sp)
            Spacer(Modifier.height(4.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                TvActionButton(label = "30 分钟定时", onClick = { viewModel.startChildLockTimer(30) })
                TvActionButton(label = "45 分钟定时", onClick = { viewModel.startChildLockTimer(45) })
                TvActionButton(label = "60 分钟定时", onClick = { viewModel.startChildLockTimer(60) })
                TvActionButton(label = "关闭定时", onClick = { viewModel.startChildLockTimer(0) })
            }
            Spacer(Modifier.height(6.dp))
            TvActionButton(
                label = "立即进入可爱小熊睡眠锁屏",
                primary = true,
                onClick = { viewModel.lockChildScreenNow() }
            )
        }
    }
}

@Composable
private fun SettingsSystemPane(
    uiState: OpenTvUiState,
    viewModel: OpenTvViewModel,
    onInstallApk: (String) -> Unit
) {
    val diag = uiState.diagnostics
    val upd = uiState.updateInfo

    Column(
        verticalArrangement = Arrangement.spacedBy(14.dp),
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(bottom = 28.dp)
    ) {
        SettingsGroupCard(title = "应用版本与国内镜像极速 OTA 更新") {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "当前版本：OpenTV v${TvDiagnostics.APP_VERSION}",
                        color = Color.White,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = when {
                            uiState.isDownloadingUpdate -> uiState.updateDownloadText
                            uiState.downloadedApkPath != null -> uiState.updateDownloadText
                            upd?.hasUpdate == true -> "发现新版本 v${upd.latestVersion}：${upd.releaseNotes.take(90)}"
                            upd != null -> "已是最新版本（独立 version.json 国内镜像加速检测）"
                            else -> "点击右侧按钮通过国内加速镜像秒速检测新版本"
                        },
                        color = if (uiState.isDownloadingUpdate || upd?.hasUpdate == true) TvAccentBlue else TvTextSecondary,
                        fontSize = 12.sp
                    )
                }
                Spacer(Modifier.width(12.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    TvActionButton(
                        label = if (uiState.checkingUpdate) "检查中..." else "检查更新",
                        onClick = { viewModel.checkForUpdate(silent = false) }
                    )
                    if (upd?.hasUpdate == true && upd.downloadUrl.isNotBlank()) {
                        val dlLabel = when {
                            uiState.isDownloadingUpdate -> "下载中 ${uiState.updateDownloadPercent}%"
                            uiState.downloadedApkPath != null -> "立即安装 v${upd.latestVersion}"
                            else -> "下载并安装 v${upd.latestVersion}"
                        }
                        TvActionButton(
                            label = dlLabel,
                            primary = true,
                            onClick = { viewModel.downloadAndInstallUpdate(onInstallApk) }
                        )
                    }
                }
            }

            if (uiState.isDownloadingUpdate || uiState.updateDownloadPercent > 0) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp)
                        .clip(Shape10)
                        .background(Color(0x22FFFFFF))
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxHeight()
                            .fillMaxWidth((uiState.updateDownloadPercent / 100f).coerceIn(0.04f, 1f))
                            .clip(Shape10)
                            .background(TvAccentBlue)
                    )
                }
            }
        }

        if (diag != null) {
            SettingsGroupCard(title = "本机 MediaCodec 硬解自检与局域网日志") {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "设备：${diag.deviceModel} · ${diag.osVersion}",
                        color = TvTextSecondary,
                        fontSize = 12.sp
                    )
                    TvActionButton(label = "重新自检", onClick = { viewModel.refreshDiagnostics() })
                }

                Row(
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    diag.codecs.forEach { codec ->
                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .clip(Shape14)
                                .background(Color(0x12FFFFFF))
                                .padding(horizontal = 12.dp, vertical = 10.dp)
                        ) {
                            Text(
                                text = codec.name,
                                color = Color.White,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                            Spacer(Modifier.height(2.dp))
                            Text(
                                text = if (codec.hardware) "硬解 · ${codec.maxResolution}" else "软解 / 未支持",
                                color = if (codec.hardware) TvAccentEmerald else TvTextSecondary,
                                fontSize = 12.sp
                            )
                        }
                    }
                }

                if (!diag.lanUrl.isNullOrBlank()) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(Shape14)
                            .background(Color(0x10FFFFFF))
                            .padding(horizontal = 14.dp, vertical = 10.dp)
                    ) {
                        Text(
                            text = "同一 Wi-Fi 下浏览器打开即可查看电视实时排障日志：",
                            color = TvTextSecondary,
                            fontSize = 12.sp
                        )
                        Spacer(Modifier.height(2.dp))
                        Text(
                            text = diag.lanUrl,
                            color = TvAccentBlue,
                            fontSize = 14.sp,
                            fontFamily = FontFamily.Monospace,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }
        }

        SettingsGroupCard(title = "收藏与本地配置维护") {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                TvActionButton(
                    label = "清空全部收藏 (${uiState.favoriteChannelIds.size})",
                    onClick = { viewModel.clearFavorites() }
                )
                TvActionButton(
                    label = "恢复默认设置",
                    onClick = { viewModel.resetSettings() }
                )
            }
        }
    }
}

@Composable
private fun SettingsGroupCard(
    title: String,
    content: @Composable () -> Unit
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier
            .fillMaxWidth()
            .clip(Shape22)
            .background(TvSurface)
            .border(1.dp, TvBorderSubtle, Shape22)
            .padding(20.dp)
    ) {
        Text(
            text = title,
            color = Color.White,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold
        )
        content()
    }
}

@Composable
private fun SettingsSwitch(
    enabled: Boolean,
    isFocused: Boolean,
    modifier: Modifier = Modifier
) {
    val thumbOffset by animateDpAsState(
        targetValue = if (enabled) 22.dp else 3.dp,
        animationSpec = spring(dampingRatio = 0.78f, stiffness = 420f),
        label = "toggle_thumb"
    )
    val trackColor by animateColorAsState(
        targetValue = if (enabled) TvAccentEmerald else Color(0x2EFFFFFF),
        animationSpec = tween(200),
        label = "toggle_track"
    )

    Box(
        contentAlignment = Alignment.CenterStart,
        modifier = modifier
            .width(46.dp)
            .height(26.dp)
            .clip(CircleShape)
            .background(
                if (isFocused && !enabled) Color(0x300F172A) else trackColor
            )
    ) {
        Box(
            modifier = Modifier
                .padding(start = thumbOffset)
                .size(20.dp)
                .clip(CircleShape)
                .background(Color.White)
        )
    }
}

@Composable
private fun SettingsToggleRow(
    title: String,
    subtitle: String,
    enabled: Boolean,
    onToggle: () -> Unit,
    modifier: Modifier = Modifier
) {
    TvFocusCard(
        onClick = onToggle,
        shape = Shape14,
        containerColor = TvSurface,
        focusedColor = Color.White,
        focusScale = 1.018f,
        modifier = modifier.fillMaxWidth()
    ) { isFocused ->
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 18.dp, vertical = 13.dp)
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    color = if (isFocused) TvBgDeep else Color.White,
                    fontSize = 14.5.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    text = subtitle,
                    color = if (isFocused) Color(0xFF334155) else TvTextSecondary,
                    fontSize = 12.sp
                )
            }
            Spacer(Modifier.width(16.dp))
            SettingsSwitch(
                enabled = enabled,
                isFocused = isFocused
            )
        }
    }
}

@OptIn(UnstableApi::class)
internal data class VideoViewportLayout(
    val widthPx: Int,
    val heightPx: Int,
    val resizeMode: Int,
    val cinemaBarHeightPx: Int = 0
)

@OptIn(UnstableApi::class)
internal fun computeVideoViewport(
    containerWidthPx: Int,
    containerHeightPx: Int,
    videoWidth: Int,
    videoHeight: Int,
    aspectMode: AspectMode
): VideoViewportLayout {
    val cw = containerWidthPx.coerceAtLeast(1)
    val ch = containerHeightPx.coerceAtLeast(1)
    val containerRatio = cw.toFloat() / ch.toFloat()

    fun fitBox(targetRatio: Float): Pair<Int, Int> {
        return if (containerRatio > targetRatio) {
            (ch * targetRatio).roundToInt().coerceIn(1, cw) to ch
        } else {
            cw to (cw / targetRatio).roundToInt().coerceIn(1, ch)
        }
    }

    return when (aspectMode) {
        AspectMode.CONTAIN -> VideoViewportLayout(
            widthPx = cw,
            heightPx = ch,
            resizeMode = AspectRatioFrameLayout.RESIZE_MODE_FIT
        )
        AspectMode.STRETCH_16_9 -> {
            val (w, h) = fitBox(16f / 9f)
            VideoViewportLayout(
                widthPx = w,
                heightPx = h,
                resizeMode = AspectRatioFrameLayout.RESIZE_MODE_FILL
            )
        }
        AspectMode.COVER -> VideoViewportLayout(
            widthPx = cw,
            heightPx = ch,
            resizeMode = AspectRatioFrameLayout.RESIZE_MODE_FILL
        )
        AspectMode.CINEMA_21_9 -> {
            val (w, h) = fitBox(21f / 9f)
            VideoViewportLayout(
                widthPx = w,
                heightPx = h,
                resizeMode = AspectRatioFrameLayout.RESIZE_MODE_FILL
            )
        }
    }
}

@OptIn(UnstableApi::class)
@Composable
private fun NativeExoVideoSurface(
    exoPlayer: ExoPlayer,
    aspectMode: AspectMode,
    videoWidth: Int = 0,
    videoHeight: Int = 0,
    hideNativeSubtitles: Boolean = false,
    modifier: Modifier = Modifier
) {
    var mountedAspect by remember { mutableStateOf(aspectMode) }
    var aspectBadgeVisible by remember { mutableStateOf(false) }
    val curtainAlpha = remember { Animatable(0f) }
    val letterboxProgress = remember { Animatable(0f) }

    LaunchedEffect(aspectMode) {
        if (mountedAspect != aspectMode) {
            mountedAspect = aspectMode
            aspectBadgeVisible = true
            withContext(TvMotionScale) {
                launch {
                    curtainAlpha.animateTo(
                        targetValue = 0.62f,
                        animationSpec = tween(durationMillis = 120, easing = FastOutSlowInEasing)
                    )
                    curtainAlpha.animateTo(
                        targetValue = 0f,
                        animationSpec = tween(durationMillis = 360, easing = CubicBezierEasing(0.16f, 1f, 0.3f, 1f))
                    )
                }
                letterboxProgress.animateTo(
                    targetValue = 1f,
                    animationSpec = tween(durationMillis = 120, easing = FastOutSlowInEasing)
                )
                letterboxProgress.animateTo(
                    targetValue = 0f,
                    animationSpec = tween(durationMillis = 400, easing = CubicBezierEasing(0.16f, 1f, 0.3f, 1f))
                )
            }
            delay(1050L)
            aspectBadgeVisible = false
        }
    }

    val badgeAlpha by animateFloatAsState(
        targetValue = if (aspectBadgeVisible) 1f else 0f,
        animationSpec = tween(durationMillis = 260, easing = FastOutSlowInEasing),
        label = "aspect_badge_alpha"
    )

    val frameExpand by animateFloatAsState(
        targetValue = when (aspectMode) {
            AspectMode.CONTAIN -> 0f
            AspectMode.STRETCH_16_9 -> 0.4f
            AspectMode.COVER -> 0.8f
            AspectMode.CINEMA_21_9 -> 1f
        },
        animationSpec = spring(dampingRatio = 0.82f, stiffness = 300f),
        label = "cinema_viewfinder_morph"
    )

    BoxWithConstraints(
        modifier = modifier
            .background(Color.Black)
            .clipToBounds()
    ) {
        val viewport = computeVideoViewport(
            containerWidthPx = constraints.maxWidth,
            containerHeightPx = constraints.maxHeight,
            videoWidth = videoWidth,
            videoHeight = videoHeight,
            aspectMode = aspectMode
        )

        val animatedCinemaBarPx by animateFloatAsState(
            targetValue = viewport.cinemaBarHeightPx.toFloat(),
            animationSpec = tween(durationMillis = 280, easing = FastOutSlowInEasing),
            label = "cinema_letterbox_bars"
        )

        AndroidView(
            factory = { ctx ->
                val playerView = PlayerView(ctx).apply {
                    layoutParams = FrameLayout.LayoutParams(
                        viewport.widthPx,
                        viewport.heightPx,
                        Gravity.CENTER
                    )
                    clipChildren = true
                    clipToPadding = true
                    isFocusable = false
                    isFocusableInTouchMode = false
                    useController = false
                    keepScreenOn = true
                    setKeepContentOnPlayerReset(true)
                    setShowBuffering(PlayerView.SHOW_BUFFERING_NEVER)
                    subtitleView?.visibility = if (hideNativeSubtitles) View.GONE else View.VISIBLE
                    player = exoPlayer
                    resizeMode = viewport.resizeMode
                }
                FrameLayout(ctx).apply {
                    layoutParams = ViewGroup.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.MATCH_PARENT
                    )
                    clipChildren = true
                    clipToPadding = true
                    setBackgroundColor(android.graphics.Color.BLACK)
                    addView(playerView)
                }
            },
            update = { container ->
                val view = container.getChildAt(0) as? PlayerView ?: return@AndroidView
                if (view.player !== exoPlayer) {
                    view.player = exoPlayer
                }
                var layoutChanged = false
                if (view.resizeMode != viewport.resizeMode) {
                    view.resizeMode = viewport.resizeMode
                    layoutChanged = true
                }
                val lp = (view.layoutParams as? FrameLayout.LayoutParams)
                    ?: FrameLayout.LayoutParams(viewport.widthPx, viewport.heightPx, Gravity.CENTER)
                if (lp.width != viewport.widthPx || lp.height != viewport.heightPx || lp.gravity != Gravity.CENTER) {
                    lp.width = viewport.widthPx
                    lp.height = viewport.heightPx
                    lp.gravity = Gravity.CENTER
                    view.layoutParams = lp
                    layoutChanged = true
                }
                if (layoutChanged) {
                    view.requestLayout()
                    container.requestLayout()
                }
                val desiredSubVis = if (hideNativeSubtitles) View.GONE else View.VISIBLE
                if (view.subtitleView?.visibility != desiredSubVis) {
                    view.subtitleView?.visibility = desiredSubVis
                }
            },
            modifier = Modifier.fillMaxSize()
        )

        // Persistent 21:9 cinema letterbox bars + optical lens curtain flash during aspect switch
        Box(
            modifier = Modifier
                .fillMaxSize()
                .drawBehind {
                    if (animatedCinemaBarPx > 0.5f) {
                        drawRect(
                            color = Color.Black,
                            topLeft = Offset.Zero,
                            size = Size(size.width, animatedCinemaBarPx)
                        )
                        drawRect(
                            color = Color.Black,
                            topLeft = Offset(0f, size.height - animatedCinemaBarPx),
                            size = Size(size.width, animatedCinemaBarPx)
                        )
                    }
                    val ca = curtainAlpha.value
                    val lp = letterboxProgress.value
                    if (ca > 0.005f) {
                        drawRect(Color.Black.copy(alpha = ca))
                    }
                    if (lp > 0.005f) {
                        val barH = size.height * 0.07f * lp
                        drawRect(
                            color = Color.Black.copy(alpha = 0.88f * lp),
                            topLeft = Offset.Zero,
                            size = Size(size.width, barH)
                        )
                        drawRect(
                            color = Color.Black.copy(alpha = 0.88f * lp),
                            topLeft = Offset(0f, size.height - barH),
                            size = Size(size.width, barH)
                        )
                    }
                }
        )

        if (badgeAlpha > 0.01f) {
            val cinemaSub = when (aspectMode) {
                AspectMode.CONTAIN -> "ORIGINAL RATIO"
                AspectMode.STRETCH_16_9 -> "FORCE 16:9"
                AspectMode.COVER -> "FULL STRETCH"
                AspectMode.CINEMA_21_9 -> "21:9 WIDESCREEN"
            }
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(14.dp),
                modifier = Modifier
                    .align(Alignment.Center)
                    .graphicsLayer {
                        alpha = badgeAlpha
                        val s = 0.90f + 0.10f * badgeAlpha
                        scaleX = s
                        scaleY = s
                        shadowElevation = 24.dp.toPx() * badgeAlpha
                        shape = Shape18
                        clip = true
                    }
                    .background(Color(0xEB070C16))
                    .border(1.dp, TvGlassBorder, Shape18)
                    .padding(horizontal = 22.dp, vertical = 13.dp)
            ) {
                Canvas(modifier = Modifier.size(width = 36.dp, height = 24.dp)) {
                    val w = size.width
                    val h = size.height
                    val insetX = (1f - frameExpand) * w * 0.12f
                    val insetY = if (aspectMode == AspectMode.COVER) 0f else (1f - frameExpand * 0.6f) * h * 0.12f
                    val rectL = insetX
                    val rectR = w - insetX
                    val rectT = insetY
                    val rectB = h - insetY
                    val strokeW = 1.8.dp.toPx()
                    val cornerLen = 6.dp.toPx()

                    // Outer cinema sensor guide
                    drawRoundRect(
                        color = Color.White.copy(alpha = 0.18f),
                        topLeft = Offset.Zero,
                        size = size,
                        cornerRadius = CornerRadius(3.dp.toPx(), 3.dp.toPx()),
                        style = Stroke(width = 1.dp.toPx())
                    )

                    // Morphing active lens brackets
                    val bracketColor = TvAccentBlue
                    // Top-left
                    drawLine(bracketColor, Offset(rectL, rectT), Offset(rectL + cornerLen, rectT), strokeW, StrokeCap.Round)
                    drawLine(bracketColor, Offset(rectL, rectT), Offset(rectL, rectT + cornerLen), strokeW, StrokeCap.Round)
                    // Top-right
                    drawLine(bracketColor, Offset(rectR, rectT), Offset(rectR - cornerLen, rectT), strokeW, StrokeCap.Round)
                    drawLine(bracketColor, Offset(rectR, rectT), Offset(rectR, rectT + cornerLen), strokeW, StrokeCap.Round)
                    // Bottom-left
                    drawLine(bracketColor, Offset(rectL, rectB), Offset(rectL + cornerLen, rectB), strokeW, StrokeCap.Round)
                    drawLine(bracketColor, Offset(rectL, rectB), Offset(rectL, rectB - cornerLen), strokeW, StrokeCap.Round)
                    // Bottom-right
                    drawLine(bracketColor, Offset(rectR, rectB), Offset(rectR - cornerLen, rectB), strokeW, StrokeCap.Round)
                    drawLine(bracketColor, Offset(rectR, rectB), Offset(rectR, rectB - cornerLen), strokeW, StrokeCap.Round)
                }

                Column {
                    Text(
                        text = aspectMode.label,
                        color = Color.White,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = cinemaSub,
                        color = TvAccentBlue,
                        fontSize = 12.sp,
                        fontFamily = FontFamily.Monospace,
                        fontWeight = FontWeight.SemiBold,
                        letterSpacing = 0.8.sp
                    )
                }
            }
        }
    }
}

private fun formatDurationMs(ms: Long): String {
    if (ms <= 0L) return "00:00"
    val totalSec = ms / 1000L
    val h = totalSec / 3600L
    val m = (totalSec % 3600L) / 60L
    val s = totalSec % 60L
    return if (h > 0L) {
        String.format("%d:%02d:%02d", h, m, s)
    } else {
        String.format("%02d:%02d", m, s)
    }
}
