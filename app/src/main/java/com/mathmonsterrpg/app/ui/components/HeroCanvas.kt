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
import com.mathmonsterrpg.app.model.HeroCapeColor
import com.mathmonsterrpg.app.model.HeroCharacter
import com.mathmonsterrpg.app.model.HeroHat

@Composable
fun HeroAvatar(
    hero: HeroCharacter,
    modifier: Modifier = Modifier,
    size: Dp = 84.dp,
    hat: HeroHat = HeroHat.NONE,
    capeColor: HeroCapeColor = HeroCapeColor.INDIGO,
    isAttacking: Boolean = false,
    isHit: Boolean = false
) {
    val infiniteTransition = rememberInfiniteTransition(label = "hero_idle")
    val bounce by infiniteTransition.animateFloat(
        initialValue = -4f,
        targetValue = 4f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 750, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "hero_bounce"
    )

    val furColor = if (isHit) Color(0xFFFFCDD2) else Color(hero.primaryColorHex)
    val innerEarColor = Color(hero.accentColorHex)
    val cape = Color(capeColor.colorHex)
    val attackOffsetX = if (isAttacking) 18f else 0f
    val hitOffsetX = if (isHit) -10f else 0f

    Canvas(modifier = modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        val cx = w / 2f + attackOffsetX + hitOffsetX
        val cy = h * 0.58f + bounce

        // Ground shadow
        drawOval(
            color = Color.Black.copy(alpha = 0.18f),
            topLeft = Offset(w * 0.24f, h * 0.87f),
            size = Size(w * 0.52f, h * 0.09f)
        )

        // Hero cape / scarf
        drawRoundRect(
            color = cape,
            topLeft = Offset(cx - w * 0.22f, cy + h * 0.14f),
            size = Size(w * 0.44f, h * 0.20f),
            cornerRadius = CornerRadius(w * 0.12f)
        )

        when (hero) {
            HeroCharacter.CAT -> {
                // Pointed cat ears
                val leftEar = Path().apply {
                    moveTo(cx - w * 0.26f, cy - h * 0.08f)
                    lineTo(cx - w * 0.30f, cy - h * 0.36f)
                    lineTo(cx - w * 0.06f, cy - h * 0.22f)
                    close()
                }
                val rightEar = Path().apply {
                    moveTo(cx + w * 0.26f, cy - h * 0.08f)
                    lineTo(cx + w * 0.30f, cy - h * 0.36f)
                    lineTo(cx + w * 0.06f, cy - h * 0.22f)
                    close()
                }
                drawPath(leftEar, furColor)
                drawPath(rightEar, furColor)

                // Pink inner ears
                val leftInner = Path().apply {
                    moveTo(cx - w * 0.23f, cy - h * 0.12f)
                    lineTo(cx - w * 0.26f, cy - h * 0.30f)
                    lineTo(cx - w * 0.11f, cy - h * 0.21f)
                    close()
                }
                val rightInner = Path().apply {
                    moveTo(cx + w * 0.23f, cy - h * 0.12f)
                    lineTo(cx + w * 0.26f, cy - h * 0.30f)
                    lineTo(cx + w * 0.11f, cy - h * 0.21f)
                    close()
                }
                drawPath(leftInner, innerEarColor)
                drawPath(rightInner, innerEarColor)

                // Round cat head
                drawCircle(furColor, radius = w * 0.28f, center = Offset(cx, cy))

                // Forehead stripes
                val stripeColor = Color(0xFFE65100).copy(alpha = 0.55f)
                drawLine(stripeColor, Offset(cx, cy - h * 0.26f), Offset(cx, cy - h * 0.16f), strokeWidth = w * 0.03f, cap = StrokeCap.Round)
                drawLine(stripeColor, Offset(cx - w * 0.08f, cy - h * 0.24f), Offset(cx - w * 0.06f, cy - h * 0.16f), strokeWidth = w * 0.025f, cap = StrokeCap.Round)
                drawLine(stripeColor, Offset(cx + w * 0.08f, cy - h * 0.24f), Offset(cx + w * 0.06f, cy - h * 0.16f), strokeWidth = w * 0.025f, cap = StrokeCap.Round)

                // Whiskers
                val whiskerColor = Color(0xFF475569)
                drawLine(whiskerColor, Offset(cx - w * 0.20f, cy + h * 0.03f), Offset(cx - w * 0.36f, cy), strokeWidth = w * 0.02f, cap = StrokeCap.Round)
                drawLine(whiskerColor, Offset(cx - w * 0.20f, cy + h * 0.07f), Offset(cx - w * 0.36f, cy + h * 0.09f), strokeWidth = w * 0.02f, cap = StrokeCap.Round)
                drawLine(whiskerColor, Offset(cx + w * 0.20f, cy + h * 0.03f), Offset(cx + w * 0.36f, cy), strokeWidth = w * 0.02f, cap = StrokeCap.Round)
                drawLine(whiskerColor, Offset(cx + w * 0.20f, cy + h * 0.07f), Offset(cx + w * 0.36f, cy + h * 0.09f), strokeWidth = w * 0.02f, cap = StrokeCap.Round)
            }

            HeroCharacter.RABBIT -> {
                // Tall bunny ears
                drawOval(
                    color = furColor,
                    topLeft = Offset(cx - w * 0.24f, cy - h * 0.50f),
                    size = Size(w * 0.18f, h * 0.40f)
                )
                drawOval(
                    color = furColor,
                    topLeft = Offset(cx + w * 0.06f, cy - h * 0.50f),
                    size = Size(w * 0.18f, h * 0.40f)
                )
                // Pink inner ears
                drawOval(
                    color = innerEarColor,
                    topLeft = Offset(cx - w * 0.20f, cy - h * 0.44f),
                    size = Size(w * 0.10f, h * 0.28f)
                )
                drawOval(
                    color = innerEarColor,
                    topLeft = Offset(cx + w * 0.10f, cy - h * 0.44f),
                    size = Size(w * 0.10f, h * 0.28f)
                )

                // Soft bunny head
                drawCircle(furColor, radius = w * 0.28f, center = Offset(cx, cy))
                drawCircle(
                    color = Color(0xFFCBD5E1),
                    radius = w * 0.28f,
                    center = Offset(cx, cy),
                    style = Stroke(width = w * 0.02f)
                )
            }
        }

        // Cute rosy cheeks
        drawOval(
            color = Color(0xFFF48FB1).copy(alpha = 0.45f),
            topLeft = Offset(cx - w * 0.21f, cy + h * 0.03f),
            size = Size(w * 0.10f, h * 0.06f)
        )
        drawOval(
            color = Color(0xFFF48FB1).copy(alpha = 0.45f),
            topLeft = Offset(cx + w * 0.11f, cy + h * 0.03f),
            size = Size(w * 0.10f, h * 0.06f)
        )

        // Sparkling eyes
        val eyeY = cy - h * 0.02f
        val eyeSpread = w * 0.10f
        drawCircle(Color(0xFF1E293B), w * 0.045f, Offset(cx - eyeSpread, eyeY))
        drawCircle(Color(0xFF1E293B), w * 0.045f, Offset(cx + eyeSpread, eyeY))
        drawCircle(Color.White, w * 0.016f, Offset(cx - eyeSpread - w * 0.014f, eyeY - h * 0.015f))
        drawCircle(Color.White, w * 0.016f, Offset(cx + eyeSpread - w * 0.014f, eyeY - h * 0.015f))

        // Cute pink nose & "ω" mouth
        drawCircle(Color(0xFFEC4899), w * 0.024f, Offset(cx, cy + h * 0.04f))
        val mouth = Path().apply {
            val my = cy + h * 0.07f
            moveTo(cx - w * 0.06f, my)
            quadraticTo(cx - w * 0.03f, my + h * 0.04f, cx, my)
            quadraticTo(cx + w * 0.03f, my + h * 0.04f, cx + w * 0.06f, my)
        }
        drawPath(
            path = mouth,
            color = Color(0xFF1E293B),
            style = Stroke(width = w * 0.022f, cap = StrokeCap.Round)
        )

        // Hat / Accessory overlay!
        val topY = cy - h * 0.26f
        when (hat) {
            HeroHat.NONE -> Unit

            HeroHat.RIBBON -> {
                val rx = cx + w * 0.14f
                val ry = topY + h * 0.03f
                val leftBow = Path().apply {
                    moveTo(rx, ry)
                    lineTo(rx - w * 0.11f, ry - h * 0.07f)
                    lineTo(rx - w * 0.11f, ry + h * 0.07f)
                    close()
                }
                val rightBow = Path().apply {
                    moveTo(rx, ry)
                    lineTo(rx + w * 0.11f, ry - h * 0.07f)
                    lineTo(rx + w * 0.11f, ry + h * 0.07f)
                    close()
                }
                drawPath(leftBow, Color(0xFFEC4899))
                drawPath(rightBow, Color(0xFFEC4899))
                drawCircle(Color(0xFFF9A8D4), w * 0.035f, Offset(rx, ry))
            }

            HeroHat.FLOWER -> {
                val fx = cx - w * 0.14f
                val fy = topY + h * 0.04f
                val petalOffsets = listOf(
                    Offset(0f, -w * 0.06f),
                    Offset(w * 0.06f, -w * 0.01f),
                    Offset(w * 0.04f, w * 0.05f),
                    Offset(-w * 0.04f, w * 0.05f),
                    Offset(-w * 0.06f, -w * 0.01f)
                )
                petalOffsets.forEach { delta ->
                    drawCircle(Color(0xFFF472B6), w * 0.042f, Offset(fx + delta.x, fy + delta.y))
                }
                drawCircle(Color(0xFFFACC15), w * 0.035f, Offset(fx, fy))
            }

            HeroHat.STAR_BAND -> {
                drawArc(
                    color = Color(0xFF6366F1),
                    startAngle = 200f,
                    sweepAngle = 140f,
                    useCenter = false,
                    topLeft = Offset(cx - w * 0.26f, topY - h * 0.02f),
                    size = Size(w * 0.52f, h * 0.24f),
                    style = Stroke(width = w * 0.035f, cap = StrokeCap.Round)
                )
                // Star jewel in center
                drawCircle(Color(0xFFFACC15), w * 0.07f, Offset(cx, topY - h * 0.03f))
                drawCircle(Color.White.copy(alpha = 0.7f), w * 0.025f, Offset(cx - w * 0.02f, topY - h * 0.05f))
            }

            HeroHat.WIZARD_HAT -> {
                // Brim
                drawOval(
                    color = Color(0xFF4338CA),
                    topLeft = Offset(cx - w * 0.24f, topY - h * 0.05f),
                    size = Size(w * 0.48f, h * 0.10f)
                )
                // Pointed cone
                val cone = Path().apply {
                    moveTo(cx - w * 0.16f, topY)
                    lineTo(cx + w * 0.04f, topY - h * 0.28f)
                    lineTo(cx + w * 0.16f, topY)
                    close()
                }
                drawPath(cone, Color(0xFF4F46E5))
                drawCircle(Color(0xFFFACC15), w * 0.035f, Offset(cx, topY - h * 0.10f))
            }

            HeroHat.CROWN -> {
                val crown = Path().apply {
                    moveTo(cx - w * 0.16f, topY + h * 0.01f)
                    lineTo(cx - w * 0.19f, topY - h * 0.15f)
                    lineTo(cx - w * 0.07f, topY - h * 0.06f)
                    lineTo(cx, topY - h * 0.19f)
                    lineTo(cx + w * 0.07f, topY - h * 0.06f)
                    lineTo(cx + w * 0.19f, topY - h * 0.15f)
                    lineTo(cx + w * 0.16f, topY + h * 0.01f)
                    close()
                }
                drawPath(crown, Color(0xFFFACC15))
                drawCircle(Color(0xFFEF4444), w * 0.026f, Offset(cx, topY - h * 0.05f))
                drawCircle(Color(0xFF38BDF8), w * 0.022f, Offset(cx - w * 0.09f, topY - h * 0.04f))
                drawCircle(Color(0xFF38BDF8), w * 0.022f, Offset(cx + w * 0.09f, topY - h * 0.04f))
            }
        }
    }
}
