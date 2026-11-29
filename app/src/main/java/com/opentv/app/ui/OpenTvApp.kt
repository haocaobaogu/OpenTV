package com.opentv.app.ui

import android.net.Uri
import android.view.ViewGroup
import androidx.annotation.OptIn
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.focusable
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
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
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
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
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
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
import com.opentv.app.data.TvDiagnostics
import com.opentv.app.model.AspectMode
import com.opentv.app.model.KtvSong
import com.opentv.app.model.LiveChannel
import com.opentv.app.model.NavTab
import com.opentv.app.model.PlayerUiState
import com.opentv.app.model.SettingsCategory
import com.opentv.app.model.VodItem
import com.opentv.app.model.VodWatchRecord
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.withContext
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

private const val EPISODE_CHUNK_SIZE = 30

@Composable
fun OpenTvApp(
    viewModel: OpenTvViewModel,
    onOpenExternalUrl: (String) -> Unit,
    onInstallApk: (String) -> Unit,
    onExitApp: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()
    val playerState by viewModel.playerState.collectAsState()
    val metrics = rememberTvLayoutMetrics()

    CompositionLocalProvider(LocalTvMetrics provides metrics) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(TvBgDeep)
        ) {
            if (!uiState.isFullscreenLive && !uiState.isFullscreenVod && !uiState.childLock.isLocked) {
                CinemaAmbientBackdrop(activeTab = uiState.activeTab)
            }

            when {
                uiState.childLock.isLocked -> {
                    ChildLockScreen(onUnlock = { pin -> viewModel.unlockChildScreen(pin) })
                }

                uiState.isFullscreenLive -> {
                    FullscreenLivePlayer(
                        uiState = uiState,
                        playerState = playerState,
                        exoPlayer = viewModel.playerController.exoPlayer,
                        viewModel = viewModel
                    )
                }

                uiState.isFullscreenVod -> {
                    FullscreenVodPlayer(
                        uiState = uiState,
                        playerState = playerState,
                        exoPlayer = viewModel.playerController.exoPlayer,
                        viewModel = viewModel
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
                    val watchRecord = uiState.vodHistory.find { it.itemId == detailItem.id }
                    VodDetailOverlay(
                        item = detailItem,
                        watchRecord = watchRecord,
                        onPlayEpisode = { epIdx -> viewModel.playVodEpisode(detailItem, epIdx) },
                        onClose = { viewModel.closeVodDetail() }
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

            TvToastHud(message = uiState.toastMessage)
        }
    }
}

// =============================================================================
// Full-Bleed Cinema Shell: Auto-Hide Floating Glass Nav Drawer + Minimal Top Bar
// =============================================================================

@Composable
private fun ObsidianMainShell(
    uiState: OpenTvUiState,
    playerState: PlayerUiState,
    viewModel: OpenTvViewModel,
    onOpenExternalUrl: (String) -> Unit,
    onInstallApk: (String) -> Unit
) {
    val metrics = LocalTvMetrics.current
    val railOpen = uiState.isNavRailOpen
    val railProgress = remember { Animatable(0f) }
    val contentFocusRequester = remember { FocusRequester() }

    LaunchedEffect(railOpen) {
        withContext(TvMotionScale) {
            railProgress.animateTo(
                targetValue = if (railOpen) 1f else 0f,
                animationSpec = tween(durationMillis = 220, easing = FastOutSlowInEasing)
            )
        }
    }

    // Automatically hand focus cleanly to main content when rail closes or tab changes
    LaunchedEffect(uiState.contentFocusRequestToken, uiState.activeTab) {
        if (!uiState.isNavRailOpen && uiState.contentFocusRequestToken > 0) {
            delay(60L)
            runCatching { contentFocusRequester.requestFocus() }
        }
    }

    val p = railProgress.value.coerceIn(0f, 1f)

    Box(modifier = Modifier.fillMaxSize()) {
        // 100% Full-Bleed Edge-to-Edge Content Canvas (melts seamlessly behind floating transparent Top Header)
        CompositionLocalProvider(LocalContentFocusRequester provides contentFocusRequester) {
            CinemaTabStage(
                activeTab = uiState.activeTab,
                modifier = Modifier.fillMaxSize()
            ) { stageTab ->
                when (stageTab) {
                    NavTab.SEARCH -> GlobalSearchScreen(uiState = uiState, viewModel = viewModel)
                    NavTab.LIVE -> LiveLobbyScreen(uiState = uiState, viewModel = viewModel)
                    NavTab.VOD -> VodScreen(uiState = uiState, viewModel = viewModel)
                    NavTab.KTV -> KtvScreen(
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

        // Completely Transparent Floating Top Header (overlays seamlessly over every screen's hero/backdrop)
        TvObsidianTopHeader(
            activeTab = uiState.activeTab,
            hasUpdate = uiState.updateInfo?.hasUpdate == true,
            childLockDeadlineMs = uiState.childLock.lockDeadlineMs,
            onOpenNavRail = { viewModel.openNavRail() },
            onOpenSearch = {
                if (uiState.activeTab == NavTab.SEARCH) viewModel.selectTab(NavTab.VOD)
                else viewModel.selectTab(NavTab.SEARCH)
            },
            onOpenChildLock = { viewModel.openChildLockModal() },
            modifier = Modifier
                .align(Alignment.TopCenter)
                .zIndex(6f)
        )

        // Subtle Left-Edge Visual Indicator (non-focusable so cold start & grid left-edge never accidentally pop open rail; tap/click still opens)
        if (!railOpen && p < 0.05f) {
            Box(
                contentAlignment = Alignment.CenterStart,
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .width(10.dp)
                    .fillMaxHeight()
                    .zIndex(5f)
                    .pointerInput(Unit) {
                        detectTapGestures { viewModel.openNavRail() }
                    }
            ) {
                Box(
                    modifier = Modifier
                        .padding(start = 3.dp)
                        .width(2.5.dp)
                        .height(44.dp)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.14f))
                )
            }
        }

        // Translucent Cinema Scrim behind Floating Nav Drawer (pointerInput only, NEVER steals D-Pad focus)
        if (p > 0.01f) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .zIndex(10f)
                    .background(Color.Black.copy(alpha = 0.56f * p))
                    .pointerInput(Unit) {
                        detectTapGestures { viewModel.closeNavRail(focusContent = true) }
                    }
            )
        }

        // Floating Auto-Hide Glass Sidebar Drawer (Slides completely off-screen when closed)
        if (p > 0.01f || railOpen) {
            TvObsidianSidebarRail(
                activeTab = uiState.activeTab,
                focusedTab = uiState.focusedRailTab,
                isOpen = railOpen,
                expandProgress = p,
                drawerWidth = metrics.railDrawerWidth,
                channelCount = uiState.channels.size,
                hasUpdate = uiState.updateInfo?.hasUpdate == true,
                onSelectTab = { tab -> viewModel.selectTab(tab) },
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .zIndex(15f)
            )
        }
    }
}

@Composable
private fun TvObsidianSidebarRail(
    activeTab: NavTab,
    focusedTab: NavTab,
    isOpen: Boolean,
    expandProgress: Float,
    drawerWidth: Dp,
    channelCount: Int,
    hasUpdate: Boolean,
    onSelectTab: (NavTab) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        verticalArrangement = Arrangement.SpaceBetween,
        modifier = modifier
            .fillMaxHeight()
            .width(drawerWidth + 36.dp)
            .graphicsLayer {
                translationX = -size.width * (1f - expandProgress)
                alpha = (0.35f + 0.65f * expandProgress).coerceIn(0f, 1f)
            }
            .background(
                Brush.horizontalGradient(
                    0.0f to Color(0xFA05080F),
                    0.68f to Color(0xE805080F),
                    0.88f to Color(0x8805080F),
                    1.0f to Color(0x0005080F)
                )
            )
            .padding(start = 22.dp, end = 48.dp, top = 26.dp, bottom = 24.dp)
    ) {
        // Minimal Cinema Brand Lockup
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(horizontal = 6.dp)
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(40.dp)
                    .clip(Shape12)
                    .background(
                        Brush.linearGradient(
                            colors = listOf(Color(0xFF38BDF8), Color(0xFF6366F1), Color(0xFF8B5CF6))
                        )
                    )
            ) {
                // Modern Cinema Aperture-Play Emblem
                Canvas(modifier = Modifier.size(22.dp)) {
                    val w = size.width
                    val h = size.height
                    drawCircle(
                        color = Color.White.copy(alpha = 0.25f),
                        radius = w * 0.44f,
                        center = Offset(w * 0.50f, h * 0.50f),
                        style = Stroke(width = w * 0.08f)
                    )
                    val playPath = Path().apply {
                        moveTo(w * 0.40f, h * 0.30f)
                        lineTo(w * 0.72f, h * 0.50f)
                        lineTo(w * 0.40f, h * 0.70f)
                        close()
                    }
                    drawPath(playPath, color = Color.White)
                }
            }
            Spacer(Modifier.width(12.dp))
            Column {
                Text(
                    text = "OpenTV",
                    color = Color.White,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1
                )
                Text(
                    text = "v${TvDiagnostics.APP_VERSION} Cinema",
                    color = Color(0x88CBD5E1),
                    fontSize = 11.sp,
                    fontFamily = FontFamily.Monospace,
                    maxLines = 1
                )
            }
        }

        // 4 Primary Routes (Unified Luminous Focus, Auto-Hide on Confirm; Search lives inside VOD)
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            NavTab.SIDEBAR_TABS.forEach { tab ->
                val selected = tab == activeTab || (activeTab == NavTab.SEARCH && tab == NavTab.VOD)
                val itemFocused = isOpen && tab == focusedTab

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .graphicsLayer {
                            val s = if (itemFocused) 1.03f else 1f
                            scaleX = s
                            scaleY = s
                        }
                        .clip(Shape14)
                        .background(
                            when {
                                itemFocused -> Color(0x2AFFFFFF)
                                selected -> Color(0x10FFFFFF)
                                else -> Color.Transparent
                            },
                            Shape14
                        )
                        .clickable { onSelectTab(tab) }
                        .padding(horizontal = 14.dp)
                ) {
                    val iconTint = when {
                        itemFocused -> Color.White
                        selected -> TvAccentBlue
                        else -> Color(0xAACBD5E1)
                    }
                    Box(contentAlignment = Alignment.Center) {
                        NavTabIcon(tab = tab, tint = iconTint, modifier = Modifier.size(21.dp))
                        if (tab == NavTab.SETTINGS && hasUpdate) {
                            Box(
                                modifier = Modifier
                                    .align(Alignment.TopEnd)
                                    .size(7.dp)
                                    .clip(CircleShape)
                                    .background(TvAccentBlue)
                            )
                        }
                    }

                    Spacer(Modifier.width(14.dp))
                    Text(
                        text = tab.label,
                        color = when {
                            itemFocused -> Color.White
                            selected -> Color.White
                            else -> Color(0xCCCBD5E1)
                        },
                        fontSize = 15.sp,
                        fontWeight = if (selected || itemFocused) FontWeight.Bold else FontWeight.Medium,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f)
                    )
                    if (selected) {
                        Box(
                            modifier = Modifier
                                .size(6.dp)
                                .clip(CircleShape)
                                .background(TvAccentBlue)
                        )
                    }
                }
            }
        }

        // Bottom Engine Status Pill
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .clip(Shape12)
                .background(Color(0x0CFFFFFF))
                .padding(horizontal = 12.dp, vertical = 10.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .clip(CircleShape)
                    .background(TvAccentEmerald)
            )
            Spacer(Modifier.width(10.dp))
            Column {
                Text(
                    text = if (channelCount > 0) "$channelCount 频道在线" else "直播引擎就绪",
                    color = Color(0xE0FFFFFF),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = "按确定切换 · 自动隐藏",
                    color = Color(0x78CBD5E1),
                    fontSize = 11.sp,
                    maxLines = 1
                )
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
    // Modern SF-Symbols / Linear-grade vector icons (balanced optical stroke & subtle duotone fill)
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val sw = w * 0.082f
        val stroke = Stroke(width = sw, cap = StrokeCap.Round, join = StrokeJoin.Round)
        when (tab) {
            NavTab.SEARCH -> {
                // Optical magnifying lens with subtle duotone fill & precision angled handle
                drawCircle(
                    color = tint.copy(alpha = 0.14f),
                    radius = w * 0.29f,
                    center = Offset(w * 0.43f, h * 0.43f)
                )
                drawCircle(
                    color = tint,
                    radius = w * 0.29f,
                    center = Offset(w * 0.43f, h * 0.43f),
                    style = stroke
                )
                drawArc(
                    color = tint.copy(alpha = 0.55f),
                    startAngle = 205f,
                    sweepAngle = 55f,
                    useCenter = false,
                    topLeft = Offset(w * 0.23f, h * 0.23f),
                    size = Size(w * 0.40f, h * 0.40f),
                    style = Stroke(width = sw * 0.7f, cap = StrokeCap.Round)
                )
                drawLine(
                    color = tint,
                    start = Offset(w * 0.65f, h * 0.65f),
                    end = Offset(w * 0.87f, h * 0.87f),
                    strokeWidth = sw * 1.15f,
                    cap = StrokeCap.Round
                )
            }
            NavTab.LIVE -> {
                // Modern sleek widescreen broadcast display + concentric live signal pulse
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
                // Clean pedestal bar
                drawLine(
                    color = tint,
                    start = Offset(w * 0.34f, h * 0.85f),
                    end = Offset(w * 0.66f, h * 0.85f),
                    strokeWidth = sw,
                    cap = StrokeCap.Round
                )
                // Center broadcast signal arcs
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
                // Modern Cinema Play-Frame (clean rounded theater card + refined play glyph)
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
            NavTab.KTV -> {
                // Modern studio condenser mic with duotone capsule + precision stand
                drawRoundRect(
                    color = tint.copy(alpha = 0.18f),
                    topLeft = Offset(w * 0.36f, h * 0.10f),
                    size = Size(w * 0.28f, h * 0.44f),
                    cornerRadius = CornerRadius(w * 0.14f, w * 0.14f)
                )
                drawRoundRect(
                    color = tint,
                    topLeft = Offset(w * 0.36f, h * 0.10f),
                    size = Size(w * 0.28f, h * 0.44f),
                    cornerRadius = CornerRadius(w * 0.14f, w * 0.14f),
                    style = stroke
                )
                drawArc(
                    color = tint,
                    startAngle = 0f,
                    sweepAngle = 180f,
                    useCenter = false,
                    topLeft = Offset(w * 0.22f, h * 0.28f),
                    size = Size(w * 0.56f, h * 0.42f),
                    style = stroke
                )
                drawLine(tint, Offset(w * 0.50f, h * 0.70f), Offset(w * 0.50f, h * 0.88f), sw, StrokeCap.Round)
                drawLine(tint, Offset(w * 0.34f, h * 0.88f), Offset(w * 0.66f, h * 0.88f), sw, StrokeCap.Round)
            }
            NavTab.SETTINGS -> {
                // Precision modern 6-tooth gear/cog icon (SF Symbols / Lucide aesthetic)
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
private fun TvSidebarTriggerIcon(
    tint: Color,
    modifier: Modifier = Modifier
) {
    // Apple SF Symbols `sidebar.left` style icon
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val sw = 1.75.dp.toPx()
        drawRoundRect(
            color = tint.copy(alpha = 0.14f),
            topLeft = Offset(w * 0.08f, h * 0.14f),
            size = Size(w * 0.28f, h * 0.72f),
            cornerRadius = CornerRadius(w * 0.10f, w * 0.10f)
        )
        drawRoundRect(
            color = tint,
            topLeft = Offset(w * 0.08f, h * 0.14f),
            size = Size(w * 0.84f, h * 0.72f),
            cornerRadius = CornerRadius(w * 0.16f, w * 0.16f),
            style = Stroke(width = sw, cap = StrokeCap.Round, join = StrokeJoin.Round)
        )
        drawLine(
            color = tint,
            start = Offset(w * 0.36f, h * 0.16f),
            end = Offset(w * 0.36f, h * 0.84f),
            strokeWidth = sw,
            cap = StrokeCap.Round
        )
        drawLine(tint, Offset(w * 0.18f, h * 0.36f), Offset(w * 0.26f, h * 0.36f), sw * 0.85f, StrokeCap.Round)
        drawLine(tint, Offset(w * 0.18f, h * 0.52f), Offset(w * 0.26f, h * 0.52f), sw * 0.85f, StrokeCap.Round)
    }
}

@Composable
private fun TvShieldLockIcon(
    tint: Color,
    modifier: Modifier = Modifier
) {
    // Modern Security Shield + Lock keyhole icon for Child Lock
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
        // Subtle inner keyhole dot + stem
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
private fun TvObsidianTopHeader(
    activeTab: NavTab,
    hasUpdate: Boolean,
    childLockDeadlineMs: Long?,
    onOpenNavRail: () -> Unit,
    onOpenSearch: () -> Unit,
    onOpenChildLock: () -> Unit,
    modifier: Modifier = Modifier
) {
    val metrics = LocalTvMetrics.current
    var clockText by remember { mutableStateOf("") }
    var remainingMinutes by remember(childLockDeadlineMs) { mutableIntStateOf(0) }

    LaunchedEffect(Unit) {
        val fmt = SimpleDateFormat("HH:mm:ss", Locale.getDefault())
        while (true) {
            clockText = fmt.format(Date())
            delay(1_000L)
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

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
        modifier = modifier
            .fillMaxWidth()
            .height(metrics.headerHeight)
            .background(Color.Transparent)
            .padding(horizontal = metrics.horizontalPadding)
    ) {
            // Left: Sleek Borderless Sidebar Trigger Pill (or Back-to-VOD pill on VOD Search)
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.weight(1f)
            ) {
                val isVodSearch = activeTab == NavTab.SEARCH
                TvFocusCard(
                    onClick = if (isVodSearch) onOpenSearch else onOpenNavRail,
                    shape = Shape14,
                    containerColor = Color(0x0EFFFFFF),
                    focusedColor = Color(0x2838BDF8),
                    focusScale = 1.04f
                ) { isFocused ->
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                    ) {
                        if (isVodSearch) {
                            Text(
                                text = "←",
                                color = if (isFocused) Color.White else TvAccentBlue,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold
                            )
                        } else {
                            TvSidebarTriggerIcon(
                                tint = if (isFocused) Color.White else TvAccentBlue,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                        Text(
                            text = if (isVodSearch) "返回影视点播" else activeTab.label,
                            color = Color.White,
                            fontSize = if (metrics.isCompact) 15.sp else 17.sp,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1
                        )
                        if (!isVodSearch && hasUpdate) {
                            Box(
                                modifier = Modifier
                                    .size(7.dp)
                                    .clip(CircleShape)
                                    .background(TvAccentBlue)
                            )
                        }
                    }
                }
            }

            // Right: Modern Minimal Action & Status Strip (VOD-only Search + Shield Child Lock + Wi-Fi + Clock)
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                if (activeTab == NavTab.VOD) {
                    TvFocusCard(
                        onClick = onOpenSearch,
                        shape = Shape14,
                        containerColor = Color(0x1EFFFFFF),
                        focusedColor = Color.White,
                        focusScale = 1.04f
                    ) { isFocused ->
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(9.dp),
                            modifier = Modifier.padding(horizontal = 20.dp, vertical = 9.dp)
                        ) {
                            NavTabIcon(
                                tab = NavTab.SEARCH,
                                tint = if (isFocused) TvBgDeep else TvAccentBlue,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = "搜索电影 / 剧集",
                                color = if (isFocused) TvBgDeep else Color.White,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.SemiBold,
                                maxLines = 1
                            )
                        }
                    }
                }

                val hasTimer = childLockDeadlineMs != null && remainingMinutes > 0
                TvFocusCard(
                    onClick = onOpenChildLock,
                    shape = Shape12,
                    containerColor = if (hasTimer) Color(0x24FBBF24) else Color(0x0EFFFFFF),
                    focusedColor = Color(0x2838BDF8),
                    selected = hasTimer,
                    focusScale = 1.04f
                ) { isFocused ->
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(7.dp),
                        modifier = Modifier.padding(horizontal = 13.dp, vertical = 7.dp)
                    ) {
                        TvShieldLockIcon(
                            tint = when {
                                hasTimer -> TvAccentAmber
                                isFocused -> Color.White
                                else -> Color(0xFFC4B5FD)
                            },
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = if (hasTimer) "童锁 ${remainingMinutes}分" else "儿童锁",
                            color = if (hasTimer) TvAccentAmber else Color(0xF0FFFFFF),
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Medium,
                            maxLines = 1
                        )
                    }
                }

                // Wi-Fi Signal + Live Clock
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(9.dp),
                    modifier = Modifier.padding(start = 4.dp)
                ) {
                    Canvas(modifier = Modifier.size(17.dp)) {
                        val sw = 1.7.dp.toPx()
                        val st = Stroke(width = sw, cap = StrokeCap.Round)
                        drawArc(
                            color = TvAccentEmerald.copy(alpha = 0.65f),
                            startAngle = 222f,
                            sweepAngle = 96f,
                            useCenter = false,
                            topLeft = Offset(1f, 3f),
                            size = Size(size.width - 2f, size.height - 2f),
                            style = st
                        )
                        drawArc(
                            color = TvAccentEmerald.copy(alpha = 0.88f),
                            startAngle = 225f,
                            sweepAngle = 90f,
                            useCenter = false,
                            topLeft = Offset(size.width * 0.22f, size.height * 0.34f),
                            size = Size(size.width * 0.56f, size.height * 0.56f),
                            style = st
                        )
                        drawCircle(
                            color = TvAccentEmerald,
                            radius = 1.6.dp.toPx(),
                            center = Offset(size.width * 0.5f, size.height * 0.80f)
                        )
                    }
                    Box(
                        modifier = Modifier
                            .width(1.dp)
                            .height(14.dp)
                            .background(Color(0x1CFFFFFF))
                    )
                    Text(
                        text = clockText.ifBlank { "--:--:--" },
                        color = Color(0xF5FFFFFF),
                        fontSize = 15.sp,
                        fontFamily = FontFamily.Monospace,
                        fontWeight = FontWeight.SemiBold,
                        style = TextStyle(
                            shadow = androidx.compose.ui.graphics.Shadow(
                                color = Color(0xAA000000),
                                offset = Offset(0f, 1.5f),
                                blurRadius = 5f
                            )
                        )
                    )
                }
            }
        }
}

// =============================================================================
// Tab 0: Global Search (Native TV IME + Aggregated Live / VOD / KTV Results)
// =============================================================================

@Composable
private fun GlobalSearchScreen(
    uiState: OpenTvUiState,
    viewModel: OpenTvViewModel
) {
    val metrics = LocalTvMetrics.current
    val keyboardController = LocalSoftwareKeyboardController.current
    val focusManager = LocalFocusManager.current
    val inputBoxFocusRequester = remember { FocusRequester() }
    val textFieldFocusRequester = remember { FocusRequester() }
    val entryFocus = LocalContentFocusRequester.current

    val hotChips = remember {
        listOf("流浪地球", "庆余年", "风生水起", "狂飙", "两京十五日", "科幻", "动漫", "喜剧", "悬疑")
    }

    var textFieldValue by remember {
        mutableStateOf(
            TextFieldValue(
                text = uiState.globalSearchQuery,
                selection = TextRange(uiState.globalSearchQuery.length)
            )
        )
    }
    var isInputBoxFocused by remember { mutableStateOf(false) }
    var isEditingText by remember { mutableStateOf(false) }

    LaunchedEffect(isEditingText) {
        if (isEditingText) {
            delay(40L)
            runCatching { textFieldFocusRequester.requestFocus() }
            keyboardController?.show()
        } else {
            keyboardController?.hide()
        }
    }

    // Keep local TextFieldValue & cursor synced when external actions (history/hot chips/clear) update query
    LaunchedEffect(uiState.globalSearchQuery) {
        if (textFieldValue.text != uiState.globalSearchQuery) {
            textFieldValue = TextFieldValue(
                text = uiState.globalSearchQuery,
                selection = TextRange(uiState.globalSearchQuery.length)
            )
        }
    }

    fun moveCursor(delta: Int) {
        val len = textFieldValue.text.length
        val sel = textFieldValue.selection
        val nextPos = if (!sel.collapsed) {
            if (delta < 0) sel.min else sel.max
        } else {
            (sel.start + delta).coerceIn(0, len)
        }
        textFieldValue = textFieldValue.copy(selection = TextRange(nextPos))
    }

    fun deleteAtCursor() {
        val txt = textFieldValue.text
        if (txt.isEmpty()) return
        val start = textFieldValue.selection.min.coerceIn(0, txt.length)
        val end = textFieldValue.selection.max.coerceIn(0, txt.length)
        val (nextText, nextCursor) = if (start != end) {
            (txt.removeRange(start, end)) to start
        } else if (start > 0) {
            (txt.removeRange(start - 1, start)) to (start - 1)
        } else {
            txt to 0
        }
        textFieldValue = TextFieldValue(text = nextText, selection = TextRange(nextCursor))
        viewModel.updateGlobalSearchQuery(nextText)
    }

    val submittedQ = uiState.submittedGlobalSearchQuery.trim()
    val allMatches = uiState.globalVodResults
    val siteCounts = remember(allMatches) {
        allMatches.groupingBy { it.siteName }.eachCount().entries.sortedByDescending { it.value }
    }
    val visibleMatches = remember(allMatches, uiState.globalSearchSiteFilter) {
        if (uiState.globalSearchSiteFilter == "全部") allMatches
        else allMatches.filter { it.siteName == uiState.globalSearchSiteFilter }
    }
    val hasQuery = textFieldValue.text.isNotEmpty()
    val inputHighlighted = isInputBoxFocused || isEditingText

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(
                start = metrics.horizontalPadding,
                end = metrics.horizontalPadding,
                top = metrics.headerHeight + 12.dp,
                bottom = 16.dp
            )
    ) {
        // 1. Generous Cinema Search Bar Row (Large 60.dp Input + D-Pad Cursor Move + Backspace + Clear + Search)
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp)
        ) {
            // Large TV-Friendly Search Input Box (D-Pad focusable without auto-popping IME; OK enters text editing)
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(14.dp),
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .clip(Shape16)
                    .background(if (inputHighlighted) Color(0x28FFFFFF) else Color(0x18FFFFFF))
                    .then(
                        if (inputHighlighted) Modifier.border(2.dp, TvAccentBlue.copy(alpha = 0.92f), Shape16)
                        else Modifier
                    )
                    .then(
                        if (!isEditingText) {
                            Modifier
                                .focusRequester(inputBoxFocusRequester)
                                .then(if (entryFocus != null) Modifier.focusRequester(entryFocus) else Modifier)
                                .onFocusChanged { isInputBoxFocused = it.isFocused }
                                .clickable { isEditingText = true }
                        } else {
                            Modifier
                        }
                    )
                    .padding(horizontal = 20.dp)
            ) {
                NavTabIcon(
                    tab = NavTab.SEARCH,
                    tint = if (inputHighlighted) TvAccentBlue else Color(0xB8E2E8F0),
                    modifier = Modifier.size(22.dp)
                )
                Box(contentAlignment = Alignment.CenterStart, modifier = Modifier.weight(1f)) {
                    if (isEditingText) {
                        if (textFieldValue.text.isEmpty()) {
                            Text(
                                text = "请输入电影、剧集、动漫或演员名...",
                                color = Color(0x78F3F6FC),
                                fontSize = 16.sp,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        BasicTextField(
                            value = textFieldValue,
                            onValueChange = { next ->
                                textFieldValue = next
                                viewModel.updateGlobalSearchQuery(next.text)
                            },
                            singleLine = true,
                            textStyle = TextStyle(
                                color = Color.White,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Medium
                            ),
                            cursorBrush = SolidColor(TvAccentBlue),
                            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                            keyboardActions = KeyboardActions(
                                onSearch = {
                                    isEditingText = false
                                    viewModel.runGlobalSearch(textFieldValue.text)
                                }
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .focusRequester(textFieldFocusRequester)
                                .onFocusChanged { st ->
                                    if (!st.isFocused && isEditingText) {
                                        isEditingText = false
                                    }
                                }
                                .onPreviewKeyEvent { ev ->
                                    if (ev.type != KeyEventType.KeyDown) return@onPreviewKeyEvent false
                                    when (ev.key) {
                                        Key.DirectionDown -> {
                                            isEditingText = false
                                            focusManager.moveFocus(FocusDirection.Down)
                                            true
                                        }
                                        Key.DirectionUp -> {
                                            isEditingText = false
                                            focusManager.moveFocus(FocusDirection.Up)
                                            true
                                        }
                                        Key.DirectionRight -> {
                                            if (textFieldValue.selection.end >= textFieldValue.text.length) {
                                                isEditingText = false
                                                focusManager.moveFocus(FocusDirection.Right)
                                                true
                                            } else {
                                                moveCursor(1)
                                                true
                                            }
                                        }
                                        Key.DirectionLeft -> {
                                            if (textFieldValue.selection.start > 0) {
                                                moveCursor(-1)
                                                true
                                            } else false
                                        }
                                        Key.Back, Key.Escape -> {
                                            isEditingText = false
                                            true
                                        }
                                        else -> false
                                    }
                                }
                        )
                    } else if (textFieldValue.text.isEmpty()) {
                        Text(
                            text = "按确认键输入电影、剧集、动漫或演员名...",
                            color = Color(0x88F3F6FC),
                            fontSize = 16.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    } else {
                        val pos = textFieldValue.selection.start.coerceIn(0, textFieldValue.text.length)
                        val before = textFieldValue.text.substring(0, pos)
                        val after = textFieldValue.text.substring(pos)
                        Text(
                            text = buildAnnotatedString {
                                append(before)
                                withStyle(SpanStyle(color = TvAccentBlue, fontWeight = FontWeight.Black)) {
                                    append("▏")
                                }
                                append(after)
                            },
                            color = Color.White,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Medium,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
                if (hasQuery) {
                    Text(
                        text = "${textFieldValue.selection.start}/${textFieldValue.text.length}",
                        color = Color(0x99CBD5E1),
                        fontSize = 12.sp,
                        fontFamily = FontFamily.Monospace
                    )
                } else if (isInputBoxFocused) {
                    Text(
                        text = "确认键输入",
                        color = TvAccentBlue,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier
                            .clip(Shape10)
                            .background(Color(0x2438BDF8))
                            .padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }

            // Cursor Left (◀)
            TvFocusCard(
                onClick = { moveCursor(-1) },
                shape = Shape14,
                containerColor = if (hasQuery) Color(0x18FFFFFF) else Color(0x0CFFFFFF),
                focusedColor = Color.White,
                focusScale = 1.04f,
                modifier = Modifier
                    .width(50.dp)
                    .fillMaxHeight()
            ) { isFocused ->
                Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                    Text(
                        text = "◀",
                        color = when {
                            isFocused -> TvBgDeep
                            hasQuery -> Color.White
                            else -> Color(0x55CBD5E1)
                        },
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            // Cursor Right (▶)
            TvFocusCard(
                onClick = { moveCursor(1) },
                shape = Shape14,
                containerColor = if (hasQuery) Color(0x18FFFFFF) else Color(0x0CFFFFFF),
                focusedColor = Color.White,
                focusScale = 1.04f,
                modifier = Modifier
                    .width(50.dp)
                    .fillMaxHeight()
            ) { isFocused ->
                Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                    Text(
                        text = "▶",
                        color = when {
                            isFocused -> TvBgDeep
                            hasQuery -> Color.White
                            else -> Color(0x55CBD5E1)
                        },
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            // Backspace Delete at Cursor (⌫ 删除)
            TvFocusCard(
                onClick = { deleteAtCursor() },
                shape = Shape14,
                containerColor = if (hasQuery) Color(0x1EFFFFFF) else Color(0x0CFFFFFF),
                focusedColor = Color.White,
                focusScale = 1.04f,
                modifier = Modifier.fillMaxHeight()
            ) { isFocused ->
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .fillMaxHeight()
                        .padding(horizontal = 16.dp)
                ) {
                    Text(
                        text = "⌫ 删除",
                        color = when {
                            isFocused -> TvBgDeep
                            hasQuery -> Color.White
                            else -> Color(0x55CBD5E1)
                        },
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold,
                        maxLines = 1
                    )
                }
            }

            // Clear All (清空)
            TvFocusCard(
                onClick = {
                    textFieldValue = TextFieldValue("", TextRange(0))
                    viewModel.runGlobalSearch("")
                },
                shape = Shape14,
                containerColor = if (hasQuery || submittedQ.isNotEmpty()) Color(0x18FFFFFF) else Color(0x0CFFFFFF),
                focusedColor = Color.White,
                focusScale = 1.04f,
                modifier = Modifier.fillMaxHeight()
            ) { isFocused ->
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .fillMaxHeight()
                        .padding(horizontal = 16.dp)
                ) {
                    Text(
                        text = "清空",
                        color = when {
                            isFocused -> TvBgDeep
                            hasQuery || submittedQ.isNotEmpty() -> Color.White
                            else -> Color(0x55CBD5E1)
                        },
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold,
                        maxLines = 1
                    )
                }
            }

            // Primary Search CTA (搜索)
            TvFocusCard(
                onClick = {
                    keyboardController?.hide()
                    viewModel.runGlobalSearch(textFieldValue.text)
                },
                shape = Shape14,
                containerColor = Color(0xFFEFF6FF),
                focusedColor = TvAccentBlue,
                focusScale = 1.04f,
                modifier = Modifier.fillMaxHeight()
            ) { isFocused ->
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .fillMaxHeight()
                        .padding(horizontal = 24.dp)
                ) {
                    Text(
                        text = if (uiState.isGlobalSearching) "搜片中..." else "搜索影视",
                        color = if (isFocused) Color.White else TvBgDeep,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1
                    )
                }
            }
        }

        Spacer(Modifier.height(14.dp))

        // 2. Persistent Search History Row (Aligned flush left/right with Search Bar)
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(38.dp)
        ) {
            Text(
                text = "搜索历史",
                color = TvTextSecondary,
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.width(64.dp)
            )
            if (uiState.recentSearches.isEmpty()) {
                Text(
                    text = "暂无记录，搜索过的影视关键词会自动保存在这里",
                    color = Color(0x66CBD5E1),
                    fontSize = 13.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f)
                )
            } else {
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    contentPadding = PaddingValues(vertical = 2.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    items(uiState.recentSearches, key = { "hist_$it" }) { kw ->
                        val isCurrent = submittedQ.equals(kw, ignoreCase = true)
                        TvFocusCard(
                            onClick = {
                                keyboardController?.hide()
                                viewModel.runGlobalSearch(kw)
                            },
                            shape = Shape12,
                            containerColor = if (isCurrent) Color(0x2A38BDF8) else Color(0x14FFFFFF),
                            focusedColor = Color.White,
                            selected = isCurrent,
                            focusScale = 1.045f
                        ) { isFocused ->
                            Text(
                                text = kw,
                                color = if (isFocused) TvBgDeep else Color(0xEBFFFFFF),
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Medium,
                                maxLines = 1,
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp)
                            )
                        }
                    }
                }
                TvFocusCard(
                    onClick = { viewModel.clearSearchHistory() },
                    shape = Shape12,
                    containerColor = Color(0x10FFFFFF),
                    focusedColor = Color.White,
                    focusScale = 1.04f
                ) { isFocused ->
                    Text(
                        text = "清空历史",
                        color = if (isFocused) TvBgDeep else Color(0xAACBD5E1),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp)
                    )
                }
            }
        }

        Spacer(Modifier.height(10.dp))

        // 3. Hot VOD Chips Row (Exact same 64.dp left label baseline as Search History)
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(38.dp)
        ) {
            Text(
                text = "热门搜索",
                color = TvTextSecondary,
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.width(64.dp)
            )
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically,
                contentPadding = PaddingValues(vertical = 2.dp),
                modifier = Modifier.weight(1f)
            ) {
                items(hotChips, key = { "hot_$it" }) { kw ->
                    val isCurrent = submittedQ.equals(kw, ignoreCase = true)
                    TvFocusCard(
                        onClick = {
                            keyboardController?.hide()
                            viewModel.runGlobalSearch(kw)
                        },
                        shape = Shape12,
                        containerColor = if (isCurrent) Color(0x2A38BDF8) else Color(0x10FFFFFF),
                        focusedColor = Color.White,
                        selected = isCurrent,
                        focusScale = 1.045f
                    ) { isFocused ->
                        Text(
                            text = kw,
                            color = if (isFocused) TvBgDeep else Color(0xE6FFFFFF),
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Medium,
                            maxLines = 1,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp)
                        )
                    }
                }
            }
        }

        Spacer(Modifier.height(16.dp))

        // 4. Lower Stage: Discovery Recommendations (before search) OR Aligned Results + Source Filter (after search)
        if (submittedQ.isEmpty()) {
            val recommended = remember(uiState.vodItems, metrics.vodGridColumns) {
                uiState.vodItems.take(metrics.vodGridColumns * 2)
            }
            if (recommended.isNotEmpty()) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 10.dp)
                ) {
                    Text(
                        text = "热播推荐 · 猜你想看",
                        color = Color.White,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "全网 ${uiState.vodSites.count { it.enabled }} 个高速片源已就绪",
                        color = Color(0x88CBD5E1),
                        fontSize = 12.sp
                    )
                }
                LazyVerticalGrid(
                    columns = GridCells.Fixed(metrics.vodGridColumns),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    contentPadding = PaddingValues(top = 4.dp, bottom = 36.dp),
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                ) {
                    gridItems(recommended, key = { "rec_vod_${it.id}" }) { item ->
                        VodPosterCard(
                            item = item,
                            onFocused = {},
                            onClick = { viewModel.openVodItem(item) }
                        )
                    }
                }
            } else {
                Box(modifier = Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "全网高速影视搜索",
                            color = Color.White,
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(Modifier.height(8.dp))
                        Text(
                            text = "聚合全网精选 TVBox 无广高清源 · 点击上方热词或输入片名立即搜片",
                            color = TvTextSecondary,
                            fontSize = 14.sp
                        )
                    }
                }
            }
        } else if (uiState.isGlobalSearching && allMatches.isEmpty()) {
            Box(modifier = Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    CinemaFluidSpinner(size = 42.dp)
                    Spacer(Modifier.height(14.dp))
                    Text(
                        text = "正在聚合多源极速检索「$submittedQ」...",
                        color = Color(0xCCE2E8F0),
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        } else if (allMatches.isEmpty()) {
            Box(modifier = Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "暂未找到与「$submittedQ」相关的影视",
                        color = Color.White,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = "试试缩短片名关键词，或直接点击上方热门搜索",
                        color = TvTextSecondary,
                        fontSize = 13.sp
                    )
                    Spacer(Modifier.height(18.dp))
                    TvActionButton(
                        label = "清空关键词",
                        onClick = {
                            textFieldValue = TextFieldValue("", TextRange(0))
                            viewModel.runGlobalSearch("")
                        }
                    )
                }
            }
        } else {
            // Aligned Result Summary + Per-Source Filter Bar
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp)
            ) {
                Text(
                    text = "「$submittedQ」共找到 ${visibleMatches.size} 部影视",
                    color = Color.White,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1
                )
                if (siteCounts.size > 1) {
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.weight(1f)
                    ) {
                        item(key = "sf_all") {
                            val active = uiState.globalSearchSiteFilter == "全部"
                            TvFocusCard(
                                onClick = { viewModel.selectGlobalSearchSiteFilter("全部") },
                                shape = Shape10,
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
                        items(siteCounts, key = { "sf_${it.key}" }) { (siteName, count) ->
                            val active = uiState.globalSearchSiteFilter == siteName
                            TvFocusCard(
                                onClick = { viewModel.selectGlobalSearchSiteFilter(siteName) },
                                shape = Shape10,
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
                }
            }

            LazyVerticalGrid(
                columns = GridCells.Fixed(metrics.vodGridColumns),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                contentPadding = PaddingValues(top = 4.dp, bottom = 40.dp),
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ) {
                gridItems(visibleMatches, key = { "gs_vod_${it.id}" }) { item ->
                    VodPosterCard(
                        item = item,
                        onFocused = {},
                        onClick = { viewModel.openVodItem(item) }
                    )
                }
            }
        }
    }
}

@Composable
private fun GlobalVodResultCard(
    item: VodItem,
    onClick: () -> Unit
) {
    TvFocusCard(
        onClick = onClick,
        shape = Shape16,
        containerColor = TvSurface,
        focusedColor = Color(0xFF1E2B44),
        focusScale = 1.035f,
        modifier = Modifier
            .fillMaxWidth()
            .height(106.dp)
    ) { isFocused ->
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxSize()
                .padding(10.dp)
        ) {
            TvPosterImage(
                url = item.posterUrl,
                title = item.title,
                modifier = Modifier
                    .width(62.dp)
                    .fillMaxHeight()
                    .clip(Shape10)
            )
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = item.title,
                    color = Color.White,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = "${item.siteName} · ${item.remarks.ifBlank { "${item.episodes.size}集" }}",
                    color = if (isFocused) TvAccentBlue else TvTextSecondary,
                    fontSize = 11.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Composable
private fun GlobalKtvResultCard(
    song: KtvSong,
    onClick: () -> Unit
) {
    TvFocusCard(
        onClick = onClick,
        shape = Shape16,
        containerColor = TvSurface,
        focusedColor = Color(0xFF281C44),
        focusScale = 1.035f,
        modifier = Modifier
            .fillMaxWidth()
            .height(82.dp)
    ) { isFocused ->
        Column(
            verticalArrangement = Arrangement.Center,
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp)
        ) {
            Text(
                text = "♪ ${song.title}",
                color = Color.White,
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(Modifier.height(3.dp))
            Text(
                text = song.artist,
                color = if (isFocused) Color(0xFFE879F9) else TvTextSecondary,
                fontSize = 12.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

// =============================================================================
// Tab 1: Obsidian Live TV Lobby (Live Hero Preview Stage + Category Pills + 4-Col Grid)
// =============================================================================

@Composable
private fun LiveLobbyScreen(
    uiState: OpenTvUiState,
    viewModel: OpenTvViewModel
) {
    val categories = remember(uiState.channels, uiState.favoriteChannelIds) {
        viewModel.buildAvailableCategories(uiState.channels, uiState.favoriteChannelIds)
    }
    val visibleChannels = remember(uiState.channels, uiState.selectedCategory, uiState.favoriteChannelIds) {
        when (uiState.selectedCategory) {
            "全部" -> uiState.channels
            "我的收藏" -> uiState.channels.filter { it.id in uiState.favoriteChannelIds }
            else -> uiState.channels.filter { it.category == uiState.selectedCategory }
        }
    }
    val heroChannel = remember(uiState.channels, uiState.previewLiveChannelId, uiState.activeLiveChannel) {
        uiState.channels.find { it.id == uiState.previewLiveChannelId }
            ?: uiState.activeLiveChannel
            ?: uiState.channels.firstOrNull()
    }

    val metrics = LocalTvMetrics.current

    Column(modifier = Modifier.fillMaxSize()) {
        // Clamped Live Preview Hero Stage (Netflix Borderless Full-Bleed Atmospheric Stage extending under transparent top bar)
        if (heroChannel != null) {
            val isFav = heroChannel.id in uiState.favoriteChannelIds
            LiveHeroPreviewStage(
                channel = heroChannel,
                isFavorite = isFav,
                onPlay = { viewModel.playLiveChannel(heroChannel, 0) },
                onToggleFav = { viewModel.toggleFavorite(heroChannel) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(196.dp + metrics.headerHeight)
            )
        } else {
            Spacer(Modifier.height(metrics.headerHeight + 6.dp))
        }

        Spacer(Modifier.height(10.dp))

        // Single-Row Scrollable Category Pills + Sync Refresh Button
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = metrics.horizontalPadding)
        ) {
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(vertical = 4.dp, horizontal = 2.dp),
                modifier = Modifier.weight(1f)
            ) {
                items(categories, key = { it }) { cat ->
                    val selected = cat == uiState.selectedCategory
                    TvFocusCard(
                        onClick = { viewModel.selectCategory(cat) },
                        shape = Shape12,
                        containerColor = if (selected) Color.White else Color(0x14FFFFFF),
                        focusedColor = Color.White,
                        selected = selected,
                        focusScale = 1.045f
                    ) { isFocused ->
                        Text(
                            text = cat,
                            color = if (isFocused || selected) TvBgDeep else Color(0xCCFFFFFF),
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold,
                            maxLines = 1,
                            modifier = Modifier.padding(horizontal = 15.dp, vertical = 8.dp)
                        )
                    }
                }
            }

            TvActionButton(
                label = if (uiState.isSyncingLive) "同步中..." else "刷新 (${uiState.channels.size})",
                onClick = { viewModel.syncLiveChannels() }
            )
        }

        Spacer(Modifier.height(4.dp))

        if (uiState.isSyncingLive && uiState.channels.isEmpty()) {
            LazyVerticalGrid(
                columns = GridCells.Fixed(metrics.liveGridColumns),
                horizontalArrangement = Arrangement.spacedBy(14.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
                contentPadding = PaddingValues(start = metrics.horizontalPadding, end = metrics.horizontalPadding, top = 10.dp, bottom = 36.dp),
                modifier = Modifier.weight(1f).fillMaxWidth()
            ) {
                items(12) {
                    CinemaSkeletonCard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(102.dp)
                    )
                }
            }
        } else if (visibleChannels.isEmpty()) {
            Box(modifier = Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                Text(
                    text = if (uiState.selectedCategory == "我的收藏") "尚未收藏频道，可点击上方收藏按钮或在全屏菜单中收藏" else "当前分类暂无可用频道",
                    color = TvTextSecondary,
                    fontSize = 14.sp
                )
            }
        } else {
            LazyVerticalGrid(
                columns = GridCells.Fixed(metrics.liveGridColumns),
                horizontalArrangement = Arrangement.spacedBy(14.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
                contentPadding = PaddingValues(start = metrics.horizontalPadding, end = metrics.horizontalPadding, top = 10.dp, bottom = 44.dp),
                modifier = Modifier.weight(1f).fillMaxWidth()
            ) {
                gridItems(
                    items = visibleChannels,
                    key = { it.id },
                    contentType = { "live_card" }
                ) { channel ->
                    LiveChannelCard(
                        channel = channel,
                        isFavorite = channel.id in uiState.favoriteChannelIds,
                        isLastPlayed = uiState.activeLiveChannel?.id == channel.id,
                        onFocused = { viewModel.focusPreviewChannel(channel.id) },
                        onClick = { viewModel.playLiveChannel(channel, 0) }
                    )
                }
            }
        }
    }
}

@Composable
private fun LiveHeroPreviewStage(
    channel: LiveChannel,
    isFavorite: Boolean,
    onPlay: () -> Unit,
    onToggleFav: () -> Unit,
    modifier: Modifier = Modifier
) {
    val metrics = LocalTvMetrics.current
    val t = rememberVSyncSeconds()
    Box(
        modifier = modifier
            .background(Color.Transparent)
    ) {
        // Seamless Netflix-Style Atmospheric Broadcast Glow (zero borders, melts into TvBgDeep)
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            val cx = w * 0.78f + kotlin.math.sin(t * 0.55f) * w * 0.025f
            val cy = h * 0.42f
            drawRect(
                brush = Brush.radialGradient(
                    colors = listOf(
                        Color(0x382563EB),
                        Color(0x160EA5E9),
                        Color.Transparent
                    ),
                    center = Offset(cx, cy),
                    radius = w * 0.44f
                )
            )
        }

        // Seamless bottom fade into background canvas
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        0.0f to Color.Transparent,
                        0.72f to Color.Transparent,
                        1.0f to TvBgDeep.copy(alpha = 0.85f)
                    )
                )
        )

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier
                .fillMaxSize()
                .padding(
                    start = metrics.horizontalPadding,
                    end = metrics.horizontalPadding,
                    top = metrics.headerHeight + 6.dp,
                    bottom = 14.dp
                )
        ) {
            Column(
                verticalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
            ) {
                // Badges Row
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(Color(0xFFEF4444))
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
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Black,
                            letterSpacing = 0.8.sp
                        )
                    }

                    Text(
                        text = "频道 ${String.format("%03d", channel.number)} · ${channel.category}",
                        color = Color(0xCCFFFFFF),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(Color(0x18FFFFFF))
                            .padding(horizontal = 11.dp, vertical = 4.dp)
                    )

                    Text(
                        text = "${channel.routes.size} 条高速容灾线路",
                        color = TvAccentEmerald,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(Color(0x1E10B981))
                            .padding(horizontal = 11.dp, vertical = 4.dp)
                    )
                }

                // Channel Title & Info
                Column {
                    Text(
                        text = channel.name,
                        color = Color.White,
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = "支持全屏按「菜单」键随时切换播放线路、清晰度与画面比例",
                        color = Color(0xA6CBD5E1),
                        fontSize = 12.sp,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                // Hero CTAs
                val entryFocus = LocalContentFocusRequester.current
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    TvActionButton(
                        label = "▶ 全屏观看直播",
                        primary = true,
                        onClick = onPlay,
                        modifier = if (entryFocus != null) Modifier.focusRequester(entryFocus) else Modifier
                    )
                    TvActionButton(
                        label = if (isFavorite) "★ 已收藏频道" else "☆ 收藏频道",
                        onClick = onToggleFav
                    )
                }
            }

            // Right Floating Borderless Channel Emblem
            if (channel.logoUrl.isNotBlank()) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(width = 160.dp, height = 88.dp)
                        .clip(Shape16)
                        .background(Color(0x0AFFFFFF))
                        .padding(14.dp)
                ) {
                    TvPosterImage(
                        url = channel.logoUrl,
                        title = channel.name,
                        contentScale = ContentScale.Fit,
                        showFallbackText = false,
                        modifier = Modifier.fillMaxSize()
                    )
                }
            }
        }
    }
}

@Composable
private fun LiveChannelCard(
    channel: LiveChannel,
    isFavorite: Boolean,
    isLastPlayed: Boolean,
    onFocused: () -> Unit,
    onClick: () -> Unit
) {
    TvFocusCard(
        onClick = onClick,
        shape = Shape16,
        containerColor = TvSurface,
        focusedColor = Color(0xFF1F2D46),
        selected = isLastPlayed,
        focusScale = 1.035f,
        onFocused = onFocused,
        modifier = Modifier
            .fillMaxWidth()
            .height(102.dp)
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
                Row(verticalAlignment = Alignment.CenterVertically) {
                    if (channel.logoUrl.isNotBlank()) {
                        TvPosterImage(
                            url = channel.logoUrl,
                            title = channel.name,
                            contentScale = ContentScale.Fit,
                            showFallbackText = false,
                            modifier = Modifier
                                .size(width = 38.dp, height = 20.dp)
                                .clip(Shape10)
                        )
                        Spacer(Modifier.width(8.dp))
                    }
                    Text(
                        text = String.format("%03d", channel.number),
                        color = if (isFocused) TvAccentBlue else TvTextSecondary,
                        fontSize = 12.sp,
                        fontFamily = FontFamily.Monospace,
                        fontWeight = FontWeight.Bold
                    )
                }
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (isFavorite) {
                        Text(text = "★", color = TvAccentAmber, fontSize = 12.sp)
                    }
                    Text(
                        text = "${channel.routes.size} 线",
                        color = TvTextSecondary,
                        fontSize = 11.sp
                    )
                }
            }

            Column {
                Text(
                    text = channel.name,
                    color = Color.White,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    text = channel.category,
                    color = if (isFocused) Color(0xCCFFFFFF) else TvTextSecondary,
                    fontSize = 11.sp,
                    maxLines = 1
                )
            }
        }
    }
}

// =============================================================================
// Fullscreen Live TV Player + Channel Drawer (OK) + Player Settings Menu (MENU Key!)
// =============================================================================

@Composable
private fun FullscreenLivePlayer(
    uiState: OpenTvUiState,
    playerState: PlayerUiState,
    exoPlayer: ExoPlayer,
    viewModel: OpenTvViewModel
) {
    val activeChannel = uiState.activeLiveChannel
    val retryFocus = remember { FocusRequester() }

    LaunchedEffect(playerState.errorMessage) {
        if (playerState.errorMessage != null) {
            delay(80L)
            runCatching { retryFocus.requestFocus() }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {
        NativeExoVideoSurface(
            exoPlayer = exoPlayer,
            aspectMode = uiState.settings.aspectMode,
            modifier = Modifier.fillMaxSize()
        )

        if (uiState.settings.alwaysOnClock && !uiState.showOsd && !uiState.showLiveDrawer && !uiState.showLiveMenu) {
            LiveCornerClock(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(top = 24.dp, end = 34.dp)
            )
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
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0xA605080F)),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .clip(Shape24)
                        .background(Color(0xEC111827))
                        .border(1.dp, Color(0x28FFFFFF), Shape24)
                        .padding(horizontal = 34.dp, vertical = 28.dp)
                ) {
                    Text(
                        text = "${activeChannel?.name ?: "直播频道"} 暂时无法播放",
                        color = Color.White,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(Modifier.height(6.dp))
                    Text(
                        text = playerState.errorMessage,
                        color = TvTextSecondary,
                        fontSize = 13.sp
                    )
                    Spacer(Modifier.height(20.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        TvActionButton(
                            label = "重试当前线路",
                            primary = true,
                            onClick = {
                                if (activeChannel != null) {
                                    viewModel.playLiveChannel(activeChannel, uiState.activeLiveRouteIdx)
                                }
                            },
                            modifier = Modifier.focusRequester(retryFocus)
                        )
                        if (activeChannel != null && activeChannel.routes.size > 1) {
                            TvActionButton(
                                label = "切换下一线路",
                                onClick = { viewModel.switchLiveRoute(1) }
                            )
                        }
                        TvActionButton(
                            label = "换源 / 画质",
                            onClick = { viewModel.toggleLiveMenu() }
                        )
                        TvActionButton(
                            label = "返回大厅",
                            onClick = { viewModel.exitFullscreenPlayer() }
                        )
                    }
                }
            }
        }

        // Auto-hiding Obsidian Glass Live OSD Bottom Bar
        TvFadeOverlay(
            visible = uiState.showOsd && !uiState.showLiveDrawer && !uiState.showLiveMenu && playerState.errorMessage == null,
            modifier = Modifier.align(Alignment.BottomCenter)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 36.dp, vertical = 26.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(Shape22)
                        .background(Color(0xD80D1220))
                        .border(1.dp, Color(0x22FFFFFF), Shape22)
                        .padding(horizontal = 24.dp, vertical = 18.dp)
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            if (activeChannel != null) {
                                Text(
                                    text = String.format("%03d", activeChannel.number),
                                    color = Color(0x88FFFFFF),
                                    fontSize = 16.sp,
                                    fontFamily = FontFamily.Monospace,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(Modifier.width(10.dp))
                            }
                            Text(
                                text = activeChannel?.name ?: "电视直播",
                                color = Color.White,
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Bold,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Spacer(Modifier.width(12.dp))
                            Text(
                                text = "${playerState.qualityBadge} · ${playerState.selectedQualityLabel}",
                                color = TvAccentEmerald,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier
                                    .clip(Shape10)
                                    .background(Color(0x2434D399))
                                    .padding(horizontal = 9.dp, vertical = 3.dp)
                            )
                            if (activeChannel != null) {
                                Spacer(Modifier.width(8.dp))
                                Text(
                                    text = "线路 ${uiState.activeLiveRouteIdx + 1}/${activeChannel.routes.size}",
                                    color = Color(0xEEFFFFFF),
                                    fontSize = 12.sp,
                                    modifier = Modifier
                                        .clip(Shape10)
                                        .background(Color(0x22FFFFFF))
                                        .padding(horizontal = 9.dp, vertical = 3.dp)
                                )
                            }
                        }
                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = "↑↓ 快速切台  ·  ←→ 换线路  ·  OK 频道列表  ·  菜单键 换源/清晰度/画面比例  ·  返回 退出",
                            color = TvTextSecondary,
                            fontSize = 12.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }

                    Spacer(Modifier.width(16.dp))

                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        TvActionButton(
                            label = "菜单 / 换源画质",
                            accent = TvAccentBlue,
                            onClick = { viewModel.toggleLiveMenu() }
                        )
                        TvActionButton(
                            label = "选台列表",
                            primary = true,
                            onClick = { viewModel.toggleLiveDrawer() }
                        )
                    }
                }
            }
        }

        // Left Slide-In Channel List Drawer (Opens on OK)
        TvSlideDrawerContainer(
            visible = uiState.showLiveDrawer,
            fromRight = false,
            modifier = Modifier.align(Alignment.CenterStart)
        ) {
            LiveChannelDrawer(uiState = uiState, viewModel = viewModel)
        }

        // Right Slide-In Player Settings Menu Drawer (Opens on MENU Key: Switch Source / Resolution / Aspect Ratio!)
        TvSlideDrawerContainer(
            visible = uiState.showLiveMenu,
            fromRight = true,
            modifier = Modifier.align(Alignment.CenterEnd)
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
            .width(430.dp)
            .background(Color(0xF40B101D))
            .border(1.dp, Color(0x24FFFFFF))
            .padding(24.dp)
    ) {
        // Header
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "直播播放菜单",
                    color = Color.White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "${activeChannel?.name ?: "直播频道"} · 切换播放源、分辨率与比例",
                    color = TvTextSecondary,
                    fontSize = 12.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            TvActionButton(
                label = "收起",
                onClick = { viewModel.closeLiveMenu() }
            )
        }

        Spacer(Modifier.height(16.dp))

        Column(
            verticalArrangement = Arrangement.spacedBy(18.dp),
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
        ) {
            // Section 1: Switch Live Source / Route
            if (activeChannel != null) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "切换直播源 / 线路（共 ${activeChannel.routes.size} 路）",
                        color = TvAccentBlue,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold
                    )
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
                            shape = Shape12,
                            containerColor = if (isCurrent) Color(0x2838BDF8) else Color(0x12FFFFFF),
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
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "线路 ${idx + 1}${if (hostLabel.isNotBlank()) " · $hostLabel" else ""}",
                                        color = if (isFocused) TvBgDeep else Color.White,
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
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

            // Section 2: Resolution / Video Quality Selector (Real Media3 Tracks)
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "清晰度 / 分辨率（当前：${playerState.qualityBadge}）",
                    color = TvAccentBlue,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold
                )
                playerState.availableQualities.forEachIndexed { qIdx, opt ->
                    val isSelected = playerState.selectedMaxHeight == opt.maxHeight
                    val mod = if (activeChannel == null && qIdx == 0) {
                        Modifier.fillMaxWidth().focusRequester(firstControlFocus)
                    } else {
                        Modifier.fillMaxWidth()
                    }
                    TvFocusCard(
                        onClick = { viewModel.selectVideoQuality(opt.maxHeight) },
                        shape = Shape12,
                        containerColor = if (isSelected) Color(0x2834D399) else Color(0x12FFFFFF),
                        focusedColor = Color.White,
                        selected = isSelected,
                        focusScale = 1.03f,
                        modifier = mod
                    ) { isFocused ->
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 14.dp, vertical = 10.dp)
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = opt.label,
                                    color = if (isFocused) TvBgDeep else Color.White,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.SemiBold
                                )
                                if (opt.detail.isNotBlank()) {
                                    Text(
                                        text = opt.detail,
                                        color = if (isFocused) Color(0xFF334155) else TvTextSecondary,
                                        fontSize = 11.sp
                                    )
                                }
                            }
                            if (isSelected) {
                                Text(
                                    text = "✓ 已选",
                                    color = if (isFocused) TvBgDeep else TvAccentEmerald,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }

            // Section 3: Aspect Ratio
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "画面比例",
                    color = TvAccentBlue,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold
                )
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    AspectMode.entries.forEach { mode ->
                        val active = uiState.settings.aspectMode == mode
                        TvFocusCard(
                            onClick = {
                                viewModel.updateSettings(uiState.settings.copy(aspectMode = mode))
                                viewModel.showToast("画面比例：${mode.label}")
                            },
                            shape = Shape12,
                            containerColor = if (active) Color.White else Color(0x14FFFFFF),
                            focusedColor = Color.White,
                            selected = active,
                            focusScale = 1.04f,
                            modifier = Modifier.weight(1f)
                        ) { isFocused ->
                            Text(
                                text = mode.label,
                                color = if (isFocused || active) TvBgDeep else Color.White,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold,
                                textAlign = TextAlign.Center,
                                maxLines = 1,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 10.dp, horizontal = 4.dp)
                            )
                        }
                    }
                }
            }

            // Section 4: Quick Controls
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
                            label = if (isFav) "★ 取消收藏" else "☆ 收藏本台",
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
                    title = "断流 9 秒自动换源",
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

@Composable
private fun LiveChannelDrawer(
    uiState: OpenTvUiState,
    viewModel: OpenTvViewModel
) {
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
    val channelListState = rememberLazyListState()
    val activeFocusRequester = remember { FocusRequester() }
    val activeIdx = remember(list, uiState.activeLiveChannel) {
        list.indexOfFirst { it.id == uiState.activeLiveChannel?.id }.coerceAtLeast(0)
    }

    LaunchedEffect(uiState.showLiveDrawer, uiState.selectedCategory) {
        if (uiState.showLiveDrawer && list.isNotEmpty()) {
            channelListState.scrollToItem((activeIdx - 2).coerceAtLeast(0))
            delay(90L)
            runCatching { activeFocusRequester.requestFocus() }
        }
    }

    Row(
        modifier = Modifier
            .fillMaxHeight()
            .width(560.dp)
            .background(Color(0xEE090E19))
            .border(1.dp, Color(0x22FFFFFF))
            .padding(vertical = 22.dp, horizontal = 18.dp)
    ) {
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier
                .width(148.dp)
                .fillMaxHeight()
        ) {
            items(categories, key = { it }) { cat ->
                val active = cat == uiState.selectedCategory
                TvFocusCard(
                    onClick = { viewModel.selectCategory(cat) },
                    shape = Shape12,
                    containerColor = if (active) Color(0xFF1F2D45) else Color.Transparent,
                    focusedColor = Color.White,
                    selected = active,
                    focusScale = 1.04f,
                    modifier = Modifier.fillMaxWidth()
                ) { isFocused ->
                    Text(
                        text = cat,
                        color = if (isFocused) TvBgDeep else if (active) Color.White else TvTextSecondary,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp)
                    )
                }
            }
        }

        Spacer(Modifier.width(14.dp))

        Column(modifier = Modifier.weight(1f).fillMaxHeight()) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp)
            ) {
                Text(
                    text = "${uiState.selectedCategory} (${list.size})",
                    color = Color.White,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold
                )
                TvActionButton(
                    label = "收起",
                    onClick = { viewModel.toggleLiveDrawer() }
                )
            }

            LazyColumn(
                state = channelListState,
                verticalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(vertical = 4.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                itemsIndexed(list, key = { _, ch -> ch.id }) { idx, ch ->
                    val playing = uiState.activeLiveChannel?.id == ch.id
                    val isFav = ch.id in uiState.favoriteChannelIds
                    val itemMod = if (idx == activeIdx) {
                        Modifier.fillMaxWidth().focusRequester(activeFocusRequester)
                    } else {
                        Modifier.fillMaxWidth()
                    }
                    TvFocusCard(
                        onClick = { viewModel.playLiveChannel(ch, 0) },
                        shape = Shape12,
                        containerColor = if (playing) Color(0xFF1D2B42) else Color(0x12FFFFFF),
                        focusedColor = Color.White,
                        selected = playing,
                        focusScale = 1.035f,
                        modifier = itemMod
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
                                modifier = Modifier.weight(1f)
                            ) {
                                Text(
                                    text = String.format("%03d", ch.number),
                                    color = if (isFocused) Color(0xFF334155) else TvTextSecondary,
                                    fontSize = 11.sp,
                                    fontFamily = FontFamily.Monospace
                                )
                                Spacer(Modifier.width(10.dp))
                                Text(
                                    text = ch.name,
                                    color = if (isFocused) TvBgDeep else Color.White,
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                            if (isFav) {
                                Text(
                                    text = "★",
                                    color = if (isFocused) Color(0xFFD97706) else TvAccentAmber,
                                    fontSize = 13.sp
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

// =============================================================================
// Tab 2: Obsidian VOD Stage (Focused Movie Hero Banner + Toolbar + 5-Col 2:3 Grid)
// =============================================================================

@Composable
private fun VodScreen(
    uiState: OpenTvUiState,
    viewModel: OpenTvViewModel
) {
    val gridState = rememberLazyGridState()
    val activeSite = remember(uiState.vodSites, uiState.activeVodSiteId) {
        uiState.vodSites.find { it.id == uiState.activeVodSiteId } ?: uiState.vodSites.firstOrNull()
    }
    val spotlightItem = remember(uiState.vodItems, uiState.spotlightVodId) {
        uiState.vodItems.find { it.id == uiState.spotlightVodId } ?: uiState.vodItems.firstOrNull()
    }
    val latestWatch = uiState.vodHistory.firstOrNull()

    LaunchedEffect(gridState, uiState.vodHasMore, uiState.isLoadingMoreVod, uiState.vodItems.size) {
        snapshotFlow {
            val info = gridState.layoutInfo
            val lastVisible = info.visibleItemsInfo.lastOrNull()?.index ?: 0
            lastVisible to info.totalItemsCount
        }
            .distinctUntilChanged()
            .collect { (lastVisible, total) ->
                if (total > 0 && lastVisible >= total - 15 && uiState.vodHasMore && !uiState.isLoadingMoreVod) {
                    viewModel.loadMoreVod()
                }
            }
    }

    val metrics = LocalTvMetrics.current

    Column(modifier = Modifier.fillMaxSize()) {
        // Netflix-Style Seamless Full-Bleed Movie Hero Banner (Extends seamlessly to y=0 behind transparent top bar)
        if (spotlightItem != null) {
            VodHeroBanner(
                item = spotlightItem,
                latestWatch = latestWatch,
                onPlayNow = { viewModel.playVodEpisode(spotlightItem, 0) },
                onOpenDetail = { viewModel.openVodItem(spotlightItem) },
                onResumeHistory = { rec -> viewModel.resumeVodFromHistory(rec) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(202.dp + metrics.headerHeight)
            )
        } else {
            Spacer(Modifier.height(metrics.headerHeight + 6.dp))
        }

        Spacer(Modifier.height(10.dp))

        // Single Clean Toolbar Row: Left Genre Pills + Right Cloud Source Switcher
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = metrics.horizontalPadding)
        ) {
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(vertical = 4.dp, horizontal = 2.dp),
                modifier = Modifier.weight(1f)
            ) {
                item(key = "cat_all") {
                    val active = uiState.activeVodTypeId.isEmpty() && uiState.submittedVodSearch.isBlank()
                    val entryFocus = LocalContentFocusRequester.current
                    TvFocusCard(
                        onClick = { viewModel.selectVodCategory("") },
                        shape = Shape12,
                        containerColor = if (active) Color.White else Color(0x14FFFFFF),
                        focusedColor = Color.White,
                        selected = active,
                        focusScale = 1.045f,
                        modifier = if (entryFocus != null) Modifier.focusRequester(entryFocus) else Modifier
                    ) { isFocused ->
                        Text(
                            text = "最新推荐",
                            color = if (isFocused || active) TvBgDeep else Color(0xCCFFFFFF),
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                        )
                    }
                }
                items(uiState.vodCategories.take(14), key = { "vcat_${it.id}" }) { cat ->
                    val active = uiState.activeVodTypeId == cat.id && uiState.submittedVodSearch.isBlank()
                    TvFocusCard(
                        onClick = { viewModel.selectVodCategory(cat.id) },
                        shape = Shape12,
                        containerColor = if (active) Color.White else Color(0x14FFFFFF),
                        focusedColor = Color.White,
                        selected = active,
                        focusScale = 1.045f
                    ) { isFocused ->
                        Text(
                            text = cat.name,
                            color = if (isFocused || active) TvBgDeep else Color(0xCCFFFFFF),
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold,
                            maxLines = 1,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                        )
                    }
                }
            }

            TvActionButton(
                label = "片源：${activeSite?.name ?: "默认"} ▾",
                accent = TvAccentBlue,
                onClick = { viewModel.cycleNextVodSite() }
            )
            TvActionButton(
                label = "全网搜片",
                onClick = { viewModel.selectTab(NavTab.SEARCH) }
            )
        }

        Spacer(Modifier.height(4.dp))

        if (uiState.isLoadingVod) {
            LazyVerticalGrid(
                columns = GridCells.Fixed(metrics.vodGridColumns),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                contentPadding = PaddingValues(start = metrics.horizontalPadding, end = metrics.horizontalPadding, top = 10.dp, bottom = 40.dp),
                modifier = Modifier.weight(1f).fillMaxWidth()
            ) {
                items(10) {
                    CinemaSkeletonCard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(0.67f)
                    )
                }
            }
        } else if (uiState.vodItems.isEmpty()) {
            Box(modifier = Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                Text(
                    text = "当前片源暂未返回内容，点击右上角「片源」按钮一键切换高速节点",
                    color = TvTextSecondary,
                    fontSize = 14.sp
                )
            }
        } else {
            LazyVerticalGrid(
                state = gridState,
                columns = GridCells.Fixed(metrics.vodGridColumns),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                contentPadding = PaddingValues(start = metrics.horizontalPadding, end = metrics.horizontalPadding, top = 10.dp, bottom = 44.dp),
                modifier = Modifier.weight(1f).fillMaxWidth()
            ) {
                gridItemsIndexed(
                    items = uiState.vodItems,
                    key = { _, item -> item.id },
                    contentType = { _, _ -> "vod_card" }
                ) { idx, item ->
                    VodPosterCard(
                        item = item,
                        onFocused = {
                            viewModel.focusSpotlightVod(item.id)
                            if (idx >= uiState.vodItems.size - 15 && uiState.vodHasMore && !uiState.isLoadingMoreVod) {
                                viewModel.loadMoreVod()
                            }
                        },
                        onClick = { viewModel.openVodItem(item) }
                    )
                }

                item(
                    key = "vod_footer",
                    span = { GridItemSpan(maxLineSpan) }
                ) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 16.dp)
                    ) {
                        when {
                            uiState.isLoadingMoreVod -> {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    CinemaFluidSpinner(size = 24.dp)
                                    Text(
                                        text = "正在自动加载更多影片（第 ${uiState.vodPage + 1} 页）...",
                                        color = TvTextSecondary,
                                        fontSize = 13.sp
                                    )
                                }
                            }
                            uiState.vodHasMore -> {
                                Text(
                                    text = "继续下滑自动加载更多 · 已展示 ${uiState.vodItems.size} 部",
                                    color = Color(0x8894A3B8),
                                    fontSize = 12.sp
                                )
                            }
                            else -> {
                                Text(
                                    text = "已加载全部 ${uiState.vodItems.size} 部影片",
                                    color = Color(0x8894A3B8),
                                    fontSize = 12.sp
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
private fun VodHeroBanner(
    item: VodItem,
    latestWatch: VodWatchRecord?,
    onPlayNow: () -> Unit,
    onOpenDetail: () -> Unit,
    onResumeHistory: (VodWatchRecord) -> Unit,
    modifier: Modifier = Modifier
) {
    val metrics = LocalTvMetrics.current
    Box(
        modifier = modifier
            .background(Color.Transparent)
    ) {
        // Right Full-Bleed Movie Artwork (melts seamlessly into TvBgDeep on left, top, bottom & right)
        TvPosterImage(
            url = item.posterUrl,
            title = item.title,
            contentScale = ContentScale.Crop,
            showFallbackText = false,
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .fillMaxWidth(0.62f)
                .fillMaxHeight()
                .alpha(0.68f)
        )

        // Seamless Horizontal Feather Scrim (left solid blend -> transparent artwork -> soft right vignette)
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.horizontalGradient(
                        0.0f to TvBgDeep,
                        0.36f to TvBgDeep.copy(alpha = 0.96f),
                        0.58f to TvBgDeep.copy(alpha = 0.62f),
                        0.82f to Color.Transparent,
                        1.0f to TvBgDeep.copy(alpha = 0.35f)
                    )
                )
        )

        // Seamless Vertical Feather Scrim (soft top veil keeps floating transparent header legible while artwork glows through)
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        0.0f to TvBgDeep.copy(alpha = 0.24f),
                        0.24f to Color.Transparent,
                        0.72f to Color.Transparent,
                        1.0f to TvBgDeep.copy(alpha = 0.72f)
                    )
                )
        )

        Column(
            verticalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier
                .fillMaxHeight()
                .fillMaxWidth(0.64f)
                .padding(
                    start = metrics.horizontalPadding,
                    end = metrics.horizontalPadding,
                    top = metrics.headerHeight + 6.dp,
                    bottom = 14.dp
                )
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = item.siteName,
                    color = Color.White,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(Color(0x3038BDF8))
                        .padding(horizontal = 10.dp, vertical = 3.dp)
                )
                val metaText = listOf(item.year, item.typeName, item.remarks)
                    .filter { it.isNotBlank() }
                    .joinToString(" · ")
                if (metaText.isNotBlank()) {
                    Text(
                        text = metaText,
                        color = Color(0xCCFFFFFF),
                        fontSize = 12.sp,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            Column {
                Text(
                    text = item.title,
                    color = Color.White,
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = item.summary.ifBlank {
                        if (item.actors.isNotBlank()) "主演：${item.actors}" else "云端多源高速秒播 · 共 ${item.episodes.size} 集"
                    },
                    color = Color(0xA6CBD5E1),
                    fontSize = 12.sp,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                TvActionButton(
                    label = "▶ 立即播放",
                    primary = true,
                    onClick = onPlayNow
                )
                TvActionButton(
                    label = "选集详情 (${item.episodes.size})",
                    onClick = onOpenDetail
                )
                if (latestWatch != null) {
                    TvActionButton(
                        label = "续播：${latestWatch.title.take(6)}",
                        accent = TvAccentBlue,
                        onClick = { onResumeHistory(latestWatch) }
                    )
                }
            }
        }
    }
}

@Composable
private fun VodPosterCard(
    item: VodItem,
    onFocused: () -> Unit,
    onClick: () -> Unit
) {
    // Pure Borderless Netflix Artwork Card with seamless bottom gradient typography
    TvFocusCard(
        onClick = onClick,
        shape = Shape14,
        containerColor = Color(0xFF0E1320),
        focusedColor = Color(0xFF141C2E),
        focusScale = 1.045f,
        onFocused = onFocused,
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(0.68f)
    ) { isFocused ->
        Box(modifier = Modifier.fillMaxSize()) {
            TvPosterImage(
                url = item.posterUrl,
                title = item.title,
                modifier = Modifier.fillMaxSize()
            )
            // Seamless bottom cinematic gradient scrim melting title into artwork
            Box(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .fillMaxHeight(0.46f)
                    .background(
                        Brush.verticalGradient(
                            0.0f to Color.Transparent,
                            0.45f to Color(0x99060910),
                            1.0f to Color(0xEA060910)
                        )
                    )
            )
            if (item.remarks.isNotBlank()) {
                Text(
                    text = item.remarks,
                    color = Color(0xF0FFFFFF),
                    fontSize = 10.sp,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(8.dp)
                        .clip(Shape10)
                        .background(Color(0xA6050810))
                        .padding(horizontal = 7.dp, vertical = 3.dp)
                )
            }
            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .fillMaxWidth()
                    .padding(horizontal = 11.dp, vertical = 10.dp)
            ) {
                Text(
                    text = item.title,
                    color = if (isFocused) Color.White else TvTextPrimary,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    text = "${item.siteName} · ${item.episodes.size}集",
                    color = if (isFocused) Color(0xDDFFFFFF) else Color(0xA8CBD5E1),
                    fontSize = 11.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

// =============================================================================
// Exclusive-Focus VOD Detail & Episode Sheet
// =============================================================================

@Composable
private fun VodDetailOverlay(
    item: VodItem,
    watchRecord: VodWatchRecord?,
    onPlayEpisode: (Int) -> Unit,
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

    LaunchedEffect(item.id) {
        delay(70L)
        runCatching { playBtnFocus.requestFocus() }
    }

    // 100% Full-Bleed Netflix / Apple TV+ Immersive Detail Stage (ZERO modal card, ZERO borders, ZERO outer margins)
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(TvBgDeep)
    ) {
        // Full-bleed atmospheric poster backdrop on upper-right 72% of screen
        TvPosterImage(
            url = item.posterUrl,
            title = item.title,
            contentScale = ContentScale.Crop,
            showFallbackText = false,
            modifier = Modifier
                .align(Alignment.TopEnd)
                .fillMaxWidth(0.72f)
                .fillMaxHeight(0.72f)
                .alpha(0.58f)
        )

        // Seamless horizontal cinema feather veil (left deep obsidian -> right glowing artwork)
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.horizontalGradient(
                        0.0f to TvBgDeep,
                        0.32f to TvBgDeep.copy(alpha = 0.96f),
                        0.56f to TvBgDeep.copy(alpha = 0.64f),
                        0.84f to Color.Transparent,
                        1.0f to TvBgDeep.copy(alpha = 0.35f)
                    )
                )
        )

        // Seamless vertical cinema fade (melts backdrop invisibly into lower episode stage)
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        0.0f to TvBgDeep.copy(alpha = 0.55f),
                        0.18f to Color.Transparent,
                        0.52f to TvBgDeep.copy(alpha = 0.84f),
                        0.72f to TvBgDeep,
                        1.0f to TvBgDeep
                    )
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = metrics.horizontalPadding, vertical = 22.dp)
        ) {
            // Top Minimal Navigation Row (Borderless Back Pill + Source/Meta Badges)
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(14.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                TvFocusCard(
                    onClick = onClose,
                    shape = Shape12,
                    containerColor = Color(0x16FFFFFF),
                    focusedColor = Color.White,
                    focusScale = 1.04f
                ) { isFocused ->
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp)
                    ) {
                        Text(
                            text = "←",
                            color = if (isFocused) TvBgDeep else Color.White,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "返回",
                            color = if (isFocused) TvBgDeep else Color(0xF0FFFFFF),
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }

                Text(
                    text = item.siteName,
                    color = Color.White,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(Color(0x3638BDF8))
                        .padding(horizontal = 11.dp, vertical = 4.dp)
                )

                val metaText = listOf(item.year, item.area, item.typeName, item.remarks)
                    .filter { it.isNotBlank() }
                    .joinToString(" · ")
                if (metaText.isNotBlank()) {
                    Text(
                        text = metaText,
                        color = Color(0xCCFFFFFF),
                        fontSize = 13.sp,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            Spacer(Modifier.height(18.dp))

            // Upper Cinematic Title, Synopsis & Primary CTAs
            Column(
                modifier = Modifier.fillMaxWidth(0.66f)
            ) {
                Text(
                    text = item.title,
                    color = Color.White,
                    fontSize = if (metrics.isCompact) 26.sp else 34.sp,
                    fontWeight = FontWeight.ExtraBold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                if (item.actors.isNotBlank()) {
                    Spacer(Modifier.height(6.dp))
                    Text(
                        text = "主演：${item.actors}",
                        color = Color(0xB8CBD5E1),
                        fontSize = 13.sp,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                if (item.summary.isNotBlank()) {
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = item.summary,
                        color = Color(0xD8CBD5E1),
                        fontSize = 13.5.sp,
                        lineHeight = 20.sp,
                        maxLines = 3,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                Spacer(Modifier.height(16.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    val primaryLabel = if (watchRecord != null) {
                        val posText = if (watchRecord.positionMs > 10_000L) " · ${formatDurationMs(watchRecord.positionMs)}" else ""
                        "▶ 继续播放 ${watchRecord.episodeName}$posText"
                    } else {
                        "▶ 立即播放"
                    }
                    TvActionButton(
                        label = primaryLabel,
                        primary = true,
                        onClick = { onPlayEpisode(resumeEpIdx) },
                        modifier = Modifier.focusRequester(playBtnFocus)
                    )
                    if (item.episodes.size > 1) {
                        TvActionButton(
                            label = if (reverseOrder) "倒序排列" else "正序排列",
                            onClick = {
                                reverseOrder = !reverseOrder
                                chunkIdx = 0
                            }
                        )
                    }
                }
            }

            Spacer(Modifier.height(24.dp))

            // Seamless Lower Episode Selector Zone (ZERO outer boxes, ZERO divider borders)
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp)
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
                        items(totalChunks) { cIdx ->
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
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(top = 4.dp, bottom = 20.dp),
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
                                .padding(horizontal = 10.dp, vertical = 12.dp)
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
        }
    }
}

// =============================================================================
// Fullscreen VOD Player + Guaranteed D-Pad Focusable Episode Drawer
// =============================================================================

@Composable
private fun FullscreenVodPlayer(
    uiState: OpenTvUiState,
    playerState: PlayerUiState,
    exoPlayer: ExoPlayer,
    viewModel: OpenTvViewModel
) {
    val item = uiState.selectedVodItem
    val ep = item?.episodes?.getOrNull(uiState.activeVodEpisodeIdx)

    val playPauseFocus = remember { FocusRequester() }
    val errorRetryFocus = remember { FocusRequester() }

    LaunchedEffect(uiState.showOsd, uiState.showVodEpisodeDrawer, playerState.errorMessage) {
        if (playerState.errorMessage != null) {
            delay(80L)
            runCatching { errorRetryFocus.requestFocus() }
        } else if (uiState.showOsd && !uiState.showVodEpisodeDrawer) {
            delay(80L)
            runCatching { playPauseFocus.requestFocus() }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {
        NativeExoVideoSurface(
            exoPlayer = exoPlayer,
            aspectMode = uiState.settings.aspectMode,
            modifier = Modifier.fillMaxSize()
        )

        CinemaBufferingOverlay(
            visible = playerState.isBuffering && playerState.errorMessage == null,
            title = item?.title ?: "影视点播",
            subtitle = ep?.name ?: "",
            isLive = false
        )

        if (playerState.errorMessage != null) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0xA605080F)),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .clip(Shape24)
                        .background(Color(0xEC111827))
                        .border(1.dp, Color(0x28FFFFFF), Shape24)
                        .padding(32.dp)
                ) {
                    Text(
                        text = "当前剧集加载失败",
                        color = Color.White,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(Modifier.height(6.dp))
                    Text(text = playerState.errorMessage, color = TvTextSecondary, fontSize = 13.sp)
                    Spacer(Modifier.height(18.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        TvActionButton(
                            label = "重试当前集",
                            primary = true,
                            onClick = {
                                if (item != null) viewModel.playVodEpisode(item, uiState.activeVodEpisodeIdx)
                            },
                            modifier = Modifier.focusRequester(errorRetryFocus)
                        )
                        TvActionButton(
                            label = "打开选集",
                            onClick = { viewModel.openVodEpisodeDrawer() }
                        )
                        TvActionButton(
                            label = "退出播放",
                            onClick = { viewModel.exitFullscreenPlayer() }
                        )
                    }
                }
            }
        }

        TvFadeOverlay(
            visible = uiState.showOsd && !uiState.showVodEpisodeDrawer && playerState.errorMessage == null,
            modifier = Modifier.align(Alignment.BottomCenter)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 36.dp, vertical = 24.dp)
                    .clip(Shape22)
                    .background(Color(0xDC0D1220))
                    .border(1.dp, Color(0x22FFFFFF), Shape22)
                    .padding(horizontal = 24.dp, vertical = 18.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "${item?.title.orEmpty()}  ${ep?.name.orEmpty()}",
                        color = Color.White,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "${formatDurationMs(playerState.currentPositionMs)} / ${formatDurationMs(playerState.durationMs)}",
                        color = Color(0xDDFFFFFF),
                        fontSize = 13.sp,
                        fontFamily = FontFamily.Monospace
                    )
                }

                Spacer(Modifier.height(10.dp))

                val progress = if (playerState.durationMs > 0L) {
                    (playerState.currentPositionMs.toFloat() / playerState.durationMs.toFloat()).coerceIn(0f, 1f)
                } else 0f
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(5.dp)
                        .clip(Shape10)
                        .background(Color(0x2EFFFFFF))
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxHeight()
                            .fillMaxWidth(progress)
                            .clip(Shape10)
                            .background(Color.White)
                    )
                }

                Spacer(Modifier.height(14.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    TvActionButton(
                        label = if (playerState.isPlaying) "暂停" else "播放",
                        primary = true,
                        onClick = {
                            viewModel.playerController.togglePlayPause()
                            viewModel.revealOsd(6000L)
                        },
                        modifier = Modifier.focusRequester(playPauseFocus)
                    )
                    TvActionButton(
                        label = "-15s",
                        onClick = {
                            viewModel.playerController.seekBy(-15_000L)
                            viewModel.revealOsd(6000L)
                        }
                    )
                    TvActionButton(
                        label = "+15s",
                        onClick = {
                            viewModel.playerController.seekBy(15_000L)
                            viewModel.revealOsd(6000L)
                        }
                    )
                    TvActionButton(
                        label = "选集 (${item?.episodes?.size ?: 0})",
                        accent = TvAccentBlue,
                        onClick = { viewModel.openVodEpisodeDrawer() }
                    )
                    TvActionButton(
                        label = "倍速 ${uiState.settings.playbackRate}x",
                        onClick = {
                            viewModel.cyclePlaybackRate()
                            viewModel.revealOsd(6000L)
                        }
                    )
                    TvActionButton(
                        label = "比例:${uiState.settings.aspectMode.label}",
                        onClick = {
                            viewModel.cycleAspectMode()
                            viewModel.revealOsd(6000L)
                        }
                    )
                    Spacer(Modifier.weight(1f))
                    TvActionButton(
                        label = "退出播放",
                        onClick = { viewModel.exitFullscreenPlayer() }
                    )
                }
            }
        }

        TvSlideDrawerContainer(
            visible = uiState.showVodEpisodeDrawer && item != null,
            fromRight = true,
            modifier = Modifier.align(Alignment.CenterEnd)
        ) {
            if (item != null) {
                VodEpisodeDrawer(
                    item = item,
                    activeEpisodeIdx = uiState.activeVodEpisodeIdx,
                    onSelectEpisode = { idx -> viewModel.playVodEpisode(item, idx) },
                    onClose = { viewModel.closeVodEpisodeDrawer() }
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
            .width(460.dp)
            .background(Color(0xF0090E1A))
            .border(1.dp, Color(0x26FFFFFF))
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
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                TvActionButton(
                    label = if (reverseOrder) "倒序" else "正序",
                    onClick = {
                        reverseOrder = !reverseOrder
                        chunkIdx = 0
                    }
                )
                TvActionButton(label = "关闭", onClick = onClose)
            }
        }

        if (totalChunks > 1) {
            Spacer(Modifier.height(12.dp))
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(totalChunks) { cIdx ->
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

// =============================================================================
// Frosted Modals: Child Lock Quick Setup & Exit Confirm Dialog (Fixed Back Key!)
// =============================================================================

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
                .width(560.dp)
                .clip(Shape24)
                .background(Color(0xFF101729))
                .border(1.dp, Color(0x28FFFFFF), Shape24)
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
                    "已开启 ${uiState.childLock.timerMinutes} 分钟护眼定时 · 默认家长解锁密码 1234"
                } else {
                    "定时到点将展示可爱星空小熊睡眠锁屏，保护孩子视力与作息"
                },
                color = TvTextSecondary,
                fontSize = 13.sp,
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

            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                TvActionButton(
                    label = "立即进入可爱小熊锁屏",
                    primary = true,
                    onClick = onLockNow,
                    modifier = Modifier.weight(1f)
                )
                TvActionButton(
                    label = "返回",
                    onClick = onClose,
                    modifier = Modifier.width(120.dp)
                )
            }
        }
    }
}

@Composable
private fun ExitConfirmDialog(
    onStay: () -> Unit,
    onExit: () -> Unit
) {
    val stayFocus = remember { FocusRequester() }
    LaunchedEffect(Unit) {
        delay(70L)
        runCatching { stayFocus.requestFocus() }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xD4050812)),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .width(460.dp)
                .clip(Shape24)
                .background(Color(0xFF101729))
                .border(1.dp, Color(0x28FFFFFF), Shape24)
                .padding(32.dp)
        ) {
            Text(
                text = "退出 OpenTV？",
                color = Color.White,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = "按「返回」键取消弹窗继续观看，点击「确认退出」关闭应用",
                color = TvTextSecondary,
                fontSize = 13.sp,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(24.dp))
            Row(
                horizontalArrangement = Arrangement.spacedBy(14.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                TvActionButton(
                    label = "继续观看",
                    primary = true,
                    onClick = onStay,
                    modifier = Modifier.weight(1f).focusRequester(stayFocus)
                )
                TvActionButton(
                    label = "确认退出",
                    onClick = onExit,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

// =============================================================================
// Tab 3: Obsidian Family KTV (Left 38% Vinyl + 3-Line Lyrics / Right 62% Song List)
// =============================================================================

@Composable
private fun KtvScreen(
    uiState: OpenTvUiState,
    playerState: PlayerUiState,
    viewModel: OpenTvViewModel
) {
    val singers = remember { listOf("周杰伦", "陈奕迅", "孙燕姿", "林俊杰", "邓紫棋", "Beyond") }
    val activeLyricIndex = remember(uiState.ktvLyrics, playerState.currentPositionMs) {
        if (uiState.ktvLyrics.isEmpty()) -1
        else {
            var idx = 0
            for (i in uiState.ktvLyrics.indices) {
                if (uiState.ktvLyrics[i].timeMs <= playerState.currentPositionMs + 250L) {
                    idx = i
                } else break
            }
            idx
        }
    }
    val metrics = LocalTvMetrics.current
    val vsyncSec = rememberVSyncSeconds()
    val vinylAngle = if (uiState.activeKtvSong != null && playerState.isPlaying) (vsyncSec * 22f) % 360f else 0f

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
        // Left 38%: Obsidian Glass Vinyl Disc & Synced 3-Line Lyrics Stage
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier
                .weight(0.38f)
                .fillMaxHeight()
                .clip(Shape24)
                .background(Color(0x990D1322))
                .padding(24.dp)
        ) {
            val activeSong = uiState.activeKtvSong

            // Vinyl Disc
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier.size(168.dp)
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    rotate(degrees = vinylAngle) {
                        drawCircle(color = Color(0xFF0A0E17), radius = size.minDimension * 0.49f)
                        drawCircle(
                            color = Color(0x22FFFFFF),
                            radius = size.minDimension * 0.42f,
                            style = Stroke(width = 1.dp.toPx())
                        )
                        drawCircle(
                            color = Color(0x18FFFFFF),
                            radius = size.minDimension * 0.34f,
                            style = Stroke(width = 1.dp.toPx())
                        )
                        drawCircle(
                            brush = Brush.linearGradient(
                                colors = listOf(Color(0xFF7C3AED), Color(0xFFEC4899))
                            ),
                            radius = size.minDimension * 0.22f
                        )
                        drawCircle(color = TvBgDeep, radius = size.minDimension * 0.06f)
                    }
                }
            }

            // Song Title & Progress
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = activeSong?.title ?: "家庭 KTV 欢唱舞台",
                    color = Color.White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = if (activeSong != null) {
                        "${activeSong.artist} · ${formatDurationMs(playerState.currentPositionMs)} / ${formatDurationMs(playerState.durationMs)}"
                    } else {
                        "在右侧选择歌曲即刻开启大屏歌词欢唱"
                    },
                    color = TvAccentBlue,
                    fontSize = 12.sp,
                    fontFamily = FontFamily.Monospace,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            // 3-Line Synced Lyrics Window
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
            ) {
                if (uiState.isResolvingKtv) {
                    Text(text = "正在解析无损音源与同步歌词...", color = TvAccentBlue, fontSize = 14.sp)
                } else if (uiState.ktvErrorMessage != null) {
                    Text(
                        text = uiState.ktvErrorMessage,
                        color = TvAccentAmber,
                        fontSize = 13.sp,
                        textAlign = TextAlign.Center
                    )
                } else if (activeSong == null) {
                    Text(text = "高清无损音频 · 实时同步大屏歌词", color = TvTextSecondary, fontSize = 13.sp)
                } else if (uiState.ktvLyrics.isEmpty()) {
                    Text(text = "正在高清播放中（纯音乐或暂无歌词）", color = TvTextSecondary, fontSize = 13.sp)
                } else {
                    val prevLine = uiState.ktvLyrics.getOrNull(activeLyricIndex - 1)?.text.orEmpty()
                    val curLine = uiState.ktvLyrics.getOrNull(activeLyricIndex.coerceAtLeast(0))?.text.orEmpty()
                    val nextLine = uiState.ktvLyrics.getOrNull(activeLyricIndex + 1)?.text.orEmpty()
                    Text(
                        text = prevLine.ifBlank { " " },
                        color = Color(0x66CBD5E1),
                        fontSize = 13.sp,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = curLine.ifBlank { "♪ ♪ ♪" },
                        color = Color.White,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = nextLine.ifBlank { " " },
                        color = Color(0x66CBD5E1),
                        fontSize = 13.sp,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            // Playback Controls
            val ktvEntryFocus = LocalContentFocusRequester.current
            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                TvActionButton(
                    label = if (playerState.isPlaying) "暂停" else "播放",
                    primary = true,
                    onClick = { viewModel.playerController.togglePlayPause() },
                    modifier = Modifier
                        .weight(1f)
                        .then(if (ktvEntryFocus != null) Modifier.focusRequester(ktvEntryFocus) else Modifier)
                )
                TvActionButton(
                    label = "切歌",
                    onClick = { viewModel.playKtvNextSong() },
                    modifier = Modifier.weight(1f)
                )
                if (activeSong != null) {
                    TvActionButton(
                        label = "停止",
                        onClick = { viewModel.stopKtv() }
                    )
                }
            }
        }

        // Right 62%: Search Bar, Quick Singer Tabs & Numbered Vertical Song List
        Column(
            modifier = Modifier
                .weight(0.62f)
                .fillMaxHeight()
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(
                    contentAlignment = Alignment.CenterStart,
                    modifier = Modifier
                        .weight(1f)
                        .height(42.dp)
                        .clip(Shape12)
                        .background(Color(0x16FFFFFF))
                        .padding(horizontal = 14.dp)
                ) {
                    if (uiState.ktvQuery.isEmpty()) {
                        Text(text = "输入歌名或歌手点歌...", color = TvTextSecondary, fontSize = 13.sp)
                    }
                    BasicTextField(
                        value = uiState.ktvQuery,
                        onValueChange = { viewModel.updateKtvQuery(it) },
                        singleLine = true,
                        textStyle = TextStyle(color = Color.White, fontSize = 13.sp),
                        cursorBrush = SolidColor(TvAccentBlue),
                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                        keyboardActions = KeyboardActions(onSearch = { viewModel.searchKtv(uiState.ktvQuery) }),
                        modifier = Modifier.fillMaxWidth()
                    )
                }
                TvActionButton(
                    label = if (uiState.isSearchingKtv) "搜索中..." else "点歌",
                    primary = true,
                    onClick = { viewModel.searchKtv(uiState.ktvQuery) }
                )
            }

            Spacer(Modifier.height(10.dp))

            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(vertical = 2.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                items(singers, key = { it }) { singer ->
                    val active = uiState.ktvQuery == singer
                    TvFocusCard(
                        onClick = { viewModel.searchKtv(singer) },
                        shape = Shape10,
                        containerColor = if (active) Color.White else Color(0x14FFFFFF),
                        focusedColor = Color.White,
                        selected = active,
                        focusScale = 1.05f
                    ) { isFocused ->
                        Text(
                            text = singer,
                            color = if (isFocused || active) TvBgDeep else Color(0xDDFFFFFF),
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.padding(horizontal = 13.dp, vertical = 7.dp)
                        )
                    }
                }
            }

            Spacer(Modifier.height(12.dp))

            if (uiState.isSearchingKtv) {
                Box(modifier = Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                    CinemaFluidSpinner(size = 38.dp)
                }
            } else {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    contentPadding = PaddingValues(top = 4.dp, bottom = 36.dp),
                    modifier = Modifier.weight(1f).fillMaxWidth()
                ) {
                    itemsIndexed(uiState.ktvSongs, key = { _, s -> s.id }) { idx, song ->
                        val active = uiState.activeKtvSong?.id == song.id
                        TvFocusCard(
                            onClick = { viewModel.playKtvSong(song) },
                            shape = Shape14,
                            containerColor = if (active) Color(0xFF212B46) else TvSurface,
                            focusedColor = Color.White,
                            selected = active,
                            focusScale = 1.025f,
                            modifier = Modifier.fillMaxWidth()
                        ) { isFocused ->
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 16.dp, vertical = 12.dp)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Text(
                                        text = String.format("%02d", idx + 1),
                                        color = if (isFocused) Color(0xFF475569) else TvTextSecondary,
                                        fontSize = 12.sp,
                                        fontFamily = FontFamily.Monospace,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Spacer(Modifier.width(14.dp))
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = song.title,
                                            color = if (isFocused) TvBgDeep else Color.White,
                                            fontSize = 14.sp,
                                            fontWeight = FontWeight.SemiBold,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                        Text(
                                            text = "${song.artist}${if (song.album.isNotBlank()) " · ${song.album}" else ""}",
                                            color = if (isFocused) Color(0xFF334155) else TvTextSecondary,
                                            fontSize = 11.sp,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    }
                                }
                                Text(
                                    text = if (active) "演唱中" else "点唱",
                                    color = if (isFocused) TvBgDeep else if (active) TvAccentEmerald else TvAccentBlue,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

// =============================================================================
// Tab 4: Obsidian Frameless 2-Column Settings (Playback / Cloud Sources / Parental / System)
// =============================================================================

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
        // Left 230.dp Category Navigation Column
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
                        .then(if (isFirst && settingsEntryFocus != null) Modifier.focusRequester(settingsEntryFocus) else Modifier)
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
                            fontSize = 11.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
        }

        // Right Pane Content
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
    Column(
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(end = 6.dp, bottom = 28.dp)
    ) {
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

        Spacer(Modifier.height(4.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            TvActionButton(
                label = "默认画面比例：${s.aspectMode.label}",
                onClick = { viewModel.cycleAspectMode() }
            )
            TvActionButton(
                label = "默认点播倍速：${s.playbackRate}x",
                onClick = { viewModel.cyclePlaybackRate() }
            )
        }
    }
}

@Composable
private fun SettingsCloudSourcesPane(
    uiState: OpenTvUiState,
    viewModel: OpenTvViewModel
) {
    var selectedSection by remember { mutableIntStateOf(0) }
    val enabledVodCount = uiState.vodSites.count { it.enabled }
    val enabledLiveCount = uiState.liveSources.count { it.enabled }
    val isSyncingAny = uiState.isSyncingCloudManifest || uiState.isSyncingLive

    Column(modifier = Modifier.fillMaxSize()) {
        // GitHub Cloud Auto-Maintenance Banner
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
                        text = "GitHub 云端自动维护源中心",
                        color = Color.White,
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "每日自动测速优选 · 免手动维护",
                        color = Color(0xFF6EE7B7),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier
                            .clip(Shape10)
                            .background(Color(0x2210B981))
                            .padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }
                Spacer(Modifier.height(5.dp))
                Text(
                    text = "更新：${uiState.cloudSourceUpdatedAt.ifBlank { "内置优选（开机自动云端同步）" }} · 点播 $enabledVodCount/${uiState.vodSites.size} · 直播 $enabledLiveCount/${uiState.liveSources.size}",
                    color = Color(0xFF7DD3FC),
                    fontSize = 12.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Spacer(Modifier.width(14.dp))

            TvActionButton(
                label = if (isSyncingAny) "同步中..." else "立即同步云端最新源",
                primary = true,
                onClick = { viewModel.syncCloudSources(silent = false) }
            )
        }

        Spacer(Modifier.height(12.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            listOf(
                0 to "云端优选 TVBox 点播源 (${uiState.vodSites.size})",
                1 to "云端托管高清直播源 (${uiState.liveSources.size})"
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
                        focusedColor = TvSurfaceRaised,
                        selected = site.enabled,
                        focusScale = 1.015f,
                        modifier = Modifier.fillMaxWidth()
                    ) { _ ->
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 18.dp, vertical = 12.dp)
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Text(text = "#${idx + 1}", color = Color(0xFF7DD3FC), fontSize = 12.sp, fontWeight = FontWeight.Bold)
                                    Text(text = site.name, color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                                    if (site.latencyMs > 0) {
                                        Text(
                                            text = "${site.latencyMs}ms · 实测可播",
                                            color = TvAccentEmerald,
                                            fontSize = 11.sp,
                                            modifier = Modifier
                                                .clip(Shape10)
                                                .background(Color(0x1E10B981))
                                                .padding(horizontal = 7.dp, vertical = 2.dp)
                                        )
                                    }
                                }
                                Spacer(Modifier.height(3.dp))
                                Text(
                                    text = site.description,
                                    color = TvTextSecondary,
                                    fontSize = 11.sp,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                            Spacer(Modifier.width(12.dp))
                            Text(
                                text = if (site.enabled) "已启用" else "已停用",
                                color = if (site.enabled) TvBgDeep else TvTextSecondary,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold,
                                modifier = Modifier
                                    .clip(Shape10)
                                    .background(if (site.enabled) Color.White else Color(0x18FFFFFF))
                                    .padding(horizontal = 12.dp, vertical = 5.dp)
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
                        focusedColor = TvSurfaceRaised,
                        selected = src.enabled,
                        focusScale = 1.015f,
                        modifier = Modifier.fillMaxWidth()
                    ) { _ ->
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 18.dp, vertical = 12.dp)
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Text(text = src.name, color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                                    if (src.lastCount > 0) {
                                        Text(
                                            text = "${src.lastCount} 条线路",
                                            color = TvAccentEmerald,
                                            fontSize = 11.sp,
                                            modifier = Modifier
                                                .clip(Shape10)
                                                .background(Color(0x1E10B981))
                                                .padding(horizontal = 7.dp, vertical = 2.dp)
                                        )
                                    }
                                    if (src.latencyMs > 0) {
                                        Text(text = "${src.latencyMs}ms", color = Color(0xFF93C5FD), fontSize = 11.sp)
                                    }
                                }
                                Spacer(Modifier.height(3.dp))
                                Text(
                                    text = src.description,
                                    color = TvTextSecondary,
                                    fontSize = 11.sp,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                            Spacer(Modifier.width(12.dp))
                            Text(
                                text = if (src.enabled) "已启用" else "已停用",
                                color = if (src.enabled) TvBgDeep else TvTextSecondary,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold,
                                modifier = Modifier
                                    .clip(Shape10)
                                    .background(if (src.enabled) Color.White else Color(0x18FFFFFF))
                                    .padding(horizontal = 12.dp, vertical = 5.dp)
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
                                fontSize = 11.sp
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
private fun SettingsToggleRow(
    title: String,
    subtitle: String,
    enabled: Boolean,
    onToggle: () -> Unit
) {
    TvFocusCard(
        onClick = onToggle,
        shape = Shape14,
        containerColor = Color(0x0EFFFFFF),
        focusedColor = Color(0xFF1F2B42),
        focusScale = 1.02f,
        modifier = Modifier.fillMaxWidth()
    ) { _ ->
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp)
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = title, color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                Text(text = subtitle, color = TvTextSecondary, fontSize = 12.sp)
            }
            Spacer(Modifier.width(14.dp))
            Text(
                text = if (enabled) "已开启" else "已关闭",
                color = if (enabled) TvBgDeep else TvTextSecondary,
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier
                    .clip(Shape10)
                    .background(if (enabled) TvAccentEmerald else Color(0x18FFFFFF))
                    .padding(horizontal = 12.dp, vertical = 5.dp)
            )
        }
    }
}

// =============================================================================
// Non-Focusable Hardware Media3 PlayerView Surface & Utilities
// =============================================================================

@OptIn(UnstableApi::class)
@Composable
private fun NativeExoVideoSurface(
    exoPlayer: ExoPlayer,
    aspectMode: AspectMode,
    modifier: Modifier = Modifier
) {
    val resizeMode = when (aspectMode) {
        AspectMode.CONTAIN -> AspectRatioFrameLayout.RESIZE_MODE_FIT
        AspectMode.COVER -> AspectRatioFrameLayout.RESIZE_MODE_ZOOM
        AspectMode.STRETCH_16_9 -> AspectRatioFrameLayout.RESIZE_MODE_FILL
    }

    AndroidView(
        factory = { ctx ->
            PlayerView(ctx).apply {
                layoutParams = ViewGroup.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.MATCH_PARENT
                )
                isFocusable = false
                isFocusableInTouchMode = false
                useController = false
                keepScreenOn = true
                setShowBuffering(PlayerView.SHOW_BUFFERING_NEVER)
                player = exoPlayer
                this.resizeMode = resizeMode
            }
        },
        update = { view ->
            if (view.player !== exoPlayer) {
                view.player = exoPlayer
            }
            if (view.resizeMode != resizeMode) {
                view.resizeMode = resizeMode
            }
        },
        modifier = modifier
    )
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
