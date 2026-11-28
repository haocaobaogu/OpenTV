package com.opentv.app.ui

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.view.KeyEvent
import androidx.activity.compose.BackHandler
import androidx.annotation.OptIn
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.focusable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.key.onPreviewKeyEvent
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.compose.ui.zIndex
import androidx.media3.common.MediaItem
import androidx.media3.common.PlaybackException
import androidx.media3.common.Player
import androidx.media3.common.util.UnstableApi
import androidx.media3.exoplayer.DefaultLoadControl
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.AspectRatioFrameLayout
import androidx.media3.ui.PlayerView
import com.opentv.app.model.*
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.filterNotNull
import kotlin.math.cos
import kotlin.math.sin
import kotlin.random.Random

private val TvCanvas = Color(0xFF07090D)
private val TvGlassPanel = Color(0xEC0D1119)
private val TvCardSurface = Color(0xFF121722)
private val TvCardSurfaceFocused = Color(0xFF1B2436)
private val TvFocusBg = Color(0xFFFFFFFF)
private val TvFocusText = Color(0xFF07090D)
private val TvTextPrimary = Color(0xFFF3F6FA)
private val TvTextMuted = Color(0xFF94A3B8)
private val TvEmerald = Color(0xFF10B981)
private val TvAmber = Color(0xFFF59E0B)
private val TvBlue = Color(0xFF2563EB)

@OptIn(UnstableApi::class)
@Composable
fun OpenTvScreen(vm: OpenTvViewModel) {
    val state by vm.uiState.collectAsState()
    val context = LocalContext.current

    var showOsd by remember { mutableStateOf(true) }
    var buffering by remember { mutableStateOf(false) }
    var playbackPosMs by remember { mutableLongStateOf(0L) }
    var isPlayingMedia by remember { mutableStateOf(true) }
    var vodDockHasFocus by remember { mutableStateOf(false) }
    var focusVodDockTrigger by remember { mutableIntStateOf(0) }

    // Double-Back exit confirmation guard (prevents accidental exit on TV remotes)
    var lastBackPressMs by remember { mutableLongStateOf(0L) }
    var showExitConfirmToast by remember { mutableStateOf(false) }

    // Explicit TV D-Pad FocusRequesters for Dedicated Fullscreen Players
    val liveRootFocusRequester = remember { FocusRequester() }
    val channelDrawerFocusRequester = remember { FocusRequester() }
    val menuDrawerFocusRequester = remember { FocusRequester() }
    val vodDockFocusRequester = remember { FocusRequester() }

    val streamUrl = vm.currentStreamUrl()
    val isLiveFullscreen = state.activeTab == TvTab.LIVE && state.isLiveFullscreen
    val isDedicatedVodPlayer = state.activeTab == TvTab.VOD && state.activeVodItem != null
    val isMusicFullscreen = state.activeTab == TvTab.MUSIC && state.musicFullscreenStage

    // Apple TV Two-Layer Separation (ZERO top-bar / D-Pad conflict):
    // 1. All 5 Browse Tabs (including Live TV Channel Hub) -> Sticky Top Bar ALWAYS visible above content.
    //    Pressing Up from top row reaches Top Bar effortlessly.
    // 2. Dedicated Fullscreen Players (Live Fullscreen, VOD Fullscreen, Music Stage) -> Top Bar strictly hidden;
    //    Up/Down/Left/Right belong 100% to playback, and Back cleanly returns to Browse Hub.
    val showTopBar = !state.childLock.isLocked && !isLiveFullscreen && !isDedicatedVodPlayer && !isMusicFullscreen

    LaunchedEffect(showExitConfirmToast) {
        if (showExitConfirmToast) {
            delay(2500)
            showExitConfirmToast = false
        }
    }

    LaunchedEffect(streamUrl, state.osdNotice) {
        showOsd = true
        delay(3400)
        if (!state.showChannelOverlay && !state.showMenuOverlay && !state.showEpisodeDrawer && !vodDockHasFocus) {
            showOsd = false
        }
    }

    // Automatically move TV D-Pad focus cleanly inside Dedicated Fullscreen Live TV Player
    LaunchedEffect(
        isLiveFullscreen,
        state.showChannelOverlay,
        state.showMenuOverlay,
        state.showChildLockModal,
        state.showUpdateModal,
        state.showSubtitleModal,
        state.childLock.isLocked
    ) {
        val modalOpen = state.childLock.isLocked || state.showChildLockModal || state.showUpdateModal || state.showSubtitleModal
        if (modalOpen) return@LaunchedEffect
        if (isLiveFullscreen) {
            delay(70)
            when {
                state.showChannelOverlay -> runCatching { channelDrawerFocusRequester.requestFocus() }
                state.showMenuOverlay -> runCatching { menuDrawerFocusRequester.requestFocus() }
                else -> runCatching { liveRootFocusRequester.requestFocus() }
            }
        }
    }

    // Focus VOD player dock cleanly when summoned via OK / ArrowDown
    LaunchedEffect(focusVodDockTrigger) {
        if (focusVodDockTrigger > 0 && isDedicatedVodPlayer && !state.showEpisodeDrawer) {
            delay(60)
            runCatching { vodDockFocusRequester.requestFocus() }
        }
    }

    LaunchedEffect(isDedicatedVodPlayer) {
        if (!isDedicatedVodPlayer) {
            vodDockHasFocus = false
        }
    }

    // Memory-tuned Media3 ExoPlayer with default highest quality preference
    val exoPlayer = remember {
        val loadControl = DefaultLoadControl.Builder()
            .setBufferDurationsMs(4_000, 15_000, 1_200, 2_000)
            .build()
        ExoPlayer.Builder(context)
            .setLoadControl(loadControl)
            .build().apply {
                playWhenReady = true
            }
    }

    // Apply quality preference (default highest quality)
    LaunchedEffect(state.settings.defaultHighestQuality, state.settings.preferredQualityLabel) {
        val builder = exoPlayer.trackSelectionParameters.buildUpon()
        when (state.settings.preferredQualityLabel) {
            "1080P" -> builder.setMaxVideoSize(1920, 1080).setForceHighestSupportedBitrate(true)
            "720P" -> builder.setMaxVideoSize(1280, 720).setForceHighestSupportedBitrate(false)
            "自动" -> builder.clearVideoSizeConstraints().setForceHighestSupportedBitrate(false)
            else -> builder.clearVideoSizeConstraints().setForceHighestSupportedBitrate(state.settings.defaultHighestQuality)
        }
        exoPlayer.trackSelectionParameters = builder.build()
    }

    // Apply KTV vocal attenuation hint via gentle volume balance
    LaunchedEffect(state.ktvVocalReduced, state.activeTab) {
        exoPlayer.volume = if (state.activeTab == TvTab.MUSIC && state.ktvVocalReduced) 0.55f else 1.0f
    }

    // Track current playback position for live subtitle cues
    LaunchedEffect(exoPlayer) {
        while (true) {
            playbackPosMs = exoPlayer.currentPosition
            isPlayingMedia = exoPlayer.isPlaying
            delay(200)
        }
    }

    DisposableEffect(exoPlayer) {
        val listener = object : Player.Listener {
            override fun onPlaybackStateChanged(playbackState: Int) {
                buffering = playbackState == Player.STATE_BUFFERING
                if (playbackState == Player.STATE_ENDED) {
                    if (state.activeTab == TvTab.VOD) vm.onVodEnded()
                    else if (state.activeTab == TvTab.MUSIC) vm.playNextMusic()
                }
            }

            override fun onPlayerError(error: PlaybackException) {
                vm.onPlaybackError()
            }
        }
        exoPlayer.addListener(listener)
        onDispose {
            exoPlayer.removeListener(listener)
            exoPlayer.release()
        }
    }

    LaunchedEffect(streamUrl) {
        if (!streamUrl.isNullOrBlank()) {
            exoPlayer.setMediaItem(MediaItem.fromUri(streamUrl))
            exoPlayer.prepare()
            exoPlayer.playWhenReady = true
        } else {
            exoPlayer.pause()
        }
    }

    val resizeMode = when (state.settings.aspectMode) {
        1 -> AspectRatioFrameLayout.RESIZE_MODE_FILL
        2 -> AspectRatioFrameLayout.RESIZE_MODE_ZOOM
        else -> AspectRatioFrameLayout.RESIZE_MODE_FIT
    }

    val activeSubtitleLine = remember(
        playbackPosMs,
        state.activeSubtitleCues,
        state.subtitlesEnabled,
        state.subtitleOffsetMs
    ) {
        if (!state.subtitlesEnabled || state.activeSubtitleCues.isEmpty()) null
        else {
            val t = playbackPosMs + state.subtitleOffsetMs
            state.activeSubtitleCues.firstOrNull { t in it.startMs..it.endMs }?.text
        }
    }

    // Unified Apple TV / Android TV Back-Stack Unwinder + Double-Back Exit Guard
    fun handleBackAction() {
        if (state.childLock.isLocked) return
        when {
            state.showSubtitleModal -> vm.closeSubtitleModal()
            state.showChildLockModal -> vm.toggleChildLockModal(false)
            state.showUpdateModal -> vm.toggleUpdateModal(false)
            state.showEpisodeDrawer -> vm.toggleEpisodeDrawer(false)
            isDedicatedVodPlayer -> {
                if (vodDockHasFocus) {
                    vodDockHasFocus = false
                    showOsd = false
                } else {
                    vm.exitVodPlayer()
                }
            }
            isMusicFullscreen -> vm.setMusicFullscreenStage(false)
            isLiveFullscreen && state.showMenuOverlay -> vm.toggleMenuOverlay(false)
            isLiveFullscreen && state.showChannelOverlay -> vm.toggleChannelOverlay(false)
            isLiveFullscreen -> {
                showExitConfirmToast = false
                lastBackPressMs = 0L
                vm.exitLiveFullscreen()
            }
            else -> {
                val now = System.currentTimeMillis()
                if (now - lastBackPressMs <= 2500L) {
                    showExitConfirmToast = false
                    (context as? Activity)?.finish()
                } else {
                    lastBackPressMs = now
                    showExitConfirmToast = true
                }
            }
        }
    }

    // Intercept hardware remote Back cleanly in ONE place (zero double-triggering)
    BackHandler(enabled = true) {
        handleBackAction()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(TvCanvas)
            .onPreviewKeyEvent { evt ->
                if (state.childLock.isLocked) return@onPreviewKeyEvent false
                val code = evt.nativeKeyEvent.keyCode
                val action = evt.nativeKeyEvent.action
                if (action != KeyEvent.ACTION_DOWN) return@onPreviewKeyEvent false

                // Support Bluetooth keyboard Escape via the same unified back stack
                if (code == KeyEvent.KEYCODE_ESCAPE) {
                    handleBackAction()
                    return@onPreviewKeyEvent true
                }

                val anyModalOpen = state.showSubtitleModal || state.showChildLockModal || state.showUpdateModal
                if (anyModalOpen) return@onPreviewKeyEvent false

                // Pure Dedicated Fullscreen Live TV Player (100% isolated from Browse Hub & Top Bar)
                val pureLive = isLiveFullscreen && !state.showChannelOverlay && !state.showMenuOverlay
                val pureVodPlay = isDedicatedVodPlayer && !state.showEpisodeDrawer && !vodDockHasFocus

                when (code) {
                    KeyEvent.KEYCODE_DPAD_CENTER, KeyEvent.KEYCODE_ENTER -> when {
                        pureLive -> {
                            vm.toggleChannelOverlay(true)
                            true
                        }
                        pureVodPlay -> {
                            showOsd = true
                            focusVodDockTrigger += 1
                            true
                        }
                        else -> false
                    }
                    KeyEvent.KEYCODE_DPAD_UP -> when {
                        pureLive -> { vm.stepChannel(-1); true }
                        else -> false
                    }
                    KeyEvent.KEYCODE_DPAD_DOWN -> when {
                        pureLive -> { vm.stepChannel(1); true }
                        pureVodPlay -> {
                            showOsd = true
                            focusVodDockTrigger += 1
                            true
                        }
                        else -> false
                    }
                    KeyEvent.KEYCODE_DPAD_LEFT -> when {
                        pureLive -> { vm.stepRoute(-1); true }
                        pureVodPlay -> {
                            exoPlayer.seekTo((exoPlayer.currentPosition - 10_000L).coerceAtLeast(0L))
                            showOsd = true
                            true
                        }
                        else -> false
                    }
                    KeyEvent.KEYCODE_DPAD_RIGHT -> when {
                        pureLive -> { vm.stepRoute(1); true }
                        pureVodPlay -> {
                            exoPlayer.seekTo(exoPlayer.currentPosition + 10_000L)
                            showOsd = true
                            true
                        }
                        else -> false
                    }
                    KeyEvent.KEYCODE_MEDIA_PLAY_PAUSE, KeyEvent.KEYCODE_SPACE -> if (isDedicatedVodPlayer || isMusicFullscreen) {
                        if (exoPlayer.isPlaying) exoPlayer.pause() else exoPlayer.play()
                        showOsd = true
                        true
                    } else false
                    KeyEvent.KEYCODE_MENU -> when {
                        isLiveFullscreen -> { vm.toggleMenuOverlay(); true }
                        isDedicatedVodPlayer -> { vm.toggleEpisodeDrawer(); true }
                        else -> false
                    }
                    else -> false
                }
            }
    ) {
        // 1. Background / Fullscreen Media3 Hardware Video Surface (Dedicated Fullscreen Players ONLY)
        val showVideoSurface = isLiveFullscreen || isDedicatedVodPlayer || isMusicFullscreen
        if (showVideoSurface) {
            val videoSurfaceModifier = if (isLiveFullscreen && !state.showChannelOverlay && !state.showMenuOverlay) {
                Modifier
                    .fillMaxSize()
                    .focusRequester(liveRootFocusRequester)
                    .focusable()
            } else {
                Modifier.fillMaxSize()
            }
            AndroidView(
                factory = { ctx ->
                    PlayerView(ctx).apply {
                        useController = false
                        setShowBuffering(PlayerView.SHOW_BUFFERING_NEVER)
                        player = exoPlayer
                    }
                },
                update = { view ->
                    view.resizeMode = resizeMode
                },
                modifier = videoSurfaceModifier
                    .clickable {
                        when {
                            isLiveFullscreen && state.showMenuOverlay -> vm.toggleMenuOverlay(false)
                            isLiveFullscreen -> vm.toggleChannelOverlay()
                            isDedicatedVodPlayer -> vm.toggleEpisodeDrawer()
                            isMusicFullscreen -> showOsd = !showOsd
                        }
                    }
            )
        }

        // 2. Buffering Pill
        AnimatedVisibility(
            visible = showVideoSurface && buffering,
            enter = fadeIn(),
            exit = fadeOut(),
            modifier = Modifier.align(Alignment.Center)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .clip(RoundedCornerShape(14.dp))
                    .background(Color(0xD80A0D14))
                    .border(1.dp, Color.White.copy(alpha = 0.14f), RoundedCornerShape(14.dp))
                    .padding(horizontal = 18.dp, vertical = 12.dp)
            ) {
                CircularProgressIndicator(
                    color = Color.White,
                    strokeWidth = 2.5.dp,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(Modifier.width(12.dp))
                Text("正在极速缓冲高清画面...", color = TvTextPrimary, fontSize = 14.sp)
            }
        }

        // 3. Live Subtitle Overlay (VOD Player)
        if (isDedicatedVodPlayer && !activeSubtitleLine.isNullOrBlank()) {
            val subSize = when (state.settings.subtitleFontScale) {
                0 -> 18.sp
                2 -> 28.sp
                else -> 22.sp
            }
            Box(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = if (showOsd) 118.dp else 44.dp, start = 40.dp, end = 40.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(Color(0xB8000000))
                    .padding(horizontal = 18.dp, vertical = 8.dp)
            ) {
                Text(
                    text = activeSubtitleLine,
                    color = Color.White,
                    fontSize = subSize,
                    fontWeight = FontWeight.Medium,
                    textAlign = TextAlign.Center
                )
            }
        }

        // 4. Screen Content Switcher
        when {
            state.activeTab == TvTab.LIVE && !isLiveFullscreen -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(top = 56.dp)
                ) {
                    LiveCatalogScreen(state = state, vm = vm)
                }
            }

            isLiveFullscreen -> {
                // Auto-fading Top-Left Back-to-Hub HUD inside Dedicated Fullscreen Live TV
                AnimatedVisibility(
                    visible = showOsd && !state.showChannelOverlay && !state.showMenuOverlay,
                    enter = fadeIn(tween(180)) + slideInVertically(tween(200)) { -it / 2 },
                    exit = fadeOut(tween(160)) + slideOutVertically(tween(180)) { -it / 2 },
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(start = 28.dp, top = 22.dp)
                        .zIndex(20f)
                ) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        TvActionButton(
                            label = "← 返回频道大厅",
                            onClick = { vm.exitLiveFullscreen() }
                        )
                        TvActionButton(
                            label = "频道列表",
                            onClick = { vm.toggleChannelOverlay(true) }
                        )
                    }
                }

                // Bottom Live TV OSD
                AnimatedVisibility(
                    visible = showOsd && !state.showChannelOverlay && !state.showMenuOverlay,
                    enter = fadeIn() + slideInVertically { it / 2 },
                    exit = fadeOut() + slideOutVertically { it / 2 },
                    modifier = Modifier.align(Alignment.BottomCenter)
                ) {
                    LiveBottomOsd(state = state)
                }

                // Full-Height Left 2-Column Channel Drawer (Top Bar strictly hidden -> zero conflict!)
                AnimatedVisibility(
                    visible = state.showChannelOverlay,
                    enter = fadeIn(tween(200)) + slideInHorizontally(tween(240)) { -it / 2 },
                    exit = fadeOut(tween(180)) + slideOutHorizontally(tween(200)) { -it / 2 },
                    modifier = Modifier
                        .align(Alignment.CenterStart)
                        .zIndex(25f)
                ) {
                    LiveChannelDrawer(
                        state = state,
                        vm = vm,
                        initialFocusRequester = channelDrawerFocusRequester
                    )
                }

                // Full-Height Right Live Menu Drawer (Top Bar strictly hidden -> zero conflict!)
                AnimatedVisibility(
                    visible = state.showMenuOverlay,
                    enter = fadeIn(tween(200)) + slideInHorizontally(tween(240)) { it / 2 },
                    exit = fadeOut(tween(180)) + slideOutHorizontally(tween(200)) { it / 2 },
                    modifier = Modifier
                        .align(Alignment.CenterEnd)
                        .zIndex(25f)
                ) {
                    LiveMenuDrawer(
                        state = state,
                        vm = vm,
                        initialFocusRequester = menuDrawerFocusRequester
                    )
                }
            }

            state.activeTab == TvTab.VOD && state.activeVodItem == null -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(top = 56.dp)
                ) {
                    VodCatalogScreen(state = state, vm = vm)
                }
            }

            isDedicatedVodPlayer -> {
                VodFullscreenPlayerHud(
                    state = state,
                    showOsd = showOsd,
                    isPlaying = isPlayingMedia,
                    dockFocusRequester = vodDockFocusRequester,
                    onDockFocusChanged = { hasFocus ->
                        vodDockHasFocus = hasFocus
                        if (hasFocus) showOsd = true
                    },
                    onTogglePlay = {
                        if (exoPlayer.isPlaying) exoPlayer.pause() else exoPlayer.play()
                    },
                    vm = vm
                )
            }

            state.activeTab == TvTab.MUSIC && !state.musicFullscreenStage -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(top = 56.dp)
                ) {
                    MusicKtvScreen(state = state, vm = vm)
                }
            }

            isMusicFullscreen -> {
                MusicStageOverlay(
                    state = state,
                    isPlaying = isPlayingMedia,
                    onTogglePlay = {
                        if (exoPlayer.isPlaying) exoPlayer.pause() else exoPlayer.play()
                    },
                    vm = vm
                )
            }

            state.activeTab == TvTab.SOURCES -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(top = 56.dp)
                ) {
                    SourcesScreen(state = state, vm = vm)
                }
            }

            state.activeTab == TvTab.SETTINGS -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(top = 56.dp)
                ) {
                    SettingsScreen(state = state, vm = vm)
                }
            }
        }

        // 5. Apple TV Glass Top Navigation Bar (56dp height, permanent on all 5 Browse Tabs)
        AnimatedVisibility(
            visible = showTopBar,
            enter = fadeIn(tween(180)) + slideInVertically(tween(220)) { -it },
            exit = fadeOut(tween(160)) + slideOutVertically(tween(200)) { -it },
            modifier = Modifier
                .align(Alignment.TopCenter)
                .zIndex(40f)
        ) {
            AppleTvTopBar(
                state = state,
                vm = vm
            )
        }

        // 6. Double-Back Exit Confirmation Pill (prevents accidental exits on TV remotes)
        AnimatedVisibility(
            visible = showExitConfirmToast,
            enter = fadeIn(tween(160)) + slideInVertically(tween(180)) { it / 2 },
            exit = fadeOut(tween(160)) + slideOutVertically(tween(160)) { it / 2 },
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 34.dp)
                .zIndex(85f)
        ) {
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(14.dp))
                    .background(Color(0xE80A0D14))
                    .border(1.dp, Color.White.copy(alpha = 0.22f), RoundedCornerShape(14.dp))
                    .padding(horizontal = 22.dp, vertical = 11.dp)
            ) {
                Text(
                    text = "再按一次返回键退出 OpenTV",
                    color = Color.White,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }

        // 7. Modals: Subtitle Search, Child Lock Config, Auto Update
        if (state.showSubtitleModal) {
            SubtitleSearchDialog(state = state, vm = vm, modifier = Modifier.zIndex(70f))
        }
        if (state.showChildLockModal) {
            ChildLockConfigDialog(state = state, vm = vm, modifier = Modifier.zIndex(70f))
        }
        if (state.showUpdateModal) {
            UpdateDialog(
                state = state,
                onDownload = { url ->
                    runCatching {
                        context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
                    }
                },
                vm = vm,
                modifier = Modifier.zIndex(70f)
            )
        }

        // 8. Cute Animated Kids Child Lock Fullscreen Overlay
        if (state.childLock.isLocked) {
            CuteChildLockOverlay(
                lockState = state.childLock,
                onUnlock = { extend15 -> vm.unlockChildLock(extend15) },
                modifier = Modifier.zIndex(90f)
            )
        }
    }
}

@Composable
private fun AppleTvTopBar(
    state: OpenTvUiState,
    vm: OpenTvViewModel
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp)
            .background(Color(0xEB07090D))
            .border(0.5.dp, Color.White.copy(alpha = 0.10f))
            .padding(horizontal = 24.dp)
    ) {
        Text(
            text = "OpenTV",
            color = Color.White,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )

        // Instant-switch tab rail (Apple tvOS HIG: focus switches immediately with clean pill, zero confirm box)
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            modifier = Modifier
                .clip(RoundedCornerShape(14.dp))
                .background(Color.White.copy(alpha = 0.06f))
                .padding(4.dp)
        ) {
            TvTab.entries.forEach { tab ->
                val isCurrent = state.activeTab == tab
                TvInstantTab(
                    label = tab.label,
                    active = isCurrent,
                    onActivate = { vm.switchTab(tab) }
                )
            }
        }

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            val timerLabel = state.childLock.remainingSeconds?.let { sec ->
                val m = sec / 60
                val s = sec % 60
                "童锁 %02d:%02d".format(m, s)
            } ?: "童锁"
            TvActionButton(
                label = timerLabel,
                accentColor = if (state.childLock.remainingSeconds != null || state.childLock.bedtimeEnabled) TvEmerald else null,
                onClick = { vm.toggleChildLockModal(true) }
            )
            TvActionButton(
                label = if (state.updateInfo.hasUpdate) "新版 v${state.updateInfo.latestVersion}" else "更新",
                accentColor = if (state.updateInfo.hasUpdate) TvBlue else null,
                onClick = { vm.toggleUpdateModal(true) }
            )
            TvActionButton(
                label = if (state.isSyncingLive) "同步中" else "刷新",
                onClick = { vm.syncLive() }
            )
        }
    }
}

@Composable
private fun TvInstantTab(
    label: String,
    active: Boolean,
    modifier: Modifier = Modifier,
    onClickWhenActive: (() -> Unit)? = null,
    onActivate: () -> Unit
) {
    var focused by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(
        targetValue = if (focused) 1.05f else 1f,
        animationSpec = spring(stiffness = 440f, dampingRatio = 0.76f),
        label = "tabScale"
    )
    val bg by animateColorAsState(
        targetValue = if (active || focused) TvFocusBg else Color.Transparent,
        animationSpec = tween(160),
        label = "tabBg"
    )
    val fg by animateColorAsState(
        targetValue = if (active || focused) TvFocusText else Color(0xFFCBD5E1),
        animationSpec = tween(160),
        label = "tabFg"
    )
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .graphicsLayer { scaleX = scale; scaleY = scale }
            .clip(RoundedCornerShape(10.dp))
            .background(bg)
            .onFocusChanged {
                focused = it.isFocused
                if (it.isFocused && !active) onActivate()
            }
            .focusable()
            .clickable {
                if (active && onClickWhenActive != null) onClickWhenActive()
                else onActivate()
            }
            .padding(horizontal = 14.dp, vertical = 7.dp)
    ) {
        Text(
            text = label,
            color = fg,
            fontSize = 13.sp,
            fontWeight = if (active || focused) FontWeight.SemiBold else FontWeight.Medium,
            maxLines = 1
        )
    }
}

@Composable
private fun TvActionButton(
    label: String,
    accentColor: Color? = null,
    selected: Boolean = false,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    var focused by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(
        targetValue = if (focused) 1.04f else 1f,
        animationSpec = spring(stiffness = 420f, dampingRatio = 0.72f),
        label = "btnScale"
    )
    val bg = when {
        focused -> TvFocusBg
        selected -> accentColor ?: Color.White
        accentColor != null -> accentColor.copy(alpha = 0.22f)
        else -> Color.White.copy(alpha = 0.08f)
    }
    val fg = when {
        focused -> TvFocusText
        selected -> if (accentColor == null) TvFocusText else Color.White
        else -> TvTextPrimary
    }
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .graphicsLayer { scaleX = scale; scaleY = scale }
            .clip(RoundedCornerShape(10.dp))
            .background(bg)
            .border(
                width = if (focused) 2.dp else 1.dp,
                color = if (focused) Color.White else Color.White.copy(alpha = 0.12f),
                shape = RoundedCornerShape(10.dp)
            )
            .onFocusChanged { focused = it.isFocused }
            .focusable()
            .clickable { onClick() }
            .padding(horizontal = 12.dp, vertical = 7.dp)
    ) {
        Text(
            text = label,
            color = fg,
            fontSize = 12.sp,
            fontWeight = if (focused || selected) FontWeight.SemiBold else FontWeight.Medium,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
private fun TvEmeraldSwitch(
    checked: Boolean,
    statusLabel: String,
    onToggle: () -> Unit
) {
    var focused by remember { mutableStateOf(false) }
    val trackColor by animateColorAsState(
        targetValue = if (checked) TvEmerald else Color.White.copy(alpha = 0.22f),
        animationSpec = tween(180),
        label = "swTrack"
    )
    val thumbOffset by animateFloatAsState(
        targetValue = if (checked) 20f else 0f,
        animationSpec = spring(stiffness = 450f, dampingRatio = 0.75f),
        label = "swThumb"
    )
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .background(if (focused) Color.White.copy(alpha = 0.12f) else Color.Transparent)
            .border(
                width = if (focused) 2.dp else 0.dp,
                color = if (focused) Color.White else Color.Transparent,
                shape = RoundedCornerShape(12.dp)
            )
            .onFocusChanged { focused = it.isFocused }
            .focusable()
            .clickable { onToggle() }
            .padding(horizontal = 10.dp, vertical = 6.dp)
    ) {
        Text(
            text = statusLabel,
            color = if (checked) TvEmerald else TvTextMuted,
            fontSize = 12.sp,
            fontWeight = FontWeight.Medium
        )
        Box(
            modifier = Modifier
                .width(46.dp)
                .height(26.dp)
                .clip(RoundedCornerShape(13.dp))
                .background(trackColor)
                .padding(3.dp)
        ) {
            Box(
                modifier = Modifier
                    .offset(x = thumbOffset.dp)
                    .size(20.dp)
                    .clip(CircleShape)
                    .background(Color.White)
            )
        }
    }
}

@Composable
private fun LiveCatalogScreen(state: OpenTvUiState, vm: OpenTvViewModel) {
    val visible = vm.visibleChannels()
    val heroCh = state.activeChannel ?: visible.firstOrNull() ?: state.channels.firstOrNull()
    val heroIsFav = heroCh != null && state.favoriteChannelNames.contains(heroCh.name)

    Column(
        verticalArrangement = Arrangement.spacedBy(14.dp),
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 28.dp, vertical = 16.dp)
    ) {
        // Hero Quick-Watch Banner (1-click entry into Dedicated Fullscreen Live TV Player)
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(18.dp))
                .background(
                    Brush.horizontalGradient(
                        listOf(Color(0xFF141D2F), Color(0xFF0E1420), Color(0xFF111827))
                    )
                )
                .border(1.dp, Color.White.copy(alpha = 0.12f), RoundedCornerShape(18.dp))
                .padding(horizontal = 24.dp, vertical = 18.dp)
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(6.dp),
                modifier = Modifier.weight(1f)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(8.dp)
                            .clip(CircleShape)
                            .background(TvEmerald)
                    )
                    Text(
                        text = if (state.isSyncingLive) "正在同步全国高清电视源..." else "实时高清直播 · 共 ${state.channels.size} 个频道",
                        color = TvEmerald,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
                Text(
                    text = heroCh?.name ?: "OpenTV 电视直播",
                    color = Color.White,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = heroCh?.let {
                        "${it.category} · ${it.routes.size} 条线路可选 · 进入全屏后专享 ↑↓ 换台 / ←→ 换源 / 返回键回大厅"
                    } ?: "按 ↑ 可随时选择顶部栏目，点击任意频道进入独立全屏直播",
                    color = TvTextMuted,
                    fontSize = 12.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Spacer(Modifier.width(18.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                TvActionButton(
                    label = if (heroCh != null) "▶ 进入全屏直播" else "刷新频道",
                    selected = true,
                    onClick = {
                        if (heroCh != null) vm.enterLiveFullscreen(heroCh, state.activeRouteIndex)
                        else vm.syncLive()
                    }
                )
                if (heroCh != null) {
                    TvActionButton(
                        label = if (heroIsFav) "★ 已收藏" else "☆ 收藏",
                        accentColor = if (heroIsFav) TvAmber else null,
                        selected = heroIsFav,
                        onClick = { vm.toggleChannelFavorite(heroCh.name) }
                    )
                }
                TvActionButton(
                    label = if (state.isSyncingLive) "同步中..." else "刷新源",
                    onClick = { vm.syncLive() }
                )
            }
        }

        // Instant-Switch Category Pill Rail
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            items(state.categories) { cat ->
                val label = if (cat == "我的收藏") "★ 我的收藏 (${state.favoriteChannelNames.size})" else cat
                TvInstantTab(
                    label = label,
                    active = state.selectedCategory == cat,
                    onActivate = { vm.selectCategory(cat) }
                )
            }
        }

        // 10-Foot Channel Grid (Clicking any card launches Dedicated Fullscreen Live TV Player)
        if (state.isSyncingLive && state.channels.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    CircularProgressIndicator(color = Color.White, strokeWidth = 2.dp, modifier = Modifier.size(20.dp))
                    Text("正在拉取央视 / 卫视 / 高清直播源...", color = TvTextMuted, fontSize = 14.sp)
                }
            }
        } else if (visible.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(
                    text = if (state.selectedCategory == "我的收藏") "还没有收藏的频道，可点击卡片星标一键收藏" else "当前分类暂无频道，请切换分类或刷新源",
                    color = TvTextMuted,
                    fontSize = 14.sp
                )
            }
        } else {
            LazyVerticalGrid(
                columns = GridCells.Adaptive(210.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(visible.indices.toList(), key = { idx -> visible[idx].id }) { idx ->
                    val ch = visible[idx]
                    val isCurrent = ch.id == state.activeChannel?.id
                    val isFav = state.favoriteChannelNames.contains(ch.name)
                    var focused by remember { mutableStateOf(false) }
                    val scale by animateFloatAsState(
                        targetValue = if (focused) 1.04f else 1f,
                        animationSpec = spring(stiffness = 380f, dampingRatio = 0.72f),
                        label = "liveCardScale"
                    )
                    Column(
                        verticalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier
                            .height(92.dp)
                            .graphicsLayer { scaleX = scale; scaleY = scale }
                            .clip(RoundedCornerShape(14.dp))
                            .background(
                                when {
                                    focused -> TvFocusBg
                                    isCurrent -> Color(0xFF1A2640)
                                    else -> TvCardSurface
                                }
                            )
                            .border(
                                width = if (focused) 2.dp else 1.dp,
                                color = when {
                                    focused -> Color.White
                                    isCurrent -> TvBlue.copy(alpha = 0.75f)
                                    else -> Color.White.copy(alpha = 0.08f)
                                },
                                shape = RoundedCornerShape(14.dp)
                            )
                            .onFocusChanged { focused = it.isFocused }
                            .focusable()
                            .clickable { vm.enterLiveFullscreen(ch, 0) }
                            .padding(horizontal = 14.dp, vertical = 12.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = "%03d · %s".format(idx + 1, ch.category),
                                color = if (focused) TvFocusText.copy(alpha = 0.65f) else TvTextMuted,
                                fontSize = 11.sp,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.weight(1f)
                            )
                            Text(
                                text = if (isFav) "★" else "☆",
                                color = if (isFav) TvAmber else if (focused) TvFocusText.copy(alpha = 0.55f) else TvTextMuted,
                                fontSize = 14.sp,
                                modifier = Modifier.clickable { vm.toggleChannelFavorite(ch.name) }
                            )
                        }
                        Text(
                            text = ch.name,
                            color = if (focused) TvFocusText else TvTextPrimary,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.SemiBold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = "${ch.routes.size} 条线路${if (isCurrent) " · 上次观看" else ""}",
                            color = if (focused) TvFocusText.copy(alpha = 0.7f) else if (isCurrent) TvEmerald else TvTextMuted,
                            fontSize = 11.sp,
                            maxLines = 1
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun LiveBottomOsd(state: OpenTvUiState) {
    val ch = state.activeChannel
    val route = ch?.routes?.getOrNull(state.activeRouteIndex)
    val isFav = ch != null && state.favoriteChannelNames.contains(ch.name)
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                Brush.verticalGradient(
                    listOf(Color.Transparent, Color(0xE005070B))
                )
            )
            .padding(horizontal = 36.dp, vertical = 22.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Bottom
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = ch?.let { "${it.name}${if (isFav) "  ★" else ""}" } ?: "OpenTV 电视直播",
                    color = Color.White,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = state.osdNotice ?: route?.let {
                        "${ch.category} · 线路 ${state.activeRouteIndex + 1}/${ch.routes.size} · ${it.sourceName} · ${state.settings.preferredQualityLabel}"
                    } ?: "按确定键打开频道列表",
                    color = TvTextMuted,
                    fontSize = 13.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Text(
                text = "↑↓ 换台 · ←→ 换源 · OK 频道列表 · 菜单键控台 · 返回键回大厅",
                color = TvTextMuted,
                fontSize = 12.sp
            )
        }
    }
}

@Composable
private fun LiveChannelDrawer(
    state: OpenTvUiState,
    vm: OpenTvViewModel,
    initialFocusRequester: FocusRequester
) {
    val visible = vm.visibleChannels()
    val activeCh = state.activeChannel
    val activeIsFav = activeCh != null && state.favoriteChannelNames.contains(activeCh.name)
    val activeVisibleIndex = remember(visible, activeCh?.id) {
        visible.indexOfFirst { it.id == activeCh?.id }.coerceAtLeast(0)
    }

    Column(
        modifier = Modifier
            .width(480.dp)
            .fillMaxHeight()
            .background(TvGlassPanel)
            .border(0.5.dp, Color.White.copy(alpha = 0.12f))
    ) {
        // Dedicated Top Action Bar inside Full-Height Drawer: Switch Tabs + One-Click Favorite
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 12.dp)
        ) {
            TvActionButton(
                label = "← 返回频道大厅（切栏目）",
                accentColor = TvBlue,
                modifier = if (visible.isEmpty()) Modifier.weight(1f).focusRequester(initialFocusRequester) else Modifier.weight(1f),
                onClick = { vm.exitLiveFullscreen() }
            )
            if (activeCh != null) {
                TvActionButton(
                    label = if (activeIsFav) "★ 已收藏" else "☆ 收藏当前",
                    accentColor = if (activeIsFav) TvAmber else null,
                    selected = activeIsFav,
                    onClick = { vm.toggleChannelFavorite(activeCh.name) }
                )
            }
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(1.dp)
                .background(Color.White.copy(alpha = 0.08f))
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {
            // Column 1: Categories
            Column(
                modifier = Modifier
                    .width(146.dp)
                    .fillMaxHeight()
                    .padding(horizontal = 10.dp, vertical = 12.dp)
            ) {
                Text("频道分类", color = TvTextMuted, fontSize = 12.sp, modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp))
                LazyColumn(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    items(state.categories) { cat ->
                        val selected = cat == state.selectedCategory
                        var focused by remember { mutableStateOf(false) }
                        val label = if (cat == "我的收藏") "★ 我的收藏 (${state.favoriteChannelNames.size})" else cat
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(10.dp))
                                .background(
                                    when {
                                        focused -> TvFocusBg
                                        selected -> Color.White.copy(alpha = 0.14f)
                                        else -> Color.Transparent
                                    }
                                )
                                .onFocusChanged {
                                    focused = it.isFocused
                                    if (it.isFocused && !selected) vm.selectCategory(cat)
                                }
                                .focusable()
                                .clickable { vm.selectCategory(cat) }
                                .padding(horizontal = 12.dp, vertical = 10.dp)
                        ) {
                            Text(
                                text = label,
                                color = if (focused) TvFocusText else TvTextPrimary,
                                fontSize = 13.sp,
                                fontWeight = if (focused || selected) FontWeight.SemiBold else FontWeight.Normal,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }

            Box(
                modifier = Modifier
                    .width(1.dp)
                    .fillMaxHeight()
                    .background(Color.White.copy(alpha = 0.08f))
            )

            // Column 2: Channels
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .padding(horizontal = 12.dp, vertical = 12.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 8.dp, vertical = 6.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(state.selectedCategory, color = TvTextMuted, fontSize = 12.sp)
                    Text("${visible.size} 台", color = TvTextMuted, fontSize = 12.sp)
                }
                if (visible.isEmpty()) {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text(
                            text = if (state.selectedCategory == "我的收藏") "还没有收藏的频道\n点击上方「收藏当前」或菜单键一键收藏" else "暂无频道",
                            color = TvTextMuted,
                            fontSize = 13.sp,
                            textAlign = TextAlign.Center
                        )
                    }
                } else {
                    LazyColumn(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        itemsIndexed(visible) { idx, ch ->
                            val isPlaying = ch.id == state.activeChannel?.id
                            val isFav = state.favoriteChannelNames.contains(ch.name)
                            var focused by remember { mutableStateOf(false) }
                            val rowModifier = if (idx == activeVisibleIndex) {
                                Modifier.focusRequester(initialFocusRequester)
                            } else {
                                Modifier
                            }
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween,
                                modifier = rowModifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(
                                        when {
                                            focused -> TvFocusBg
                                            isPlaying -> TvBlue.copy(alpha = 0.32f)
                                            else -> Color.Transparent
                                        }
                                    )
                                    .onFocusChanged { focused = it.isFocused }
                                    .focusable()
                                    .clickable { vm.selectChannel(ch, 0) }
                                    .padding(horizontal = 12.dp, vertical = 10.dp)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Text(
                                        text = "%03d".format(idx + 1),
                                        color = if (focused) TvFocusText.copy(alpha = 0.65f) else TvTextMuted,
                                        fontSize = 12.sp
                                    )
                                    Text(
                                        text = ch.name,
                                        color = if (focused) TvFocusText else TvTextPrimary,
                                        fontSize = 14.sp,
                                        fontWeight = if (focused || isPlaying) FontWeight.SemiBold else FontWeight.Normal,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                                Text(
                                    text = "${ch.routes.size} 源  ${if (isFav) "★" else "☆"}",
                                    color = if (isFav) TvAmber else if (focused) TvFocusText.copy(alpha = 0.6f) else TvTextMuted,
                                    fontSize = 12.sp,
                                    modifier = Modifier.clickable { vm.toggleChannelFavorite(ch.name) }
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
private fun LiveMenuDrawer(
    state: OpenTvUiState,
    vm: OpenTvViewModel,
    initialFocusRequester: FocusRequester
) {
    val ch = state.activeChannel
    Column(
        verticalArrangement = Arrangement.spacedBy(14.dp),
        modifier = Modifier
            .width(320.dp)
            .fillMaxHeight()
            .background(TvGlassPanel)
            .border(0.5.dp, Color.White.copy(alpha = 0.12f))
            .padding(18.dp)
    ) {
        Text("直播控制面板", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)

        TvActionButton(
            label = "← 退出全屏返回频道大厅",
            accentColor = TvBlue,
            modifier = Modifier
                .fillMaxWidth()
                .focusRequester(initialFocusRequester),
            onClick = { vm.exitLiveFullscreen() }
        )

        if (ch != null) {
            val isFav = state.favoriteChannelNames.contains(ch.name)
            TvActionButton(
                label = if (isFav) "★ 已收藏「${ch.name}」· 取消" else "☆ 收藏当前频道「${ch.name}」",
                accentColor = if (isFav) TvAmber else TvEmerald,
                selected = isFav,
                modifier = Modifier.fillMaxWidth(),
                onClick = { vm.toggleChannelFavorite(ch.name) }
            )

            Text("画质偏好", color = TvTextMuted, fontSize = 12.sp)
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                listOf("最高画质", "1080P", "720P", "自动").forEach { q ->
                    TvActionButton(
                        label = q,
                        selected = state.settings.preferredQualityLabel == q,
                        onClick = {
                            vm.updateSettings(
                                { it.copy(preferredQualityLabel = q, defaultHighestQuality = q == "最高画质") },
                                "画质已切换为：$q"
                            )
                        }
                    )
                }
            }

            Text("当前频道线路 (${ch.routes.size})", color = TvTextMuted, fontSize = 12.sp)
            LazyColumn(verticalArrangement = Arrangement.spacedBy(6.dp), modifier = Modifier.weight(1f)) {
                itemsIndexed(ch.routes) { idx, route ->
                    TvActionButton(
                        label = "${route.label} · ${route.sourceName}",
                        selected = idx == state.activeRouteIndex,
                        accentColor = TvBlue,
                        modifier = Modifier.fillMaxWidth(),
                        onClick = { vm.selectChannel(ch, idx); vm.toggleMenuOverlay(false) }
                    )
                }
            }
        }
    }
}

@Composable
private fun VodCatalogScreen(state: OpenTvUiState, vm: OpenTvViewModel) {
    var inputKw by remember { mutableStateOf(state.vodKeyword) }
    val gridState = rememberLazyGridState()
    val shownItems = if (state.vodFilterFavoritesOnly) state.favoriteVodItems else state.vodItems

    LaunchedEffect(gridState, state.vodItems.size, state.vodFilterFavoritesOnly) {
        snapshotFlow { gridState.layoutInfo.visibleItemsInfo.lastOrNull()?.index }
            .filterNotNull()
            .distinctUntilChanged()
            .collect { last ->
                if (!state.vodFilterFavoritesOnly && state.vodItems.isNotEmpty() && last >= state.vodItems.size - 6) {
                    vm.loadMoreVodIfNeeded()
                }
            }
    }

    Column(
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 28.dp, vertical = 16.dp)
    ) {
        // Search Bar + Site Tabs
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            OutlinedTextField(
                value = inputKw,
                onValueChange = { inputKw = it },
                singleLine = true,
                placeholder = { Text("输入片名全网聚合搜片...", color = TvTextMuted, fontSize = 13.sp) },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    focusedBorderColor = Color.White,
                    unfocusedBorderColor = Color.White.copy(alpha = 0.16f),
                    focusedContainerColor = TvCardSurface,
                    unfocusedContainerColor = TvCardSurface
                ),
                modifier = Modifier.width(340.dp)
            )
            TvActionButton(
                label = "搜片",
                selected = true,
                onClick = { vm.searchVod(inputKw) }
            )
            LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp), modifier = Modifier.weight(1f)) {
                item {
                    TvInstantTab(
                        label = "★ 我的收藏 (${state.favoriteVodItems.size})",
                        active = state.vodFilterFavoritesOnly,
                        onActivate = { vm.setVodFavoritesFilter(true) }
                    )
                }
                items(state.vodSites.filter { it.enabled }) { site ->
                    TvInstantTab(
                        label = site.name,
                        active = !state.vodFilterFavoritesOnly && state.vodKeyword.isBlank() && state.activeVodSiteId == site.id,
                        onActivate = { vm.loadVodSite(site.id) }
                    )
                }
            }
        }

        if (state.isLoadingVod) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    CircularProgressIndicator(color = Color.White, strokeWidth = 2.dp, modifier = Modifier.size(20.dp))
                    Text("正在极速聚合影片资源...", color = TvTextMuted, fontSize = 14.sp)
                }
            }
        } else if (shownItems.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(
                    text = if (state.vodFilterFavoritesOnly) "还没有收藏的影片，可在播放控制栏中点击「收藏」按钮" else "暂无影片，请切换线路或搜索",
                    color = TvTextMuted,
                    fontSize = 14.sp
                )
            }
        } else {
            LazyVerticalGrid(
                state = gridState,
                columns = GridCells.Adaptive(180.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
                horizontalArrangement = Arrangement.spacedBy(14.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(shownItems, key = { "${it.siteName}_${it.vodId}_${it.name}" }) { item ->
                    val isFav = state.favoriteVodItems.any { it.name == item.name }
                    var focused by remember { mutableStateOf(false) }
                    val scale by animateFloatAsState(
                        targetValue = if (focused) 1.045f else 1f,
                        animationSpec = spring(stiffness = 380f, dampingRatio = 0.72f),
                        label = "vodCardScale"
                    )
                    Column(
                        verticalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier
                            .height(132.dp)
                            .graphicsLayer { scaleX = scale; scaleY = scale }
                            .clip(RoundedCornerShape(14.dp))
                            .background(if (focused) TvCardSurfaceFocused else TvCardSurface)
                            .border(
                                width = if (focused) 2.dp else 1.dp,
                                color = if (focused) Color.White else Color.White.copy(alpha = 0.08f),
                                shape = RoundedCornerShape(14.dp)
                            )
                            .onFocusChanged { focused = it.isFocused }
                            .focusable()
                            .clickable { vm.playVodItem(item, 0, 0) }
                            .padding(14.dp)
                    ) {
                        Column {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = item.remarks.ifBlank { item.typeName.ifBlank { "HD" } },
                                    color = if (focused) Color.White else TvAmber,
                                    fontSize = 11.sp,
                                    maxLines = 1
                                )
                                Text(
                                    text = if (isFav) "★" else "☆",
                                    color = if (isFav) TvAmber else TvTextMuted,
                                    fontSize = 13.sp,
                                    modifier = Modifier.clickable { vm.toggleVodFavorite(item) }
                                )
                            }
                            Spacer(Modifier.height(6.dp))
                            Text(
                                text = item.name,
                                color = Color.White,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.SemiBold,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        Text(
                            text = "${item.siteName} · ${item.year.ifBlank { "最新" }}",
                            color = TvTextMuted,
                            fontSize = 11.sp,
                            maxLines = 1
                        )
                    }
                }
                if (state.isLoadingMoreVod) {
                    item(span = { GridItemSpan(maxLineSpan) }) {
                        Box(modifier = Modifier.fillMaxWidth().padding(16.dp), contentAlignment = Alignment.Center) {
                            Text("正在加载更多影片...", color = TvTextMuted, fontSize = 12.sp)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun BoxScope.VodFullscreenPlayerHud(
    state: OpenTvUiState,
    showOsd: Boolean,
    isPlaying: Boolean,
    dockFocusRequester: FocusRequester,
    onDockFocusChanged: (Boolean) -> Unit,
    onTogglePlay: () -> Unit,
    vm: OpenTvViewModel
) {
    val item = state.activeVodItem ?: return
    val route = item.routes.getOrNull(state.activeVodRouteIndex)
    val ep = route?.episodes?.getOrNull(state.activeEpisodeIndex)
    val isFav = state.favoriteVodItems.any { it.name == item.name }

    // Top-left auto-fading back button (global top bar stays strictly hidden during cinema playback)
    AnimatedVisibility(
        visible = showOsd || state.showEpisodeDrawer,
        enter = fadeIn(),
        exit = fadeOut(),
        modifier = Modifier
            .align(Alignment.TopStart)
            .padding(22.dp)
            .zIndex(20f)
    ) {
        TvActionButton(label = "← 返回片库", onClick = { vm.exitVodPlayer() })
    }

    // Bottom Player Dock (tracks focus so Left/Right navigate dock buttons cleanly without accidental seek)
    AnimatedVisibility(
        visible = showOsd && !state.showEpisodeDrawer,
        enter = fadeIn() + slideInVertically { it / 2 },
        exit = fadeOut() + slideOutVertically { it / 2 },
        modifier = Modifier
            .align(Alignment.BottomCenter)
            .zIndex(20f)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Brush.verticalGradient(listOf(Color.Transparent, Color(0xE805070B))))
                .padding(horizontal = 32.dp, vertical = 20.dp)
        ) {
            Text(
                text = "${item.name} · ${ep?.name.orEmpty()}",
                color = Color.White,
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = "${item.siteName} · ${route?.name ?: "默认线路"} · ${state.settings.preferredQualityLabel}${state.activeSubtitleTitle?.let { " · 字幕：$it" } ?: ""}",
                color = TvTextMuted,
                fontSize = 12.sp
            )
            Spacer(Modifier.height(12.dp))
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.onFocusChanged { onDockFocusChanged(it.hasFocus) }
            ) {
                TvActionButton(
                    label = if (isPlaying) "暂停" else "播放",
                    modifier = Modifier.focusRequester(dockFocusRequester),
                    onClick = onTogglePlay
                )
                TvActionButton(label = "选集 · 换源", onClick = { vm.toggleEpisodeDrawer(true) })
                TvActionButton(label = "在线字幕", onClick = { vm.openSubtitleModal(item.name) })
                TvActionButton(
                    label = if (isFav) "★ 已收藏" else "☆ 收藏",
                    accentColor = if (isFav) TvAmber else null,
                    onClick = { vm.toggleVodFavorite(item) }
                )
                TvActionButton(
                    label = state.settings.preferredQualityLabel,
                    onClick = {
                        val order = listOf("最高画质", "1080P", "720P", "自动")
                        val next = order[(order.indexOf(state.settings.preferredQualityLabel) + 1) % order.size]
                        vm.updateSettings({ it.copy(preferredQualityLabel = next) }, "已切换画质：$next")
                    }
                )
                if ((route?.episodes?.size ?: 0) > 1) {
                    TvActionButton(label = "下一集", onClick = { vm.stepEpisode(1) })
                }
            }
        }
    }

    // Right Episode & Route Drawer
    AnimatedVisibility(
        visible = state.showEpisodeDrawer,
        enter = fadeIn() + slideInHorizontally { it / 2 },
        exit = fadeOut() + slideOutHorizontally { it / 2 },
        modifier = Modifier
            .align(Alignment.CenterEnd)
            .zIndex(30f)
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier
                .width(360.dp)
                .fillMaxHeight()
                .background(TvGlassPanel)
                .border(0.5.dp, Color.White.copy(alpha = 0.12f))
                .padding(18.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(item.name, color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.SemiBold, maxLines = 1, modifier = Modifier.weight(1f))
                TvActionButton(label = "关闭", onClick = { vm.toggleEpisodeDrawer(false) })
            }
            if (item.routes.size > 1) {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    itemsIndexed(item.routes) { rIdx, r ->
                        TvInstantTab(
                            label = r.name,
                            active = rIdx == state.activeVodRouteIndex,
                            onActivate = { vm.playVodItem(item, rIdx, 0) }
                        )
                    }
                }
            }
            val episodes = route?.episodes ?: emptyList()
            LazyVerticalGrid(
                columns = GridCells.Fixed(3),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.weight(1f)
            ) {
                items(episodes.indices.toList()) { idx ->
                    TvActionButton(
                        label = episodes[idx].name,
                        selected = idx == state.activeEpisodeIndex,
                        accentColor = TvBlue,
                        modifier = Modifier.fillMaxWidth(),
                        onClick = { vm.playVodItem(item, state.activeVodRouteIndex, idx) }
                    )
                }
            }
        }
    }
}

@Composable
private fun MusicKtvScreen(state: OpenTvUiState, vm: OpenTvViewModel) {
    var kw by remember { mutableStateOf(state.musicKeyword) }
    Column(
        verticalArrangement = Arrangement.spacedBy(14.dp),
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 28.dp, vertical = 16.dp)
    ) {
        // Apple TV Mode Switcher: 播放音乐模式 / KTV 模式
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                modifier = Modifier
                    .clip(RoundedCornerShape(14.dp))
                    .background(Color.White.copy(alpha = 0.06f))
                    .padding(4.dp)
            ) {
                MusicSubMode.entries.forEach { mode ->
                    TvInstantTab(
                        label = mode.label,
                        active = state.musicSubMode == mode,
                        onActivate = { vm.setMusicSubMode(mode) }
                    )
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                if (state.activeMusicTrack != null) {
                    TvActionButton(
                        label = "进入全屏舞台 · ${state.activeMusicTrack.title}",
                        accentColor = TvBlue,
                        selected = true,
                        onClick = { vm.setMusicFullscreenStage(true) }
                    )
                }
                Text("已点队列：${state.musicQueue.size} 首", color = TvTextMuted, fontSize = 12.sp)
            }
        }

        // Search Row + Hot Singers
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            OutlinedTextField(
                value = kw,
                onValueChange = { kw = it },
                singleLine = true,
                placeholder = {
                    Text(
                        if (state.musicSubMode == MusicSubMode.KTV) "搜索 KTV 伴唱 / 高清 MV 歌手或歌名..." else "搜索音乐歌名或歌手...",
                        color = TvTextMuted,
                        fontSize = 13.sp
                    )
                },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    focusedBorderColor = Color.White,
                    unfocusedBorderColor = Color.White.copy(alpha = 0.16f),
                    focusedContainerColor = TvCardSurface,
                    unfocusedContainerColor = TvCardSurface
                ),
                modifier = Modifier.width(340.dp)
            )
            TvActionButton(
                label = if (state.musicSearching) "搜索中" else "搜索",
                selected = true,
                onClick = { vm.searchMusic(kw) }
            )
            LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp), modifier = Modifier.weight(1f)) {
                items(vm.repo.hotMusicKeywords) { singer ->
                    TvInstantTab(
                        label = singer,
                        active = state.musicKeyword == singer,
                        onActivate = {
                            kw = singer
                            vm.searchMusic(singer)
                        }
                    )
                }
            }
        }

        if (state.musicSearching) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = Color.White, strokeWidth = 2.dp, modifier = Modifier.size(24.dp))
            }
        } else {
            LazyVerticalGrid(
                columns = GridCells.Adaptive(240.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(state.musicResults, key = { it.id }) { track ->
                    var focused by remember { mutableStateOf(false) }
                    val scale by animateFloatAsState(
                        targetValue = if (focused) 1.035f else 1f,
                        animationSpec = spring(stiffness = 380f, dampingRatio = 0.72f),
                        label = "musicCard"
                    )
                    Column(
                        verticalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier
                            .height(112.dp)
                            .graphicsLayer { scaleX = scale; scaleY = scale }
                            .clip(RoundedCornerShape(14.dp))
                            .background(if (focused) TvCardSurfaceFocused else TvCardSurface)
                            .border(
                                width = if (focused) 2.dp else 1.dp,
                                color = if (focused) Color.White else Color.White.copy(alpha = 0.08f),
                                shape = RoundedCornerShape(14.dp)
                            )
                            .onFocusChanged { focused = it.isFocused }
                            .focusable()
                            .clickable { vm.playMusicTrack(track, openStage = true) }
                            .padding(14.dp)
                    ) {
                        Column {
                            Text(
                                text = track.title,
                                color = Color.White,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.SemiBold,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Spacer(Modifier.height(4.dp))
                            Text(track.artist, color = TvTextMuted, fontSize = 12.sp, maxLines = 1)
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = track.sourceLabel,
                                color = if (track.isMv) TvAmber else TvEmerald,
                                fontSize = 11.sp
                            )
                            Text(
                                text = if (state.musicSubMode == MusicSubMode.KTV) "+ 加入点歌台" else "▶ 立即播放",
                                color = if (focused) Color.White else TvTextMuted,
                                fontSize = 11.sp,
                                modifier = Modifier.clickable {
                                    if (state.musicSubMode == MusicSubMode.KTV) vm.addMusicToQueue(track)
                                    else vm.playMusicTrack(track, openStage = true)
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun BoxScope.MusicStageOverlay(
    state: OpenTvUiState,
    isPlaying: Boolean,
    onTogglePlay: () -> Unit,
    vm: OpenTvViewModel
) {
    val track = state.activeMusicTrack
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(Color(0x9905070B), Color(0x6605070B), Color(0xEC05070B))
                )
            )
            .padding(28.dp)
    ) {
        Row(
            modifier = Modifier.align(Alignment.TopStart).fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            TvActionButton(label = "← 返回点歌台", onClick = { vm.setMusicFullscreenStage(false) })
            Text(
                text = if (state.musicSubMode == MusicSubMode.KTV) "KTV 家庭欢唱舞台" else "Hi-Fi 音乐纯享模式",
                color = TvTextMuted,
                fontSize = 13.sp
            )
        }

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.align(Alignment.Center)
        ) {
            Text(
                text = track?.title ?: "未选择曲目",
                color = Color.White,
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(6.dp))
            Text(track?.artist.orEmpty(), color = TvTextMuted, fontSize = 16.sp)
            Spacer(Modifier.height(26.dp))
            track?.lyrics?.forEachIndexed { idx, line ->
                Text(
                    text = line,
                    color = if (idx == 0) Color.White else TvTextMuted,
                    fontSize = if (idx == 0) 20.sp else 15.sp,
                    fontWeight = if (idx == 0) FontWeight.SemiBold else FontWeight.Normal,
                    modifier = Modifier.padding(vertical = 4.dp)
                )
            }
        }

        Row(
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier.align(Alignment.BottomCenter)
        ) {
            TvActionButton(label = if (isPlaying) "暂停" else "播放", onClick = onTogglePlay)
            TvActionButton(label = "切下一首", onClick = { vm.playNextMusic() })
            if (state.musicSubMode == MusicSubMode.KTV) {
                TvActionButton(
                    label = if (state.ktvVocalReduced) "原唱" else "伴唱",
                    accentColor = TvEmerald,
                    selected = state.ktvVocalReduced,
                    onClick = { vm.toggleKtvVocalMode() }
                )
            }
        }
    }
}

@Composable
private fun SourcesScreen(state: OpenTvUiState, vm: OpenTvViewModel) {
    var showLive by remember { mutableStateOf(false) }
    Column(
        verticalArrangement = Arrangement.spacedBy(14.dp),
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 32.dp, vertical = 18.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                modifier = Modifier
                    .clip(RoundedCornerShape(14.dp))
                    .background(Color.White.copy(alpha = 0.06f))
                    .padding(4.dp)
            ) {
                TvInstantTab("点播搜索线路 (${state.vodSites.size})", !showLive) { showLive = false }
                TvInstantTab("电视直播源 (${state.liveSources.size})", showLive) { showLive = true }
            }
            TvEmeraldSwitch(
                checked = state.settings.autoFailover,
                statusLabel = "断流自动切源",
                onToggle = {
                    vm.updateSettings({ it.copy(autoFailover = !it.autoFailover) })
                }
            )
        }

        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxSize()) {
            if (!showLive) {
                items(state.vodSites, key = { it.id }) { site ->
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(14.dp))
                            .background(TvCardSurface)
                            .border(1.dp, Color.White.copy(alpha = 0.07f), RoundedCornerShape(14.dp))
                            .padding(horizontal = 18.dp, vertical = 14.dp)
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(site.name, color = Color.White, fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
                            Text(site.api, color = TvTextMuted, fontSize = 12.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                        }
                        TvEmeraldSwitch(
                            checked = site.enabled,
                            statusLabel = if (site.enabled) "已启用" else "已停用",
                            onToggle = { vm.toggleVodSite(site.id) }
                        )
                    }
                }
            } else {
                items(state.liveSources, key = { it.id }) { src ->
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(14.dp))
                            .background(TvCardSurface)
                            .border(1.dp, Color.White.copy(alpha = 0.07f), RoundedCornerShape(14.dp))
                            .padding(horizontal = 18.dp, vertical = 14.dp)
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(src.name, color = Color.White, fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
                            Text(src.url, color = TvTextMuted, fontSize = 12.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                        }
                        TvEmeraldSwitch(
                            checked = src.enabled,
                            statusLabel = if (src.enabled) "已启用" else "已停用",
                            onToggle = { vm.toggleLiveSource(src.id) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun SettingsScreen(state: OpenTvUiState, vm: OpenTvViewModel) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(20.dp),
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 32.dp, vertical = 18.dp)
    ) {
        // Left Sidebar (Instant-Switch on Focus)
        Column(
            verticalArrangement = Arrangement.spacedBy(6.dp),
            modifier = Modifier.width(260.dp)
        ) {
            Text("系统设置", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(bottom = 6.dp))
            SettingsSection.entries.forEach { sec ->
                val active = state.settingsSection == sec
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .background(if (active) Color.White else Color.Transparent)
                        .onFocusChanged { if (it.isFocused && !active) vm.selectSettingsSection(sec) }
                        .focusable()
                        .clickable { vm.selectSettingsSection(sec) }
                        .padding(horizontal = 16.dp, vertical = 12.dp)
                ) {
                    Text(sec.label, color = if (active) TvFocusText else TvTextPrimary, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                    Text(sec.desc, color = if (active) Color(0xFF475569) else TvTextMuted, fontSize = 11.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                }
            }
        }

        // Right Settings Panel
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight()
                .clip(RoundedCornerShape(20.dp))
                .background(Color(0xFF10141E))
                .border(1.dp, Color.White.copy(alpha = 0.08f), RoundedCornerShape(20.dp))
                .padding(22.dp)
        ) {
            when (state.settingsSection) {
                SettingsSection.PLAYBACK -> {
                    item {
                        SettingSwitchRow(
                            title = "默认锁定最高画质 (4K / 1080P)",
                            desc = "播放直播或点播多码率流时优先锁定最高清晰度",
                            checked = state.settings.defaultHighestQuality,
                            onToggle = {
                                vm.updateSettings({
                                    val next = !it.defaultHighestQuality
                                    it.copy(defaultHighestQuality = next, preferredQualityLabel = if (next) "最高画质" else "自动")
                                })
                            }
                        )
                    }
                    item {
                        SettingSwitchRow(
                            title = "剧集播放完毕自动连播下一集",
                            desc = "观看电视剧、动漫或纪录片时自动续播",
                            checked = state.settings.autoPlayNextEpisode,
                            onToggle = { vm.updateSettings({ it.copy(autoPlayNextEpisode = !it.autoPlayNextEpisode) }) }
                        )
                    }
                    item {
                        SettingSwitchRow(
                            title = "直播断流自动切换备用线路",
                            desc = "当前频道卡顿或失效时自动尝试下一条线路",
                            checked = state.settings.autoFailover,
                            onToggle = { vm.updateSettings({ it.copy(autoFailover = !it.autoFailover) }) }
                        )
                    }
                    item {
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text("默认画面比例", color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                listOf("自适应原始比例", "铺满全屏", "16:9 裁剪").forEachIndexed { idx, label ->
                                    TvActionButton(
                                        label = label,
                                        selected = state.settings.aspectMode == idx,
                                        onClick = { vm.updateSettings({ it.copy(aspectMode = idx) }, "画面比例：$label") }
                                    )
                                }
                            }
                        }
                    }
                }

                SettingsSection.SUBTITLES -> {
                    item {
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text("字幕搜索语言偏好", color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                listOf("zh" to "中文优先", "zht" to "繁体中文", "en" to "英文", "all" to "全部语言").forEach { (id, label) ->
                                    TvActionButton(
                                        label = label,
                                        selected = state.settings.subtitleLanguage == id,
                                        onClick = { vm.updateSettings({ it.copy(subtitleLanguage = id) }) }
                                    )
                                }
                            }
                        }
                    }
                    item {
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text("字幕字号大小", color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                listOf("标准", "大号", "超大").forEachIndexed { idx, label ->
                                    TvActionButton(
                                        label = label,
                                        selected = state.settings.subtitleFontScale == idx,
                                        onClick = { vm.updateSettings({ it.copy(subtitleFontScale = idx) }) }
                                    )
                                }
                            }
                        }
                    }
                    item {
                        TvActionButton(
                            label = "立即测试在线搜字幕",
                            accentColor = TvBlue,
                            selected = true,
                            onClick = { vm.openSubtitleModal("流浪地球") }
                        )
                    }
                }

                SettingsSection.NETWORK -> {
                    item {
                        SettingSwitchRow(
                            title = "直播断流自动换源",
                            desc = "自动跳过超时或失效的直播流地址",
                            checked = state.settings.autoFailover,
                            onToggle = { vm.updateSettings({ it.copy(autoFailover = !it.autoFailover) }) }
                        )
                    }
                    item {
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            TvActionButton(label = "立即刷新电视源", selected = true, onClick = { vm.syncLive() })
                            TvActionButton(label = "管理线路仓库", onClick = { vm.switchTab(TvTab.SOURCES) })
                        }
                    }
                }

                SettingsSection.CHILD_LOCK -> {
                    item {
                        SettingSwitchRow(
                            title = "夜间护眼休眠锁 (21:00 - 07:00)",
                            desc = "夜间时段自动锁定屏幕并展示可爱儿童休息动画",
                            checked = state.childLock.bedtimeEnabled,
                            onToggle = { vm.toggleBedtimeLock() }
                        )
                    }
                    item {
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            TvActionButton(label = "设置护眼定时", selected = true, onClick = { vm.toggleChildLockModal(true) })
                            TvActionButton(label = "立即童锁演示", accentColor = TvAmber, onClick = { vm.lockNow() })
                        }
                    }
                }

                SettingsSection.SYSTEM -> {
                    item {
                        SettingSwitchRow(
                            title = "启动时自动检查更新",
                            desc = "自动检测 GitHub 最新 OpenTV TV 正式版安装包",
                            checked = state.settings.autoCheckUpdate,
                            onToggle = { vm.updateSettings({ it.copy(autoCheckUpdate = !it.autoCheckUpdate) }) }
                        )
                    }
                    item {
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            TvActionButton(label = "检查更新 (v1.5.2)", selected = true, onClick = { vm.toggleUpdateModal(true) })
                            TvActionButton(label = "清空全部收藏", onClick = { vm.clearAllFavorites() })
                            TvActionButton(label = "恢复默认设置", onClick = { vm.resetSettings() })
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SettingSwitchRow(
    title: String,
    desc: String,
    checked: Boolean,
    onToggle: () -> Unit
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(Color.White.copy(alpha = 0.04f))
            .border(1.dp, Color.White.copy(alpha = 0.07f), RoundedCornerShape(14.dp))
            .padding(horizontal = 16.dp, vertical = 14.dp)
    ) {
        Column(modifier = Modifier.weight(1f).padding(end = 12.dp)) {
            Text(title, color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
            Text(desc, color = TvTextMuted, fontSize = 12.sp)
        }
        TvEmeraldSwitch(checked = checked, statusLabel = if (checked) "已开启" else "已关闭", onToggle = onToggle)
    }
}

@Composable
private fun SubtitleSearchDialog(state: OpenTvUiState, vm: OpenTvViewModel, modifier: Modifier = Modifier) {
    var kw by remember { mutableStateOf(state.subtitleQuery) }
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xB8000000))
            .clickable { vm.closeSubtitleModal() }
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier
                .width(640.dp)
                .heightIn(max = 460.dp)
                .clip(RoundedCornerShape(22.dp))
                .background(Color(0xFF0D1119))
                .border(1.dp, Color.White.copy(alpha = 0.14f), RoundedCornerShape(22.dp))
                .clickable(enabled = false) {}
                .padding(22.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("在线字幕搜索与同步", color = Color.White, fontSize = 17.sp, fontWeight = FontWeight.Bold)
                TvActionButton(label = "关闭", onClick = { vm.closeSubtitleModal() })
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                OutlinedTextField(
                    value = kw,
                    onValueChange = { kw = it },
                    singleLine = true,
                    placeholder = { Text("输入电影/剧集名（支持中英文）...", color = TvTextMuted, fontSize = 13.sp) },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        focusedBorderColor = Color.White,
                        unfocusedBorderColor = Color.White.copy(alpha = 0.16f)
                    ),
                    modifier = Modifier.weight(1f)
                )
                TvActionButton(label = if (state.subtitleSearching) "搜索中" else "搜字幕", selected = true) {
                    vm.searchSubtitles(kw, state.subtitleLang)
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                listOf("zh" to "中文优先", "zht" to "繁体中文", "en" to "英文", "all" to "全部语言").forEach { (id, label) ->
                    TvInstantTab(label, state.subtitleLang == id) { vm.searchSubtitles(kw, id) }
                }
                Spacer(Modifier.weight(1f))
                TvActionButton("-0.5s") { vm.adjustSubtitleOffset(-500L) }
                TvActionButton("+0.5s") { vm.adjustSubtitleOffset(500L) }
                TvActionButton(if (state.subtitlesEnabled) "字幕开" else "字幕关") { vm.toggleSubtitlesEnabled() }
            }
            if (state.subtitleSearching) {
                Box(modifier = Modifier.fillMaxWidth().height(160.dp), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(color = Color.White, strokeWidth = 2.dp, modifier = Modifier.size(22.dp))
                }
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(6.dp), modifier = Modifier.weight(1f)) {
                    items(state.subtitleResults, key = { it.id }) { sub ->
                        TvActionButton(
                            label = "[${sub.languageLabel}] ${sub.title}",
                            modifier = Modifier.fillMaxWidth(),
                            onClick = { vm.applyOnlineSubtitle(sub) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ChildLockConfigDialog(state: OpenTvUiState, vm: OpenTvViewModel, modifier: Modifier = Modifier) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xB8000000))
            .clickable { vm.toggleChildLockModal(false) }
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(14.dp),
            modifier = Modifier
                .width(520.dp)
                .clip(RoundedCornerShape(22.dp))
                .background(Color(0xFF0D1119))
                .border(1.dp, Color.White.copy(alpha = 0.14f), RoundedCornerShape(22.dp))
                .clickable(enabled = false) {}
                .padding(24.dp)
        ) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("定时儿童锁 · 护眼休息", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                TvActionButton(label = "关闭", onClick = { vm.toggleChildLockModal(false) })
            }
            Text("选择定时锁屏时长，到点自动弹出可爱卡通休息锁屏：", color = TvTextMuted, fontSize = 13.sp)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf(15, 30, 45, 60, 90).forEach { min ->
                    TvActionButton(label = "${min}分钟", onClick = { vm.startChildLockTimer(min) })
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                TvActionButton(
                    label = if (state.childLock.bedtimeEnabled) "关闭夜间休眠锁" else "开启夜间休眠 (21:00-07:00)",
                    accentColor = TvEmerald,
                    onClick = { vm.toggleBedtimeLock() }
                )
                if (state.childLock.remainingSeconds != null) {
                    TvActionButton(label = "取消定时", onClick = { vm.cancelChildLockTimer() })
                }
                TvActionButton(label = "立即锁屏", accentColor = TvAmber, selected = true, onClick = { vm.lockNow() })
            }
        }
    }
}

@Composable
private fun CuteChildLockOverlay(
    lockState: ChildLockState,
    onUnlock: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    val a = remember { Random.nextInt(4, 10) }
    val b = remember { Random.nextInt(3, 9) }
    val answer = a * b
    val options = remember(answer) {
        listOf(answer, answer + 3, (answer - 2).coerceAtLeast(1), answer + 6).shuffled()
    }
    var wrongHint by remember { mutableStateOf(false) }
    var extendMode by remember { mutableStateOf(false) }

    val infinite = rememberInfiniteTransition(label = "kidsLock")
    val floatPhase by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 6.28318f,
        animationSpec = infiniteRepeatable(tween(4200, easing = LinearEasing), RepeatMode.Restart),
        label = "floatPhase"
    )

    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xFF141B38), Color(0xFF1E2952), Color(0xFF121830))
                )
            )
    ) {
        // Animated Cute Night Sky with Floating Smiling Moon & Twinkling Stars
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            val starSeeds = listOf(
                0.12f to 0.18f, 0.25f to 0.30f, 0.78f to 0.16f,
                0.86f to 0.34f, 0.18f to 0.75f, 0.82f to 0.72f,
                0.35f to 0.14f, 0.65f to 0.22f
            )
            starSeeds.forEachIndexed { idx, (sx, sy) ->
                val pulse = 0.45f + 0.55f * ((sin(floatPhase + idx * 0.9f) + 1f) / 2f)
                drawCircle(
                    color = Color(0xFFFDE68A).copy(alpha = pulse),
                    radius = (4f + (idx % 3) * 2f).dp.toPx(),
                    center = Offset(w * sx, h * sy + sin(floatPhase + idx) * 8f)
                )
            }
            val moonY = h * 0.22f + sin(floatPhase) * 14f
            val moonX = w * 0.2f + cos(floatPhase * 0.5f) * 8f
            drawCircle(color = Color(0x33FBBF24), radius = 64.dp.toPx(), center = Offset(moonX, moonY))
            drawCircle(color = Color(0xFFFDE047), radius = 42.dp.toPx(), center = Offset(moonX, moonY))
            drawCircle(color = Color(0xFF1E293B), radius = 4.dp.toPx(), center = Offset(moonX - 12.dp.toPx(), moonY - 4.dp.toPx()))
            drawCircle(color = Color(0xFF1E293B), radius = 4.dp.toPx(), center = Offset(moonX + 12.dp.toPx(), moonY - 4.dp.toPx()))
            drawCircle(color = Color(0xFFFDA4AF), radius = 6.dp.toPx(), center = Offset(moonX - 20.dp.toPx(), moonY + 7.dp.toPx()))
            drawCircle(color = Color(0xFFFDA4AF), radius = 6.dp.toPx(), center = Offset(moonX + 20.dp.toPx(), moonY + 7.dp.toPx()))
        }

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(14.dp),
            modifier = Modifier
                .width(520.dp)
                .clip(RoundedCornerShape(28.dp))
                .background(Color(0xCC0F172A))
                .border(1.5.dp, Color(0x55FDE68A), RoundedCornerShape(28.dp))
                .padding(30.dp)
        ) {
            Text("小朋友，眼睛休息时间到啦", color = Color(0xFFFEF08A), fontSize = 24.sp, fontWeight = FontWeight.Bold)
            Text(lockState.lockReason, color = Color(0xFFE2E8F0), fontSize = 14.sp)
            Spacer(Modifier.height(6.dp))
            Text("家长验证解锁：请问 $a × $b = ?", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
            if (wrongHint) {
                Text("答案不对哦，请家长再算一次~", color = Color(0xFFFCA5A5), fontSize = 12.sp)
            }
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                options.forEach { opt ->
                    TvActionButton(
                        label = "$opt",
                        selected = false,
                        modifier = Modifier.width(86.dp),
                        onClick = {
                            if (opt == answer) {
                                wrongHint = false
                                onUnlock(extendMode)
                            } else {
                                wrongHint = true
                            }
                        }
                    )
                }
            }
            TvActionButton(
                label = if (extendMode) "✓ 答对后延长观看 15 分钟" else "答对后彻底解除童锁（点击切换为延长 15 分钟）",
                accentColor = TvEmerald,
                selected = extendMode,
                onClick = { extendMode = !extendMode }
            )
        }
    }
}

@Composable
private fun UpdateDialog(
    state: OpenTvUiState,
    onDownload: (String) -> Unit,
    vm: OpenTvViewModel,
    modifier: Modifier = Modifier
) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xB8000000))
            .clickable { vm.toggleUpdateModal(false) }
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(14.dp),
            modifier = Modifier
                .width(500.dp)
                .clip(RoundedCornerShape(22.dp))
                .background(Color(0xFF0D1119))
                .border(1.dp, Color.White.copy(alpha = 0.14f), RoundedCornerShape(22.dp))
                .clickable(enabled = false) {}
                .padding(24.dp)
        ) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("OpenTV 自动检查更新", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                TvActionButton(label = "关闭", onClick = { vm.toggleUpdateModal(false) })
            }
            Text("当前版本：v${state.updateInfo.currentVersion}", color = TvTextMuted, fontSize = 13.sp)
            Text(
                text = when {
                    state.checkingUpdate -> "正在连接 GitHub Releases 检查最新版本..."
                    state.updateInfo.hasUpdate -> "发现新版本：v${state.updateInfo.latestVersion}（${state.updateInfo.releaseName}）"
                    else -> "当前已是最新正式版 OpenTV v${state.updateInfo.currentVersion}"
                },
                color = if (state.updateInfo.hasUpdate) TvEmerald else Color.White,
                fontSize = 15.sp,
                fontWeight = FontWeight.SemiBold
            )
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                TvActionButton(label = "重新检查", onClick = { vm.checkForUpdates(silent = false) })
                TvActionButton(
                    label = if (state.updateInfo.hasUpdate) "下载新版 APK" else "打开版本发布页",
                    accentColor = TvBlue,
                    selected = true,
                    onClick = { onDownload(state.updateInfo.downloadUrl) }
                )
            }
        }
    }
}
