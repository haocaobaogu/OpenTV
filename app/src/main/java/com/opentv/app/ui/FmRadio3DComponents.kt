package com.opentv.app.ui

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.opentv.app.model.FmStation
import java.util.Locale
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.exp
import kotlin.math.roundToInt
import kotlin.math.sin

@Composable
internal fun FmRadio3DChassis(
    station: FmStation,
    accent: Color,
    isPlaying: Boolean,
    isBuffering: Boolean,
    errorMessage: String?,
    isCompact: Boolean,
    modifier: Modifier = Modifier,
    controlsSlot: @Composable () -> Unit
) {
    val targetNeedleNorm = remember(station) {
        val mhz = station.frequencyMhz
        if (mhz != null && mhz.isFinite()) {
            ((mhz - 87.0f) / (108.5f - 87.0f)).coerceIn(0.03f, 0.97f)
        } else {
            val hash = abs(station.id.hashCode() % 70)
            0.15f + (hash / 100f)
        }
    }
    val animatedNeedle by animateFloatAsState(
        targetValue = targetNeedleNorm,
        animationSpec = spring(dampingRatio = 0.76f, stiffness = 210f),
        label = "fm3d_needle"
    )
    val animatedAccent by animateColorAsState(
        targetValue = accent,
        animationSpec = tween(420),
        label = "fm3d_accent"
    )
    val dialGlow by animateFloatAsState(
        targetValue = if (isPlaying) 1f else if (isBuffering) 0.78f else 0.56f,
        animationSpec = tween(450),
        label = "fm3d_dial_glow"
    )
    val audioMotionPhase by rememberTvMotionPhase(
        active = isPlaying || isBuffering,
        periodMs = 1500L
    )

    val speakerSize = if (isCompact) 140.dp else 164.dp
    val cabinetRadius = 22.dp
    val faceplateRadius = 14.dp
    val tungstenAmber = Color(0xFFFFA834)

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .widthIn(max = 1040.dp)
            .fillMaxWidth()
    ) {
        // Outer Walnut-Wood 3D Beveled Cabinet
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .drawBehind {
                    // Ground studio contact shadow
                    drawOval(
                        brush = Brush.radialGradient(
                            colors = listOf(
                                Color(0xCC000000),
                                Color(0x55000000),
                                Color.Transparent
                            ),
                            center = Offset(size.width * 0.5f, size.height + 6.dp.toPx()),
                            radius = size.width * 0.54f
                        ),
                        topLeft = Offset(size.width * 0.04f, size.height - 10.dp.toPx()),
                        size = Size(size.width * 0.92f, 26.dp.toPx())
                    )
                    // Ambient acoustic warmth halo from cabinet
                    drawRoundRect(
                        brush = Brush.radialGradient(
                            colors = listOf(
                                animatedAccent.copy(alpha = if (isPlaying) 0.18f else 0.08f),
                                Color.Transparent
                            ),
                            center = Offset(size.width * 0.5f, size.height * 0.5f),
                            radius = size.width * 0.55f
                        ),
                        topLeft = Offset(-12.dp.toPx(), -8.dp.toPx()),
                        size = Size(size.width + 24.dp.toPx(), size.height + 16.dp.toPx()),
                        cornerRadius = CornerRadius(32.dp.toPx(), 32.dp.toPx())
                    )
                }
                .clip(RoundedCornerShape(cabinetRadius))
                .drawBehind {
                    val r = cabinetRadius.toPx()
                    // Base walnut body gradient (top-lit 3D wood bevel)
                    drawRoundRect(
                        brush = Brush.verticalGradient(
                            0.0f to Color(0xFF7B4E2D),
                            0.05f to Color(0xFF5D371D),
                            0.50f to Color(0xFF3E2312),
                            0.93f to Color(0xFF28150A),
                            1.0f to Color(0xFF140903)
                        ),
                        cornerRadius = CornerRadius(r, r)
                    )
                    // Subtle horizontal wood grain streaks
                    val grainCount = 18
                    for (i in 1 until grainCount) {
                        val y = (size.height / grainCount) * i
                        val grainAlpha = if (i % 3 == 0) 0.14f else 0.06f
                        drawLine(
                            color = Color(0xFF140802).copy(alpha = grainAlpha),
                            start = Offset(r * 0.4f, y),
                            end = Offset(size.width - r * 0.4f, y + ((i % 5) - 2) * 1.2f),
                            strokeWidth = if (i % 4 == 0) 1.6.dp.toPx() else 0.8.dp.toPx()
                        )
                    }
                    // Top bevel specular highlight
                    drawRoundRect(
                        brush = Brush.verticalGradient(
                            0.0f to Color(0x99EAC096),
                            0.08f to Color(0x28EAC096),
                            0.25f to Color.Transparent
                        ),
                        cornerRadius = CornerRadius(r, r),
                        style = Stroke(width = 1.6.dp.toPx())
                    )
                    // Outer dark chamfer border
                    drawRoundRect(
                        color = Color(0x99080402),
                        cornerRadius = CornerRadius(r, r),
                        style = Stroke(width = 1.dp.toPx())
                    )
                }
                .padding(horizontal = if (isCompact) 14.dp else 18.dp, vertical = if (isCompact) 13.dp else 16.dp)
        ) {
            // Recessed Brushed Gunmetal Faceplate
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(faceplateRadius))
                    .drawBehind {
                        val r = faceplateRadius.toPx()
                        // Recessed inner well shadow around faceplate perimeter
                        drawRoundRect(
                            brush = Brush.verticalGradient(
                                0.0f to Color(0xFF0A0D12),
                                0.06f to Color(0xFF1C222C),
                                0.50f to Color(0xFF161B24),
                                0.94f to Color(0xFF10141B),
                                1.0f to Color(0xFF232B38)
                            ),
                            cornerRadius = CornerRadius(r, r)
                        )
                        // Horizontal brushed aluminum sheen lines
                        val brushLines = 24
                        for (i in 1 until brushLines) {
                            val y = (size.height / brushLines) * i
                            drawLine(
                                color = Color.White.copy(alpha = if (i % 4 == 0) 0.032f else 0.014f),
                                start = Offset(0f, y),
                                end = Offset(size.width, y),
                                strokeWidth = 0.7.dp.toPx()
                            )
                        }
                        // Inner dark bezel shadow & bottom lip highlight
                        drawRoundRect(
                            color = Color(0xCC05070A),
                            cornerRadius = CornerRadius(r, r),
                            style = Stroke(width = 2.dp.toPx())
                        )
                    }
                    .border(1.dp, Color(0x22FFFFFF), RoundedCornerShape(faceplateRadius))
                    .padding(horizontal = if (isCompact) 16.dp else 22.dp, vertical = if (isCompact) 14.dp else 18.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(if (isCompact) 18.dp else 24.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    // Left Side: 3D Acoustic Perforated Speaker Grille + Vintage Metallic Badge
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Fm3DSpeakerGrille(
                            size = speakerSize,
                            accent = animatedAccent,
                            isPlaying = isPlaying || isBuffering,
                            motionPhase = audioMotionPhase
                        )

                        // Riveted metallic nameplate
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            modifier = Modifier
                                .clip(RoundedCornerShape(4.dp))
                                .background(
                                    Brush.verticalGradient(
                                        listOf(Color(0xFF3E4652), Color(0xFF21262E))
                                    )
                                )
                                .border(0.8.dp, Color(0x40FFFFFF), RoundedCornerShape(4.dp))
                                .padding(horizontal = 8.dp, vertical = 2.5.dp)
                        ) {
                            Box(
                                Modifier
                                    .size(3.dp)
                                    .clip(CircleShape)
                                    .background(Color(0xAAFFFFFF))
                            )
                            Text(
                                text = "OPENTV HI-FI",
                                color = Color(0xFFD6DCE5),
                                fontSize = 8.5.sp,
                                fontFamily = FontFamily.Monospace,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 1.4.sp
                            )
                            Box(
                                Modifier
                                    .size(3.dp)
                                    .clip(CircleShape)
                                    .background(Color(0xAAFFFFFF))
                            )
                        }
                    }

                    // Right Side: Top Illuminated 3D Glass Dial + Bottom Control Deck & Rotary Knobs
                    Column(
                        verticalArrangement = Arrangement.spacedBy(if (isCompact) 11.dp else 14.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Fm3DGlassDialWindow(
                            station = station,
                            accent = animatedAccent,
                            tungstenAmber = tungstenAmber,
                            dialGlow = dialGlow,
                            animatedNeedle = animatedNeedle,
                            isPlaying = isPlaying,
                            isBuffering = isBuffering,
                            errorMessage = errorMessage,
                            motionPhase = audioMotionPhase,
                            isCompact = isCompact
                        )

                        // Control Deck: Recessed tactile transport bar + Dual 3D Metallic Rotary Knobs
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(14.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Box(
                                contentAlignment = Alignment.CenterStart,
                                modifier = Modifier
                                    .weight(1f)
                                    .clip(RoundedCornerShape(14.dp))
                                    .background(Color(0x55080B10))
                                    .border(0.8.dp, Color(0x1CFFFFFF), RoundedCornerShape(14.dp))
                                    .padding(horizontal = 10.dp, vertical = 6.dp)
                            ) {
                                controlsSlot()
                            }

                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(if (isCompact) 10.dp else 14.dp)
                            ) {
                                Fm3DRotaryKnob(
                                    label = "VOL",
                                    size = if (isCompact) 38.dp else 44.dp,
                                    angleDeg = if (isPlaying) 32f else -65f,
                                    indicatorColor = if (isPlaying) tungstenAmber else Color(0x88FFFFFF),
                                    isGlowActive = isPlaying
                                )
                                Fm3DRotaryKnob(
                                    label = "TUNING",
                                    size = if (isCompact) 54.dp else 62.dp,
                                    angleDeg = -135f + animatedNeedle * 270f,
                                    indicatorColor = Color(0xFFFF5A36),
                                    isGlowActive = true
                                )
                            }
                        }
                    }
                }
            }
        }

        // Dual 3D Chamfered Metallic Cabinet Feet
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier
                .fillMaxWidth(0.84f)
                .padding(top = 0.dp)
        ) {
            repeat(2) {
                Box(
                    modifier = Modifier
                        .width(if (isCompact) 44.dp else 54.dp)
                        .height(if (isCompact) 7.dp else 9.dp)
                        .clip(RoundedCornerShape(bottomStart = 6.dp, bottomEnd = 6.dp))
                        .background(
                            Brush.verticalGradient(
                                listOf(Color(0xFF0C0E12), Color(0xFF2B313B), Color(0xFF12151B))
                            )
                        )
                        .border(0.6.dp, Color(0x28FFFFFF), RoundedCornerShape(bottomStart = 6.dp, bottomEnd = 6.dp))
                )
            }
        }
    }
}

@Composable
private fun Fm3DSpeakerGrille(
    size: Dp,
    accent: Color,
    isPlaying: Boolean,
    motionPhase: Float
) {
    val pulse = if (isPlaying) 0.5f + 0.5f * sin(motionPhase * 2f) else 0f

    Canvas(modifier = Modifier.size(size)) {
        val cx = this.size.width * 0.5f
        val cy = this.size.height * 0.5f
        val outerR = this.size.minDimension * 0.5f

        // Drop shadow into gunmetal faceplate
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(Color(0xDD000000), Color.Transparent),
                center = Offset(cx + 2.dp.toPx(), cy + 4.dp.toPx()),
                radius = outerR * 1.06f
            ),
            radius = outerR * 1.06f,
            center = Offset(cx + 2.dp.toPx(), cy + 4.dp.toPx())
        )

        // Outer lathe-turned metallic bezel ring (top-left bright, bottom-right shaded)
        drawCircle(
            brush = Brush.linearGradient(
                colors = listOf(Color(0xFF7D8796), Color(0xFF333944), Color(0xFF1A1E25)),
                start = Offset(0f, 0f),
                end = Offset(this.size.width, this.size.height)
            ),
            radius = outerR,
            center = Offset(cx, cy)
        )

        // Inner bevel step
        val rimR = outerR * 0.91f
        drawCircle(
            brush = Brush.linearGradient(
                colors = listOf(Color(0xFF111419), Color(0xFF2E3540), Color(0xFF535D6C)),
                start = Offset(0f, 0f),
                end = Offset(this.size.width, this.size.height)
            ),
            radius = rimR,
            center = Offset(cx, cy)
        )

        // Deep acoustic chamber background + subtle woofer cone shading
        val meshR = outerR * 0.86f
        val wooferGlowRadius = meshR * (0.58f + pulse * 0.10f)
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    Color(0xFF222731),
                    Color(0xFF12161D),
                    Color(0xFF07090D)
                ),
                center = Offset(cx, cy),
                radius = meshR
            ),
            radius = meshR,
            center = Offset(cx, cy)
        )

        if (isPlaying) {
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        accent.copy(alpha = 0.22f + pulse * 0.14f),
                        accent.copy(alpha = 0.06f),
                        Color.Transparent
                    ),
                    center = Offset(cx, cy),
                    radius = wooferGlowRadius
                ),
                radius = wooferGlowRadius,
                center = Offset(cx, cy)
            )
        }

        // 3D Concentric Perforated Dot-Matrix Grille
        val step = 6.5.dp.toPx()
        val holeR = 1.65.dp.toPx()
        val maxGrid = (meshR / step).toInt()
        for (gx in -maxGrid..maxGrid) {
            for (gy in -maxGrid..maxGrid) {
                val dx = gx * step
                val dy = gy * step
                val dist = kotlin.math.hypot(dx.toDouble(), dy.toDouble()).toFloat()
                if (dist <= meshR - holeR * 2f) {
                    val radialNorm = dist / meshR
                    val dotCenter = Offset(cx + dx, cy + dy)
                    // Deep dark hole
                    drawCircle(
                        color = Color(0xFF030406),
                        radius = holeR,
                        center = dotCenter
                    )
                    // Micro lower highlight edge simulating stamped metal thickness
                    if (radialNorm < 0.85f) {
                        drawCircle(
                            color = Color.White.copy(alpha = 0.07f * (1f - radialNorm)),
                            radius = holeR * 0.55f,
                            center = Offset(dotCenter.x + 0.5.dp.toPx(), dotCenter.y + 0.6.dp.toPx())
                        )
                    }
                }
            }
        }

        // Center dust-cap dome silhouette behind perforated grille
        val domeR = meshR * (0.24f + pulse * 0.025f)
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    Color(0x38FFFFFF),
                    Color(0x14FFFFFF),
                    Color.Transparent
                ),
                center = Offset(cx - domeR * 0.25f, cy - domeR * 0.25f),
                radius = domeR
            ),
            radius = domeR,
            center = Offset(cx, cy)
        )
    }
}

@Composable
private fun Fm3DGlassDialWindow(
    station: FmStation,
    accent: Color,
    tungstenAmber: Color,
    dialGlow: Float,
    animatedNeedle: Float,
    isPlaying: Boolean,
    isBuffering: Boolean,
    errorMessage: String?,
    motionPhase: Float,
    isCompact: Boolean
) {
    val hasNumericBand = station.frequencyMhz != null || station.frequencyLabel.startsWith("AM", ignoreCase = true)
    val (freqMain, freqUnit) = remember(station) {
        val mhz = station.frequencyMhz
        val label = station.frequencyLabel
        when {
            mhz != null && mhz.isFinite() -> String.format(Locale.US, "%.1f", mhz) to "MHz"
            label.startsWith("AM", ignoreCase = true) ->
                label.removePrefix("AM").removePrefix("am").trim().ifEmpty { "AM" } to "kHz"
            else -> "" to ""
        }
    }

    val dialRadius = 12.dp
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(dialRadius))
            .drawBehind {
                val r = dialRadius.toPx()
                // Deep recessed green-obsidian backlit glass background
                drawRoundRect(
                    brush = Brush.verticalGradient(
                        0.0f to Color(0xFF080D0B),
                        0.45f to Color(0xFF0E1714),
                        1.0f to Color(0xFF09100E)
                    ),
                    cornerRadius = CornerRadius(r, r)
                )
                // Warm tungsten dial lamp bloom from top & behind needle
                val glowCenterX = if (station.frequencyMhz != null) {
                    size.width * (0.10f + animatedNeedle * 0.72f)
                } else {
                    size.width * 0.42f
                }
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            tungstenAmber.copy(alpha = 0.20f * dialGlow),
                            accent.copy(alpha = 0.08f * dialGlow),
                            Color.Transparent
                        ),
                        center = Offset(glowCenterX, size.height * 0.55f),
                        radius = size.width * 0.45f
                    ),
                    radius = size.width * 0.45f,
                    center = Offset(glowCenterX, size.height * 0.55f)
                )
                // Diagonal glass sheen highlight (top-left reflection)
                val glassPath = Path().apply {
                    moveTo(0f, 0f)
                    lineTo(size.width * 0.58f, 0f)
                    lineTo(size.width * 0.34f, size.height * 0.55f)
                    lineTo(0f, size.height * 0.55f)
                    close()
                }
                drawPath(
                    path = glassPath,
                    brush = Brush.verticalGradient(
                        listOf(Color.White.copy(alpha = 0.07f), Color.Transparent)
                    )
                )
                // Recessed inner window frame shadow
                drawRoundRect(
                    color = Color(0xE0020304),
                    cornerRadius = CornerRadius(r, r),
                    style = Stroke(width = 2.6.dp.toPx())
                )
            }
            .border(1.dp, Color(0x28FFFFFF), RoundedCornerShape(dialRadius))
            .padding(horizontal = if (isCompact) 14.dp else 18.dp, vertical = if (isCompact) 10.dp else 13.dp)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(if (isCompact) 8.dp else 10.dp)) {
            // Top Dial Row: Station Title + Stereo Pilot Lamp | Frequency Nixie Readout + Analog VU Meter
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    verticalArrangement = Arrangement.spacedBy(3.dp),
                    modifier = Modifier
                        .weight(1f)
                        .padding(end = 12.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        // Glowing stereo pilot bulb
                        Box(
                            modifier = Modifier
                                .size(7.dp)
                                .clip(CircleShape)
                                .background(
                                    when {
                                        isPlaying -> Color(0xFFFF4D2E)
                                        isBuffering -> Color(0xFF38BDF8)
                                        else -> Color(0x44FF9F2E)
                                    }
                                )
                        )
                        Text(
                            text = if (isPlaying) "FM STEREO · ON AIR" else if (isBuffering) "TUNING SIGNAL..." else "STANDBY · HI-FI",
                            color = if (isPlaying) tungstenAmber.copy(alpha = 0.92f) else Color(0x88E2E8F0),
                            fontSize = 10.sp,
                            fontFamily = FontFamily.Monospace,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.1.sp
                        )
                    }

                    Text(
                        text = station.name,
                        color = Color(0xFFF8FAFC),
                        fontSize = if (isCompact) 20.sp else 24.sp,
                        fontWeight = FontWeight.ExtraBold,
                        letterSpacing = (-0.4).sp,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )

                    if (!errorMessage.isNullOrBlank()) {
                        Text(
                            text = errorMessage,
                            color = Color(0xFFFF9F0A),
                            fontSize = 11.5.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    } else {
                        val subMeta = buildString {
                            val reg = station.region.trim()
                            if (reg.isNotEmpty() && reg != "全国") {
                                append(reg)
                                append(" · ")
                            }
                            append(station.category)
                        }
                        Text(
                            text = subMeta,
                            color = Color(0x88CBD5E1),
                            fontSize = 11.5.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    if (hasNumericBand) {
                        Row(
                            verticalAlignment = Alignment.Bottom,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = freqMain,
                                color = Color(0xFFFFD584),
                                fontSize = if (isCompact) 30.sp else 36.sp,
                                fontFamily = FontFamily.Monospace,
                                fontWeight = FontWeight.Medium,
                                letterSpacing = (-1.2).sp
                            )
                            Text(
                                text = freqUnit,
                                color = tungstenAmber,
                                fontSize = 11.sp,
                                fontFamily = FontFamily.Monospace,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(bottom = 5.dp)
                            )
                        }
                    } else {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(Color(0x22FF9F2E))
                                .border(0.8.dp, Color(0x44FF9F2E), RoundedCornerShape(8.dp))
                                .padding(horizontal = 10.dp, vertical = 5.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.GraphicEq,
                                contentDescription = null,
                                tint = tungstenAmber,
                                modifier = Modifier.size(15.dp)
                            )
                            Text(
                                text = if (station.frequencyLabel == "央视伴音") "央视伴音" else "高清流媒体",
                                color = Color(0xFFFFDFA0),
                                fontSize = 11.5.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }

                    Fm3DAnalogVuMeter(
                        isPlaying = isPlaying,
                        isBuffering = isBuffering,
                        motionPhase = motionPhase,
                        width = if (isCompact) 76.dp else 88.dp,
                        height = if (isCompact) 42.dp else 48.dp
                    )
                }
            }

            // Bottom Dial Row: Illuminated Glass Frequency Ruler + Red Glowing Needle
            Fm3DBacklitScale(
                station = station,
                accent = accent,
                tungstenAmber = tungstenAmber,
                animatedNeedle = animatedNeedle,
                isPlaying = isPlaying || isBuffering,
                motionPhase = motionPhase
            )
        }
    }
}

@Composable
private fun Fm3DAnalogVuMeter(
    isPlaying: Boolean,
    isBuffering: Boolean,
    motionPhase: Float,
    width: Dp,
    height: Dp
) {
    val targetLevel = when {
        isPlaying -> {
            val w1 = sin(motionPhase * 3.0)
            val w2 = cos(motionPhase * 5.0 + 0.7)
            (0.56 + 0.24 * w1 + 0.12 * w2).toFloat().coerceIn(0.18f, 0.94f)
        }
        isBuffering -> 0.28f + 0.08f * sin(motionPhase * 2f)
        else -> 0.06f
    }
    val smoothLevel by animateFloatAsState(
        targetValue = targetLevel,
        animationSpec = spring(dampingRatio = 0.7f, stiffness = 280f),
        label = "fm3d_vu"
    )

    Canvas(
        modifier = Modifier
            .size(width, height)
            .clip(RoundedCornerShape(8.dp))
            .background(Color(0xFF1A150E))
            .border(1.dp, Color(0x38FFFFFF), RoundedCornerShape(8.dp))
    ) {
        val w = size.width
        val h = size.height
        val pivot = Offset(w * 0.5f, h * 0.94f)
        val arcR = h * 0.72f

        // Warm amber meter backlight
        drawRect(
            brush = Brush.radialGradient(
                colors = listOf(
                    Color(0x66FFAE42),
                    Color(0x18FFAE42),
                    Color.Transparent
                ),
                center = Offset(w * 0.5f, h * 0.55f),
                radius = w * 0.6f
            )
        )

        // Scale arc & red-zone overload marks
        drawArc(
            color = Color(0xAAFFE3A8),
            startAngle = -140f,
            sweepAngle = 72f,
            useCenter = false,
            topLeft = Offset(pivot.x - arcR, pivot.y - arcR),
            size = Size(arcR * 2f, arcR * 2f),
            style = Stroke(width = 1.3.dp.toPx(), cap = StrokeCap.Round)
        )
        drawArc(
            color = Color(0xFFFF4D2E),
            startAngle = -68f,
            sweepAngle = 28f,
            useCenter = false,
            topLeft = Offset(pivot.x - arcR, pivot.y - arcR),
            size = Size(arcR * 2f, arcR * 2f),
            style = Stroke(width = 1.8.dp.toPx(), cap = StrokeCap.Round)
        )

        // Small VU needle
        val angleDeg = -138f + smoothLevel * 96f
        val rad = angleDeg * (PI / 180.0)
        val tip = Offset(
            x = pivot.x + (arcR * 0.92f * cos(rad)).toFloat(),
            y = pivot.y + (arcR * 0.92f * sin(rad)).toFloat()
        )
        drawLine(
            color = Color(0xFFFF5A36),
            start = pivot,
            end = tip,
            strokeWidth = 1.5.dp.toPx(),
            cap = StrokeCap.Round
        )
        drawCircle(
            color = Color(0xFF0A0A0A),
            radius = 3.5.dp.toPx(),
            center = pivot
        )
    }
}

@Composable
private fun Fm3DBacklitScale(
    station: FmStation,
    accent: Color,
    tungstenAmber: Color,
    animatedNeedle: Float,
    isPlaying: Boolean,
    motionPhase: Float
) {
    Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(34.dp)
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val w = size.width
                val h = size.height
                val padX = 4.dp.toPx()
                val spanW = (w - padX * 2).coerceAtLeast(1f)

                if (station.frequencyMhz == null) {
                    val midY = h * 0.5f
                    val barCount = 48
                    val step = spanW / barCount
                    val barW = (step * 0.44f).coerceIn(2.dp.toPx(), 4.dp.toPx())
                    val maxHalf = h * 0.42f
                    val minHalf = 2.dp.toPx()

                    for (i in 0 until barCount) {
                        val norm = (i.toFloat() / (barCount - 1)) * 2f - 1f
                        val env = exp((-norm * norm * 2.8).toDouble()).toFloat()
                        val wave = if (isPlaying) {
                            val w1 = sin((motionPhase * 2f + i * 0.42f).toDouble()).toFloat()
                            val w2 = cos((motionPhase * 3f - i * 0.28f).toDouble()).toFloat()
                            0.36f + 0.64f * abs(w1 * 0.65f + w2 * 0.35f)
                        } else {
                            0.35f + 0.55f * abs(sin((i * 0.62f).toDouble()).toFloat())
                        }
                        val halfH = (minHalf + (maxHalf - minHalf) * env * wave).coerceAtMost(maxHalf)
                        val x = padX + i * step + (step - barW) * 0.5f
                        val prox = (1f - abs(norm)).coerceIn(0f, 1f)
                        drawRoundRect(
                            color = if (prox > 0.3f) tungstenAmber.copy(alpha = 0.4f + prox * 0.55f) else accent.copy(alpha = 0.25f + prox * 0.25f),
                            topLeft = Offset(x, midY - halfH),
                            size = Size(barW, halfH * 2f),
                            cornerRadius = CornerRadius(barW / 2f, barW / 2f)
                        )
                    }
                } else {
                    val baseY = h * 0.84f
                    val needleX = padX + spanW * animatedNeedle

                    drawLine(
                        color = Color(0x30FFE3B0),
                        start = Offset(padX, baseY),
                        end = Offset(w - padX, baseY),
                        strokeWidth = 1.dp.toPx()
                    )

                    val totalSteps = 86 // 87.0..108.5
                    for (i in 0..totalSteps) {
                        val freq = 87.0f + i * 0.25f
                        val ratio = (freq - 87.0f) / (108.5f - 87.0f)
                        val x = padX + spanW * ratio
                        val isWhole = abs(freq - freq.roundToInt()) < 0.01f
                        val isHalf = abs((freq * 2f) - (freq * 2f).roundToInt()) < 0.01f && !isWhole
                        val isMajor = isWhole && freq.roundToInt() % 2 == 0
                        val prox = (1f - abs(x - needleX) / (spanW * 0.08f)).coerceIn(0f, 1f)
                        val topY = when {
                            isMajor -> h * 0.16f - prox * 2.dp.toPx()
                            isWhole -> h * 0.34f - prox * 2.dp.toPx()
                            isHalf -> h * 0.52f
                            else -> h * 0.66f
                        }
                        val baseAlpha = when {
                            isMajor -> 0.62f
                            isWhole -> 0.38f
                            isHalf -> 0.22f
                            else -> 0.12f
                        }
                        drawLine(
                            color = if (prox > 0.2f) Color(0xFFFFD584).copy(alpha = (baseAlpha + prox * 0.38f).coerceAtMost(1f)) else Color(0xFFE7D3B0).copy(alpha = baseAlpha),
                            start = Offset(x, topY),
                            end = Offset(x, baseY),
                            strokeWidth = if (isMajor || prox > 0.4f) 1.4.dp.toPx() else 0.9.dp.toPx()
                        )
                    }

                    // Glowing red-orange analog glass needle
                    drawLine(
                        color = Color(0x55FF4D2E),
                        start = Offset(needleX, h * 0.04f),
                        end = Offset(needleX, h * 0.94f),
                        strokeWidth = 7.dp.toPx(),
                        cap = StrokeCap.Round
                    )
                    drawLine(
                        color = Color(0xFFFF4D2E),
                        start = Offset(needleX, h * 0.04f),
                        end = Offset(needleX, h * 0.94f),
                        strokeWidth = 2.4.dp.toPx(),
                        cap = StrokeCap.Round
                    )
                    drawCircle(
                        color = Color(0xFFFFE5B4),
                        radius = 3.dp.toPx(),
                        center = Offset(needleX, h * 0.08f)
                    )
                }
            }
        }

        if (station.frequencyMhz != null) {
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 2.dp)
            ) {
                listOf("88", "92", "96", "100", "104", "108 MHz").forEach { mark ->
                    Text(
                        text = mark,
                        color = Color(0x88E7D3B0),
                        fontSize = 10.5.sp,
                        fontFamily = FontFamily.Monospace,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }
    }
}

@Composable
private fun Fm3DRotaryKnob(
    label: String,
    size: Dp,
    angleDeg: Float,
    indicatorColor: Color,
    isGlowActive: Boolean
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Canvas(modifier = Modifier.size(size)) {
            val cx = this.size.width * 0.5f
            val cy = this.size.height * 0.5f
            val r = this.size.minDimension * 0.5f

            // Directional 3D cast drop shadow (bottom-right)
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(Color(0xDD000000), Color(0x55000000), Color.Transparent),
                    center = Offset(cx + 3.dp.toPx(), cy + 5.dp.toPx()),
                    radius = r * 1.12f
                ),
                radius = r * 1.12f,
                center = Offset(cx + 3.dp.toPx(), cy + 5.dp.toPx())
            )

            // Knurled outer dark ring ticks
            val tickCount = 24
            for (i in 0 until tickCount) {
                val a = (i.toFloat() / tickCount) * 2f * PI
                val inner = r * 0.90f
                val outer = r * 0.99f
                drawLine(
                    color = Color(0x55FFFFFF),
                    start = Offset(cx + (inner * cos(a)).toFloat(), cy + (inner * sin(a)).toFloat()),
                    end = Offset(cx + (outer * cos(a)).toFloat(), cy + (outer * sin(a)).toFloat()),
                    strokeWidth = 1.dp.toPx()
                )
            }

            // Beveled dark skirt
            drawCircle(
                brush = Brush.linearGradient(
                    colors = listOf(Color(0xFF47505E), Color(0xFF1A1E25), Color(0xFF0A0C10)),
                    start = Offset(0f, 0f),
                    end = Offset(this.size.width, this.size.height)
                ),
                radius = r * 0.90f,
                center = Offset(cx, cy)
            )

            // Lathe-turned conical brushed aluminum cap
            val capR = r * 0.74f
            drawCircle(
                brush = Brush.sweepGradient(
                    colors = listOf(
                        Color(0xFFD9E0EA),
                        Color(0xFF6B7483),
                        Color(0xFFA8B2C1),
                        Color(0xFF454C57),
                        Color(0xFFCBD4E0),
                        Color(0xFF6D7685),
                        Color(0xFFD9E0EA)
                    ),
                    center = Offset(cx, cy)
                ),
                radius = capR,
                center = Offset(cx, cy)
            )
            // Specular highlight bevel on knob cap
            drawCircle(
                color = Color(0x66FFFFFF),
                radius = capR,
                center = Offset(cx, cy),
                style = Stroke(width = 1.dp.toPx())
            )

            // Rotating indicator notch/dot
            rotate(degrees = angleDeg, pivot = Offset(cx, cy)) {
                val markerPos = Offset(cx, cy - capR * 0.62f)
                if (isGlowActive) {
                    drawCircle(
                        color = indicatorColor.copy(alpha = 0.45f),
                        radius = 4.5.dp.toPx(),
                        center = markerPos
                    )
                }
                drawCircle(
                    color = indicatorColor,
                    radius = 2.4.dp.toPx(),
                    center = markerPos
                )
            }
        }

        Text(
            text = label,
            color = Color(0x99CBD5E1),
            fontSize = 8.5.sp,
            fontFamily = FontFamily.Monospace,
            fontWeight = FontWeight.Bold,
            letterSpacing = 1.sp
        )
    }
}
