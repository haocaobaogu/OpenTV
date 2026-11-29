package com.opentv.app.ui

import android.view.ViewGroup
import androidx.annotation.OptIn
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items as gridItems
import androidx.compose.foundation.lazy.grid.itemsIndexed as gridItemsIndexed
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.media3.common.util.UnstableApi
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.AspectRatioFrameLayout
import androidx.media3.ui.PlayerView
import com.opentv.app.data.TvDiagnostics
import com.opentv.app.model.AspectMode
import com.opentv.app.model.LiveChannel
import com.opentv.app.model.NavTab
import com.opentv.app.model.PlayerUiState
import com.opentv.app.model.VodItem

@Composable
fun OpenTvApp(
    viewModel: OpenTvViewModel,
    onOpenExternalUrl: (String) -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()
    val playerState by viewModel.playerState.collectAsState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(Color(0xFF0A0F1A), TvBgDeep, Color(0xFF05070B))
                )
            )
    ) {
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

            else -> {
                Column(modifier = Modifier.fillMaxSize()) {
                    TvTopNavBar(
                        activeTab = uiState.activeTab,
                        hasUpdate = uiState.updateInfo?.hasUpdate == true,
                        onSelectTab = { viewModel.selectTab(it) }
                    )

                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth()
                    ) {
                        when (uiState.activeTab) {
                            NavTab.LIVE -> LiveLobbyScreen(uiState = uiState, viewModel = viewModel)
                            NavTab.VOD -> VodScreen(uiState = uiState, viewModel = viewModel)
                            NavTab.KTV -> KtvScreen(
                                uiState = uiState,
                                playerState = playerState,
                                viewModel = viewModel
                            )
                            NavTab.SOURCES -> SourcesScreen(uiState = uiState, viewModel = viewModel)
                            NavTab.SETTINGS -> SettingsScreen(
                                uiState = uiState,
                                viewModel = viewModel,
                                onOpenExternalUrl = onOpenExternalUrl
                            )
                        }

                        // VOD Detail Overlay (Apple TV Cinema Sheet)
                        val detailItem = uiState.selectedVodItem
                        if (uiState.activeTab == NavTab.VOD && detailItem != null) {
                            VodDetailOverlay(
                                item = detailItem,
                                onPlayEpisode = { epIdx -> viewModel.playVodEpisode(detailItem, epIdx) },
                                onClose = { viewModel.closeVodDetail() }
                            )
                        }
                    }
                }
            }
        }

        // Global Floating Toast HUD
        TvToastHud(message = uiState.toastMessage)
    }
}

// =============================================================================
// Top Apple TV Navigation Bar
// =============================================================================

@Composable
private fun TvTopNavBar(
    activeTab: NavTab,
    hasUpdate: Boolean,
    onSelectTab: (NavTab) -> Unit
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xB8090D16))
            .padding(horizontal = 36.dp, vertical = 16.dp)
    ) {
        // Brand Wordmark
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(34.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(Color.White)
            ) {
                Text(
                    text = "TV",
                    color = TvBgDeep,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Black
                )
            }
            Spacer(Modifier.width(12.dp))
            Column {
                Text(
                    text = "OpenTV",
                    color = TvTextPrimary,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 0.4.sp
                )
                Text(
                    text = "原生影院大屏 v${TvDiagnostics.APP_VERSION}",
                    color = TvTextSecondary,
                    fontSize = 11.sp
                )
            }
        }

        // 5 Core TV Tabs
        Row(
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            NavTab.entries.forEach { tab ->
                val isSelected = tab == activeTab
                TvFocusCard(
                    onClick = { onSelectTab(tab) },
                    shape = RoundedCornerShape(14.dp),
                    containerColor = if (isSelected) Color.White else Color(0x14FFFFFF),
                    focusedColor = Color.White,
                    selected = isSelected
                ) { isFocused ->
                    val textColor = if (isFocused || isSelected) TvBgDeep else TvTextPrimary
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(horizontal = 18.dp, vertical = 10.dp)
                    ) {
                        Text(
                            text = tab.label,
                            color = textColor,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold,
                            maxLines = 1
                        )
                        if (tab == NavTab.SETTINGS && hasUpdate) {
                            Spacer(Modifier.width(6.dp))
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
        }
    }
}

// =============================================================================
// Tab 1: Live TV Lobby (Layer 1)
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
        if (uiState.selectedCategory == "我的收藏") {
            uiState.channels.filter { it.id in uiState.favoriteChannelIds }
        } else {
            uiState.channels.filter { it.category == uiState.selectedCategory }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 36.dp, vertical = 18.dp)
    ) {
        // Category Strip + Sync Action
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.weight(1f)
            ) {
                items(categories, key = { it }) { cat ->
                    val selected = cat == uiState.selectedCategory
                    TvFocusCard(
                        onClick = { viewModel.selectCategory(cat) },
                        shape = RoundedCornerShape(12.dp),
                        containerColor = if (selected) Color(0xFF1F2D45) else Color(0x14FFFFFF),
                        focusedColor = Color.White,
                        selected = selected
                    ) { isFocused ->
                        Text(
                            text = cat,
                            color = if (isFocused) TvBgDeep else if (selected) Color.White else TvTextSecondary,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 9.dp)
                        )
                    }
                }
            }

            Spacer(Modifier.width(14.dp))

            TvActionButton(
                label = if (uiState.isSyncingLive) "同步中..." else "刷新频道 (${uiState.channels.size})",
                onClick = { viewModel.syncLiveChannels() }
            )
        }

        Spacer(Modifier.height(18.dp))

        if (uiState.isSyncingLive && uiState.channels.isEmpty()) {
            // Borderless silky loading indicator
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    CinemaFluidSpinner(size = 46.dp)
                    Spacer(Modifier.height(14.dp))
                    Text(
                        text = "正在同步高清电视直播源...",
                        color = TvTextPrimary,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        } else if (visibleChannels.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = if (uiState.selectedCategory == "我的收藏") "尚未收藏频道，播放时可一键加入收藏" else "当前分类暂无可用频道",
                    color = TvTextSecondary,
                    fontSize = 15.sp
                )
            }
        } else {
            LazyVerticalGrid(
                columns = GridCells.Fixed(4),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                contentPadding = PaddingValues(bottom = 28.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                gridItems(visibleChannels, key = { it.id }) { channel ->
                    val isFav = channel.id in uiState.favoriteChannelIds
                    val isLastPlayed = uiState.activeLiveChannel?.id == channel.id
                    LiveChannelCard(
                        channel = channel,
                        isFavorite = isFav,
                        isLastPlayed = isLastPlayed,
                        onClick = { viewModel.playLiveChannel(channel, 0) }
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
    onClick: () -> Unit
) {
    TvFocusCard(
        onClick = onClick,
        shape = RoundedCornerShape(18.dp),
        containerColor = TvSurface,
        focusedColor = Color(0xFF1F2B42),
        selected = isLastPlayed,
        modifier = Modifier
            .fillMaxWidth()
            .height(104.dp)
    ) { isFocused ->
        Column(
            verticalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = String.format("%03d", channel.number),
                    color = if (isFocused) TvAccentBlue else TvTextSecondary,
                    fontSize = 12.sp,
                    fontFamily = FontFamily.Monospace,
                    fontWeight = FontWeight.Bold
                )
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (isFavorite) {
                        Text(
                            text = "★",
                            color = Color(0xFFFBBF24),
                            fontSize = 12.sp
                        )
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
                    fontSize = 16.sp,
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
// Fullscreen Live TV Player (Layer 2) + Channel Drawer
// =============================================================================

@Composable
private fun FullscreenLivePlayer(
    uiState: OpenTvUiState,
    playerState: PlayerUiState,
    exoPlayer: ExoPlayer,
    viewModel: OpenTvViewModel
) {
    val activeChannel = uiState.activeLiveChannel

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {
        NativeExoVideoSurface(
            exoPlayer = exoPlayer,
            aspectMode = uiState.settings.aspectMode,
            modifier = Modifier
                .fillMaxSize()
                .clickable { viewModel.revealOsd(4200L) }
        )

        // Completely borderless silky fluid buffering overlay
        CinemaBufferingOverlay(
            visible = playerState.isBuffering && playerState.errorMessage == null,
            title = activeChannel?.name ?: "正在连接直播",
            subtitle = if (activeChannel != null) {
                "线路 ${uiState.activeLiveRouteIdx + 1}/${activeChannel.routes.size}"
            } else "",
            isLive = true
        )

        // Error recovery overlay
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
                        .clip(RoundedCornerShape(24.dp))
                        .background(Color(0xE6111827))
                        .border(1.dp, Color(0x26FFFFFF), RoundedCornerShape(24.dp))
                        .padding(horizontal = 32.dp, vertical = 26.dp)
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
                    Spacer(Modifier.height(18.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        TvActionButton(
                            label = "重试当前线路",
                            primary = true,
                            onClick = {
                                if (activeChannel != null) {
                                    viewModel.playLiveChannel(activeChannel, uiState.activeLiveRouteIdx)
                                }
                            }
                        )
                        if (activeChannel != null && activeChannel.routes.size > 1) {
                            TvActionButton(
                                label = "切换下一线路",
                                onClick = { viewModel.switchLiveRoute(1) }
                            )
                        }
                        TvActionButton(
                            label = "频道列表",
                            onClick = { viewModel.toggleLiveDrawer() }
                        )
                        TvActionButton(
                            label = "返回大厅",
                            onClick = { viewModel.exitFullscreenPlayer() }
                        )
                    }
                }
            }
        }

        // Auto-hiding Apple TV Live OSD Bottom Bar
        AnimatedVisibility(
            visible = uiState.showOsd && !uiState.showLiveDrawer,
            enter = fadeIn(tween(180)),
            exit = fadeOut(tween(240)),
            modifier = Modifier.align(Alignment.BottomCenter)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(Color.Transparent, Color(0xE6050810))
                        )
                    )
                    .padding(horizontal = 42.dp, vertical = 28.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.Bottom,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = activeChannel?.name ?: "电视直播",
                                color = Color.White,
                                fontSize = 26.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(Modifier.width(12.dp))
                            Text(
                                text = playerState.qualityBadge,
                                color = TvAccentEmerald,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(Color(0x2834D399))
                                    .padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                            if (activeChannel != null) {
                                Spacer(Modifier.width(8.dp))
                                Text(
                                    text = "线路 ${uiState.activeLiveRouteIdx + 1}/${activeChannel.routes.size}",
                                    color = Color(0xDDFFFFFF),
                                    fontSize = 12.sp,
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(8.dp))
                                        .background(Color(0x24FFFFFF))
                                        .padding(horizontal = 8.dp, vertical = 3.dp)
                                )
                            }
                        }
                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = "遥控器：↑↓ 换台  ·  ←→ 切换线路  ·  OK 打开频道栏  ·  返回键 回到大厅",
                            color = TvTextSecondary,
                            fontSize = 12.sp
                        )
                    }

                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        if (activeChannel != null) {
                            val isFav = activeChannel.id in uiState.favoriteChannelIds
                            TvActionButton(
                                label = if (isFav) "★ 已收藏" else "☆ 收藏",
                                onClick = { viewModel.toggleFavorite(activeChannel) }
                            )
                        }
                        TvActionButton(
                            label = "比例:${uiState.settings.aspectMode.label}",
                            onClick = { viewModel.cycleAspectMode() }
                        )
                        TvActionButton(
                            label = "频道栏",
                            primary = true,
                            onClick = { viewModel.toggleLiveDrawer() }
                        )
                        TvActionButton(
                            label = "退出全屏",
                            onClick = { viewModel.exitFullscreenPlayer() }
                        )
                    }
                }
            }
        }

        // Slide-in Apple TV Full-Height Channel Drawer
        AnimatedVisibility(
            visible = uiState.showLiveDrawer,
            enter = slideInHorizontally(tween(220)) { -it } + fadeIn(tween(180)),
            exit = slideOutHorizontally(tween(200)) { -it } + fadeOut(tween(160)),
            modifier = Modifier.align(Alignment.CenterStart)
        ) {
            LiveChannelDrawer(uiState = uiState, viewModel = viewModel)
        }
    }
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
        if (uiState.selectedCategory == "我的收藏") {
            uiState.channels.filter { it.id in uiState.favoriteChannelIds }
        } else {
            uiState.channels.filter { it.category == uiState.selectedCategory }
        }
    }

    Row(
        modifier = Modifier
            .fillMaxHeight()
            .width(520.dp)
            .background(Color(0xEB0A0F1A))
            .border(1.dp, Color(0x1CFFFFFF))
            .padding(vertical = 22.dp, horizontal = 18.dp)
    ) {
        // Left Category Rail
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier
                .width(136.dp)
                .fillMaxHeight()
        ) {
            items(categories, key = { it }) { cat ->
                val active = cat == uiState.selectedCategory
                TvFocusCard(
                    onClick = { viewModel.selectCategory(cat) },
                    shape = RoundedCornerShape(12.dp),
                    containerColor = if (active) Color(0xFF1F2D45) else Color.Transparent,
                    focusedColor = Color.White,
                    selected = active,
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

        // Right Channel List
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
                    label = "关闭",
                    onClick = { viewModel.toggleLiveDrawer() }
                )
            }

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(list, key = { it.id }) { ch ->
                    val playing = uiState.activeLiveChannel?.id == ch.id
                    val isFav = ch.id in uiState.favoriteChannelIds
                    TvFocusCard(
                        onClick = { viewModel.playLiveChannel(ch, 0) },
                        shape = RoundedCornerShape(12.dp),
                        containerColor = if (playing) Color(0xFF1D2B42) else Color(0x12FFFFFF),
                        focusedColor = Color.White,
                        selected = playing,
                        modifier = Modifier.fillMaxWidth()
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
                                    color = if (isFocused) Color(0xFFD97706) else Color(0xFFFBBF24),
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
// Tab 2: TVBox Multi-Site VOD
// =============================================================================

@Composable
private fun VodScreen(
    uiState: OpenTvUiState,
    viewModel: OpenTvViewModel
) {
    val hotKeywords = remember { listOf("庆余年", "流浪地球", "周星驰", "狂飙", "动漫") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 36.dp, vertical = 18.dp)
    ) {
        // Site Switcher + Search Input Row
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            uiState.vodSites.forEach { site ->
                val active = site.id == uiState.activeVodSiteId && uiState.vodSearchQuery.isBlank()
                TvFocusCard(
                    onClick = { viewModel.selectVodSite(site) },
                    shape = RoundedCornerShape(12.dp),
                    containerColor = if (active) Color(0xFF1F2D45) else Color(0x14FFFFFF),
                    focusedColor = Color.White,
                    selected = active
                ) { isFocused ->
                    Text(
                        text = site.name,
                        color = if (isFocused) TvBgDeep else Color.White,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 9.dp)
                    )
                }
            }

            Spacer(Modifier.weight(1f))

            // Compact TV Search Input
            Box(
                contentAlignment = Alignment.CenterStart,
                modifier = Modifier
                    .width(240.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color(0x18FFFFFF))
                    .border(1.dp, TvBorderSubtle, RoundedCornerShape(12.dp))
                    .padding(horizontal = 14.dp, vertical = 9.dp)
            ) {
                if (uiState.vodSearchQuery.isEmpty()) {
                    Text(
                        text = "搜索电影、剧集、动漫...",
                        color = TvTextSecondary,
                        fontSize = 13.sp
                    )
                }
                BasicTextField(
                    value = uiState.vodSearchQuery,
                    onValueChange = { viewModel.updateVodSearchQuery(it) },
                    singleLine = true,
                    textStyle = TextStyle(color = Color.White, fontSize = 13.sp),
                    cursorBrush = SolidColor(TvAccentBlue),
                    modifier = Modifier.fillMaxWidth()
                )
            }

            TvActionButton(
                label = "全网搜索",
                primary = true,
                onClick = { viewModel.searchVod(uiState.vodSearchQuery) }
            )
        }

        Spacer(Modifier.height(10.dp))

        // Quick TV Remote Hot Search Chips (zero typing needed!)
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(text = "热搜速达：", color = TvTextSecondary, fontSize = 12.sp)
            hotKeywords.forEach { kw ->
                TvFocusCard(
                    onClick = { viewModel.searchVod(kw) },
                    shape = RoundedCornerShape(10.dp),
                    containerColor = Color(0x10FFFFFF),
                    focusedColor = Color.White
                ) { isFocused ->
                    Text(
                        text = kw,
                        color = if (isFocused) TvBgDeep else Color(0xCCFFFFFF),
                        fontSize = 12.sp,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                    )
                }
            }
        }

        Spacer(Modifier.height(16.dp))

        if (uiState.isLoadingVod) {
            // Borderless silky loading indicator
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    CinemaFluidSpinner(size = 44.dp)
                    Spacer(Modifier.height(12.dp))
                    Text(
                        text = "正在聚合最新高清影视片源...",
                        color = TvTextPrimary,
                        fontSize = 14.sp
                    )
                }
            }
        } else if (uiState.vodItems.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(
                    text = "暂未获取到片源，可尝试切换上方片源站或点击热搜",
                    color = TvTextSecondary,
                    fontSize = 14.sp
                )
            }
        } else {
            LazyVerticalGrid(
                columns = GridCells.Fixed(5),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalArrangement = Arrangement.spacedBy(18.dp),
                contentPadding = PaddingValues(bottom = 28.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                gridItems(uiState.vodItems, key = { it.id }) { item ->
                    VodPosterCard(
                        item = item,
                        onClick = { viewModel.openVodItem(item) }
                    )
                }
            }
        }
    }
}

@Composable
private fun VodPosterCard(
    item: VodItem,
    onClick: () -> Unit
) {
    TvFocusCard(
        onClick = onClick,
        shape = RoundedCornerShape(16.dp),
        containerColor = TvSurface,
        focusedColor = TvSurfaceRaised,
        modifier = Modifier.fillMaxWidth()
    ) { _ ->
        Column(modifier = Modifier.fillMaxWidth()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(0.72f)
            ) {
                TvPosterImage(
                    url = item.posterUrl,
                    title = item.title,
                    modifier = Modifier.fillMaxSize()
                )
                if (item.remarks.isNotBlank()) {
                    Text(
                        text = item.remarks,
                        color = Color.White,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.SemiBold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .padding(8.dp)
                            .clip(RoundedCornerShape(6.dp))
                            .background(Color(0xC8050810))
                            .padding(horizontal = 6.dp, vertical = 2.dp)
                    )
                }
            }
            Column(modifier = Modifier.padding(horizontal = 10.dp, vertical = 10.dp)) {
                Text(
                    text = item.title,
                    color = Color.White,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    text = "${item.siteName} · ${item.episodes.size} 集",
                    color = TvTextSecondary,
                    fontSize = 11.sp,
                    maxLines = 1
                )
            }
        }
    }
}

@Composable
private fun VodDetailOverlay(
    item: VodItem,
    onPlayEpisode: (Int) -> Unit,
    onClose: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xE0060912))
            .padding(horizontal = 56.dp, vertical = 32.dp)
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(28.dp),
            modifier = Modifier
                .fillMaxSize()
                .clip(RoundedCornerShape(24.dp))
                .background(Color(0xFF0E1422))
                .border(1.dp, Color(0x22FFFFFF), RoundedCornerShape(24.dp))
                .padding(28.dp)
        ) {
            TvPosterImage(
                url = item.posterUrl,
                title = item.title,
                modifier = Modifier
                    .width(210.dp)
                    .fillMaxHeight()
                    .clip(RoundedCornerShape(16.dp))
            )

            Column(modifier = Modifier.weight(1f).fillMaxHeight()) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = item.title,
                        color = Color.White,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f)
                    )
                    Spacer(Modifier.width(12.dp))
                    TvActionButton(label = "立即播放", primary = true, onClick = { onPlayEpisode(0) })
                    Spacer(Modifier.width(10.dp))
                    TvActionButton(label = "关闭", onClick = onClose)
                }

                Spacer(Modifier.height(8.dp))
                Text(
                    text = listOf(item.siteName, item.year, item.area, item.typeName, item.remarks)
                        .filter { it.isNotBlank() }
                        .joinToString(" · "),
                    color = TvAccentBlue,
                    fontSize = 13.sp
                )
                if (item.actors.isNotBlank()) {
                    Spacer(Modifier.height(6.dp))
                    Text(
                        text = "主演：${item.actors}",
                        color = TvTextSecondary,
                        fontSize = 12.sp,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                if (item.summary.isNotBlank()) {
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = item.summary,
                        color = Color(0xCCCBD5E1),
                        fontSize = 13.sp,
                        lineHeight = 19.sp,
                        maxLines = 3,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                Spacer(Modifier.height(16.dp))
                Text(
                    text = "选集列表 (${item.episodes.size})",
                    color = Color.White,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(Modifier.height(10.dp))

                LazyVerticalGrid(
                    columns = GridCells.Fixed(5),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    gridItemsIndexed(item.episodes) { idx, ep ->
                        TvFocusCard(
                            onClick = { onPlayEpisode(idx) },
                            shape = RoundedCornerShape(10.dp),
                            containerColor = Color(0x16FFFFFF),
                            focusedColor = Color.White
                        ) { isFocused ->
                            Text(
                                text = ep.name,
                                color = if (isFocused) TvBgDeep else Color.White,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                textAlign = TextAlign.Center,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 8.dp, vertical = 10.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

// =============================================================================
// Fullscreen VOD Player + Episode Drawer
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

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {
        NativeExoVideoSurface(
            exoPlayer = exoPlayer,
            aspectMode = uiState.settings.aspectMode,
            modifier = Modifier
                .fillMaxSize()
                .clickable { viewModel.revealOsd(4500L) }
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
                        .clip(RoundedCornerShape(24.dp))
                        .background(Color(0xE6111827))
                        .border(1.dp, Color(0x26FFFFFF), RoundedCornerShape(24.dp))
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
                    Spacer(Modifier.height(16.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        TvActionButton(
                            label = "重试",
                            primary = true,
                            onClick = {
                                if (item != null) viewModel.playVodEpisode(item, uiState.activeVodEpisodeIdx)
                            }
                        )
                        TvActionButton(
                            label = "选集",
                            onClick = { viewModel.toggleVodEpisodeDrawer() }
                        )
                        TvActionButton(
                            label = "返回",
                            onClick = { viewModel.exitFullscreenPlayer() }
                        )
                    }
                }
            }
        }

        // Auto-hiding VOD Control Dock
        AnimatedVisibility(
            visible = uiState.showOsd && !uiState.showVodEpisodeDrawer,
            enter = fadeIn(tween(180)),
            exit = fadeOut(tween(240)),
            modifier = Modifier.align(Alignment.BottomCenter)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(Color.Transparent, Color(0xEA050810))
                        )
                    )
                    .padding(horizontal = 42.dp, vertical = 26.dp)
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

                // Cinema Progress Track
                val progress = if (playerState.durationMs > 0L) {
                    (playerState.currentPositionMs.toFloat() / playerState.durationMs.toFloat()).coerceIn(0f, 1f)
                } else 0f
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(5.dp)
                        .clip(RoundedCornerShape(4.dp))
                        .background(Color(0x2EFFFFFF))
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxHeight()
                            .fillMaxWidth(progress)
                            .clip(RoundedCornerShape(4.dp))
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
                        onClick = { viewModel.playerController.togglePlayPause() }
                    )
                    TvActionButton(
                        label = "-15s",
                        onClick = { viewModel.playerController.seekBy(-15_000L) }
                    )
                    TvActionButton(
                        label = "+15s",
                        onClick = { viewModel.playerController.seekBy(15_000L) }
                    )
                    TvActionButton(
                        label = "倍速 ${uiState.settings.playbackRate}x",
                        onClick = { viewModel.cyclePlaybackRate() }
                    )
                    TvActionButton(
                        label = "比例:${uiState.settings.aspectMode.label}",
                        onClick = { viewModel.cycleAspectMode() }
                    )
                    TvActionButton(
                        label = "选集 (${item?.episodes?.size ?: 0})",
                        onClick = { viewModel.toggleVodEpisodeDrawer() }
                    )
                    Spacer(Modifier.weight(1f))
                    TvActionButton(
                        label = "退出播放",
                        onClick = { viewModel.exitFullscreenPlayer() }
                    )
                }
            }
        }

        // Slide-in Episode Picker Drawer
        AnimatedVisibility(
            visible = uiState.showVodEpisodeDrawer && item != null,
            enter = slideInHorizontally(tween(220)) { it } + fadeIn(tween(180)),
            exit = slideOutHorizontally(tween(200)) { it } + fadeOut(tween(160)),
            modifier = Modifier.align(Alignment.CenterEnd)
        ) {
            if (item != null) {
                Column(
                    modifier = Modifier
                        .fillMaxHeight()
                        .width(340.dp)
                        .background(Color(0xEB0A0F1A))
                        .border(1.dp, Color(0x1CFFFFFF))
                        .padding(22.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "选集 (${item.episodes.size})",
                            color = Color.White,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                        TvActionButton(label = "关闭", onClick = { viewModel.toggleVodEpisodeDrawer() })
                    }
                    Spacer(Modifier.height(14.dp))
                    LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.fillMaxSize()
                    ) {
                        itemsIndexed(item.episodes) { idx, episode ->
                            val selected = idx == uiState.activeVodEpisodeIdx
                            TvFocusCard(
                                onClick = { viewModel.playVodEpisode(item, idx) },
                                shape = RoundedCornerShape(12.dp),
                                containerColor = if (selected) Color(0xFF1F2D45) else Color(0x14FFFFFF),
                                focusedColor = Color.White,
                                selected = selected,
                                modifier = Modifier.fillMaxWidth()
                            ) { isFocused ->
                                Text(
                                    text = episode.name,
                                    color = if (isFocused) TvBgDeep else Color.White,
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 11.dp)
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
// Tab 3: Family KTV Stage (Synced LRC Lyrics)
// =============================================================================

@Composable
private fun KtvScreen(
    uiState: OpenTvUiState,
    playerState: PlayerUiState,
    viewModel: OpenTvViewModel
) {
    val singers = remember { listOf("周杰伦", "林俊杰", "陈奕迅", "邓紫棋", "王菲", "五月天") }
    val lyricListState = rememberLazyListState()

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

    LaunchedEffect(activeLyricIndex) {
        if (activeLyricIndex >= 0 && uiState.ktvLyrics.isNotEmpty()) {
            lyricListState.animateScrollToItem((activeLyricIndex - 2).coerceAtLeast(0))
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 36.dp, vertical = 18.dp)
    ) {
        // Search & Quick Singer Row
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Box(
                contentAlignment = Alignment.CenterStart,
                modifier = Modifier
                    .width(260.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color(0x18FFFFFF))
                    .border(1.dp, TvBorderSubtle, RoundedCornerShape(12.dp))
                    .padding(horizontal = 14.dp, vertical = 9.dp)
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
                    modifier = Modifier.fillMaxWidth()
                )
            }
            TvActionButton(
                label = if (uiState.isSearchingKtv) "搜索中..." else "点歌搜索",
                primary = true,
                onClick = { viewModel.searchKtv(uiState.ktvQuery) }
            )
            Spacer(Modifier.width(8.dp))
            singers.forEach { singer ->
                TvFocusCard(
                    onClick = { viewModel.searchKtv(singer) },
                    shape = RoundedCornerShape(10.dp),
                    containerColor = Color(0x12FFFFFF),
                    focusedColor = Color.White
                ) { isFocused ->
                    Text(
                        text = singer,
                        color = if (isFocused) TvBgDeep else Color(0xDDFFFFFF),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp)
                    )
                }
            }
        }

        Spacer(Modifier.height(18.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(24.dp),
            modifier = Modifier.weight(1f).fillMaxWidth()
        ) {
            // Left Song List
            Column(modifier = Modifier.weight(0.45f).fillMaxHeight()) {
                Text(
                    text = "歌曲列表 (${uiState.ktvSongs.size})",
                    color = TvTextSecondary,
                    fontSize = 12.sp,
                    modifier = Modifier.padding(bottom = 10.dp)
                )
                if (uiState.isSearchingKtv) {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        CinemaFluidSpinner(size = 38.dp)
                    }
                } else {
                    LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.fillMaxSize()
                    ) {
                        items(uiState.ktvSongs, key = { it.id }) { song ->
                            val active = uiState.activeKtvSong?.id == song.id
                            TvFocusCard(
                                onClick = { viewModel.playKtvSong(song) },
                                shape = RoundedCornerShape(14.dp),
                                containerColor = if (active) Color(0xFF1F2D45) else TvSurface,
                                focusedColor = Color.White,
                                selected = active,
                                modifier = Modifier.fillMaxWidth()
                            ) { isFocused ->
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 16.dp, vertical = 12.dp)
                                ) {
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
                                    Text(
                                        text = if (active) "演唱中" else "点唱",
                                        color = if (isFocused) TvBgDeep else TvAccentBlue,
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Right Live Lyrics Stage
            Column(
                modifier = Modifier
                    .weight(0.55f)
                    .fillMaxHeight()
                    .clip(RoundedCornerShape(24.dp))
                    .background(Color(0xFF0E1422))
                    .border(1.dp, TvBorderSubtle, RoundedCornerShape(24.dp))
                    .padding(24.dp)
            ) {
                val activeSong = uiState.activeKtvSong
                if (activeSong == null) {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = "家庭 KTV 歌词舞台",
                                color = Color.White,
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(Modifier.height(6.dp))
                            Text(
                                text = "在左侧选择任意歌曲即可开始客厅大屏同步歌词欢唱",
                                color = TvTextSecondary,
                                fontSize = 13.sp
                            )
                        }
                    }
                } else {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = activeSong.title,
                                color = Color.White,
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = "${activeSong.artist} · ${formatDurationMs(playerState.currentPositionMs)} / ${formatDurationMs(playerState.durationMs)}",
                                color = TvAccentBlue,
                                fontSize = 12.sp,
                                fontFamily = FontFamily.Monospace
                            )
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            TvActionButton(
                                label = if (playerState.isPlaying) "暂停" else "继续",
                                primary = true,
                                onClick = { viewModel.playerController.togglePlayPause() }
                            )
                            TvActionButton(
                                label = "停止",
                                onClick = { viewModel.stopKtv() }
                            )
                        }
                    }

                    Spacer(Modifier.height(18.dp))

                    if (uiState.ktvLyrics.isEmpty()) {
                        Box(modifier = Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                            Text(
                                text = "纯音乐或暂无同步歌词 · 正在高清播放中",
                                color = TvTextSecondary,
                                fontSize = 15.sp
                            )
                        }
                    } else {
                        LazyColumn(
                            state = lyricListState,
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                            contentPadding = PaddingValues(vertical = 28.dp),
                            modifier = Modifier.weight(1f).fillMaxWidth()
                        ) {
                            itemsIndexed(uiState.ktvLyrics) { idx, line ->
                                val isCurrent = idx == activeLyricIndex
                                Text(
                                    text = line.text,
                                    color = if (isCurrent) Color.White else Color(0x66CBD5E1),
                                    fontSize = if (isCurrent) 22.sp else 15.sp,
                                    fontWeight = if (isCurrent) FontWeight.Bold else FontWeight.Normal,
                                    textAlign = TextAlign.Center,
                                    modifier = Modifier.fillMaxWidth()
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
// Tab 4: Live Source Warehouse
// =============================================================================

@Composable
private fun SourcesScreen(
    uiState: OpenTvUiState,
    viewModel: OpenTvViewModel
) {
    var customName by remember { mutableStateOf("") }
    var customUrl by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 36.dp, vertical = 18.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column {
                Text(
                    text = "直播线路与电视源仓库",
                    color = Color.White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "内置多套国内高速镜像直播源，并支持手动导入 M3U / TXT 自定义源",
                    color = TvTextSecondary,
                    fontSize = 12.sp
                )
            }
            TvActionButton(
                label = if (uiState.isSyncingLive) "正在同步..." else "立即同步全部直播源",
                primary = true,
                onClick = { viewModel.syncLiveChannels() }
            )
        }

        Spacer(Modifier.height(16.dp))

        // Add Custom Source Bar
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
                .background(TvSurface)
                .border(1.dp, TvBorderSubtle, RoundedCornerShape(16.dp))
                .padding(14.dp)
        ) {
            Box(
                contentAlignment = Alignment.CenterStart,
                modifier = Modifier
                    .width(180.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(Color(0x16FFFFFF))
                    .padding(horizontal = 12.dp, vertical = 9.dp)
            ) {
                if (customName.isEmpty()) Text("自定义源名称", color = TvTextSecondary, fontSize = 12.sp)
                BasicTextField(
                    value = customName,
                    onValueChange = { customName = it },
                    singleLine = true,
                    textStyle = TextStyle(color = Color.White, fontSize = 13.sp),
                    cursorBrush = SolidColor(TvAccentBlue),
                    modifier = Modifier.fillMaxWidth()
                )
            }

            Box(
                contentAlignment = Alignment.CenterStart,
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(10.dp))
                    .background(Color(0x16FFFFFF))
                    .padding(horizontal = 12.dp, vertical = 9.dp)
            ) {
                if (customUrl.isEmpty()) Text("输入 http:// 或 https:// 结尾的 .m3u / .txt 地址", color = TvTextSecondary, fontSize = 12.sp)
                BasicTextField(
                    value = customUrl,
                    onValueChange = { customUrl = it },
                    singleLine = true,
                    textStyle = TextStyle(color = Color.White, fontSize = 13.sp),
                    cursorBrush = SolidColor(TvAccentBlue),
                    modifier = Modifier.fillMaxWidth()
                )
            }

            TvActionButton(
                label = "添加并同步",
                onClick = {
                    viewModel.addCustomLiveSource(customName, customUrl)
                    customName = ""
                    customUrl = ""
                }
            )
        }

        Spacer(Modifier.height(16.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier.weight(1f).fillMaxWidth()
        ) {
            items(uiState.liveSources, key = { it.id }) { src ->
                TvFocusCard(
                    onClick = { viewModel.toggleLiveSource(src.id) },
                    shape = RoundedCornerShape(16.dp),
                    containerColor = TvSurface,
                    focusedColor = TvSurfaceRaised,
                    selected = src.enabled,
                    modifier = Modifier.fillMaxWidth()
                ) { _ ->
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp, vertical = 14.dp)
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = src.name,
                                    color = Color.White,
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.SemiBold
                                )
                                if (src.lastCount > 0) {
                                    Spacer(Modifier.width(10.dp))
                                    Text(
                                        text = "${src.lastCount} 频道",
                                        color = TvAccentEmerald,
                                        fontSize = 11.sp
                                    )
                                }
                            }
                            Spacer(Modifier.height(3.dp))
                            Text(
                                text = src.description,
                                color = TvTextSecondary,
                                fontSize = 12.sp,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = src.url,
                                color = Color(0x8894A3B8),
                                fontSize = 11.sp,
                                fontFamily = FontFamily.Monospace,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }

                        Spacer(Modifier.width(16.dp))

                        Text(
                            text = if (src.enabled) "已启用" else "已停用",
                            color = if (src.enabled) TvBgDeep else TvTextSecondary,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier
                                .clip(RoundedCornerShape(10.dp))
                                .background(if (src.enabled) Color.White else Color(0x18FFFFFF))
                                .padding(horizontal = 14.dp, vertical = 6.dp)
                        )
                    }
                }
            }
        }
    }
}

// =============================================================================
// Tab 5: System Settings, Child Lock, Updates & Hardware Diagnostics
// =============================================================================

@Composable
private fun SettingsScreen(
    uiState: OpenTvUiState,
    viewModel: OpenTvViewModel,
    onOpenExternalUrl: (String) -> Unit
) {
    val s = uiState.settings
    val diag = uiState.diagnostics
    val upd = uiState.updateInfo

    Column(
        verticalArrangement = Arrangement.spacedBy(16.dp),
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 36.dp, vertical = 18.dp)
    ) {
        // Section 1: Playback & Quality
        SettingsGroupCard(title = "播放与画质控制") {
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
                title = "点播剧集自动连播下一集",
                subtitle = "电视剧、动漫本集播放完毕后无缝续播下一集",
                enabled = s.autoPlayNextEpisode,
                onToggle = { viewModel.updateSettings(s.copy(autoPlayNextEpisode = !s.autoPlayNextEpisode)) }
            )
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

        // Section 2: Child Lock
        SettingsGroupCard(title = "家长护眼定时与儿童锁（默认密码 1234）") {
            val timerLabel = if (uiState.childLock.lockDeadlineMs != null) {
                "已开启 ${uiState.childLock.timerMinutes} 分钟护眼定时"
            } else "当前未开启定时锁屏"
            Text(text = timerLabel, color = TvTextSecondary, fontSize = 12.sp)
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                TvActionButton(label = "30 分钟定时", onClick = { viewModel.startChildLockTimer(30) })
                TvActionButton(label = "45 分钟定时", onClick = { viewModel.startChildLockTimer(45) })
                TvActionButton(label = "60 分钟定时", onClick = { viewModel.startChildLockTimer(60) })
                TvActionButton(label = "关闭定时", onClick = { viewModel.startChildLockTimer(0) })
                TvActionButton(label = "立即进入儿童锁", primary = true, onClick = { viewModel.lockChildScreenNow() })
            }
        }

        // Section 3: Update & Hardware Self-Check + LAN Log Diagnostics
        SettingsGroupCard(title = "系统更新 · 本机硬解自检 · 局域网诊断日志") {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "当前版本：OpenTV v${TvDiagnostics.APP_VERSION}（纯原生 Jetpack Compose 架构）",
                        color = Color.White,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        text = when {
                            upd?.hasUpdate == true -> "发现新版本 v${upd.latestVersion}：${upd.releaseNotes.take(90)}"
                            upd != null -> "已是最新版本（独立 version.json 国内镜像加速检测）"
                            else -> "点击右侧按钮通过国内镜像秒速检测新版本"
                        },
                        color = if (upd?.hasUpdate == true) TvAccentBlue else TvTextSecondary,
                        fontSize = 12.sp
                    )
                }
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    TvActionButton(
                        label = if (uiState.checkingUpdate) "检查中..." else "立即检查更新",
                        onClick = { viewModel.checkForUpdate(silent = false) }
                    )
                    if (upd?.hasUpdate == true && upd.downloadUrl.isNotBlank()) {
                        TvActionButton(
                            label = "下载 v${upd.latestVersion} APK",
                            primary = true,
                            onClick = { onOpenExternalUrl(upd.downloadUrl) }
                        )
                    }
                }
            }

            if (diag != null) {
                Spacer(Modifier.height(6.dp))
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

                // 4-Column Hardware Codec Self-Check Cards
                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    diag.codecs.forEach { codec ->
                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(14.dp))
                                .background(Color(0x12FFFFFF))
                                .padding(horizontal = 14.dp, vertical = 12.dp)
                        ) {
                            Text(
                                text = codec.name,
                                color = Color.White,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                            Spacer(Modifier.height(3.dp))
                            Text(
                                text = if (codec.hardware) "硬件解码 · ${codec.maxResolution}" else "软解 / 未支持",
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
                            .clip(RoundedCornerShape(14.dp))
                            .background(Color(0x10FFFFFF))
                            .padding(horizontal = 16.dp, vertical = 12.dp)
                    ) {
                        Text(
                            text = "同一 Wi-Fi 下手机或电脑浏览器打开以下地址即可查看电视实时排障日志：",
                            color = TvTextSecondary,
                            fontSize = 12.sp
                        )
                        Spacer(Modifier.height(3.dp))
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

        // Section 4: Data Maintenance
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

        Spacer(Modifier.height(16.dp))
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
            .clip(RoundedCornerShape(22.dp))
            .background(TvSurface)
            .border(1.dp, TvBorderSubtle, RoundedCornerShape(22.dp))
            .padding(22.dp)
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
        shape = RoundedCornerShape(14.dp),
        containerColor = Color(0x0EFFFFFF),
        focusedColor = Color(0xFF1F2B42),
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
                    .clip(RoundedCornerShape(10.dp))
                    .background(if (enabled) TvAccentEmerald else Color(0x18FFFFFF))
                    .padding(horizontal = 12.dp, vertical = 5.dp)
            )
        }
    }
}

// =============================================================================
// Hardware Media3 PlayerView Surface & Utilities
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
