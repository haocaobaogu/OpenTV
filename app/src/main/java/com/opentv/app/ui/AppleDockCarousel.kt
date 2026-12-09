package com.opentv.app.ui

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.focusable
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.draggable
import androidx.compose.foundation.gestures.rememberDraggableState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableFloatStateOf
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
import com.opentv.app.ui.input.LocalInteractionMode
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlin.math.abs
import kotlin.math.ceil
import kotlin.math.floor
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
    stiffness = 320f,
    visibilityThreshold = 0.001f
)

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

internal fun computeNaturalCameraTarget(
    targetSlot: Int,
    currentCam: Float,
    itemCount: Int,
    visibleSlots: Float
): Float {
    if (itemCount <= 0) return 0f
    val maxCam = (itemCount.toFloat() - visibleSlots).coerceAtLeast(0f)
    val clampedCur = currentCam.coerceIn(0f, maxCam)
    val slot = targetSlot.coerceIn(0, itemCount - 1).toFloat()
    val span = (visibleSlots - 1f).coerceAtLeast(0f)
    val rightEdge = clampedCur + span
    return when {
        slot < clampedCur -> slot.coerceIn(0f, maxCam)
        slot > rightEdge -> (slot - span).coerceIn(0f, maxCam)
        else -> clampedCur
    }
}

/**
 * Pure GPU horizontal Cinema Rail for Android TVs with natural focus traversal:
 * D-pad focus moves card-by-card across the visible viewport without pinning focus to the first
 * slot or wrapping/looping around list boundaries. Camera scrolls only as needed to keep the
 * focused card cleanly inside the viewport.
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
    @Suppress("UNUSED_PARAMETER") looping: Boolean = false,
    itemKey: (T) -> Any,
    onSelectSettled: (index: Int, item: T) -> Unit,
    onActivate: (index: Int, item: T) -> Unit,
    onLongPress: ((index: Int, item: T) -> Unit)? = null,
    onDockFocusChanged: (Boolean) -> Unit = {},
    onMoveUp: (() -> Unit)? = null,
    onMoveDown: (() -> Unit)? = null,
    focusRequester: FocusRequester? = null,
    modifier: Modifier = Modifier,
    itemContent: @Composable BoxScope.(item: T, index: Int, isActive: Boolean, isDockFocused: Boolean) -> Unit
) {
    if (items.isEmpty()) return

    val n = items.size
    val safeInitial = selectedIndex.coerceIn(0, n - 1)

    var isDockFocused by remember { mutableStateOf(false) }
    val focusAnim = remember { Animatable(0f) }

    val scope = rememberCoroutineScope()
    val density = LocalDensity.current
    val cardWidthPx = with(density) { cardWidth.toPx() }
    val spacingPx = with(density) { itemSpacing.toPx() }
    val stridePx = cardWidthPx + spacingPx
    val startPadPx = with(density) { startPadding.toPx() }

    val latestItems by rememberUpdatedState(items)
    val latestOnSelectSettled by rememberUpdatedState(onSelectSettled)
    val latestOnActivate by rememberUpdatedState(onActivate)
    val latestOnLongPress by rememberUpdatedState(onLongPress)
    val latestOnDockFocusChanged by rememberUpdatedState(onDockFocusChanged)
    val latestOnMoveUp by rememberUpdatedState(onMoveUp)
    val latestOnMoveDown by rememberUpdatedState(onMoveDown)
    val interactionMode = LocalInteractionMode.current

    LaunchedEffect(isDockFocused) {
        withContext(TvMotionScale) {
            focusAnim.animateTo(
                targetValue = if (isDockFocused) 1f else 0f,
                animationSpec = tween(durationMillis = 190, easing = FastOutSlowInEasing)
            )
        }
    }

    BoxWithConstraints(
        contentAlignment = Alignment.CenterStart,
        modifier = modifier
            .fillMaxWidth()
            .height(stageHeight)
            .clipToBounds()
    ) {
        val containerWidthPx = with(density) { maxWidth.toPx() }
        val visibleSlots = remember(containerWidthPx, startPadPx, spacingPx, stridePx) {
            if (stridePx <= 0f) 4f
            else ((containerWidthPx - startPadPx * 2f + spacingPx) / stridePx).coerceAtLeast(1f)
        }

        val initialCam = computeNaturalCameraTarget(safeInitial, 0f, n, visibleSlots)
        var targetSlot by remember(n) { mutableIntStateOf(safeInitial) }
        val focusPos = remember(n) { Animatable(safeInitial.toFloat()) }
        val cameraPos = remember(n) { Animatable(initialCam) }
        var targetCamera by remember(n) { mutableFloatStateOf(initialCam) }
        var lastSettledIndex by remember(n) { mutableIntStateOf(-1) }
        var lastListKey by remember(n) { mutableStateOf(itemKey(items.first())) }

        // Sync external selection/category changes without forcing left-slot pinning
        val firstKey = itemKey(items.first())
        LaunchedEffect(n, selectedIndex, firstKey, visibleSlots) {
            val safeTarget = selectedIndex.coerceIn(0, n - 1)
            val listChanged = firstKey != lastListKey
            if (listChanged) {
                lastListKey = firstKey
                lastSettledIndex = -1
                targetSlot = safeTarget
                val nextCam = computeNaturalCameraTarget(safeTarget, 0f, n, visibleSlots)
                targetCamera = nextCam
                focusPos.snapTo(safeTarget.toFloat())
                cameraPos.snapTo(nextCam)
                return@LaunchedEffect
            }
            if (safeTarget != lastSettledIndex && targetSlot != safeTarget) {
                targetSlot = safeTarget
                val nextCam = computeNaturalCameraTarget(safeTarget, targetCamera, n, visibleSlots)
                targetCamera = nextCam
                launch(TvMotionScale) { focusPos.animateTo(safeTarget.toFloat(), AppleDockSpring) }
                launch(TvMotionScale) { cameraPos.animateTo(nextCam, AppleDockSpring) }
            } else {
                val ensuredCam = computeNaturalCameraTarget(targetSlot, targetCamera, n, visibleSlots)
                if (abs(ensuredCam - targetCamera) > 0.001f) {
                    targetCamera = ensuredCam
                    cameraPos.snapTo(ensuredCam)
                }
            }
        }

        // Debounce Hero / ViewModel updates during rapid D-pad holds
        LaunchedEffect(targetSlot, n) {
            delay(95L)
            val curItems = latestItems
            if (curItems.isEmpty()) return@LaunchedEffect
            val realIdx = targetSlot.coerceIn(0, curItems.size - 1)
            lastSettledIndex = realIdx
            latestOnSelectSettled(realIdx, curItems[realIdx])
        }

        fun stepToSlot(nextSlot: Int) {
            val clamped = nextSlot.coerceIn(0, n - 1)
            if (clamped == targetSlot) return
            targetSlot = clamped
            val nextCam = computeNaturalCameraTarget(clamped, targetCamera, n, visibleSlots)
            targetCamera = nextCam
            scope.launch(TvMotionScale) { focusPos.animateTo(clamped.toFloat(), AppleDockSpring) }
            scope.launch(TvMotionScale) { cameraPos.animateTo(nextCam, AppleDockSpring) }
        }

        val activeSlotRounded by remember(focusPos) {
            derivedStateOf { focusPos.value.roundToInt().coerceIn(0, n - 1) }
        }
        val minSlot by remember(cameraPos, n) {
            derivedStateOf { (floor(cameraPos.value).toInt() - 1).coerceIn(0, n - 1) }
        }
        val maxSlot by remember(cameraPos, visibleSlots, n) {
            derivedStateOf { (ceil(cameraPos.value + visibleSlots).toInt() + 1).coerceIn(0, n - 1) }
        }

        val maxCam = (n - visibleSlots).coerceAtLeast(0f)
        val dragState = rememberDraggableState { deltaPx ->
            if (stridePx <= 0f || maxCam <= 0f) return@rememberDraggableState
            val nextCam = (cameraPos.value - deltaPx / stridePx).coerceIn(0f, maxCam)
            targetCamera = nextCam
            scope.launch {
                cameraPos.snapTo(nextCam)
            }
        }

        Box(
            contentAlignment = Alignment.CenterStart,
            modifier = Modifier
                .fillMaxWidth()
                .height(stageHeight)
                .draggable(
                    state = dragState,
                    orientation = Orientation.Horizontal,
                    enabled = maxCam > 0f,
                    onDragStopped = { velocityPxPerSec ->
                        if (stridePx <= 0f || maxCam <= 0f) return@draggable
                        // Project smooth inertial fling distance based on release velocity
                        val flingSlots = (-velocityPxPerSec / stridePx) * 0.22f
                        val projectedCam = (cameraPos.value + flingSlots).coerceIn(0f, maxCam)
                        targetCamera = projectedCam
                        val nearestSlot = projectedCam.roundToInt().coerceIn(0, n - 1)
                        targetSlot = nearestSlot
                        scope.launch(TvMotionScale) {
                            cameraPos.animateTo(projectedCam, AppleDockSpring)
                        }
                        scope.launch(TvMotionScale) {
                            focusPos.animateTo(nearestSlot.toFloat(), AppleDockSpring)
                        }
                    }
                )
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
                            if (targetSlot > 0) {
                                stepToSlot(targetSlot - 1)
                            }
                            true
                        }
                        Key.DirectionRight -> {
                            if (targetSlot < n - 1) {
                                stepToSlot(targetSlot + 1)
                            }
                            true
                        }
                        Key.DirectionCenter, Key.Enter, Key.NumPadEnter -> {
                            val curItems = latestItems
                            if (curItems.isNotEmpty()) {
                                val idx = targetSlot.coerceIn(0, curItems.size - 1)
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
            for (slotIdx in minSlot..maxSlot) {
                key(slotIdx) {
                    val item = items[slotIdx]
                    val isActive = slotIdx == activeSlotRounded
                    val zOrder = if (isActive) 10f else 1f

                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .zIndex(zOrder)
                            .width(cardWidth)
                            .height(cardHeight)
                            .graphicsLayer {
                                val fp = focusAnim.value
                                val camRel = slotIdx - cameraPos.value
                                val absFocusRel = abs(slotIdx - focusPos.value)

                                val rawScale = sampleAppleDockCurve(absFocusRel, spec.scale0, spec.scale1, spec.scale2, spec.scale3)
                                val scale = 1f + (rawScale - 1f) * fp
                                val liftDp = sampleAppleDockCurve(absFocusRel, spec.lift0Dp, spec.lift1Dp, spec.lift2Dp, spec.lift3Dp) * fp
                                val baseAlpha = sampleAppleDockCurve(absFocusRel, spec.alpha0, spec.alpha1, spec.alpha2, spec.alpha3)
                                val effectiveAlpha = if (isDockFocused || fp > 0.05f) {
                                    baseAlpha
                                } else {
                                    dockLerp(0.84f, baseAlpha, fp)
                                }
                                val leftFade = if (camRel < -0.15f) {
                                    (1f - (-camRel - 0.15f) / 0.72f).coerceIn(0f, 1f)
                                } else {
                                    1f
                                }
                                val rightFade = if (camRel > visibleSlots - 0.25f) {
                                    (1f - (camRel - (visibleSlots - 0.25f)) / 0.9f).coerceIn(0f, 1f)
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
                            .pointerInput(slotIdx, n, interactionMode.isTouchMode) {
                                detectTapGestures(
                                    onTap = {
                                        val curItems = latestItems
                                        if (curItems.isEmpty()) return@detectTapGestures
                                        val idx = slotIdx.coerceIn(0, curItems.size - 1)
                                        if (interactionMode.isTouchMode) {
                                            stepToSlot(idx)
                                            latestOnActivate(idx, curItems[idx])
                                        } else if (slotIdx == targetSlot) {
                                            latestOnActivate(idx, curItems[idx])
                                        } else {
                                            stepToSlot(idx)
                                        }
                                    },
                                    onLongPress = {
                                        val handler = latestOnLongPress ?: return@detectTapGestures
                                        val curItems = latestItems
                                        if (curItems.isNotEmpty()) {
                                            val idx = slotIdx.coerceIn(0, curItems.size - 1)
                                            handler(idx, curItems[idx])
                                        }
                                    }
                                )
                            }
                    ) {
                        itemContent(item, slotIdx, isActive, isDockFocused)
                    }
                }
            }
        }
    }
}
