package com.opentv.app.ui.player

import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import android.media.AudioManager
import android.provider.Settings
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.input.pointer.positionChange
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import com.opentv.app.ui.TvAccentAmber
import com.opentv.app.ui.TvAccentBlue
import com.opentv.app.ui.TvTextSecondary
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.roundToInt
import kotlin.math.sin

private enum class TouchHudKind {
    NONE,
    BRIGHTNESS,
    VOLUME,
    SEEK,
    DOUBLE_TAP_SEEK
}

private enum class ActiveDragAxis {
    NONE,
    HORIZONTAL_SEEK,
    VERTICAL_BRIGHTNESS,
    VERTICAL_VOLUME
}

private fun Context.findActivity(): Activity? {
    var ctx: Context? = this
    while (ctx is ContextWrapper) {
        if (ctx is Activity) return ctx
        ctx = ctx.baseContext
    }
    return null
}

private fun readInitialBrightness(activity: Activity?): Float {
    val lp = activity?.window?.attributes?.screenBrightness ?: -1f
    if (lp in 0f..1f) return lp
    val sys = runCatching {
        Settings.System.getInt(activity?.contentResolver, Settings.System.SCREEN_BRIGHTNESS, 128)
    }.getOrDefault(128)
    return (sys / 255f).coerceIn(0.05f, 1f)
}

private fun applyWindowBrightness(activity: Activity?, value: Float) {
    val window = activity?.window ?: return
    val clamped = value.coerceIn(0.02f, 1f)
    val lp = window.attributes
    lp.screenBrightness = clamped
    window.attributes = lp
}

private fun formatGestureTime(ms: Long): String {
    val totalSec = (ms / 1000L).coerceAtLeast(0L)
    val h = totalSec / 3600L
    val m = (totalSec % 3600L) / 60L
    val s = totalSec % 60L
    return if (h > 0L) "%d:%02d:%02d".format(h, m, s) else "%02d:%02d".format(m, s)
}

/**
 * Universal tablet touch gesture overlay for fullscreen players (Live, VOD, Drama).
 *
 * Features:
 * - Single tap: toggle OSD (or reveal unlock button when screen-locked)
 * - Double tap: center = play/pause (or action); left/right thirds = -10s / +10s (when seekable)
 * - Horizontal drag: smooth proportional seek with floating time preview pill (when seekable)
 * - Vertical drag: left half = window brightness, right half = media volume (ignores system bar edges)
 * - Long-press hold: temporary 2.0x speed boost (when enabled), auto-restores on release
 * - Optional vertical swipe pass-through (e.g. for Drama VerticalPager)
 */
@Composable
fun PlayerTouchGestureLayer(
    enabled: Boolean,
    isLocked: Boolean,
    onToggleLock: () -> Unit,
    showLockButton: Boolean,
    enableSeek: Boolean = false,
    enableVerticalGestures: Boolean = true,
    enableSpeedBoost: Boolean = false,
    currentPositionMsProvider: () -> Long = { 0L },
    durationMsProvider: () -> Long = { 0L },
    onSingleTap: () -> Unit,
    onDoubleTapCenter: () -> Unit = {},
    onDoubleTapSeek: (deltaMs: Long) -> Unit = {},
    onSeekCommit: (targetMs: Long) -> Unit = {},
    onSpeedBoostChanged: (active: Boolean) -> Unit = {},
    modifier: Modifier = Modifier
) {
    if (!enabled) return

    val context = LocalContext.current
    val activity = remember(context) { context.findActivity() }
    val audioManager = remember(context) {
        context.getSystemService(Context.AUDIO_SERVICE) as? AudioManager
    }
    val density = LocalDensity.current
    val scope = rememberCoroutineScope()

    val latestIsLocked by rememberUpdatedState(isLocked)
    val latestEnableSeek by rememberUpdatedState(enableSeek)
    val latestEnableVertical by rememberUpdatedState(enableVerticalGestures)
    val latestEnableSpeedBoost by rememberUpdatedState(enableSpeedBoost)
    val latestOnSingleTap by rememberUpdatedState(onSingleTap)
    val latestOnDoubleTapCenter by rememberUpdatedState(onDoubleTapCenter)
    val latestOnDoubleTapSeek by rememberUpdatedState(onDoubleTapSeek)
    val latestOnSeekCommit by rememberUpdatedState(onSeekCommit)
    val latestOnSpeedBoostChanged by rememberUpdatedState(onSpeedBoostChanged)
    val latestPosProvider by rememberUpdatedState(currentPositionMsProvider)
    val latestDurProvider by rememberUpdatedState(durationMsProvider)

    var hudKind by remember { mutableStateOf(TouchHudKind.NONE) }
    var hudFraction by remember { mutableFloatStateOf(0.5f) }
    var hudSeekTargetMs by remember { mutableLongStateOf(0L) }
    var hudSeekDurationMs by remember { mutableLongStateOf(0L) }
    var hudSeekDeltaMs by remember { mutableLongStateOf(0L) }
    var hudHideJob by remember { mutableStateOf<Job?>(null) }

    var isSpeedBoosting by remember { mutableStateOf(false) }
    var isDragging by remember { mutableStateOf(false) }
    var lockedButtonHintVisible by remember { mutableStateOf(false) }
    var lockedHintJob by remember { mutableStateOf<Job?>(null) }

    DisposableEffect(Unit) {
        onDispose {
            if (isSpeedBoosting) {
                latestOnSpeedBoostChanged(false)
            }
        }
    }

    LaunchedEffect(isLocked) {
        if (isLocked) {
            lockedButtonHintVisible = true
            lockedHintJob?.cancel()
            lockedHintJob = scope.launch {
                delay(2800L)
                lockedButtonHintVisible = false
            }
        } else {
            lockedButtonHintVisible = false
        }
    }

    fun scheduleHudDismiss(delayMs: Long = 900L) {
        hudHideJob?.cancel()
        hudHideJob = scope.launch {
            delay(delayMs)
            hudKind = TouchHudKind.NONE
        }
    }

    val edgeGuardPx = with(density) { 44.dp.toPx() }

    Box(modifier = modifier.fillMaxSize()) {
        // Gesture capture surface
        Box(
            modifier = Modifier
                .fillMaxSize()
                .pointerInput(Unit) {
                    detectTapGestures(
                        onPress = {
                            if (latestIsLocked || !latestEnableSpeedBoost) {
                                tryAwaitRelease()
                                return@detectTapGestures
                            }
                            var triggeredBoost = false
                            val boostJob = scope.launch {
                                delay(450L)
                                if (!isDragging && !latestIsLocked && latestEnableSpeedBoost) {
                                    triggeredBoost = true
                                    isSpeedBoosting = true
                                    latestOnSpeedBoostChanged(true)
                                }
                            }
                            try {
                                tryAwaitRelease()
                            } finally {
                                boostJob.cancel()
                                if (triggeredBoost || isSpeedBoosting) {
                                    isSpeedBoosting = false
                                    latestOnSpeedBoostChanged(false)
                                }
                            }
                        },
                        onTap = {
                            if (isSpeedBoosting) return@detectTapGestures
                            if (latestIsLocked) {
                                lockedButtonHintVisible = true
                                lockedHintJob?.cancel()
                                lockedHintJob = scope.launch {
                                    delay(3000L)
                                    lockedButtonHintVisible = false
                                }
                            } else {
                                latestOnSingleTap()
                            }
                        },
                        onDoubleTap = { offset ->
                            if (latestIsLocked || isSpeedBoosting) return@detectTapGestures
                            val w = size.width.toFloat().coerceAtLeast(1f)
                            val relX = offset.x / w
                            if (latestEnableSeek && relX < 0.30f) {
                                latestOnDoubleTapSeek(-10_000L)
                                hudSeekDeltaMs = -10_000L
                                hudKind = TouchHudKind.DOUBLE_TAP_SEEK
                                scheduleHudDismiss(850L)
                            } else if (latestEnableSeek && relX > 0.70f) {
                                latestOnDoubleTapSeek(10_000L)
                                hudSeekDeltaMs = 10_000L
                                hudKind = TouchHudKind.DOUBLE_TAP_SEEK
                                scheduleHudDismiss(850L)
                            } else {
                                latestOnDoubleTapCenter()
                            }
                        }
                    )
                }
                .pointerInput(Unit) {
                    val touchSlop = viewConfiguration.touchSlop
                    awaitEachGesture {
                        val down = awaitFirstDown(requireUnconsumed = false)
                        if (latestIsLocked) return@awaitEachGesture

                        val startPos = down.position
                        val widthPx = size.width.toFloat().coerceAtLeast(1f)
                        val heightPx = size.height.toFloat().coerceAtLeast(1f)
                        val inSystemEdgeBand = startPos.y < edgeGuardPx || startPos.y > (heightPx - edgeGuardPx)

                        var axis = ActiveDragAxis.NONE
                        var totalDx = 0f
                        var totalDy = 0f

                        var startBrightness = 0.5f
                        var startVolume = 0.5f
                        var maxVolume = 15
                        var startPosMs = 0L
                        var totalDurMs = 0L

                        while (true) {
                            val event = awaitPointerEvent()
                            val change = event.changes.firstOrNull { it.id == down.id } ?: break
                            if (!change.pressed) {
                                if (axis == ActiveDragAxis.HORIZONTAL_SEEK && totalDurMs > 0L) {
                                    latestOnSeekCommit(hudSeekTargetMs)
                                }
                                if (axis != ActiveDragAxis.NONE) {
                                    scheduleHudDismiss(650L)
                                }
                                isDragging = false
                                break
                            }

                            if (isSpeedBoosting) continue

                            val delta = change.positionChange()
                            if (delta == Offset.Zero) continue
                            totalDx += delta.x
                            totalDy += delta.y

                            if (axis == ActiveDragAxis.NONE) {
                                if (abs(totalDx) > touchSlop || abs(totalDy) > touchSlop) {
                                    if (abs(totalDx) > abs(totalDy) * 1.15f && latestEnableSeek) {
                                        val dur = latestDurProvider()
                                        if (dur > 0L) {
                                            axis = ActiveDragAxis.HORIZONTAL_SEEK
                                            startPosMs = latestPosProvider()
                                            totalDurMs = dur
                                            isDragging = true
                                            hudHideJob?.cancel()
                                        }
                                    } else if (abs(totalDy) > abs(totalDx) * 1.15f &&
                                        latestEnableVertical &&
                                        !inSystemEdgeBand
                                    ) {
                                        isDragging = true
                                        hudHideJob?.cancel()
                                        if (startPos.x < widthPx * 0.5f) {
                                            axis = ActiveDragAxis.VERTICAL_BRIGHTNESS
                                            startBrightness = readInitialBrightness(activity)
                                        } else {
                                            axis = ActiveDragAxis.VERTICAL_VOLUME
                                            maxVolume = audioManager?.getStreamMaxVolume(AudioManager.STREAM_MUSIC)
                                                ?.coerceAtLeast(1) ?: 15
                                            val curVol = audioManager?.getStreamVolume(AudioManager.STREAM_MUSIC) ?: 0
                                            startVolume = curVol.toFloat() / maxVolume.toFloat()
                                        }
                                    }
                                }
                            }

                            when (axis) {
                                ActiveDragAxis.HORIZONTAL_SEEK -> {
                                    change.consume()
                                    // Full screen width corresponds to 120s (or up to 180s for long movies, min 45s)
                                    val spanMs = (totalDurMs / 10L).coerceIn(45_000L, 180_000L)
                                    val deltaMs = ((totalDx / widthPx) * spanMs).toLong()
                                    val target = (startPosMs + deltaMs).coerceIn(0L, totalDurMs)
                                    hudSeekTargetMs = target
                                    hudSeekDurationMs = totalDurMs
                                    hudSeekDeltaMs = target - startPosMs
                                    hudFraction = (target.toFloat() / totalDurMs.toFloat()).coerceIn(0f, 1f)
                                    hudKind = TouchHudKind.SEEK
                                }

                                ActiveDragAxis.VERTICAL_BRIGHTNESS -> {
                                    change.consume()
                                    val sensitivity = (heightPx * 0.62f).coerceAtLeast(180f)
                                    val next = (startBrightness - totalDy / sensitivity).coerceIn(0.02f, 1f)
                                    applyWindowBrightness(activity, next)
                                    hudFraction = next
                                    hudKind = TouchHudKind.BRIGHTNESS
                                }

                                ActiveDragAxis.VERTICAL_VOLUME -> {
                                    change.consume()
                                    val sensitivity = (heightPx * 0.62f).coerceAtLeast(180f)
                                    val next = (startVolume - totalDy / sensitivity).coerceIn(0f, 1f)
                                    val volIdx = (next * maxVolume).roundToInt().coerceIn(0, maxVolume)
                                    runCatching {
                                        audioManager?.setStreamVolume(AudioManager.STREAM_MUSIC, volIdx, 0)
                                    }
                                    hudFraction = next
                                    hudKind = TouchHudKind.VOLUME
                                }

                                ActiveDragAxis.NONE -> Unit
                            }
                        }
                    }
                }
        )

        // 2x speed boost floating top pill
        AnimatedVisibility(
            visible = isSpeedBoosting,
            enter = fadeIn(),
            exit = fadeOut(),
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = 26.dp)
                .zIndex(30f)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier
                    .clip(RoundedCornerShape(999.dp))
                    .background(Color(0xD90A101E))
                    .border(1.dp, TvAccentBlue.copy(alpha = 0.65f), RoundedCornerShape(999.dp))
                    .padding(horizontal = 18.dp, vertical = 9.dp)
            ) {
                Text(
                    text = "▶▶",
                    color = TvAccentBlue,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "2.0x 倍速播放中",
                    color = Color.White,
                    fontSize = 13.5.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }

        // Center HUD for Brightness / Volume / Horizontal Seek / Double-Tap ±10s
        AnimatedVisibility(
            visible = hudKind != TouchHudKind.NONE,
            enter = fadeIn(),
            exit = fadeOut(),
            modifier = Modifier
                .align(Alignment.Center)
                .zIndex(28f)
        ) {
            when (hudKind) {
                TouchHudKind.BRIGHTNESS, TouchHudKind.VOLUME -> {
                    val isBrightness = hudKind == TouchHudKind.BRIGHTNESS
                    val pct = (hudFraction * 100f).roundToInt().coerceIn(0, 100)
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        modifier = Modifier
                            .clip(RoundedCornerShape(18.dp))
                            .background(Color(0xDD080D19))
                            .border(1.dp, Color(0x33FFFFFF), RoundedCornerShape(18.dp))
                            .padding(horizontal = 20.dp, vertical = 14.dp)
                    ) {
                        GestureMiniIcon(
                            isBrightness = isBrightness,
                            muted = !isBrightness && pct == 0,
                            tint = if (isBrightness) TvAccentAmber else TvAccentBlue
                        )
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween,
                                modifier = Modifier.width(136.dp)
                            ) {
                                Text(
                                    text = if (isBrightness) "屏幕亮度" else "媒体音量",
                                    color = TvTextSecondary,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Medium
                                )
                                Text(
                                    text = "$pct%",
                                    color = Color.White,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Box(
                                modifier = Modifier
                                    .width(136.dp)
                                    .height(5.dp)
                                    .clip(RoundedCornerShape(999.dp))
                                    .background(Color(0x33FFFFFF))
                            ) {
                                Box(
                                    modifier = Modifier
                                        .width((136f * hudFraction.coerceIn(0f, 1f)).dp)
                                        .height(5.dp)
                                        .clip(RoundedCornerShape(999.dp))
                                        .background(if (isBrightness) TvAccentAmber else TvAccentBlue)
                                )
                            }
                        }
                    }
                }

                TouchHudKind.SEEK -> {
                    val sign = if (hudSeekDeltaMs >= 0L) "+" else "-"
                    val absDeltaSec = abs(hudSeekDeltaMs) / 1000L
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier
                            .clip(RoundedCornerShape(18.dp))
                            .background(Color(0xE0080D19))
                            .border(1.dp, Color(0x33FFFFFF), RoundedCornerShape(18.dp))
                            .padding(horizontal = 24.dp, vertical = 14.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = formatGestureTime(hudSeekTargetMs),
                                color = Color.White,
                                fontSize = 19.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "/ ${formatGestureTime(hudSeekDurationMs)}",
                                color = TvTextSecondary,
                                fontSize = 14.sp
                            )
                        }
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = "${sign}${absDeltaSec}秒",
                            color = TvAccentBlue,
                            fontSize = 12.5.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                        Spacer(Modifier.height(8.dp))
                        Box(
                            modifier = Modifier
                                .width(172.dp)
                                .height(4.dp)
                                .clip(RoundedCornerShape(999.dp))
                                .background(Color(0x33FFFFFF))
                        ) {
                            Box(
                                modifier = Modifier
                                    .width((172f * hudFraction.coerceIn(0f, 1f)).dp)
                                    .height(4.dp)
                                    .clip(RoundedCornerShape(999.dp))
                                    .background(TvAccentBlue)
                            )
                        }
                    }
                }

                TouchHudKind.DOUBLE_TAP_SEEK -> {
                    val isForward = hudSeekDeltaMs >= 0L
                    val sec = abs(hudSeekDeltaMs) / 1000L
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier
                            .clip(RoundedCornerShape(999.dp))
                            .background(Color(0xDC080D19))
                            .border(1.dp, Color(0x33FFFFFF), RoundedCornerShape(999.dp))
                            .padding(horizontal = 20.dp, vertical = 11.dp)
                    ) {
                        Text(
                            text = if (isForward) "快进 ${sec}秒 »" else "« 快退 ${sec}秒",
                            color = Color.White,
                            fontSize = 14.5.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                TouchHudKind.NONE -> Unit
            }
        }

        // Left-edge Screen Lock button (anti-accidental palm touch for tablets)
        AnimatedVisibility(
            visible = if (isLocked) lockedButtonHintVisible else showLockButton,
            enter = fadeIn(),
            exit = fadeOut(),
            modifier = Modifier
                .align(Alignment.CenterStart)
                .padding(start = 24.dp)
                .zIndex(32f)
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(46.dp)
                    .clip(CircleShape)
                    .background(if (isLocked) TvAccentBlue.copy(alpha = 0.28f) else Color(0xAA0A101E))
                    .border(
                        width = 1.dp,
                        color = if (isLocked) TvAccentBlue else Color(0x44FFFFFF),
                        shape = CircleShape
                    )
                    .clickable(onClick = onToggleLock)
            ) {
                LockMiniIcon(
                    locked = isLocked,
                    tint = if (isLocked) TvAccentBlue else Color.White
                )
            }
        }
    }
}

@Composable
private fun GestureMiniIcon(
    isBrightness: Boolean,
    muted: Boolean,
    tint: Color
) {
    Canvas(modifier = Modifier.size(22.dp)) {
        val cx = size.width / 2f
        val cy = size.height / 2f
        if (isBrightness) {
            drawCircle(color = tint, radius = size.minDimension * 0.22f, center = Offset(cx, cy))
            val innerR = size.minDimension * 0.32f
            val outerR = size.minDimension * 0.46f
            for (i in 0 until 8) {
                val angle = (i * 45.0) * PI / 180.0
                val x1 = cx + (cos(angle) * innerR).toFloat()
                val y1 = cy + (sin(angle) * innerR).toFloat()
                val x2 = cx + (cos(angle) * outerR).toFloat()
                val y2 = cy + (sin(angle) * outerR).toFloat()
                drawLine(
                    color = tint,
                    start = Offset(x1, y1),
                    end = Offset(x2, y2),
                    strokeWidth = 2.dp.toPx(),
                    cap = StrokeCap.Round
                )
            }
        } else {
            // Speaker cone
            val w = size.width
            val h = size.height
            drawRoundRect(
                color = tint,
                topLeft = Offset(w * 0.14f, h * 0.36f),
                size = Size(w * 0.22f, h * 0.28f),
                cornerRadius = CornerRadius(2.dp.toPx(), 2.dp.toPx())
            )
            drawLine(
                color = tint,
                start = Offset(w * 0.34f, h * 0.38f),
                end = Offset(w * 0.56f, h * 0.20f),
                strokeWidth = 2.2.dp.toPx(),
                cap = StrokeCap.Round
            )
            drawLine(
                color = tint,
                start = Offset(w * 0.34f, h * 0.62f),
                end = Offset(w * 0.56f, h * 0.80f),
                strokeWidth = 2.2.dp.toPx(),
                cap = StrokeCap.Round
            )
            drawLine(
                color = tint,
                start = Offset(w * 0.56f, h * 0.20f),
                end = Offset(w * 0.56f, h * 0.80f),
                strokeWidth = 2.2.dp.toPx(),
                cap = StrokeCap.Round
            )
            if (muted) {
                drawLine(
                    color = Color(0xFFFB7185),
                    start = Offset(w * 0.68f, h * 0.34f),
                    end = Offset(w * 0.90f, h * 0.66f),
                    strokeWidth = 2.dp.toPx(),
                    cap = StrokeCap.Round
                )
                drawLine(
                    color = Color(0xFFFB7185),
                    start = Offset(w * 0.90f, h * 0.34f),
                    end = Offset(w * 0.68f, h * 0.66f),
                    strokeWidth = 2.dp.toPx(),
                    cap = StrokeCap.Round
                )
            } else {
                drawArc(
                    color = tint,
                    startAngle = -45f,
                    sweepAngle = 90f,
                    useCenter = false,
                    topLeft = Offset(w * 0.52f, h * 0.30f),
                    size = Size(w * 0.26f, h * 0.40f),
                    style = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round)
                )
                drawArc(
                    color = tint.copy(alpha = 0.7f),
                    startAngle = -45f,
                    sweepAngle = 90f,
                    useCenter = false,
                    topLeft = Offset(w * 0.58f, h * 0.18f),
                    size = Size(w * 0.36f, h * 0.64f),
                    style = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round)
                )
            }
        }
    }
}

@Composable
private fun LockMiniIcon(
    locked: Boolean,
    tint: Color
) {
    Canvas(modifier = Modifier.size(20.dp)) {
        val w = size.width
        val h = size.height
        val stroke = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round)
        // Shackle
        drawArc(
            color = tint,
            startAngle = if (locked) 180f else 195f,
            sweepAngle = if (locked) 180f else 135f,
            useCenter = false,
            topLeft = Offset(w * 0.28f, h * 0.14f),
            size = Size(w * 0.44f, h * 0.44f),
            style = stroke
        )
        // Body
        drawRoundRect(
            color = tint,
            topLeft = Offset(w * 0.20f, h * 0.46f),
            size = Size(w * 0.60f, h * 0.42f),
            cornerRadius = CornerRadius(3.dp.toPx(), 3.dp.toPx()),
            style = stroke
        )
        // Keyhole dot
        drawCircle(
            color = tint,
            radius = 1.6.dp.toPx(),
            center = Offset(w * 0.50f, h * 0.67f)
        )
    }
}
