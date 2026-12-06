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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.opentv.app.data.OpenTvRepository
import com.opentv.app.model.FmStation
import com.opentv.app.model.LiveChannel
import com.opentv.app.model.VodAggregatedGroup
import com.opentv.app.model.VodItem
import com.opentv.app.ui.Shape14
import com.opentv.app.ui.Shape16
import com.opentv.app.ui.Shape18
import com.opentv.app.ui.TvAccentAmber
import com.opentv.app.ui.TvAccentBlue
import com.opentv.app.ui.TvAccentEmerald
import com.opentv.app.ui.TvActionButton
import com.opentv.app.ui.TvBackButton
import com.opentv.app.ui.TvBgDeep
import com.opentv.app.ui.TvFocusCard
import com.opentv.app.ui.TvPosterImage
import com.opentv.app.ui.TvSearchInputBar
import com.opentv.app.ui.TvTextSecondary
import kotlinx.coroutines.delay

enum class UnifiedSearchScope(val label: String) {
    ALL("全部"),
    LIVE("电视直播"),
    VOD("影视点播"),
    FM("FM 电台")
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
    val vodGroups = remember(state.vodMatches) {
        OpenTvRepository.aggregateVodItems(state.vodMatches)
    }

    LaunchedEffect(state.isOpen) {
        if (state.isOpen) {
            delay(80L)
            runCatching { searchFocus.requestFocus() }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xF505080F))
            .padding(horizontal = 36.dp, vertical = 24.dp)
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(14.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                TvBackButton(onClick = onClose, label = "返回")
                Text(
                    text = "全站统一搜索 · 支持拼音首字母 (如 xwlb / cctv / lldq)",
                    color = Color.White,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(Modifier.height(14.dp))

            TvSearchInputBar(
                query = state.query,
                onQueryChange = onQueryChange,
                onSearch = onSubmitSearch,
                onClear = onClearSearch,
                placeholder = "输入频道名、剧名、演员或拼音首字母…",
                actionLabel = "搜全站",
                isSearching = state.isSearchingVod,
                inputBoxModifier = Modifier.focusRequester(searchFocus),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(12.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                UnifiedSearchScope.entries.forEach { scope ->
                    val count = when (scope) {
                        UnifiedSearchScope.ALL -> state.liveMatches.size + vodGroups.size + state.fmMatches.size
                        UnifiedSearchScope.LIVE -> state.liveMatches.size
                        UnifiedSearchScope.VOD -> vodGroups.size
                        UnifiedSearchScope.FM -> state.fmMatches.size
                    }
                    val active = state.scope == scope
                    TvActionButton(
                        label = if (count > 0) "${scope.label} ($count)" else scope.label,
                        primary = active,
                        onClick = { onScopeChange(scope) }
                    )
                }
            }

            if (state.query.isBlank() && recentSearches.isNotEmpty()) {
                Spacer(Modifier.height(14.dp))
                Text("最近搜索", color = TvTextSecondary, fontSize = 13.sp, fontWeight = FontWeight.Medium)
                Spacer(Modifier.height(8.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    items(recentSearches, key = { it }) { kw ->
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

            Spacer(Modifier.height(14.dp))

            val showLive = state.scope == UnifiedSearchScope.ALL || state.scope == UnifiedSearchScope.LIVE
            val showFm = state.scope == UnifiedSearchScope.ALL || state.scope == UnifiedSearchScope.FM
            val showVod = state.scope == UnifiedSearchScope.ALL || state.scope == UnifiedSearchScope.VOD

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(16.dp),
                contentPadding = PaddingValues(bottom = 24.dp),
                modifier = Modifier.weight(1f)
            ) {
                if (showLive && state.liveMatches.isNotEmpty()) {
                    item(key = "hdr_live") {
                        Text(
                            text = "电视直播 (${state.liveMatches.size})",
                            color = TvAccentBlue,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    item(key = "row_live") {
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            items(state.liveMatches.take(24), key = { "ulive_${it.id}" }) { ch ->
                                TvFocusCard(
                                    onClick = { onPickLive(ch) },
                                    shape = Shape14,
                                    containerColor = Color(0x18FFFFFF),
                                    focusedColor = Color.White,
                                    modifier = Modifier.width(210.dp)
                                ) { isFocused ->
                                    Column(modifier = Modifier.padding(14.dp)) {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                                        ) {
                                            Text(
                                                text = String.format("%03d", ch.number),
                                                color = if (isFocused) TvBgDeep else TvAccentBlue,
                                                fontSize = 12.sp,
                                                fontFamily = FontFamily.Monospace,
                                                fontWeight = FontWeight.Bold
                                            )
                                            Text(
                                                text = ch.category,
                                                color = if (isFocused) Color(0xFF475569) else TvTextSecondary,
                                                fontSize = 11.sp,
                                                maxLines = 1
                                            )
                                        }
                                        Spacer(Modifier.height(4.dp))
                                        Text(
                                            text = ch.name,
                                            color = if (isFocused) TvBgDeep else Color.White,
                                            fontSize = 14.sp,
                                            fontWeight = FontWeight.SemiBold,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                if (showFm && state.fmMatches.isNotEmpty()) {
                    item(key = "hdr_fm") {
                        Text(
                            text = "FM 广播电台 (${state.fmMatches.size})",
                            color = TvAccentAmber,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    item(key = "row_fm") {
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            items(state.fmMatches.take(20), key = { "ufm_${it.id}" }) { st ->
                                TvFocusCard(
                                    onClick = { onPickFm(st) },
                                    shape = Shape14,
                                    containerColor = Color(0x18FFFFFF),
                                    focusedColor = Color.White,
                                    modifier = Modifier.width(220.dp)
                                ) { isFocused ->
                                    Column(modifier = Modifier.padding(14.dp)) {
                                        Text(
                                            text = "${st.frequencyLabel} · ${st.region}",
                                            color = if (isFocused) Color(0xFF475569) else TvAccentAmber,
                                            fontSize = 11.5.sp,
                                            fontWeight = FontWeight.SemiBold,
                                            maxLines = 1
                                        )
                                        Spacer(Modifier.height(4.dp))
                                        Text(
                                            text = st.name,
                                            color = if (isFocused) TvBgDeep else Color.White,
                                            fontSize = 14.sp,
                                            fontWeight = FontWeight.SemiBold,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                if (showVod && (vodGroups.isNotEmpty() || state.isSearchingVod)) {
                    item(key = "hdr_vod") {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text(
                                text = "影视点播 (${vodGroups.size})",
                                color = TvAccentEmerald,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold
                            )
                            if (state.isSearchingVod) {
                                Text(
                                    text = "正在并发聚合多站点片源...",
                                    color = TvTextSecondary,
                                    fontSize = 12.sp
                                )
                            }
                        }
                    }
                    if (vodGroups.isNotEmpty()) {
                        item(key = "grid_vod") {
                            LazyVerticalGrid(
                                columns = GridCells.Adaptive(minSize = 156.dp),
                                horizontalArrangement = Arrangement.spacedBy(14.dp),
                                verticalArrangement = Arrangement.spacedBy(14.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(440.dp)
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
                        Text(
                            text = if (state.submittedQuery.isBlank()) {
                                "按遥控器确认键或点击「搜全站」并发检索多站点点播资源"
                            } else {
                                "未找到与「${state.submittedQuery}」匹配的直播、影视或电台内容"
                            },
                            color = TvTextSecondary,
                            fontSize = 14.sp,
                            modifier = Modifier.padding(top = 24.dp)
                        )
                    }
                }
            }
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
        containerColor = Color(0x18FFFFFF),
        focusedColor = Color.White
    ) { isFocused ->
        Column(modifier = Modifier.padding(8.dp)) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(0.72f)
                    .clip(Shape14)
            ) {
                TvPosterImage(
                    url = item.posterUrl,
                    title = item.title,
                    maxDim = 360,
                    modifier = Modifier.fillMaxSize()
                )
                if (group.variants.size > 1) {
                    Text(
                        text = "${group.variants.size}源",
                        color = Color.White,
                        fontSize = 10.5.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(6.dp)
                            .clip(CircleShape)
                            .background(Color(0xB805080F))
                            .border(0.8.dp, Color(0x44FFFFFF), CircleShape)
                            .padding(horizontal = 7.dp, vertical = 2.dp)
                    )
                }
            }
            Spacer(Modifier.height(7.dp))
            Text(
                text = item.title,
                color = if (isFocused) TvBgDeep else Color.White,
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = listOfNotNull(
                    item.year.takeIf { it.isNotBlank() },
                    item.remarks.takeIf { it.isNotBlank() },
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
