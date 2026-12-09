package com.opentv.app.ui.search

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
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
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.opentv.app.data.OpenTvRepository
import com.opentv.app.model.FmStation
import com.opentv.app.model.LiveChannel
import com.opentv.app.model.VodAggregatedGroup
import com.opentv.app.model.VodItem
import com.opentv.app.ui.CinemaFluidSpinner
import com.opentv.app.ui.Shape14
import com.opentv.app.ui.Shape16
import com.opentv.app.ui.Shape18
import com.opentv.app.ui.TvAccentAmber
import com.opentv.app.ui.TvAccentBlue
import com.opentv.app.ui.TvAccentEmerald
import com.opentv.app.ui.TvAccentIndigo
import com.opentv.app.ui.TvAccentRose
import com.opentv.app.ui.TvActionButton
import com.opentv.app.ui.TvBackButton
import com.opentv.app.ui.TvBgDeep
import com.opentv.app.ui.TvChannelLogo
import com.opentv.app.ui.TvFocusCard
import com.opentv.app.ui.TvPosterImage
import com.opentv.app.ui.TvSearchInputBar
import com.opentv.app.ui.TvSilkySegmentedPillBar
import com.opentv.app.ui.TvTextSecondary
import com.opentv.app.ui.input.LocalInteractionMode
import kotlinx.coroutines.delay

enum class UnifiedSearchScope(val label: String, val accent: Color) {
    ALL("全部", TvAccentBlue),
    LIVE("电视直播", TvAccentBlue),
    VOD("影视点播", TvAccentEmerald),
    FM("FM 电台", TvAccentAmber)
}

data class UnifiedSearchState(
    val isOpen: Boolean = false,
    val query: String = "",
    val submittedQuery: String = "",
    val scope: UnifiedSearchScope = UnifiedSearchScope.ALL,
    val isSearchingVod: Boolean = false,
    val liveMatches: List<LiveChannel> = emptyList(),
    val fmMatches: List<FmStation> = emptyList(),
    val vodMatches: List<VodItem> = emptyList()
)

private data class QuickDiscoveryChip(
    val tag: String,
    val title: String,
    val query: String,
    val accent: Color
)

private val QUICK_DISCOVERY_CHIPS = listOf(
    QuickDiscoveryChip("央视", "CCTV 频道", "CCTV", TvAccentBlue),
    QuickDiscoveryChip("热播", "庆余年", "庆余年", TvAccentRose),
    QuickDiscoveryChip("科幻", "流浪地球", "流浪地球", TvAccentIndigo),
    QuickDiscoveryChip("高分", "银翼杀手", "银翼杀手", TvAccentEmerald),
    QuickDiscoveryChip("经典", "周星驰", "周星驰", TvAccentAmber),
    QuickDiscoveryChip("动画", "宫崎骏", "宫崎骏", TvAccentBlue),
    QuickDiscoveryChip("卫视", "湖南卫视", "湖南卫视", TvAccentRose),
    QuickDiscoveryChip("电台", "音乐广播", "音乐广播", TvAccentAmber)
)

@Composable
fun UnifiedSearchOverlay(
    state: UnifiedSearchState,
    recentSearches: List<String>,
    onQueryChange: (String) -> Unit,
    onSubmitSearch: (String) -> Unit,
    onClearSearch: () -> Unit,
    onScopeChange: (UnifiedSearchScope) -> Unit,
    onPickLive: (LiveChannel) -> Unit,
    onPickVod: (VodItem, List<VodItem>) -> Unit,
    onPickFm: (FmStation) -> Unit,
    onClose: () -> Unit
) {
    val searchFocus = remember { FocusRequester() }
    val interactionMode = LocalInteractionMode.current
    val vodGroups = remember(state.vodMatches) {
        OpenTvRepository.aggregateVodItems(state.vodMatches)
    }

    LaunchedEffect(state.isOpen) {
        if (state.isOpen && interactionMode.isTvRemoteUi) {
            delay(80L)
            runCatching { searchFocus.requestFocus() }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF04070E))
            .drawBehind {
                // Multi-layered cinema aurora ambient glow
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(Color(0x3038BDF8), Color.Transparent),
                        center = Offset(size.width * 0.14f, size.height * 0.12f),
                        radius = size.width * 0.42f
                    ),
                    radius = size.width * 0.42f,
                    center = Offset(size.width * 0.14f, size.height * 0.12f)
                )
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(Color(0x28818CF8), Color.Transparent),
                        center = Offset(size.width * 0.86f, size.height * 0.18f),
                        radius = size.width * 0.38f
                    ),
                    radius = size.width * 0.38f,
                    center = Offset(size.width * 0.86f, size.height * 0.18f)
                )
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(Color(0x1E34D399), Color.Transparent),
                        center = Offset(size.width * 0.55f, size.height * 0.92f),
                        radius = size.width * 0.40f
                    ),
                    radius = size.width * 0.40f,
                    center = Offset(size.width * 0.55f, size.height * 0.92f)
                )
            }
            .padding(horizontal = 36.dp, vertical = 22.dp)
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            // Sleek Spotlight Header
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    TvBackButton(onClick = onClose, label = "返回")
                    Text(
                        text = "全站探索",
                        color = Color.White,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(Color(0x1F38BDF8))
                            .border(1.dp, Color(0x4438BDF8), CircleShape)
                            .padding(horizontal = 12.dp, vertical = 4.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(6.dp)
                                .clip(CircleShape)
                                .background(TvAccentBlue)
                        )
                        Text(
                            text = "多源聚合 · 拼音首字母秒搜 (cctv / lldq)",
                            color = Color(0xFFBAE6FD),
                            fontSize = 11.5.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }

                if (state.isSearchingVod) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(Color(0x2234D399))
                            .border(1.dp, Color(0x4434D399), CircleShape)
                            .padding(horizontal = 14.dp, vertical = 6.dp)
                    ) {
                        CinemaFluidSpinner(size = 15.dp, accentColor = TvAccentEmerald)
                        Text(
                            text = "并发检索全网高码率片源...",
                            color = Color(0xFFA7F3D0),
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }

            Spacer(Modifier.height(16.dp))

            // Elevated Glass Search Capsule
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(Shape18)
                    .background(
                        Brush.horizontalGradient(
                            listOf(Color(0x1C38BDF8), Color(0x14818CF8), Color(0x14FFFFFF))
                        )
                    )
                    .border(1.dp, Color(0x33FFFFFF), Shape18)
                    .padding(6.dp)
            ) {
                TvSearchInputBar(
                    query = state.query,
                    onQueryChange = onQueryChange,
                    onSearch = onSubmitSearch,
                    onClear = onClearSearch,
                    placeholder = "搜电影、剧集、电视频道、FM 电台或拼音首字母…",
                    actionLabel = "搜全站",
                    isSearching = state.isSearchingVod,
                    inputBoxModifier = Modifier.focusRequester(searchFocus),
                    modifier = Modifier.fillMaxWidth()
                )
            }

            Spacer(Modifier.height(14.dp))

            // Silky Spring-Gliding Scope Filter Bar with Live Counts
            TvSilkySegmentedPillBar(
                items = UnifiedSearchScope.entries,
                selectedItem = state.scope,
                labelProvider = { scope ->
                    val count = when (scope) {
                        UnifiedSearchScope.ALL -> state.liveMatches.size + vodGroups.size + state.fmMatches.size
                        UnifiedSearchScope.LIVE -> state.liveMatches.size
                        UnifiedSearchScope.VOD -> vodGroups.size
                        UnifiedSearchScope.FM -> state.fmMatches.size
                    }
                    if (count > 0) "${scope.label} · $count" else scope.label
                },
                onSelect = onScopeChange,
                accentColor = Color.White,
                useSolidAccentPill = true
            )

            Spacer(Modifier.height(16.dp))

            val showLive = state.scope == UnifiedSearchScope.ALL || state.scope == UnifiedSearchScope.LIVE
            val showFm = state.scope == UnifiedSearchScope.ALL || state.scope == UnifiedSearchScope.FM
            val showVod = state.scope == UnifiedSearchScope.ALL || state.scope == UnifiedSearchScope.VOD

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(16.dp),
                contentPadding = PaddingValues(bottom = 28.dp),
                modifier = Modifier.weight(1f)
            ) {
                // Discovery Landing (when query is blank)
                if (state.query.isBlank()) {
                    if (recentSearches.isNotEmpty()) {
                        item(key = "hdr_recent") {
                            SearchSectionTitle(title = "最近搜索", accent = TvAccentBlue, subtitle = "点击立即直达")
                        }
                        item(key = "row_recent") {
                            LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                items(recentSearches, key = { "rec_$it" }) { kw ->
                                    TvActionButton(
                                        label = kw,
                                        onClick = {
                                            onQueryChange(kw)
                                            onSubmitSearch(kw)
                                        }
                                    )
                                }
                            }
                        }
                    }

                    item(key = "hdr_discover") {
                        SearchSectionTitle(title = "热门探索 · 一键秒搜", accent = TvAccentRose, subtitle = "精选直播 · 高分影院 · 音乐电台")
                    }
                    item(key = "grid_discover") {
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            items(QUICK_DISCOVERY_CHIPS, key = { it.title }) { chip ->
                                TvFocusCard(
                                    onClick = {
                                        onQueryChange(chip.query)
                                        onSubmitSearch(chip.query)
                                    },
                                    shape = Shape16,
                                    containerColor = chip.accent.copy(alpha = 0.14f),
                                    focusedColor = Color.White,
                                    modifier = Modifier.width(178.dp)
                                ) { isFocused ->
                                    Column(
                                        verticalArrangement = Arrangement.spacedBy(6.dp),
                                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp)
                                    ) {
                                        Text(
                                            text = chip.tag,
                                            color = if (isFocused) TvBgDeep else chip.accent,
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier
                                                .clip(CircleShape)
                                                .background(
                                                    if (isFocused) chip.accent.copy(alpha = 0.25f)
                                                    else chip.accent.copy(alpha = 0.20f)
                                                )
                                                .padding(horizontal = 8.dp, vertical = 2.dp)
                                        )
                                        Text(
                                            text = chip.title,
                                            color = if (isFocused) TvBgDeep else Color.White,
                                            fontSize = 15.5.sp,
                                            fontWeight = FontWeight.Bold,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                // Live TV Results
                if (showLive && state.liveMatches.isNotEmpty()) {
                    item(key = "hdr_live") {
                        SearchSectionTitle(
                            title = "电视直播 (${state.liveMatches.size})",
                            accent = TvAccentBlue,
                            subtitle = "点击即刻全屏开播"
                        )
                    }
                    item(key = "row_live") {
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            items(state.liveMatches.take(24), key = { "ulive_${it.id}" }) { ch ->
                                TvFocusCard(
                                    onClick = { onPickLive(ch) },
                                    shape = Shape16,
                                    containerColor = Color(0x18FFFFFF),
                                    focusedColor = Color.White,
                                    modifier = Modifier.width(222.dp)
                                ) { isFocused ->
                                    Column(modifier = Modifier.padding(14.dp)) {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            modifier = Modifier.fillMaxWidth()
                                        ) {
                                            TvChannelLogo(
                                                url = ch.logoUrl,
                                                name = ch.name,
                                                height = 24.dp,
                                                maxWidth = 72.dp,
                                                onLightBackground = isFocused
                                            )
                                            Text(
                                                text = "${ch.routes.size} 路",
                                                color = if (isFocused) Color(0xFF0284C7) else TvAccentBlue,
                                                fontSize = 11.sp,
                                                fontWeight = FontWeight.Bold,
                                                modifier = Modifier
                                                    .clip(CircleShape)
                                                    .background(
                                                        if (isFocused) Color(0x220284C7)
                                                        else Color(0x2238BDF8)
                                                    )
                                                    .padding(horizontal = 8.dp, vertical = 2.dp)
                                            )
                                        }
                                        Spacer(Modifier.height(8.dp))
                                        Text(
                                            text = ch.name,
                                            color = if (isFocused) TvBgDeep else Color.White,
                                            fontSize = 14.5.sp,
                                            fontWeight = FontWeight.Bold,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                        Spacer(Modifier.height(2.dp))
                                        Text(
                                            text = ch.category,
                                            color = if (isFocused) Color(0xFF475569) else TvTextSecondary,
                                            fontSize = 11.5.sp,
                                            maxLines = 1
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                // FM Radio Results
                if (showFm && state.fmMatches.isNotEmpty()) {
                    item(key = "hdr_fm") {
                        SearchSectionTitle(
                            title = "FM 广播电台 (${state.fmMatches.size})",
                            accent = TvAccentAmber,
                            subtitle = "Hi-Fi 在线调频"
                        )
                    }
                    item(key = "row_fm") {
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            items(state.fmMatches.take(20), key = { "ufm_${it.id}" }) { st ->
                                TvFocusCard(
                                    onClick = { onPickFm(st) },
                                    shape = Shape16,
                                    containerColor = Color(0x16FBBF24),
                                    focusedColor = Color.White,
                                    modifier = Modifier.width(226.dp)
                                ) { isFocused ->
                                    Column(modifier = Modifier.padding(14.dp)) {
                                        Text(
                                            text = "${st.frequencyLabel} · ${st.region}",
                                            color = if (isFocused) Color(0xFFB45309) else TvAccentAmber,
                                            fontSize = 11.5.sp,
                                            fontWeight = FontWeight.Bold,
                                            maxLines = 1
                                        )
                                        Spacer(Modifier.height(6.dp))
                                        Text(
                                            text = st.name,
                                            color = if (isFocused) TvBgDeep else Color.White,
                                            fontSize = 14.5.sp,
                                            fontWeight = FontWeight.Bold,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                // VOD Aggregated Poster Wall
                if (showVod && (vodGroups.isNotEmpty() || state.isSearchingVod)) {
                    item(key = "hdr_vod") {
                        SearchSectionTitle(
                            title = "影视点播 (${vodGroups.size})",
                            accent = TvAccentEmerald,
                            subtitle = if (state.isSearchingVod) "正在聚合多站高清片源..." else "已自动合并同片多线路 · 优先高码率"
                        )
                    }
                    if (vodGroups.isNotEmpty()) {
                        item(key = "grid_vod") {
                            LazyVerticalGrid(
                                columns = GridCells.Adaptive(minSize = 152.dp),
                                horizontalArrangement = Arrangement.spacedBy(14.dp),
                                verticalArrangement = Arrangement.spacedBy(16.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(450.dp)
                            ) {
                                items(vodGroups, key = { "uvod_${it.normalizedKey}_${it.primary.id}" }) { group ->
                                    UnifiedVodGroupCard(
                                        group = group,
                                        onClick = { onPickVod(group.primary, group.variants) }
                                    )
                                }
                            }
                        }
                    }
                }

                if (state.query.isNotBlank() &&
                    !state.isSearchingVod &&
                    state.liveMatches.isEmpty() &&
                    state.fmMatches.isEmpty() &&
                    vodGroups.isEmpty()
                ) {
                    item(key = "empty_hint") {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 32.dp)
                                .clip(Shape18)
                                .background(Color(0x10FFFFFF))
                                .border(1.dp, Color(0x1EFFFFFF), Shape18)
                                .padding(horizontal = 24.dp, vertical = 26.dp)
                        ) {
                            Text(
                                text = if (state.submittedQuery.isBlank()) {
                                    if (interactionMode.isTouchMode) {
                                        "点击「搜全站」或键盘搜索键，并发检索多站点高清片源"
                                    } else {
                                        "按遥控器确认键或点击「搜全站」并发检索多站点点播资源"
                                    }
                                } else {
                                    "未找到与「${state.submittedQuery}」匹配的直播、影视或电台内容"
                                },
                                color = TvTextSecondary,
                                fontSize = 14.sp
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SearchSectionTitle(
    title: String,
    accent: Color,
    subtitle: String = ""
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Box(
            modifier = Modifier
                .width(4.dp)
                .height(16.dp)
                .clip(RoundedCornerShape(999.dp))
                .background(accent)
        )
        Text(
            text = title,
            color = Color.White,
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold
        )
        if (subtitle.isNotBlank()) {
            Text(
                text = subtitle,
                color = TvTextSecondary,
                fontSize = 12.sp
            )
        }
    }
}

@Composable
private fun UnifiedVodGroupCard(
    group: VodAggregatedGroup,
    onClick: () -> Unit
) {
    val item = group.primary
    TvFocusCard(
        onClick = onClick,
        shape = Shape16,
        containerColor = Color(0x14FFFFFF),
        focusedColor = Color.White
    ) { isFocused ->
        Column(modifier = Modifier.padding(8.dp)) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(0.70f)
                    .clip(Shape14)
            ) {
                TvPosterImage(
                    url = item.posterUrl,
                    title = item.title,
                    maxDim = 420,
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .fillMaxWidth()
                        .height(48.dp)
                        .background(
                            Brush.verticalGradient(
                                listOf(Color.Transparent, Color(0xCC04070E))
                            )
                        )
                )
                if (item.rating.isNotBlank()) {
                    Text(
                        text = "★ ${item.rating}",
                        color = TvAccentAmber,
                        fontSize = 10.5.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier
                            .align(Alignment.TopStart)
                            .padding(6.dp)
                            .clip(CircleShape)
                            .background(Color(0xC805080F))
                            .padding(horizontal = 7.dp, vertical = 2.dp)
                    )
                }
                if (group.variants.size > 1) {
                    Text(
                        text = "${group.variants.size}源",
                        color = Color(0xFFA7F3D0),
                        fontSize = 10.5.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(6.dp)
                            .clip(CircleShape)
                            .background(Color(0xC805080F))
                            .border(0.8.dp, Color(0x5534D399), CircleShape)
                            .padding(horizontal = 7.dp, vertical = 2.dp)
                    )
                }
                if (item.remarks.isNotBlank()) {
                    Text(
                        text = item.remarks,
                        color = Color(0xEEFFFFFF),
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Medium,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(horizontal = 7.dp, vertical = 5.dp)
                    )
                }
            }
            Spacer(Modifier.height(8.dp))
            Text(
                text = item.title,
                color = if (isFocused) TvBgDeep else Color.White,
                fontSize = 13.5.sp,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(Modifier.height(2.dp))
            Text(
                text = listOfNotNull(
                    item.year.takeIf { it.isNotBlank() },
                    item.siteName.takeIf { it.isNotBlank() }
                ).joinToString(" · "),
                color = if (isFocused) Color(0xFF475569) else TvTextSecondary,
                fontSize = 11.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}
