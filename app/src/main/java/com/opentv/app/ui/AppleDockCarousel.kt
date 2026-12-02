package com.opentv.app.ui

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.focusable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.onPreviewKeyEvent
import androidx.compose.ui.input.key.type
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.math.abs
import kotlin.math.roundToInt

@Immutable
data class AppleDockSpec(
    val scale0: Float,
    val scale1: Float,
    val scale2: Float,
    val scale3: Float,
    val lift0Dp: Float,
    val lift1Dp: Float,
    val lift2Dp: Float,
    val lift3Dp: Float,
    val push1Dp: Float,
    val push2Dp: Float,
    val push3Dp: Float,
    val alpha0: Float,
    val alpha1: Float,
    val alpha2: Float,
    val alpha3: Float
)

val LiveAppleDockSpec = AppleDockSpec(
    scale0 = 1.38f, scale1 = 1.03f, scale2 = 0.94f, scale3 = 0.88f,
    lift0Dp = -18f, lift1Dp = -5f, lift2Dp = -1f, lift3Dp = 0f,
    push1Dp = 32f, push2Dp = 20f, push3Dp = 12f,
    alpha0 = 1f, alpha1 = 0.86f, alpha2 = 0.70f, alpha3 = 0.54f
)

val VodAppleDockSpec = AppleDockSpec(
    scale0 = 1.32f, scale1 = 0.93f, scale2 = 0.85f, scale3 = 0.79f,
    lift0Dp = -14f, lift1Dp = -2f, lift2Dp = 0f, lift3Dp = 0f,
    push1Dp = 28f, push2Dp = 16f, push3Dp = 10f,
    alpha0 = 1f, alpha1 = 0.78f, alpha2 = 0.60f, alpha3 = 0.44f
)

val FmAppleDockSpec = AppleDockSpec(
    scale0 = 1.42f, scale1 = 1.03f, scale2 = 0.93f, scale3 = 0.86f,
    lift0Dp = -20f, lift1Dp = -6f, lift2Dp = -2f, lift3Dp = 0f,
    push1Dp = 32f, push2Dp = 20f, push3Dp = 12f,
    alpha0 = 1f, alpha1 = 0.86f, alpha2 = 0.70f, alpha3 = 0.52f
)

private val AppleDockSpring = spring<Float>(
    dampingRatio = 0.90f,
    stiffness = 380f,
    visibilityThreshold = 0.001f
)

private const val DOCK_VISIBLE_RADIUS = 5

private fun dockSmoothstep(t: Float): Float {
    val c = t.coerceIn(0f, 1f)
    return c * c * (3f - 2f * c)
}

private fun dockLerp(a: Float, b: Float, t: Float): Float = a + (b - a) * t

private fun sampleAppleDockCurve(absDist: Float, v0: Float, v1: Float, v2: Float, v3: Float): Float = when {
    absDist < 1f -> dockLerp(v0, v1, dockSmoothstep(absDist))
    absDist < 2f -> dockLerp(v1, v2, (absDist - 1f).coerceIn(0f, 1f))
    absDist < 3f -> dockLerp(v2, v3, (absDist - 2f).coerceIn(0f, 1f))
    else -> v3
}

private fun wrapDockIndex(slot: Int, count: Int, looping: Boolean): Int {
    if (count <= 0) return 0
    return if (looping) {
        ((slot % count) + count) % count
    } else {
        slot.coerceIn(0, count - 1)
    }
}

/**
 * Pure GPU, zero-LazyRow Apple macOS-style Dock carousel engineered for locked 60fps on Android 9+ TVs.
 *
 * Uses a single focusable container and a fixed 11-slot virtualized pool driven by one continuous
 * [Animatable] scroll position evaluated strictly inside [Modifier.graphicsLayer] (zero per-frame
 * Compose recompositions and zero per-card animation coroutines).
 */
@Composable
fun <T> AppleDockCarousel(
    items: List<T>,
    selectedIndex: Int,
    cardWidth: Dp,
    cardHeight: Dp,
    stageHeight: Dp,
    overlapDp: Dp,
    spec: AppleDockSpec,
    looping: Boolean,
    itemKey: (T) -> Any,
    onSelectSettled: (index: Int, item: T) -> Unit,
    onActivate: (index: Int, item: T) -> Unit,
    onDockFocusChanged: (Boolean) -> Unit = {},
    onMoveUp: (() -> Unit)? = null,
    focusRequester: FocusRequester? = null,
    showShelf: Boolean = true,
    bottomPadding: Dp = 14.dp,
    shelfWidthFraction: Float = 0.84f,
    modifier: Modifier = Modifier,
    itemContent: @Composable BoxScope.(item: T, index: Int, isActive: Boolean, isDockFocused: Boolean) -> Unit
) {
    if (items.isEmpty()) return

    val n = items.size
    val isLooping = looping && n >= 3
    val safeInitial = selectedIndex.coerceIn(0, n - 1)
    val baseSlot = if (isLooping) 100_000 else 0

    var targetSlot by remember(n, isLooping) {
        mutableIntStateOf(baseSlot + safeInitial)
    }
    val scrollPos = remember(n, isLooping) {
        Animatable((baseSlot + safeInitial).toFloat())
    }
    var lastSettledIndex by remember(n, isLooping) { mutableIntStateOf(-1) }
    var lastListKey by remember(n, isLooping) { mutableStateOf(itemKey(items.first())) }
    var isDockFocused by remember { mutableStateOf(false) }

    val scope = rememberCoroutineScope()
    val density = LocalDensity.current
    val stridePx = with(density) { (cardWidth - overlapDp).toPx() }

    val latestItems by rememberUpdatedState(items)
    val latestOnSelectSettled by rememberUpdatedState(onSelectSettled)
    val latestOnActivate by rememberUpdatedState(onActivate)
    val latestOnDockFocusChanged by rememberUpdatedState(onDockFocusChanged)
    val latestOnMoveUp by rememberUpdatedState(onMoveUp)

    // Sync external selection/category changes without fighting active D-pad navigation
    val firstKey = itemKey(items.first())
    LaunchedEffect(n, isLooping, selectedIndex, firstKey) {
        val safeTarget = selectedIndex.coerceIn(0, n - 1)
        val listChanged = firstKey != lastListKey
        if (listChanged) {
            lastListKey = firstKey
            lastSettledIndex = -1
            val resetSlot = baseSlot + safeTarget
            targetSlot = resetSlot
            scrollPos.snapTo(resetSlot.toFloat())
            return@LaunchedEffect
        }
        if (safeTarget == lastSettledIndex) {
            // Ignore echo from our own onSelectSettled callback during rapid D-pad navigation
            return@LaunchedEffect
        }
        val curReal = wrapDockIndex(targetSlot, n, isLooping)
        if (curReal != safeTarget) {
            val newSlot = if (isLooping) {
                var delta = safeTarget - curReal
                if (delta > n / 2) delta -= n
                if (delta < -n / 2) delta += n
                targetSlot + delta
            } else {
                safeTarget
            }
            targetSlot = newSlot
            scrollPos.animateTo(newSlot.toFloat(), AppleDockSpring)
        }
    }

    // Debounce Hero / ViewModel updates during rapid D-pad holds so Dock glides at locked 60fps
    LaunchedEffect(targetSlot, n, isLooping) {
        delay(100L)
        val curItems = latestItems
        if (curItems.isEmpty()) return@LaunchedEffect
        val realIdx = wrapDockIndex(targetSlot, curItems.size, isLooping)
        lastSettledIndex = realIdx
        latestOnSelectSettled(realIdx, curItems[realIdx])
    }

    fun stepToSlot(nextSlot: Int) {
        val clamped = if (isLooping) nextSlot else nextSlot.coerceIn(0, n - 1)
        if (clamped == targetSlot) return
        targetSlot = clamped
        scope.launch {
            scrollPos.animateTo(clamped.toFloat(), AppleDockSpring)
        }
    }

    val centerSlot by remember(scrollPos) {
        derivedStateOf { scrollPos.value.roundToInt() }
    }

    Box(
        contentAlignment = Alignment.BottomCenter,
        modifier = modifier
            .fillMaxWidth()
            .height(stageHeight)
            .clipToBounds()
            .let { if (focusRequester != null) it.focusRequester(focusRequester) else it }
            .onFocusChanged { fs ->
                val focused = fs.isFocused || fs.hasFocus
                if (isDockFocused != focused) {
                    isDockFocused = focused
                    latestOnDockFocusChanged(focused)
                }
            }
            .onPreviewKeyEvent { ev ->
                if (ev.type != KeyEventType.KeyDown) return@onPreviewKeyEvent false
                when (ev.key) {
                    Key.DirectionLeft -> {
                        stepToSlot(targetSlot - 1)
                        true
                    }
                    Key.DirectionRight -> {
                        stepToSlot(targetSlot + 1)
                        true
                    }
                    Key.DirectionCenter, Key.Enter, Key.NumPadEnter -> {
                        val curItems = latestItems
                        if (curItems.isNotEmpty()) {
                            val idx = wrapDockIndex(targetSlot, curItems.size, isLooping)
                            latestOnActivate(idx, curItems[idx])
                        }
                        true
                    }
                    Key.DirectionDown -> true
                    Key.DirectionUp -> {
                        val handler = latestOnMoveUp
                        if (handler != null) {
                            handler()
                            true
                        } else {
                            false
                        }
                    }
                    else -> false
                }
            }
            .focusable()
    ) {
        if (showShelf) {
            val shelfShape = RoundedCornerShape(22.dp)
            Box(
                modifier = Modifier
                    .padding(bottom = (bottomPadding - 6.dp).coerceAtLeast(2.dp))
                    .fillMaxWidth(shelfWidthFraction)
                    .height((cardHeight * 0.56f).coerceIn(48.dp, 86.dp))
                    .clip(shelfShape)
                    .background(
                        Brush.verticalGradient(
                            0.0f to Color(0x361E293B),
                            1.0f to Color(0x6E0B101B)
                        )
                    )
                    .border(
                        width = 0.8.dp,
                        color = if (isDockFocused) Color(0x33FFFFFF) else Color(0x1FFFFFFF),
                        shape = shelfShape
                    )
            )
        }

        val minSlot = if (isLooping) centerSlot - DOCK_VISIBLE_RADIUS else (centerSlot - DOCK_VISIBLE_RADIUS).coerceAtLeast(0)
        val maxSlot = if (isLooping) centerSlot + DOCK_VISIBLE_RADIUS else (centerSlot + DOCK_VISIBLE_RADIUS).coerceAtMost(n - 1)

        for (slotIdx in minSlot..maxSlot) {
            key(slotIdx) {
                val realIdx = wrapDockIndex(slotIdx, n, isLooping)
                val item = items[realIdx]
                val isActive = slotIdx == centerSlot
                val zOrder = 100f - abs(slotIdx - centerSlot) * 10f

                Box(
                    contentAlignment = Alignment.BottomCenter,
                    modifier = Modifier
                        .padding(bottom = bottomPadding)
                        .zIndex(zOrder)
                        .width(cardWidth)
                        .height(cardHeight)
                        .graphicsLayer {
                            val rel = slotIdx - scrollPos.value
                            val absRel = abs(rel)
                            val scale = sampleAppleDockCurve(absRel, spec.scale0, spec.scale1, spec.scale2, spec.scale3)
                            val liftDp = sampleAppleDockCurve(absRel, spec.lift0Dp, spec.lift1Dp, spec.lift2Dp, spec.lift3Dp)
                            val pushMagDp = sampleAppleDockCurve(absRel, 0f, spec.push1Dp, spec.push2Dp, spec.push3Dp)
                            val pushSignedDp = when {
                                rel < -0.0001f -> -pushMagDp
                                rel > 0.0001f -> pushMagDp
                                else -> 0f
                            }
                            val baseAlpha = sampleAppleDockCurve(absRel, spec.alpha0, spec.alpha1, spec.alpha2, spec.alpha3)
                            val edgeFade = if (absRel > 3.6f) {
                                (1f - (absRel - 3.6f) / 1.1f).coerceIn(0f, 1f)
                            } else {
                                1f
                            }

                            val densityPx = this.density
                            translationX = rel * stridePx + pushSignedDp * densityPx
                            translationY = liftDp * densityPx
                            scaleX = scale
                            scaleY = scale
                            alpha = baseAlpha * edgeFade
                            transformOrigin = TransformOrigin(0.5f, 1.0f)
                        }
                        .pointerInput(slotIdx, n) {
                            detectTapGestures {
                                if (slotIdx == targetSlot) {
                                    val curItems = latestItems
                                    if (curItems.isNotEmpty()) {
                                        val idx = wrapDockIndex(slotIdx, curItems.size, isLooping)
                                        latestOnActivate(idx, curItems[idx])
                                    }
                                } else {
                                    stepToSlot(slotIdx)
                                }
                            }
                        }
                ) {
                    itemContent(item, realIdx, isActive, isDockFocused)
                }
            }
        }
    }
}
