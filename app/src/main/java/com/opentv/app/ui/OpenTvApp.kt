package com.opentv.app.ui

import android.content.Context
import android.net.Uri
import android.view.View
import android.view.ViewGroup
import android.view.inputmethod.InputMethodManager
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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AspectRatio
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.FavoriteBorder
import androidx.compose.material.icons.rounded.Fullscreen
import androidx.compose.material.icons.rounded.HighQuality
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Speed
import androidx.compose.material.icons.rounded.Subtitles
import androidx.compose.material.icons.rounded.SwapHoriz
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.material.icons.rounded.Tv
import androidx.compose.material.icons.rounded.VideoLibrary
import androidx.compose.material3.Icon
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
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.draw.shadow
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
import com.opentv.app.data.TvDiagnostics
import com.opentv.app.model.AspectMode
import com.opentv.app.model.KtvSong
import com.opentv.app.model.LiveChannel
import com.opentv.app.model.NavTab
import com.opentv.app.model.PlayerUiState
import com.opentv.app.model.SettingsCategory
import com.opentv.app.model.SubtitleStyleSettings
import com.opentv.app.model.VodItem
import com.opentv.app.model.VodPlayerPanel
import com.opentv.app.model.VodWatchRecord
import com.opentv.app.player.SubtitleParser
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
                    NavTab.LIVE -> LiveLobbyScreen(
                        uiState = uiState,
                        playerState = playerState,
                        exoPlayer = viewModel.playerController.exoPlayer,
                        viewModel = viewModel
                    )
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

        // Completely Transparent Floating Top Header (with mainstream integrated VOD Search Bar at top!)
        TvObsidianTopHeader(
            uiState = uiState,
            viewModel = viewModel,
            onOpenNavRail = { viewModel.openNavRail() },
            onOpenChildLock = { viewModel.openChildLockModal() },
            modifier = Modifier
                .align(Alignment.TopCenter)
                .zIndex(8f)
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
                val selected = tab == activeTab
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
    uiState: OpenTvUiState,
    viewModel: OpenTvViewModel,
    onOpenNavRail: () -> Unit,
    onOpenChildLock: () -> Unit,
    modifier: Modifier = Modifier
) {
    val activeTab = uiState.activeTab
    val hasUpdate = uiState.updateInfo?.hasUpdate == true
    val childLockDeadlineMs = uiState.childLock.lockDeadlineMs
    val metrics = LocalTvMetrics.current

    var clockText by remember { mutableStateOf("") }
    var remainingMinutes by remember(childLockDeadlineMs) { mutableIntStateOf(0) }

    // Mainstream Top-Bar Integrated VOD Search state (100% fused into VOD Home, zero separate page!)
    val hotChips = remember {
        listOf("流浪地球", "庆余年", "狂飙", "风生水起", "科幻", "动漫", "喜剧", "悬疑")
    }
    var topSearchRowHasFocus by remember { mutableStateOf(false) }
    var quickRibbonHasFocus by remember { mutableStateOf(false) }

    LaunchedEffect(activeTab) {
        if (activeTab != NavTab.VOD) {
            topSearchRowHasFocus = false
            quickRibbonHasFocus = false
        }
    }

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

    val isVodTab = activeTab == NavTab.VOD
    val submittedQ = uiState.submittedVodSearch.trim()
    val isSearchMode = isVodTab && submittedQ.isNotEmpty()
    val showQuickRibbon = isVodTab && (isSearchMode || topSearchRowHasFocus || quickRibbonHasFocus)

    Column(
        modifier = modifier.fillMaxWidth()
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(metrics.headerHeight)
                .background(Color.Transparent)
                .padding(horizontal = metrics.horizontalPadding)
        ) {
            // Left: Sleek Borderless Sidebar Trigger Pill
            TvFocusCard(
                onClick = onOpenNavRail,
                shape = CircleShape,
                containerColor = Color(0x14FFFFFF),
                focusedColor = Color(0x2E38BDF8),
                focusScale = 1.04f
            ) { isFocused ->
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                ) {
                    TvSidebarTriggerIcon(
                        tint = if (isFocused) Color.White else TvAccentBlue,
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = activeTab.label,
                        color = Color.White,
                        fontSize = if (metrics.isCompact) 15.sp else 17.sp,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1
                    )
                    if (hasUpdate) {
                        Box(
                            modifier = Modifier
                                .size(7.dp)
                                .clip(CircleShape)
                                .background(TvAccentBlue)
                        )
                    }
                }
            }

            // Center: Mainstream Top-Bar Integrated VOD Search Capsule (with ⌫, 清空 & TV IME)
            if (isVodTab) {
                TvSearchInputBar(
                    query = uiState.vodSearchQuery,
                    onQueryChange = { viewModel.updateVodSearchQuery(it) },
                    onSearch = { viewModel.searchVod(it) },
                    onClear = { viewModel.clearVodSearch() },
                    placeholder = "搜索电影、剧集、动漫、演员...",
                    actionLabel = "搜索",
                    isSearching = uiState.isSearchingVod,
                    compact = true,
                    onFocusAreaChanged = { topSearchRowHasFocus = it },
                    modifier = Modifier.weight(1f)
                )
            } else {
                Spacer(Modifier.weight(1f))
            }

            // Right: Modern Minimal Action & Status Strip (Shield Child Lock + Wi-Fi + Clock)
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                val hasTimer = childLockDeadlineMs != null && remainingMinutes > 0
                TvFocusCard(
                    onClick = onOpenChildLock,
                    shape = CircleShape,
                    containerColor = if (hasTimer) Color(0x24FBBF24) else Color(0x14FFFFFF),
                    focusedColor = Color(0x2E38BDF8),
                    selected = hasTimer,
                    focusScale = 1.04f
                ) { isFocused ->
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(7.dp),
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp)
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

        // Contextual Floating Search Tray (History + Hot Keywords) — sleek frosted dropdown aligned beneath top search bar
        if (showQuickRibbon) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        start = metrics.horizontalPadding + if (metrics.isCompact) 118.dp else 142.dp,
                        end = metrics.horizontalPadding + if (metrics.isCompact) 156.dp else 188.dp,
                        top = 2.dp
                    )
            ) {
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(16.dp, Shape16, spotColor = Color(0x99000000))
                        .clip(Shape16)
                        .background(Color(0xE80D1424))
                        .border(1.dp, Color(0x22FFFFFF), Shape16)
                        .onFocusChanged { quickRibbonHasFocus = it.hasFocus }
                ) {
                    if (uiState.recentSearches.isNotEmpty()) {
                        item(key = "top_hdr_hist") {
                            Text(
                                text = "历史",
                                color = Color(0xAA94A3B8),
                                fontSize = 11.5.sp,
                                fontWeight = FontWeight.SemiBold,
                                modifier = Modifier.padding(end = 2.dp)
                            )
                        }
                        items(uiState.recentSearches.take(6), key = { "top_vhist_$it" }) { kw ->
                            val isCurrent = submittedQ.equals(kw, ignoreCase = true)
                            TvFocusCard(
                                onClick = { viewModel.searchVod(kw) },
                                shape = CircleShape,
                                containerColor = if (isCurrent) Color(0x3438BDF8) else Color(0x16FFFFFF),
                                focusedColor = Color.White,
                                selected = isCurrent,
                                focusScale = 1.04f
                            ) { isFocused ->
                                Text(
                                    text = kw,
                                    color = if (isFocused) TvBgDeep else Color(0xF0FFFFFF),
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Medium,
                                    maxLines = 1,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                                )
                            }
                        }
                        item(key = "top_btn_clear_hist") {
                            TvFocusCard(
                                onClick = { viewModel.clearSearchHistory() },
                                shape = CircleShape,
                                containerColor = Color(0x10FFFFFF),
                                focusedColor = Color.White,
                                focusScale = 1.04f
                            ) { isFocused ->
                                Text(
                                    text = "清空",
                                    color = if (isFocused) TvBgDeep else Color(0x99CBD5E1),
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Medium,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                                )
                            }
                        }
                        item(key = "top_hdr_sep") {
                            Box(
                                modifier = Modifier
                                    .padding(horizontal = 2.dp)
                                    .width(1.dp)
                                    .height(14.dp)
                                    .background(Color(0x22FFFFFF))
                            )
                        }
                    }
                    item(key = "top_hdr_hot") {
                        Text(
                            text = "热搜",
                            color = TvAccentAmber.copy(alpha = 0.92f),
                            fontSize = 11.5.sp,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.padding(end = 2.dp)
                        )
                    }
                    items(hotChips, key = { "top_vhot_$it" }) { kw ->
                        val isCurrent = submittedQ.equals(kw, ignoreCase = true)
                        TvFocusCard(
                            onClick = { viewModel.searchVod(kw) },
                            shape = CircleShape,
                            containerColor = if (isCurrent) Color(0x3438BDF8) else Color(0x14FFFFFF),
                            focusedColor = Color.White,
                            selected = isCurrent,
                            focusScale = 1.04f
                        ) { isFocused ->
                            Text(
                                text = kw,
                                color = if (isFocused) TvBgDeep else Color(0xECFFFFFF),
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Medium,
                                maxLines = 1,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

// =============================================================================
// Tab 1: Obsidian Live TV Lobby (Live Hero Preview Stage + Category Pills + 4-Col Grid)
// =============================================================================

@Composable
private fun LiveLobbyScreen(
    uiState: OpenTvUiState,
    playerState: PlayerUiState,
    exoPlayer: ExoPlayer,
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

    // Auto-play the active/previewed live channel directly in the top Hero Stage (preserving chosen route!)
    LaunchedEffect(heroChannel?.id, uiState.activeTab, uiState.isFullscreenLive, uiState.isFullscreenVod) {
        val ch = heroChannel ?: return@LaunchedEffect
        if (uiState.activeTab == NavTab.LIVE && !uiState.isFullscreenLive && !uiState.isFullscreenVod) {
            delay(420L)
            val routeIdx = if (uiState.activeLiveChannel?.id == ch.id) uiState.activeLiveRouteIdx else 0
            viewModel.previewLiveInLobby(ch, routeIdx)
        }
    }

    val metrics = LocalTvMetrics.current

    Column(modifier = Modifier.fillMaxSize()) {
        // Full-Bleed Live Broadcast Cinema Hero Stage (plays REAL live video right at the top; click to enter fullscreen!)
        if (heroChannel != null) {
            val isFav = heroChannel.id in uiState.favoriteChannelIds
            LiveHeroPreviewStage(
                channel = heroChannel,
                activeRouteIdx = uiState.activeLiveRouteIdx,
                playerState = playerState,
                exoPlayer = exoPlayer,
                isFavorite = isFav,
                onEnterFullscreen = { viewModel.enterLiveFullscreen(heroChannel) },
                onSwitchRoute = {
                    val nextIdx = if (heroChannel.routes.isNotEmpty()) {
                        (uiState.activeLiveRouteIdx + 1) % heroChannel.routes.size
                    } else 0
                    viewModel.previewLiveInLobby(heroChannel, nextIdx)
                    viewModel.showToast("切换至线路 ${nextIdx + 1}/${heroChannel.routes.size}")
                },
                onToggleFav = { viewModel.toggleFavorite(heroChannel) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(216.dp + metrics.headerHeight)
            )
        } else {
            Spacer(Modifier.height(metrics.headerHeight + 6.dp))
        }

        Spacer(Modifier.height(8.dp))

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
                        shape = CircleShape,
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
                            modifier = Modifier.padding(horizontal = 15.dp, vertical = 7.dp)
                        )
                    }
                }
            }

            TvToolbarPillButton(
                label = if (uiState.isSyncingLive) "同步中..." else "刷新 (${uiState.channels.size})",
                icon = Icons.Rounded.Refresh,
                onClick = { viewModel.syncLiveChannels() }
            )
        }

        Spacer(Modifier.height(4.dp))

        if (uiState.isSyncingLive && uiState.channels.isEmpty()) {
            LazyVerticalGrid(
                columns = GridCells.Fixed(metrics.liveGridColumns),
                horizontalArrangement = Arrangement.spacedBy(14.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
                contentPadding = PaddingValues(start = metrics.horizontalPadding, end = metrics.horizontalPadding, top = 8.dp, bottom = 36.dp),
                modifier = Modifier.weight(1f).fillMaxWidth()
            ) {
                items(12) {
                    CinemaSkeletonCard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(98.dp)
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
                contentPadding = PaddingValues(start = metrics.horizontalPadding, end = metrics.horizontalPadding, top = 8.dp, bottom = 44.dp),
                modifier = Modifier.weight(1f).fillMaxWidth()
            ) {
                gridItems(
                    items = visibleChannels,
                    key = { it.id },
                    contentType = { "live_card" }
                ) { channel ->
                    val isCurrentlyPreviewing = uiState.activeLiveChannel?.id == channel.id
                    LiveChannelCard(
                        channel = channel,
                        isFavorite = channel.id in uiState.favoriteChannelIds,
                        isLastPlayed = isCurrentlyPreviewing,
                        onFocused = { viewModel.focusPreviewChannel(channel.id) },
                        onClick = {
                            if (isCurrentlyPreviewing) {
                                // Clicking the already-live channel enters fullscreen immediately (zero re-buffer!)
                                viewModel.enterLiveFullscreen(channel)
                            } else {
                                // First click switches the top live Hero preview; clicking again enters fullscreen!
                                viewModel.previewLiveInLobby(channel, 0)
                            }
                        }
                    )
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
    exoPlayer: ExoPlayer,
    isFavorite: Boolean,
    onEnterFullscreen: () -> Unit,
    onSwitchRoute: () -> Unit,
    onToggleFav: () -> Unit,
    modifier: Modifier = Modifier
) {
    val metrics = LocalTvMetrics.current
    val cinemaShadow = androidx.compose.ui.graphics.Shadow(
        color = Color(0xCC000000),
        offset = Offset(0f, 1.5f),
        blurRadius = 8f
    )
    Box(
        modifier = modifier
            .background(TvBgDeep)
    ) {
        // Real 16:9 Live Broadcast SurfaceView (CONTAIN inside exact 16:9 box = zero overflow + crisp TV hardware decode!)
        Box(
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .fillMaxHeight()
                .aspectRatio(16f / 9f)
                .clipToBounds()
        ) {
            NativeExoVideoSurface(
                exoPlayer = exoPlayer,
                aspectMode = AspectMode.CONTAIN,
                hideNativeSubtitles = true,
                modifier = Modifier.fillMaxSize()
            )
            // Soft left-edge blend melting video seamlessly into TvBgDeep
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.horizontalGradient(
                            0.0f to TvBgDeep,
                            0.28f to TvBgDeep.copy(alpha = 0.72f),
                            0.58f to Color.Transparent
                        )
                    )
            )
            // Soft top & bottom fade so header and channel grid blend seamlessly
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            0.0f to TvBgDeep.copy(alpha = 0.65f),
                            0.22f to Color.Transparent,
                            0.74f to Color.Transparent,
                            1.0f to TvBgDeep
                        )
                    )
            )
            if (playerState.isBuffering && playerState.errorMessage == null) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(end = metrics.horizontalPadding, bottom = 14.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(Color(0x99060A13))
                            .padding(horizontal = 12.dp, vertical = 5.dp)
                    ) {
                        CinemaFluidSpinner(size = 15.dp)
                        Text("正在缓冲直播画面...", color = Color(0xE6FFFFFF), fontSize = 11.5.sp)
                    }
                }
            }
        }

        // Left Foreground Metadata & Modern Icon CTAs
        Column(
            verticalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier
                .align(Alignment.CenterStart)
                .fillMaxWidth(0.56f)
                .fillMaxHeight()
                .padding(
                    start = metrics.horizontalPadding,
                    top = metrics.headerHeight + 6.dp,
                    bottom = 12.dp
                )
        ) {
            // Badges Row
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(5.dp),
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(Color(0xFFEF4444))
                        .padding(horizontal = 9.dp, vertical = 3.dp)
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
                        fontSize = 10.5.sp,
                        fontWeight = FontWeight.Black,
                        letterSpacing = 0.8.sp
                    )
                }

                Text(
                    text = "CH ${String.format("%03d", channel.number)} · ${channel.category}",
                    color = Color(0xE6FFFFFF),
                    fontSize = 11.5.sp,
                    fontWeight = FontWeight.Medium,
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(Color(0x280A101E))
                        .padding(horizontal = 10.dp, vertical = 3.dp)
                )

                Text(
                    text = if (playerState.videoHeight > 0) playerState.qualityBadge else "${channel.routes.size} 线路",
                    color = TvAccentEmerald,
                    fontSize = 11.5.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(Color(0x2810B981))
                        .padding(horizontal = 10.dp, vertical = 3.dp)
                )
            }

            // Channel Title & Hint
            Column {
                Text(
                    text = channel.name,
                    color = Color.White,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    style = TextStyle(shadow = cinemaShadow),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(Modifier.height(3.dp))
                Text(
                    text = "当前正在顶部实时预览（线路 ${activeRouteIdx + 1}/${channel.routes.size.coerceAtLeast(1)}）· 再次点击立即全屏",
                    color = Color(0xC8CBD5E1),
                    fontSize = 12.sp,
                    style = TextStyle(shadow = cinemaShadow),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            // Modern Icon Hero CTAs
            val entryFocus = LocalContentFocusRequester.current
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                TvToolbarPillButton(
                    label = "全屏观看",
                    icon = Icons.Rounded.Fullscreen,
                    primary = true,
                    onClick = onEnterFullscreen,
                    modifier = if (entryFocus != null) Modifier.focusRequester(entryFocus) else Modifier
                )
                if (channel.routes.size > 1) {
                    TvToolbarPillButton(
                        label = "换线路",
                        icon = Icons.Rounded.SwapHoriz,
                        onClick = onSwitchRoute
                    )
                }
                TvToolbarPillButton(
                    label = if (isFavorite) "已收藏" else "收藏",
                    icon = if (isFavorite) Icons.Rounded.Favorite else Icons.Rounded.FavoriteBorder,
                    accent = if (isFavorite) TvAccentAmber else null,
                    onClick = onToggleFav
                )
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
                        TvBackButton(
                            label = "返回大厅",
                            onClick = { viewModel.exitFullscreenPlayer() }
                        )
                    }
                }
            }
        }

        // Auto-hiding Transparent Immersive Live OSD Bottom Bar (zero card box, pure cinema gradient scrim!)
        TvFadeOverlay(
            visible = uiState.showOsd && !uiState.showLiveDrawer && !uiState.showLiveMenu && playerState.errorMessage == null,
            modifier = Modifier.align(Alignment.BottomCenter)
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
                            0.30f to Color(0x6604070E),
                            0.74f to Color(0xBD04070E),
                            1.0f to Color(0xE804070E)
                        )
                    )
                    .padding(start = 40.dp, end = 40.dp, top = 46.dp, bottom = 24.dp)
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
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(5.dp),
                                modifier = Modifier
                                    .clip(CircleShape)
                                    .background(Color(0xFFEF4444))
                                    .padding(horizontal = 9.dp, vertical = 3.dp)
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
                                    fontSize = 10.5.sp,
                                    fontWeight = FontWeight.Black,
                                    letterSpacing = 0.8.sp
                                )
                            }
                            if (activeChannel != null) {
                                Text(
                                    text = String.format("%03d", activeChannel.number),
                                    color = Color(0xAAFFFFFF),
                                    fontSize = 16.sp,
                                    fontFamily = FontFamily.Monospace,
                                    fontWeight = FontWeight.Bold,
                                    style = TextStyle(shadow = cinemaTextShadow)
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
                            Text(
                                text = "${playerState.qualityBadge} · ${playerState.selectedQualityLabel}",
                                color = TvAccentEmerald,
                                fontSize = 11.5.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier
                                    .clip(CircleShape)
                                    .background(Color(0x2E34D399))
                                    .padding(horizontal = 9.dp, vertical = 3.dp)
                            )
                            if (activeChannel != null) {
                                Text(
                                    text = "线路 ${uiState.activeLiveRouteIdx + 1}/${activeChannel.routes.size}",
                                    color = Color(0xEEFFFFFF),
                                    fontSize = 11.5.sp,
                                    modifier = Modifier
                                        .clip(CircleShape)
                                        .background(Color(0x28FFFFFF))
                                        .padding(horizontal = 9.dp, vertical = 3.dp)
                                )
                            }
                        }
                        Spacer(Modifier.height(7.dp))
                        Text(
                            text = "↑↓ 快速切台  ·  ←→ 换线路  ·  OK 节目列表  ·  菜单键 换源/清晰度/画面比例  ·  双击返回退出",
                            color = Color(0x99CBD5E1),
                            fontSize = 11.5.sp,
                            style = TextStyle(shadow = cinemaTextShadow),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }

                    Spacer(Modifier.width(16.dp))

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        TvToolbarPillButton(
                            label = "节目列表",
                            icon = Icons.Rounded.Tv,
                            primary = true,
                            onClick = { viewModel.toggleLiveDrawer() }
                        )
                        TvToolbarPillButton(
                            label = "换源 / 画质",
                            icon = Icons.Rounded.SwapHoriz,
                            accent = TvAccentBlue,
                            onClick = { viewModel.toggleLiveMenu() }
                        )
                        if (activeChannel != null) {
                            TvToolbarPillButton(
                                label = if (isFav) "已收藏" else "收藏",
                                icon = if (isFav) Icons.Rounded.Favorite else Icons.Rounded.FavoriteBorder,
                                accent = if (isFav) TvAccentAmber else null,
                                onClick = { viewModel.toggleFavorite(activeChannel) }
                            )
                        }
                        TvBackButton(
                            label = "退出",
                            compact = true,
                            onClick = { viewModel.exitFullscreenPlayer() }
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
            .width(420.dp)
            .background(
                Brush.horizontalGradient(
                    0.0f to Color(0xB8080D19),
                    0.18f to Color(0xEB090F1E),
                    1.0f to Color(0xF6070B14)
                )
            )
            .padding(start = 26.dp, end = 24.dp, top = 24.dp, bottom = 22.dp)
    ) {
        // Header
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "直播源与画质",
                    color = Color.White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "${activeChannel?.name ?: "直播频道"} · 线路、分辨率与比例",
                    color = TvTextSecondary,
                    fontSize = 12.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            TvDismissButton(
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
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.HighQuality,
                        contentDescription = null,
                        tint = TvAccentEmerald,
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = "清晰度 / 分辨率（当前：${playerState.qualityBadge}）",
                        color = TvAccentEmerald,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
                playerState.availableQualities.forEachIndexed { qIdx, opt ->
                    val isSelected = playerState.selectedMaxHeight == opt.maxHeight
                    val mod = if (activeChannel == null && qIdx == 0) {
                        Modifier.fillMaxWidth().focusRequester(firstControlFocus)
                    } else {
                        Modifier.fillMaxWidth()
                    }
                    TvFocusCard(
                        onClick = {
                            if (playerState.hasMultiQualityTracks) {
                                viewModel.selectVideoQuality(opt.maxHeight)
                            } else {
                                viewModel.showToast("当前频道为单清晰度直链，已锁定原画（${playerState.qualityBadge}）")
                            }
                        },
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
            .background(
                Brush.horizontalGradient(
                    0.0f to Color(0xF6070B14),
                    0.82f to Color(0xEB090F1E),
                    1.0f to Color(0xB8080D19)
                )
            )
            .padding(vertical = 24.dp, horizontal = 20.dp)
    ) {
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(6.dp),
            modifier = Modifier
                .width(138.dp)
                .fillMaxHeight()
        ) {
            items(categories, key = { it }) { cat ->
                val active = cat == uiState.selectedCategory
                TvFocusCard(
                    onClick = { viewModel.selectCategory(cat) },
                    shape = CircleShape,
                    containerColor = if (active) Color(0x2A38BDF8) else Color.Transparent,
                    focusedColor = Color.White,
                    selected = active,
                    focusScale = 1.04f,
                    modifier = Modifier.fillMaxWidth()
                ) { isFocused ->
                    Text(
                        text = cat,
                        color = if (isFocused) TvBgDeep else if (active) Color.White else Color(0xAACBD5E1),
                        fontSize = 13.sp,
                        fontWeight = if (active) FontWeight.Bold else FontWeight.Medium,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 9.dp)
                    )
                }
            }
        }

        Box(
            modifier = Modifier
                .padding(horizontal = 14.dp)
                .width(1.dp)
                .fillMaxHeight()
                .background(Color(0x18FFFFFF))
        )

        Column(modifier = Modifier.weight(1f).fillMaxHeight()) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 14.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Tv,
                        contentDescription = null,
                        tint = TvAccentBlue,
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = "${uiState.selectedCategory} (${list.size})",
                        color = Color.White,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
                TvDismissButton(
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
    val metrics = LocalTvMetrics.current
    val gridState = rememberLazyGridState()
    val entryFocus = LocalContentFocusRequester.current

    val submittedQ = uiState.submittedVodSearch.trim()
    val isSearchMode = submittedQ.isNotEmpty()

    val activeSite = remember(uiState.vodSites, uiState.activeVodSiteId) {
        uiState.vodSites.find { it.id == uiState.activeVodSiteId } ?: uiState.vodSites.firstOrNull()
    }
    val spotlightItem = remember(uiState.vodItems, uiState.spotlightVodId) {
        uiState.vodItems.find { it.id == uiState.spotlightVodId } ?: uiState.vodItems.firstOrNull()
    }
    val latestWatch = uiState.vodHistory.firstOrNull()

    val allSearchMatches = uiState.vodSearchResults
    val searchSiteCounts = remember(allSearchMatches) {
        allSearchMatches.groupingBy { it.siteName }.eachCount().entries.sortedByDescending { it.value }
    }
    val visibleSearchMatches = remember(allSearchMatches, uiState.vodSearchSiteFilter) {
        if (uiState.vodSearchSiteFilter == "全部") allSearchMatches
        else allSearchMatches.filter { it.siteName == uiState.vodSearchSiteFilter }
    }

    LaunchedEffect(gridState, isSearchMode, uiState.vodHasMore, uiState.isLoadingMoreVod, uiState.vodItems.size) {
        if (isSearchMode) return@LaunchedEffect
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

    Column(modifier = Modifier.fillMaxSize()) {
        // Browse Mode: Full-Bleed Netflix/Apple TV Hero Banner; Search Mode: Clear room for Top Search Bar + Quick Ribbon
        if (!isSearchMode && spotlightItem != null) {
            VodHeroBanner(
                item = spotlightItem,
                latestWatch = latestWatch,
                activeSiteName = activeSite?.name ?: "默认",
                onPlayNow = { viewModel.playVodEpisode(spotlightItem, 0) },
                onOpenDetail = { viewModel.openVodItem(spotlightItem) },
                onResumeHistory = { rec -> viewModel.resumeVodFromHistory(rec) },
                onSwitchSite = { viewModel.cycleNextVodSite() },
                entryFocus = entryFocus,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(192.dp + metrics.headerHeight)
            )
            Spacer(Modifier.height(6.dp))
        } else if (isSearchMode) {
            Spacer(Modifier.height(metrics.headerHeight + 48.dp))
        } else {
            Spacer(Modifier.height(metrics.headerHeight + 8.dp))
        }

        if (isSearchMode) {
            // Search Results Sub-Bar: Sleek Back Pill + Match Count + Per-Site Filter Pills
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = metrics.horizontalPadding)
            ) {
                TvBackButton(
                    label = "返回片库",
                    compact = true,
                    onClick = { viewModel.clearVodSearch() },
                    modifier = if (entryFocus != null) Modifier.focusRequester(entryFocus) else Modifier
                )
                Text(
                    text = if (uiState.isSearchingVod) {
                        "正在聚合多源检索「$submittedQ」..."
                    } else {
                        "「$submittedQ」找到 ${visibleSearchMatches.size} 部"
                    },
                    color = Color.White,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1
                )
                if (searchSiteCounts.size > 1) {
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
                                    text = "全部 (${allSearchMatches.size})",
                                    color = if (isFocused || active) TvBgDeep else Color(0xD8FFFFFF),
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                )
                            }
                        }
                        items(searchSiteCounts, key = { "vsf_${it.key}" }) { (siteName, count) ->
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
                }
            }

            Spacer(Modifier.height(6.dp))

            when {
                uiState.isSearchingVod && allSearchMatches.isEmpty() -> {
                    Box(modifier = Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            CinemaFluidSpinner(size = 42.dp)
                            Spacer(Modifier.height(14.dp))
                            Text(
                                text = "正在聚合 ${uiState.vodSites.count { it.enabled }} 个高速片源搜索「$submittedQ」...",
                                color = Color(0xCCE2E8F0),
                                fontSize = 14.sp
                            )
                        }
                    }
                }
                allSearchMatches.isEmpty() -> {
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
                                text = "试试缩短片名关键词，或直接点击上方热门搜索",
                                color = TvTextSecondary,
                                fontSize = 13.sp
                            )
                            Spacer(Modifier.height(16.dp))
                            TvBackButton(
                                label = "返回影视点播",
                                onClick = { viewModel.clearVodSearch() }
                            )
                        }
                    }
                }
                else -> {
                    LazyVerticalGrid(
                        columns = GridCells.Fixed(metrics.vodGridColumns),
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp),
                        contentPadding = PaddingValues(start = metrics.horizontalPadding, end = metrics.horizontalPadding, top = 8.dp, bottom = 40.dp),
                        modifier = Modifier.weight(1f).fillMaxWidth()
                    ) {
                        gridItems(visibleSearchMatches, key = { "vod_sr_${it.id}" }) { item ->
                            VodPosterCard(
                                item = item,
                                onFocused = {},
                                onClick = { viewModel.openVodItem(item) }
                            )
                        }
                    }
                }
            }
        } else {
            if (uiState.isLoadingVod) {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(metrics.vodGridColumns),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    contentPadding = PaddingValues(start = metrics.horizontalPadding, end = metrics.horizontalPadding, top = 8.dp, bottom = 40.dp),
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
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "当前片源（${activeSite?.name ?: "默认"}）暂未返回内容",
                            color = TvTextSecondary,
                            fontSize = 14.sp
                        )
                        Spacer(Modifier.height(14.dp))
                        TvToolbarPillButton(
                            label = "切换下一个高速片源 ▾",
                            accent = TvAccentBlue,
                            onClick = { viewModel.cycleNextVodSite() },
                            modifier = if (entryFocus != null) Modifier.focusRequester(entryFocus) else Modifier
                        )
                    }
                }
            } else {
                LazyVerticalGrid(
                    state = gridState,
                    columns = GridCells.Fixed(metrics.vodGridColumns),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    contentPadding = PaddingValues(start = metrics.horizontalPadding, end = metrics.horizontalPadding, top = 8.dp, bottom = 44.dp),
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
}

@Composable
private fun VodHeroBanner(
    item: VodItem,
    latestWatch: VodWatchRecord?,
    activeSiteName: String,
    onPlayNow: () -> Unit,
    onOpenDetail: () -> Unit,
    onResumeHistory: (VodWatchRecord) -> Unit,
    onSwitchSite: () -> Unit,
    entryFocus: FocusRequester?,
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
                    top = metrics.headerHeight + 4.dp,
                    bottom = 10.dp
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
                    fontSize = 23.sp,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(Modifier.height(3.dp))
                Text(
                    text = item.summary.ifBlank {
                        if (item.actors.isNotBlank()) "主演：${item.actors}" else "云端多源高速秒播 · 共 ${item.episodes.size} 集"
                    },
                    color = Color(0xA6CBD5E1),
                    fontSize = 12.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                TvActionButton(
                    label = "▶ 立即播放",
                    primary = true,
                    onClick = onPlayNow,
                    modifier = if (entryFocus != null) Modifier.focusRequester(entryFocus) else Modifier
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
                TvToolbarPillButton(
                    label = "片源：$activeSiteName ▾",
                    accent = TvAccentBlue,
                    onClick = onSwitchSite
                )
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
                TvBackButton(
                    label = "返回",
                    onClick = onClose
                )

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
    val panelOpen = uiState.activeVodPanel != VodPlayerPanel.NONE

    val playPauseFocus = remember { FocusRequester() }
    val errorRetryFocus = remember { FocusRequester() }

    LaunchedEffect(uiState.showOsd, uiState.activeVodPanel, playerState.errorMessage) {
        if (playerState.errorMessage != null) {
            delay(80L)
            runCatching { errorRetryFocus.requestFocus() }
        } else if (uiState.showOsd && !panelOpen) {
            delay(80L)
            runCatching { playPauseFocus.requestFocus() }
        }
    }

    val activeSubtitleLines = remember(
        uiState.settings.subtitleStyle.enabled,
        uiState.externalSubtitleCues,
        uiState.subtitleOffsetMs,
        playerState.currentPositionMs,
        playerState.embeddedSubtitleCues
    ) {
        if (!uiState.settings.subtitleStyle.enabled) {
            emptyList()
        } else if (uiState.externalSubtitleCues.isNotEmpty()) {
            SubtitleParser.findActiveLines(
                uiState.externalSubtitleCues,
                (playerState.currentPositionMs + uiState.subtitleOffsetMs).coerceAtLeast(0L)
            )
        } else {
            playerState.embeddedSubtitleCues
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
            hideNativeSubtitles = true,
            modifier = Modifier.fillMaxSize()
        )

        // Live-Styled Compose Subtitle Overlay (works identically for external searched subs & embedded tracks!)
        VodSubtitleOverlay(
            lines = activeSubtitleLines,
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
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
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
                            onClick = { viewModel.openVodPanel(VodPlayerPanel.EPISODES) }
                        )
                        TvBackButton(
                            label = "退出播放",
                            onClick = { viewModel.exitFullscreenPlayer() }
                        )
                    }
                }
            }
        }

        // Bottom Immersive Transparent VOD Control Bar (Apple TV / Infuse style — zero card border, draggable & D-pad scrubbable seek bar!)
        TvFadeOverlay(
            visible = uiState.showOsd && !panelOpen && playerState.errorMessage == null,
            modifier = Modifier.align(Alignment.BottomCenter)
        ) {
            LaunchedEffect(Unit) {
                delay(60L)
                runCatching { playPauseFocus.requestFocus() }
            }
            val hasNextEp = item != null && uiState.activeVodEpisodeIdx + 1 < item.episodes.size
            val cinemaTextShadow = androidx.compose.ui.graphics.Shadow(
                color = Color(0xCC000000),
                offset = Offset(0f, 1.5f),
                blurRadius = 8f
            )
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.verticalGradient(
                            0.0f to Color.Transparent,
                            0.28f to Color(0x6604070E),
                            0.72f to Color(0xBD04070E),
                            1.0f to Color(0xE804070E)
                        )
                    )
                    .padding(start = 40.dp, end = 40.dp, top = 44.dp, bottom = 22.dp)
            ) {
                // Row 1: Title + Episode + Quality/Subtitle Badges | Live Monospace Time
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
                        Text(
                            text = playerState.qualityBadge,
                            color = TvAccentEmerald,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier
                                .clip(CircleShape)
                                .background(Color(0x2E34D399))
                                .padding(horizontal = 9.dp, vertical = 2.dp)
                        )
                        if (uiState.activeExternalSubtitle != null) {
                            Text(
                                text = "字幕 ${uiState.activeExternalSubtitle.ext.uppercase()}",
                                color = TvAccentBlue,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.SemiBold,
                                modifier = Modifier
                                    .clip(CircleShape)
                                    .background(Color(0x2E38BDF8))
                                    .padding(horizontal = 9.dp, vertical = 2.dp)
                            )
                        }
                    }
                    Spacer(Modifier.width(14.dp))
                    Text(
                        text = "${formatDurationMs(playerState.currentPositionMs)} / ${formatDurationMs(playerState.durationMs)}",
                        color = Color(0xF0FFFFFF),
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold,
                        fontFamily = FontFamily.Monospace,
                        style = TextStyle(shadow = cinemaTextShadow)
                    )
                }

                // Row 2: Transparent Draggable & D-Pad Scrubbable Seek Bar (with floating preview time bubble)
                TvImmersiveSeekBar(
                    positionMs = playerState.currentPositionMs,
                    bufferedMs = playerState.bufferedPositionMs,
                    durationMs = playerState.durationMs,
                    onSeekTo = { targetMs ->
                        viewModel.playerController.seekTo(targetMs)
                        viewModel.revealOsd(6500L)
                    },
                    onScrubbing = { viewModel.revealOsd(7500L) },
                    onCenterClick = {
                        viewModel.playerController.togglePlayPause()
                        viewModel.revealOsd(6500L)
                    },
                    formatTime = ::formatDurationMs,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(Modifier.height(10.dp))

                // Row 3: Modern Cinema Transport Cluster (Left) + Frosted Icon Pills (Right)
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    // Left: Circular Vector Transport Buttons
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        TvMusicIconButton(
                            icon = TvMusicIconType.REPLAY,
                            size = 42.dp,
                            onClick = {
                                viewModel.playerController.seekBy(-15_000L)
                                viewModel.revealOsd(6500L)
                            }
                        )
                        TvMusicIconButton(
                            icon = if (playerState.isPlaying) TvMusicIconType.PAUSE else TvMusicIconType.PLAY,
                            size = 52.dp,
                            primary = true,
                            onClick = {
                                viewModel.playerController.togglePlayPause()
                                viewModel.revealOsd(6500L)
                            },
                            modifier = Modifier.focusRequester(playPauseFocus)
                        )
                        TvMusicIconButton(
                            icon = TvMusicIconType.FORWARD,
                            size = 42.dp,
                            onClick = {
                                viewModel.playerController.seekBy(15_000L)
                                viewModel.revealOsd(6500L)
                            }
                        )
                        if (hasNextEp && item != null) {
                            TvMusicIconButton(
                                icon = TvMusicIconType.NEXT,
                                size = 42.dp,
                                onClick = {
                                    viewModel.playVodEpisode(item, uiState.activeVodEpisodeIdx + 1)
                                    viewModel.revealOsd(6500L)
                                }
                            )
                        }
                    }

                    // Right: Sleek Material-Rounded Icon Pills
                    LazyRow(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        item(key = "vod_tb_ep") {
                            TvToolbarPillButton(
                                label = "选集 (${item?.episodes?.size ?: 0})",
                                icon = Icons.Rounded.VideoLibrary,
                                accent = TvAccentBlue,
                                onClick = { viewModel.openVodPanel(VodPlayerPanel.EPISODES) }
                            )
                        }
                        item(key = "vod_tb_quality") {
                            TvToolbarPillButton(
                                label = "清晰度",
                                icon = Icons.Rounded.HighQuality,
                                accent = TvAccentEmerald,
                                activeBadge = playerState.qualityBadge,
                                onClick = { viewModel.openVodPanel(VodPlayerPanel.QUALITY) }
                            )
                        }
                        item(key = "vod_tb_sub_search") {
                            TvToolbarPillButton(
                                label = "字幕",
                                icon = Icons.Rounded.Subtitles,
                                activeBadge = if (uiState.activeExternalSubtitle != null) "已载" else null,
                                onClick = { viewModel.openVodPanel(VodPlayerPanel.SUBTITLE_SEARCH) }
                            )
                        }
                        item(key = "vod_tb_sub_style") {
                            TvToolbarPillButton(
                                label = "样式",
                                icon = Icons.Rounded.Tune,
                                activeBadge = if (!uiState.settings.subtitleStyle.enabled) "已关" else "${uiState.settings.subtitleStyle.fontSizeSp}px",
                                onClick = { viewModel.openVodPanel(VodPlayerPanel.SUBTITLE_STYLE) }
                            )
                        }
                        item(key = "vod_tb_rate") {
                            TvToolbarPillButton(
                                label = "${uiState.settings.playbackRate}x",
                                icon = Icons.Rounded.Speed,
                                onClick = {
                                    viewModel.cyclePlaybackRate()
                                    viewModel.revealOsd(6500L)
                                }
                            )
                        }
                        item(key = "vod_tb_aspect") {
                            TvToolbarPillButton(
                                label = uiState.settings.aspectMode.label,
                                icon = Icons.Rounded.AspectRatio,
                                onClick = {
                                    viewModel.cycleAspectMode()
                                    viewModel.revealOsd(6500L)
                                }
                            )
                        }
                        item(key = "vod_tb_exit") {
                            TvBackButton(
                                label = "退出",
                                compact = true,
                                onClick = { viewModel.exitFullscreenPlayer() }
                            )
                        }
                    }
                }

                Spacer(Modifier.height(8.dp))
                Text(
                    text = "按 ↑ 聚焦进度条按 ←→ 自由快进/快退（也支持直接拖动）  ·  双击返回键退出",
                    color = Color(0x99CBD5E1),
                    fontSize = 11.5.sp,
                    style = TextStyle(shadow = cinemaTextShadow),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }

        // Right Drawer 1: Episodes
        TvSlideDrawerContainer(
            visible = uiState.activeVodPanel == VodPlayerPanel.EPISODES && item != null,
            fromRight = true,
            modifier = Modifier.align(Alignment.CenterEnd)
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

        // Right Drawer 2: Resolution / Quality Selector
        TvSlideDrawerContainer(
            visible = uiState.activeVodPanel == VodPlayerPanel.QUALITY,
            fromRight = true,
            modifier = Modifier.align(Alignment.CenterEnd)
        ) {
            VodQualityDrawer(
                uiState = uiState,
                playerState = playerState,
                viewModel = viewModel
            )
        }

        // Right Drawer 3: Subtitle Search & Track Switcher
        TvSlideDrawerContainer(
            visible = uiState.activeVodPanel == VodPlayerPanel.SUBTITLE_SEARCH,
            fromRight = true,
            modifier = Modifier.align(Alignment.CenterEnd)
        ) {
            VodSubtitleSearchDrawer(
                uiState = uiState,
                playerState = playerState,
                viewModel = viewModel
            )
        }

        // Right Drawer 4: Subtitle Style Settings
        TvSlideDrawerContainer(
            visible = uiState.activeVodPanel == VodPlayerPanel.SUBTITLE_STYLE,
            fromRight = true,
            modifier = Modifier.align(Alignment.CenterEnd)
        ) {
            VodSubtitleStyleDrawer(
                uiState = uiState,
                viewModel = viewModel
            )
        }
    }
}

@Composable
private fun VodSubtitleOverlay(
    lines: List<String>,
    style: SubtitleStyleSettings,
    osdVisible: Boolean,
    modifier: Modifier = Modifier
) {
    if (!style.enabled || lines.isEmpty()) return
    val textColor = Color(style.textColorArgb.toInt())
    val bgColor = if (style.bgAlpha > 0.01f) Color.Black.copy(alpha = style.bgAlpha) else Color.Transparent
    val bottomPad = (style.bottomMarginDp + if (osdVisible) 136 else 0).dp

    Box(
        contentAlignment = Alignment.BottomCenter,
        modifier = modifier
            .padding(start = 56.dp, end = 56.dp, bottom = bottomPad)
    ) {
        Box(
            modifier = Modifier
                .clip(Shape12)
                .background(bgColor)
                .padding(
                    horizontal = if (style.bgAlpha > 0.01f) 18.dp else 8.dp,
                    vertical = if (style.bgAlpha > 0.01f) 8.dp else 4.dp
                )
        ) {
            Text(
                text = lines.joinToString("\n"),
                textAlign = TextAlign.Center,
                style = TextStyle(
                    color = textColor,
                    fontSize = style.fontSizeSp.sp,
                    lineHeight = (style.fontSizeSp * 1.32f).sp,
                    fontWeight = if (style.isBold) FontWeight.Bold else FontWeight.Medium,
                    shadow = if (style.hasOutline) {
                        androidx.compose.ui.graphics.Shadow(
                            color = Color(0xF0000000),
                            offset = Offset(0f, 2f),
                            blurRadius = 6f
                        )
                    } else {
                        null
                    }
                )
            )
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
            .width(440.dp)
            .background(Color(0xF40B101D))
            .border(1.dp, Color(0x24FFFFFF))
            .padding(24.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.weight(1f)) {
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
            TvDismissButton(label = "收起", onClick = { viewModel.closeVodPanel() })
        }

        Spacer(Modifier.height(16.dp))

        Column(
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
        ) {
            // Section 1: Real Video Tracks / Resolution Options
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
                        fontSize = 11.sp,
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
                                        fontSize = 11.5.sp
                                    )
                                }
                            }
                            if (isSelected) {
                                Text(
                                    text = "✓ 当前",
                                    color = if (isFocused) TvBgDeep else TvAccentEmerald,
                                    fontSize = 11.5.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }

            // Section 2: Aspect Ratio
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("画面比例", color = TvAccentBlue, fontSize = 13.sp, fontWeight = FontWeight.Bold)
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
                                modifier = Modifier.fillMaxWidth().padding(vertical = 10.dp, horizontal = 4.dp)
                            )
                        }
                    }
                }
            }

            // Section 3: Quality Preference Toggle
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
            .width(480.dp)
            .background(Color(0xF50B101D))
            .border(1.dp, Color(0x24FFFFFF))
            .padding(24.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.weight(1f)) {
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
            TvDismissButton(label = "收起", onClick = { viewModel.closeVodPanel() })
        }

        Spacer(Modifier.height(14.dp))

        // Unified TV Search Input Box (with ⌫, 清空 & TV IME)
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

        // Quick Action Row: Disable Subtitles + Style Shortcut + Time Offset Controls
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
                                    fontSize = 11.5.sp,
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
                                            fontSize = 10.5.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Text(
                                            text = sub.language,
                                            color = if (isFocused) Color(0xFF334155) else TvTextSecondary,
                                            fontSize = 11.sp,
                                            maxLines = 1
                                        )
                                        if (sub.durationMs > 0L) {
                                            Text(
                                                text = "· ${formatDurationMs(sub.durationMs)}",
                                                color = if (isFocused) Color(0xFF475569) else Color(0x88CBD5E1),
                                                fontSize = 11.sp
                                            )
                                        }
                                    }
                                }
                                Spacer(Modifier.width(8.dp))
                                Text(
                                    text = if (isActive) "✓ 已加载" else "加载",
                                    color = if (isFocused) TvBgDeep else if (isActive) TvAccentEmerald else TvAccentBlue,
                                    fontSize = 11.5.sp,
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
            .width(460.dp)
            .background(Color(0xF50B101D))
            .border(1.dp, Color(0x24FFFFFF))
            .padding(24.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text("字幕样式设置", color = Color.White, fontSize = 19.sp, fontWeight = FontWeight.Bold)
                Text("所有调整即时生效并自动保存", color = TvTextSecondary, fontSize = 12.sp)
            }
            TvDismissButton(label = "收起", onClick = { viewModel.closeVodPanel() })
        }

        Spacer(Modifier.height(14.dp))

        // Live Visual Preview Stage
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

            // Font Size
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

            // Text Color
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

            // Background Opacity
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

            // Vertical Bottom Position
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
                TvDismissButton(label = "收起", onClick = onClose)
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
                TvBackButton(
                    label = "返回",
                    onClick = onClose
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
// Tab 3: YesPlayMusic-Inspired Free Online Aggregated Music & Synced Lyrics Stage
// =============================================================================

@Composable
private fun KtvScreen(
    uiState: OpenTvUiState,
    playerState: PlayerUiState,
    viewModel: OpenTvViewModel
) {
    val quickArtists = remember {
        listOf("Lo-Fi", "华语流行", "粤语经典", "Piano", "Chill", "Jazz", "Classical", "Rock")
    }
    val sourceFilters = remember {
        listOf(
            "all" to "全部源",
            "audius" to "Audius 完整",
            "jamendo" to "Jamendo 完整",
            "wikimedia" to "公共乐库",
            "radio" to "24h 电台"
        )
    }
    val ypmBlue = Color(0xFF4F8BFF)
    val ypmSurface = Color(0xB80E1424)
    val filteredSongs = remember(uiState.ktvSongs, uiState.ktvSourceFilter) {
        viewModel.filteredKtvSongs()
    }
    val sourceCounts = remember(uiState.ktvSongs) {
        uiState.ktvSongs.groupingBy { it.source }.eachCount()
    }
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
    val activeSong = uiState.activeKtvSong
    val ktvEntryFocus = LocalContentFocusRequester.current

    fun sourceAccent(source: String): Color = when (source) {
        "audius" -> TvAccentEmerald
        "jamendo" -> TvAccentBlue
        "wikimedia" -> Color(0xFFA78BFA)
        "radio" -> TvAccentAmber
        else -> TvTextSecondary
    }

    fun formatTrackSec(sec: Int): String {
        if (sec <= 0) return "--:--"
        val m = sec / 60
        val s = sec % 60
        return String.format("%02d:%02d", m, s)
    }

    Row(
        horizontalArrangement = Arrangement.spacedBy(22.dp),
        modifier = Modifier
            .fillMaxSize()
            .padding(
                start = metrics.horizontalPadding,
                end = metrics.horizontalPadding,
                top = metrics.headerHeight + 8.dp,
                bottom = 18.dp
            )
    ) {
        // Left 42%: Borderless Immersive YesPlayMusic Stage (Adaptive BoxWithConstraints — zero clipping on 540dp TVs!)
        BoxWithConstraints(
            modifier = Modifier
                .weight(0.42f)
                .fillMaxHeight()
        ) {
            val coverSize = (maxHeight * 0.36f).coerceIn(124.dp, 184.dp)
            val coverShape = RoundedCornerShape(22.dp)
            val primaryBtnSize = if (maxHeight < 420.dp) 58.dp else 64.dp
            val sideBtnSize = if (maxHeight < 420.dp) 46.dp else 52.dp

            // Soft ambient spotlight behind album cover (zero card border — pure cinema immersion!)
            Canvas(modifier = Modifier.fillMaxSize()) {
                val glowCenter = Offset(size.width * 0.5f, size.height * 0.25f)
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            Color(0x40335EEA),
                            Color(0x1838BDF8),
                            Color.Transparent
                        ),
                        center = glowCenter,
                        radius = size.minDimension * 0.68f
                    ),
                    radius = size.minDimension * 0.68f,
                    center = glowCenter
                )
            }

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 14.dp, vertical = 6.dp)
            ) {
                // Hero Album Cover Art (Large borderless floating artwork)
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(coverSize)
                        .shadow(24.dp, coverShape, ambientColor = ypmBlue, spotColor = Color(0x88335EEA))
                        .clip(coverShape)
                        .background(
                            Brush.linearGradient(
                                colors = listOf(Color(0xFF1A2542), Color(0xFF335EEA).copy(alpha = 0.65f))
                            )
                        )
                ) {
                    if (activeSong != null && activeSong.picUrl.isNotBlank()) {
                        TvPosterImage(
                            url = activeSong.picUrl,
                            title = activeSong.title,
                            modifier = Modifier.fillMaxSize(),
                            showFallbackText = false
                        )
                    } else {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = "♫",
                                color = Color.White.copy(alpha = 0.90f),
                                fontSize = 54.sp,
                                fontWeight = FontWeight.Light
                            )
                            Text(
                                text = "OpenTV Music",
                                color = Color(0xBCCBD5E1),
                                fontSize = 11.5.sp,
                                fontWeight = FontWeight.SemiBold,
                                letterSpacing = 1.1.sp
                            )
                        }
                    }
                }

                Spacer(Modifier.height(10.dp))

                // Song Title, Artist & Source Pill
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = activeSong?.title ?: "免费全网音乐聚合",
                        color = Color.White,
                        fontSize = if (metrics.isCompact) 19.sp else 21.sp,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Spacer(Modifier.height(3.dp))
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = if (activeSong != null) {
                                buildString {
                                    append(activeSong.artist)
                                    if (activeSong.album.isNotBlank()) append(" · ${activeSong.album}")
                                }
                            } else {
                                "Audius · Jamendo · 公共乐库 · 24h 电台（免登录完整版）"
                            },
                            color = Color(0xC8CBD5E1),
                            fontSize = 12.5.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.weight(1f, fill = false)
                        )
                        if (activeSong != null) {
                            val badgeColor = sourceAccent(activeSong.source)
                            val note = uiState.ktvResolvedNote.takeIf { it.isNotBlank() } ?: activeSong.sourceLabel
                            Text(
                                text = note,
                                color = badgeColor,
                                fontSize = 10.5.sp,
                                fontWeight = FontWeight.SemiBold,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier
                                    .clip(CircleShape)
                                    .background(badgeColor.copy(alpha = 0.16f))
                                    .padding(horizontal = 9.dp, vertical = 2.dp)
                            )
                        }
                    }
                }

                // Immersive Synced LRC Lyrics Stage (Flexible weight(1f) so transport controls NEVER clip!)
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(6.dp, Alignment.CenterVertically),
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .padding(horizontal = 6.dp, vertical = 4.dp)
                ) {
                    if (uiState.isResolvingKtv) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            CinemaFluidSpinner(size = 20.dp, accentColor = ypmBlue)
                            Text(text = "正在解析音源与同步歌词...", color = TvAccentBlue, fontSize = 13.5.sp)
                        }
                    } else if (uiState.ktvErrorMessage != null) {
                        Text(
                            text = uiState.ktvErrorMessage,
                            color = TvAccentAmber,
                            fontSize = 12.5.sp,
                            textAlign = TextAlign.Center,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                    } else if (activeSong == null) {
                        Text(
                            text = "右侧搜索或点击任意歌曲即刻开启沉浸听歌",
                            color = Color(0xBBCBD5E1),
                            fontSize = 13.5.sp,
                            textAlign = TextAlign.Center
                        )
                    } else if (uiState.ktvLyrics.isEmpty()) {
                        Text(
                            text = "正在高清播放中（纯音乐或暂无同步歌词）",
                            color = Color(0xAACBD5E1),
                            fontSize = 13.5.sp,
                            textAlign = TextAlign.Center
                        )
                    } else {
                        val safeIdx = activeLyricIndex.coerceAtLeast(0)
                        val offsets = listOf(-1, 0, 1)
                        offsets.forEach { delta ->
                            val line = uiState.ktvLyrics.getOrNull(safeIdx + delta)?.text.orEmpty()
                            val isCurrent = delta == 0
                            Text(
                                text = if (isCurrent) line.ifBlank { "♪ ♪ ♪" } else line.ifBlank { " " },
                                color = if (isCurrent) Color.White else Color(0x8CCBD5E1),
                                fontSize = if (isCurrent) 19.sp else 13.sp,
                                fontWeight = if (isCurrent) FontWeight.Bold else FontWeight.Normal,
                                style = if (isCurrent) {
                                    TextStyle(
                                        shadow = androidx.compose.ui.graphics.Shadow(
                                            color = Color(0x9938BDF8),
                                            offset = Offset(0f, 1.5f),
                                            blurRadius = 12f
                                        )
                                    )
                                } else TextStyle.Default,
                                textAlign = TextAlign.Center,
                                maxLines = if (isCurrent) 2 else 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }

                // Slim Progress Bar + Timestamps
                Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp)) {
                    val durMs = playerState.durationMs.coerceAtLeast(1L)
                    val posMs = playerState.currentPositionMs.coerceIn(0L, durMs)
                    val progress = if (activeSong != null && playerState.durationMs > 0L) {
                        (posMs.toFloat() / durMs.toFloat()).coerceIn(0f, 1f)
                    } else 0f

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(5.dp)
                            .clip(CircleShape)
                            .background(Color(0x24FFFFFF))
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxHeight()
                                .fillMaxWidth(progress)
                                .clip(CircleShape)
                                .background(
                                    Brush.horizontalGradient(listOf(ypmBlue, TvAccentBlue))
                                )
                        )
                    }
                    Spacer(Modifier.height(4.dp))
                    Row(
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = if (activeSong != null) formatDurationMs(playerState.currentPositionMs) else "00:00",
                            color = Color(0x99CBD5E1),
                            fontSize = 11.sp,
                            fontFamily = FontFamily.Monospace
                        )
                        Text(
                            text = if (activeSong != null && playerState.durationMs > 0L) {
                                formatDurationMs(playerState.durationMs)
                            } else {
                                formatTrackSec(activeSong?.durationSec ?: 0)
                            },
                            color = Color(0x99CBD5E1),
                            fontSize = 11.sp,
                            fontFamily = FontFamily.Monospace
                        )
                    }
                }

                Spacer(Modifier.height(8.dp))

                // Large, Sleek Circular Vector Transport Controls (Prev / Big Play-Pause / Next / Stop)
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(20.dp, Alignment.CenterHorizontally),
                    modifier = Modifier.fillMaxWidth().padding(bottom = 2.dp)
                ) {
                    TvMusicIconButton(
                        icon = TvMusicIconType.PREV,
                        size = sideBtnSize,
                        onClick = { viewModel.playKtvPrevSong() }
                    )
                    TvMusicIconButton(
                        icon = if (playerState.isPlaying) TvMusicIconType.PAUSE else TvMusicIconType.PLAY,
                        size = primaryBtnSize,
                        primary = true,
                        onClick = {
                            if (activeSong == null && filteredSongs.isNotEmpty()) {
                                viewModel.playKtvSong(filteredSongs.first())
                            } else {
                                viewModel.playerController.togglePlayPause()
                            }
                        },
                        modifier = if (ktvEntryFocus != null) Modifier.focusRequester(ktvEntryFocus) else Modifier
                    )
                    TvMusicIconButton(
                        icon = TvMusicIconType.NEXT,
                        size = sideBtnSize,
                        onClick = { viewModel.playKtvNextSong() }
                    )
                    if (activeSong != null) {
                        TvMusicIconButton(
                            icon = TvMusicIconType.STOP,
                            size = 44.dp,
                            onClick = { viewModel.stopKtv() }
                        )
                    }
                }
            }
        }

        // Right 58%: YesPlayMusic Search Bar + Artist Pills + Source Filter + Track List
        Column(
            modifier = Modifier
                .weight(0.58f)
                .fillMaxHeight()
        ) {
            // Unified TV Search Input Bar (with ⌫, 清空 & reliable TV IME)
            TvSearchInputBar(
                query = uiState.ktvQuery,
                onQueryChange = { viewModel.updateKtvQuery(it) },
                onSearch = { viewModel.searchKtv(it) },
                onClear = { viewModel.clearKtvQuery() },
                placeholder = "搜索歌名、歌手、专辑（免费多源聚合）...",
                actionLabel = "搜索",
                isSearching = uiState.isSearchingKtv,
                accentColor = ypmBlue,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(10.dp))

            // Quick Artist / Vibe Discovery Strip
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(vertical = 2.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                items(quickArtists, key = { "artist_$it" }) { artist ->
                    val active = uiState.ktvQuery.equals(artist, ignoreCase = true)
                    TvFocusCard(
                        onClick = { viewModel.searchKtv(artist) },
                        shape = CircleShape,
                        containerColor = if (active) Color.White else Color(0x14FFFFFF),
                        focusedColor = Color.White,
                        selected = active,
                        focusScale = 1.04f
                    ) { isFocused ->
                        Text(
                            text = artist,
                            color = if (isFocused || active) TvBgDeep else Color(0xDDFFFFFF),
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.padding(horizontal = 13.dp, vertical = 6.dp)
                        )
                    }
                }
            }

            Spacer(Modifier.height(8.dp))

            // Source Filter Pills (全部 / Audius 完整 / Jamendo 完整 / 公共乐库 / 24h 电台)
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically,
                contentPadding = PaddingValues(vertical = 2.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                items(sourceFilters, key = { "src_${it.first}" }) { (srcKey, srcLabel) ->
                    val count = if (srcKey == "all") uiState.ktvSongs.size else (sourceCounts[srcKey] ?: 0)
                    val selected = uiState.ktvSourceFilter == srcKey
                    val dotColor = if (srcKey == "all") ypmBlue else sourceAccent(srcKey)
                    TvFocusCard(
                        onClick = { viewModel.selectKtvSourceFilter(srcKey) },
                        shape = Shape10,
                        containerColor = if (selected) dotColor.copy(alpha = 0.24f) else Color(0x10FFFFFF),
                        focusedColor = Color.White,
                        selected = selected,
                        focusScale = 1.04f
                    ) { isFocused ->
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            modifier = Modifier.padding(horizontal = 11.dp, vertical = 5.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(6.dp)
                                    .clip(CircleShape)
                                    .background(if (isFocused) TvBgDeep else dotColor)
                            )
                            Text(
                                text = "$srcLabel ($count)",
                                color = if (isFocused) TvBgDeep else if (selected) Color.White else Color(0xB8CBD5E1),
                                fontSize = 11.5.sp,
                                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
                            )
                        }
                    }
                }
            }

            Spacer(Modifier.height(10.dp))

            if (uiState.isSearchingKtv) {
                Box(modifier = Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        CinemaFluidSpinner(size = 38.dp, accentColor = ypmBlue)
                        Spacer(Modifier.height(10.dp))
                        Text("正在并发聚合全网免费曲库...", color = TvTextSecondary, fontSize = 13.sp)
                    }
                }
            } else if (filteredSongs.isEmpty()) {
                Box(modifier = Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                    Text(
                        text = uiState.ktvErrorMessage ?: "当前筛选下暂无歌曲，试试切换「全部源」或搜索其他歌名",
                        color = TvTextSecondary,
                        fontSize = 13.5.sp,
                        textAlign = TextAlign.Center
                    )
                }
            } else {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(7.dp),
                    contentPadding = PaddingValues(top = 2.dp, bottom = 36.dp),
                    modifier = Modifier.weight(1f).fillMaxWidth()
                ) {
                    itemsIndexed(filteredSongs, key = { _, s -> s.id }) { idx, song ->
                        val active = activeSong?.id == song.id
                        val badgeColor = sourceAccent(song.source)
                        TvFocusCard(
                            onClick = { viewModel.playKtvSong(song) },
                            shape = Shape14,
                            containerColor = if (active) Color(0x30335EEA) else Color(0x99121828),
                            focusedColor = Color.White,
                            selected = active,
                            focusScale = 1.02f,
                            modifier = Modifier.fillMaxWidth()
                        ) { isFocused ->
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 12.dp, vertical = 9.dp)
                            ) {
                                // Track index or live playing indicator
                                Box(
                                    contentAlignment = Alignment.Center,
                                    modifier = Modifier.width(24.dp)
                                ) {
                                    if (active) {
                                        Text(
                                            text = if (playerState.isPlaying) "♫" else "❚❚",
                                            color = if (isFocused) ypmBlue else TvAccentEmerald,
                                            fontSize = 14.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                    } else {
                                        Text(
                                            text = String.format("%02d", idx + 1),
                                            color = if (isFocused) Color(0xFF475569) else Color(0x8894A3B8),
                                            fontSize = 12.sp,
                                            fontFamily = FontFamily.Monospace,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }

                                // Album Cover Thumbnail (YesPlayMusic 42dp rounded square)
                                Box(
                                    contentAlignment = Alignment.Center,
                                    modifier = Modifier
                                        .size(42.dp)
                                        .clip(Shape10)
                                        .background(Color(0xFF1E293B))
                                ) {
                                    if (song.picUrl.isNotBlank()) {
                                        TvPosterImage(
                                            url = song.picUrl,
                                            title = song.title,
                                            modifier = Modifier.fillMaxSize(),
                                            showFallbackText = false
                                        )
                                    } else {
                                        Text(
                                            text = "♪",
                                            color = Color(0x88CBD5E1),
                                            fontSize = 16.sp
                                        )
                                    }
                                }

                                // Track Title & Artist · Album
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = song.title,
                                        color = if (isFocused) TvBgDeep else if (active) Color(0xFF93C5FD) else Color.White,
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Spacer(Modifier.height(2.dp))
                                    Text(
                                        text = buildString {
                                            append(song.artist)
                                            if (song.album.isNotBlank()) append(" · ${song.album}")
                                        },
                                        color = if (isFocused) Color(0xFF334155) else TvTextSecondary,
                                        fontSize = 11.5.sp,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }

                                // Source Badge Pill
                                Text(
                                    text = song.sourceLabel,
                                    color = if (isFocused) TvBgDeep else badgeColor,
                                    fontSize = 10.5.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    modifier = Modifier
                                        .clip(CircleShape)
                                        .background(
                                            if (isFocused) Color(0x18000000) else badgeColor.copy(alpha = 0.16f)
                                        )
                                        .padding(horizontal = 8.dp, vertical = 3.dp)
                                )

                                // Duration / Live badge
                                Text(
                                    text = if (song.isLiveStream) "LIVE" else formatTrackSec(song.durationSec),
                                    color = if (isFocused) Color(0xFF475569) else Color(0x9994A3B8),
                                    fontSize = 11.5.sp,
                                    fontFamily = FontFamily.Monospace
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
    onToggle: () -> Unit,
    modifier: Modifier = Modifier
) {
    TvFocusCard(
        onClick = onToggle,
        shape = Shape14,
        containerColor = Color(0x0EFFFFFF),
        focusedColor = Color(0xFF1F2B42),
        focusScale = 1.02f,
        modifier = modifier.fillMaxWidth()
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
    hideNativeSubtitles: Boolean = false,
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
                subtitleView?.visibility = if (hideNativeSubtitles) View.GONE else View.VISIBLE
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
            val desiredSubVis = if (hideNativeSubtitles) View.GONE else View.VISIBLE
            if (view.subtitleView?.visibility != desiredSubVis) {
                view.subtitleView?.visibility = desiredSubVis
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
