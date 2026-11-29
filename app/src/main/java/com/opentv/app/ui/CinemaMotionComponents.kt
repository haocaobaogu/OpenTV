package com.opentv.app.ui

import android.graphics.BitmapFactory
import android.util.LruCache
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.focusable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.net.HttpURLConnection
import java.net.URL

// Apple TV Cinema Dark Palette
val TvBgDeep = Color(0xFF07090D)
val TvSurface = Color(0xFF101520)
val TvSurfaceRaised = Color(0xFF171E2E)
val TvBorderSubtle = Color(0x18FFFFFF)
val TvTextPrimary = Color(0xFFF3F6FA)
val TvTextSecondary = Color(0xFF94A3B8)
val TvAccentBlue = Color(0xFF38BDF8)
val TvAccentEmerald = Color(0xFF34D399)

/**
 * Pure Native 60fps Borderless Silky Fluid Orbital Spinner (zero border, zero box).
 * Matches the frameless CinemaBufferingLoader on Web Preview with elastic comet sweep + inner counter arc.
 */
@Composable
fun CinemaFluidSpinner(
    size: Dp = 46.dp,
    accentColor: Color = Color.White,
    modifier: Modifier = Modifier
) {
    val infinite = rememberInfiniteTransition(label = "cinema_spinner")

    val outerRotation by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1450, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "outer_rot"
    )

    val sweepAngle by infinite.animateFloat(
        initialValue = 38f,
        targetValue = 235f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 950, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "sweep"
    )

    val innerRotation by infinite.animateFloat(
        initialValue = 360f,
        targetValue = 0f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2200, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "inner_rot"
    )

    val auraAlpha by infinite.animateFloat(
        initialValue = 0.22f,
        targetValue = 0.52f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1600, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "aura"
    )

    Canvas(modifier = modifier.size(size)) {
        val strokePx = size.toPx() * 0.068f
        val inset = strokePx * 1.4f
        val arcSize = Size(this.size.width - inset * 2f, this.size.height - inset * 2f)

        // Ambient breathing halo behind the fluid ring
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(accentColor.copy(alpha = auraAlpha * 0.45f), Color.Transparent),
                center = center,
                radius = this.size.minDimension * 0.72f
            ),
            radius = this.size.minDimension * 0.72f
        )

        // Recessed hairline orbital track
        drawArc(
            color = accentColor.copy(alpha = 0.14f),
            startAngle = 0f,
            sweepAngle = 360f,
            useCenter = false,
            topLeft = Offset(inset, inset),
            size = arcSize,
            style = Stroke(width = strokePx * 0.9f)
        )

        // Primary luminous comet arc with sweep gradient tail
        rotate(degrees = outerRotation, pivot = center) {
            drawArc(
                brush = Brush.sweepGradient(
                    0.0f to Color.Transparent,
                    0.35f to accentColor.copy(alpha = 0.45f),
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

        // Delicate counter-rotating inner specular arc
        val innerInset = this.size.minDimension * 0.28f
        val innerSize = Size(this.size.width - innerInset * 2f, this.size.height - innerInset * 2f)
        rotate(degrees = innerRotation, pivot = center) {
            drawArc(
                color = accentColor.copy(alpha = 0.34f),
                startAngle = 0f,
                sweepAngle = 78f,
                useCenter = false,
                topLeft = Offset(innerInset, innerInset),
                size = innerSize,
                style = Stroke(width = strokePx * 0.55f, cap = StrokeCap.Round)
            )
        }
    }
}

/**
 * Completely borderless, frameless cinema buffering overlay floating over the video canvas.
 * Zero box, zero border — only a soft ambient vignette, fluid dual-ring comet spinner,
 * drop-shadowed title, and a silky gliding indeterminate light beam.
 */
@Composable
fun CinemaBufferingOverlay(
    visible: Boolean,
    title: String,
    subtitle: String,
    isLive: Boolean
) {
    val infinite = rememberInfiniteTransition(label = "beam")
    val beamProgress by infinite.animateFloat(
        initialValue = -0.45f,
        targetValue = 1.15f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1450, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "beam_x"
    )

    AnimatedVisibility(
        visible = visible,
        enter = fadeIn(tween(220)) + scaleIn(tween(240), initialScale = 0.94f),
        exit = fadeOut(tween(200)) + scaleOut(tween(200), targetScale = 0.96f),
        modifier = Modifier.fillMaxSize()
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            // Soft borderless radial scrim ensuring legibility on bright or dark video frames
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

                // Silky borderless indeterminate luminous light beam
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
                        topLeft = Offset(startX.coerceIn(0f, w), 0f),
                        size = Size(
                            width = ((startX + beamW).coerceIn(0f, w) - startX.coerceIn(0f, w)).coerceAtLeast(0f),
                            height = h
                        ),
                        cornerRadius = CornerRadius(h, h)
                    )
                }
            }
        }
    }
}

/**
 * Apple TV Spring Focus Card / Button:
 * Smooth 60fps spring scale + crisp 2dp luminous white rim on D-Pad focus.
 */
@Composable
fun TvFocusCard(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    shape: RoundedCornerShape = RoundedCornerShape(16.dp),
    containerColor: Color = TvSurface,
    focusedColor: Color = TvSurfaceRaised,
    selected: Boolean = false,
    content: @Composable BoxScope.(isFocused: Boolean) -> Unit
) {
    var isFocused by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(
        targetValue = if (isFocused) 1.038f else 1f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMedium
        ),
        label = "tv_focus_scale"
    )

    val bg = when {
        isFocused -> focusedColor
        selected -> Color(0xFF1D273B)
        else -> containerColor
    }
    val borderColor = when {
        isFocused -> Color.White.copy(alpha = 0.95f)
        selected -> TvAccentBlue.copy(alpha = 0.65f)
        else -> TvBorderSubtle
    }
    val borderWidth = if (isFocused) 2.dp else 1.dp

    Box(
        modifier = modifier
            .scale(scale)
            .clip(shape)
            .background(bg, shape)
            .border(borderWidth, borderColor, shape)
            .onFocusChanged { isFocused = it.isFocused }
            .focusable()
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
    primary: Boolean = false
) {
    var isFocused by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(
        targetValue = if (isFocused) 1.045f else 1f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMedium
        ),
        label = "btn_scale"
    )
    val shape = RoundedCornerShape(12.dp)
    val bg = when {
        isFocused -> Color.White
        primary -> Color(0xFFF1F5F9)
        else -> Color(0x1CFFFFFF)
    }
    val fg = if (isFocused || primary) Color(0xFF07090D) else Color.White

    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .scale(scale)
            .clip(shape)
            .background(bg, shape)
            .border(
                width = if (isFocused) 2.dp else 1.dp,
                color = if (isFocused) Color.White else Color(0x1AFFFFFF),
                shape = shape
            )
            .onFocusChanged { isFocused = it.isFocused }
            .focusable()
            .clickable(onClick = onClick)
            .padding(horizontal = 18.dp, vertical = 10.dp)
    ) {
        Text(
            text = label,
            color = fg,
            fontSize = 13.sp,
            fontWeight = FontWeight.SemiBold,
            maxLines = 1
        )
    }
}

@Composable
fun TvToastHud(message: String?) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 26.dp),
        contentAlignment = Alignment.TopCenter
    ) {
        AnimatedVisibility(
            visible = !message.isNullOrBlank(),
            enter = fadeIn(tween(180)) + slideInVertically(tween(200)) { -it / 2 },
            exit = fadeOut(tween(180)) + slideOutVertically(tween(180)) { -it / 2 }
        ) {
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(14.dp))
                    .background(Color(0xE00C111C))
                    .border(1.dp, Color(0x28FFFFFF), RoundedCornerShape(14.dp))
                    .padding(horizontal = 20.dp, vertical = 10.dp)
            ) {
                Text(
                    text = message.orEmpty(),
                    color = Color.White,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}

/**
 * Lightweight zero-dependency async poster loader with LruCache & styled cinema fallback.
 */
private object PosterBitmapCache {
    val cache = LruCache<String, ImageBitmap>(64)
}

@Composable
fun TvPosterImage(
    url: String,
    title: String,
    modifier: Modifier = Modifier
) {
    var bitmap by remember(url) { mutableStateOf(PosterBitmapCache.cache.get(url)) }

    LaunchedEffect(url) {
        if (bitmap != null || url.isBlank() || (!url.startsWith("http://") && !url.startsWith("https://"))) {
            return@LaunchedEffect
        }
        val loaded = withContext(Dispatchers.IO) {
            runCatching {
                val conn = (URL(url).openConnection() as HttpURLConnection).apply {
                    connectTimeout = 5000
                    readTimeout = 6000
                    setRequestProperty("User-Agent", "Mozilla/5.0 (Linux; Android TV) AppleWebKit/537.36")
                }
                try {
                    if (conn.responseCode in 200..299) {
                        val opts = BitmapFactory.Options().apply { inSampleSize = 2 }
                        BitmapFactory.decodeStream(conn.inputStream, null, opts)?.asImageBitmap()
                    } else null
                } finally {
                    conn.disconnect()
                }
            }.getOrNull()
        }
        if (loaded != null) {
            PosterBitmapCache.cache.put(url, loaded)
            bitmap = loaded
        }
    }

    Box(
        modifier = modifier.background(
            Brush.linearGradient(
                colors = listOf(Color(0xFF162033), Color(0xFF0C101A))
            )
        ),
        contentAlignment = Alignment.Center
    ) {
        val bmp = bitmap
        if (bmp != null) {
            Image(
                bitmap = bmp,
                contentDescription = title,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
        } else {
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
 * Native Compose Child Lock Sleep Screen (D-Pad friendly 4-digit PIN keypad).
 */
@Composable
fun ChildLockScreen(
    onUnlock: (String) -> Boolean
) {
    var entered by remember { mutableStateOf("") }
    var wrongHint by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(Color(0xFF0A1024), Color(0xFF111936), Color(0xFF070B16))
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .width(420.dp)
                .clip(RoundedCornerShape(28.dp))
                .background(Color(0xCC111827))
                .border(1.dp, Color(0x22FFFFFF), RoundedCornerShape(28.dp))
                .padding(32.dp)
        ) {
            Text(
                text = "护眼休息时间到",
                color = Color.White,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(6.dp))
            Text(
                text = if (wrongHint) "密码不正确，默认密码 1234" else "让眼睛休息一下吧 · 输入家长密码解锁",
                color = if (wrongHint) Color(0xFFFCA5A5) else TvTextSecondary,
                fontSize = 13.sp
            )

            Spacer(Modifier.height(20.dp))

            // 4-dot PIN indicator
            Row(horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                repeat(4) { idx ->
                    val filled = idx < entered.length
                    Box(
                        modifier = Modifier
                            .size(16.dp)
                            .clip(CircleShape)
                            .background(if (filled) TvAccentBlue else Color(0x28FFFFFF))
                    )
                }
            }

            Spacer(Modifier.height(22.dp))

            val rows = listOf(
                listOf("1", "2", "3"),
                listOf("4", "5", "6"),
                listOf("7", "8", "9"),
                listOf("清空", "0", "退格")
            )
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                rows.forEach { row ->
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        row.forEach { key ->
                            TvActionButton(
                                label = key,
                                onClick = {
                                    wrongHint = false
                                    when (key) {
                                        "清空" -> entered = ""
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
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
            }
        }
    }
}
