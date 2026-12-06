package com.opentv.app.ui.player

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.opentv.app.model.AudioTrackOption
import com.opentv.app.model.EpgNowNext
import com.opentv.app.model.PlayerErrorInfo
import com.opentv.app.model.SubtitleCue
import com.opentv.app.model.SubtitleStyleSettings
import com.opentv.app.player.PlaybackProgressState
import com.opentv.app.player.SubtitleParser
import com.opentv.app.ui.Shape12
import com.opentv.app.ui.Shape14
import com.opentv.app.ui.Shape24
import com.opentv.app.ui.TvAccentAmber
import com.opentv.app.ui.TvAccentBlue
import com.opentv.app.ui.TvAccentEmerald
import com.opentv.app.ui.TvActionButton
import com.opentv.app.ui.TvBgDeep
import com.opentv.app.ui.TvFocusCard
import com.opentv.app.ui.TvGlassBorder
import com.opentv.app.ui.TvGlassBrush
import com.opentv.app.ui.TvTextSecondary
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.StateFlow
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun StructuredPlayerErrorOverlay(
    title: String,
    errorInfo: PlayerErrorInfo?,
    fallbackMessage: String,
    canSwitchRoute: Boolean,
    retryFocus: FocusRequester,
    onRetry: () -> Unit,
    onSwitchRoute: () -> Unit,
    onForceSoftware: () -> Unit,
    onOpenSources: () -> Unit,
    secondaryButtonLabel: String
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xA605080F)),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .widthIn(max = 560.dp)
                .clip(Shape24)
                .background(Color(0xEC111827))
                .border(1.dp, Color(0x28FFFFFF), Shape24)
                .padding(horizontal = 34.dp, vertical = 28.dp)
        ) {
            Text(
                text = title,
                color = Color.White,
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(Modifier.height(6.dp))
            Text(
                text = errorInfo?.userTitle ?: fallbackMessage,
                color = TvAccentAmber,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium
            )
            if (!errorInfo?.detail.isNullOrBlank()) {
                Spacer(Modifier.height(4.dp))
                Text(
                    text = errorInfo?.detail.orEmpty(),
                    color = TvTextSecondary,
                    fontSize = 12.5.sp,
                    textAlign = TextAlign.Center
                )
            }
            Spacer(Modifier.height(20.dp))
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                TvActionButton(
                    label = "重试",
                    primary = true,
                    onClick = onRetry,
                    modifier = Modifier.focusRequester(retryFocus)
                )
                if (canSwitchRoute) {
                    TvActionButton(
                        label = "一键换源",
                        onClick = onSwitchRoute
                    )
                }
                if (errorInfo?.canSwitchSoftware == true) {
                    TvActionButton(
                        label = "切换软解",
                        onClick = onForceSoftware
                    )
                }
                TvActionButton(
                    label = secondaryButtonLabel,
                    onClick = onOpenSources
                )
            }
        }
    }
}

@Composable
fun LiveEpgBanner(
    epg: EpgNowNext?,
    modifier: Modifier = Modifier
) {
    if (epg == null || (epg.currentTitle.isBlank() && epg.nextTitle.isBlank())) return
    val timeFmt = remember { SimpleDateFormat("HH:mm", Locale.getDefault()) }
    Column(
        verticalArrangement = Arrangement.spacedBy(5.dp),
        modifier = modifier
    ) {
        if (epg.currentTitle.isNotBlank()) {
            val timeRange = if (epg.currentStartMs > 0L && epg.currentEndMs > epg.currentStartMs) {
                "${timeFmt.format(Date(epg.currentStartMs))}-${timeFmt.format(Date(epg.currentEndMs))}"
            } else ""
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "正在播出",
                    color = TvAccentEmerald,
                    fontSize = 11.5.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(Color(0x2634D399))
                        .padding(horizontal = 8.dp, vertical = 2.dp)
                )
                if (timeRange.isNotEmpty()) {
                    Text(
                        text = timeRange,
                        color = TvTextSecondary,
                        fontSize = 12.sp,
                        fontFamily = FontFamily.Monospace
                    )
                }
                Text(
                    text = epg.currentTitle,
                    color = Color.White,
                    fontSize = 13.5.sp,
                    fontWeight = FontWeight.Medium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            if (epg.currentEndMs > epg.currentStartMs) {
                Box(
                    modifier = Modifier
                        .width(240.dp)
                        .height(3.dp)
                        .clip(CircleShape)
                        .background(Color(0x33FFFFFF))
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxHeight()
                            .fillMaxWidth(epg.progressFraction)
                            .clip(CircleShape)
                            .background(TvAccentBlue)
                    )
                }
            }
        }
        if (epg.nextTitle.isNotBlank()) {
            val nextTime = if (epg.nextStartMs > 0L) timeFmt.format(Date(epg.nextStartMs)) else ""
            Text(
                text = "稍后预告 ${if (nextTime.isNotEmpty()) "$nextTime " else ""}${epg.nextTitle}",
                color = TvTextSecondary,
                fontSize = 12.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
fun NumericChannelHud(
    digits: String,
    modifier: Modifier = Modifier
) {
    if (digits.isEmpty()) return
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(18.dp))
            .background(Color(0xE60B1220))
            .border(1.5.dp, TvAccentBlue, RoundedCornerShape(18.dp))
            .padding(horizontal = 26.dp, vertical = 14.dp)
    ) {
        Text(
            text = digits.padStart(3, ' '),
            color = Color.White,
            fontSize = 34.sp,
            fontFamily = FontFamily.Monospace,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun VodAudioTrackDrawer(
    audioTracks: List<AudioTrackOption>,
    selectedIndex: Int,
    onSelectTrack: (Int) -> Unit,
    onClose: () -> Unit
) {
    val firstFocus = remember { FocusRequester() }
    LaunchedEffect(Unit) {
        delay(60L)
        runCatching { firstFocus.requestFocus() }
    }
    Column(
        modifier = Modifier
            .width(360.dp)
            .fillMaxHeight()
            .background(TvGlassBrush)
            .border(1.dp, TvGlassBorder)
            .padding(22.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column {
                Text("音轨切换", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                Text("多语言 / 环绕声音轨选择", color = TvTextSecondary, fontSize = 12.sp)
            }
            TvActionButton(label = "关闭", onClick = onClose)
        }
        Spacer(Modifier.height(16.dp))
        if (audioTracks.isEmpty()) {
            Text(
                text = "当前片源仅包含单一默认音轨",
                color = TvTextSecondary,
                fontSize = 13.sp,
                modifier = Modifier.padding(vertical = 20.dp)
            )
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(bottom = 16.dp),
                modifier = Modifier.weight(1f)
            ) {
                items(audioTracks, key = { it.index }) { track ->
                    val active = track.index == selectedIndex
                    TvFocusCard(
                        onClick = { onSelectTrack(track.index) },
                        shape = Shape14,
                        containerColor = if (active) Color(0x3638BDF8) else Color(0x14FFFFFF),
                        focusedColor = Color.White,
                        selected = active,
                        modifier = Modifier
                            .fillMaxWidth()
                            .then(if (track.index == 0) Modifier.focusRequester(firstFocus) else Modifier)
                    ) { isFocused ->
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 12.dp)
                        ) {
                            Text(
                                text = track.label,
                                color = if (isFocused) TvBgDeep else Color.White,
                                fontSize = 14.sp,
                                fontWeight = if (active) FontWeight.Bold else FontWeight.Medium,
                                modifier = Modifier.weight(1f),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            if (active) {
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

@Composable
fun RichVodSubtitleOverlay(
    progressStateFlow: StateFlow<PlaybackProgressState>,
    embeddedCuesFlow: StateFlow<List<String>>,
    externalCues: List<SubtitleCue>,
    subtitleOffsetMs: Long,
    style: SubtitleStyleSettings,
    osdVisible: Boolean,
    modifier: Modifier = Modifier
) {
    if (!style.enabled) return
    val embeddedLines by embeddedCuesFlow.collectAsState()
    val activeCues: List<SubtitleCue> = if (externalCues.isNotEmpty()) {
        val progress by progressStateFlow.collectAsState()
        val queryMs = (progress.currentPositionMs + subtitleOffsetMs).coerceAtLeast(0L)
        remember(externalCues, queryMs) {
            SubtitleParser.findActiveCues(externalCues, queryMs)
        }
    } else {
        embeddedLines.map { SubtitleCue(0L, 0L, it) }
    }
    if (activeCues.isEmpty()) return

    val topCues = activeCues.filter { it.isTopAligned }
    val bottomCues = activeCues.filter { !it.isTopAligned }
    val bgColor = if (style.bgAlpha > 0.01f) Color.Black.copy(alpha = style.bgAlpha) else Color.Transparent
    val bottomPad = (style.bottomMarginDp + if (osdVisible) 136 else 0).dp

    Box(modifier = modifier) {
        if (topCues.isNotEmpty()) {
            SubtitleCueGroupBox(
                cues = topCues,
                style = style,
                bgColor = bgColor,
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .padding(start = 56.dp, end = 56.dp, top = 36.dp)
            )
        }
        if (bottomCues.isNotEmpty()) {
            SubtitleCueGroupBox(
                cues = bottomCues,
                style = style,
                bgColor = bgColor,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(start = 56.dp, end = 56.dp, bottom = bottomPad)
            )
        }
    }
}

@Composable
private fun SubtitleCueGroupBox(
    cues: List<SubtitleCue>,
    style: SubtitleStyleSettings,
    bgColor: Color,
    modifier: Modifier = Modifier
) {
    val defaultTextColor = Color(style.textColorArgb.toInt())
    Box(
        modifier = modifier
            .clip(Shape12)
            .background(bgColor)
            .padding(
                horizontal = if (style.bgAlpha > 0.01f) 18.dp else 8.dp,
                vertical = if (style.bgAlpha > 0.01f) 8.dp else 4.dp
            )
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            cues.forEach { cue ->
                val cueColor = cue.colorArgb?.let { Color(it.toInt()) } ?: defaultTextColor
                Text(
                    text = cue.text,
                    textAlign = TextAlign.Center,
                    style = TextStyle(
                        color = cueColor,
                        fontSize = style.fontSizeSp.sp,
                        lineHeight = (style.fontSizeSp * 1.32f).sp,
                        fontWeight = if (style.isBold || cue.isBold) FontWeight.Bold else FontWeight.Medium,
                        fontStyle = if (cue.isItalic) FontStyle.Italic else FontStyle.Normal,
                        shadow = if (style.hasOutline) {
                            Shadow(
                                color = Color(0xF0000000),
                                offset = Offset(0f, 2f),
                                blurRadius = 6f
                            )
                        } else null
                    )
                )
            }
        }
    }
}
