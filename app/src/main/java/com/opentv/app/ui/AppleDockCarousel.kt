package com.opentv.app.ui

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.focusable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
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
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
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
import kotlinx.coroutines.withContext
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
    scale0 = 1.055f, scale1 = 1f, scale2 = 1f, scale3 = 1f,
    lift0Dp = -3f, lift1Dp = 0f, lift2Dp = 0f, lift3Dp = 0f,
    push1Dp = 0f, push2Dp = 0f, push3Dp = 0f,
    alpha0 = 1f, alpha1 = 0.88f, alpha2 = 0.85f, alpha3 = 0.82f
)

val VodAppleDockSpec = AppleDockSpec(
    scale0 = 1.06f, scale1 = 1f, scale2 = 1f, scale3 = 1f,
    lift0Dp = -4f, lift1Dp = 0f, lift2Dp = 0f, lift3Dp = 0f,
    push1Dp = 0f, push2Dp = 0f, push3Dp = 0f,
    alpha0 = 1f, alpha1 = 0.90f, alpha2 = 0.86f, alpha3 = 0.82f
)

val FmAppleDockSpec = AppleDockSpec(
    scale0 = 1.06f, scale1 = 1f, scale2 = 1f, scale3 = 1f,
    lift0Dp = -4f, lift1Dp = 0f, lift2Dp = 0f, lift3Dp = 0f,
    push1Dp = 0f, push2Dp = 0f, push3Dp = 0f,
    alpha0 = 1f, alpha1 = 0.88f, alpha2 = 0.84f, alpha3 = 0.80f
)

private val AppleDockSpring = spring<Float>(
    dampingRatio = 0.94f,
    stiffness = 300f,
    visibilityThreshold = 0.001f
)

private const val RAIL_TRAILING_SLOTS = 9
private const val RAIL_LEADING_SLOTS = 1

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
 * Pure GPU, zero-LazyRow editorial Cinema Rail engineered for locked 60fps on Android TVs.
 *
 * Renders a uniform, left-anchored horizontal stream of equal-sized cards (Apple TV+ / Max /
 * YouTube TV style) driven by one continuous [Animatable] evaluated strictly inside
 * [Modifier.graphicsLayer] with zero per-frame recompositions.
 */
@Composable
fun <T> AppleDockCarousel(
    items: List<T>,
    selectedIndex: Int,
    cardWidth: Dp,
    cardHeight: Dp,
    stageHeight: Dp,
    startPadding: Dp = 36.dp,
    itemSpacing: Dp = 16.dp,
    spec: AppleDockSpec,
    looping: Boolean,
    itemKey: (T) -> Any,
    onSelectSettled: (index: Int, item: T) -> Unit,
    onActivate: (index: Int, item: T) -> Unit,
    onDockFocusChanged: (Boolean) -> Unit = {},
    onMoveUp: (() -> Unit)? = null,
    onMoveDown: (() -> Unit)? = null,
    focusRequester: FocusRequester? = null,
    modifier: Modifier = Modifier,
    itemContent: @Composable BoxScope.(item: T, index: Int, isActive: Boolean, isDockFocused: Boolean) -> Unit
) {
    if (items.isEmpty()) return

    val n = items.size
    val isLooping = looping && n >= 5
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
    val focusAnim = remember { Animatable(0f) }

    val scope = rememberCoroutineScope()
    val density = LocalDensity.current
    val stridePx = with(density) { (cardWidth + itemSpacing).toPx() }
    val startPadPx = with(density) { startPadding.toPx() }

    val latestItems by rememberUpdatedState(items)
    val latestOnSelectSettled by rememberUpdatedState(onSelectSettled)
    val latestOnActivate by rememberUpdatedState(onActivate)
    val latestOnDockFocusChanged by rememberUpdatedState(onDockFocusChanged)
    val latestOnMoveUp by rememberUpdatedState(onMoveUp)
    val latestOnMoveDown by rememberUpdatedState(onMoveDown)

    LaunchedEffect(isDockFocused) {
        withContext(TvMotionScale) {
            focusAnim.animateTo(
                targetValue = if (isDockFocused) 1f else 0f,
                animationSpec = tween(durationMillis = 190, easing = FastOutSlowInEasing)
            )
        }
    }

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

    // Debounce Hero / ViewModel updates during rapid D-pad holds so Rail glides at locked 60fps
    LaunchedEffect(targetSlot, n, isLooping) {
        delay(95L)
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

    val maxNonLoopCam = (n - 4).coerceAtLeast(0)
    val centerSlot by remember(scrollPos) {
        derivedStateOf { scrollPos.value.roundToInt() }
    }
    val cameraCenterSlot by remember(scrollPos, isLooping, maxNonLoopCam) {
        derivedStateOf {
            if (isLooping) scrollPos.value.roundToInt()
            else scrollPos.value.roundToInt().coerceIn(0, maxNonLoopCam)
        }
    }

    Box(
        contentAlignment = Alignment.CenterStart,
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
                    Key.DirectionDown -> {
                        val handler = latestOnMoveDown
                        if (handler != null) {
                            handler()
                            true
                        } else {
                            true
                        }
                    }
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
        val minSlot = if (isLooping) cameraCenterSlot - RAIL_LEADING_SLOTS else (cameraCenterSlot - RAIL_LEADING_SLOTS).coerceAtLeast(0)
        val maxSlot = if (isLooping) cameraCenterSlot + RAIL_TRAILING_SLOTS else (cameraCenterSlot + RAIL_TRAILING_SLOTS).coerceAtMost(n - 1)

        for (slotIdx in minSlot..maxSlot) {
            key(slotIdx) {
                val realIdx = wrapDockIndex(slotIdx, n, isLooping)
                val item = items[realIdx]
                val isActive = slotIdx == centerSlot
                val zOrder = if (isActive) 10f else 1f

                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .zIndex(zOrder)
                        .width(cardWidth)
                        .height(cardHeight)
                        .graphicsLayer {
                            val fp = focusAnim.value
                            val camPos = if (isLooping) {
                                scrollPos.value
                            } else {
                                scrollPos.value.coerceIn(0f, maxNonLoopCam.toFloat())
                            }
                            val camRel = slotIdx - camPos
                            val absFocusRel = abs(slotIdx - scrollPos.value)

                            val rawScale = sampleAppleDockCurve(absFocusRel, spec.scale0, spec.scale1, spec.scale2, spec.scale3)
                            val scale = 1f + (rawScale - 1f) * fp
                            val liftDp = sampleAppleDockCurve(absFocusRel, spec.lift0Dp, spec.lift1Dp, spec.lift2Dp, spec.lift3Dp) * fp
                            val baseAlpha = sampleAppleDockCurve(absFocusRel, spec.alpha0, spec.alpha1, spec.alpha2, spec.alpha3)
                            val effectiveAlpha = if (isDockFocused || fp > 0.05f) {
                                baseAlpha
                            } else {
                                dockLerp(0.84f, baseAlpha, fp)
                            }
                            val leftFade = if (camRel < -0.10f) {
                                (1f - (-camRel - 0.10f) / 0.72f).coerceIn(0f, 1f)
                            } else {
                                1f
                            }
                            val rightFade = if (camRel > 7.6f) {
                                (1f - (camRel - 7.6f) / 1.2f).coerceIn(0f, 1f)
                            } else {
                                1f
                            }

                            translationX = startPadPx + camRel * stridePx
                            translationY = liftDp * this.density
                            scaleX = scale
                            scaleY = scale
                            alpha = effectiveAlpha * leftFade * rightFade
                            transformOrigin = TransformOrigin(0.5f, 0.5f)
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
