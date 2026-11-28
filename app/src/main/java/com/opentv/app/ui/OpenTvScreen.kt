package com.opentv.app.ui

import android.view.KeyEvent
import androidx.annotation.OptIn
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.slideOutVertically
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.key.onPreviewKeyEvent
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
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
import com.opentv.app.model.TvMode
import com.opentv.app.model.VodItem
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.filterNotNull

private val TvCanvas = Color(0xFF07090D)
private val TvGlassPanel = Color(0xE80D1119)
private val TvCardSurface = Color(0xFF121722)
private val TvCardSurfaceFocused = Color(0xFF1A2233)
private val TvFocusBg = Color(0xFFFFFFFF)
private val TvFocusText = Color(0xFF07090D)
private val TvTextPrimary = Color(0xFFF3F6FA)
private val TvTextMuted = Color(0xFF94A3B8)

/**
 * Pure 10-foot Android TV interface driven by 5-key D-Pad remote interaction,
 * featuring Apple TV-inspired spring elevation, specular glass focus sheen,
 * and seamless infinite-scroll VOD browsing with zero pagination buttons.
 */
@OptIn(UnstableApi::class)
@Composable
fun OpenTvScreen(vm: OpenTvViewModel) {
    val state by vm.uiState.collectAsState()
    val context = LocalContext.current

    var showOsd by remember { mutableStateOf(true) }
    var buffering by remember { mutableStateOf(false) }

    val streamUrl = vm.currentStreamUrl()

    // Auto-hide minimal bottom OSD after 3.5s
    LaunchedEffect(streamUrl, state.osdNotice) {
        showOsd = true
        delay(3500)
        if (!state.showChannelOverlay && !state.showMenuOverlay && !state.showVodBrowser) {
            showOsd = false
        }
    }

    // Memory-tuned Media3 ExoPlayer: compact 15s RAM buffer, fast 1.2s start
    val exoPlayer = remember {
        val loadControl = DefaultLoadControl.Builder()
            .setBufferDurationsMs(4_000, 15_000, 1_200, 2_000)
            .build()
        ExoPlayer.Builder(context)
            .setLoadControl(loadControl)
            .build().apply { playWhenReady = true }
    }

    DisposableEffect(exoPlayer) {
        val listener = object : Player.Listener {
            override fun onPlaybackStateChanged(playbackState: Int) {
                buffering = playbackState == Player.STATE_BUFFERING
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
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(TvCanvas)
            .onPreviewKeyEvent { evt ->
                if (evt.nativeKeyEvent.action != KeyEvent.ACTION_DOWN) return@onPreviewKeyEvent false
                val noModal = !state.showChannelOverlay && !state.showMenuOverlay && !state.showVodBrowser
                when (evt.nativeKeyEvent.keyCode) {
                    KeyEvent.KEYCODE_DPAD_UP -> if (noModal) {
                        if (state.mode == TvMode.LIVE) vm.stepChannel(-1) else vm.stepEpisode(-1)
                        true
                    } else false
                    KeyEvent.KEYCODE_DPAD_DOWN -> if (noModal) {
                        if (state.mode == TvMode.LIVE) vm.stepChannel(1) else vm.stepEpisode(1)
                        true
                    } else false
                    KeyEvent.KEYCODE_DPAD_LEFT -> if (noModal) {
                        vm.stepRoute(-1)
                        true
                    } else false
                    KeyEvent.KEYCODE_DPAD_RIGHT -> if (noModal) {
                        vm.stepRoute(1)
                        true
                    } else false
                    KeyEvent.KEYCODE_DPAD_CENTER, KeyEvent.KEYCODE_ENTER -> if (noModal) {
                        if (state.mode == TvMode.LIVE) vm.toggleChannelOverlay(true) else vm.toggleVodBrowser(true)
                        true
                    } else false
                    KeyEvent.KEYCODE_MENU -> {
                        vm.toggleMenuOverlay()
                        true
                    }
                    KeyEvent.KEYCODE_BACK -> when {
                        state.showMenuOverlay -> { vm.toggleMenuOverlay(false); true }
                        state.showChannelOverlay -> { vm.toggleChannelOverlay(false); true }
                        state.showVodBrowser && state.activeVodItem != null -> { vm.toggleVodBrowser(false); true }
                        else -> false
                    }
                    else -> false
                }
            }
    ) {
        // 100% Full-Bleed Hardware-Decoded Video Surface
        AndroidView(
            factory = { ctx ->
                PlayerView(ctx).apply {
                    player = exoPlayer
                    useController = false
                    resizeMode = AspectRatioFrameLayout.RESIZE_MODE_FIT
                    setBackgroundColor(android.graphics.Color.BLACK)
                }
            },
            modifier = Modifier.fillMaxSize()
        )

        if (buffering || state.isSyncingLive) {
            CircularProgressIndicator(
                color = Color.White,
                strokeWidth = 2.dp,
                modifier = Modifier.align(Alignment.Center).size(30.dp)
            )
        }

        // Minimal Translucent TV Bottom OSD (Zero buttons, glides in/out smoothly)
        AnimatedVisibility(
            visible = showOsd && !state.showChannelOverlay && !state.showMenuOverlay && !state.showVodBrowser,
            enter = fadeIn(tween(220)) + slideInVertically(tween(240)) { it / 3 },
            exit = fadeOut(tween(200)) + slideOutVertically(tween(200)) { it / 3 },
            modifier = Modifier.align(Alignment.BottomCenter)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Brush.verticalGradient(listOf(Color.Transparent, Color(0xEB07090D))))
                    .padding(horizontal = 44.dp, vertical = 28.dp)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    val title = if (state.mode == TvMode.LIVE) {
                        state.activeChannel?.name ?: "OpenTV"
                    } else {
                        state.activeVodItem?.name ?: "OpenTV 影视"
                    }
                    val sub = if (state.mode == TvMode.LIVE) {
                        val r = state.activeChannel?.routes?.getOrNull(state.activeRouteIndex)
                        "${state.activeChannel?.category.orEmpty()} · ${r?.label.orEmpty()} · ${r?.sourceName.orEmpty()}"
                    } else {
                        val r = state.activeVodItem?.routes?.getOrNull(state.activeVodRouteIndex)
                        val ep = r?.episodes?.getOrNull(state.activeEpisodeIndex)?.name.orEmpty()
                        "${state.activeVodItem?.siteName.orEmpty()} · $ep · ${r?.name.orEmpty()}"
                    }
                    Text(title, color = TvTextPrimary, fontSize = 26.sp, fontWeight = FontWeight.SemiBold)
                    Text(
                        text = "$sub   |   ↑↓ 换台/选集 · ←→ 换源 · OK 列表 · 菜单 切换模式",
                        color = TvTextMuted,
                        fontSize = 13.sp,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }

        // Apple TV-style Translucent 2-Column Left Channel Drawer (Press OK in Live mode)
        AnimatedVisibility(
            visible = state.showChannelOverlay,
            enter = fadeIn(tween(180)) + slideInHorizontally(tween(240)) { -it / 2 },
            exit = fadeOut(tween(160)) + slideOutHorizontally(tween(200)) { -it / 2 },
            modifier = Modifier.align(Alignment.CenterStart)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxHeight()
                    .width(460.dp)
                    .background(
                        Brush.horizontalGradient(
                            listOf(TvGlassPanel, Color(0xD80D1119), Color(0xB80D1119))
                        )
                    )
                    .border(width = 1.dp, color = Color(0x1AFFFFFF))
                    .padding(horizontal = 22.dp, vertical = 24.dp),
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                LazyColumn(
                    modifier = Modifier.width(124.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp),
                    contentPadding = PaddingValues(vertical = 4.dp)
                ) {
                    items(state.categories) { cat ->
                        TvFocusableRow(
                            text = cat,
                            selected = cat == state.selectedCategory,
                            onClick = { vm.selectCategory(cat) }
                        )
                    }
                }
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(6.dp),
                    contentPadding = PaddingValues(vertical = 4.dp)
                ) {
                    itemsIndexed(vm.visibleChannels(), key = { _, ch -> ch.id }) { idx, ch ->
                        TvFocusableRow(
                            text = "${(idx + 1).toString().padStart(3, '0')}  ${ch.name}",
                            selected = ch.id == state.activeChannel?.id,
                            onClick = { vm.selectChannel(ch) }
                        )
                    }
                }
            }
        }

        // Apple TV-style Infinite-Scroll VOD Grid Browser (Zero pagination buttons)
        AnimatedVisibility(
            visible = state.showVodBrowser,
            enter = fadeIn(tween(200)),
            exit = fadeOut(tween(180))
        ) {
            var query by remember { mutableStateOf(state.vodKeyword) }
            val gridState = rememberLazyGridState()

            // Seamless infinite loading as D-Pad focus approaches the bottom 2 rows
            LaunchedEffect(gridState, state.vodItems.size, state.vodPage, state.vodPageCount, state.vodKeyword) {
                snapshotFlow { gridState.layoutInfo.visibleItemsInfo.lastOrNull()?.index }
                    .filterNotNull()
                    .distinctUntilChanged()
                    .collect { lastVisible ->
                        if (state.vodItems.isNotEmpty() && lastVisible >= state.vodItems.lastIndex - 8) {
                            vm.loadMoreVodIfNeeded()
                        }
                    }
            }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(listOf(Color(0xFF0A0E16), TvCanvas))
                    )
                    .padding(horizontal = 36.dp, vertical = 26.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text(
                            text = "OpenTV 影视",
                            color = TvTextPrimary,
                            fontSize = 24.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(
                            text = if (state.vodKeyword.isNotBlank()) {
                                "全网搜索「${state.vodKeyword}」 · 共 ${state.vodItems.size} 条结果"
                            } else {
                                "向下遥控无限浏览 · 已加载 ${state.vodItems.size} 部"
                            },
                            color = TvTextMuted,
                            fontSize = 12.sp
                        )
                    }
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        OutlinedTextField(
                            value = query,
                            onValueChange = { query = it },
                            placeholder = { Text("输入片名全网搜片", color = TvTextMuted, fontSize = 13.sp) },
                            singleLine = true,
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedTextColor = TvTextPrimary,
                                unfocusedTextColor = TvTextPrimary,
                                focusedBorderColor = Color.White,
                                unfocusedBorderColor = Color(0x33FFFFFF)
                            ),
                            modifier = Modifier.width(280.dp)
                        )
                        TvFocusableRow(
                            text = "全网搜索",
                            selected = false,
                            onClick = { vm.searchVod(query) }
                        )
                        TvFocusableRow(
                            text = "返回直播",
                            selected = false,
                            onClick = { vm.switchMode(TvMode.LIVE) }
                        )
                    }
                }

                // Site switch strip with Apple TV pill focus
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    contentPadding = PaddingValues(horizontal = 4.dp, vertical = 2.dp)
                ) {
                    items(state.vodSites, key = { it.id }) { site ->
                        TvFocusableRow(
                            text = site.name,
                            selected = site.id == state.activeVodSiteId && state.vodKeyword.isEmpty(),
                            onClick = { vm.loadVodSite(site.id) }
                        )
                    }
                }

                if (state.isLoadingVod) {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator(color = Color.White, strokeWidth = 2.5.dp)
                    }
                } else {
                    LazyVerticalGrid(
                        state = gridState,
                        columns = GridCells.Fixed(4),
                        modifier = Modifier.weight(1f),
                        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 14.dp),
                        horizontalArrangement = Arrangement.spacedBy(18.dp),
                        verticalArrangement = Arrangement.spacedBy(18.dp)
                    ) {
                        items(
                            items = state.vodItems,
                            key = { "${it.siteName}_${it.vodId}" }
                        ) { item ->
                            TvVodFocusCard(
                                item = item,
                                selected = item.vodId == state.activeVodItem?.vodId,
                                onClick = { vm.playVodItem(item) }
                            )
                        }

                        if (state.isLoadingMoreVod) {
                            item(span = { GridItemSpan(maxLineSpan) }) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 20.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Row(
                                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        CircularProgressIndicator(
                                            color = Color.White,
                                            strokeWidth = 2.dp,
                                            modifier = Modifier.size(18.dp)
                                        )
                                        Text(
                                            text = "正在加载更多影视...",
                                            color = TvTextMuted,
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

        // Apple TV-style Right Menu Drawer (Press MENU)
        AnimatedVisibility(
            visible = state.showMenuOverlay,
            enter = fadeIn(tween(180)) + slideInHorizontally(tween(240)) { it / 2 },
            exit = fadeOut(tween(160)) + slideOutHorizontally(tween(200)) { it / 2 },
            modifier = Modifier.align(Alignment.CenterEnd)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxHeight()
                    .width(320.dp)
                    .background(TvGlassPanel)
                    .border(width = 1.dp, color = Color(0x1AFFFFFF))
                    .padding(26.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text("OpenTV 菜单", color = TvTextPrimary, fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
                TvFocusableRow("电视直播", state.mode == TvMode.LIVE) { vm.switchMode(TvMode.LIVE) }
                TvFocusableRow("影视点播与搜索", state.mode == TvMode.VOD) { vm.switchMode(TvMode.VOD) }
                TvFocusableRow("刷新最新直播源", false) { vm.syncLive(); vm.toggleMenuOverlay(false) }
                HorizontalDivider(color = Color(0x22FFFFFF), modifier = Modifier.padding(vertical = 8.dp))
                Text("直播线路源", color = TvTextMuted, fontSize = 13.sp)
                state.liveSources.forEach { src ->
                    TvFocusableRow(
                        text = "${if (src.enabled) "● " else "○ "}${src.name}",
                        selected = src.enabled,
                        onClick = { vm.toggleLiveSource(src.id) }
                    )
                }
            }
        }
    }
}

/**
 * Apple TV (tvOS)-inspired focus card:
 * Hardware-composited spring scale + lift + diagonal specular glass highlight + luminous white rim.
 * Uses zero third-party image decoders to keep cold start fast and RAM footprint tiny.
 */
@Composable
private fun TvVodFocusCard(item: VodItem, selected: Boolean, onClick: () -> Unit) {
    var focused by remember { mutableStateOf(false) }

    val scale by animateFloatAsState(
        targetValue = if (focused) 1.07f else 1f,
        animationSpec = spring(dampingRatio = 0.72f, stiffness = 380f),
        label = "tvCardScale"
    )
    val liftY by animateFloatAsState(
        targetValue = if (focused) -7f else 0f,
        animationSpec = spring(dampingRatio = 0.72f, stiffness = 380f),
        label = "tvCardLift"
    )
    val sheenAlpha by animateFloatAsState(
        targetValue = if (focused) 1f else 0f,
        animationSpec = tween(durationMillis = 200),
        label = "tvCardSheen"
    )
    val surfaceColor by animateColorAsState(
        targetValue = if (focused) TvCardSurfaceFocused else TvCardSurface,
        animationSpec = tween(durationMillis = 180),
        label = "tvCardBg"
    )
    val borderColor by animateColorAsState(
        targetValue = when {
            focused -> Color.White
            selected -> Color(0x66FFFFFF)
            else -> Color(0x1AFFFFFF)
        },
        animationSpec = tween(durationMillis = 160),
        label = "tvCardBorder"
    )

    val cardShape = RoundedCornerShape(14.dp)

    Box(
        modifier = Modifier
            .zIndex(if (focused) 10f else 0f)
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
                translationY = liftY
                shadowElevation = if (focused) 28f else 4f
                shape = cardShape
                clip = true
            }
            .height(126.dp)
            .fillMaxWidth()
            .background(surfaceColor, cardShape)
            .border(width = if (focused) 2.dp else 1.dp, color = borderColor, shape = cardShape)
            .onFocusChanged { focused = it.isFocused }
            .focusable()
            .clickable(onClick = onClick)
    ) {
        // Subtle ambient diagonal gradient sheen that illuminates smoothly on focus
        if (sheenAlpha > 0.01f) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.linearGradient(
                            colors = listOf(
                                Color.White.copy(alpha = 0.24f * sheenAlpha),
                                Color.White.copy(alpha = 0.06f * sheenAlpha),
                                Color.Transparent
                            ),
                            start = Offset(0f, 0f),
                            end = Offset(420f, 260f)
                        )
                    )
            )
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = item.siteName,
                    color = if (focused) Color.White else TvTextMuted,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Medium,
                    maxLines = 1
                )
                if (item.remarks.isNotBlank()) {
                    Text(
                        text = item.remarks,
                        color = if (focused) Color(0xFFE2E8F0) else TvTextMuted,
                        fontSize = 11.sp,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = item.name,
                    color = Color.White,
                    fontSize = 16.sp,
                    fontWeight = if (focused) FontWeight.Bold else FontWeight.SemiBold,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                val meta = listOf(item.typeName, item.year, "${item.routes.size} 线路")
                    .filter { it.isNotBlank() }
                    .joinToString(" · ")
                Text(
                    text = meta,
                    color = if (focused) Color(0xFFCBD5E1) else TvTextMuted,
                    fontSize = 11.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

/**
 * Apple TV-inspired fluid focus row / pill with spring scale, luminous surface fill,
 * and subtle specular top rim.
 */
@Composable
private fun TvFocusableRow(text: String, selected: Boolean, onClick: () -> Unit) {
    var focused by remember { mutableStateOf(false) }

    val scale by animateFloatAsState(
        targetValue = if (focused) 1.04f else 1f,
        animationSpec = spring(dampingRatio = 0.74f, stiffness = 420f),
        label = "tvRowScale"
    )
    val bgColor by animateColorAsState(
        targetValue = when {
            focused -> TvFocusBg
            selected -> Color(0x28FFFFFF)
            else -> Color(0x0DFFFFFF)
        },
        animationSpec = tween(durationMillis = 150),
        label = "tvRowBg"
    )
    val textColor by animateColorAsState(
        targetValue = if (focused) TvFocusText else TvTextPrimary,
        animationSpec = tween(durationMillis = 150),
        label = "tvRowText"
    )
    val rowShape = RoundedCornerShape(10.dp)

    Box(
        modifier = Modifier
            .zIndex(if (focused) 5f else 0f)
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
                shadowElevation = if (focused) 16f else 0f
                shape = rowShape
                clip = true
            }
            .clip(rowShape)
            .background(bgColor, rowShape)
            .border(
                width = if (focused) 1.5.dp else 0.5.dp,
                color = if (focused) Color.White else Color(0x16FFFFFF),
                shape = rowShape
            )
            .onFocusChanged { focused = it.isFocused }
            .focusable()
            .clickable(onClick = onClick)
            .padding(horizontal = 15.dp, vertical = 11.dp)
    ) {
        Text(
            text = text,
            color = textColor,
            fontSize = 14.sp,
            fontWeight = if (focused || selected) FontWeight.SemiBold else FontWeight.Normal,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}
