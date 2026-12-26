package com.mathmonsterrpg.app.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.mathmonsterrpg.app.model.MonsterTemplate
import com.mathmonsterrpg.app.model.MonsterType

@Composable
fun MonsterAvatar(
    monster: MonsterTemplate,
    modifier: Modifier = Modifier,
    size: Dp = 150.dp,
    isHit: Boolean = false,
    isSilhouette: Boolean = false
) {
    val infiniteTransition = rememberInfiniteTransition(label = "monster_idle")
    val bounceOffset by infiniteTransition.animateFloat(
        initialValue = -6f,
        targetValue = 6f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 900, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "bounce"
    )

    val mainColor = when {
        isSilhouette -> Color(0xFF94A3B8)
        isHit -> Color(0xFFFF6B6B)
        else -> Color(monster.primaryColorHex)
    }
    val accentColor = when {
        isSilhouette -> Color(0xFF64748B)
        isHit -> Color(0xFFFEE2E2)
        else -> Color(monster.accentColorHex)
    }
    val shakeX = if (isHit) 12f else 0f

    Canvas(modifier = modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        val cx = w / 2f + shakeX
        val cy = h / 2f + bounceOffset

        // Ground shadow
        drawOval(
            color = Color.Black.copy(alpha = 0.18f),
            topLeft = Offset(w * 0.22f, h * 0.84f),
            size = Size(w * 0.56f, h * 0.10f)
        )

        when (monster.type) {
            MonsterType.SLIME, MonsterType.BOSS_KING_SLIME -> {
                // Cute blob body
                val bodyPath = Path().apply {
                    moveTo(cx - w * 0.34f, cy + h * 0.25f)
                    cubicTo(
                        cx - w * 0.38f, cy - h * 0.22f,
                        cx + w * 0.38f, cy - h * 0.22f,
                        cx + w * 0.34f, cy + h * 0.25f
                    )
                    quadraticTo(cx, cy + h * 0.34f, cx - w * 0.34f, cy + h * 0.25f)
                    close()
                }
                drawPath(bodyPath, color = mainColor)
                // Gloss highlight
                if (!isSilhouette) {
                    drawOval(
                        color = Color.White.copy(alpha = 0.35f),
                        topLeft = Offset(cx - w * 0.20f, cy - h * 0.06f),
                        size = Size(w * 0.14f, h * 0.09f)
                    )
                }
                // Crown for King Slime
                if (monster.isBoss) {
                    val crown = Path().apply {
                        moveTo(cx - w * 0.18f, cy - h * 0.16f)
                        lineTo(cx - w * 0.22f, cy - h * 0.34f)
                        lineTo(cx - w * 0.08f, cy - h * 0.24f)
                        lineTo(cx, cy - h * 0.38f)
                        lineTo(cx + w * 0.08f, cy - h * 0.24f)
                        lineTo(cx + w * 0.22f, cy - h * 0.34f)
                        lineTo(cx + w * 0.18f, cy - h * 0.16f)
                        close()
                    }
                    drawPath(crown, color = accentColor)
                }
            }

            MonsterType.MUSHROOM -> {
                // Stem
                drawRoundRect(
                    color = accentColor,
                    topLeft = Offset(cx - w * 0.18f, cy - h * 0.02f),
                    size = Size(w * 0.36f, h * 0.32f),
                    cornerRadius = CornerRadius(w * 0.10f)
                )
                // Cap
                drawArc(
                    color = mainColor,
                    startAngle = 180f,
                    sweepAngle = 180f,
                    useCenter = true,
                    topLeft = Offset(cx - w * 0.38f, cy - h * 0.34f),
                    size = Size(w * 0.76f, h * 0.68f)
                )
                if (!isSilhouette) {
                    drawCircle(Color.White.copy(alpha = 0.85f), w * 0.055f, Offset(cx - w * 0.16f, cy - h * 0.16f))
                    drawCircle(Color.White.copy(alpha = 0.85f), w * 0.045f, Offset(cx + w * 0.15f, cy - h * 0.18f))
                    drawCircle(Color.White.copy(alpha = 0.85f), w * 0.035f, Offset(cx, cy - h * 0.26f))
                }
            }

            MonsterType.BAT -> {
                // Wings
                val leftWing = Path().apply {
                    moveTo(cx - w * 0.12f, cy)
                    lineTo(cx - w * 0.44f, cy - h * 0.20f)
                    lineTo(cx - w * 0.34f, cy + h * 0.12f)
                    close()
                }
                val rightWing = Path().apply {
                    moveTo(cx + w * 0.12f, cy)
                    lineTo(cx + w * 0.44f, cy - h * 0.20f)
                    lineTo(cx + w * 0.34f, cy + h * 0.12f)
                    close()
                }
                drawPath(leftWing, accentColor)
                drawPath(rightWing, accentColor)
                // Body
                drawCircle(mainColor, w * 0.22f, Offset(cx, cy + h * 0.02f))
                // Ears
                val leftEar = Path().apply {
                    moveTo(cx - w * 0.15f, cy - h * 0.12f)
                    lineTo(cx - w * 0.22f, cy - h * 0.30f)
                    lineTo(cx - w * 0.04f, cy - h * 0.18f)
                    close()
                }
                val rightEar = Path().apply {
                    moveTo(cx + w * 0.15f, cy - h * 0.12f)
                    lineTo(cx + w * 0.22f, cy - h * 0.30f)
                    lineTo(cx + w * 0.04f, cy - h * 0.18f)
                    close()
                }
                drawPath(leftEar, mainColor)
                drawPath(rightEar, mainColor)
            }

            MonsterType.ICE_GOLEM, MonsterType.GHOST_KNIGHT -> {
                // Armored / geometric body
                drawRoundRect(
                    color = mainColor,
                    topLeft = Offset(cx - w * 0.28f, cy - h * 0.24f),
                    size = Size(w * 0.56f, h * 0.52f),
                    cornerRadius = CornerRadius(w * 0.12f)
                )
                drawRoundRect(
                    color = accentColor,
                    topLeft = Offset(cx - w * 0.34f, cy - h * 0.08f),
                    size = Size(w * 0.10f, h * 0.28f),
                    cornerRadius = CornerRadius(w * 0.04f)
                )
                drawRoundRect(
                    color = accentColor,
                    topLeft = Offset(cx + w * 0.24f, cy - h * 0.08f),
                    size = Size(w * 0.10f, h * 0.28f),
                    cornerRadius = CornerRadius(w * 0.04f)
                )
            }

            MonsterType.BABY_DRAGON, MonsterType.BOSS_COSMIC_DRAGON -> {
                // Dragon wings
                val wingL = Path().apply {
                    moveTo(cx - w * 0.15f, cy - h * 0.02f)
                    lineTo(cx - w * 0.44f, cy - h * 0.26f)
                    lineTo(cx - w * 0.30f, cy + h * 0.14f)
                    close()
                }
                val wingR = Path().apply {
                    moveTo(cx + w * 0.15f, cy - h * 0.02f)
                    lineTo(cx + w * 0.44f, cy - h * 0.26f)
                    lineTo(cx + w * 0.30f, cy + h * 0.14f)
                    close()
                }
                drawPath(wingL, accentColor)
                drawPath(wingR, accentColor)
                // Body
                drawOval(
                    color = mainColor,
                    topLeft = Offset(cx - w * 0.26f, cy - h * 0.22f),
                    size = Size(w * 0.52f, h * 0.52f)
                )
                // Horns
                drawLine(accentColor, Offset(cx - w * 0.14f, cy - h * 0.18f), Offset(cx - w * 0.22f, cy - h * 0.36f), strokeWidth = w * 0.05f, cap = StrokeCap.Round)
                drawLine(accentColor, Offset(cx + w * 0.14f, cy - h * 0.18f), Offset(cx + w * 0.22f, cy - h * 0.36f), strokeWidth = w * 0.05f, cap = StrokeCap.Round)
            }

            else -> {
                // Goblin, Star Owl, Lava Turtle, Boss Math Lord
                drawCircle(
                    color = mainColor,
                    radius = w * 0.28f,
                    center = Offset(cx, cy + h * 0.02f)
                )
                // Ears / horns
                drawCircle(accentColor, w * 0.09f, Offset(cx - w * 0.24f, cy - h * 0.14f))
                drawCircle(accentColor, w * 0.09f, Offset(cx + w * 0.24f, cy - h * 0.14f))
                if (monster.isBoss) {
                    val crown = Path().apply {
                        moveTo(cx - w * 0.16f, cy - h * 0.22f)
                        lineTo(cx - w * 0.20f, cy - h * 0.38f)
                        lineTo(cx, cy - h * 0.28f)
                        lineTo(cx + w * 0.20f, cy - h * 0.38f)
                        lineTo(cx + w * 0.16f, cy - h * 0.22f)
                        close()
                    }
                    drawPath(crown, Color(0xFFFACC15))
                }
            }
        }

        // Cute eyes & mouth (hidden if silhouette)
        if (!isSilhouette) {
            val eyeY = if (monster.type == MonsterType.MUSHROOM) cy + h * 0.09f else cy + h * 0.01f
            val eyeSpread = w * 0.11f
            drawCircle(Color.White, w * 0.065f, Offset(cx - eyeSpread, eyeY))
            drawCircle(Color.White, w * 0.065f, Offset(cx + eyeSpread, eyeY))
            drawCircle(Color(0xFF0F172A), w * 0.035f, Offset(cx - eyeSpread, eyeY))
            drawCircle(Color(0xFF0F172A), w * 0.035f, Offset(cx + eyeSpread, eyeY))

            // Smile or battle expression
            val mouthPath = Path().apply {
                val my = eyeY + h * 0.10f
                moveTo(cx - w * 0.07f, my)
                if (isHit) {
                    quadraticTo(cx, my - h * 0.05f, cx + w * 0.07f, my)
                } else {
                    quadraticTo(cx, my + h * 0.06f, cx + w * 0.07f, my)
                }
            }
            drawPath(
                path = mouthPath,
                color = Color(0xFF0F172A),
                style = Stroke(width = w * 0.025f, cap = StrokeCap.Round)
            )
        }
    }
}
