package com.mathmonsterrpg.app.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.withTransform
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.mathmonsterrpg.app.model.HeroCapeColor
import com.mathmonsterrpg.app.model.HeroCharacter
import com.mathmonsterrpg.app.model.HeroFaceAccessory
import com.mathmonsterrpg.app.model.HeroHat
import com.mathmonsterrpg.app.model.HeroSpecies
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun HeroAvatar(
    hero: HeroCharacter,
    modifier: Modifier = Modifier,
    size: Dp = 84.dp,
    hat: HeroHat = HeroHat.NONE,
    faceAccessory: HeroFaceAccessory = HeroFaceAccessory.NONE,
    capeColor: HeroCapeColor = HeroCapeColor.INDIGO,
    equippedWeaponId: String = "wood_sword",
    equipEffectTrigger: Int = 0,
    surpriseTrigger: Int = 0,
    isAttacking: Boolean = false,
    isHit: Boolean = false,
    animate: Boolean = true
) {
    val bounce = if (animate) {
        val infiniteTransition = rememberInfiniteTransition(label = "hero_idle")
        val animated by infiniteTransition.animateFloat(
            initialValue = -4f,
            targetValue = 4f,
            animationSpec = infiniteRepeatable(
                animation = tween(durationMillis = 750, easing = FastOutSlowInEasing),
                repeatMode = RepeatMode.Reverse
            ),
            label = "hero_bounce"
        )
        animated
    } else {
        0f
    }

    // Pop + happy jump + wiggle dance + sparkle burst whenever a new item is equipped
    val equipScale = remember { Animatable(1f) }
    val equipJumpY = remember { Animatable(0f) }
    val equipRotation = remember { Animatable(0f) }
    val sparkleProgress = remember { Animatable(0f) }
    var isSurprised by remember { mutableStateOf(false) }

    LaunchedEffect(equipEffectTrigger) {
        if (equipEffectTrigger > 0) {
            sparkleProgress.snapTo(0.01f)
            equipScale.animateTo(1.18f, animationSpec = tween(110))
            equipJumpY.animateTo(-22f, animationSpec = tween(120))
            equipRotation.animateTo(-12f, animationSpec = tween(70))
            equipRotation.animateTo(12f, animationSpec = tween(90))
            equipJumpY.animateTo(4f, animationSpec = tween(100))
            equipScale.animateTo(0.95f, animationSpec = tween(80))
            equipRotation.animateTo(-6f, animationSpec = tween(65))
            equipJumpY.animateTo(-8f, animationSpec = tween(80))
            equipRotation.animateTo(0f, animationSpec = tween(70))
            equipJumpY.animateTo(0f, animationSpec = tween(80))
            equipScale.animateTo(1.0f, animationSpec = tween(80))
            sparkleProgress.animateTo(1f, animationSpec = tween(260))
            sparkleProgress.snapTo(0f)
        }
    }

    // Startled / surprised jump + shiver gesture when user taps the character!
    LaunchedEffect(surpriseTrigger) {
        if (surpriseTrigger > 0) {
            isSurprised = true
            equipScale.animateTo(1.20f, animationSpec = tween(80))
            equipJumpY.animateTo(-28f, animationSpec = tween(100))
            equipRotation.animateTo(-15f, animationSpec = tween(55))
            equipRotation.animateTo(15f, animationSpec = tween(55))
            equipRotation.animateTo(-10f, animationSpec = tween(55))
            equipRotation.animateTo(10f, animationSpec = tween(55))
            equipJumpY.animateTo(2f, animationSpec = tween(90))
            equipRotation.animateTo(0f, animationSpec = tween(60))
            equipScale.animateTo(1.0f, animationSpec = tween(80))
            equipJumpY.animateTo(0f, animationSpec = tween(60))
            kotlinx.coroutines.delay(550L)
            isSurprised = false
        }
    }

    val furColor = if (isHit) Color(0xFFFFCDD2) else Color(hero.primaryColorHex)
    val accentColor = Color(hero.accentColorHex)
    val secondaryColor = Color(hero.secondaryColorHex)
    val cape = Color(capeColor.colorHex)
    val attackOffsetX = if (isAttacking) 18f else 0f
    val hitOffsetX = if (isHit) -10f else 0f

    Canvas(modifier = modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        val cx = w / 2f + attackOffsetX + hitOffsetX
        val cy = h * 0.58f + bounce + equipJumpY.value

        withTransform({
            rotate(degrees = equipRotation.value, pivot = Offset(w / 2f, h / 2f))
            scale(scaleX = equipScale.value, scaleY = equipScale.value, pivot = Offset(w / 2f, h / 2f))
        }) {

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

        when (hero.species) {
            HeroSpecies.CAT -> {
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
                drawPath(leftEar, if (hero == HeroCharacter.CAT_CALICO) secondaryColor else furColor)
                drawPath(rightEar, if (hero == HeroCharacter.CAT_CALICO) Color(0xFF334155) else furColor)

                // Inner ears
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
                drawPath(leftInner, accentColor)
                drawPath(rightInner, accentColor)

                // Round cat head
                drawCircle(furColor, radius = w * 0.28f, center = Offset(cx, cy))
                if (hero == HeroCharacter.CAT_CALICO) {
                    drawCircle(
                        color = Color(0xFFCBD5E1),
                        radius = w * 0.28f,
                        center = Offset(cx, cy),
                        style = Stroke(width = w * 0.018f)
                    )
                    // Calico patches
                    drawCircle(secondaryColor, w * 0.09f, Offset(cx - w * 0.15f, cy - h * 0.14f))
                    drawCircle(Color(0xFF334155), w * 0.08f, Offset(cx + w * 0.16f, cy - h * 0.12f))
                } else if (hero == HeroCharacter.CAT_TUXEDO) {
                    // White muzzle/chin patch
                    drawOval(
                        color = Color.White,
                        topLeft = Offset(cx - w * 0.16f, cy + h * 0.01f),
                        size = Size(w * 0.32f, h * 0.22f)
                    )
                } else {
                    // Forehead stripes (Cheese Tabby & Russian Blue)
                    val stripeColor = secondaryColor.copy(alpha = 0.55f)
                    drawLine(stripeColor, Offset(cx, cy - h * 0.26f), Offset(cx, cy - h * 0.16f), strokeWidth = w * 0.03f, cap = StrokeCap.Round)
                    drawLine(stripeColor, Offset(cx - w * 0.08f, cy - h * 0.24f), Offset(cx - w * 0.06f, cy - h * 0.16f), strokeWidth = w * 0.025f, cap = StrokeCap.Round)
                    drawLine(stripeColor, Offset(cx + w * 0.08f, cy - h * 0.24f), Offset(cx + w * 0.06f, cy - h * 0.16f), strokeWidth = w * 0.025f, cap = StrokeCap.Round)
                }

                // Whiskers
                val whiskerColor = if (hero == HeroCharacter.CAT_TUXEDO) Color(0xFFCBD5E1) else Color(0xFF475569)
                drawLine(whiskerColor, Offset(cx - w * 0.20f, cy + h * 0.03f), Offset(cx - w * 0.36f, cy), strokeWidth = w * 0.02f, cap = StrokeCap.Round)
                drawLine(whiskerColor, Offset(cx - w * 0.20f, cy + h * 0.07f), Offset(cx - w * 0.36f, cy + h * 0.09f), strokeWidth = w * 0.02f, cap = StrokeCap.Round)
                drawLine(whiskerColor, Offset(cx + w * 0.20f, cy + h * 0.03f), Offset(cx + w * 0.36f, cy), strokeWidth = w * 0.02f, cap = StrokeCap.Round)
                drawLine(whiskerColor, Offset(cx + w * 0.20f, cy + h * 0.07f), Offset(cx + w * 0.36f, cy + h * 0.09f), strokeWidth = w * 0.02f, cap = StrokeCap.Round)
            }

            HeroSpecies.DOG -> {
                when (hero) {
                    HeroCharacter.DOG_POODLE -> {
                        // Fluffy curly poodle ears
                        drawCircle(accentColor, w * 0.12f, Offset(cx - w * 0.28f, cy - h * 0.04f))
                        drawCircle(accentColor, w * 0.11f, Offset(cx - w * 0.30f, cy + h * 0.08f))
                        drawCircle(accentColor, w * 0.12f, Offset(cx + w * 0.28f, cy - h * 0.04f))
                        drawCircle(accentColor, w * 0.11f, Offset(cx + w * 0.30f, cy + h * 0.08f))
                        // Fluffy top hair puffs
                        drawCircle(furColor, w * 0.11f, Offset(cx - w * 0.11f, cy - h * 0.22f))
                        drawCircle(furColor, w * 0.12f, Offset(cx, cy - h * 0.25f))
                        drawCircle(furColor, w * 0.11f, Offset(cx + w * 0.11f, cy - h * 0.22f))
                        drawCircle(furColor, w * 0.27f, Offset(cx, cy))
                    }

                    HeroCharacter.DOG_BICHON -> {
                        // Big fluffy cotton-candy cloud head
                        val cloudOffsets = listOf(
                            Offset(-w * 0.20f, -h * 0.12f),
                            Offset(w * 0.20f, -h * 0.12f),
                            Offset(-w * 0.24f, h * 0.04f),
                            Offset(w * 0.24f, h * 0.04f),
                            Offset(-w * 0.12f, -h * 0.22f),
                            Offset(w * 0.12f, -h * 0.22f),
                            Offset(0f, -h * 0.25f)
                        )
                        cloudOffsets.forEach { d ->
                            drawCircle(secondaryColor, w * 0.135f, Offset(cx + d.x, cy + d.y))
                        }
                        cloudOffsets.forEach { d ->
                            drawCircle(furColor, w * 0.125f, Offset(cx + d.x, cy + d.y))
                        }
                        drawCircle(furColor, w * 0.28f, Offset(cx, cy))
                    }

                    HeroCharacter.DOG_POMERANIAN -> {
                        // Fluffy mane ruff + tiny perky ears
                        drawCircle(accentColor, w * 0.33f, Offset(cx, cy + h * 0.03f))
                        val earL = Path().apply {
                            moveTo(cx - w * 0.20f, cy - h * 0.14f)
                            lineTo(cx - w * 0.22f, cy - h * 0.34f)
                            lineTo(cx - w * 0.07f, cy - h * 0.22f)
                            close()
                        }
                        val earR = Path().apply {
                            moveTo(cx + w * 0.20f, cy - h * 0.14f)
                            lineTo(cx + w * 0.22f, cy - h * 0.34f)
                            lineTo(cx + w * 0.07f, cy - h * 0.22f)
                            close()
                        }
                        drawPath(earL, furColor)
                        drawPath(earR, furColor)
                        drawCircle(furColor, w * 0.27f, Offset(cx, cy))
                        drawOval(
                            color = accentColor,
                            topLeft = Offset(cx - w * 0.14f, cy + h * 0.02f),
                            size = Size(w * 0.28f, h * 0.18f)
                        )
                    }

                    HeroCharacter.DOG_GOLDEN -> {
                        // Soft drooping golden ears
                        drawOval(
                            color = accentColor,
                            topLeft = Offset(cx - w * 0.36f, cy - h * 0.12f),
                            size = Size(w * 0.16f, h * 0.32f)
                        )
                        drawOval(
                            color = accentColor,
                            topLeft = Offset(cx + w * 0.20f, cy - h * 0.12f),
                            size = Size(w * 0.16f, h * 0.32f)
                        )
                        drawCircle(furColor, w * 0.28f, Offset(cx, cy))
                        drawOval(
                            color = secondaryColor,
                            topLeft = Offset(cx - w * 0.16f, cy + h * 0.02f),
                            size = Size(w * 0.32f, h * 0.20f)
                        )
                    }

                    HeroCharacter.DOG_HUSKY -> {
                        // Pointed husky ears + white face mask
                        val earL = Path().apply {
                            moveTo(cx - w * 0.25f, cy - h * 0.10f)
                            lineTo(cx - w * 0.29f, cy - h * 0.38f)
                            lineTo(cx - w * 0.07f, cy - h * 0.22f)
                            close()
                        }
                        val earR = Path().apply {
                            moveTo(cx + w * 0.25f, cy - h * 0.10f)
                            lineTo(cx + w * 0.29f, cy - h * 0.38f)
                            lineTo(cx + w * 0.07f, cy - h * 0.22f)
                            close()
                        }
                        drawPath(earL, furColor)
                        drawPath(earR, furColor)
                        drawCircle(furColor, w * 0.28f, Offset(cx, cy))
                        // Husky white mask around eyes & muzzle
                        drawCircle(accentColor, w * 0.13f, Offset(cx - w * 0.10f, cy - h * 0.01f))
                        drawCircle(accentColor, w * 0.13f, Offset(cx + w * 0.10f, cy - h * 0.01f))
                        drawOval(
                            color = accentColor,
                            topLeft = Offset(cx - w * 0.21f, cy + h * 0.02f),
                            size = Size(w * 0.42f, h * 0.23f)
                        )
                    }

                    HeroCharacter.DOG_BEAGLE -> {
                        // Long brown drooping beagle ears + tricolor patches
                        drawOval(
                            color = accentColor,
                            topLeft = Offset(cx - w * 0.38f, cy - h * 0.10f),
                            size = Size(w * 0.18f, h * 0.36f)
                        )
                        drawOval(
                            color = accentColor,
                            topLeft = Offset(cx + w * 0.20f, cy - h * 0.10f),
                            size = Size(w * 0.18f, h * 0.36f)
                        )
                        drawCircle(furColor, w * 0.28f, Offset(cx, cy))
                        drawCircle(
                            color = Color(0xFFCBD5E1),
                            radius = w * 0.28f,
                            center = Offset(cx, cy),
                            style = Stroke(width = w * 0.018f)
                        )
                        // Brown forehead patches
                        drawCircle(accentColor, w * 0.10f, Offset(cx - w * 0.14f, cy - h * 0.13f))
                        drawCircle(accentColor, w * 0.10f, Offset(cx + w * 0.14f, cy - h * 0.13f))
                    }

                    HeroCharacter.DOG_DALMATIAN -> {
                        // Floppy spotted ears + black dalmatian spots
                        drawOval(
                            color = Color(0xFFF1F5F9),
                            topLeft = Offset(cx - w * 0.36f, cy - h * 0.12f),
                            size = Size(w * 0.16f, h * 0.30f)
                        )
                        drawOval(
                            color = accentColor,
                            topLeft = Offset(cx + w * 0.20f, cy - h * 0.12f),
                            size = Size(w * 0.16f, h * 0.30f)
                        )
                        drawCircle(furColor, w * 0.28f, Offset(cx, cy))
                        drawCircle(
                            color = secondaryColor,
                            radius = w * 0.28f,
                            center = Offset(cx, cy),
                            style = Stroke(width = w * 0.02f)
                        )
                        // Cute black spots
                        drawCircle(accentColor, w * 0.055f, Offset(cx - w * 0.15f, cy - h * 0.15f))
                        drawCircle(accentColor, w * 0.04f, Offset(cx + w * 0.16f, cy - h * 0.14f))
                        drawCircle(accentColor, w * 0.035f, Offset(cx - w * 0.28f, cy + h * 0.04f))
                        drawCircle(accentColor, w * 0.03f, Offset(cx + w * 0.18f, cy + h * 0.10f))
                    }

                    HeroCharacter.DOG_DACHSHUND -> {
                        // Very long dark-brown ears + tan eyebrows & snout
                        drawOval(
                            color = accentColor,
                            topLeft = Offset(cx - w * 0.38f, cy - h * 0.08f),
                            size = Size(w * 0.17f, h * 0.38f)
                        )
                        drawOval(
                            color = accentColor,
                            topLeft = Offset(cx + w * 0.21f, cy - h * 0.08f),
                            size = Size(w * 0.17f, h * 0.38f)
                        )
                        drawCircle(furColor, w * 0.27f, Offset(cx, cy))
                        // Tan eyebrows & muzzle
                        drawCircle(secondaryColor, w * 0.032f, Offset(cx - w * 0.10f, cy - h * 0.11f))
                        drawCircle(secondaryColor, w * 0.032f, Offset(cx + w * 0.10f, cy - h * 0.11f))
                        drawOval(
                            color = secondaryColor,
                            topLeft = Offset(cx - w * 0.15f, cy + h * 0.02f),
                            size = Size(w * 0.30f, h * 0.19f)
                        )
                    }

                    HeroCharacter.DOG_SAMOYED -> {
                        // Fluffy white cloud fur + perky white ears
                        drawCircle(accentColor, w * 0.32f, Offset(cx, cy + h * 0.01f))
                        val earL = Path().apply {
                            moveTo(cx - w * 0.24f, cy - h * 0.12f)
                            lineTo(cx - w * 0.27f, cy - h * 0.35f)
                            lineTo(cx - w * 0.07f, cy - h * 0.22f)
                            close()
                        }
                        val earR = Path().apply {
                            moveTo(cx + w * 0.24f, cy - h * 0.12f)
                            lineTo(cx + w * 0.27f, cy - h * 0.35f)
                            lineTo(cx + w * 0.07f, cy - h * 0.22f)
                            close()
                        }
                        drawPath(earL, furColor)
                        drawPath(earR, furColor)
                        drawCircle(furColor, w * 0.29f, Offset(cx, cy))
                    }

                    HeroCharacter.DOG_MALTESE -> {
                        // Cute floppy white ears
                        drawOval(
                            color = Color(0xFFF1F5F9),
                            topLeft = Offset(cx - w * 0.36f, cy - h * 0.12f),
                            size = Size(w * 0.16f, h * 0.30f)
                        )
                        drawOval(
                            color = Color(0xFFF1F5F9),
                            topLeft = Offset(cx + w * 0.20f, cy - h * 0.12f),
                            size = Size(w * 0.16f, h * 0.30f)
                        )
                        drawCircle(furColor, w * 0.28f, Offset(cx, cy))
                        drawCircle(
                            color = Color(0xFFCBD5E1),
                            radius = w * 0.28f,
                            center = Offset(cx, cy),
                            style = Stroke(width = w * 0.02f)
                        )
                    }

                    HeroCharacter.DOG_CORGI -> {
                        // Big perky corgi ears
                        val earL = Path().apply {
                            moveTo(cx - w * 0.25f, cy - h * 0.08f)
                            lineTo(cx - w * 0.36f, cy - h * 0.40f)
                            lineTo(cx - w * 0.06f, cy - h * 0.22f)
                            close()
                        }
                        val earR = Path().apply {
                            moveTo(cx + w * 0.25f, cy - h * 0.08f)
                            lineTo(cx + w * 0.36f, cy - h * 0.40f)
                            lineTo(cx + w * 0.06f, cy - h * 0.22f)
                            close()
                        }
                        drawPath(earL, furColor)
                        drawPath(earR, furColor)
                        drawCircle(furColor, w * 0.28f, Offset(cx, cy))
                        drawOval(
                            color = Color.White,
                            topLeft = Offset(cx - w * 0.18f, cy + h * 0.01f),
                            size = Size(w * 0.36f, h * 0.23f)
                        )
                        drawRoundRect(
                            color = Color.White,
                            topLeft = Offset(cx - w * 0.04f, cy - h * 0.26f),
                            size = Size(w * 0.08f, h * 0.24f),
                            cornerRadius = CornerRadius(w * 0.04f)
                        )
                    }

                    else -> {
                        // DOG_SHIBA: triangular ears + cream cheeks + cute dot eyebrows
                        val earL = Path().apply {
                            moveTo(cx - w * 0.25f, cy - h * 0.10f)
                            lineTo(cx - w * 0.28f, cy - h * 0.35f)
                            lineTo(cx - w * 0.07f, cy - h * 0.22f)
                            close()
                        }
                        val earR = Path().apply {
                            moveTo(cx + w * 0.25f, cy - h * 0.10f)
                            lineTo(cx + w * 0.28f, cy - h * 0.35f)
                            lineTo(cx + w * 0.07f, cy - h * 0.22f)
                            close()
                        }
                        drawPath(earL, furColor)
                        drawPath(earR, furColor)
                        drawCircle(furColor, w * 0.28f, Offset(cx, cy))
                        drawOval(
                            color = accentColor,
                            topLeft = Offset(cx - w * 0.22f, cy + h * 0.01f),
                            size = Size(w * 0.44f, h * 0.24f)
                        )
                        drawCircle(accentColor, w * 0.032f, Offset(cx - w * 0.10f, cy - h * 0.11f))
                        drawCircle(accentColor, w * 0.032f, Offset(cx + w * 0.10f, cy - h * 0.11f))
                    }
                }
            }

            HeroSpecies.RABBIT -> {
                if (hero == HeroCharacter.RABBIT_LOP) {
                    // Cute droopy lop ears hanging on both sides
                    drawOval(
                        color = secondaryColor,
                        topLeft = Offset(cx - w * 0.40f, cy - h * 0.08f),
                        size = Size(w * 0.18f, h * 0.34f)
                    )
                    drawOval(
                        color = secondaryColor,
                        topLeft = Offset(cx + w * 0.22f, cy - h * 0.08f),
                        size = Size(w * 0.18f, h * 0.34f)
                    )
                } else {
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
                    // Inner ears
                    drawOval(
                        color = accentColor,
                        topLeft = Offset(cx - w * 0.20f, cy - h * 0.44f),
                        size = Size(w * 0.10f, h * 0.28f)
                    )
                    drawOval(
                        color = accentColor,
                        topLeft = Offset(cx + w * 0.10f, cy - h * 0.44f),
                        size = Size(w * 0.10f, h * 0.28f)
                    )
                }

                // Soft bunny head
                drawCircle(furColor, radius = w * 0.28f, center = Offset(cx, cy))
                if (hero == HeroCharacter.RABBIT_WHITE) {
                    drawCircle(
                        color = Color(0xFFCBD5E1),
                        radius = w * 0.28f,
                        center = Offset(cx, cy),
                        style = Stroke(width = w * 0.02f)
                    )
                }
            }

            HeroSpecies.SPECIAL -> {
                when (hero) {
                    HeroCharacter.SPEC_PANDA -> {
                        drawCircle(accentColor, w * 0.11f, Offset(cx - w * 0.22f, cy - h * 0.22f))
                        drawCircle(accentColor, w * 0.11f, Offset(cx + w * 0.22f, cy - h * 0.22f))
                        drawCircle(furColor, w * 0.28f, Offset(cx, cy))
                        drawCircle(Color(0xFFCBD5E1), w * 0.28f, Offset(cx, cy), style = Stroke(width = w * 0.02f))
                        drawOval(accentColor, Offset(cx - w * 0.19f, cy - h * 0.10f), Size(w * 0.15f, h * 0.16f))
                        drawOval(accentColor, Offset(cx + w * 0.04f, cy - h * 0.10f), Size(w * 0.15f, h * 0.16f))
                    }
                    HeroCharacter.SPEC_FOX -> {
                        val leftEar = Path().apply {
                            moveTo(cx - w * 0.22f, cy - h * 0.08f)
                            lineTo(cx - w * 0.42f, cy - h * 0.42f)
                            lineTo(cx - w * 0.04f, cy - h * 0.22f)
                            close()
                        }
                        val rightEar = Path().apply {
                            moveTo(cx + w * 0.22f, cy - h * 0.08f)
                            lineTo(cx + w * 0.42f, cy - h * 0.42f)
                            lineTo(cx + w * 0.04f, cy - h * 0.22f)
                            close()
                        }
                        drawPath(leftEar, furColor)
                        drawPath(rightEar, furColor)
                        drawCircle(furColor, w * 0.27f, Offset(cx, cy))
                        drawOval(accentColor, Offset(cx - w * 0.20f, cy + h * 0.01f), Size(w * 0.40f, h * 0.22f))
                    }
                    HeroCharacter.SPEC_HAMSTER, HeroCharacter.SPEC_SQUIRREL -> {
                        drawCircle(furColor, w * 0.09f, Offset(cx - w * 0.22f, cy - h * 0.20f))
                        drawCircle(furColor, w * 0.09f, Offset(cx + w * 0.22f, cy - h * 0.20f))
                        drawCircle(secondaryColor, w * 0.05f, Offset(cx - w * 0.22f, cy - h * 0.20f))
                        drawCircle(secondaryColor, w * 0.05f, Offset(cx + w * 0.22f, cy - h * 0.20f))
                        drawOval(furColor, Offset(cx - w * 0.31f, cy - h * 0.24f), Size(w * 0.62f, h * 0.50f))
                        drawOval(accentColor, Offset(cx - w * 0.24f, cy + h * 0.01f), Size(w * 0.48f, h * 0.23f))
                    }
                    HeroCharacter.SPEC_PENGUIN -> {
                        // Cute penguin head + white face heart + orange beak
                        drawCircle(furColor, w * 0.28f, Offset(cx, cy))
                        drawOval(accentColor, Offset(cx - w * 0.20f, cy - h * 0.10f), Size(w * 0.40f, h * 0.34f))
                        val beak = Path().apply {
                            moveTo(cx - w * 0.06f, cy + h * 0.02f)
                            lineTo(cx + w * 0.06f, cy + h * 0.02f)
                            lineTo(cx, cy + h * 0.11f)
                            close()
                        }
                        drawPath(beak, secondaryColor)
                    }
                    HeroCharacter.SPEC_KOALA -> {
                        // Giant fluffy koala ears + oval dark nose
                        drawCircle(furColor, w * 0.14f, Offset(cx - w * 0.26f, cy - h * 0.12f))
                        drawCircle(furColor, w * 0.14f, Offset(cx + w * 0.26f, cy - h * 0.12f))
                        drawCircle(accentColor, w * 0.08f, Offset(cx - w * 0.26f, cy - h * 0.12f))
                        drawCircle(accentColor, w * 0.08f, Offset(cx + w * 0.26f, cy - h * 0.12f))
                        drawCircle(furColor, w * 0.27f, Offset(cx, cy))
                        drawOval(secondaryColor, Offset(cx - w * 0.055f, cy - h * 0.01f), Size(w * 0.11f, h * 0.13f))
                    }
                    HeroCharacter.SPEC_LION -> {
                        // Fluffy flower-like lion mane + round face
                        for (i in 0 until 10) {
                            val rad = (i * 36.0) * Math.PI / 180.0
                            val mx = cx + (cos(rad) * w * 0.27f).toFloat()
                            val my = cy + (sin(rad) * h * 0.27f).toFloat()
                            drawCircle(accentColor, w * 0.11f, Offset(mx, my))
                        }
                        drawCircle(furColor, w * 0.25f, Offset(cx, cy))
                    }
                    HeroCharacter.SPEC_TIGER -> {
                        // Round tiger ears + forehead stripes
                        drawCircle(furColor, w * 0.10f, Offset(cx - w * 0.22f, cy - h * 0.22f))
                        drawCircle(furColor, w * 0.10f, Offset(cx + w * 0.22f, cy - h * 0.22f))
                        drawCircle(furColor, w * 0.28f, Offset(cx, cy))
                        drawOval(secondaryColor, Offset(cx - w * 0.16f, cy + h * 0.02f), Size(w * 0.32f, h * 0.20f))
                        drawLine(accentColor, Offset(cx, cy - h * 0.25f), Offset(cx, cy - h * 0.14f), strokeWidth = w * 0.032f, cap = StrokeCap.Round)
                        drawLine(accentColor, Offset(cx - w * 0.10f, cy - h * 0.23f), Offset(cx - w * 0.08f, cy - h * 0.15f), strokeWidth = w * 0.026f, cap = StrokeCap.Round)
                        drawLine(accentColor, Offset(cx + w * 0.10f, cy - h * 0.23f), Offset(cx + w * 0.08f, cy - h * 0.15f), strokeWidth = w * 0.026f, cap = StrokeCap.Round)
                    }
                    HeroCharacter.SPEC_RED_PANDA -> {
                        // Red panda white-rimmed ears + white cheek/eyebrow markings
                        drawCircle(furColor, w * 0.11f, Offset(cx - w * 0.22f, cy - h * 0.22f))
                        drawCircle(furColor, w * 0.11f, Offset(cx + w * 0.22f, cy - h * 0.22f))
                        drawCircle(accentColor, w * 0.06f, Offset(cx - w * 0.22f, cy - h * 0.22f))
                        drawCircle(accentColor, w * 0.06f, Offset(cx + w * 0.22f, cy - h * 0.22f))
                        drawCircle(furColor, w * 0.28f, Offset(cx, cy))
                        drawOval(accentColor, Offset(cx - w * 0.20f, cy + h * 0.01f), Size(w * 0.40f, h * 0.22f))
                        drawCircle(accentColor, w * 0.04f, Offset(cx - w * 0.10f, cy - h * 0.11f))
                        drawCircle(accentColor, w * 0.04f, Offset(cx + w * 0.10f, cy - h * 0.11f))
                    }
                    HeroCharacter.SPEC_HEDGEHOG -> {
                        // Spiky crown back + soft cream face
                        for (i in 0 until 9) {
                            val rad = (-165.0 + i * 20.0) * Math.PI / 180.0
                            val sx = cx + (cos(rad) * w * 0.34f).toFloat()
                            val sy = cy + (sin(rad) * h * 0.34f).toFloat()
                            drawCircle(furColor, w * 0.11f, Offset(sx, sy))
                        }
                        drawCircle(accentColor, w * 0.26f, Offset(cx, cy + h * 0.02f))
                    }
                    HeroCharacter.SPEC_DEER -> {
                        // Cute little antlers + spotted fawn head
                        drawLine(secondaryColor, Offset(cx - w * 0.12f, cy - h * 0.22f), Offset(cx - w * 0.20f, cy - h * 0.40f), strokeWidth = w * 0.032f, cap = StrokeCap.Round)
                        drawLine(secondaryColor, Offset(cx + w * 0.12f, cy - h * 0.22f), Offset(cx + w * 0.20f, cy - h * 0.40f), strokeWidth = w * 0.032f, cap = StrokeCap.Round)
                        drawCircle(furColor, w * 0.27f, Offset(cx, cy))
                        drawOval(accentColor, Offset(cx - w * 0.14f, cy + h * 0.02f), Size(w * 0.28f, h * 0.18f))
                        drawCircle(Color.White, w * 0.025f, Offset(cx - w * 0.14f, cy - h * 0.14f))
                        drawCircle(Color.White, w * 0.025f, Offset(cx + w * 0.14f, cy - h * 0.14f))
                    }
                    HeroCharacter.SPEC_CAPYBARA -> {
                        // Relaxed square-round capybara + cute orange tangerine on head!
                        drawCircle(furColor, w * 0.08f, Offset(cx - w * 0.22f, cy - h * 0.20f))
                        drawCircle(furColor, w * 0.08f, Offset(cx + w * 0.22f, cy - h * 0.20f))
                        drawRoundRect(furColor, Offset(cx - w * 0.30f, cy - h * 0.24f), Size(w * 0.60f, h * 0.48f), CornerRadius(w * 0.22f))
                        // Tangerine + leaf on head
                        drawCircle(accentColor, w * 0.085f, Offset(cx, cy - h * 0.30f))
                        drawOval(secondaryColor, Offset(cx, cy - h * 0.40f), Size(w * 0.08f, h * 0.045f))
                    }
                    else -> {
                        // SPEC_BEAR & SPEC_OTTER: cozy round ears + cream snout
                        drawCircle(furColor, w * 0.11f, Offset(cx - w * 0.22f, cy - h * 0.22f))
                        drawCircle(furColor, w * 0.11f, Offset(cx + w * 0.22f, cy - h * 0.22f))
                        drawCircle(accentColor, w * 0.06f, Offset(cx - w * 0.22f, cy - h * 0.22f))
                        drawCircle(accentColor, w * 0.06f, Offset(cx + w * 0.22f, cy - h * 0.22f))
                        drawCircle(furColor, w * 0.28f, Offset(cx, cy))
                        drawOval(accentColor, Offset(cx - w * 0.14f, cy + h * 0.01f), Size(w * 0.28f, h * 0.18f))
                    }
                }
            }

            HeroSpecies.MYTHICAL -> {
                // Radiant mythical aura behind all fused legendary creatures!
                drawCircle(accentColor.copy(alpha = 0.26f), w * 0.38f, Offset(cx, cy))
                when (hero) {
                    HeroCharacter.MYTH_UNICORN -> {
                        // Golden spiraling horn + pink mane + pure white head
                        val horn = Path().apply {
                            moveTo(cx - w * 0.06f, cy - h * 0.22f)
                            lineTo(cx, cy - h * 0.48f)
                            lineTo(cx + w * 0.06f, cy - h * 0.22f)
                            close()
                        }
                        drawPath(horn, secondaryColor)
                        drawCircle(accentColor, w * 0.10f, Offset(cx - w * 0.14f, cy - h * 0.22f))
                        drawCircle(Color(0xFF38BDF8), w * 0.09f, Offset(cx + w * 0.14f, cy - h * 0.20f))
                        drawCircle(furColor, w * 0.28f, Offset(cx, cy))
                        drawCircle(Color(0xFFCBD5E1), w * 0.28f, Offset(cx, cy), style = Stroke(width = w * 0.02f))
                    }
                    HeroCharacter.MYTH_PEGASUS -> {
                        // Pure sky-white angel wings + star crest
                        drawOval(secondaryColor, Offset(cx - w * 0.46f, cy - h * 0.18f), Size(w * 0.32f, h * 0.24f))
                        drawOval(secondaryColor, Offset(cx + w * 0.14f, cy - h * 0.18f), Size(w * 0.32f, h * 0.24f))
                        drawCircle(furColor, w * 0.28f, Offset(cx, cy))
                        drawCircle(accentColor, w * 0.06f, Offset(cx, cy - h * 0.24f))
                    }
                    HeroCharacter.MYTH_PHOENIX -> {
                        // Blazing golden-red wings + flame crest
                        drawOval(accentColor, Offset(cx - w * 0.46f, cy - h * 0.20f), Size(w * 0.92f, h * 0.28f))
                        val crest = Path().apply {
                            moveTo(cx - w * 0.10f, cy - h * 0.22f)
                            lineTo(cx, cy - h * 0.46f)
                            lineTo(cx + w * 0.10f, cy - h * 0.22f)
                            close()
                        }
                        drawPath(crest, accentColor)
                        drawCircle(furColor, w * 0.27f, Offset(cx, cy))
                    }
                    HeroCharacter.MYTH_DRAGON -> {
                        // Emerald dragon horns + dragon wings + glowing forehead gem
                        val hornL = Path().apply {
                            moveTo(cx - w * 0.16f, cy - h * 0.20f)
                            lineTo(cx - w * 0.28f, cy - h * 0.44f)
                            lineTo(cx - w * 0.04f, cy - h * 0.24f)
                            close()
                        }
                        val hornR = Path().apply {
                            moveTo(cx + w * 0.16f, cy - h * 0.20f)
                            lineTo(cx + w * 0.28f, cy - h * 0.44f)
                            lineTo(cx + w * 0.04f, cy - h * 0.24f)
                            close()
                        }
                        drawPath(hornL, accentColor)
                        drawPath(hornR, accentColor)
                        drawCircle(furColor, w * 0.28f, Offset(cx, cy))
                        drawCircle(accentColor, w * 0.055f, Offset(cx, cy - h * 0.15f))
                    }
                    HeroCharacter.MYTH_GRIFFIN -> {
                        // Golden wings + fluffy lion mane + eagle crest
                        drawOval(accentColor, Offset(cx - w * 0.46f, cy - h * 0.18f), Size(w * 0.92f, h * 0.26f))
                        for (i in 0 until 8) {
                            val rad = (i * 45.0) * Math.PI / 180.0
                            drawCircle(secondaryColor, w * 0.09f, Offset(cx + (cos(rad) * w * 0.26f).toFloat(), cy + (sin(rad) * h * 0.26f).toFloat()))
                        }
                        drawCircle(furColor, w * 0.26f, Offset(cx, cy))
                    }
                    else -> {
                        // MYTH_NINETAILS: glowing purple-pink nine-tail fan aura + sleek fox ears
                        for (i in 0 until 7) {
                            val rad = (-160.0 + i * 23.0) * Math.PI / 180.0
                            drawCircle(
                                if (i % 2 == 0) accentColor.copy(alpha = 0.7f) else secondaryColor.copy(alpha = 0.7f),
                                w * 0.10f,
                                Offset(cx + (cos(rad) * w * 0.34f).toFloat(), cy + (sin(rad) * h * 0.34f).toFloat())
                            )
                        }
                        val earL = Path().apply {
                            moveTo(cx - w * 0.22f, cy - h * 0.08f)
                            lineTo(cx - w * 0.34f, cy - h * 0.42f)
                            lineTo(cx - w * 0.04f, cy - h * 0.22f)
                            close()
                        }
                        val earR = Path().apply {
                            moveTo(cx + w * 0.22f, cy - h * 0.08f)
                            lineTo(cx + w * 0.34f, cy - h * 0.42f)
                            lineTo(cx + w * 0.04f, cy - h * 0.22f)
                            close()
                        }
                        drawPath(earL, furColor)
                        drawPath(earR, furColor)
                        drawCircle(furColor, w * 0.27f, Offset(cx, cy))
                        drawCircle(secondaryColor, w * 0.045f, Offset(cx, cy - h * 0.15f))
                    }
                }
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

        // Sparkling eyes (or wide-open shocked eyes when surprised!)
        val eyeY = cy - h * 0.02f
        val eyeSpread = w * 0.10f
        if (isSurprised) {
            drawCircle(Color.White, w * 0.072f, Offset(cx - eyeSpread, eyeY))
            drawCircle(Color.White, w * 0.072f, Offset(cx + eyeSpread, eyeY))
            drawCircle(Color(0xFF1E293B), w * 0.072f, Offset(cx - eyeSpread, eyeY), style = Stroke(width = w * 0.018f))
            drawCircle(Color(0xFF1E293B), w * 0.072f, Offset(cx + eyeSpread, eyeY), style = Stroke(width = w * 0.018f))
            drawCircle(Color(0xFF1E293B), w * 0.024f, Offset(cx - eyeSpread, eyeY))
            drawCircle(Color(0xFF1E293B), w * 0.024f, Offset(cx + eyeSpread, eyeY))
        } else {
            drawCircle(Color(0xFF1E293B), w * 0.045f, Offset(cx - eyeSpread, eyeY))
            drawCircle(Color(0xFF1E293B), w * 0.045f, Offset(cx + eyeSpread, eyeY))
            drawCircle(Color.White, w * 0.016f, Offset(cx - eyeSpread - w * 0.014f, eyeY - h * 0.015f))
            drawCircle(Color.White, w * 0.016f, Offset(cx + eyeSpread - w * 0.014f, eyeY - h * 0.015f))
        }

        // Nose & mouth (black nose for dogs, pink nose for cats & rabbits)
        val noseColor = if (hero.species == HeroSpecies.DOG) Color(0xFF1E293B) else Color(0xFFEC4899)
        drawCircle(noseColor, w * 0.028f, Offset(cx, cy + h * 0.04f))
        if (isSurprised) {
            // Cute surprised "O" mouth
            drawCircle(Color(0xFFEF4444), w * 0.042f, Offset(cx, cy + h * 0.10f))
            drawCircle(Color(0xFF1E293B), w * 0.042f, Offset(cx, cy + h * 0.10f), style = Stroke(width = w * 0.016f))
            // Comic startled "!" shock lines above head
            val shockColor = Color(0xFFFACC15)
            drawLine(shockColor, Offset(cx - w * 0.34f, cy - h * 0.34f), Offset(cx - w * 0.42f, cy - h * 0.46f), strokeWidth = w * 0.035f, cap = StrokeCap.Round)
            drawLine(Color(0xFFEF4444), Offset(cx, cy - h * 0.42f), Offset(cx, cy - h * 0.54f), strokeWidth = w * 0.038f, cap = StrokeCap.Round)
            drawLine(shockColor, Offset(cx + w * 0.34f, cy - h * 0.34f), Offset(cx + w * 0.42f, cy - h * 0.46f), strokeWidth = w * 0.035f, cap = StrokeCap.Round)
        } else {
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
        }

        // Face Accessory overlay (glasses / sunglasses / heart cheek / star sticker)
        when (faceAccessory) {
            HeroFaceAccessory.NONE -> Unit

            HeroFaceAccessory.ROUND_GLASSES -> {
                val frameColor = Color(0xFF334155)
                drawCircle(frameColor, w * 0.085f, Offset(cx - eyeSpread, eyeY), style = Stroke(width = w * 0.022f))
                drawCircle(frameColor, w * 0.085f, Offset(cx + eyeSpread, eyeY), style = Stroke(width = w * 0.022f))
                drawLine(frameColor, Offset(cx - eyeSpread + w * 0.085f, eyeY), Offset(cx + eyeSpread - w * 0.085f, eyeY), strokeWidth = w * 0.022f)
            }

            HeroFaceAccessory.SUNGLASSES -> {
                val lensColor = Color(0xFF0F172A)
                drawRoundRect(
                    color = lensColor,
                    topLeft = Offset(cx - eyeSpread - w * 0.085f, eyeY - h * 0.055f),
                    size = Size(w * 0.17f, h * 0.11f),
                    cornerRadius = CornerRadius(w * 0.04f)
                )
                drawRoundRect(
                    color = lensColor,
                    topLeft = Offset(cx + eyeSpread - w * 0.085f, eyeY - h * 0.055f),
                    size = Size(w * 0.17f, h * 0.11f),
                    cornerRadius = CornerRadius(w * 0.04f)
                )
                drawLine(lensColor, Offset(cx - w * 0.03f, eyeY - h * 0.01f), Offset(cx + w * 0.03f, eyeY - h * 0.01f), strokeWidth = w * 0.025f)
                // Lens shine
                drawLine(Color.White.copy(alpha = 0.5f), Offset(cx - eyeSpread - w * 0.04f, eyeY - h * 0.03f), Offset(cx - eyeSpread, eyeY + h * 0.02f), strokeWidth = w * 0.018f, cap = StrokeCap.Round)
                drawLine(Color.White.copy(alpha = 0.5f), Offset(cx + eyeSpread - w * 0.04f, eyeY - h * 0.03f), Offset(cx + eyeSpread, eyeY + h * 0.02f), strokeWidth = w * 0.018f, cap = StrokeCap.Round)
            }

            HeroFaceAccessory.HEART_CHEEK -> {
                val hx = cx + w * 0.17f
                val hy = cy + h * 0.05f
                drawCircle(Color(0xFFEC4899), w * 0.026f, Offset(hx - w * 0.02f, hy))
                drawCircle(Color(0xFFEC4899), w * 0.026f, Offset(hx + w * 0.02f, hy))
                val tip = Path().apply {
                    moveTo(hx - w * 0.044f, hy + h * 0.01f)
                    lineTo(hx, hy + h * 0.065f)
                    lineTo(hx + w * 0.044f, hy + h * 0.01f)
                    close()
                }
                drawPath(tip, Color(0xFFEC4899))
            }

            HeroFaceAccessory.STAR_STICKER -> {
                val sx = cx - w * 0.17f
                val sy = cy + h * 0.05f
                drawCircle(Color(0xFFFACC15), w * 0.042f, Offset(sx, sy))
                drawCircle(Color.White, w * 0.018f, Offset(sx, sy))
            }

            HeroFaceAccessory.RAINBOW_PAINT -> {
                val rx = cx + w * 0.14f
                val ry = cy + h * 0.04f
                drawLine(Color(0xFFEF4444), Offset(rx, ry - h * 0.02f), Offset(rx + w * 0.08f, ry - h * 0.02f), strokeWidth = w * 0.022f, cap = StrokeCap.Round)
                drawLine(Color(0xFFFACC15), Offset(rx, ry + h * 0.005f), Offset(rx + w * 0.08f, ry + h * 0.005f), strokeWidth = w * 0.022f, cap = StrokeCap.Round)
                drawLine(Color(0xFF38BDF8), Offset(rx, ry + h * 0.03f), Offset(rx + w * 0.08f, ry + h * 0.03f), strokeWidth = w * 0.022f, cap = StrokeCap.Round)
            }

            HeroFaceAccessory.MONOCLE -> {
                val mx = cx + eyeSpread
                drawCircle(Color(0xFFF59E0B), w * 0.09f, Offset(mx, eyeY), style = Stroke(width = w * 0.025f))
                drawCircle(Color(0xFFBAE6FD).copy(alpha = 0.25f), w * 0.08f, Offset(mx, eyeY))
                drawLine(Color(0xFFF59E0B), Offset(mx + w * 0.085f, eyeY + h * 0.02f), Offset(mx + w * 0.11f, eyeY + h * 0.14f), strokeWidth = w * 0.016f, cap = StrokeCap.Round)
            }

            HeroFaceAccessory.CYBER_VISOR -> {
                drawRoundRect(
                    color = Color(0xFF06B6D4).copy(alpha = 0.85f),
                    topLeft = Offset(cx - w * 0.23f, eyeY - h * 0.055f),
                    size = Size(w * 0.46f, h * 0.11f),
                    cornerRadius = CornerRadius(w * 0.05f)
                )
                drawLine(Color(0xFFECFEFF), Offset(cx - w * 0.18f, eyeY - h * 0.015f), Offset(cx + w * 0.14f, eyeY - h * 0.015f), strokeWidth = w * 0.022f, cap = StrokeCap.Round)
            }

            HeroFaceAccessory.ROYAL_GEM -> {
                val gx = cx
                val gy = eyeY - h * 0.10f
                val diamond = Path().apply {
                    moveTo(gx, gy - h * 0.055f)
                    lineTo(gx + w * 0.045f, gy)
                    lineTo(gx, gy + h * 0.055f)
                    lineTo(gx - w * 0.045f, gy)
                    close()
                }
                drawPath(diamond, Color(0xFF38BDF8))
                drawPath(diamond, Color(0xFFFACC15), style = Stroke(width = w * 0.018f))
                drawCircle(Color.White, w * 0.016f, Offset(gx - w * 0.01f, gy - h * 0.015f))
            }
        }

        // Hat / Head Accessory overlay!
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

            HeroHat.BASEBALL_CAP -> {
                // Red cap dome
                drawArc(
                    color = Color(0xFFEF4444),
                    startAngle = 180f,
                    sweepAngle = 180f,
                    useCenter = true,
                    topLeft = Offset(cx - w * 0.22f, topY - h * 0.14f),
                    size = Size(w * 0.44f, h * 0.28f)
                )
                // Visor brim
                drawRoundRect(
                    color = Color(0xFFB91C1C),
                    topLeft = Offset(cx - w * 0.16f, topY - h * 0.02f),
                    size = Size(w * 0.42f, h * 0.07f),
                    cornerRadius = CornerRadius(w * 0.04f)
                )
                drawCircle(Color.White, w * 0.03f, Offset(cx, topY - h * 0.07f))
            }

            HeroHat.BERET -> {
                drawOval(
                    color = Color(0xFFBE123C),
                    topLeft = Offset(cx - w * 0.24f, topY - h * 0.13f),
                    size = Size(w * 0.48f, h * 0.16f)
                )
                drawLine(Color(0xFF881337), Offset(cx, topY - h * 0.13f), Offset(cx + w * 0.04f, topY - h * 0.18f), strokeWidth = w * 0.025f, cap = StrokeCap.Round)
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
                drawCircle(Color(0xFFFACC15), w * 0.07f, Offset(cx, topY - h * 0.03f))
                drawCircle(Color.White.copy(alpha = 0.7f), w * 0.025f, Offset(cx - w * 0.02f, topY - h * 0.05f))
            }

            HeroHat.HEADPHONES -> {
                drawArc(
                    color = Color(0xFF7C3AED),
                    startAngle = 185f,
                    sweepAngle = 170f,
                    useCenter = false,
                    topLeft = Offset(cx - w * 0.30f, topY - h * 0.06f),
                    size = Size(w * 0.60f, h * 0.42f),
                    style = Stroke(width = w * 0.04f, cap = StrokeCap.Round)
                )
                drawRoundRect(Color(0xFF06B6D4), Offset(cx - w * 0.33f, cy - h * 0.10f), Size(w * 0.08f, h * 0.16f), CornerRadius(w * 0.04f))
                drawRoundRect(Color(0xFF06B6D4), Offset(cx + w * 0.25f, cy - h * 0.10f), Size(w * 0.08f, h * 0.16f), CornerRadius(w * 0.04f))
            }

            HeroHat.EXPLORER_HELMET -> {
                drawArc(
                    color = Color(0xFF10B981),
                    startAngle = 180f,
                    sweepAngle = 180f,
                    useCenter = true,
                    topLeft = Offset(cx - w * 0.24f, topY - h * 0.16f),
                    size = Size(w * 0.48f, h * 0.30f)
                )
                drawRoundRect(
                    color = Color(0xFF059669),
                    topLeft = Offset(cx - w * 0.28f, topY - h * 0.02f),
                    size = Size(w * 0.56f, h * 0.06f),
                    cornerRadius = CornerRadius(w * 0.03f)
                )
                drawCircle(Color(0xFFFDE047), w * 0.045f, Offset(cx, topY - h * 0.07f))
            }

            HeroHat.CHEF_HAT -> {
                drawCircle(Color.White, w * 0.11f, Offset(cx - w * 0.10f, topY - h * 0.11f))
                drawCircle(Color.White, w * 0.13f, Offset(cx, topY - h * 0.14f))
                drawCircle(Color.White, w * 0.11f, Offset(cx + w * 0.10f, topY - h * 0.11f))
                drawRoundRect(Color(0xFFF1F5F9), Offset(cx - w * 0.17f, topY - h * 0.06f), Size(w * 0.34f, h * 0.09f), CornerRadius(w * 0.02f))
                drawLine(Color(0xFFCBD5E1), Offset(cx - w * 0.17f, topY - h * 0.01f), Offset(cx + w * 0.17f, topY - h * 0.01f), strokeWidth = w * 0.018f)
            }

            HeroHat.WIZARD_HAT -> {
                drawOval(
                    color = Color(0xFF4338CA),
                    topLeft = Offset(cx - w * 0.24f, topY - h * 0.05f),
                    size = Size(w * 0.48f, h * 0.10f)
                )
                val cone = Path().apply {
                    moveTo(cx - w * 0.16f, topY)
                    lineTo(cx + w * 0.04f, topY - h * 0.28f)
                    lineTo(cx + w * 0.16f, topY)
                    close()
                }
                drawPath(cone, Color(0xFF4F46E5))
                drawCircle(Color(0xFFFACC15), w * 0.035f, Offset(cx, topY - h * 0.10f))
            }

            HeroHat.GRADUATION_CAP -> {
                val board = Path().apply {
                    moveTo(cx, topY - h * 0.18f)
                    lineTo(cx + w * 0.24f, topY - h * 0.09f)
                    lineTo(cx, topY)
                    lineTo(cx - w * 0.24f, topY - h * 0.09f)
                    close()
                }
                drawPath(board, Color(0xFF1E293B))
                drawRoundRect(Color(0xFF334155), Offset(cx - w * 0.13f, topY - h * 0.05f), Size(w * 0.26f, h * 0.07f), CornerRadius(w * 0.02f))
                drawLine(Color(0xFFFACC15), Offset(cx + w * 0.20f, topY - h * 0.09f), Offset(cx + w * 0.23f, topY + h * 0.06f), strokeWidth = w * 0.022f, cap = StrokeCap.Round)
                drawCircle(Color(0xFFFACC15), w * 0.026f, Offset(cx + w * 0.23f, topY + h * 0.07f))
            }

            HeroHat.ANGEL_HALO -> {
                drawOval(
                    color = Color(0xFFFACC15),
                    topLeft = Offset(cx - w * 0.18f, topY - h * 0.16f),
                    size = Size(w * 0.36f, h * 0.09f),
                    style = Stroke(width = w * 0.032f)
                )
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

            HeroHat.ASTRONAUT_HELMET -> {
                drawCircle(
                    color = Color(0xFFBAE6FD).copy(alpha = 0.24f),
                    radius = w * 0.36f,
                    center = Offset(cx, cy - h * 0.02f)
                )
                drawCircle(
                    color = Color(0xFFE2E8F0),
                    radius = w * 0.36f,
                    center = Offset(cx, cy - h * 0.02f),
                    style = Stroke(width = w * 0.035f)
                )
                drawArc(
                    color = Color.White.copy(alpha = 0.7f),
                    startAngle = 210f,
                    sweepAngle = 55f,
                    useCenter = false,
                    topLeft = Offset(cx - w * 0.28f, cy - h * 0.30f),
                    size = Size(w * 0.56f, h * 0.56f),
                    style = Stroke(width = w * 0.028f, cap = StrokeCap.Round)
                )
            }
        }

        // Equipped Weapon rendered on the right side (swings forward when attacking!)
        val wx = cx + w * 0.30f + (if (isAttacking) w * 0.08f else 0f)
        val wy = cy + h * 0.14f - (if (isAttacking) h * 0.06f else 0f)
        when (equippedWeaponId) {
            "wood_sword" -> {
                drawLine(Color(0xFF8D6E63), Offset(wx, wy + h * 0.12f), Offset(wx + w * 0.06f, wy - h * 0.18f), strokeWidth = w * 0.055f, cap = StrokeCap.Round)
                drawLine(Color(0xFF5D4037), Offset(wx - w * 0.05f, wy + h * 0.05f), Offset(wx + w * 0.07f, wy + h * 0.07f), strokeWidth = w * 0.035f, cap = StrokeCap.Round)
            }
            "copper_dagger" -> {
                drawLine(Color(0xFFD97706), Offset(wx, wy + h * 0.10f), Offset(wx + w * 0.08f, wy - h * 0.14f), strokeWidth = w * 0.05f, cap = StrokeCap.Round)
                drawLine(Color(0xFF92400E), Offset(wx - w * 0.04f, wy + h * 0.05f), Offset(wx + w * 0.06f, wy + h * 0.07f), strokeWidth = w * 0.035f, cap = StrokeCap.Round)
            }
            "iron_sword" -> {
                drawLine(Color(0xFFE2E8F0), Offset(wx, wy + h * 0.12f), Offset(wx + w * 0.07f, wy - h * 0.24f), strokeWidth = w * 0.06f, cap = StrokeCap.Round)
                drawLine(Color(0xFF3B82F6), Offset(wx - w * 0.06f, wy + h * 0.05f), Offset(wx + w * 0.08f, wy + h * 0.07f), strokeWidth = w * 0.04f, cap = StrokeCap.Round)
            }
            "brush_sword" -> {
                drawLine(Color(0xFF92400E), Offset(wx, wy + h * 0.14f), Offset(wx + w * 0.06f, wy - h * 0.16f), strokeWidth = w * 0.045f, cap = StrokeCap.Round)
                drawOval(Color(0xFFEC4899), Offset(wx + w * 0.01f, wy - h * 0.27f), Size(w * 0.11f, h * 0.13f))
                drawCircle(Color(0xFF38BDF8), w * 0.035f, Offset(wx + w * 0.07f, wy - h * 0.24f))
            }
            "star_wand" -> {
                drawLine(Color(0xFF7C3AED), Offset(wx, wy + h * 0.14f), Offset(wx + w * 0.06f, wy - h * 0.18f), strokeWidth = w * 0.04f, cap = StrokeCap.Round)
                drawCircle(Color(0xFFFACC15), w * 0.075f, Offset(wx + w * 0.07f, wy - h * 0.20f))
                drawCircle(Color.White, w * 0.03f, Offset(wx + w * 0.06f, wy - h * 0.22f))
            }
            "melody_flute" -> {
                drawLine(Color(0xFFCBD5E1), Offset(wx - w * 0.02f, wy + h * 0.12f), Offset(wx + w * 0.10f, wy - h * 0.20f), strokeWidth = w * 0.042f, cap = StrokeCap.Round)
                drawCircle(Color(0xFF8B5CF6), w * 0.04f, Offset(wx + w * 0.10f, wy - h * 0.26f))
                drawLine(Color(0xFF8B5CF6), Offset(wx + w * 0.13f, wy - h * 0.26f), Offset(wx + w * 0.13f, wy - h * 0.34f), strokeWidth = w * 0.022f)
            }
            "golden_axe" -> {
                drawLine(Color(0xFF78350F), Offset(wx, wy + h * 0.14f), Offset(wx + w * 0.05f, wy - h * 0.22f), strokeWidth = w * 0.042f, cap = StrokeCap.Round)
                drawArc(
                    color = Color(0xFFFACC15),
                    startAngle = -60f,
                    sweepAngle = 120f,
                    useCenter = true,
                    topLeft = Offset(wx - w * 0.02f, wy - h * 0.24f),
                    size = Size(w * 0.18f, h * 0.18f)
                )
            }
            "compass_spear" -> {
                drawLine(Color(0xFF0284C7), Offset(wx, wy + h * 0.15f), Offset(wx + w * 0.07f, wy - h * 0.24f), strokeWidth = w * 0.042f, cap = StrokeCap.Round)
                drawCircle(Color(0xFFFACC15), w * 0.075f, Offset(wx + w * 0.07f, wy - h * 0.24f))
                drawCircle(Color(0xFF0EA5E9), w * 0.048f, Offset(wx + w * 0.07f, wy - h * 0.24f))
                drawLine(Color(0xFFEF4444), Offset(wx + w * 0.07f, wy - h * 0.29f), Offset(wx + w * 0.07f, wy - h * 0.19f), strokeWidth = w * 0.022f)
            }
            "legend_math_blade" -> {
                // Glowing legendary blade aura + cyan/gold blade
                drawLine(Color(0xFF38BDF8).copy(alpha = 0.45f), Offset(wx, wy + h * 0.12f), Offset(wx + w * 0.08f, wy - h * 0.28f), strokeWidth = w * 0.11f, cap = StrokeCap.Round)
                drawLine(Color(0xFF67E8F9), Offset(wx, wy + h * 0.12f), Offset(wx + w * 0.08f, wy - h * 0.28f), strokeWidth = w * 0.06f, cap = StrokeCap.Round)
                drawLine(Color(0xFFFACC15), Offset(wx - w * 0.07f, wy + h * 0.05f), Offset(wx + w * 0.09f, wy + h * 0.07f), strokeWidth = w * 0.045f, cap = StrokeCap.Round)
                drawCircle(Color(0xFFFDE047), w * 0.035f, Offset(wx + w * 0.08f, wy - h * 0.29f))
            }
            "cyber_code_blade" -> {
                drawLine(Color(0xFF22D3EE).copy(alpha = 0.50f), Offset(wx, wy + h * 0.13f), Offset(wx + w * 0.09f, wy - h * 0.30f), strokeWidth = w * 0.12f, cap = StrokeCap.Round)
                drawLine(Color(0xFF34D399), Offset(wx, wy + h * 0.13f), Offset(wx + w * 0.09f, wy - h * 0.30f), strokeWidth = w * 0.06f, cap = StrokeCap.Round)
                drawLine(Color(0xFF0F172A), Offset(wx - w * 0.07f, wy + h * 0.05f), Offset(wx + w * 0.09f, wy + h * 0.07f), strokeWidth = w * 0.048f, cap = StrokeCap.Round)
                drawCircle(Color(0xFF67E8F9), w * 0.035f, Offset(wx + w * 0.09f, wy - h * 0.30f))
            }
            "mythic_galaxy_sword" -> {
                // Cosmic purple-gold aura + starry mythic blade
                drawLine(Color(0xFFA855F7).copy(alpha = 0.50f), Offset(wx, wy + h * 0.13f), Offset(wx + w * 0.09f, wy - h * 0.30f), strokeWidth = w * 0.13f, cap = StrokeCap.Round)
                drawLine(Color(0xFF818CF8), Offset(wx, wy + h * 0.13f), Offset(wx + w * 0.09f, wy - h * 0.30f), strokeWidth = w * 0.065f, cap = StrokeCap.Round)
                drawLine(Color(0xFFFDE047), Offset(wx - w * 0.08f, wy + h * 0.05f), Offset(wx + w * 0.10f, wy + h * 0.07f), strokeWidth = w * 0.05f, cap = StrokeCap.Round)
                drawCircle(Color.White, w * 0.04f, Offset(wx + w * 0.09f, wy - h * 0.31f))
                drawCircle(Color(0xFFFDE047), w * 0.025f, Offset(wx + w * 0.03f, wy - h * 0.14f))
            }
            "rainbow_prism_staff" -> {
                drawLine(Color(0xFFEC4899).copy(alpha = 0.45f), Offset(wx, wy + h * 0.14f), Offset(wx + w * 0.08f, wy - h * 0.30f), strokeWidth = w * 0.13f, cap = StrokeCap.Round)
                drawLine(Color(0xFFFACC15), Offset(wx, wy + h * 0.14f), Offset(wx + w * 0.08f, wy - h * 0.24f), strokeWidth = w * 0.05f, cap = StrokeCap.Round)
                drawCircle(Color(0xFF38BDF8), w * 0.085f, Offset(wx + w * 0.08f, wy - h * 0.28f))
                drawCircle(Color(0xFFEC4899), w * 0.055f, Offset(wx + w * 0.08f, wy - h * 0.28f))
                drawCircle(Color.White, w * 0.028f, Offset(wx + w * 0.07f, wy - h * 0.30f))
            }
        }

        } // end withTransform

        // Golden sparkle burst & aura ring when equipping a new item!
        val sp = sparkleProgress.value
        if (sp > 0f && sp < 1f) {
            val alpha = (1f - sp).coerceIn(0f, 1f)
            val ringRadius = w * (0.28f + sp * 0.22f)
            drawCircle(
                color = Color(0xFFFACC15).copy(alpha = alpha * 0.7f),
                radius = ringRadius,
                center = Offset(w / 2f, h * 0.52f),
                style = Stroke(width = w * 0.035f)
            )
            for (i in 0 until 8) {
                val angle = (i * 45.0) * Math.PI / 180.0
                val dist = w * (0.22f + sp * 0.28f)
                val sx = w / 2f + (cos(angle) * dist).toFloat()
                val sy = h * 0.52f + (sin(angle) * dist).toFloat()
                drawCircle(
                    color = if (i % 2 == 0) Color(0xFFFDE047).copy(alpha = alpha) else Color.White.copy(alpha = alpha),
                    radius = w * 0.038f * (1f - sp * 0.4f),
                    center = Offset(sx, sy)
                )
            }
        }
    }
}
