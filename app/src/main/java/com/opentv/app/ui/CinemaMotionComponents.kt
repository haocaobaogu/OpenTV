package com.opentv.app.ui

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.TrafficStats
import android.os.Process
import android.os.SystemClock
import android.util.LruCache
import android.view.inputmethod.InputMethodManager
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.focusable
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Backspace
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Forward10
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Replay10
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.SkipNext
import androidx.compose.material.icons.rounded.SkipPrevious
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.State
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.IntOffset
import kotlin.math.roundToInt
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.MotionDurationScale
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.onPreviewKeyEvent
import androidx.compose.ui.input.key.type
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.FilterQuality
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import com.opentv.app.model.NavTab
import com.opentv.app.player.PlaybackProgressState
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.sync.Semaphore
import kotlinx.coroutines.sync.withPermit
import kotlinx.coroutines.withContext
import java.io.ByteArrayOutputStream
import java.io.File
import java.net.HttpURLConnection
import java.net.URL
import java.security.MessageDigest
import java.util.Locale
import java.util.concurrent.ConcurrentHashMap
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

val TvBgDeep = Color(0xFF05080F)
val TvSurface = Color(0x14FFFFFF)
val TvSurfaceRaised = Color(0x22FFFFFF)
val TvBorderSubtle = Color(0x22FFFFFF)
val TvTextPrimary = Color(0xFFF5F8FD)
val TvTextSecondary = Color(0xFF9AA8BC)
val TvAccentBlue = Color(0xFF38BDF8)
val TvAccentEmerald = Color(0xFF34D399)
val TvAccentAmber = Color(0xFFFBBF24)
val TvAccentIndigo = Color(0xFF818CF8)
val TvAccentRose = Color(0xFFFB7185)
val TvGlassPanelTop = Color(0xEA0A1120)
val TvGlassPanelBottom = Color(0xDC0E172A)
val TvGlassBorder = Color(0x28FFFFFF)
val TvGlassBrush = Brush.verticalGradient(listOf(TvGlassPanelTop, TvGlassPanelBottom))

data class TvLayoutMetrics(
    val screenWidthDp: Int = 960,
    val screenHeightDp: Int = 540,
    val horizontalPadding: Dp = 36.dp,
    val headerHeight: Dp = 62.dp,
    val railDrawerWidth: Dp = 248.dp,
    val liveGridColumns: Int = 4,
    val vodGridColumns: Int = 6,
    val episodeGridColumns: Int = 5,
    val isCompact: Boolean = false,
    val isWide: Boolean = false
)

val LocalTvMetrics = compositionLocalOf { TvLayoutMetrics() }
val LocalContentFocusRequester = compositionLocalOf<FocusRequester?> { null }

@Composable
fun rememberTvLayoutMetrics(): TvLayoutMetrics {
    val cfg = LocalConfiguration.current
    val w = cfg.screenWidthDp.coerceAtLeast(320)
    val h = cfg.screenHeightDp.coerceAtLeast(240)
    return remember(w, h) {
        when {
            w < 780 -> TvLayoutMetrics(
                screenWidthDp = w,
                screenHeightDp = h,
                horizontalPadding = 22.dp,
                headerHeight = 54.dp,
                railDrawerWidth = 220.dp,
                liveGridColumns = 3,
                vodGridColumns = 6,
                episodeGridColumns = 4,
                isCompact = true,
                isWide = false
            )
            w >= 1180 -> TvLayoutMetrics(
                screenWidthDp = w,
                screenHeightDp = h,
                horizontalPadding = 48.dp,
                headerHeight = 70.dp,
                railDrawerWidth = 272.dp,
                liveGridColumns = 5,
                vodGridColumns = 6,
                episodeGridColumns = 6,
                isCompact = false,
                isWide = true
            )
            else -> TvLayoutMetrics(
                screenWidthDp = w,
                screenHeightDp = h,
                horizontalPadding = 36.dp,
                headerHeight = 62.dp,
                railDrawerWidth = 248.dp,
                liveGridColumns = 4,
                vodGridColumns = 6,
                episodeGridColumns = 5,
                isCompact = false,
                isWide = false
            )
        }
    }
}

val Shape10 = RoundedCornerShape(10.dp)
val Shape12 = RoundedCornerShape(12.dp)
val Shape14 = RoundedCornerShape(14.dp)
val Shape16 = RoundedCornerShape(16.dp)
val Shape18 = RoundedCornerShape(18.dp)
val Shape22 = RoundedCornerShape(22.dp)
val Shape24 = RoundedCornerShape(24.dp)

private val PosterFallbackBrush = Brush.linearGradient(
    colors = listOf(Color(0xFF162033), Color(0xFF0B101A))
)
private val FocusSheenBrush = Brush.verticalGradient(
    colors = listOf(Color(0x2EFFFFFF), Color.Transparent)
)

object TvMotionScale : MotionDurationScale {
    override val scaleFactor: Float = 1f
}

/**
 * Draw-phase frame clock (0f..2π) driven by Compose choreographer frames so live
 * equalizers and the 3D FM deck stay smooth even when TV ANIMATOR_DURATION_SCALE = 0.
 */
@Composable
fun rememberTvMotionPhase(
    active: Boolean,
    periodMs: Long = 1100L
): State<Float> {
    val phaseState = remember { mutableFloatStateOf(0f) }
    LaunchedEffect(active, periodMs) {
        if (!active) return@LaunchedEffect
        val periodNs = (periodMs.coerceAtLeast(200L) * 1_000_000L).toDouble()
        val fullRad = (2.0 * PI)
        var startNs = 0L
        while (true) {
            withFrameNanos { frameNs ->
                if (startNs == 0L) startNs = frameNs
                val frac = ((frameNs - startNs).toDouble() % periodNs) / periodNs
                phaseState.floatValue = (frac * fullRad).toFloat()
            }
        }
    }
    return phaseState
}

private data class CinemaBackdropPalette(
    val primaryOrb: Color,
    val secondaryOrb: Color,
    val horizonWash: Color
)

private fun paletteForTab(tab: NavTab): CinemaBackdropPalette = when (tab) {
    NavTab.LIVE -> CinemaBackdropPalette(
        primaryOrb = Color(0xFF2563EB),
        secondaryOrb = Color(0xFF0EA5E9),
        horizonWash = Color(0xFF0C1526)
    )
    NavTab.VOD -> CinemaBackdropPalette(
        primaryOrb = Color(0xFF9D174D),
        secondaryOrb = Color(0xFF0284C7),
        horizonWash = Color(0xFF130F21)
    )
    NavTab.FM -> CinemaBackdropPalette(
        primaryOrb = Color(0xFFD97706),
        secondaryOrb = Color(0xFF0EA5E9),
        horizonWash = Color(0xFF14110D)
    )
    NavTab.FAVORITES -> CinemaBackdropPalette(
        primaryOrb = Color(0xFFE11D48),
        secondaryOrb = Color(0xFF0284C7),
        horizonWash = Color(0xFF140D1B)
    )
    NavTab.SETTINGS -> CinemaBackdropPalette(
        primaryOrb = Color(0xFF6366F1),
        secondaryOrb = Color(0xFF10B981),
        horizonWash = Color(0xFF0C1322)
    )
}

@Composable
fun CinemaAmbientBackdrop(
    activeTab: NavTab,
    modifier: Modifier = Modifier
) {
    var fromPalette by remember { mutableStateOf(paletteForTab(activeTab)) }
    var toPalette by remember { mutableStateOf(paletteForTab(activeTab)) }
    val blendAnim = remember { Animatable(1f) }

    LaunchedEffect(activeTab) {
        val cur = CinemaBackdropPalette(
            primaryOrb = lerp(fromPalette.primaryOrb, toPalette.primaryOrb, blendAnim.value),
            secondaryOrb = lerp(fromPalette.secondaryOrb, toPalette.secondaryOrb, blendAnim.value),
            horizonWash = lerp(fromPalette.horizonWash, toPalette.horizonWash, blendAnim.value)
        )
        fromPalette = cur
        toPalette = paletteForTab(activeTab)
        withContext(TvMotionScale) {
            blendAnim.snapTo(0f)
            blendAnim.animateTo(
                targetValue = 1f,
                animationSpec = tween(durationMillis = 560, easing = FastOutSlowInEasing)
            )
        }
    }

    Canvas(modifier = modifier.fillMaxSize()) {
        val p = blendAnim.value.coerceIn(0f, 1f)
        val orb1 = lerp(fromPalette.primaryOrb, toPalette.primaryOrb, p)
        val orb2 = lerp(fromPalette.secondaryOrb, toPalette.secondaryOrb, p)
        val wash = lerp(fromPalette.horizonWash, toPalette.horizonWash, p)
        val w = size.width
        val h = size.height

        drawRect(
            brush = Brush.verticalGradient(
                0.0f to wash,
                0.42f to Color(0xFF060911),
                1.0f to Color(0xFF030509)
            )
        )

        val c1 = Offset(w * 0.18f, h * 0.06f)
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    orb1.copy(alpha = 0.24f),
                    orb1.copy(alpha = 0.08f),
                    Color.Transparent
                ),
                center = c1,
                radius = w * 0.54f
            ),
            radius = w * 0.54f,
            center = c1
        )

        val c2 = Offset(w * 0.86f, h * 0.84f)
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    orb2.copy(alpha = 0.19f),
                    orb2.copy(alpha = 0.06f),
                    Color.Transparent
                ),
                center = c2,
                radius = w * 0.48f
            ),
            radius = w * 0.48f,
            center = c2
        )

        val topLight = Offset(w * 0.5f, -h * 0.08f)
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    Color(0x18E2E8F0),
                    Color(0x0694A3B8),
                    Color.Transparent
                ),
                center = topLight,
                radius = w * 0.36f
            ),
            radius = w * 0.36f,
            center = topLight
        )

        drawRect(
            brush = Brush.radialGradient(
                0.0f to Color.Transparent,
                0.68f to Color.Transparent,
                1.0f to Color(0x78020408),
                center = Offset(w * 0.5f, h * 0.46f),
                radius = w * 0.78f
            )
        )
    }
}

@Composable
fun CinemaTabStage(
    activeTab: NavTab,
    modifier: Modifier = Modifier,
    content: @Composable (NavTab) -> Unit
) {
    var previousOrdinal by remember { mutableIntStateOf(activeTab.ordinal) }
    var slideDirection by remember { mutableIntStateOf(1) }
    val transitionAnim = remember { Animatable(1f) }

    LaunchedEffect(activeTab) {
        val nextOrd = activeTab.ordinal
        if (nextOrd != previousOrdinal) {
            slideDirection = if (nextOrd > previousOrdinal) 1 else -1
            previousOrdinal = nextOrd
            withContext(TvMotionScale) {
                transitionAnim.snapTo(0f)
                transitionAnim.animateTo(
                    targetValue = 1f,
                    animationSpec = tween(durationMillis = 320, easing = FastOutSlowInEasing)
                )
            }
        }
    }

    val p = transitionAnim.value.coerceIn(0f, 1f)
    Box(
        modifier = modifier.graphicsLayer {
            alpha = (0.18f + 0.82f * p).coerceIn(0f, 1f)
            val s = 0.972f + 0.028f * p
            scaleX = s
            scaleY = s
            translationX = (1f - p) * slideDirection * 42f
        }
    ) {
        content(activeTab)
    }
}

@Composable
fun TvFadeOverlay(
    visible: Boolean,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    val alphaAnim = remember { Animatable(if (visible) 1f else 0f) }
    LaunchedEffect(visible) {
        withContext(TvMotionScale) {
            alphaAnim.animateTo(
                targetValue = if (visible) 1f else 0f,
                animationSpec = tween(durationMillis = if (visible) 190 else 220)
            )
        }
    }
    val p = alphaAnim.value
    if (p <= 0.01f) return
    Box(
        modifier = modifier.graphicsLayer {
            alpha = p.coerceIn(0f, 1f)
            translationY = (1f - p) * 18f
        }
    ) {
        content()
    }
}

@Composable
fun CinemaFluidSpinner(
    size: Dp = 46.dp,
    accentColor: Color = Color.White,
    modifier: Modifier = Modifier
) {
    val phaseAnim by rememberTvMotionPhase(active = true, periodMs = 1250L)

    Box(
        modifier = modifier
            .size(size)
            .drawWithCache {
                val strokePx = this.size.minDimension * 0.078f
                val inset = strokePx * 1.4f
                val arcSize = Size(this.size.width - inset * 2f, this.size.height - inset * 2f)
                val innerInset = this.size.minDimension * 0.27f
                val innerSize = Size(this.size.width - innerInset * 2f, this.size.height - innerInset * 2f)
                val outerStroke = Stroke(width = strokePx, cap = StrokeCap.Round)
                val trackStroke = Stroke(width = strokePx * 0.72f)
                val innerStroke = Stroke(width = strokePx * 0.62f, cap = StrokeCap.Round)
                val cometBrush = Brush.sweepGradient(
                    0.0f to Color.Transparent,
                    0.28f to Color(0x5538BDF8),
                    0.68f to Color(0xFF60A5FA),
                    1.0f to Color.White
                )
                val innerBrush = Brush.sweepGradient(
                    0.0f to Color.Transparent,
                    0.45f to Color(0x882DD4BF),
                    1.0f to accentColor
                )
                val centerOffset = Offset(this.size.width * 0.5f, this.size.height * 0.5f)
                val auraBrush = Brush.radialGradient(
                    colors = listOf(Color(0x5538BDF8), Color(0x1860A5FA), Color.Transparent),
                    center = centerOffset,
                    radius = this.size.minDimension * 0.78f
                )

                onDrawBehind {
                    val normPhase = (phaseAnim / (2f * PI.toFloat())).coerceIn(0f, 1f)
                    val outerRotation = normPhase * 360f
                    val sweepWave = (sin(phaseAnim) + 1f) * 0.5f
                    val sweepAngle = 82f + sweepWave * 140f
                    val innerRotation = 360f - normPhase * 540f
                    val auraScale = 0.58f + sweepWave * 0.42f

                    drawCircle(
                        brush = auraBrush,
                        radius = this.size.minDimension * 0.78f,
                        alpha = auraScale
                    )

                    drawArc(
                        color = accentColor.copy(alpha = 0.14f),
                        startAngle = 0f,
                        sweepAngle = 360f,
                        useCenter = false,
                        topLeft = Offset(inset, inset),
                        size = arcSize,
                        style = trackStroke
                    )

                    rotate(degrees = outerRotation, pivot = center) {
                        drawArc(
                            brush = cometBrush,
                            startAngle = 0f,
                            sweepAngle = sweepAngle,
                            useCenter = false,
                            topLeft = Offset(inset, inset),
                            size = arcSize,
                            style = outerStroke
                        )
                    }

                    rotate(degrees = innerRotation, pivot = center) {
                        drawArc(
                            brush = innerBrush,
                            startAngle = 0f,
                            sweepAngle = 112f,
                            useCenter = false,
                            topLeft = Offset(innerInset, innerInset),
                            size = innerSize,
                            style = innerStroke
                        )
                    }
                }
            }
    )
}

private fun readAppRxBytes(): Long {
    val uidBytes = TrafficStats.getUidRxBytes(Process.myUid())
    if (uidBytes >= 0L) return uidBytes
    return TrafficStats.getTotalRxBytes().coerceAtLeast(0L)
}

private fun formatNetworkSpeed(bytesPerSec: Long): String = when {
    bytesPerSec < 0L -> "测速中..."
    bytesPerSec >= 1024L * 1024L -> String.format(Locale.US, "%.2f MB/s", bytesPerSec / (1024.0 * 1024.0))
    bytesPerSec >= 1024L -> String.format(Locale.US, "%.0f KB/s", bytesPerSec / 1024.0)
    bytesPerSec > 0L -> "$bytesPerSec B/s"
    else -> "0 KB/s"
}

@Composable
fun CinemaBufferingOverlay(
    visible: Boolean,
    title: String,
    subtitle: String,
    isLive: Boolean
) {
    val visibilityAnim = remember { Animatable(if (visible) 1f else 0f) }
    LaunchedEffect(visible) {
        withContext(TvMotionScale) {
            visibilityAnim.animateTo(
                targetValue = if (visible) 1f else 0f,
                animationSpec = tween(durationMillis = if (visible) 200 else 160)
            )
        }
    }

    var speedBytesPerSec by remember { mutableLongStateOf(-1L) }
    var stalledSamples by remember { mutableIntStateOf(0) }
    var speedSamples by remember { mutableStateOf(FloatArray(8) { 0.14f }) }

    LaunchedEffect(visible) {
        if (!visible) {
            speedBytesPerSec = -1L
            stalledSamples = 0
            speedSamples = FloatArray(8) { 0.14f }
            return@LaunchedEffect
        }
        var emaSpeed = -1.0
        var lastBytes = withContext(Dispatchers.IO) { readAppRxBytes() }
        var lastTimeMs = SystemClock.elapsedRealtime()
        while (true) {
            delay(500L)
            val nowBytes = withContext(Dispatchers.IO) { readAppRxBytes() }
            val nowTimeMs = SystemClock.elapsedRealtime()
            val dtMs = (nowTimeMs - lastTimeMs).coerceAtLeast(1L)
            val deltaBytes = (nowBytes - lastBytes).coerceAtLeast(0L)
            val instantSpeed = (deltaBytes * 1000L) / dtMs
            lastBytes = nowBytes
            lastTimeMs = nowTimeMs

            emaSpeed = if (emaSpeed < 0.0) {
                instantSpeed.toDouble()
            } else {
                emaSpeed * 0.45 + instantSpeed * 0.55
            }
            val smoothed = emaSpeed.roundToInt().toLong().coerceAtLeast(0L)
            speedBytesPerSec = smoothed
            stalledSamples = if (instantSpeed == 0L) stalledSamples + 1 else 0

            // Normalize log-like scale against 3.5 MB/s for clean 8-bar sparkline
            val barNorm = (smoothed.toFloat() / (3.5f * 1024f * 1024f)).coerceIn(0.08f, 1.0f)
            val shifted = FloatArray(8)
            for (i in 0 until 7) {
                shifted[i] = speedSamples[i + 1]
            }
            shifted[7] = barNorm
            speedSamples = shifted
        }
    }

    val alphaVal = visibilityAnim.value
    if (alphaVal <= 0.01f) return

    val isStalled = speedBytesPerSec >= 0L && stalledSamples >= 5
    val telemetryColor = when {
        speedBytesPerSec < 0L -> Color(0xFF93C5FD)
        isStalled || speedBytesPerSec < 100L * 1024L -> Color(0xFFF59E0B)
        speedBytesPerSec >= 800L * 1024L -> Color(0xFF34D399)
        else -> Color(0xFF38BDF8)
    }

    val textShadow = Shadow(
        color = Color(0xDD000000),
        offset = Offset(0f, 1.8f),
        blurRadius = 10f
    )
    val stateLabel = if (isStalled) "信号波动" else if (isLive) "正在缓冲" else "高速加载"
    val subLine = buildString {
        append(stateLabel)
        val cleanSub = subtitle.trim()
        if (cleanSub.isNotEmpty()) {
            append(" · ")
            append(cleanSub)
        }
    }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .graphicsLayer {
                    alpha = alphaVal
                    val s = 0.93f + 0.07f * alphaVal
                    scaleX = s
                    scaleY = s
                }
                .padding(horizontal = 24.dp)
        ) {
            CinemaFluidSpinner(size = 52.dp, accentColor = Color.White)

            Spacer(Modifier.height(12.dp))

            Text(
                text = title.ifBlank { "正在连接频道" },
                style = TextStyle(
                    color = Color.White,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.SemiBold,
                    letterSpacing = 0.3.sp,
                    shadow = textShadow
                ),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(Modifier.height(3.dp))

            Text(
                text = subLine,
                style = TextStyle(
                    color = if (isStalled) telemetryColor else Color(0xDCE2E8F0),
                    fontSize = 12.5.sp,
                    fontWeight = FontWeight.Medium,
                    shadow = textShadow
                ),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(Modifier.height(8.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(6.dp)
                        .clip(CircleShape)
                        .background(telemetryColor)
                )
                Text(
                    text = formatNetworkSpeed(speedBytesPerSec),
                    style = TextStyle(
                        color = telemetryColor,
                        fontSize = 13.sp,
                        fontFamily = FontFamily.Monospace,
                        fontWeight = FontWeight.Bold,
                        shadow = textShadow
                    )
                )
                // Bare 8-bar live throughput sparkline
                Canvas(
                    modifier = Modifier
                        .width(38.dp)
                        .height(14.dp)
                ) {
                    val barCount = speedSamples.size
                    val gap = 2.dp.toPx()
                    val barW = ((size.width - gap * (barCount - 1)) / barCount).coerceAtLeast(2.dp.toPx())
                    for (i in 0 until barCount) {
                        val v = speedSamples[i].coerceIn(0.12f, 1.0f)
                        val h = (size.height * v).coerceAtLeast(2.5.dp.toPx())
                        val x = i * (barW + gap)
                        val fade = 0.42f + (i.toFloat() / (barCount - 1)) * 0.58f
                        drawRoundRect(
                            color = telemetryColor.copy(alpha = fade),
                            topLeft = Offset(x, size.height - h),
                            size = Size(barW, h),
                            cornerRadius = CornerRadius(barW / 2f, barW / 2f)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun TvFocusCard(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    shape: RoundedCornerShape = Shape16,
    containerColor: Color = TvSurface,
    focusedColor: Color = TvSurfaceRaised,
    selected: Boolean = false,
    focusScale: Float = 1.06f,
    onFocused: (() -> Unit)? = null,
    content: @Composable BoxScope.(isFocused: Boolean) -> Unit
) {
    var isFocused by remember { mutableStateOf(false) }
    val focusProgress = remember { Animatable(0f) }

    LaunchedEffect(isFocused) {
        withContext(TvMotionScale) {
            focusProgress.animateTo(
                targetValue = if (isFocused) 1f else 0f,
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioLowBouncy,
                    stiffness = 380f
                )
            )
        }
    }

    val p = focusProgress.value.coerceIn(0f, 1.15f)
    val pc = p.coerceIn(0f, 1f)
    val bg = lerp(containerColor, focusedColor, pc)
    val baseBorder = if (selected) TvAccentBlue.copy(alpha = 0.52f) else TvBorderSubtle
    val borderColor = lerp(baseBorder, Color.White.copy(alpha = 0.94f), pc)
    val clampedFocusScale = focusScale.coerceAtMost(1.055f)
    val scale = 1f + (clampedFocusScale - 1f) * p
    val borderWidth = if (pc > 0.25f) 2.dp else 1.dp

    Box(
        modifier = modifier
            .zIndex(if (isFocused) 12f else 0f)
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
                shadowElevation = if (pc > 0.05f) 14.dp.toPx() * pc else 0f
                this.shape = shape
                clip = true
                ambientShadowColor = Color.White
                spotShadowColor = Color(0x6638BDF8)
            }
            .background(bg, shape)
            .border(borderWidth, borderColor, shape)
            .drawWithContent {
                drawContent()
                if (p > 0.05f) {
                    val sheenH = 22.dp.toPx().coerceAtMost(size.height)
                    drawRect(
                        brush = FocusSheenBrush,
                        topLeft = Offset.Zero,
                        size = Size(size.width, sheenH),
                        alpha = 0.60f * pc
                    )
                }
            }
            .onFocusChanged { state ->
                val now = state.isFocused
                if (now && !isFocused) {
                    onFocused?.invoke()
                }
                isFocused = now
            }
            .clickable(onClick = onClick)
    ) {
        content(isFocused)
    }
}

@Composable
fun TvActionButton(
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    primary: Boolean = false,
    accent: Color? = null,
    icon: androidx.compose.ui.graphics.vector.ImageVector? = null
) {
    var isFocused by remember { mutableStateOf(false) }
    val focusProgress = remember { Animatable(0f) }

    LaunchedEffect(isFocused) {
        withContext(TvMotionScale) {
            focusProgress.animateTo(
                targetValue = if (isFocused) 1f else 0f,
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioLowBouncy,
                    stiffness = 400f
                )
            )
        }
    }

    val p = focusProgress.value
    val pc = p.coerceIn(0f, 1f)
    val scale = 1f + 0.048f * p
    val baseBg = when {
        accent != null -> accent.copy(alpha = 0.22f)
        primary -> Color(0xFFEFF6FF)
        else -> Color(0x18FFFFFF)
    }
    val bg = lerp(baseBg, Color.White, pc)
    val baseFg = when {
        primary -> Color(0xFF070A12)
        accent != null -> accent
        else -> Color.White
    }
    val fg = lerp(baseFg, Color(0xFF070A12), pc)
    val borderColor = when {
        pc > 0.2f -> if (primary) TvAccentBlue else Color.White.copy(alpha = 0.95f)
        accent != null -> accent.copy(alpha = 0.35f)
        primary -> Color(0x40FFFFFF)
        else -> TvBorderSubtle
    }

    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .zIndex(if (isFocused) 10f else 0f)
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
                shadowElevation = if (pc > 0.05f) 14.dp.toPx() * pc else 0f
                shape = Shape14
                clip = true
                spotShadowColor = Color(0x8838BDF8)
            }
            .background(bg, Shape14)
            .border(if (pc > 0.2f) 2.dp else 1.dp, borderColor, Shape14)
            .onFocusChanged { isFocused = it.isFocused }
            .clickable(onClick = onClick)
            .padding(horizontal = 22.dp, vertical = 10.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(7.dp)
        ) {
            if (icon != null) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = fg,
                    modifier = Modifier.size(16.dp)
                )
            }
            Text(
                text = label,
                color = fg,
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                maxLines = 1
            )
        }
    }
}

@Composable
fun TvSearchIcon(
    tint: Color,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val sw = w * 0.095f
        val stroke = Stroke(width = sw, cap = StrokeCap.Round, join = StrokeJoin.Round)
        drawCircle(
            color = tint.copy(alpha = 0.14f),
            radius = w * 0.29f,
            center = Offset(w * 0.43f, h * 0.43f)
        )
        drawCircle(
            color = tint,
            radius = w * 0.29f,
            center = Offset(w * 0.43f, h * 0.43f),
            style = stroke
        )
        drawLine(
            color = tint,
            start = Offset(w * 0.65f, h * 0.65f),
            end = Offset(w * 0.87f, h * 0.87f),
            strokeWidth = sw * 1.15f,
            cap = StrokeCap.Round
        )
    }
}

@Composable
fun TvChevronBackIcon(
    tint: Color,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val stroke = Stroke(
            width = (w * 0.135f).coerceAtLeast(1.8.dp.toPx()),
            cap = StrokeCap.Round,
            join = StrokeJoin.Round
        )
        val path = Path().apply {
            moveTo(w * 0.62f, h * 0.18f)
            lineTo(w * 0.30f, h * 0.50f)
            lineTo(w * 0.62f, h * 0.82f)
        }
        drawPath(path = path, color = tint, style = stroke)
    }
}

@Composable
fun TvCloseIcon(
    tint: Color,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val sw = (w * 0.135f).coerceAtLeast(1.6.dp.toPx())
        drawLine(tint, Offset(w * 0.24f, h * 0.24f), Offset(w * 0.76f, h * 0.76f), sw, StrokeCap.Round)
        drawLine(tint, Offset(w * 0.76f, h * 0.24f), Offset(w * 0.24f, h * 0.76f), sw, StrokeCap.Round)
    }
}

@Composable
fun TvBackButton(
    label: String = "返回",
    onClick: () -> Unit,
    compact: Boolean = false,
    modifier: Modifier = Modifier
) {
    var isFocused by remember { mutableStateOf(false) }
    val focusProgress = remember { Animatable(0f) }

    LaunchedEffect(isFocused) {
        withContext(TvMotionScale) {
            focusProgress.animateTo(
                targetValue = if (isFocused) 1f else 0f,
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioLowBouncy,
                    stiffness = 420f
                )
            )
        }
    }

    val p = focusProgress.value.coerceIn(0f, 1.1f)
    val pc = p.coerceIn(0f, 1f)
    val bg = lerp(Color(0x1CFFFFFF), Color.White, pc)
    val rim = lerp(Color(0x30FFFFFF), Color.White, pc)
    val fg = lerp(Color(0xF5FFFFFF), TvBgDeep, pc)
    val iconColor = lerp(TvAccentBlue.copy(alpha = 0.95f), TvBgDeep, pc)
    val scale = 1f + 0.052f * p

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(if (compact) 5.dp else 6.dp),
        modifier = modifier
            .zIndex(if (isFocused) 12f else 0f)
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
                shadowElevation = if (pc > 0.05f) 14.dp.toPx() * pc else 0f
                shape = CircleShape
                clip = true
                ambientShadowColor = Color.White
                spotShadowColor = Color(0x8838BDF8)
            }
            .background(bg, CircleShape)
            .border(width = if (pc > 0.2f) 1.5.dp else 1.dp, color = rim, shape = CircleShape)
            .onFocusChanged { isFocused = it.isFocused }
            .clickable(onClick = onClick)
            .padding(
                start = if (compact) 11.dp else 13.dp,
                end = if (compact) 14.dp else 17.dp,
                top = if (compact) 7.dp else 8.dp,
                bottom = if (compact) 7.dp else 8.dp
            )
    ) {
        TvChevronBackIcon(
            tint = iconColor,
            modifier = Modifier.size(if (compact) 14.dp else 15.dp)
        )
        Text(
            text = label,
            color = fg,
            fontSize = if (compact) 12.5.sp else 13.5.sp,
            fontWeight = FontWeight.SemiBold,
            maxLines = 1
        )
    }
}

@Composable
fun TvToolbarPillButton(
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    icon: ImageVector? = null,
    primary: Boolean = false,
    accent: Color? = null,
    activeBadge: String? = null
) {
    var isFocused by remember { mutableStateOf(false) }
    val focusProgress = remember { Animatable(0f) }

    LaunchedEffect(isFocused) {
        withContext(TvMotionScale) {
            focusProgress.animateTo(
                targetValue = if (isFocused) 1f else 0f,
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioLowBouncy,
                    stiffness = 420f
                )
            )
        }
    }

    val p = focusProgress.value
    val pc = p.coerceIn(0f, 1f)
    val scale = 1f + 0.052f * p
    val baseBg = when {
        accent != null -> accent.copy(alpha = 0.22f)
        primary -> Color(0x3838BDF8)
        else -> Color(0x1EFFFFFF)
    }
    val bg = lerp(baseBg, Color.White, pc)
    val baseFg = when {
        primary -> Color.White
        accent != null -> accent
        else -> Color(0xF5FFFFFF)
    }
    val fg = lerp(baseFg, Color(0xFF070A12), pc)

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(5.dp),
        modifier = modifier
            .zIndex(if (isFocused) 10f else 0f)
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
                shadowElevation = if (pc > 0.05f) 14.dp.toPx() * pc else 0f
                shape = CircleShape
                clip = true
                spotShadowColor = Color(0xAA38BDF8)
            }
            .background(bg, CircleShape)
            .then(
                if (pc > 0.2f) Modifier.border(2.dp, TvAccentBlue, CircleShape)
                else Modifier.border(1.dp, TvGlassBorder, CircleShape)
            )
            .onFocusChanged { isFocused = it.isFocused }
            .clickable(onClick = onClick)
            .padding(
                horizontal = if (label.isEmpty() && icon != null) 11.dp else 14.dp,
                vertical = 8.dp
            )
    ) {
        if (icon != null) {
            Icon(
                imageVector = icon,
                contentDescription = label.ifBlank { null },
                tint = fg,
                modifier = Modifier.size(16.dp)
            )
        }
        if (label.isNotEmpty()) {
            Text(
                text = label,
                color = fg,
                fontSize = 13.5.sp,
                fontWeight = FontWeight.SemiBold,
                maxLines = 1
            )
        }
        if (!activeBadge.isNullOrBlank()) {
            Text(
                text = activeBadge,
                color = if (isFocused) Color.White else TvAccentBlue,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                modifier = Modifier
                    .clip(CircleShape)
                    .background(if (isFocused) TvBgDeep.copy(alpha = 0.85f) else Color(0x2A38BDF8))
                    .padding(horizontal = 7.dp, vertical = 1.5.dp)
            )
        }
    }
}

@Composable
fun TvSearchInputBar(
    query: String,
    onQueryChange: (String) -> Unit,
    onSearch: (String) -> Unit,
    onClear: () -> Unit,
    placeholder: String,
    actionLabel: String = "搜索",
    isSearching: Boolean = false,
    compact: Boolean = false,
    accentColor: Color = TvAccentBlue,
    inputBoxModifier: Modifier = Modifier,
    onFocusAreaChanged: ((Boolean) -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val localView = LocalView.current
    val keyboardController = LocalSoftwareKeyboardController.current
    val focusManager = LocalFocusManager.current
    val textFieldFocusRequester = remember { FocusRequester() }

    var textFieldValue by remember {
        mutableStateOf(TextFieldValue(text = query, selection = TextRange(query.length)))
    }
    var rowHasFocus by remember { mutableStateOf(false) }
    var isInputBoxFocused by remember { mutableStateOf(false) }
    var isEditingText by remember { mutableStateOf(false) }
    var textFieldEverFocused by remember { mutableStateOf(false) }

    LaunchedEffect(query) {
        if (textFieldValue.text != query) {
            textFieldValue = TextFieldValue(text = query, selection = TextRange(query.length))
        }
    }

    DisposableEffect(Unit) {
        onDispose {
            keyboardController?.hide()
            runCatching {
                val imm = context.getSystemService(Context.INPUT_METHOD_SERVICE) as? InputMethodManager
                imm?.hideSoftInputFromWindow(localView.windowToken, 0)
            }
        }
    }

    LaunchedEffect(rowHasFocus, isEditingText) {
        onFocusAreaChanged?.invoke(rowHasFocus || isEditingText)
    }

    LaunchedEffect(isEditingText) {
        if (isEditingText) {
            textFieldEverFocused = false
            withFrameNanos { }
            runCatching { textFieldFocusRequester.requestFocus() }
            delay(80L)
            keyboardController?.show()
            runCatching {
                val imm = context.getSystemService(Context.INPUT_METHOD_SERVICE) as? InputMethodManager
                imm?.showSoftInput(localView, InputMethodManager.SHOW_IMPLICIT)
            }
        } else {
            keyboardController?.hide()
            runCatching {
                val imm = context.getSystemService(Context.INPUT_METHOD_SERVICE) as? InputMethodManager
                imm?.hideSoftInputFromWindow(localView.windowToken, 0)
            }
        }
    }

    fun moveCursor(delta: Int) {
        val len = textFieldValue.text.length
        val sel = textFieldValue.selection
        val nextPos = if (!sel.collapsed) {
            if (delta < 0) sel.min else sel.max
        } else {
            (sel.start + delta).coerceIn(0, len)
        }
        textFieldValue = textFieldValue.copy(selection = TextRange(nextPos))
    }

    fun deleteAtCursor() {
        val txt = textFieldValue.text
        if (txt.isEmpty()) return
        val start = textFieldValue.selection.min.coerceIn(0, txt.length)
        val end = textFieldValue.selection.max.coerceIn(0, txt.length)
        val (nextText, nextCursor) = if (start != end) {
            txt.removeRange(start, end) to start
        } else if (start > 0) {
            txt.removeRange(start - 1, start) to (start - 1)
        } else {
            txt to 0
        }
        textFieldValue = TextFieldValue(text = nextText, selection = TextRange(nextCursor))
        onQueryChange(nextText)
    }

    val hasQuery = textFieldValue.text.isNotEmpty()
    val inputHighlighted = isInputBoxFocused || isEditingText
    val barHeight = if (compact) 40.dp else 44.dp

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(if (compact) 6.dp else 8.dp),
        modifier = modifier
            .height(barHeight)
            .onFocusChanged {
                rowHasFocus = it.hasFocus
                onFocusAreaChanged?.invoke(it.hasFocus || isEditingText)
            }
    ) {

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight()
                .clip(CircleShape)
                .background(if (inputHighlighted) Color(0xCC11192B) else Color(0x88101626))
                .border(
                    width = if (inputHighlighted) 2.dp else 1.dp,
                    color = if (inputHighlighted) accentColor else Color(0x28FFFFFF),
                    shape = CircleShape
                )
                .then(
                    if (!isEditingText) {
                        inputBoxModifier
                            .onFocusChanged { isInputBoxFocused = it.isFocused }
                            .clickable {
                                textFieldEverFocused = false
                                isEditingText = true
                            }
                    } else Modifier
                )
                .padding(horizontal = if (compact) 14.dp else 16.dp)
        ) {
            TvSearchIcon(
                tint = if (inputHighlighted) accentColor else Color(0xCCE2E8F0),
                modifier = Modifier.size(if (compact) 16.dp else 17.dp)
            )
            Box(contentAlignment = Alignment.CenterStart, modifier = Modifier.weight(1f)) {
                if (isEditingText) {
                    if (textFieldValue.text.isEmpty()) {
                        Text(
                            text = placeholder,
                            color = Color(0x80F3F6FC),
                            fontSize = if (compact) 13.5.sp else 14.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    BasicTextField(
                        value = textFieldValue,
                        onValueChange = { next ->
                            textFieldValue = next
                            onQueryChange(next.text)
                        },
                        singleLine = true,
                        textStyle = TextStyle(
                            color = Color.White,
                            fontSize = if (compact) 14.sp else 15.sp,
                            fontWeight = FontWeight.Medium
                        ),
                        cursorBrush = SolidColor(accentColor),
                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                        keyboardActions = KeyboardActions(
                            onSearch = {
                                isEditingText = false
                                onSearch(textFieldValue.text)
                            }
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .focusRequester(textFieldFocusRequester)
                            .onFocusChanged { st ->
                                if (st.isFocused) {
                                    textFieldEverFocused = true
                                } else if (textFieldEverFocused && isEditingText) {
                                    isEditingText = false
                                }
                            }
                            .onPreviewKeyEvent { ev ->
                                if (ev.type != KeyEventType.KeyDown) return@onPreviewKeyEvent false
                                when (ev.key) {
                                    Key.DirectionDown -> {
                                        isEditingText = false
                                        focusManager.moveFocus(FocusDirection.Down)
                                        true
                                    }
                                    Key.DirectionUp -> {
                                        isEditingText = false
                                        focusManager.moveFocus(FocusDirection.Up)
                                        true
                                    }
                                    Key.DirectionRight -> {
                                        if (textFieldValue.selection.end >= textFieldValue.text.length) {
                                            isEditingText = false
                                            focusManager.moveFocus(FocusDirection.Right)
                                            true
                                        } else {
                                            moveCursor(1)
                                            true
                                        }
                                    }
                                    Key.DirectionLeft -> {
                                        if (textFieldValue.selection.start > 0) {
                                            moveCursor(-1)
                                            true
                                        } else {
                                            isEditingText = false
                                            focusManager.moveFocus(FocusDirection.Left)
                                            true
                                        }
                                    }
                                    Key.Enter, Key.NumPadEnter -> {
                                        if (textFieldValue.text.isNotBlank()) {
                                            isEditingText = false
                                            onSearch(textFieldValue.text)
                                        } else {
                                            keyboardController?.show()
                                        }
                                        true
                                    }
                                    Key.Back, Key.Escape -> {
                                        isEditingText = false
                                        true
                                    }
                                    else -> false
                                }
                            }
                    )
                } else if (textFieldValue.text.isEmpty()) {
                    Text(
                        text = placeholder,
                        color = Color(0xA6F3F6FC),
                        fontSize = if (compact) 13.5.sp else 14.sp,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                } else {
                    val pos = textFieldValue.selection.start.coerceIn(0, textFieldValue.text.length)
                    val before = textFieldValue.text.substring(0, pos)
                    val after = textFieldValue.text.substring(pos)
                    Text(
                        text = buildAnnotatedString {
                            append(before)
                            withStyle(SpanStyle(color = accentColor, fontWeight = FontWeight.Black)) {
                                append("▏")
                            }
                            append(after)
                        },
                        color = Color.White,
                        fontSize = if (compact) 14.sp else 15.sp,
                        fontWeight = FontWeight.Medium,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
            if (!hasQuery && isInputBoxFocused) {
                Text(
                    text = "按确认键输入",
                    color = accentColor,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(accentColor.copy(alpha = 0.16f))
                        .padding(horizontal = 9.dp, vertical = 2.dp)
                )
            }

            if (hasQuery) {
                TvInlineClearButton(
                    accentColor = accentColor,
                    onClick = {
                        isEditingText = false
                        textFieldValue = TextFieldValue("", TextRange(0))
                        onClear()
                    }
                )
            }
        }

        if (hasQuery) {
            TvToolbarPillButton(
                label = "",
                icon = Icons.Rounded.Backspace,
                onClick = { deleteAtCursor() }
            )
        }

        TvToolbarPillButton(
            label = if (isSearching) "搜索中" else actionLabel,
            icon = Icons.Rounded.Search,
            primary = true,
            onClick = {
                if (textFieldValue.text.isNotBlank()) {
                    isEditingText = false
                    onSearch(textFieldValue.text)
                } else {
                    textFieldEverFocused = false
                    isEditingText = true
                }
            }
        )
    }
}

@Composable
private fun TvInlineClearButton(
    accentColor: Color,
    onClick: () -> Unit
) {
    var isFocused by remember { mutableStateOf(false) }
    val dim = if (isFocused) accentColor else Color(0x99CBD5E1)

    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .size(26.dp)
            .clip(CircleShape)
            .background(
                if (isFocused) accentColor.copy(alpha = 0.24f) else Color(0x1FFFFFFF)
            )
            .then(if (isFocused) Modifier.border(1.5.dp, accentColor, CircleShape) else Modifier)
            .onFocusChanged { isFocused = it.isFocused }
            .clickable(onClick = onClick)
    ) {
        Icon(
            imageVector = Icons.Rounded.Close,
            contentDescription = "清空搜索",
            tint = dim,
            modifier = Modifier.size(15.dp)
        )
    }
}

enum class TvMusicIconType { PREV, PLAY, PAUSE, NEXT, STOP, REPLAY, FORWARD }

@Composable
fun TvMusicIconButton(
    icon: TvMusicIconType,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    size: Dp = 54.dp,
    primary: Boolean = false
) {
    var isFocused by remember { mutableStateOf(false) }
    val focusProgress = remember { Animatable(0f) }

    LaunchedEffect(isFocused) {
        withContext(TvMotionScale) {
            focusProgress.animateTo(
                targetValue = if (isFocused) 1f else 0f,
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioLowBouncy,
                    stiffness = 380f
                )
            )
        }
    }

    val p = focusProgress.value
    val pc = p.coerceIn(0f, 1f)
    val scale = 1f + (if (primary) 0.075f else 0.08f) * p

    val baseBg = if (primary) Color(0xFFF3F4F6) else Color(0x1FFFFFFF)
    val bgColor = if (primary) lerp(baseBg, Color.White, pc) else lerp(baseBg, Color.White, pc)
    val iconColor = if (primary) {
        lerp(Color(0xFF0A0D14), Color(0xFF0A0D14), pc)
    } else {
        lerp(Color(0xE6FFFFFF), Color(0xFF070B16), pc)
    }
    val borderColor = when {
        pc > 0.15f -> Color.White.copy(alpha = 0.92f)
        primary -> Color(0x14FFFFFF)
        else -> Color(0x28FFFFFF)
    }
    val vectorIcon = when (icon) {
        TvMusicIconType.PREV -> Icons.Rounded.SkipPrevious
        TvMusicIconType.PLAY -> Icons.Rounded.PlayArrow
        TvMusicIconType.PAUSE -> Icons.Rounded.Pause
        TvMusicIconType.NEXT -> Icons.Rounded.SkipNext
        TvMusicIconType.STOP -> Icons.Rounded.Stop
        TvMusicIconType.REPLAY -> Icons.Rounded.Replay10
        TvMusicIconType.FORWARD -> Icons.Rounded.Forward10
    }

    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .size(size)
            .zIndex(if (isFocused) 12f else 0f)
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
                shadowElevation = if (pc > 0.05f) 12.dp.toPx() * pc else 2.dp.toPx()
                shape = CircleShape
                clip = true
                ambientShadowColor = Color.Black
                spotShadowColor = Color(0x66000000)
            }
            .background(color = bgColor, shape = CircleShape)
            .border(width = if (pc > 0.2f) 2.dp else 1.dp, color = borderColor, shape = CircleShape)
            .onFocusChanged { isFocused = it.isFocused }
            .clickable(onClick = onClick)
    ) {
        Icon(
            imageVector = vectorIcon,
            contentDescription = icon.name,
            tint = iconColor,
            modifier = Modifier.size(size * if (icon == TvMusicIconType.PLAY) 0.50f else 0.46f)
        )
    }
}

private val SeekProgressBrush = Brush.horizontalGradient(
    colors = listOf(Color(0xFF38BDF8), Color(0xFF60A5FA), Color.White)
)

@Composable
fun TvImmersiveSeekBar(
    progressStateFlow: StateFlow<PlaybackProgressState>,
    onSeekTo: (Long) -> Unit,
    onScrubBy: (Long) -> Unit,
    onScrubbing: () -> Unit,
    onCenterClick: () -> Unit,
    formatTime: (Long) -> String,
    modifier: Modifier = Modifier,
    onMoveUp: (() -> Unit)? = null,
    onMoveDown: (() -> Unit)? = null,
    onSeekFocusChanged: ((Boolean) -> Unit)? = null
) {
    val progressState by progressStateFlow.collectAsState()
    val positionMs = progressState.currentPositionMs
    val bufferedMs = progressState.bufferedPositionMs
    val durationMs = progressState.durationMs

    var isFocused by remember { mutableStateOf(false) }
    var isDragging by remember { mutableStateOf(false) }
    var dragPreviewMs by remember { mutableLongStateOf(positionMs) }
    var barWidthPx by remember { mutableIntStateOf(1) }
    var lastDpadScrubAt by remember { mutableLongStateOf(0L) }
    var dpadRepeatCount by remember { mutableIntStateOf(0) }

    val focusAnim = remember { Animatable(0f) }
    val active = isFocused || isDragging || progressState.previewSeekPositionMs != null
    LaunchedEffect(active) {
        withContext(TvMotionScale) {
            focusAnim.animateTo(
                targetValue = if (active) 1f else 0f,
                animationSpec = tween(durationMillis = 150)
            )
        }
    }

    val safeDuration = durationMs.coerceAtLeast(1L)
    val previewTargetMs = when {
        isDragging -> dragPreviewMs
        progressState.previewSeekPositionMs != null -> progressState.previewSeekPositionMs
        else -> null
    }
    val displayPosMs = previewTargetMs ?: positionMs
    val progress = if (durationMs > 0L) (displayPosMs.toFloat() / safeDuration.toFloat()).coerceIn(0f, 1f) else 0f
    val buffered = if (durationMs > 0L) (bufferedMs.toFloat() / safeDuration.toFloat()).coerceIn(0f, 1f) else 0f
    val f = focusAnim.value
    val trackHeight = (4.5f + 4.5f * f).dp
    val thumbDiameter = (12f + 10f * f).dp
    val density = LocalDensity.current

    Column(modifier = modifier.fillMaxWidth()) {
        if (previewTargetMs != null && durationMs > 0L) {
            val deltaSec = (progressState.scrubDeltaMs / 1000L).toInt()
            val deltaLabel = when {
                isDragging -> ""
                deltaSec > 0 -> "  +${deltaSec}s"
                deltaSec < 0 -> "  ${deltaSec}s"
                else -> ""
            }
            val pillHalfPx = with(density) { 58.dp.toPx() }
            val pillX = (barWidthPx * progress - pillHalfPx)
                .coerceIn(0f, (barWidthPx - pillHalfPx * 2f).coerceAtLeast(0f))
            Box(
                modifier = Modifier
                    .offset { IntOffset(pillX.roundToInt(), 0) }
                    .padding(bottom = 6.dp)
                    .clip(CircleShape)
                    .background(Color(0xF00A1224))
                    .border(1.dp, TvAccentBlue.copy(alpha = 0.7f), CircleShape)
                    .padding(horizontal = 12.dp, vertical = 4.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                    Text(
                        text = formatTime(previewTargetMs),
                        color = Color.White,
                        fontSize = 13.sp,
                        fontFamily = FontFamily.Monospace,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1
                    )
                    if (deltaLabel.isNotEmpty()) {
                        Text(
                            text = deltaLabel,
                            color = if (deltaSec > 0) TvAccentEmerald else TvAccentAmber,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1
                        )
                    }
                }
            }
        }

        Box(
            contentAlignment = Alignment.CenterStart,
            modifier = Modifier
                .fillMaxWidth()
                .height(30.dp)
                .onSizeChanged { barWidthPx = it.width.coerceAtLeast(1) }
                .onFocusChanged {
                    isFocused = it.isFocused
                    onSeekFocusChanged?.invoke(it.isFocused)
                }
                .focusable()
                .onPreviewKeyEvent { ev ->
                    if (ev.type != KeyEventType.KeyDown) return@onPreviewKeyEvent false
                    when (ev.key) {
                        Key.DirectionLeft, Key.DirectionRight -> {
                            if (durationMs <= 0L) return@onPreviewKeyEvent false
                            val now = SystemClock.elapsedRealtime()
                            if (now - lastDpadScrubAt < 450L) {
                                dpadRepeatCount = (dpadRepeatCount + 1).coerceAtMost(16)
                            } else {
                                dpadRepeatCount = 0
                            }
                            lastDpadScrubAt = now
                            val stepMs = when {
                                dpadRepeatCount >= 12 -> 90_000L
                                dpadRepeatCount >= 7 -> 45_000L
                                dpadRepeatCount >= 3 -> 20_000L
                                else -> 10_000L
                            }
                            val delta = if (ev.key == Key.DirectionRight) stepMs else -stepMs
                            onScrubbing()
                            onScrubBy(delta)
                            true
                        }
                        Key.DirectionUp -> {
                            if (onMoveUp != null) {
                                onMoveUp()
                                true
                            } else false
                        }
                        Key.DirectionDown -> {
                            if (onMoveDown != null) {
                                onMoveDown()
                                true
                            } else false
                        }
                        Key.Enter, Key.DirectionCenter, Key.NumPadEnter -> {
                            onCenterClick()
                            true
                        }
                        else -> false
                    }
                }
                .pointerInput(durationMs) {
                    if (durationMs <= 0L) return@pointerInput
                    detectTapGestures { offset ->
                        val frac = (offset.x / size.width.coerceAtLeast(1)).coerceIn(0f, 1f)
                        onScrubbing()
                        onSeekTo((frac * durationMs).toLong())
                    }
                }
                .pointerInput(durationMs) {
                    if (durationMs <= 0L) return@pointerInput
                    detectHorizontalDragGestures(
                        onDragStart = { offset ->
                            isDragging = true
                            val frac = (offset.x / size.width.coerceAtLeast(1)).coerceIn(0f, 1f)
                            dragPreviewMs = (frac * durationMs).toLong()
                            onScrubbing()
                        },
                        onHorizontalDrag = { change, _ ->
                            change.consume()
                            val frac = (change.position.x / size.width.coerceAtLeast(1)).coerceIn(0f, 1f)
                            dragPreviewMs = (frac * durationMs).toLong()
                            onScrubbing()
                        },
                        onDragEnd = {
                            val target = dragPreviewMs
                            isDragging = false
                            onSeekTo(target)
                        },
                        onDragCancel = {
                            isDragging = false
                        }
                    )
                }
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(trackHeight)
                    .clip(CircleShape)
                    .background(if (isFocused) Color(0x52FFFFFF) else Color(0x36FFFFFF))
                    .then(
                        if (isFocused) Modifier.border(1.dp, Color(0x8838BDF8), CircleShape)
                        else Modifier
                    )
            ) {
                if (buffered > progress) {
                    Box(
                        modifier = Modifier
                            .fillMaxHeight()
                            .fillMaxWidth(buffered)
                            .clip(CircleShape)
                            .background(Color(0x48FFFFFF))
                    )
                }
                Box(
                    modifier = Modifier
                        .fillMaxHeight()
                        .fillMaxWidth(progress)
                        .clip(CircleShape)
                        .background(SeekProgressBrush)
                )
            }

            if (durationMs > 0L) {
                val thumbHalfPx = with(density) { (thumbDiameter / 2).toPx() }
                val thumbX = (barWidthPx * progress - thumbHalfPx)
                    .coerceIn(0f, (barWidthPx - thumbHalfPx * 2f).coerceAtLeast(0f))
                Box(
                    modifier = Modifier
                        .offset { IntOffset(thumbX.roundToInt(), 0) }
                        .size(thumbDiameter)
                        .graphicsLayer {
                            shadowElevation = (6f + 10f * f) * density.density
                            shape = CircleShape
                            clip = true
                            ambientShadowColor = TvAccentBlue
                            spotShadowColor = TvAccentBlue
                        }
                        .background(Color.White)
                        .border(
                            width = if (active) 2.5.dp else 1.dp,
                            color = if (active) TvAccentBlue else Color(0x4438BDF8),
                            shape = CircleShape
                        )
                )
            }
        }
    }
}

@Composable
fun CinemaSkeletonCard(modifier: Modifier = Modifier) {
    val infiniteTransition = rememberInfiniteTransition(label = "skeleton_pulse")
    val pulse by infiniteTransition.animateFloat(
        initialValue = 0.05f,
        targetValue = 0.13f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 950, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "skeleton_alpha"
    )
    Box(
        modifier = modifier
            .clip(Shape16)
            .drawBehind {
                drawRect(Color.White.copy(alpha = pulse))
            }
    )
}

@Composable
fun TvSlideDrawerContainer(
    visible: Boolean,
    fromRight: Boolean,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    val progress = remember { Animatable(if (visible) 1f else 0f) }
    LaunchedEffect(visible) {
        withContext(TvMotionScale) {
            progress.animateTo(
                targetValue = if (visible) 1f else 0f,
                animationSpec = if (visible) {
                    spring(dampingRatio = 0.86f, stiffness = 360f)
                } else {
                    tween(190)
                }
            )
        }
    }

    val p = progress.value
    if (p <= 0.01f) return

    Box(
        modifier = modifier.graphicsLayer {
            alpha = p.coerceIn(0f, 1f)
            val offset = (1f - p) * (if (fromRight) 480f else -560f)
            translationX = offset
        }
    ) {
        content()
    }
}

@Composable
fun TvToastHud(message: String?) {
    val show = !message.isNullOrBlank()
    var lastMessage by remember { mutableStateOf("") }
    if (!message.isNullOrBlank()) lastMessage = message

    val progress = remember { Animatable(0f) }
    LaunchedEffect(show) {
        withContext(TvMotionScale) {
            progress.animateTo(
                targetValue = if (show) 1f else 0f,
                animationSpec = tween(durationMillis = if (show) 200 else 170)
            )
        }
    }

    val p = progress.value
    if (p <= 0.01f) return

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 26.dp),
        contentAlignment = Alignment.TopCenter
    ) {
        Box(
            modifier = Modifier
                .graphicsLayer {
                    alpha = p
                    translationY = (1f - p) * -28f
                    shadowElevation = 16.dp.toPx()
                    shape = Shape14
                    clip = true
                }
                .background(Color(0xE80C1220))
                .border(1.dp, Color(0x30FFFFFF), Shape14)
                .padding(horizontal = 22.dp, vertical = 10.dp)
        ) {
            Text(
                text = lastMessage,
                color = Color.White,
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

private fun isBlockedPrivateHost(host: String): Boolean {
    val addrs = runCatching { java.net.InetAddress.getAllByName(host) }.getOrNull() ?: return true
    if (addrs.isEmpty()) return true
    return addrs.any { addr ->
        val raw = addr.address
        val isIpv6Ula = raw.size == 16 && (raw[0].toInt() and 0xFE) == 0xFC
        addr.isLoopbackAddress ||
            addr.isSiteLocalAddress ||
            addr.isLinkLocalAddress ||
            addr.isAnyLocalAddress ||
            addr.isMulticastAddress ||
            isIpv6Ula
    }
}

private object PosterBitmapCache {
    private val maxCacheKb = ((Runtime.getRuntime().maxMemory() / 1024L) / 8L)
        .toInt()
        .coerceIn(20 * 1024, 48 * 1024)

    val cache = object : LruCache<String, ImageBitmap>(maxCacheKb) {
        override fun sizeOf(key: String, value: ImageBitmap): Int {
            return ((value.width.toLong() * value.height.toLong() * 4L) / 1024L)
                .toInt()
                .coerceAtLeast(1)
        }
    }
    val networkSemaphore = Semaphore(6)
    val inFlight = ConcurrentHashMap<String, CompletableDeferred<ImageBitmap?>>()
    private const val DISK_CACHE_LIMIT_BYTES = 50L * 1024L * 1024L
    @Volatile
    private var lastPrunedAtMs = 0L

    fun cacheKey(url: String, maxDim: Int): String = "$url#$maxDim"

    fun diskFile(context: Context, url: String): File {
        val dir = File(context.applicationContext.cacheDir, "poster_cache")
        if (!dir.exists()) dir.mkdirs()
        val digest = MessageDigest.getInstance("SHA-256").digest(url.toByteArray())
        val hex = digest.joinToString("") { "%02x".format(it) }
        return File(dir, "$hex.img")
    }

    fun maybePruneDiskCache(context: Context) {
        val now = System.currentTimeMillis()
        if (now - lastPrunedAtMs < 120_000L) return
        lastPrunedAtMs = now
        runCatching {
            val dir = File(context.applicationContext.cacheDir, "poster_cache")
            val files = dir.listFiles() ?: return
            var total = files.sumOf { it.length() }
            if (total <= DISK_CACHE_LIMIT_BYTES) return
            files.sortBy { it.lastModified() }
            for (f in files) {
                if (total <= DISK_CACHE_LIMIT_BYTES * 3 / 4) break
                val len = f.length()
                if (f.delete()) total -= len
            }
        }
    }
}

private fun decodeScaledPoster(bytes: ByteArray, maxDim: Int = 512): ImageBitmap? {
    val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
    BitmapFactory.decodeByteArray(bytes, 0, bytes.size, bounds)
    val w = bounds.outWidth
    val h = bounds.outHeight
    if (w <= 0 || h <= 0) return null
    var sample = 1
    while ((w / sample) > maxDim || (h / sample) > maxDim) {
        sample *= 2
    }
    val isPng = bounds.outMimeType?.equals("image/png", ignoreCase = true) == true
    val opts = BitmapFactory.Options().apply {
        inSampleSize = sample
        inPreferredConfig = if (isPng) Bitmap.Config.ARGB_8888 else Bitmap.Config.RGB_565
    }
    return BitmapFactory.decodeByteArray(bytes, 0, bytes.size, opts)?.asImageBitmap()
}

@Composable
fun TvPosterImage(
    url: String,
    title: String,
    modifier: Modifier = Modifier,
    maxDim: Int = 512,
    contentScale: ContentScale = ContentScale.Crop,
    showFallbackText: Boolean = true
) {
    val context = LocalContext.current
    val memKey = remember(url, maxDim) { PosterBitmapCache.cacheKey(url, maxDim) }
    var bitmap by remember(memKey) { mutableStateOf(PosterBitmapCache.cache.get(memKey)) }
    val fadeAnim = remember(memKey) { Animatable(if (bitmap != null) 1f else 0f) }

    LaunchedEffect(memKey) {
        if (bitmap != null) {
            fadeAnim.snapTo(1f)
            return@LaunchedEffect
        }
        if (url.isBlank() || (!url.startsWith("http://") && !url.startsWith("https://"))) {
            return@LaunchedEffect
        }
        val existingDeferred = PosterBitmapCache.inFlight[memKey]
        val loaded = if (existingDeferred != null) {
            existingDeferred.await()
        } else {
            val created = CompletableDeferred<ImageBitmap?>()
            val race = PosterBitmapCache.inFlight.putIfAbsent(memKey, created)
            if (race != null) {
                race.await()
            } else {
                try {
                    val result = withContext(Dispatchers.IO) {
                        // 1. Check disk cache first for instant cold-start hit
                        val diskFile = runCatching { PosterBitmapCache.diskFile(context, url) }.getOrNull()
                        if (diskFile != null && diskFile.exists() && diskFile.length() > 0L) {
                            val diskBmp = runCatching {
                                diskFile.setLastModified(System.currentTimeMillis())
                                decodeScaledPoster(diskFile.readBytes(), maxDim)
                            }.getOrNull()
                            if (diskBmp != null) return@withContext diskBmp
                        }

                        // 2. Network fetch under bounded semaphore
                        PosterBitmapCache.networkSemaphore.withPermit {
                            runCatching {
                                var currentUrl = url
                                var decoded: ImageBitmap? = null
                                for (hop in 0 until 4) {
                                    val parsed = URL(currentUrl)
                                    val proto = parsed.protocol.lowercase()
                                    if (proto != "http" && proto != "https") break
                                    val host = parsed.host
                                    if (host.isNullOrBlank() || isBlockedPrivateHost(host)) break
                                    val conn = (parsed.openConnection() as HttpURLConnection).apply {
                                        connectTimeout = 4500
                                        readTimeout = 5500
                                        instanceFollowRedirects = false
                                        setRequestProperty("User-Agent", "Mozilla/5.0 (Linux; Android TV) AppleWebKit/537.36")
                                        if (host.contains("doubanio.com", ignoreCase = true) || host.contains("douban.com", ignoreCase = true)) {
                                            setRequestProperty("Referer", "https://movie.douban.com/")
                                        }
                                    }
                                    try {
                                        val code = conn.responseCode
                                        if (code in listOf(301, 302, 303, 307, 308)) {
                                            val loc = conn.getHeaderField("Location")?.trim()
                                            if (loc.isNullOrBlank()) break
                                            currentUrl = URL(parsed, loc).toString()
                                            continue
                                        }
                                        if (code in 200..299) {
                                            val maxBytes = 6 * 1024 * 1024
                                            val bytes = conn.inputStream.use { input ->
                                                val out = ByteArrayOutputStream()
                                                val buf = ByteArray(8192)
                                                var total = 0
                                                while (true) {
                                                    val n = input.read(buf)
                                                    if (n <= 0) break
                                                    total += n
                                                    if (total > maxBytes) return@use null
                                                    out.write(buf, 0, n)
                                                }
                                                out.toByteArray()
                                            }
                                            if (bytes != null && bytes.isNotEmpty()) {
                                                decoded = decodeScaledPoster(bytes, maxDim)
                                                if (decoded != null && diskFile != null) {
                                                    runCatching {
                                                        diskFile.writeBytes(bytes)
                                                        PosterBitmapCache.maybePruneDiskCache(context)
                                                    }
                                                }
                                            }
                                        }
                                        break
                                    } finally {
                                        conn.disconnect()
                                    }
                                }
                                decoded
                            }.getOrNull()
                        }
                    }
                    created.complete(result)
                    result
                } finally {
                    PosterBitmapCache.inFlight.remove(memKey, created)
                }
            }
        }
        if (loaded != null) {
            PosterBitmapCache.cache.put(memKey, loaded)
            bitmap = loaded
            withContext(TvMotionScale) {
                fadeAnim.animateTo(1f, tween(200))
            }
        }
    }

    Box(
        modifier = modifier.background(PosterFallbackBrush),
        contentAlignment = Alignment.Center
    ) {
        val bmp = bitmap
        if (bmp != null) {
            Image(
                bitmap = bmp,
                contentDescription = title,
                contentScale = contentScale,
                filterQuality = FilterQuality.Medium,
                modifier = Modifier
                    .fillMaxSize()
                    .graphicsLayer { alpha = fadeAnim.value }
            )
        } else if (showFallbackText) {
            Text(
                text = title.take(6),
                color = Color(0x99CBD5E1),
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(10.dp)
            )
        }
    }
}

@Composable
fun ChildLockScreen(
    onUnlock: (String) -> Boolean
) {
    var showKeypad by remember { mutableStateOf(false) }
    var entered by remember { mutableStateOf("") }
    var wrongHint by remember { mutableStateOf(false) }

    val unlockBtnFocus = remember { FocusRequester() }
    val firstKeyFocus = remember { FocusRequester() }

    LaunchedEffect(showKeypad) {
        delay(80L)
        runCatching {
            if (showKeypad) firstKeyFocus.requestFocus() else unlockBtnFocus.requestFocus()
        }
    }

    val infiniteTransition = rememberInfiniteTransition(label = "child_lock_sleep")
    val animCycle = infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 4500, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "child_lock_cycle"
    )
    val starPositions = remember {
        listOf(
            Triple(0.08f, 0.14f, 4.5f), Triple(0.16f, 0.28f, 3.2f), Triple(0.24f, 0.11f, 5.2f),
            Triple(0.35f, 0.22f, 3.6f), Triple(0.48f, 0.09f, 4.0f), Triple(0.62f, 0.18f, 3.8f),
            Triple(0.73f, 0.12f, 5.0f), Triple(0.86f, 0.24f, 4.2f), Triple(0.92f, 0.13f, 3.5f),
            Triple(0.12f, 0.62f, 3.8f), Triple(0.22f, 0.78f, 4.4f), Triple(0.80f, 0.66f, 4.6f),
            Triple(0.89f, 0.79f, 3.6f), Triple(0.68f, 0.84f, 3.2f), Triple(0.30f, 0.86f, 3.5f)
        )
    }
    val blanketPath = remember { Path() }
    val eyeStroke = remember { Stroke(width = 4.5f, cap = StrokeCap.Round) }
    val blanketBrush = remember {
        Brush.linearGradient(colors = listOf(Color(0xFF60A5FA), Color(0xFF818CF8)))
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(Color(0xFF0C1538), Color(0xFF1A2250), Color(0xFF101531))
                )
            )
    ) {

        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            val twinkle = animCycle.value * (2f * PI.toFloat())
            starPositions.forEachIndexed { idx, (fx, fy, r) ->
                val a = (0.35f + 0.65f * ((sin(twinkle + idx * 0.9f) + 1f) * 0.5f)).coerceIn(0.2f, 1f)
                drawCircle(
                    color = Color(0xFFFDE68A).copy(alpha = a),
                    radius = r,
                    center = Offset(w * fx, h * fy)
                )
            }

            val moonCenter = Offset(w * 0.80f, h * 0.21f)
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(Color(0x55FDE68A), Color.Transparent),
                    center = moonCenter,
                    radius = 150f
                ),
                radius = 150f,
                center = moonCenter
            )
            drawCircle(color = Color(0xFFFDE68A), radius = 44f, center = moonCenter)
            drawCircle(
                color = Color(0xFF141D44),
                radius = 38f,
                center = Offset(moonCenter.x + 16f, moonCenter.y - 10f)
            )
        }

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 48.dp)
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(end = if (showKeypad) 40.dp else 0.dp)
            ) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier.size(250.dp)
                ) {
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val cx = size.width * 0.5f
                        val cy = size.height * 0.54f
                        val breath = (sin(animCycle.value * (2f * PI.toFloat())) + 1f) * 0.5f
                        val breathDy = (breath - 0.5f) * 8f

                        drawCircle(
                            brush = Brush.radialGradient(
                                colors = listOf(Color(0x45818CF8), Color.Transparent),
                                center = Offset(cx, cy),
                                radius = size.minDimension * 0.52f
                            ),
                            radius = size.minDimension * 0.52f,
                            center = Offset(cx, cy)
                        )
                        drawOval(
                            color = Color(0xFFE0E7FF),
                            topLeft = Offset(cx - 104f, cy + 36f),
                            size = Size(208f, 56f)
                        )

                        val bearBrown = Color(0xFFD99B66)
                        val earInner = Color(0xFFF5CBA7)
                        drawCircle(bearBrown, radius = 26f, center = Offset(cx - 50f, cy - 52f + breathDy * 0.4f))
                        drawCircle(earInner, radius = 14f, center = Offset(cx - 50f, cy - 52f + breathDy * 0.4f))
                        drawCircle(bearBrown, radius = 26f, center = Offset(cx + 50f, cy - 52f + breathDy * 0.4f))
                        drawCircle(earInner, radius = 14f, center = Offset(cx + 50f, cy - 52f + breathDy * 0.4f))

                        drawCircle(bearBrown, radius = 64f, center = Offset(cx, cy - 8f + breathDy * 0.5f))

                        drawOval(
                            color = Color(0xFFFCE8D5),
                            topLeft = Offset(cx - 26f, cy - 6f + breathDy * 0.5f),
                            size = Size(52f, 36f)
                        )
                        drawOval(
                            color = Color(0xFF5C3A21),
                            topLeft = Offset(cx - 9f, cy - 1f + breathDy * 0.5f),
                            size = Size(18f, 12f)
                        )

                        drawArc(
                            color = Color(0xFF4A2E1B),
                            startAngle = 20f,
                            sweepAngle = 140f,
                            useCenter = false,
                            topLeft = Offset(cx - 38f, cy - 26f + breathDy * 0.5f),
                            size = Size(22f, 16f),
                            style = eyeStroke
                        )
                        drawArc(
                            color = Color(0xFF4A2E1B),
                            startAngle = 20f,
                            sweepAngle = 140f,
                            useCenter = false,
                            topLeft = Offset(cx + 16f, cy - 26f + breathDy * 0.5f),
                            size = Size(22f, 16f),
                            style = eyeStroke
                        )

                        drawOval(
                            color = Color(0x88FDA4AF),
                            topLeft = Offset(cx - 48f, cy - 4f + breathDy * 0.5f),
                            size = Size(22f, 13f)
                        )
                        drawOval(
                            color = Color(0x88FDA4AF),
                            topLeft = Offset(cx + 26f, cy - 4f + breathDy * 0.5f),
                            size = Size(22f, 13f)
                        )

                        blanketPath.reset()
                        blanketPath.moveTo(cx - 88f, cy + 56f)
                        blanketPath.quadraticTo(cx, cy + 8f + breathDy, cx + 88f, cy + 56f)
                        blanketPath.lineTo(cx + 88f, cy + 84f)
                        blanketPath.quadraticTo(cx, cy + 96f, cx - 88f, cy + 84f)
                        blanketPath.close()
                        drawPath(path = blanketPath, brush = blanketBrush)

                        drawCircle(bearBrown, radius = 15f, center = Offset(cx - 36f, cy + 36f + breathDy))
                        drawCircle(bearBrown, radius = 15f, center = Offset(cx + 36f, cy + 36f + breathDy))
                    }

                    Text(
                        text = "Z",
                        color = Color(0xFFFDE68A),
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(top = 42.dp, end = 24.dp)
                            .graphicsLayer {
                                val zzz = animCycle.value
                                alpha = (1f - zzz).coerceIn(0.15f, 0.95f)
                                translationY = -zzz * 24f * density
                            }
                    )
                    Text(
                        text = "z",
                        color = Color(0xFFBAE6FD),
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(top = 66.dp, end = 48.dp)
                            .graphicsLayer {
                                val zzz = animCycle.value
                                alpha = (0.4f + cos(zzz * 6.28f) * 0.4f).coerceIn(0.2f, 0.95f)
                                translationY = -zzz * 16f * density
                            }
                    )
                }

                Spacer(Modifier.height(8.dp))

                Text(
                    text = "小熊已经盖好被子睡着啦",
                    color = Color.White,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    text = "护眼休息时间到 · 让眼睛和电视一起休息一下吧",
                    color = Color(0xCCCBD5E1),
                    fontSize = 15.sp
                )
                Spacer(Modifier.height(22.dp))

                if (!showKeypad) {
                    TvActionButton(
                        label = "家长输入密码解锁",
                        primary = true,
                        onClick = { showKeypad = true },
                        modifier = Modifier.focusRequester(unlockBtnFocus)
                    )
                }
            }

            if (showKeypad) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .width(380.dp)
                        .clip(Shape24)
                        .background(Color(0xD8111936))
                        .border(1.dp, Color(0x2EFFFFFF), Shape24)
                        .padding(28.dp)
                ) {
                    Text(
                        text = "家长密码解锁",
                        color = Color.White,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = if (wrongHint) "密码不正确，请重试（可在设置中修改或查看）" else "使用遥控器方向键输入 4 位密码",
                        color = if (wrongHint) Color(0xFFFCA5A5) else TvTextSecondary,
                        fontSize = 13.sp
                    )

                    Spacer(Modifier.height(18.dp))

                    Row(horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                        repeat(4) { idx ->
                            val filled = idx < entered.length
                            Box(
                                modifier = Modifier
                                    .size(15.dp)
                                    .clip(CircleShape)
                                    .background(if (filled) TvAccentBlue else Color(0x28FFFFFF))
                            )
                        }
                    }

                    Spacer(Modifier.height(20.dp))

                    val rows = listOf(
                        listOf("1", "2", "3"),
                        listOf("4", "5", "6"),
                        listOf("7", "8", "9"),
                        listOf("返回", "0", "退格")
                    )
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        rows.forEachIndexed { rIdx, row ->
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                row.forEachIndexed { cIdx, key ->
                                    val btnMod = if (rIdx == 0 && cIdx == 0) {
                                        Modifier.weight(1f).focusRequester(firstKeyFocus)
                                    } else {
                                        Modifier.weight(1f)
                                    }
                                    TvActionButton(
                                        label = key,
                                        onClick = {
                                            wrongHint = false
                                            when (key) {
                                                "返回" -> {
                                                    entered = ""
                                                    showKeypad = false
                                                }
                                                "退格" -> if (entered.isNotEmpty()) entered = entered.dropLast(1)
                                                else -> {
                                                    if (entered.length < 4) {
                                                        val next = entered + key
                                                        if (next.length == 4) {
                                                            if (!onUnlock(next)) {
                                                                wrongHint = true
                                                                entered = ""
                                                            }
                                                        } else {
                                                            entered = next
                                                        }
                                                    }
                                                }
                                            }
                                        },
                                        modifier = btnMod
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
