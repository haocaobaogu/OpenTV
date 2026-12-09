package com.opentv.app.ui.drama

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.focusable
import androidx.compose.foundation.pager.VerticalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.foundation.gestures.detectTapGestures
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.FavoriteBorder
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusProperties
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.onPreviewKeyEvent
import androidx.compose.ui.input.key.type
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import com.opentv.app.core.drama.DramaChannel
import com.opentv.app.core.drama.DramaEpisode
import com.opentv.app.core.drama.DramaItem
import com.opentv.app.core.drama.DramaWatchRecord
import com.opentv.app.model.PlayerUiState
import com.opentv.app.model.VodFeedbackKind
import com.opentv.app.ui.CinemaFluidSpinner
import com.opentv.app.ui.LocalContentFocusRequester
import com.opentv.app.ui.LocalTvMetrics
import com.opentv.app.ui.OpenTvUiState
import com.opentv.app.ui.OpenTvViewModel
import com.opentv.app.ui.Shape10
import com.opentv.app.ui.Shape12
import com.opentv.app.ui.Shape14
import com.opentv.app.ui.Shape16
import com.opentv.app.ui.Shape18
import com.opentv.app.ui.TvAccentAmber
import com.opentv.app.ui.TvAccentBlue
import com.opentv.app.ui.TvAccentRose
import com.opentv.app.ui.TvActionButton
import com.opentv.app.ui.TvBackButton
import com.opentv.app.ui.TvBgDeep
import com.opentv.app.ui.TvBorderSubtle
import com.opentv.app.ui.TvFadeOverlay
import com.opentv.app.ui.TvFocusCard
import com.opentv.app.ui.TvGlassBorder
import com.opentv.app.ui.TvGlassBrush
import com.opentv.app.ui.TvImmersiveSeekBar
import com.opentv.app.ui.TvPosterImage
import com.opentv.app.ui.TvSlideDrawerContainer
import com.opentv.app.ui.TvTextPrimary
import com.opentv.app.ui.TvTextSecondary
import com.opentv.app.ui.TvToolbarPillButton
import com.opentv.app.ui.icons.AspectRatio
import com.opentv.app.ui.icons.FastForward
import com.opentv.app.ui.icons.HighQuality
import com.opentv.app.ui.icons.Pause
import com.opentv.app.ui.icons.SkipNext
import com.opentv.app.ui.icons.SkipPrevious
import com.opentv.app.ui.input.LocalInteractionMode
import com.opentv.app.ui.player.PlayerTouchGestureLayer
import com.opentv.app.ui.icons.Speed
import com.opentv.app.ui.icons.VideoLibrary

import java.util.Locale
import kotlinx.coroutines.launch
import kotlin.math.abs

private const val DRAMA_EPISODE_CHUNK_SIZE = 20

@Composable
fun DramaLobbyScreen(
    uiState: OpenTvUiState,
    viewModel: OpenTvViewModel
) {
    val metrics = LocalTvMetrics.current
    val dramaState = uiState.drama
    val contentFocus = LocalContentFocusRequester.current ?: remember { FocusRequester() }
    val gridFocus = remember { FocusRequester() }
    val gridState = rememberLazyGridState()

    val isSearchMode = dramaState.submittedQuery.isNotBlank()
    val isHistoryTab = !isSearchMode && dramaState.activeChannelLabel == "历史"
    val historyItems = remember(dramaState.watchRecords) {
        dramaState.watchRecords.map { it.toDramaItem() }
    }
    val displayItems = when {
        isSearchMode -> dramaState.searchResults
        isHistoryTab -> historyItems
        else -> dramaState.items
    }
    val isBusy = when {
        isSearchMode -> dramaState.isSearching
        isHistoryTab -> false
        else -> dramaState.isLoading
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = metrics.headerHeight + 8.dp, start = metrics.horizontalPadding, end = metrics.horizontalPadding)
    ) {
        if (isSearchMode) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 14.dp)
            ) {
                Text(
                    text = "短剧搜索「${dramaState.submittedQuery}」",
                    color = TvTextPrimary,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "共 ${displayItems.size} 部",
                    color = TvTextSecondary,
                    fontSize = 13.sp
                )
                Spacer(Modifier.weight(1f))
                TvFocusCard(
                    onClick = { viewModel.clearDramaSearch() },
                    onFocused = { viewModel.focusDramaItem(null) },
                    shape = CircleShape,
                    containerColor = Color(0x1EFFFFFF),
                    focusedColor = Color.White,
                    modifier = Modifier.focusRequester(contentFocus)
                ) { isFocused ->
                    Text(
                        text = "返回频道列表",
                        color = if (isFocused) TvBgDeep else TvTextPrimary,
                        fontSize = 12.5.sp,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp)
                    )
                }
            }
        } else {
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 14.dp)
            ) {
                items(DramaChannel.ALL, key = { it.label }) { ch ->
                    val selected = ch.label == dramaState.activeChannelLabel
                    val isFirst = ch == DramaChannel.ALL.first()
                    TvFocusCard(
                        onClick = { viewModel.selectDramaChannel(ch.label) },
                        onFocused = { viewModel.focusDramaItem(null) },
                        shape = CircleShape,
                        selected = selected,
                        containerColor = if (selected) TvAccentRose.copy(alpha = 0.24f) else Color(0x14FFFFFF),
                        focusedColor = Color.White,
                        focusScale = 1.04f,
                        modifier = Modifier
                            .then(if (isFirst) Modifier.focusRequester(contentFocus) else Modifier)
                            .onPreviewKeyEvent { ev ->
                                if (ev.type == KeyEventType.KeyDown) {
                                    when (ev.key) {
                                        Key.DirectionUp -> {
                                            viewModel.requestTopNavFocus()
                                            true
                                        }
                                        Key.DirectionDown -> {
                                            runCatching { gridFocus.requestFocus() }
                                            true
                                        }
                                        else -> false
                                    }
                                } else false
                            }
                    ) { isFocused ->
                        Text(
                            text = ch.label,
                            color = when {
                                isFocused -> TvBgDeep
                                selected -> Color.White
                                else -> TvTextSecondary
                            },
                            fontSize = 13.5.sp,
                            fontWeight = if (selected || isFocused) FontWeight.SemiBold else FontWeight.Medium,
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                        )
                    }
                }

                item {
                    Spacer(Modifier.width(8.dp))
                }

                item {
                    TvFocusCard(
                        onClick = { viewModel.refreshDramas() },
                        onFocused = { viewModel.focusDramaItem(null) },
                        shape = CircleShape,
                        containerColor = Color(0x14FFFFFF),
                        focusedColor = Color.White,
                        focusScale = 1.04f
                    ) { isFocused ->
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(5.dp),
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Refresh,
                                contentDescription = "刷新",
                                tint = if (isFocused) TvBgDeep else TvTextSecondary,
                                modifier = Modifier.size(15.dp)
                            )
                            Text(
                                text = "刷新",
                                color = if (isFocused) TvBgDeep else TvTextSecondary,
                                fontSize = 12.5.sp,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }
                }
            }
        }

        Box(modifier = Modifier.weight(1f).fillMaxWidth()) {
            when {
                isBusy && displayItems.isEmpty() -> {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center,
                        modifier = Modifier.fillMaxSize()
                    ) {
                        CinemaFluidSpinner(
                            size = 42.dp,
                            accentColor = TvAccentRose
                        )
                        Spacer(Modifier.height(14.dp))
                        Text(
                            text = if (isSearchMode) "正在检索短剧资源..." else "正在加载短剧列表...",
                            color = TvTextSecondary,
                            fontSize = 14.sp
                        )
                    }
                }

                displayItems.isEmpty() -> {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center,
                        modifier = Modifier.fillMaxSize()
                    ) {
                        Text(
                            text = when {
                                isHistoryTab -> "暂无短剧观看记录"
                                else -> dramaState.errorMessage ?: "暂无短剧内容"
                            },
                            color = TvTextPrimary,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                        Spacer(Modifier.height(14.dp))
                        TvActionButton(
                            label = when {
                                isHistoryTab -> "去看看推荐"
                                isSearchMode -> "返回频道"
                                else -> "重新加载"
                            },
                            primary = true,
                            onClick = {
                                when {
                                    isHistoryTab -> viewModel.selectDramaChannel("推荐")
                                    isSearchMode -> viewModel.clearDramaSearch()
                                    else -> viewModel.refreshDramas()
                                }
                            },
                            modifier = Modifier.focusRequester(gridFocus)
                        )
                    }
                }

                else -> {
                    val gridColumns = 7
                    Box(modifier = Modifier.fillMaxSize()) {
                        LazyVerticalGrid(
                            state = gridState,
                            columns = GridCells.Fixed(gridColumns),
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            verticalArrangement = Arrangement.spacedBy(14.dp),
                            contentPadding = PaddingValues(top = 4.dp, bottom = 36.dp),
                            modifier = Modifier.fillMaxSize()
                        ) {
                        if (isHistoryTab) {
                            item(span = { GridItemSpan(gridColumns) }) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(bottom = 4.dp)
                                ) {
                                    Text(
                                        text = "观看历史 (${dramaState.watchRecords.size})",
                                        color = TvTextPrimary,
                                        fontSize = 15.sp,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                    TvFocusCard(
                                        onClick = { viewModel.clearDramaHistory() },
                                        onFocused = { viewModel.focusDramaItem(null) },
                                        shape = CircleShape,
                                        containerColor = Color(0x18FFFFFF),
                                        focusedColor = Color.White
                                    ) { isFocused ->
                                        Text(
                                            text = "清空历史",
                                            color = if (isFocused) TvBgDeep else TvTextSecondary,
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.Medium,
                                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                        )
                                    }
                                }
                            }
                        } else if (!isSearchMode && dramaState.activeChannelLabel == "推荐" && dramaState.watchRecords.isNotEmpty()) {
                            item(span = { GridItemSpan(gridColumns) }) {
                                DramaRecentHistoryStrip(
                                    records = dramaState.watchRecords.take(10),
                                    onFocused = { rec ->
                                        viewModel.focusDramaItem(rec.toDramaItem())
                                    },
                                    onResume = { rec ->
                                        viewModel.playDramaEpisode(rec.toDramaItem(), rec.episodeIdx)
                                    }
                                )
                            }
                        }

                        itemsIndexed(
                            items = displayItems,
                            key = { idx, item -> "${item.id}_$idx" }
                        ) { idx, item ->
                            val watchedEpIdx = dramaState.watchHistory[item.id]
                            val isBottomRow = idx >= (displayItems.size - gridColumns).coerceAtLeast(0)
                            val cardModifier = Modifier
                                .then(if (idx == 0) Modifier.focusRequester(gridFocus) else Modifier)
                                .then(
                                    if (isBottomRow) {
                                        Modifier.onPreviewKeyEvent { ev ->
                                            if (ev.type == KeyEventType.KeyDown &&
                                                ev.key == Key.DirectionDown &&
                                                !isHistoryTab &&
                                                dramaState.hasMore &&
                                                !dramaState.isLoadingMore
                                            ) {
                                                viewModel.loadMoreDramas()
                                            }
                                            false
                                        }
                                    } else {
                                        Modifier
                                    }
                                )
                            DramaPosterCard(
                                item = item,
                                watchedEpIdx = watchedEpIdx,
                                isFavorite = item.id in dramaState.favoriteIds,
                                onClick = {
                                    if (isHistoryTab && watchedEpIdx != null) {
                                        viewModel.playDramaEpisode(item, watchedEpIdx)
                                    } else {
                                        viewModel.openDramaDetail(item)
                                    }
                                },
                                onFocused = {
                                    viewModel.focusDramaItem(item)
                                    if (!isHistoryTab && idx >= displayItems.size - gridColumns && dramaState.hasMore && !dramaState.isLoadingMore) {
                                        viewModel.loadMoreDramas()
                                    }
                                },
                                modifier = cardModifier
                            )
                        }

                        if (!isHistoryTab && dramaState.hasMore && !dramaState.isLoadingMore) {
                            item(span = { GridItemSpan(gridColumns) }) {
                                Box(
                                    contentAlignment = Alignment.Center,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 8.dp)
                                ) {
                                    TvActionButton(
                                        label = "加载更多短剧",
                                        onClick = { viewModel.loadMoreDramas() },
                                        modifier = Modifier.onFocusChanged {
                                            if (it.isFocused) viewModel.focusDramaItem(null)
                                        }
                                    )
                                }
                            }
                        }
                        }

                        androidx.compose.animation.AnimatedVisibility(
                            visible = !isHistoryTab && dramaState.isLoadingMore,
                            enter = fadeIn(tween(200, easing = FastOutSlowInEasing)) +
                                slideInVertically(tween(220, easing = FastOutSlowInEasing)) { it / 2 },
                            exit = fadeOut(tween(160)) +
                                slideOutVertically(tween(160)) { it / 2 },
                            modifier = Modifier
                                .align(Alignment.BottomCenter)
                                .padding(bottom = 20.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                modifier = Modifier
                                    .clip(CircleShape)
                                    .background(Color(0xEE0B111E))
                                    .border(1.dp, TvAccentRose.copy(alpha = 0.50f), CircleShape)
                                    .padding(horizontal = 20.dp, vertical = 10.dp)
                            ) {
                                CinemaFluidSpinner(
                                    size = 16.dp,
                                    accentColor = TvAccentRose
                                )
                                Text(
                                    text = "正在加载更多短剧...",
                                    color = Color.White,
                                    fontSize = 13.sp,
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

@Composable
private fun DramaPosterCard(
    item: DramaItem,
    watchedEpIdx: Int?,
    isFavorite: Boolean = false,
    onClick: () -> Unit,
    onFocused: () -> Unit,
    modifier: Modifier = Modifier
) {
    val cardShape = RoundedCornerShape(10.dp)
    TvFocusCard(
        onClick = onClick,
        onFocused = onFocused,
        shape = cardShape,
        containerColor = Color(0xFF0E1525),
        focusedColor = Color(0xFF17223B),
        focusScale = 1.045f,
        modifier = modifier.fillMaxWidth()
    ) { isFocused ->
        Column(modifier = Modifier.fillMaxWidth()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(0.72f)
                    .clip(RoundedCornerShape(topStart = 10.dp, topEnd = 10.dp))
            ) {
                TvPosterImage(
                    url = item.coverUrl,
                    title = item.title,
                    maxDim = 320,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(42.dp)
                        .align(Alignment.BottomCenter)
                        .background(
                            Brush.verticalGradient(
                                listOf(Color.Transparent, Color(0xD9060912))
                            )
                        )
                )

                Row(
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(6.dp)
                ) {
                    val badge = item.kind.ifBlank { "短剧" }
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(5.dp))
                            .background(TvAccentRose.copy(alpha = 0.88f))
                            .padding(horizontal = 5.dp, vertical = 1.5.dp)
                    ) {
                        Text(
                            text = badge,
                            color = Color.White,
                            fontSize = 9.5.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    if (watchedEpIdx != null) {
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(5.dp))
                                .background(Color(0xCC0F172A))
                                .border(0.8.dp, TvAccentAmber.copy(alpha = 0.65f), RoundedCornerShape(5.dp))
                                .padding(horizontal = 5.dp, vertical = 1.5.dp)
                        ) {
                            Text(
                                text = "看到第${watchedEpIdx + 1}集",
                                color = TvAccentAmber,
                                fontSize = 9.5.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                }

                if (isFavorite) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(6.dp)
                            .size(22.dp)
                            .clip(CircleShape)
                            .background(Color(0xB8050810))
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Favorite,
                            contentDescription = "已收藏",
                            tint = Color(0xFFFF453A),
                            modifier = Modifier.size(12.dp)
                        )
                    }
                }

                if (item.episodeCount > 0) {
                    Box(
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .padding(6.dp)
                            .clip(RoundedCornerShape(5.dp))
                            .background(Color(0xB8050810))
                            .padding(horizontal = 5.dp, vertical = 1.5.dp)
                    ) {
                        Text(
                            text = "全${item.episodeCount}集",
                            color = Color.White,
                            fontSize = 9.5.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp, vertical = 6.dp)
            ) {
                Text(
                    text = item.title,
                    color = if (isFocused) Color.White else TvTextPrimary,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    text = item.category.ifBlank { item.kind },
                    color = TvTextSecondary,
                    fontSize = 10.5.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Composable
fun DramaDetailOverlay(
    uiState: OpenTvUiState,
    viewModel: OpenTvViewModel
) {
    val dramaState = uiState.drama
    val drama = dramaState.selectedDrama ?: return
    val detail = dramaState.detail
    val episodes = detail?.episodes.orEmpty()
    val resumeIdx = dramaState.activeEpisodeIdx.coerceIn(0, (episodes.size - 1).coerceAtLeast(0))

    val playBtnFocus = remember { FocusRequester() }
    var selectedChunk by remember(drama.id, episodes.size) {
        mutableIntStateOf(resumeIdx / DRAMA_EPISODE_CHUNK_SIZE)
    }

    LaunchedEffect(drama.id) {
        withFrameNanos { }
        runCatching { playBtnFocus.requestFocus() }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xFA070B14), Color(0xFC0A0F1D), Color(0xFF05080F))
                )
            )
            .padding(horizontal = 44.dp, vertical = 30.dp)
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(32.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            // Left: Poster & metadata
            Column(
                modifier = Modifier
                    .width(240.dp)
                    .fillMaxHeight()
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(0.72f)
                        .clip(Shape18)
                        .border(1.dp, TvGlassBorder, Shape18)
                ) {
                    TvPosterImage(
                        url = drama.coverUrl,
                        title = drama.title,
                        maxDim = 540,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                }

                Spacer(Modifier.height(14.dp))

                Text(
                    text = drama.title,
                    color = Color.White,
                    fontSize = 19.sp,
                    fontWeight = FontWeight.Bold,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(Modifier.height(8.dp))

                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    DetailTagPill(drama.kind.ifBlank { "短剧" }, TvAccentRose)
                    if (drama.category.isNotBlank() && drama.category != drama.kind) {
                        DetailTagPill(drama.category, TvAccentBlue)
                    }
                    val count = if (episodes.isNotEmpty()) episodes.size else drama.episodeCount
                    if (count > 0) {
                        DetailTagPill("全${count}集", TvAccentAmber)
                    }
                }

                if (drama.followCountLabel.isNotBlank()) {
                    Spacer(Modifier.height(6.dp))
                    Text(
                        text = "${drama.followCountLabel} 人追剧",
                        color = TvTextSecondary,
                        fontSize = 12.sp
                    )
                }

                if (drama.description.isNotBlank()) {
                    Spacer(Modifier.height(10.dp))
                    Text(
                        text = drama.description,
                        color = TvTextSecondary,
                        fontSize = 12.5.sp,
                        lineHeight = 18.sp,
                        maxLines = 6,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            // Right: Actions, Episode Selector, Recommendations
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    val hasHistory = dramaState.watchHistory.containsKey(drama.id)
                    val playLabel = if (hasHistory) "继续观看 · 第${resumeIdx + 1}集" else "立即播放 · 第1集"
                    TvActionButton(
                        label = playLabel,
                        icon = Icons.Rounded.PlayArrow,
                        primary = true,
                        onClick = { viewModel.playDramaEpisode(drama, resumeIdx) },
                        modifier = Modifier.focusRequester(playBtnFocus)
                    )
                    val isDramaFav = drama.id in dramaState.favoriteIds
                    TvActionButton(
                        label = if (isDramaFav) "已收藏" else "收藏短剧",
                        icon = if (isDramaFav) Icons.Rounded.Favorite else Icons.Rounded.FavoriteBorder,
                        onClick = { viewModel.toggleDramaFavorite(drama) }
                    )
                    TvActionButton(
                        label = "返回列表",
                        onClick = { viewModel.closeDramaDetail() }
                    )
                }

                Spacer(Modifier.height(20.dp))

                when {
                    dramaState.isLoadingDetail -> {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxWidth()
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                CinemaFluidSpinner(
                                    size = 36.dp,
                                    accentColor = TvAccentRose
                                )
                                Spacer(Modifier.height(10.dp))
                                Text("正在获取全集目录...", color = TvTextSecondary, fontSize = 13.5.sp)
                            }
                        }
                    }

                    dramaState.detailError != null && episodes.isEmpty() -> {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxWidth()
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(
                                    text = dramaState.detailError,
                                    color = TvTextPrimary,
                                    fontSize = 15.sp
                                )
                                Spacer(Modifier.height(12.dp))
                                TvActionButton(
                                    label = "重试",
                                    primary = true,
                                    onClick = { viewModel.openDramaDetail(drama) }
                                )
                            }
                        }
                    }

                    episodes.isEmpty() -> {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxWidth()
                        ) {
                            Text("该剧暂未开播或暂无分集", color = TvTextSecondary, fontSize = 15.sp)
                        }
                    }

                    else -> {
                        val chunkCount = (episodes.size + DRAMA_EPISODE_CHUNK_SIZE - 1) / DRAMA_EPISODE_CHUNK_SIZE
                        val safeChunk = selectedChunk.coerceIn(0, (chunkCount - 1).coerceAtLeast(0))

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = "选集 (${episodes.size}集)",
                                color = TvTextPrimary,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                            if (chunkCount > 1) {
                                Spacer(Modifier.width(8.dp))
                                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    items(chunkCount) { chunkIdx ->
                                        val startNum = chunkIdx * DRAMA_EPISODE_CHUNK_SIZE + 1
                                        val endNum = ((chunkIdx + 1) * DRAMA_EPISODE_CHUNK_SIZE).coerceAtMost(episodes.size)
                                        val active = chunkIdx == safeChunk
                                        TvFocusCard(
                                            onClick = { selectedChunk = chunkIdx },
                                            shape = CircleShape,
                                            selected = active,
                                            containerColor = if (active) TvAccentRose.copy(alpha = 0.25f) else Color(0x14FFFFFF),
                                            focusedColor = Color.White
                                        ) { isFocused ->
                                            Text(
                                                text = "$startNum-$endNum",
                                                color = if (isFocused) TvBgDeep else if (active) Color.White else TvTextSecondary,
                                                fontSize = 12.sp,
                                                fontWeight = FontWeight.Medium,
                                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        Spacer(Modifier.height(12.dp))

                        val chunkStart = safeChunk * DRAMA_EPISODE_CHUNK_SIZE
                        val chunkEnd = (chunkStart + DRAMA_EPISODE_CHUNK_SIZE).coerceAtMost(episodes.size)
                        val visibleEpisodes = episodes.subList(chunkStart, chunkEnd)

                        LazyVerticalGrid(
                            columns = GridCells.Fixed(5),
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp),
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxWidth()
                        ) {
                            itemsIndexed(visibleEpisodes) { offset, ep ->
                                val globalIdx = chunkStart + offset
                                val isResume = globalIdx == resumeIdx
                                TvFocusCard(
                                    onClick = { viewModel.playDramaEpisode(drama, globalIdx) },
                                    shape = Shape12,
                                    selected = isResume,
                                    containerColor = if (isResume) TvAccentRose.copy(alpha = 0.22f) else Color(0x14FFFFFF),
                                    focusedColor = Color.White,
                                    focusScale = 1.04f
                                ) { isFocused ->
                                    Column(
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                        verticalArrangement = Arrangement.Center,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(horizontal = 8.dp, vertical = 11.dp)
                                    ) {
                                        Text(
                                            text = "第${ep.number}集",
                                            color = when {
                                                isFocused -> TvBgDeep
                                                isResume -> Color.White
                                                else -> TvTextPrimary
                                            },
                                            fontSize = 13.sp,
                                            fontWeight = if (isResume || isFocused) FontWeight.Bold else FontWeight.Medium,
                                            maxLines = 1
                                        )
                                        if (!ep.playable) {
                                            Text(
                                                text = "暂不可播",
                                                color = if (isFocused) TvBgDeep.copy(alpha = 0.7f) else TvTextSecondary,
                                                fontSize = 10.sp
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                val recs = detail?.recommendations.orEmpty()
                if (recs.isNotEmpty()) {
                    Spacer(Modifier.height(12.dp))
                    Text(
                        text = "相关推荐",
                        color = TvTextSecondary,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Medium
                    )
                    Spacer(Modifier.height(8.dp))
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        items(recs.take(10), key = { it.id }) { rec ->
                            TvFocusCard(
                                onClick = { viewModel.openDramaDetail(rec) },
                                shape = Shape12,
                                containerColor = Color(0x16FFFFFF),
                                focusedColor = Color.White,
                                modifier = Modifier.width(160.dp)
                            ) { isFocused ->
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    modifier = Modifier.padding(6.dp)
                                ) {
                                    TvPosterImage(
                                        url = rec.coverUrl,
                                        title = rec.title,
                                        maxDim = 160,
                                        modifier = Modifier
                                            .width(42.dp)
                                            .height(56.dp)
                                            .clip(RoundedCornerShape(8.dp))
                                    )
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = rec.title,
                                            color = if (isFocused) TvBgDeep else TvTextPrimary,
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.SemiBold,
                                            maxLines = 2,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                        if (rec.episodeCount > 0) {
                                            Text(
                                                text = "全${rec.episodeCount}集",
                                                color = if (isFocused) TvBgDeep.copy(alpha = 0.7f) else TvTextSecondary,
                                                fontSize = 10.5.sp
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
    }
}

@Composable
private fun DetailTagPill(text: String, accent: Color) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(6.dp))
            .background(accent.copy(alpha = 0.18f))
            .border(0.8.dp, accent.copy(alpha = 0.48f), RoundedCornerShape(6.dp))
            .padding(horizontal = 8.dp, vertical = 3.dp)
    ) {
        Text(
            text = text,
            color = accent,
            fontSize = 11.sp,
            fontWeight = FontWeight.SemiBold,
            maxLines = 1
        )
    }
}

@Composable
fun FullscreenDramaPlayer(
    uiState: OpenTvUiState,
    playerState: PlayerUiState,
    viewModel: OpenTvViewModel
) {
    val d = uiState.drama
    val drama = d.selectedDrama ?: d.detail?.drama
    val episodes = d.detail?.episodes.orEmpty()
    val currentEp = episodes.getOrNull(d.activeEpisodeIdx)
    val anyDrawerOpen = d.showEpisodeDrawer || d.showQualityDrawer
    val combinedError = d.episodeError ?: playerState.errorMessage

    val playerRootFocus = remember { FocusRequester() }
    val playPauseFocus = remember { FocusRequester() }
    val seekBarFocus = remember { FocusRequester() }
    val retryFocus = remember { FocusRequester() }
    val coroutineScope = rememberCoroutineScope()
    val interactionMode = LocalInteractionMode.current
    var isScreenLocked by remember { mutableStateOf(false) }

    val safePageCount = episodes.size.coerceAtLeast(1)
    val clampedActiveIdx = d.activeEpisodeIdx.coerceIn(0, (safePageCount - 1).coerceAtLeast(0))
    val pagerState = rememberPagerState(
        initialPage = clampedActiveIdx,
        pageCount = { safePageCount }
    )

    LaunchedEffect(d.activeEpisodeIdx, episodes.size) {
        if (episodes.isNotEmpty() && d.activeEpisodeIdx in episodes.indices && pagerState.targetPage != d.activeEpisodeIdx) {
            if (abs(pagerState.currentPage - d.activeEpisodeIdx) <= 3) {
                pagerState.animateScrollToPage(
                    page = d.activeEpisodeIdx,
                    animationSpec = tween(durationMillis = 320, easing = FastOutSlowInEasing)
                )
            } else {
                pagerState.scrollToPage(d.activeEpisodeIdx)
            }
        }
    }

    LaunchedEffect(pagerState.settledPage, episodes.size, drama?.id) {
        if (drama != null &&
            episodes.isNotEmpty() &&
            pagerState.settledPage in episodes.indices &&
            pagerState.targetPage == pagerState.settledPage &&
            pagerState.settledPage != d.activeEpisodeIdx
        ) {
            viewModel.playDramaEpisode(
                drama = drama,
                episodeIdx = pagerState.settledPage,
                preferredDefinition = d.activeStream?.definition
            )
        }
    }

    LaunchedEffect(combinedError, uiState.showOsd, anyDrawerOpen) {
        if (combinedError != null) {
            isScreenLocked = false
            withFrameNanos { }
            if (interactionMode.isTvRemoteUi) {
                runCatching { retryFocus.requestFocus() }
            }
        } else if (uiState.showOsd && !anyDrawerOpen && interactionMode.isTvRemoteUi) {
            withFrameNanos { }
            runCatching { playPauseFocus.requestFocus() }
        } else if (!uiState.showOsd && !anyDrawerOpen && interactionMode.isTvRemoteUi) {
            withFrameNanos { }
            runCatching { playerRootFocus.requestFocus() }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Transparent)
            .focusRequester(playerRootFocus)
            .focusable()
            .onPreviewKeyEvent { ev ->
                if (ev.type != KeyEventType.KeyDown || anyDrawerOpen || combinedError != null) {
                    return@onPreviewKeyEvent false
                }
                if (!uiState.showOsd) {
                    when (ev.key) {
                        Key.DirectionUp -> {
                            val target = pagerState.currentPage - 1
                            if (target >= 0) {
                                coroutineScope.launch {
                                    pagerState.animateScrollToPage(
                                        page = target,
                                        animationSpec = tween(durationMillis = 320, easing = FastOutSlowInEasing)
                                    )
                                }
                            } else {
                                viewModel.showToast("已经是第一集")
                            }
                            true
                        }
                        Key.DirectionDown -> {
                            val target = pagerState.currentPage + 1
                            if (target < episodes.size) {
                                coroutineScope.launch {
                                    pagerState.animateScrollToPage(
                                        page = target,
                                        animationSpec = tween(durationMillis = 320, easing = FastOutSlowInEasing)
                                    )
                                }
                            } else {
                                viewModel.showToast("已经是最后一集")
                            }
                            true
                        }
                        Key.DirectionLeft -> {
                            viewModel.playerController.scrubBy(-10_000L)
                            viewModel.revealOsd(4200L)
                            true
                        }
                        Key.DirectionRight -> {
                            viewModel.playerController.scrubBy(10_000L)
                            viewModel.revealOsd(4200L)
                            true
                        }
                        Key.DirectionCenter, Key.Enter -> {
                            if (viewModel.playerController.commitPendingScrub()) {
                                viewModel.revealOsd(4000L)
                            } else {
                                viewModel.toggleVodPlayPauseWithFeedback()
                            }
                            true
                        }
                        Key.MediaPlayPause, Key.MediaPlay, Key.MediaPause, Key.Spacebar -> {
                            viewModel.toggleVodPlayPauseWithFeedback()
                            true
                        }
                        Key.Menu -> {
                            viewModel.toggleDramaEpisodeDrawer()
                            true
                        }
                        else -> false
                    }
                } else {
                    false
                }
            }
    ) {
        val epLabel = currentEp?.let { "第 ${it.number} 集 / 共 ${episodes.size} 集" } ?: "准备播放"

        VerticalPager(
            state = pagerState,
            beyondViewportPageCount = 1,
            userScrollEnabled = !isScreenLocked && !anyDrawerOpen && combinedError == null,
            modifier = Modifier
                .fillMaxSize()
                .focusProperties { canFocus = false }
        ) { pageIdx ->
            val pageEp = episodes.getOrNull(pageIdx)
            val hasVideoFrame = playerState.videoWidth > 0 || playerState.videoHeight > 0 || playerState.isPlaying
            val isVideoReady = pageIdx == d.activeEpisodeIdx &&
                !pagerState.isScrollInProgress &&
                !d.isResolvingEpisode &&
                !playerState.isBuffering &&
                hasVideoFrame &&
                combinedError == null
            val coverAlpha by animateFloatAsState(
                targetValue = if (isVideoReady) 0f else 1f,
                animationSpec = tween(durationMillis = 220, easing = FastOutSlowInEasing),
                label = "drama_feed_cover_alpha"
            )
            val pagePosterUrl = pageEp?.coverUrl?.takeIf { it.isNotBlank() }
                ?: drama?.coverUrl.orEmpty()
            val pageEpNum = pageEp?.number ?: (pageIdx + 1)
            val totalEps = episodes.size.coerceAtLeast(drama?.episodeCount ?: 1)

            Box(modifier = Modifier.fillMaxSize()) {
                // Tablet Touch Gesture Layer as descendant of VerticalPager so vertical drags bubble up to VerticalPager
                if (pageIdx == pagerState.currentPage) {
                    PlayerTouchGestureLayer(
                        enabled = interactionMode.isTouchMode && !anyDrawerOpen && combinedError == null,
                        isLocked = isScreenLocked,
                        onToggleLock = {
                            isScreenLocked = !isScreenLocked
                            if (isScreenLocked) {
                                viewModel.hideOsd()
                            } else {
                                viewModel.revealOsd(5500L)
                            }
                        },
                        showLockButton = uiState.showOsd && !anyDrawerOpen,
                        enableSeek = true,
                        enableVerticalGestures = false,
                        enableSpeedBoost = true,
                        currentPositionMsProvider = { viewModel.playerController.progressState.value.currentPositionMs },
                        durationMsProvider = { viewModel.playerController.progressState.value.durationMs },
                        onSingleTap = {
                            if (uiState.showOsd) viewModel.hideOsd() else viewModel.revealOsd(6000L)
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
                }

                if (coverAlpha > 0.01f) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .fillMaxSize()
                            .background(Color(0xFF05080F).copy(alpha = coverAlpha))
                    ) {
                        if (pagePosterUrl.isNotBlank()) {
                            TvPosterImage(
                                url = pagePosterUrl,
                                title = drama?.title ?: "短剧",
                                maxDim = 960,
                                contentScale = ContentScale.Crop,
                                showFallbackText = false,
                                modifier = Modifier
                                    .fillMaxHeight()
                                    .aspectRatio(9f / 16f)
                            )
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(Color(0x5505080F).copy(alpha = coverAlpha))
                            )
                        }
                    }
                }

                if (pageIdx == pagerState.currentPage &&
                    (d.isResolvingEpisode || playerState.isBuffering) &&
                    combinedError == null
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        modifier = Modifier
                            .align(Alignment.Center)
                            .clip(CircleShape)
                            .background(Color(0xCC0A101D))
                            .border(1.dp, TvGlassBorder, CircleShape)
                            .padding(horizontal = 18.dp, vertical = 10.dp)
                    ) {
                        CinemaFluidSpinner(
                            size = 24.dp,
                            accentColor = TvAccentRose
                        )
                        Text(
                            text = "正在加载第 $pageEpNum 集...",
                            color = Color.White,
                            fontSize = 13.5.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }

                // Douyin-style ambient feed overlay (visible while OSD/drawers are hidden)
                if (!uiState.showOsd && !anyDrawerOpen && combinedError == null) {
                    Box(
                        modifier = Modifier
                            .align(Alignment.BottomCenter)
                            .fillMaxWidth()
                            .height(170.dp)
                            .background(
                                Brush.verticalGradient(
                                    listOf(Color.Transparent, Color(0xCC05080F))
                                )
                            )
                    )

                    Column(
                        verticalArrangement = Arrangement.spacedBy(6.dp),
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(start = 36.dp, bottom = 28.dp, end = 180.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = "@${drama?.title ?: "短剧"}",
                                color = Color.White,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Box(
                                modifier = Modifier
                                    .clip(CircleShape)
                                    .background(TvAccentRose.copy(alpha = 0.88f))
                                    .padding(horizontal = 10.dp, vertical = 3.dp)
                            ) {
                                Text(
                                    text = "第 $pageEpNum 集 / 共 $totalEps 集",
                                    color = Color.White,
                                    fontSize = 11.5.sp,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                        }

                        val desc = drama?.description?.trim().orEmpty()
                        if (desc.isNotBlank()) {
                            Text(
                                text = desc,
                                color = Color(0xCCFFFFFF),
                                fontSize = 13.sp,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.widthIn(max = 560.dp)
                            )
                        }

                        Text(
                            text = if (interactionMode.isTouchMode) {
                                "上下滑动切集 · 单击控制栏 · 双击暂停 · 长按 2x 倍速"
                            } else {
                                "↑ 上一集 · ↓ 下一集 · OK 控制栏 · 菜单选集"
                            },
                            color = Color(0x99CBD5E1),
                            fontSize = 11.5.sp
                        )
                    }

                    // Right-side Douyin-style floating feed indicator rail
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                        modifier = Modifier
                            .align(Alignment.CenterEnd)
                            .padding(end = 26.dp)
                            .zIndex(24f)
                            .clip(Shape18)
                            .background(Color(0x99080E1A))
                            .border(1.dp, Color(0x26FFFFFF), Shape18)
                            .padding(horizontal = 10.dp, vertical = 14.dp)
                    ) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .size(30.dp)
                                .clip(CircleShape)
                                .clickable(enabled = pageIdx > 0) {
                                    coroutineScope.launch {
                                        pagerState.animateScrollToPage(
                                            page = (pageIdx - 1).coerceAtLeast(0),
                                            animationSpec = tween(durationMillis = 320, easing = FastOutSlowInEasing)
                                        )
                                    }
                                }
                        ) {
                            Text(
                                text = "▲",
                                color = if (pageIdx > 0) Color.White else Color(0x44FFFFFF),
                                fontSize = 12.sp
                            )
                        }
                        Text(
                            text = "$pageEpNum",
                            color = TvAccentRose,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "/$totalEps",
                            color = TvTextSecondary,
                            fontSize = 11.sp
                        )
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .size(30.dp)
                                .clip(CircleShape)
                                .clickable(enabled = pageIdx + 1 < totalEps) {
                                    coroutineScope.launch {
                                        pagerState.animateScrollToPage(
                                            page = (pageIdx + 1).coerceAtMost(totalEps - 1),
                                            animationSpec = tween(durationMillis = 320, easing = FastOutSlowInEasing)
                                        )
                                    }
                                }
                        ) {
                            Text(
                                text = "▼",
                                color = if (pageIdx + 1 < totalEps) Color.White else Color(0x44FFFFFF),
                                fontSize = 12.sp
                            )
                        }
                        if (interactionMode.isTouchMode) {
                            Spacer(Modifier.height(2.dp))
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(TvAccentRose.copy(alpha = 0.25f))
                                    .border(1.dp, TvAccentRose.copy(alpha = 0.55f), RoundedCornerShape(10.dp))
                                    .clickable { viewModel.toggleDramaEpisodeDrawer() }
                                    .padding(horizontal = 8.dp, vertical = 5.dp)
                            ) {
                                Text(
                                    text = "选集",
                                    color = Color.White,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                        }
                    }
                }
            }
        }

        // Subtle floating Back button on top-left in touch mode
        if (interactionMode.isTouchMode && !isScreenLocked && !anyDrawerOpen && combinedError == null) {
            TvBackButton(
                label = "返回",
                onClick = { viewModel.exitDramaPlayer() },
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(start = 24.dp, top = 18.dp)
                    .zIndex(25f)
            )
        }

        if (combinedError != null) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0xCC05080F))
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .widthIn(max = 520.dp)
                        .clip(Shape18)
                        .background(TvGlassBrush)
                        .border(1.dp, TvGlassBorder, Shape18)
                        .padding(28.dp)
                ) {
                    Text(
                        text = combinedError,
                        color = Color.White,
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center
                    )
                    Spacer(Modifier.height(18.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        if (drama != null) {
                            TvActionButton(
                                label = "重试本集",
                                primary = true,
                                onClick = { viewModel.playDramaEpisode(drama, d.activeEpisodeIdx) },
                                modifier = Modifier.focusRequester(retryFocus)
                            )
                        }
                        if (d.activeEpisodeIdx + 1 < episodes.size) {
                            TvActionButton(
                                label = "播下一集",
                                onClick = { viewModel.playNextDramaEpisode() }
                            )
                        }
                        TvActionButton(
                            label = "退出播放",
                            onClick = { viewModel.exitDramaPlayer() }
                        )
                    }
                }
            }
        }

        // Top OSD header
        TvFadeOverlay(
            visible = uiState.showOsd && !anyDrawerOpen && combinedError == null,
            modifier = Modifier
                .align(Alignment.TopCenter)
                .fillMaxWidth()
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.verticalGradient(
                            listOf(Color(0xDC05080F), Color.Transparent)
                        )
                    )
                    .padding(horizontal = 36.dp, vertical = 22.dp)
            ) {
                Column {
                    Text(
                        text = drama?.title ?: "短剧",
                        color = Color.White,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(Modifier.height(2.dp))
                    Text(
                        text = epLabel,
                        color = TvTextSecondary,
                        fontSize = 13.sp
                    )
                }
            }
        }

        // Center Play / Pause & Quick Feedback Overlay
        val showCenterPaused = !playerState.isPlaying &&
            !d.isResolvingEpisode &&
            !playerState.isBuffering &&
            !anyDrawerOpen &&
            combinedError == null &&
            !pagerState.isScrollInProgress
        val quickFeedback = uiState.vodQuickFeedback
        if ((showCenterPaused || quickFeedback != null) && !anyDrawerOpen && combinedError == null) {
            val feedbackIcon = when (quickFeedback?.kind) {
                VodFeedbackKind.PAUSE -> Icons.Rounded.Pause
                VodFeedbackKind.RATE -> Icons.Rounded.FastForward
                VodFeedbackKind.ASPECT -> Icons.Rounded.AspectRatio
                VodFeedbackKind.PLAY, null -> if (showCenterPaused) Icons.Rounded.PlayArrow else Icons.Rounded.PlayArrow
            }
            val feedbackText = when {
                quickFeedback != null && quickFeedback.detail.isNotBlank() -> quickFeedback.detail
                showCenterPaused -> "已暂停 · 点击继续"
                else -> ""
            }
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.align(Alignment.Center)
            ) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(76.dp)
                        .clip(CircleShape)
                        .background(Color(0xA6070B14))
                        .border(1.5.dp, Color(0x55FFFFFF), CircleShape)
                        .clickable { viewModel.toggleVodPlayPauseWithFeedback() }
                ) {
                    Icon(
                        imageVector = feedbackIcon,
                        contentDescription = if (showCenterPaused) "播放" else "暂停",
                        tint = Color.White,
                        modifier = Modifier.size(42.dp)
                    )
                }
                if (feedbackText.isNotBlank()) {
                    Box(
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(Color(0x99070B14))
                            .padding(horizontal = 12.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = feedbackText,
                            color = Color(0xE6FFFFFF),
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }
        }

        // Bottom OSD controls
        TvFadeOverlay(
            visible = uiState.showOsd && !anyDrawerOpen && combinedError == null,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.verticalGradient(
                            listOf(Color.Transparent, Color(0xE805080F))
                        )
                    )
                    .padding(horizontal = 36.dp, vertical = 20.dp)
            ) {
                TvImmersiveSeekBar(
                    progressStateFlow = viewModel.playerController.progressState,
                    onSeekTo = { pos ->
                        viewModel.playerController.seekTo(pos)
                        viewModel.revealOsd(5000L)
                    },
                    onScrubBy = { delta ->
                        viewModel.playerController.scrubBy(delta)
                        viewModel.revealOsd(5000L)
                    },
                    onScrubbing = { viewModel.revealOsd(5000L) },
                    onCenterClick = { viewModel.toggleVodPlayPauseWithFeedback() },
                    formatTime = ::formatDramaTime,
                    onMoveDown = { runCatching { playPauseFocus.requestFocus() } },
                    modifier = Modifier.focusRequester(seekBarFocus)
                )

                Spacer(Modifier.height(12.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    DramaOsdIconButton(
                        icon = if (playerState.isPlaying) Icons.Rounded.Pause else Icons.Rounded.PlayArrow,
                        contentDescription = if (playerState.isPlaying) "暂停" else "播放",
                        onClick = { viewModel.toggleVodPlayPauseWithFeedback() },
                        modifier = Modifier
                            .focusRequester(playPauseFocus)
                            .focusProperties { up = seekBarFocus }
                    )
                    DramaOsdIconButton(
                        icon = Icons.Rounded.SkipPrevious,
                        contentDescription = "上一集",
                        onClick = { viewModel.playPrevDramaEpisode() },
                        modifier = Modifier.focusProperties { up = seekBarFocus }
                    )
                    DramaOsdIconButton(
                        icon = Icons.Rounded.SkipNext,
                        contentDescription = "下一集",
                        onClick = { viewModel.playNextDramaEpisode() },
                        modifier = Modifier.focusProperties { up = seekBarFocus }
                    )

                    Spacer(Modifier.weight(1f))

                    TvToolbarPillButton(
                        icon = Icons.Rounded.VideoLibrary,
                        label = "选集 (${episodes.size})",
                        onClick = { viewModel.toggleDramaEpisodeDrawer() },
                        modifier = Modifier.focusProperties { up = seekBarFocus }
                    )
                    TvToolbarPillButton(
                        icon = Icons.Rounded.HighQuality,
                        label = d.activeStream?.definition?.ifBlank { "画质" } ?: "画质",
                        onClick = { viewModel.toggleDramaQualityDrawer() },
                        modifier = Modifier.focusProperties { up = seekBarFocus }
                    )
                    TvToolbarPillButton(
                        icon = Icons.Rounded.Speed,
                        label = "${uiState.settings.playbackRate}x",
                        onClick = { viewModel.cyclePlaybackRate() },
                        modifier = Modifier.focusProperties { up = seekBarFocus }
                    )
                    TvToolbarPillButton(
                        icon = Icons.Rounded.AspectRatio,
                        label = uiState.settings.vodAspectMode.shortLabel,
                        onClick = { viewModel.cycleVodAspectMode() },
                        modifier = Modifier.focusProperties { up = seekBarFocus }
                    )
                }
            }
        }

        if (anyDrawerOpen) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0x5504070E))
                    .zIndex(34f)
                    .pointerInput(Unit) {
                        detectTapGestures {
                            if (d.showEpisodeDrawer) viewModel.toggleDramaEpisodeDrawer()
                            if (d.showQualityDrawer) viewModel.toggleDramaQualityDrawer()
                        }
                    }
            )
        }

        // Episode Drawer
        TvSlideDrawerContainer(
            visible = d.showEpisodeDrawer,
            fromRight = true,
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .fillMaxHeight()
                .width(420.dp)
                .padding(16.dp)
                .zIndex(35f)
        ) {
            DramaEpisodeDrawer(
                episodes = episodes,
                activeIdx = d.activeEpisodeIdx,
                onPickEpisode = { idx ->
                    if (drama != null) {
                        viewModel.playDramaEpisode(
                            drama = drama,
                            episodeIdx = idx,
                            preferredDefinition = d.activeStream?.definition
                        )
                    }
                }
            )
        }

        // Quality Drawer
        TvSlideDrawerContainer(
            visible = d.showQualityDrawer,
            fromRight = true,
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .fillMaxHeight()
                .width(340.dp)
                .padding(16.dp)
                .zIndex(35f)
        ) {
            val streams = d.activeBundle?.playableStreams().orEmpty()
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .clip(Shape18)
                    .background(TvGlassBrush)
                    .border(1.dp, TvGlassBorder, Shape18)
                    .padding(20.dp)
            ) {
                Text(
                    text = "选择画质",
                    color = Color.White,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(14.dp))
                if (streams.isEmpty()) {
                    Text("当前无其他可用画质", color = TvTextSecondary, fontSize = 13.5.sp)
                } else {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        streams.forEachIndexed { idx, stream ->
                            val selected = stream.definition == d.activeStream?.definition &&
                                stream.protected == d.activeStream?.protected
                            val focusReq = remember { FocusRequester() }
                            LaunchedEffect(d.showQualityDrawer, selected) {
                                if (d.showQualityDrawer && (selected || idx == 0)) {
                                    withFrameNanos { }
                                    runCatching { focusReq.requestFocus() }
                                }
                            }
                            TvFocusCard(
                                onClick = { viewModel.switchDramaDefinition(stream.definition) },
                                shape = Shape12,
                                selected = selected,
                                containerColor = if (selected) TvAccentRose.copy(alpha = 0.25f) else Color(0x16FFFFFF),
                                focusedColor = Color.White,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .focusRequester(focusReq)
                            ) { isFocused ->
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 14.dp, vertical = 12.dp)
                                ) {
                                    Text(
                                        text = stream.displayLabel,
                                        color = if (isFocused) TvBgDeep else Color.White,
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                    if (stream.width > 0 && stream.height > 0) {
                                        Text(
                                            text = "${stream.width}x${stream.height}",
                                            color = if (isFocused) TvBgDeep.copy(alpha = 0.7f) else TvTextSecondary,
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
}

@Composable
private fun DramaEpisodeDrawer(
    episodes: List<DramaEpisode>,
    activeIdx: Int,
    onPickEpisode: (Int) -> Unit
) {
    val chunkCount = (episodes.size + DRAMA_EPISODE_CHUNK_SIZE - 1) / DRAMA_EPISODE_CHUNK_SIZE
    var selectedChunk by remember(episodes.size, activeIdx) {
        mutableIntStateOf((activeIdx / DRAMA_EPISODE_CHUNK_SIZE).coerceIn(0, (chunkCount - 1).coerceAtLeast(0)))
    }
    val activeFocus = remember { FocusRequester() }

    LaunchedEffect(episodes.size, activeIdx) {
        withFrameNanos { }
        runCatching { activeFocus.requestFocus() }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .clip(Shape18)
            .background(TvGlassBrush)
            .border(1.dp, TvGlassBorder, Shape18)
            .padding(20.dp)
    ) {
        Text(
            text = "选集 (${episodes.size}集)",
            color = Color.White,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )
        if (chunkCount > 1) {
            Spacer(Modifier.height(10.dp))
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(chunkCount) { chunkIdx ->
                    val startNum = chunkIdx * DRAMA_EPISODE_CHUNK_SIZE + 1
                    val endNum = ((chunkIdx + 1) * DRAMA_EPISODE_CHUNK_SIZE).coerceAtMost(episodes.size)
                    val active = chunkIdx == selectedChunk
                    TvFocusCard(
                        onClick = { selectedChunk = chunkIdx },
                        shape = CircleShape,
                        selected = active,
                        containerColor = if (active) TvAccentRose.copy(alpha = 0.25f) else Color(0x14FFFFFF),
                        focusedColor = Color.White
                    ) { isFocused ->
                        Text(
                            text = "$startNum-$endNum",
                            color = if (isFocused) TvBgDeep else if (active) Color.White else TvTextSecondary,
                            fontSize = 12.sp,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                        )
                    }
                }
            }
        }
        Spacer(Modifier.height(12.dp))
        val start = selectedChunk * DRAMA_EPISODE_CHUNK_SIZE
        val end = (start + DRAMA_EPISODE_CHUNK_SIZE).coerceAtMost(episodes.size)
        val chunkEpisodes = if (start < end) episodes.subList(start, end) else emptyList()
        LazyVerticalGrid(
            columns = GridCells.Fixed(4),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.weight(1f).fillMaxWidth()
        ) {
            itemsIndexed(chunkEpisodes) { offset, ep ->
                val globalIdx = start + offset
                val isCurrent = globalIdx == activeIdx
                TvFocusCard(
                    onClick = { onPickEpisode(globalIdx) },
                    shape = Shape10,
                    selected = isCurrent,
                    containerColor = if (isCurrent) TvAccentRose.copy(alpha = 0.28f) else Color(0x16FFFFFF),
                    focusedColor = Color.White,
                    modifier = if (isCurrent) Modifier.focusRequester(activeFocus) else Modifier
                ) { isFocused ->
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 10.dp)
                    ) {
                        Text(
                            text = "${ep.number}",
                            color = when {
                                isFocused -> TvBgDeep
                                isCurrent -> Color.White
                                else -> TvTextPrimary
                            },
                            fontSize = 13.5.sp,
                            fontWeight = if (isCurrent || isFocused) FontWeight.Bold else FontWeight.Medium
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun DramaRecentHistoryStrip(
    records: List<DramaWatchRecord>,
    onFocused: (DramaWatchRecord) -> Unit,
    onResume: (DramaWatchRecord) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 6.dp)
    ) {
        Text(
            text = "最近观看 · 点击续播",
            color = TvTextSecondary,
            fontSize = 13.sp,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            items(records, key = { it.seriesId }) { rec ->
                TvFocusCard(
                    onClick = { onResume(rec) },
                    onFocused = { onFocused(rec) },
                    shape = Shape12,
                    containerColor = Color(0x18FFFFFF),
                    focusedColor = Color.White,
                    focusScale = 1.04f,
                    modifier = Modifier.width(220.dp)
                ) { isFocused ->
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        modifier = Modifier.padding(8.dp)
                    ) {
                        TvPosterImage(
                            url = rec.coverUrl,
                            title = rec.title,
                            maxDim = 180,
                            modifier = Modifier
                                .width(46.dp)
                                .height(62.dp)
                                .clip(RoundedCornerShape(8.dp))
                        )
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = rec.title,
                                color = if (isFocused) TvBgDeep else TvTextPrimary,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.SemiBold,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Spacer(Modifier.height(4.dp))
                            Text(
                                text = "看到第 ${rec.episodeNumber} 集" +
                                    if (rec.episodeCount > 0) " / 共${rec.episodeCount}集" else "",
                                color = if (isFocused) TvBgDeep.copy(alpha = 0.75f) else TvAccentAmber,
                                fontSize = 11.5.sp,
                                fontWeight = FontWeight.Medium,
                                maxLines = 1
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun DramaOsdIconButton(
    icon: ImageVector,
    contentDescription: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    var isFocused by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(
        targetValue = if (isFocused) 1.18f else 1f,
        animationSpec = tween(durationMillis = 140, easing = FastOutSlowInEasing),
        label = "drama_osd_icon_scale"
    )
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .size(44.dp)
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .clip(CircleShape)
            .background(if (isFocused) Color(0x30FFFFFF) else Color.Transparent)
            .onFocusChanged { isFocused = it.isFocused }
            .clickable(onClick = onClick)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = contentDescription,
            tint = if (isFocused) Color.White else Color(0xD9FFFFFF),
            modifier = Modifier.size(26.dp)
        )
    }
}

private fun formatDramaTime(ms: Long): String {
    val totalSec = (ms / 1000L).coerceAtLeast(0L)
    val min = totalSec / 60L
    val sec = totalSec % 60L
    return String.format(java.util.Locale.US, "%02d:%02d", min, sec)
}
