package com.opentv.app.ui

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.util.LruCache
import android.view.inputmethod.InputMethodManager
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.Spring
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
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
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
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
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
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.sync.Semaphore
import kotlinx.coroutines.sync.withPermit
import kotlinx.coroutines.withContext
import com.opentv.app.model.NavTab
import java.net.HttpURLConnection
import java.net.URL
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

// OpenTV Netflix-Grade Immersive Cinema Palette (borderless tonal depth for 720p / 1080p / 4K TVs)
val TvBgDeep = Color(0xFF060910)
val TvSurface = Color(0x0BFFFFFF)
val TvSurfaceRaised = Color(0x1CFFFFFF)
val TvBorderSubtle = Color.Transparent
val TvTextPrimary = Color(0xFFF5F8FD)
val TvTextSecondary = Color(0xFF9AA8BC)
val TvAccentBlue = Color(0xFF38BDF8)
val TvAccentEmerald = Color(0xFF34D399)
val TvAccentAmber = Color(0xFFFBBF24)

/**
 * Multi-resolution responsive TV layout metrics (adapts smoothly across 720p boxes,
 * 1080p TVs, and 4K UHD TVs regardless of system density / logical dp width).
 */
data class TvLayoutMetrics(
    val screenWidthDp: Int = 960,
    val screenHeightDp: Int = 540,
    val horizontalPadding: Dp = 36.dp,
    val headerHeight: Dp = 62.dp,
    val railDrawerWidth: Dp = 248.dp,
    val liveGridColumns: Int = 4,
    val vodGridColumns: Int = 5,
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
                vodGridColumns = 4,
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
                vodGridColumns = 5,
                episodeGridColumns = 5,
                isCompact = false,
                isWide = false
            )
        }
    }
}

// Pre-allocated shapes & brushes to avoid per-frame allocations during 60fps TV grid scroll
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

/**
 * Forces 1.0x MotionDurationScale for all Compose Animatable springs/tweens even on Android TV ROMs
 * (e.g. TCL Android 9) that ship with system Settings.Global.ANIMATOR_DURATION_SCALE = 0!
 */
object TvMotionScale : MotionDurationScale {
    override val scaleFactor: Float = 1f
}

/**
 * 60fps Choreographer VSync wall-clock ticker (100% immune to system animator_duration_scale = 0).
 */
@Composable
fun rememberVSyncSeconds(): Float {
    var elapsedSec by remember { mutableFloatStateOf(0f) }
    LaunchedEffect(Unit) {
        val startNanos = System.nanoTime()
        while (true) {
            withFrameNanos { frameNanos ->
                elapsedSec = (frameNanos - startNanos) / 1_000_000_000f
            }
        }
    }
    return elapsedSec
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
    NavTab.SETTINGS -> CinemaBackdropPalette(
        primaryOrb = Color(0xFF6366F1),
        secondaryOrb = Color(0xFF10B981),
        horizonWash = Color(0xFF0C1322)
    )
}

/**
 * Apple TV / IMAX Cinema Adaptive Atmospheric Backdrop:
 * - Deep velvet OLED obsidian canvas with smoothly cross-fading dual-orb ambient cinema lighting
 * - Subtle 60fps Choreographer VSync light drift (immune to TV ROM animator_duration_scale = 0)
 * - Soft optical vignette framing the screen so glass cards and posters feel rich and elevated
 */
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

    val p = blendAnim.value.coerceIn(0f, 1f)
    val orb1 = lerp(fromPalette.primaryOrb, toPalette.primaryOrb, p)
    val orb2 = lerp(fromPalette.secondaryOrb, toPalette.secondaryOrb, p)
    val wash = lerp(fromPalette.horizonWash, toPalette.horizonWash, p)

    val t = rememberVSyncSeconds()
    val driftX = sin(t * 0.22f) * 0.045f
    val driftY = cos(t * 0.18f) * 0.035f
    val breathe = 0.88f + 0.12f * ((sin(t * 0.35f) + 1f) * 0.5f)

    Canvas(modifier = modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height

        // Deep obsidian velvet base with soft upper cinema horizon wash
        drawRect(
            brush = Brush.verticalGradient(
                0.0f to wash,
                0.42f to Color(0xFF060911),
                1.0f to Color(0xFF030509)
            )
        )

        // Primary upper-left cinema aurora orb
        val c1 = Offset(w * (0.18f + driftX), h * (0.06f + driftY))
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    orb1.copy(alpha = 0.26f * breathe),
                    orb1.copy(alpha = 0.09f * breathe),
                    Color.Transparent
                ),
                center = c1,
                radius = w * 0.54f
            ),
            radius = w * 0.54f,
            center = c1
        )

        // Secondary lower-right atmospheric projector glow
        val c2 = Offset(w * (0.86f - driftX * 0.8f), h * (0.84f - driftY * 0.8f))
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    orb2.copy(alpha = 0.20f * breathe),
                    orb2.copy(alpha = 0.07f * breathe),
                    Color.Transparent
                ),
                center = c2,
                radius = w * 0.48f
            ),
            radius = w * 0.48f,
            center = c2
        )

        // Delicate top-center studio rim light behind floating nav capsule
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

        // Cinema lens vignette framing outer edges for deep contrast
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

/**
 * Immersive Cinema Directional Tab Stage:
 * - Tracks tab index direction (left/right) and glides incoming content with Apple TV depth zoom + fade
 * - Powered by Animatable + TvMotionScale so it runs at butter-smooth 60fps even when TV ROM disables system animators
 */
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

/**
 * VSync-safe fade overlay immune to system animator_duration_scale = 0 (replaces AnimatedVisibility for player OSDs).
 */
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

/**
 * Apple TV tvOS Floating Capsule Top Tab Item:
 * - Strictly wrap-content width (NEVER expands inside Row!)
 * - Crisp distinction between Selected (frosted tint + luminous accent bar) and Focused (pure white glass pill)
 * - Supports MyTVB / Apple TV instant debounced focus-to-switch via onFocused
 */
@Composable
fun TvCinemaTopTab(
    label: String,
    selected: Boolean,
    showBadgeDot: Boolean = false,
    onFocusChange: (Boolean) -> Unit,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    var isFocused by remember { mutableStateOf(false) }
    val focusAnim = remember { Animatable(0f) }

    LaunchedEffect(isFocused) {
        withContext(TvMotionScale) {
            focusAnim.animateTo(
                targetValue = if (isFocused) 1f else 0f,
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioLowBouncy,
                    stiffness = 420f
                )
            )
        }
    }

    val p = focusAnim.value.coerceIn(0f, 1.1f)
    val pClamped = p.coerceIn(0f, 1f)
    val baseBg = if (selected) Color(0x22FFFFFF) else Color.Transparent
    val bg = lerp(baseBg, Color.White, pClamped)
    val baseText = if (selected) Color.White else Color(0xB8CBD5E1)
    val textColor = lerp(baseText, TvBgDeep, pClamped)
    val scale = 1f + 0.055f * p

    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .zIndex(if (isFocused) 10f else 0f)
            .scale(scale)
            .shadow(
                elevation = (14f * pClamped).dp,
                shape = Shape16,
                ambientColor = Color.White,
                spotColor = Color(0xAA38BDF8)
            )
            .clip(Shape16)
            .background(bg, Shape16)
            .border(
                width = if (pClamped > 0.2f) 1.5.dp else if (selected) 1.dp else 0.dp,
                color = when {
                    pClamped > 0.2f -> Color.White
                    selected -> Color(0x36FFFFFF)
                    else -> Color.Transparent
                },
                shape = Shape16
            )
            .onFocusChanged { state ->
                val now = state.isFocused
                if (now != isFocused) {
                    isFocused = now
                    onFocusChange(now)
                }
            }
            .focusable()
            .clickable(onClick = onClick)
            .padding(horizontal = 18.dp, vertical = 9.dp)
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = label,
                    color = textColor,
                    fontSize = 14.sp,
                    fontWeight = if (selected || isFocused) FontWeight.Bold else FontWeight.Medium,
                    letterSpacing = 0.3.sp,
                    maxLines = 1
                )
                if (showBadgeDot) {
                    Spacer(Modifier.width(6.dp))
                    Box(
                        modifier = Modifier
                            .size(7.dp)
                            .clip(CircleShape)
                            .background(if (isFocused) Color(0xFF0284C7) else TvAccentBlue)
                    )
                }
            }
            Spacer(Modifier.height(3.dp))
            Box(
                modifier = Modifier
                    .width(if (selected && !isFocused) 20.dp else 0.dp)
                    .height(2.5.dp)
                    .clip(CircleShape)
                    .background(TvAccentBlue)
            )
        }
    }
}

/**
 * Pure Native 60fps VSync-Driven Borderless Silky Fluid Orbital Spinner (zero border, zero box).
 * Never freezes even when Android TV ROM disables system animators!
 */
@Composable
fun CinemaFluidSpinner(
    size: Dp = 46.dp,
    accentColor: Color = Color.White,
    modifier: Modifier = Modifier
) {
    val t = rememberVSyncSeconds()
    val outerRotation = (t * 265f) % 360f
    val sweepWave = (sin(t * 3.1f) + 1f) * 0.5f
    val sweepAngle = 42f + sweepWave * 195f
    val innerRotation = (360f - (t * 165f) % 360f)
    val auraAlpha = 0.24f + ((sin(t * 2.4f) + 1f) * 0.5f) * 0.30f

    Canvas(modifier = modifier.size(size)) {
        val strokePx = size.toPx() * 0.068f
        val inset = strokePx * 1.4f
        val arcSize = Size(this.size.width - inset * 2f, this.size.height - inset * 2f)

        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(accentColor.copy(alpha = auraAlpha * 0.45f), Color.Transparent),
                center = center,
                radius = this.size.minDimension * 0.72f
            ),
            radius = this.size.minDimension * 0.72f
        )

        drawArc(
            color = accentColor.copy(alpha = 0.15f),
            startAngle = 0f,
            sweepAngle = 360f,
            useCenter = false,
            topLeft = Offset(inset, inset),
            size = arcSize,
            style = Stroke(width = strokePx * 0.9f)
        )

        rotate(degrees = outerRotation, pivot = center) {
            drawArc(
                brush = Brush.sweepGradient(
                    0.0f to Color.Transparent,
                    0.35f to accentColor.copy(alpha = 0.48f),
                    0.75f to Color(0xFFDCEEFF),
                    1.0f to accentColor
                ),
                startAngle = 0f,
                sweepAngle = sweepAngle,
                useCenter = false,
                topLeft = Offset(inset, inset),
                size = arcSize,
                style = Stroke(width = strokePx, cap = StrokeCap.Round)
            )
        }

        val innerInset = this.size.minDimension * 0.28f
        val innerSize = Size(this.size.width - innerInset * 2f, this.size.height - innerInset * 2f)
        rotate(degrees = innerRotation, pivot = center) {
            drawArc(
                color = accentColor.copy(alpha = 0.36f),
                startAngle = 0f,
                sweepAngle = 82f,
                useCenter = false,
                topLeft = Offset(innerInset, innerInset),
                size = innerSize,
                style = Stroke(width = strokePx * 0.55f, cap = StrokeCap.Round)
            )
        }
    }
}

/**
 * Completely borderless, frameless 60fps cinema buffering overlay floating over the video canvas.
 * Driven by Choreographer VSync + TvMotionScale so it NEVER stalls or freezes on any TV ROM.
 */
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
                animationSpec = tween(durationMillis = if (visible) 220 else 180)
            )
        }
    }

    val alphaVal = visibilityAnim.value
    if (alphaVal <= 0.01f) return

    val t = rememberVSyncSeconds()
    val beamCycle = (t / 1.45f) % 1f
    val easedCycle = (1f - cos(beamCycle * PI.toFloat())) * 0.5f
    val beamProgress = -0.45f + easedCycle * 1.6f

    Box(
        modifier = Modifier
            .fillMaxSize()
            .graphicsLayer {
                alpha = alphaVal
                val s = 0.94f + 0.06f * alphaVal
                scaleX = s
                scaleY = s
            },
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.size(width = 360.dp, height = 220.dp)) {
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        Color(0xD2060A12),
                        Color(0x70060A12),
                        Color.Transparent
                    ),
                    center = center,
                    radius = this.size.width * 0.55f
                )
            )
        }

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(horizontal = 24.dp)
        ) {
            CinemaFluidSpinner(size = 48.dp, accentColor = Color.White)

            Spacer(Modifier.height(16.dp))

            Text(
                text = title.ifBlank { "正在连接频道" },
                style = TextStyle(
                    color = Color.White,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold,
                    letterSpacing = 0.4.sp,
                    shadow = Shadow(
                        color = Color(0xCC000000),
                        offset = Offset(0f, 2f),
                        blurRadius = 10f
                    )
                ),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(Modifier.height(4.dp))

            val statusLine = buildString {
                append(if (isLive) "正在缓冲高清直播流" else "正在加载高清视频流")
                if (subtitle.isNotBlank()) {
                    append(" · ")
                    append(subtitle)
                }
            }
            Text(
                text = statusLine,
                style = TextStyle(
                    color = Color(0xCCFFFFFF),
                    fontSize = 13.sp,
                    shadow = Shadow(
                        color = Color(0xCC000000),
                        offset = Offset(0f, 1f),
                        blurRadius = 8f
                    )
                ),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(Modifier.height(14.dp))

            Canvas(
                modifier = Modifier
                    .width(180.dp)
                    .height(3.dp)
            ) {
                val h = size.height
                val w = size.width
                drawRoundRect(
                    color = Color.White.copy(alpha = 0.14f),
                    cornerRadius = CornerRadius(h, h)
                )
                val beamW = w * 0.48f
                val startX = beamProgress * w
                val left = startX.coerceIn(0f, w)
                val right = (startX + beamW).coerceIn(0f, w)
                if (right > left) {
                    drawRoundRect(
                        brush = Brush.horizontalGradient(
                            colors = listOf(
                                Color.Transparent,
                                Color.White.copy(alpha = 0.95f),
                                Color(0xFFBAE6FD).copy(alpha = 0.78f),
                                Color.Transparent
                            ),
                            startX = startX,
                            endX = startX + beamW
                        ),
                        topLeft = Offset(left, 0f),
                        size = Size(width = right - left, height = h),
                        cornerRadius = CornerRadius(h, h)
                    )
                }
            }
        }
    }
}

/**
 * Apple TV Spring Parallax Focus Card:
 * - Driven by Animatable + TvMotionScale (runs smoothly at 60fps even when TV ROM disables system animations!)
 * - Floats above neighboring cards via zIndex(12f) + spring scale + luminous white rim + top glass sheen
 */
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
    val bg = lerp(containerColor, focusedColor, p.coerceIn(0f, 1f))
    val baseBorder = if (selected) TvAccentBlue.copy(alpha = 0.45f) else Color.Transparent
    val borderColor = lerp(baseBorder, Color.White.copy(alpha = 0.92f), p.coerceIn(0f, 1f))
    val clampedFocusScale = focusScale.coerceAtMost(1.055f)
    val scale = 1f + (clampedFocusScale - 1f) * p
    val elevation = (16f * p.coerceIn(0f, 1f)).dp
    val showBorder = p > 0.15f || selected
    val borderWidth = if (p > 0.25f) 2.dp else 1.dp

    Box(
        modifier = modifier
            .zIndex(if (isFocused) 12f else 0f)
            .scale(scale)
            .shadow(
                elevation = elevation,
                shape = shape,
                ambientColor = Color.White,
                spotColor = Color(0x6638BDF8)
            )
            .clip(shape)
            .background(bg, shape)
            .then(if (showBorder) Modifier.border(borderWidth, borderColor, shape) else Modifier)
            .drawWithContent {
                drawContent()
                if (p > 0.05f) {
                    val sheenH = 20.dp.toPx().coerceAtMost(size.height)
                    drawRect(
                        brush = FocusSheenBrush,
                        topLeft = Offset.Zero,
                        size = Size(size.width, sheenH),
                        alpha = 0.55f * p.coerceIn(0f, 1f)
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
    val scale = 1f + 0.048f * p
    val baseBg = when {
        accent != null -> accent.copy(alpha = 0.20f)
        primary -> Color(0xFFEFF6FF)
        else -> Color(0x16FFFFFF)
    }
    val bg = lerp(baseBg, Color.White, p.coerceIn(0f, 1f))
    val baseFg = when {
        primary -> Color(0xFF070A12)
        accent != null -> accent
        else -> Color.White
    }
    val fg = lerp(baseFg, Color(0xFF070A12), p.coerceIn(0f, 1f))

    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .zIndex(if (isFocused) 10f else 0f)
            .scale(scale)
            .shadow(
                elevation = (14f * p.coerceIn(0f, 1f)).dp,
                shape = Shape14,
                spotColor = Color(0x7738BDF8)
            )
            .clip(Shape14)
            .background(bg, Shape14)
            .then(
                if (p > 0.2f) {
                    Modifier.border(2.dp, Color.White.copy(alpha = 0.95f), Shape14)
                } else Modifier
            )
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

/**
 * Crisp optical vector magnifying-glass icon for fused VOD & Subtitle search bars.
 */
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

/**
 * Refined SF-Symbols style vector left chevron for back navigation pills.
 */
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

/**
 * Symmetrical rounded-cap close icon for side drawers & floating sheets.
 */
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

/**
 * Apple TV / tvOS Full-Capsule Frosted Back Button:
 * Replaces boxy plain-text "← 返回" pills with a crisp vector chevron + luminous capsule focus.
 */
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
            .scale(scale)
            .shadow(
                elevation = (14f * pc).dp,
                shape = CircleShape,
                ambientColor = Color.White,
                spotColor = Color(0x8838BDF8)
            )
            .clip(CircleShape)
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

/**
 * Sleek capsule close/collapse button for right/left player drawers (replaces boxy "收起"/"关闭" buttons).
 */
@Composable
fun TvDismissButton(
    label: String = "收起",
    onClick: () -> Unit,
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
    val bg = lerp(Color(0x18FFFFFF), Color.White, pc)
    val rim = lerp(Color(0x28FFFFFF), Color.White, pc)
    val fg = lerp(Color(0xE8FFFFFF), TvBgDeep, pc)
    val scale = 1f + 0.05f * p

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(5.dp),
        modifier = modifier
            .zIndex(if (isFocused) 12f else 0f)
            .scale(scale)
            .shadow(elevation = (12f * pc).dp, shape = CircleShape, spotColor = Color(0x7738BDF8))
            .clip(CircleShape)
            .background(bg, CircleShape)
            .border(width = if (pc > 0.2f) 1.5.dp else 1.dp, color = rim, shape = CircleShape)
            .onFocusChanged { isFocused = it.isFocused }
            .clickable(onClick = onClick)
            .padding(horizontal = 13.dp, vertical = 7.dp)
    ) {
        TvCloseIcon(tint = fg, modifier = Modifier.size(12.dp))
        Text(
            text = label,
            color = fg,
            fontSize = 12.5.sp,
            fontWeight = FontWeight.SemiBold,
            maxLines = 1
        )
    }
}

/**
 * Compact glass pill action button tailored for fullscreen VOD player bottom toolbars.
 */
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
        accent != null -> accent.copy(alpha = 0.20f)
        primary -> Color(0x3438BDF8)
        else -> Color(0x1CFFFFFF)
    }
    val bg = lerp(baseBg, Color.White, pc)
    val baseFg = when {
        primary -> Color.White
        accent != null -> accent
        else -> Color(0xF2FFFFFF)
    }
    val fg = lerp(baseFg, Color(0xFF070A12), pc)

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(5.dp),
        modifier = modifier
            .zIndex(if (isFocused) 10f else 0f)
            .scale(scale)
            .shadow(elevation = (14f * pc).dp, shape = CircleShape, spotColor = Color(0xAA38BDF8))
            .clip(CircleShape)
            .background(bg, CircleShape)
            .then(
                if (pc > 0.2f) Modifier.border(2.dp, TvAccentBlue, CircleShape)
                else Modifier.border(1.dp, Color(0x20FFFFFF), CircleShape)
            )
            .onFocusChanged { isFocused = it.isFocused }
            .clickable(onClick = onClick)
            .padding(
                horizontal = if (label.isEmpty() && icon != null) 11.dp else 13.dp,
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
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                maxLines = 1
            )
        }
        if (!activeBadge.isNullOrBlank()) {
            Text(
                text = activeBadge,
                color = if (isFocused) Color.White else TvAccentBlue,
                fontSize = 10.5.sp,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                modifier = Modifier
                    .clip(CircleShape)
                    .background(if (isFocused) TvBgDeep.copy(alpha = 0.85f) else Color(0x2A38BDF8))
                    .padding(horizontal = 6.dp, vertical = 1.5.dp)
            )
        }
    }
}

/**
 * Unified TV-Remote Ergonomic Search Input Bar:
 * - Full TextFieldValue cursor tracking with visible luminous cursor (▏) even outside IME mode
 * - Clean TV remote editing pills (⌫ backspace at cursor, 清空 clear all) — cursor left/right is handled directly via D-pad
 * - Zero focus-bounce (standard ACTION_UP clickable + withFrameNanos focus handoff + InputMethodManager IME trigger)
 */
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
        // Main Search Input Capsule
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
                    fontSize = 11.sp,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(accentColor.copy(alpha = 0.16f))
                        .padding(horizontal = 9.dp, vertical = 2.dp)
                )
            }

            // Inline clear button — sits inside the capsule so a remote only needs one D-pad
            // press Right from the end of the text to reach it (no hunting outside the field).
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

        // TV-Remote Backspace pill (cursor left/right works via D-pad; clearing lives inside the
        // capsule so it is reachable without guessing that an outside pill exists)
        if (hasQuery) {
            TvToolbarPillButton(
                label = "",
                icon = Icons.Rounded.Backspace,
                onClick = { deleteAtCursor() }
            )
        }

        // Primary Search / Submit Pill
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

/**
 * Small round "clear query" affordance that lives INSIDE the search capsule.
 *
 * Remote-control UX rationale: the search field is a horizontal focus rail, so the reachable
 * neighbours are Left/Right. Parking the clear action inside the capsule means the user only has
 * to press Right at the end of the typed text (or Left back past the beginning) — no need to guess
 * that an external pill exists, which is the usual reason TV search feels undiscoverable.
 */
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

/**
 * Large circular Material-Rounded vector transport button inspired by YesPlayMusic, Apple TV & Compose TV Material.
 */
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
    // Primary transport button: a single restrained off-white disc. Earlier build used a blue
    // two-stop gradient plus a 16dp ambient glow, which read as a cheap "app store" FAB on a
    // 1080p TV panel. Flat + one soft shadow looks far more deliberate at ten-foot distance.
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
            .scale(scale)
            .shadow(
                elevation = (if (pc > 0.05f) 12f * pc else 2f).dp,
                shape = CircleShape,
                ambientColor = Color.Black,
                spotColor = Color(0x66000000)
            )
            .clip(CircleShape)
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

/**
 * Transparent Immersive Cinema Seek Bar:
 * - Supports touch / mouse / air-mouse drag & tap-to-seek AND TV remote D-pad focus + ←/→ scrubbing
 * - Expands smoothly with glowing circular thumb & floating preview timestamp bubble when focused or dragged
 */
@Composable
fun TvImmersiveSeekBar(
    positionMs: Long,
    bufferedMs: Long,
    durationMs: Long,
    onSeekTo: (Long) -> Unit,
    onScrubbing: () -> Unit,
    onCenterClick: () -> Unit,
    formatTime: (Long) -> String,
    modifier: Modifier = Modifier
) {
    var isFocused by remember { mutableStateOf(false) }
    var isDragging by remember { mutableStateOf(false) }
    var dragPreviewMs by remember { mutableLongStateOf(positionMs) }
    var dpadScrubTargetMs by remember { mutableLongStateOf(-1L) }
    var barWidthPx by remember { mutableIntStateOf(1) }
    var lastDpadScrubAt by remember { mutableLongStateOf(0L) }
    var dpadRepeatCount by remember { mutableIntStateOf(0) }

    LaunchedEffect(positionMs) {
        if (!isDragging && android.os.SystemClock.elapsedRealtime() - lastDpadScrubAt > 650L) {
            dpadScrubTargetMs = -1L
        }
    }

    val focusAnim = remember { Animatable(0f) }
    val active = isFocused || isDragging
    LaunchedEffect(active) {
        withContext(TvMotionScale) {
            focusAnim.animateTo(
                targetValue = if (active) 1f else 0f,
                animationSpec = tween(durationMillis = 160)
            )
        }
    }

    val safeDuration = durationMs.coerceAtLeast(1L)
    val displayPosMs = when {
        isDragging -> dragPreviewMs
        dpadScrubTargetMs >= 0L -> dpadScrubTargetMs
        else -> positionMs
    }
    val progress = if (durationMs > 0L) (displayPosMs.toFloat() / safeDuration.toFloat()).coerceIn(0f, 1f) else 0f
    val buffered = if (durationMs > 0L) (bufferedMs.toFloat() / safeDuration.toFloat()).coerceIn(0f, 1f) else 0f
    val f = focusAnim.value
    val trackHeight = (4.5f + 3.5f * f).dp
    val thumbDiameter = (12f + 8f * f).dp

    Column(modifier = modifier.fillMaxWidth()) {
        // Interactive Track + Thumb (Drag / Tap / D-pad Left-Right Scrubbing)
        Box(
            contentAlignment = Alignment.CenterStart,
            modifier = Modifier
                .fillMaxWidth()
                .height(26.dp)
                .onSizeChanged { barWidthPx = it.width.coerceAtLeast(1) }
                .onFocusChanged { isFocused = it.isFocused }
                .focusable()
                .onPreviewKeyEvent { ev ->
                    if (ev.type != KeyEventType.KeyDown || durationMs <= 0L) return@onPreviewKeyEvent false
                    when (ev.key) {
                        Key.DirectionLeft, Key.DirectionRight -> {
                            val now = android.os.SystemClock.elapsedRealtime()
                            if (now - lastDpadScrubAt < 450L) {
                                dpadRepeatCount = (dpadRepeatCount + 1).coerceAtMost(12)
                            } else {
                                dpadRepeatCount = 0
                            }
                            lastDpadScrubAt = now
                            val stepMs = when {
                                dpadRepeatCount >= 6 -> 30_000L
                                dpadRepeatCount >= 2 -> 20_000L
                                else -> 10_000L
                            }
                            val delta = if (ev.key == Key.DirectionRight) stepMs else -stepMs
                            val basePos = if (dpadScrubTargetMs >= 0L) dpadScrubTargetMs else positionMs
                            val target = (basePos + delta).coerceIn(0L, durationMs)
                            dpadScrubTargetMs = target
                            onScrubbing()
                            onSeekTo(target)
                            true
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
            // Base translucent track + buffer + luminous active fill
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(trackHeight)
                    .clip(CircleShape)
                    .background(Color(0x36FFFFFF))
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
                        .background(
                            Brush.horizontalGradient(
                                colors = listOf(Color(0xFF38BDF8), Color(0xFF60A5FA), Color.White)
                            )
                        )
                )
            }

            // Luminous draggable circular thumb
            if (durationMs > 0L) {
                val thumbHalfPx = with(androidx.compose.ui.platform.LocalDensity.current) { (thumbDiameter / 2).toPx() }
                val thumbX = (barWidthPx * progress - thumbHalfPx)
                    .coerceIn(0f, (barWidthPx - thumbHalfPx * 2f).coerceAtLeast(0f))
                Box(
                    modifier = Modifier
                        .offset { IntOffset(thumbX.roundToInt(), 0) }
                        .size(thumbDiameter)
                        .shadow(
                            elevation = (6f + 10f * f).dp,
                            shape = CircleShape,
                            ambientColor = TvAccentBlue,
                            spotColor = TvAccentBlue
                        )
                        .clip(CircleShape)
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

/**
 * 60fps VSync-driven pulsing skeleton placeholder card (never freezes on TV ROMs).
 */
@Composable
fun CinemaSkeletonCard(modifier: Modifier = Modifier) {
    val t = rememberVSyncSeconds()
    val pulse = 0.06f + ((sin(t * 3.4f) + 1f) * 0.5f) * 0.08f
    Box(
        modifier = modifier
            .clip(Shape16)
            .background(Color.White.copy(alpha = pulse))
    )
}

/**
 * Smooth Apple TV slide+fade drawer container immune to animator_duration_scale = 0.
 */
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
                }
                .shadow(16.dp, Shape14)
                .clip(Shape14)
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

/**
 * High-performance TV Poster & Channel Logo loader:
 * - RGB_565 decoding (50% RAM + 2x faster GPU upload on Android 9 TVs)
 * - Bounded concurrent network semaphore (max 6 parallel downloads so scroll stays 60fps)
 * - LruCache(128) + smooth TvMotionScale fade-in on load
 */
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
    val cache = LruCache<String, ImageBitmap>(128)
    val networkSemaphore = Semaphore(6)
}

@Composable
fun TvPosterImage(
    url: String,
    title: String,
    modifier: Modifier = Modifier,
    contentScale: ContentScale = ContentScale.Crop,
    showFallbackText: Boolean = true
) {
    var bitmap by remember(url) { mutableStateOf(PosterBitmapCache.cache.get(url)) }
    val fadeAnim = remember(url) { Animatable(if (bitmap != null) 1f else 0f) }

    LaunchedEffect(url) {
        if (bitmap != null) {
            fadeAnim.snapTo(1f)
            return@LaunchedEffect
        }
        if (url.isBlank() || (!url.startsWith("http://") && !url.startsWith("https://"))) {
            return@LaunchedEffect
        }
        val loaded = withContext(Dispatchers.IO) {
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
                                val opts = BitmapFactory.Options().apply {
                                    inSampleSize = 2
                                    inPreferredConfig = Bitmap.Config.RGB_565
                                }
                                decoded = BitmapFactory.decodeStream(conn.inputStream, null, opts)?.asImageBitmap()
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
        if (loaded != null) {
            PosterBitmapCache.cache.put(url, loaded)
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
                modifier = Modifier
                    .fillMaxSize()
                    .alpha(fadeAnim.value)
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

/**
 * Adorable Native 60fps VSync-Driven Starry-Moon Sleeping Teddy Bear Child Lock Screen!
 * Always animates smoothly at 60fps regardless of system animator scale.
 */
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

    // 60fps Choreographer VSync real-time clock (never freezes!)
    val t = rememberVSyncSeconds()
    val breath = (sin(t * 1.4f) + 1f) * 0.5f
    val twinkle = t * 1.5f
    val zzzFloat = (t / 3.0f) % 1f

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(Color(0xFF0C1538), Color(0xFF1A2250), Color(0xFF101531))
                )
            )
    ) {
        // Twinkling starry night sky + glowing crescent moon background
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            val starPositions = listOf(
                Triple(0.08f, 0.14f, 4.5f), Triple(0.16f, 0.28f, 3.2f), Triple(0.24f, 0.11f, 5.2f),
                Triple(0.35f, 0.22f, 3.6f), Triple(0.48f, 0.09f, 4.0f), Triple(0.62f, 0.18f, 3.8f),
                Triple(0.73f, 0.12f, 5.0f), Triple(0.86f, 0.24f, 4.2f), Triple(0.92f, 0.13f, 3.5f),
                Triple(0.12f, 0.62f, 3.8f), Triple(0.22f, 0.78f, 4.4f), Triple(0.80f, 0.66f, 4.6f),
                Triple(0.89f, 0.79f, 3.6f), Triple(0.68f, 0.84f, 3.2f), Triple(0.30f, 0.86f, 3.5f)
            )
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

                        val eyeStroke = Stroke(width = 4.5f, cap = StrokeCap.Round)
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

                        val blanketPath = Path().apply {
                            moveTo(cx - 88f, cy + 56f)
                            quadraticTo(cx, cy + 8f + breathDy, cx + 88f, cy + 56f)
                            lineTo(cx + 88f, cy + 84f)
                            quadraticTo(cx, cy + 96f, cx - 88f, cy + 84f)
                            close()
                        }
                        drawPath(
                            path = blanketPath,
                            brush = Brush.linearGradient(
                                colors = listOf(Color(0xFF60A5FA), Color(0xFF818CF8))
                            )
                        )

                        drawCircle(bearBrown, radius = 15f, center = Offset(cx - 36f, cy + 36f + breathDy))
                        drawCircle(bearBrown, radius = 15f, center = Offset(cx + 36f, cy + 36f + breathDy))
                    }

                    Text(
                        text = "Z",
                        color = Color(0xFFFDE68A).copy(alpha = (1f - zzzFloat).coerceIn(0.15f, 0.95f)),
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(top = (42f - zzzFloat * 24f).dp, end = 24.dp)
                    )
                    Text(
                        text = "z",
                        color = Color(0xFFBAE6FD).copy(alpha = (0.4f + cos(zzzFloat * 6.28f) * 0.4f).coerceIn(0.2f, 0.95f)),
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(top = (66f - zzzFloat * 16f).dp, end = 48.dp)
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
                        text = if (wrongHint) "密码不正确，默认密码为 1234" else "使用遥控器方向键输入 4 位密码",
                        color = if (wrongHint) Color(0xFFFCA5A5) else TvTextSecondary,
                        fontSize = 12.sp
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
