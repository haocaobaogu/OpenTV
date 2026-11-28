package com.opentv.app.ui

import android.view.KeyEvent
import androidx.annotation.OptIn
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.focusable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.key.onPreviewKeyEvent
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.media3.common.MediaItem
import androidx.media3.common.PlaybackException
import androidx.media3.common.Player
import androidx.media3.common.util.UnstableApi
import androidx.media3.exoplayer.DefaultLoadControl
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.AspectRatioFrameLayout
import androidx.media3.ui.PlayerView
import com.opentv.app.model.TvMode
import kotlinx.coroutines.delay

private val TvCanvas = Color(0xFF080A0E)
private val TvPanel = Color(0xE810141C)
private val TvFocusBg = Color(0xFFFFFFFF)
private val TvFocusText = Color(0xFF080A0E)
private val TvTextPrimary = Color(0xFFF3F6FA)
private val TvTextMuted = Color(0xFF94A3B8)

/**
 * Pure 10-foot Android TV interface driven by 5-key D-Pad remote interaction:
 * UP/DOWN = Zap channel / navigate | LEFT/RIGHT = Switch route | OK = Channel/VOD list | MENU = Switch Live/VOD/Sources | BACK = Dismiss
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

    // Memory-tuned Media3 ExoPlayer: small 15s RAM buffer, fast 1.5s start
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

        // Minimal Translucent TV Bottom OSD (Zero buttons, auto-fades out)
        AnimatedVisibility(
            visible = showOsd && !state.showChannelOverlay && !state.showMenuOverlay && !state.showVodBrowser,
            enter = fadeIn(),
            exit = fadeOut(),
            modifier = Modifier.align(Alignment.BottomCenter)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Brush.verticalGradient(listOf(Color.Transparent, Color(0xE6080A0E))))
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

        // Classic 2-Column TV Left Channel Overlay (Press OK in Live mode)
        AnimatedVisibility(
            visible = state.showChannelOverlay,
            enter = fadeIn(),
            exit = fadeOut(),
            modifier = Modifier.align(Alignment.CenterStart)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxHeight()
                    .width(440.dp)
                    .background(TvPanel)
                    .padding(20.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                LazyColumn(modifier = Modifier.width(120.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    items(state.categories) { cat ->
                        TvFocusableRow(
                            text = cat,
                            selected = cat == state.selectedCategory,
                            onClick = { vm.selectCategory(cat) }
                        )
                    }
                }
                LazyColumn(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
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

        // TVBox VOD Search & Browser Overlay (Press Menu -> 影视搜索)
        if (state.showVodBrowser) {
            var query by remember { mutableStateOf(state.vodKeyword) }
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(TvCanvas)
                    .padding(32.dp),
                verticalArrangement = Arrangement.spacedBy(18.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("OpenTV 影视搜索", color = TvTextPrimary, fontSize = 24.sp, fontWeight = FontWeight.SemiBold)
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.CenterVertically) {
                        OutlinedTextField(
                            value = query,
                            onValueChange = { query = it },
                            placeholder = { Text("输入片名全网搜片") },
                            singleLine = true,
                            modifier = Modifier.width(300.dp)
                        )
                        Button(onClick = { vm.searchVod(query) }) { Text("搜索") }
                        OutlinedButton(onClick = { vm.switchMode(TvMode.LIVE) }) { Text("返回直播") }
                    }
                }

                LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    items(state.vodSites) { site ->
                        TvFocusableRow(
                            text = site.name,
                            selected = site.id == state.activeVodSiteId && state.vodKeyword.isEmpty(),
                            onClick = { vm.loadVodSite(site.id) }
                        )
                    }
                }

                if (state.isLoadingVod) {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator(color = Color.White)
                    }
                } else {
                    LazyColumn(verticalArrangement = Arrangement.spacedBy(6.dp), modifier = Modifier.weight(1f)) {
                        items(state.vodItems, key = { "${it.siteName}_${it.vodId}" }) { item ->
                            TvFocusableRow(
                                text = "${item.name}   ·   ${item.remarks}   ·   ${item.siteName}",
                                selected = item.vodId == state.activeVodItem?.vodId,
                                onClick = { vm.playVodItem(item) }
                            )
                        }
                    }
                }
            }
        }

        // Right TV Menu Overlay (Press MENU)
        AnimatedVisibility(
            visible = state.showMenuOverlay,
            enter = fadeIn(),
            exit = fadeOut(),
            modifier = Modifier.align(Alignment.CenterEnd)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxHeight()
                    .width(300.dp)
                    .background(TvPanel)
                    .padding(24.dp),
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

@Composable
private fun TvFocusableRow(text: String, selected: Boolean, onClick: () -> Unit) {
    var focused by remember { mutableStateOf(false) }
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(8.dp))
            .background(
                when {
                    focused -> TvFocusBg
                    selected -> Color(0x26FFFFFF)
                    else -> Color.Transparent
                }
            )
            .border(
                width = if (focused) 2.dp else 0.dp,
                color = if (focused) Color.White else Color.Transparent,
                shape = RoundedCornerShape(8.dp)
            )
            .onFocusChanged { focused = it.isFocused }
            .focusable()
            .clickable(onClick = onClick)
            .padding(horizontal = 14.dp, vertical = 11.dp)
    ) {
        Text(
            text = text,
            color = if (focused) TvFocusText else TvTextPrimary,
            fontSize = 15.sp,
            fontWeight = if (focused || selected) FontWeight.SemiBold else FontWeight.Normal,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}
