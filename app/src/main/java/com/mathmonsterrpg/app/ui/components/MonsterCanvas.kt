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
import androidx.compose.runtime.mutableIntStateOf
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
import com.mathmonsterrpg.app.model.MonsterTemplate
import com.mathmonsterrpg.app.model.MonsterType
import kotlin.math.cos
import kotlin.math.sin
import kotlinx.coroutines.launch

object MonsterReactions {
    const val COUNT = 8

    private val lines: List<String> = listOf(
        "🦖 어흥!! 이 문제 맞힐 수 있을까?",
        "🌀 빙글빙글~ 어지럽지롱!",
        "😜 히히! 이리저리 피해버릴 테다!",
        "🎈 으랏차! 몸을 크게 부풀렸지롱!",
        "🍮 말랑말랑~ 간지러워하지 마!",
        "💥 쿵쿵! 땅이 울리는 스톰프 공격!",
        "👻 우우~ 깜짝 놀랐지?",
        "⚡ 깡총깡총! 빨리 문제를 풀어봐!"
    )

    fun message(index: Int, monsterName: String): String {
        val safe = ((index % COUNT) + COUNT) % COUNT
        return "$monsterName: ${lines[safe]}"
    }

    fun nextRandom(current: Int): Int {
        val candidate = kotlin.random.Random.nextInt(COUNT - 1)
        return if (candidate >= current) candidate + 1 else candidate
    }
}

@Composable
fun MonsterAvatar(
    monster: MonsterTemplate,
    modifier: Modifier = Modifier,
    size: Dp = 150.dp,
    isHit: Boolean = false,
    isAttacking: Boolean = false,
    actionTrigger: Int = 0,
    actionType: Int = 0,
    isSilhouette: Boolean = false,
    animate: Boolean = true
) {
    val bounceOffset = if (animate) {
        val infiniteTransition = rememberInfiniteTransition(label = "monster_idle")
        val animated by infiniteTransition.animateFloat(
            initialValue = -6f,
            targetValue = 6f,
            animationSpec = infiniteRepeatable(
                animation = tween(durationMillis = 900, easing = FastOutSlowInEasing),
                repeatMode = RepeatMode.Reverse
            ),
            label = "bounce"
        )
        animated
    } else {
        0f
    }

    val animOffsetX = remember { Animatable(0f) }
    val animOffsetY = remember { Animatable(0f) }
    val animScaleX = remember { Animatable(1f) }
    val animScaleY = remember { Animatable(1f) }
    val animRotation = remember { Animatable(0f) }
    val fxProgress = remember { Animatable(0f) }
    var activeFxColor by remember { mutableIntStateOf(0) } // 0=hit gold/red, 1=attack crimson, 2=tap purple/cyan

    // Recoil + squash + shake when hit by hero!
    LaunchedEffect(isHit) {
        if (isHit) {
            activeFxColor = 0
            val fx = launch {
                fxProgress.snapTo(0.01f)
                fxProgress.animateTo(1f, tween(380))
                fxProgress.snapTo(0f)
            }
            launch { animScaleX.animateTo(1.18f, tween(60)) }
            launch { animScaleY.animateTo(0.82f, tween(60)) }
            animOffsetX.animateTo(24f, tween(70))
            animRotation.animateTo(14f, tween(60))
            animOffsetX.animateTo(-10f, tween(60))
            animRotation.animateTo(-10f, tween(60))
            animOffsetX.animateTo(12f, tween(55))
            launch { animScaleX.animateTo(1f, tween(80)) }
            launch { animScaleY.animateTo(1f, tween(80)) }
            launch { animRotation.animateTo(0f, tween(80)) }
            animOffsetX.animateTo(0f, tween(80))
            fx.join()
        }
    }

    // Lunge forward left toward hero when player answers wrong!
    LaunchedEffect(isAttacking) {
        if (isAttacking) {
            activeFxColor = 1
            val fx = launch {
                fxProgress.snapTo(0.01f)
                fxProgress.animateTo(1f, tween(420))
                fxProgress.snapTo(0f)
            }
            launch { animOffsetY.animateTo(-20f, tween(90)) }
            launch { animRotation.animateTo(-16f, tween(90)) }
            launch { animScaleX.animateTo(1.16f, tween(90)) }
            launch { animScaleY.animateTo(1.16f, tween(90)) }
            animOffsetX.animateTo(-34f, tween(110, easing = FastOutSlowInEasing))
            animOffsetY.animateTo(2f, tween(80))
            launch { animScaleX.animateTo(1f, tween(110)) }
            launch { animScaleY.animateTo(1f, tween(110)) }
            launch { animRotation.animateTo(0f, tween(110)) }
            launch { animOffsetY.animateTo(0f, tween(110)) }
            animOffsetX.animateTo(0f, tween(120))
            fx.join()
        }
    }

    // 8 lively interactive actions when player taps the monster on stage!
    LaunchedEffect(actionTrigger) {
        if (actionTrigger > 0) {
            activeFxColor = 2
            val type = ((actionType % MonsterReactions.COUNT) + MonsterReactions.COUNT) % MonsterReactions.COUNT
            animRotation.snapTo(0f)
            val fx = launch {
                fxProgress.snapTo(0.01f)
                fxProgress.animateTo(1f, tween(520))
                fxProgress.snapTo(0f)
            }
            when (type) {
                0 -> { // 점프 포효
                    launch { animScaleX.animateTo(1.26f, tween(100)) }
                    launch { animScaleY.animateTo(1.26f, tween(100)) }
                    animOffsetY.animateTo(-28f, tween(110))
                    repeat(3) {
                        animOffsetX.animateTo(if (it % 2 == 0) -8f else 8f, tween(45))
                    }
                }
                1 -> { // 360° 빙글 회전
                    val j = launch {
                        animOffsetY.animateTo(-26f, tween(160))
                        animOffsetY.animateTo(0f, tween(160))
                    }
                    animRotation.animateTo(-360f, tween(340, easing = FastOutSlowInEasing))
                    j.join()
                    animRotation.snapTo(0f)
                }
                2 -> { // 좌우 약올리기 회피
                    animOffsetX.animateTo(-24f, tween(75))
                    animRotation.animateTo(-14f, tween(60))
                    animOffsetX.animateTo(24f, tween(100))
                    animRotation.animateTo(14f, tween(60))
                    animOffsetX.animateTo(-14f, tween(75))
                }
                3 -> { // 펑! 몸 부풀리기
                    launch { animScaleX.animateTo(1.32f, tween(140)) }
                    animScaleY.animateTo(1.32f, tween(140))
                    animOffsetY.animateTo(-14f, tween(100))
                }
                4 -> { // 젤리 찌그러짐
                    repeat(2) {
                        launch { animScaleX.animateTo(1.26f, tween(70)) }
                        animScaleY.animateTo(0.76f, tween(70))
                        launch { animScaleX.animateTo(0.84f, tween(75)) }
                        animScaleY.animateTo(1.22f, tween(75))
                    }
                }
                5 -> { // 땅 울림 스톰프
                    animOffsetY.animateTo(-34f, tween(120))
                    animOffsetY.animateTo(10f, tween(80))
                    launch { animScaleX.animateTo(1.28f, tween(60)) }
                    animScaleY.animateTo(0.78f, tween(60))
                }
                6 -> { // 으스스 흔들기
                    repeat(4) {
                        animRotation.animateTo(if (it % 2 == 0) -16f else 16f, tween(55))
                    }
                }
                else -> { // 도발 2단 점프
                    repeat(2) {
                        animOffsetY.animateTo(-24f, tween(80))
                        animOffsetY.animateTo(0f, tween(80))
                    }
                }
            }
            launch { animOffsetX.animateTo(0f, tween(90)) }
            launch { animOffsetY.animateTo(0f, tween(90)) }
            launch { animScaleX.animateTo(1f, tween(90)) }
            launch { animScaleY.animateTo(1f, tween(90)) }
            launch { animRotation.animateTo(0f, tween(90)) }
            fx.join()
        }
    }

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
    val pathPool = remember { CanvasPathPool() }

    Canvas(modifier = modifier.size(size)) {
        pathPool.reset()
        val w = this.size.width
        val h = this.size.height
        val cx = w / 2f + animOffsetX.value
        val cy = h / 2f + bounceOffset + animOffsetY.value

        withTransform({
            rotate(degrees = animRotation.value, pivot = Offset(cx, cy))
            scale(scaleX = animScaleX.value, scaleY = animScaleY.value, pivot = Offset(cx, cy))
        }) {

        // Ground shadow
        drawOval(
            color = Color.Black.copy(alpha = 0.18f),
            topLeft = Offset(w * 0.22f, h * 0.84f),
            size = Size(w * 0.56f, h * 0.10f)
        )

        when (monster.type) {
            MonsterType.SLIME, MonsterType.BOSS_KING_SLIME -> {
                // Cute blob body
                val bodyPath = pathPool.next {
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
                    val crown = pathPool.next {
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
                val leftWing = pathPool.next {
                    moveTo(cx - w * 0.12f, cy)
                    lineTo(cx - w * 0.44f, cy - h * 0.20f)
                    lineTo(cx - w * 0.34f, cy + h * 0.12f)
                    close()
                }
                val rightWing = pathPool.next {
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
                val leftEar = pathPool.next {
                    moveTo(cx - w * 0.15f, cy - h * 0.12f)
                    lineTo(cx - w * 0.22f, cy - h * 0.30f)
                    lineTo(cx - w * 0.04f, cy - h * 0.18f)
                    close()
                }
                val rightEar = pathPool.next {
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
                val wingL = pathPool.next {
                    moveTo(cx - w * 0.15f, cy - h * 0.02f)
                    lineTo(cx - w * 0.44f, cy - h * 0.26f)
                    lineTo(cx - w * 0.30f, cy + h * 0.14f)
                    close()
                }
                val wingR = pathPool.next {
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

            MonsterType.SCI_ATOM_SPARK, MonsterType.BOSS_GALAXY_NOVA -> {
                // Orbit rings + glowing nucleus
                drawOval(
                    color = accentColor.copy(alpha = 0.75f),
                    topLeft = Offset(cx - w * 0.42f, cy - h * 0.14f),
                    size = Size(w * 0.84f, h * 0.28f),
                    style = Stroke(width = w * 0.03f)
                )
                drawOval(
                    color = accentColor.copy(alpha = 0.75f),
                    topLeft = Offset(cx - w * 0.14f, cy - h * 0.36f),
                    size = Size(w * 0.28f, h * 0.72f),
                    style = Stroke(width = w * 0.03f)
                )
                drawCircle(mainColor, w * 0.24f, Offset(cx, cy))
                // Orbiting electron sparks
                drawCircle(accentColor, w * 0.05f, Offset(cx + w * 0.36f, cy))
                drawCircle(accentColor, w * 0.045f, Offset(cx, cy - h * 0.33f))
            }

            MonsterType.SCI_FLASK_SLIME -> {
                // Laboratory conical flask silhouette with bubbling green potion
                drawRoundRect(
                    color = accentColor,
                    topLeft = Offset(cx - w * 0.10f, cy - h * 0.34f),
                    size = Size(w * 0.20f, h * 0.18f),
                    cornerRadius = CornerRadius(w * 0.04f)
                )
                val flask = pathPool.next {
                    moveTo(cx - w * 0.10f, cy - h * 0.18f)
                    lineTo(cx - w * 0.32f, cy + h * 0.26f)
                    lineTo(cx + w * 0.32f, cy + h * 0.26f)
                    lineTo(cx + w * 0.10f, cy - h * 0.18f)
                    close()
                }
                drawPath(flask, mainColor)
                if (!isSilhouette) {
                    drawCircle(Color.White.copy(alpha = 0.65f), w * 0.045f, Offset(cx - w * 0.08f, cy - h * 0.26f))
                    drawCircle(Color.White.copy(alpha = 0.65f), w * 0.035f, Offset(cx + w * 0.06f, cy - h * 0.38f))
                }
            }

            MonsterType.SCI_LEAF_SPIRIT -> {
                // Cute seed body + sprout leaf on top
                drawCircle(mainColor, w * 0.27f, Offset(cx, cy + h * 0.04f))
                drawLine(accentColor, Offset(cx, cy - h * 0.22f), Offset(cx, cy - h * 0.34f), strokeWidth = w * 0.035f, cap = StrokeCap.Round)
                drawOval(accentColor, Offset(cx, cy - h * 0.42f), Size(w * 0.20f, h * 0.11f))
                drawOval(accentColor, Offset(cx - w * 0.20f, cy - h * 0.40f), Size(w * 0.20f, h * 0.11f))
            }

            MonsterType.SCI_PLANET_GOLEM -> {
                // Saturn-like ringed planet monster
                drawCircle(mainColor, w * 0.25f, Offset(cx, cy))
                drawOval(
                    color = accentColor,
                    topLeft = Offset(cx - w * 0.44f, cy - h * 0.06f),
                    size = Size(w * 0.88f, h * 0.16f),
                    style = Stroke(width = w * 0.045f)
                )
            }

            MonsterType.BOSS_CYBER_BOT -> {
                // Antenna + futuristic robot head
                drawLine(accentColor, Offset(cx, cy - h * 0.24f), Offset(cx, cy - h * 0.38f), strokeWidth = w * 0.035f, cap = StrokeCap.Round)
                drawCircle(accentColor, w * 0.055f, Offset(cx, cy - h * 0.40f))
                drawRoundRect(
                    color = mainColor,
                    topLeft = Offset(cx - w * 0.30f, cy - h * 0.24f),
                    size = Size(w * 0.60f, h * 0.50f),
                    cornerRadius = CornerRadius(w * 0.10f)
                )
                drawRoundRect(
                    color = Color(0xFF0F172A),
                    topLeft = Offset(cx - w * 0.22f, cy - h * 0.10f),
                    size = Size(w * 0.44f, h * 0.16f),
                    cornerRadius = CornerRadius(w * 0.06f)
                )
            }

            MonsterType.ENG_ABC_CUBE, MonsterType.BOSS_GRAMMAR_KING -> {
                // Playful alphabet cube block
                drawRoundRect(
                    color = mainColor,
                    topLeft = Offset(cx - w * 0.28f, cy - h * 0.24f),
                    size = Size(w * 0.56f, h * 0.52f),
                    cornerRadius = CornerRadius(w * 0.10f)
                )
                drawRoundRect(
                    color = accentColor,
                    topLeft = Offset(cx - w * 0.24f, cy - h * 0.20f),
                    size = Size(w * 0.48f, h * 0.44f),
                    cornerRadius = CornerRadius(w * 0.08f),
                    style = Stroke(width = w * 0.03f)
                )
                if (monster.isBoss) {
                    val crown = pathPool.next {
                        moveTo(cx - w * 0.16f, cy - h * 0.24f)
                        lineTo(cx - w * 0.20f, cy - h * 0.39f)
                        lineTo(cx, cy - h * 0.30f)
                        lineTo(cx + w * 0.20f, cy - h * 0.39f)
                        lineTo(cx + w * 0.16f, cy - h * 0.24f)
                        close()
                    }
                    drawPath(crown, accentColor)
                }
            }

            MonsterType.ENG_SPELLING_BEE -> {
                // Cute striped bee + wings
                drawOval(Color.White.copy(alpha = 0.8f), Offset(cx - w * 0.34f, cy - h * 0.28f), Size(w * 0.26f, h * 0.18f))
                drawOval(Color.White.copy(alpha = 0.8f), Offset(cx + w * 0.08f, cy - h * 0.28f), Size(w * 0.26f, h * 0.18f))
                drawOval(mainColor, Offset(cx - w * 0.28f, cy - h * 0.18f), Size(w * 0.56f, h * 0.44f))
                // Bee stripes
                drawLine(accentColor, Offset(cx - w * 0.24f, cy + h * 0.12f), Offset(cx + w * 0.24f, cy + h * 0.12f), strokeWidth = w * 0.055f, cap = StrokeCap.Round)
            }

            MonsterType.HANJA_LANTERN -> {
                // Traditional red lantern with gold caps
                drawRoundRect(accentColor, Offset(cx - w * 0.14f, cy - h * 0.32f), Size(w * 0.28f, h * 0.08f), CornerRadius(w * 0.03f))
                drawRoundRect(accentColor, Offset(cx - w * 0.14f, cy + h * 0.24f), Size(w * 0.28f, h * 0.08f), CornerRadius(w * 0.03f))
                drawOval(mainColor, Offset(cx - w * 0.28f, cy - h * 0.26f), Size(w * 0.56f, h * 0.52f))
                drawOval(accentColor.copy(alpha = 0.5f), Offset(cx - w * 0.14f, cy - h * 0.25f), Size(w * 0.28f, h * 0.50f), style = Stroke(width = w * 0.02f))
            }

            MonsterType.HANJA_BRUSH_GHOST, MonsterType.HANJA_SCROLL_FOX, MonsterType.BOSS_HANJA_DRAGON -> {
                // Mystical Hanja spirit / dragon with golden aura
                drawCircle(mainColor, w * 0.27f, Offset(cx, cy + h * 0.02f))
                // Horns / fox ears
                val earL = pathPool.next {
                    moveTo(cx - w * 0.22f, cy - h * 0.10f)
                    lineTo(cx - w * 0.30f, cy - h * 0.36f)
                    lineTo(cx - w * 0.06f, cy - h * 0.20f)
                    close()
                }
                val earR = pathPool.next {
                    moveTo(cx + w * 0.22f, cy - h * 0.10f)
                    lineTo(cx + w * 0.30f, cy - h * 0.36f)
                    lineTo(cx + w * 0.06f, cy - h * 0.20f)
                    close()
                }
                drawPath(earL, accentColor)
                drawPath(earR, accentColor)
            }

            MonsterType.ANI_PANDA_CUB -> {
                // Cute black round ears + white panda face + black eye patches
                drawCircle(accentColor, w * 0.10f, Offset(cx - w * 0.22f, cy - h * 0.22f))
                drawCircle(accentColor, w * 0.10f, Offset(cx + w * 0.22f, cy - h * 0.22f))
                drawCircle(mainColor, w * 0.28f, Offset(cx, cy + h * 0.02f))
                drawCircle(Color(0xFFCBD5E1), w * 0.28f, Offset(cx, cy + h * 0.02f), style = Stroke(width = w * 0.02f))
                if (!isSilhouette) {
                    drawOval(accentColor, Offset(cx - w * 0.19f, cy - h * 0.07f), Size(w * 0.14f, h * 0.16f))
                    drawOval(accentColor, Offset(cx + w * 0.05f, cy - h * 0.07f), Size(w * 0.14f, h * 0.16f))
                }
            }

            MonsterType.ANI_TIGER_ROAR -> {
                // Round ears + orange tiger head + stripes
                drawCircle(mainColor, w * 0.09f, Offset(cx - w * 0.22f, cy - h * 0.21f))
                drawCircle(mainColor, w * 0.09f, Offset(cx + w * 0.22f, cy - h * 0.21f))
                drawCircle(mainColor, w * 0.28f, Offset(cx, cy + h * 0.02f))
                if (!isSilhouette) {
                    drawLine(accentColor, Offset(cx, cy - h * 0.24f), Offset(cx, cy - h * 0.13f), strokeWidth = w * 0.03f, cap = StrokeCap.Round)
                    drawLine(accentColor, Offset(cx - w * 0.09f, cy - h * 0.22f), Offset(cx - w * 0.07f, cy - h * 0.13f), strokeWidth = w * 0.025f, cap = StrokeCap.Round)
                    drawLine(accentColor, Offset(cx + w * 0.09f, cy - h * 0.22f), Offset(cx + w * 0.07f, cy - h * 0.13f), strokeWidth = w * 0.025f, cap = StrokeCap.Round)
                }
            }

            MonsterType.ANI_PENGUIN_ICE -> {
                // Dark oval penguin body + white belly + orange beak
                drawOval(mainColor, Offset(cx - w * 0.27f, cy - h * 0.26f), Size(w * 0.54f, h * 0.56f))
                if (!isSilhouette) {
                    drawOval(Color.White, Offset(cx - w * 0.19f, cy - h * 0.08f), Size(w * 0.38f, h * 0.34f))
                    val beak = pathPool.next {
                        moveTo(cx - w * 0.06f, cy + h * 0.05f)
                        lineTo(cx + w * 0.06f, cy + h * 0.05f)
                        lineTo(cx, cy + h * 0.13f)
                        close()
                    }
                    drawPath(beak, accentColor)
                }
            }

            MonsterType.BOSS_LION_KING -> {
                // Fluffy golden-brown lion mane + crown
                for (angleIdx in 0 until 10) {
                    val rad = (angleIdx * 36.0) * Math.PI / 180.0
                    val mx = cx + (Math.cos(rad) * w * 0.26f).toFloat()
                    val my = cy + h * 0.02f + (Math.sin(rad) * h * 0.26f).toFloat()
                    drawCircle(accentColor, w * 0.11f, Offset(mx, my))
                }
                drawCircle(mainColor, w * 0.25f, Offset(cx, cy + h * 0.02f))
                val crown = pathPool.next {
                    moveTo(cx - w * 0.15f, cy - h * 0.23f)
                    lineTo(cx - w * 0.18f, cy - h * 0.38f)
                    lineTo(cx, cy - h * 0.29f)
                    lineTo(cx + w * 0.18f, cy - h * 0.38f)
                    lineTo(cx + w * 0.15f, cy - h * 0.23f)
                    close()
                }
                drawPath(crown, Color(0xFFFACC15))
            }

            MonsterType.CAP_GLOBE_BOT, MonsterType.BOSS_ATLAS_TITAN -> {
                // Blue globe with green continents + stand / crown
                drawCircle(mainColor, w * 0.29f, Offset(cx, cy))
                if (!isSilhouette) {
                    drawOval(Color(0xFF22C55E), Offset(cx - w * 0.22f, cy - h * 0.18f), Size(w * 0.18f, h * 0.14f))
                    drawOval(Color(0xFF22C55E), Offset(cx + w * 0.04f, cy - h * 0.12f), Size(w * 0.20f, h * 0.15f))
                    drawOval(Color(0xFF22C55E), Offset(cx - w * 0.10f, cy + h * 0.12f), Size(w * 0.18f, h * 0.11f))
                }
                if (monster.isBoss) {
                    val crown = pathPool.next {
                        moveTo(cx - w * 0.16f, cy - h * 0.27f)
                        lineTo(cx - w * 0.20f, cy - h * 0.42f)
                        lineTo(cx, cy - h * 0.33f)
                        lineTo(cx + w * 0.20f, cy - h * 0.42f)
                        lineTo(cx + w * 0.16f, cy - h * 0.27f)
                        close()
                    }
                    drawPath(crown, accentColor)
                }
            }

            MonsterType.CAP_COMPASS_FOX, MonsterType.CAP_PASSPORT_OWL -> {
                // Golden compass / travel badge body
                drawCircle(accentColor, w * 0.31f, Offset(cx, cy + h * 0.02f))
                drawCircle(mainColor, w * 0.25f, Offset(cx, cy + h * 0.02f))
                // North pointer triangle at top
                val northTip = pathPool.next {
                    moveTo(cx - w * 0.08f, cy - h * 0.26f)
                    lineTo(cx, cy - h * 0.40f)
                    lineTo(cx + w * 0.08f, cy - h * 0.26f)
                    close()
                }
                drawPath(northTip, accentColor)
            }

            MonsterType.SCI_MAGNET_CRAB -> {
                // Cute crab with red N-pole and blue S-pole magnet claws
                drawCircle(mainColor, w * 0.11f, Offset(cx - w * 0.30f, cy - h * 0.14f))
                drawCircle(accentColor, w * 0.11f, Offset(cx + w * 0.30f, cy - h * 0.14f))
                drawOval(mainColor, Offset(cx - w * 0.28f, cy - h * 0.16f), Size(w * 0.56f, h * 0.42f))
            }

            MonsterType.SCI_CLOUD_PUFF -> {
                // Fluffy cloud monster with lightning bolt
                drawCircle(mainColor, w * 0.17f, Offset(cx - w * 0.18f, cy + h * 0.02f))
                drawCircle(mainColor, w * 0.17f, Offset(cx + w * 0.18f, cy + h * 0.02f))
                drawCircle(mainColor, w * 0.22f, Offset(cx, cy - h * 0.08f))
                if (!isSilhouette) {
                    val bolt = pathPool.next {
                        moveTo(cx + w * 0.02f, cy + h * 0.18f)
                        lineTo(cx - w * 0.06f, cy + h * 0.30f)
                        lineTo(cx + w * 0.02f, cy + h * 0.30f)
                        lineTo(cx - w * 0.04f, cy + h * 0.42f)
                    }
                    drawPath(bolt, accentColor, style = Stroke(width = w * 0.035f, cap = StrokeCap.Round))
                }
            }

            MonsterType.ENG_PENCIL_KNIGHT -> {
                // Yellow pencil helmet + pink eraser top
                drawRoundRect(accentColor, Offset(cx - w * 0.16f, cy - h * 0.36f), Size(w * 0.32f, h * 0.12f), CornerRadius(w * 0.05f))
                drawRoundRect(mainColor, Offset(cx - w * 0.24f, cy - h * 0.24f), Size(w * 0.48f, h * 0.50f), CornerRadius(w * 0.08f))
            }

            MonsterType.ENG_BOOK_WORM, MonsterType.HANJA_INK_SLIME -> {
                // Cute segmented / glossy blob body
                drawOval(mainColor, Offset(cx - w * 0.30f, cy - h * 0.20f), Size(w * 0.60f, h * 0.48f))
                if (!isSilhouette) {
                    drawCircle(accentColor, w * 0.06f, Offset(cx - w * 0.16f, cy - h * 0.10f))
                    drawCircle(accentColor, w * 0.045f, Offset(cx + w * 0.18f, cy - h * 0.12f))
                }
            }

            MonsterType.ENG_STAR_PARROT, MonsterType.HANJA_CLOUD_CRANE, MonsterType.BOSS_PHOENIX_SAGE -> {
                // Wings + proud bird body + crest
                val wingL = pathPool.next {
                    moveTo(cx - w * 0.16f, cy)
                    lineTo(cx - w * 0.44f, cy - h * 0.18f)
                    lineTo(cx - w * 0.32f, cy + h * 0.16f)
                    close()
                }
                val wingR = pathPool.next {
                    moveTo(cx + w * 0.16f, cy)
                    lineTo(cx + w * 0.44f, cy - h * 0.18f)
                    lineTo(cx + w * 0.32f, cy + h * 0.16f)
                    close()
                }
                drawPath(wingL, accentColor)
                drawPath(wingR, accentColor)
                drawCircle(mainColor, w * 0.25f, Offset(cx, cy + h * 0.02f))
                drawCircle(accentColor, w * 0.07f, Offset(cx, cy - h * 0.24f))
            }

            MonsterType.ANI_KOALA_NAP -> {
                // Big fluffy koala ears + oval dark nose
                drawCircle(mainColor, w * 0.13f, Offset(cx - w * 0.25f, cy - h * 0.14f))
                drawCircle(mainColor, w * 0.13f, Offset(cx + w * 0.25f, cy - h * 0.14f))
                drawCircle(accentColor, w * 0.08f, Offset(cx - w * 0.25f, cy - h * 0.14f))
                drawCircle(accentColor, w * 0.08f, Offset(cx + w * 0.25f, cy - h * 0.14f))
                drawCircle(mainColor, w * 0.26f, Offset(cx, cy + h * 0.02f))
                if (!isSilhouette) {
                    drawOval(Color(0xFF1E293B), Offset(cx - w * 0.05f, cy - h * 0.01f), Size(w * 0.10f, h * 0.12f))
                }
            }

            MonsterType.ANI_DOLPHIN_SPLASH, MonsterType.BOSS_WHALE_TITAN -> {
                // Cute rounded whale/dolphin + side flippers + water spout
                drawOval(mainColor, Offset(cx - w * 0.34f, cy - h * 0.18f), Size(w * 0.68f, h * 0.44f))
                if (!isSilhouette) {
                    drawOval(accentColor, Offset(cx - w * 0.24f, cy + h * 0.08f), Size(w * 0.48f, h * 0.16f))
                    // Water fountain spout on top
                    drawLine(Color(0xFF38BDF8), Offset(cx, cy - h * 0.18f), Offset(cx - w * 0.08f, cy - h * 0.34f), strokeWidth = w * 0.03f, cap = StrokeCap.Round)
                    drawLine(Color(0xFF38BDF8), Offset(cx, cy - h * 0.18f), Offset(cx + w * 0.08f, cy - h * 0.34f), strokeWidth = w * 0.03f, cap = StrokeCap.Round)
                }
            }

            MonsterType.CAP_AIRPLANE_JET -> {
                // Airplane wings + fuselage
                drawRoundRect(accentColor, Offset(cx - w * 0.42f, cy - h * 0.02f), Size(w * 0.84f, h * 0.12f), CornerRadius(w * 0.05f))
                drawOval(mainColor, Offset(cx - w * 0.22f, cy - h * 0.26f), Size(w * 0.44f, h * 0.56f))
            }

            MonsterType.CAP_PYRAMID_SPHINX, MonsterType.BOSS_EIFFEL_KNIGHT -> {
                // Golden pyramid / tower silhouette
                val tower = pathPool.next {
                    moveTo(cx, cy - h * 0.36f)
                    lineTo(cx - w * 0.34f, cy + h * 0.26f)
                    lineTo(cx + w * 0.34f, cy + h * 0.26f)
                    close()
                }
                drawPath(tower, mainColor)
                if (monster.isBoss) {
                    drawCircle(accentColor, w * 0.07f, Offset(cx, cy - h * 0.36f))
                }
            }

            MonsterType.HIST_TURTLE_SHIP -> {
                // Wooden hull + spiked iron dome + dragon prow
                drawArc(
                    color = accentColor,
                    startAngle = 180f,
                    sweepAngle = 180f,
                    useCenter = true,
                    topLeft = Offset(cx - w * 0.30f, cy - h * 0.24f),
                    size = Size(w * 0.60f, h * 0.42f)
                )
                drawRoundRect(
                    color = mainColor,
                    topLeft = Offset(cx - w * 0.36f, cy - h * 0.02f),
                    size = Size(w * 0.72f, h * 0.28f),
                    cornerRadius = CornerRadius(w * 0.12f)
                )
                if (!isSilhouette) {
                    // Spikes on turtle shell
                    for (dx in listOf(-0.18f, -0.06f, 0.06f, 0.18f)) {
                        drawLine(
                            color = Color(0xFFFDE047),
                            start = Offset(cx + w * dx, cy - h * 0.14f),
                            end = Offset(cx + w * dx, cy - h * 0.28f),
                            strokeWidth = w * 0.028f,
                            cap = StrokeCap.Round
                        )
                    }
                }
            }

            MonsterType.HIST_CROWN_SPIRIT -> {
                // Floating golden spirit body + Silla tree-shaped golden crown
                drawCircle(mainColor, w * 0.26f, Offset(cx, cy + h * 0.04f))
                val crown = pathPool.next {
                    moveTo(cx - w * 0.22f, cy - h * 0.16f)
                    lineTo(cx - w * 0.26f, cy - h * 0.38f)
                    lineTo(cx - w * 0.10f, cy - h * 0.24f)
                    lineTo(cx, cy - h * 0.42f)
                    lineTo(cx + w * 0.10f, cy - h * 0.24f)
                    lineTo(cx + w * 0.26f, cy - h * 0.38f)
                    lineTo(cx + w * 0.22f, cy - h * 0.16f)
                    close()
                }
                drawPath(crown, Color(0xFFFACC15))
                if (!isSilhouette) {
                    // Jade ornaments (곡옥)
                    drawCircle(accentColor, w * 0.045f, Offset(cx - w * 0.14f, cy - h * 0.25f))
                    drawCircle(accentColor, w * 0.045f, Offset(cx + w * 0.14f, cy - h * 0.25f))
                }
            }

            MonsterType.HIST_BELL_GOLEM -> {
                // Traditional Korean bronze bell silhouette
                val bell = pathPool.next {
                    moveTo(cx - w * 0.20f, cy - h * 0.26f)
                    quadraticTo(cx, cy - h * 0.34f, cx + w * 0.20f, cy - h * 0.26f)
                    lineTo(cx + w * 0.32f, cy + h * 0.26f)
                    lineTo(cx - w * 0.32f, cy + h * 0.26f)
                    close()
                }
                drawPath(bell, mainColor)
                drawCircle(accentColor, w * 0.07f, Offset(cx, cy - h * 0.32f))
                if (!isSilhouette) {
                    drawLine(accentColor, Offset(cx - w * 0.28f, cy + h * 0.18f), Offset(cx + w * 0.28f, cy + h * 0.18f), strokeWidth = w * 0.03f)
                }
            }

            MonsterType.HIST_CELADON_CAT -> {
                // Jade celadon vase body + cute cat ears
                val leftEar = pathPool.next {
                    moveTo(cx - w * 0.20f, cy - h * 0.16f)
                    lineTo(cx - w * 0.26f, cy - h * 0.34f)
                    lineTo(cx - w * 0.06f, cy - h * 0.22f)
                    close()
                }
                val rightEar = pathPool.next {
                    moveTo(cx + w * 0.20f, cy - h * 0.16f)
                    lineTo(cx + w * 0.26f, cy - h * 0.34f)
                    lineTo(cx + w * 0.06f, cy - h * 0.22f)
                    close()
                }
                drawPath(leftEar, mainColor)
                drawPath(rightEar, mainColor)
                drawOval(mainColor, Offset(cx - w * 0.26f, cy - h * 0.22f), Size(w * 0.52f, h * 0.50f))
                if (!isSilhouette) {
                    drawOval(accentColor.copy(alpha = 0.55f), Offset(cx - w * 0.18f, cy - h * 0.10f), Size(w * 0.12f, h * 0.18f))
                }
            }

            MonsterType.HIST_SUNDIAL_BOT -> {
                // Hemispherical sundial bowl + golden gnomon needle
                drawArc(
                    color = mainColor,
                    startAngle = 0f,
                    sweepAngle = 180f,
                    useCenter = true,
                    topLeft = Offset(cx - w * 0.34f, cy - h * 0.16f),
                    size = Size(w * 0.68f, h * 0.46f)
                )
                drawOval(accentColor, Offset(cx - w * 0.34f, cy - h * 0.12f), Size(w * 0.68f, h * 0.14f))
                if (!isSilhouette) {
                    drawLine(
                        color = Color(0xFFF59E0B),
                        start = Offset(cx, cy - h * 0.05f),
                        end = Offset(cx + w * 0.12f, cy - h * 0.34f),
                        strokeWidth = w * 0.035f,
                        cap = StrokeCap.Round
                    )
                }
            }

            MonsterType.BOSS_KING_SEJONG_GUARD, MonsterType.BOSS_TIME_CHRONICLE -> {
                // Majestic royal dragon / chronicle king with radiant halo & crown
                if (!isSilhouette) {
                    drawCircle(accentColor.copy(alpha = 0.25f), w * 0.38f, Offset(cx, cy))
                }
                drawCircle(mainColor, w * 0.30f, Offset(cx, cy + h * 0.02f))
                val royalCrown = pathPool.next {
                    moveTo(cx - w * 0.22f, cy - h * 0.20f)
                    lineTo(cx - w * 0.28f, cy - h * 0.40f)
                    lineTo(cx - w * 0.10f, cy - h * 0.28f)
                    lineTo(cx, cy - h * 0.44f)
                    lineTo(cx + w * 0.10f, cy - h * 0.28f)
                    lineTo(cx + w * 0.28f, cy - h * 0.40f)
                    lineTo(cx + w * 0.22f, cy - h * 0.20f)
                    close()
                }
                drawPath(royalCrown, accentColor)
            }

            MonsterType.KOR_HANGUL_SLIME -> {
                // Bouncy pink jelly blob with floating sparkle dots
                drawOval(mainColor, Offset(cx - w * 0.32f, cy - h * 0.16f), Size(w * 0.64f, h * 0.44f))
                if (!isSilhouette) {
                    drawOval(accentColor, Offset(cx - w * 0.20f, cy - h * 0.08f), Size(w * 0.14f, h * 0.09f))
                    drawCircle(Color(0xFFFDE047), w * 0.045f, Offset(cx + w * 0.24f, cy - h * 0.24f))
                }
            }

            MonsterType.KOR_BOOK_FAIRY -> {
                // Open storybook wings + glowing fairy core
                drawRoundRect(accentColor, Offset(cx - w * 0.38f, cy - h * 0.18f), Size(w * 0.34f, h * 0.38f), CornerRadius(w * 0.06f))
                drawRoundRect(accentColor, Offset(cx + w * 0.04f, cy - h * 0.18f), Size(w * 0.34f, h * 0.38f), CornerRadius(w * 0.06f))
                drawCircle(mainColor, w * 0.24f, Offset(cx, cy))
            }

            MonsterType.KOR_PROVERB_OWL -> {
                // Wise owl with ear tufts + scholarly crest
                drawOval(mainColor, Offset(cx - w * 0.28f, cy - h * 0.22f), Size(w * 0.56f, h * 0.52f))
                drawCircle(accentColor, w * 0.14f, Offset(cx, cy + h * 0.12f))
                drawCircle(mainColor, w * 0.08f, Offset(cx - w * 0.20f, cy - h * 0.22f))
                drawCircle(mainColor, w * 0.08f, Offset(cx + w * 0.20f, cy - h * 0.22f))
            }

            MonsterType.KOR_PENCIL_FOX, MonsterType.CAP_AURORA_WOLF -> {
                // Pointed fox/wolf ears + sleek face
                val earL = pathPool.next {
                    moveTo(cx - w * 0.24f, cy - h * 0.08f)
                    lineTo(cx - w * 0.32f, cy - h * 0.38f)
                    lineTo(cx - w * 0.06f, cy - h * 0.20f)
                    close()
                }
                val earR = pathPool.next {
                    moveTo(cx + w * 0.24f, cy - h * 0.08f)
                    lineTo(cx + w * 0.32f, cy - h * 0.38f)
                    lineTo(cx + w * 0.06f, cy - h * 0.20f)
                    close()
                }
                drawPath(earL, mainColor)
                drawPath(earR, mainColor)
                drawCircle(mainColor, w * 0.27f, Offset(cx, cy + h * 0.02f))
                if (!isSilhouette) {
                    drawOval(accentColor, Offset(cx - w * 0.18f, cy + h * 0.06f), Size(w * 0.36f, h * 0.18f))
                }
            }

            MonsterType.KOR_INK_RABBIT -> {
                // Tall ink-dipped rabbit ears + cute round body
                drawOval(mainColor, Offset(cx - w * 0.22f, cy - h * 0.44f), Size(w * 0.15f, h * 0.34f))
                drawOval(mainColor, Offset(cx + w * 0.07f, cy - h * 0.44f), Size(w * 0.15f, h * 0.34f))
                drawCircle(mainColor, w * 0.27f, Offset(cx, cy + h * 0.02f))
            }

            MonsterType.MATH_CUBE_GOLEM -> {
                // Geometric glowing cube golem
                drawRoundRect(mainColor, Offset(cx - w * 0.28f, cy - h * 0.24f), Size(w * 0.56f, h * 0.52f), CornerRadius(w * 0.08f))
                if (!isSilhouette) {
                    drawRoundRect(accentColor, Offset(cx - w * 0.20f, cy - h * 0.16f), Size(w * 0.40f, h * 0.36f), CornerRadius(w * 0.06f), style = Stroke(width = w * 0.03f))
                }
            }

            MonsterType.SCI_DNA_SPIRIT -> {
                // Glowing double-helix energy orb
                drawCircle(mainColor, w * 0.27f, Offset(cx, cy))
                if (!isSilhouette) {
                    drawArc(accentColor, 0f, 180f, false, Offset(cx - w * 0.34f, cy - h * 0.24f), Size(w * 0.68f, h * 0.24f), style = Stroke(width = w * 0.04f))
                    drawArc(accentColor, 180f, 180f, false, Offset(cx - w * 0.34f, cy + h * 0.02f), Size(w * 0.68f, h * 0.24f), style = Stroke(width = w * 0.04f))
                }
            }

            MonsterType.ENG_CROWN_DRAGON, MonsterType.BOSS_STORY_DRAGON -> {
                // Dragon wings + crowned head
                val wingL = pathPool.next {
                    moveTo(cx - w * 0.22f, cy)
                    lineTo(cx - w * 0.44f, cy - h * 0.24f)
                    lineTo(cx - w * 0.36f, cy + h * 0.14f)
                    close()
                }
                val wingR = pathPool.next {
                    moveTo(cx + w * 0.22f, cy)
                    lineTo(cx + w * 0.44f, cy - h * 0.24f)
                    lineTo(cx + w * 0.36f, cy + h * 0.14f)
                    close()
                }
                drawPath(wingL, accentColor)
                drawPath(wingR, accentColor)
                drawCircle(mainColor, w * 0.28f, Offset(cx, cy + h * 0.02f))
                if (monster.isBoss) {
                    drawCircle(accentColor, w * 0.08f, Offset(cx, cy - h * 0.30f))
                }
            }

            MonsterType.HANJA_TIGER_SAGE -> {
                // Striped tiger sage with round ears
                drawCircle(mainColor, w * 0.10f, Offset(cx - w * 0.22f, cy - h * 0.20f))
                drawCircle(mainColor, w * 0.10f, Offset(cx + w * 0.22f, cy - h * 0.20f))
                drawCircle(mainColor, w * 0.28f, Offset(cx, cy + h * 0.02f))
                if (!isSilhouette) {
                    drawLine(accentColor, Offset(cx, cy - h * 0.22f), Offset(cx, cy - h * 0.10f), strokeWidth = w * 0.035f, cap = StrokeCap.Round)
                    drawLine(accentColor, Offset(cx - w * 0.10f, cy - h * 0.20f), Offset(cx - w * 0.08f, cy - h * 0.11f), strokeWidth = w * 0.03f, cap = StrokeCap.Round)
                    drawLine(accentColor, Offset(cx + w * 0.10f, cy - h * 0.20f), Offset(cx + w * 0.08f, cy - h * 0.11f), strokeWidth = w * 0.03f, cap = StrokeCap.Round)
                }
            }

            MonsterType.ANI_PHOENIX_BIRD, MonsterType.BOSS_HANGUL_PHOENIX -> {
                // Radiant phoenix wings + feathered crest
                drawOval(accentColor, Offset(cx - w * 0.44f, cy - h * 0.16f), Size(w * 0.88f, h * 0.30f))
                drawCircle(mainColor, w * 0.27f, Offset(cx, cy + h * 0.02f))
                if (!isSilhouette) {
                    drawCircle(Color(0xFFFDE047), w * 0.06f, Offset(cx, cy - h * 0.28f))
                }
            }

            MonsterType.IDIOM_SCROLL_TURTLE -> {
                // Jade turtle shell + golden scroll strapped on top
                drawRoundRect(accentColor, Offset(cx - w * 0.32f, cy - h * 0.32f), Size(w * 0.64f, h * 0.16f), CornerRadius(w * 0.08f))
                drawOval(mainColor, Offset(cx - w * 0.32f, cy - h * 0.16f), Size(w * 0.64f, h * 0.44f))
            }

            MonsterType.IDIOM_MAGPIE_MESSENGER -> {
                // Black & white magpie with spread wings + scroll beak
                drawOval(mainColor, Offset(cx - w * 0.40f, cy - h * 0.10f), Size(w * 0.80f, h * 0.26f))
                drawCircle(mainColor, w * 0.26f, Offset(cx, cy))
                if (!isSilhouette) {
                    drawOval(accentColor, Offset(cx - w * 0.18f, cy + h * 0.05f), Size(w * 0.36f, h * 0.20f))
                }
            }

            MonsterType.IDIOM_FAN_CRANE -> {
                // Scholarly white crane with folding fan halo + red crown spot
                drawArc(
                    color = Color(0xFFFDE68A),
                    startAngle = 200f,
                    sweepAngle = 140f,
                    useCenter = true,
                    topLeft = Offset(cx - w * 0.42f, cy - h * 0.38f),
                    size = Size(w * 0.84f, h * 0.60f)
                )
                drawCircle(mainColor, w * 0.26f, Offset(cx, cy + h * 0.04f))
                if (!isSilhouette) {
                    drawCircle(accentColor, w * 0.06f, Offset(cx, cy - h * 0.22f))
                }
            }

            MonsterType.IDIOM_BRUSH_SQUIRREL -> {
                // Fluffy squirrel tail + chubby cheeks + tiny round ears
                drawOval(mainColor, Offset(cx + w * 0.10f, cy - h * 0.28f), Size(w * 0.30f, h * 0.46f))
                drawCircle(mainColor, w * 0.09f, Offset(cx - w * 0.20f, cy - h * 0.20f))
                drawCircle(mainColor, w * 0.09f, Offset(cx + w * 0.14f, cy - h * 0.20f))
                drawCircle(mainColor, w * 0.26f, Offset(cx - w * 0.02f, cy + h * 0.02f))
                if (!isSilhouette) {
                    drawOval(accentColor, Offset(cx - w * 0.20f, cy + h * 0.05f), Size(w * 0.36f, h * 0.18f))
                }
            }

            MonsterType.IDIOM_JADE_FOX -> {
                // Mystical jade fox ears + glowing crescent mark
                val earL = pathPool.next {
                    moveTo(cx - w * 0.24f, cy - h * 0.08f)
                    lineTo(cx - w * 0.34f, cy - h * 0.40f)
                    lineTo(cx - w * 0.06f, cy - h * 0.22f)
                    close()
                }
                val earR = pathPool.next {
                    moveTo(cx + w * 0.24f, cy - h * 0.08f)
                    lineTo(cx + w * 0.34f, cy - h * 0.40f)
                    lineTo(cx + w * 0.06f, cy - h * 0.22f)
                    close()
                }
                drawPath(earL, mainColor)
                drawPath(earR, mainColor)
                drawCircle(mainColor, w * 0.27f, Offset(cx, cy + h * 0.02f))
                if (!isSilhouette) {
                    drawCircle(accentColor, w * 0.055f, Offset(cx, cy - h * 0.14f))
                }
            }

            MonsterType.BOSS_PROVERB_TIGER, MonsterType.BOSS_IDIOM_KIRIN -> {
                // Majestic Boss Tiger / Golden Kirin with radiant aura & royal crown
                if (!isSilhouette) {
                    drawCircle(accentColor.copy(alpha = 0.28f), w * 0.40f, Offset(cx, cy))
                }
                drawCircle(mainColor, w * 0.11f, Offset(cx - w * 0.24f, cy - h * 0.22f))
                drawCircle(mainColor, w * 0.11f, Offset(cx + w * 0.24f, cy - h * 0.22f))
                drawCircle(mainColor, w * 0.30f, Offset(cx, cy + h * 0.02f))
                val crown = pathPool.next {
                    moveTo(cx - w * 0.20f, cy - h * 0.22f)
                    lineTo(cx - w * 0.26f, cy - h * 0.42f)
                    lineTo(cx, cy - h * 0.32f)
                    lineTo(cx + w * 0.26f, cy - h * 0.42f)
                    lineTo(cx + w * 0.20f, cy - h * 0.22f)
                    close()
                }
                drawPath(crown, Color(0xFFFACC15))
            }

            // 사회·경제 몬스터 6종
            MonsterType.SOC_COMPASS_SLIME -> {
                drawCircle(mainColor, w * 0.30f, Offset(cx, cy + h * 0.03f))
                drawCircle(accentColor, w * 0.22f, Offset(cx, cy + h * 0.03f), style = Stroke(width = w * 0.03f))
                drawLine(Color(0xFFEF4444), Offset(cx, cy - h * 0.25f), Offset(cx, cy - h * 0.07f), strokeWidth = w * 0.04f, cap = StrokeCap.Round)
            }

            MonsterType.SOC_MAP_FOX -> {
                drawCircle(mainColor, w * 0.28f, Offset(cx, cy + h * 0.03f))
                val earL = pathPool.next { moveTo(cx - w * 0.24f, cy - h * 0.08f); lineTo(cx - w * 0.28f, cy - h * 0.34f); lineTo(cx - w * 0.06f, cy - h * 0.20f); close() }
                val earR = pathPool.next { moveTo(cx + w * 0.24f, cy - h * 0.08f); lineTo(cx + w * 0.28f, cy - h * 0.34f); lineTo(cx + w * 0.06f, cy - h * 0.20f); close() }
                drawPath(earL, mainColor); drawPath(earR, mainColor)
                drawRoundRect(accentColor, Offset(cx - w * 0.16f, cy + h * 0.18f), Size(w * 0.32f, h * 0.12f), CornerRadius(w * 0.03f))
            }

            MonsterType.SOC_COIN_GOLEM -> {
                drawCircle(mainColor, w * 0.31f, Offset(cx, cy + h * 0.02f))
                drawCircle(accentColor, w * 0.24f, Offset(cx, cy + h * 0.02f), style = Stroke(width = w * 0.04f))
                drawRoundRect(mainColor, Offset(cx - w * 0.38f, cy - h * 0.04f), Size(w * 0.10f, h * 0.18f), CornerRadius(w * 0.04f))
                drawRoundRect(mainColor, Offset(cx + w * 0.28f, cy - h * 0.04f), Size(w * 0.10f, h * 0.18f), CornerRadius(w * 0.04f))
            }

            MonsterType.SOC_SCALE_OWL -> {
                drawCircle(mainColor, w * 0.28f, Offset(cx, cy + h * 0.04f))
                drawLine(Color(0xFFFACC15), Offset(cx - w * 0.30f, cy - h * 0.22f), Offset(cx + w * 0.30f, cy - h * 0.22f), strokeWidth = w * 0.035f, cap = StrokeCap.Round)
                drawCircle(Color(0xFFFACC15), w * 0.06f, Offset(cx - w * 0.28f, cy - h * 0.14f))
                drawCircle(Color(0xFFFACC15), w * 0.06f, Offset(cx + w * 0.28f, cy - h * 0.14f))
            }

            MonsterType.BOSS_GLOBE_GOVERNOR, MonsterType.BOSS_ECONOMY_DRAGON -> {
                if (!isSilhouette) {
                    drawCircle(accentColor.copy(alpha = 0.28f), w * 0.42f, Offset(cx, cy))
                }
                drawCircle(mainColor, w * 0.32f, Offset(cx, cy + h * 0.03f))
                drawOval(accentColor, Offset(cx - w * 0.22f, cy - h * 0.10f), Size(w * 0.16f, h * 0.12f))
                drawOval(accentColor, Offset(cx + w * 0.08f, cy + h * 0.06f), Size(w * 0.14f, h * 0.10f))
                val crown = pathPool.next {
                    moveTo(cx - w * 0.20f, cy - h * 0.24f); lineTo(cx - w * 0.26f, cy - h * 0.42f); lineTo(cx, cy - h * 0.32f); lineTo(cx + w * 0.26f, cy - h * 0.42f); lineTo(cx + w * 0.20f, cy - h * 0.24f); close()
                }
                drawPath(crown, Color(0xFFFACC15))
            }

            // 음악·미술 몬스터 6종
            MonsterType.ART_PALETTE_SLIME -> {
                drawOval(mainColor, Offset(cx - w * 0.34f, cy - h * 0.22f), Size(w * 0.68f, h * 0.52f))
                if (!isSilhouette) {
                    drawCircle(Color(0xFFEF4444), w * 0.055f, Offset(cx - w * 0.18f, cy - h * 0.10f))
                    drawCircle(Color(0xFFFACC15), w * 0.055f, Offset(cx, cy - h * 0.14f))
                    drawCircle(Color(0xFF38BDF8), w * 0.055f, Offset(cx + w * 0.18f, cy - h * 0.10f))
                }
            }

            MonsterType.ART_NOTE_SPRITE -> {
                drawCircle(mainColor, w * 0.26f, Offset(cx - w * 0.04f, cy + h * 0.06f))
                drawLine(mainColor, Offset(cx + w * 0.18f, cy + h * 0.04f), Offset(cx + w * 0.18f, cy - h * 0.34f), strokeWidth = w * 0.055f, cap = StrokeCap.Round)
                drawLine(accentColor, Offset(cx + w * 0.18f, cy - h * 0.34f), Offset(cx + w * 0.34f, cy - h * 0.24f), strokeWidth = w * 0.055f, cap = StrokeCap.Round)
            }

            MonsterType.ART_BRUSH_CAT -> {
                drawCircle(mainColor, w * 0.27f, Offset(cx, cy + h * 0.04f))
                drawOval(Color(0xFFBE123C), Offset(cx - w * 0.24f, cy - h * 0.30f), Size(w * 0.48f, h * 0.16f))
                drawLine(Color(0xFF78350F), Offset(cx + w * 0.26f, cy + h * 0.22f), Offset(cx + w * 0.36f, cy - h * 0.16f), strokeWidth = w * 0.045f, cap = StrokeCap.Round)
            }

            MonsterType.ART_JANGGU_BEAR -> {
                drawCircle(mainColor, w * 0.10f, Offset(cx - w * 0.22f, cy - h * 0.22f))
                drawCircle(mainColor, w * 0.10f, Offset(cx + w * 0.22f, cy - h * 0.22f))
                drawCircle(mainColor, w * 0.28f, Offset(cx, cy + h * 0.02f))
                drawRoundRect(Color(0xFFDC2626), Offset(cx - w * 0.22f, cy + h * 0.20f), Size(w * 0.44f, h * 0.12f), CornerRadius(w * 0.04f))
            }

            MonsterType.BOSS_SYMPHONY_OWL, MonsterType.BOSS_MASTERPIECE_PHOENIX -> {
                if (!isSilhouette) {
                    drawCircle(accentColor.copy(alpha = 0.30f), w * 0.42f, Offset(cx, cy))
                }
                val wingL = pathPool.next { moveTo(cx - w * 0.22f, cy); lineTo(cx - w * 0.44f, cy - h * 0.22f); lineTo(cx - w * 0.36f, cy + h * 0.16f); close() }
                val wingR = pathPool.next { moveTo(cx + w * 0.22f, cy); lineTo(cx + w * 0.44f, cy - h * 0.22f); lineTo(cx + w * 0.36f, cy + h * 0.16f); close() }
                drawPath(wingL, accentColor); drawPath(wingR, accentColor)
                drawCircle(mainColor, w * 0.29f, Offset(cx, cy + h * 0.02f))
                drawCircle(Color(0xFFFACC15), w * 0.07f, Offset(cx, cy - h * 0.30f))
            }

            // 도덕·실과·코딩 몬스터 6종
            MonsterType.TECH_CODE_BOT -> {
                drawRoundRect(mainColor, Offset(cx - w * 0.28f, cy - h * 0.22f), Size(w * 0.56f, h * 0.50f), CornerRadius(w * 0.10f))
                drawLine(accentColor, Offset(cx, cy - h * 0.22f), Offset(cx, cy - h * 0.36f), strokeWidth = w * 0.04f, cap = StrokeCap.Round)
                drawCircle(Color(0xFFFACC15), w * 0.055f, Offset(cx, cy - h * 0.38f))
            }

            MonsterType.TECH_HEART_FAIRY -> {
                drawCircle(mainColor, w * 0.20f, Offset(cx - w * 0.12f, cy - h * 0.04f))
                drawCircle(mainColor, w * 0.20f, Offset(cx + w * 0.12f, cy - h * 0.04f))
                val heartTip = pathPool.next {
                    moveTo(cx - w * 0.30f, cy + h * 0.04f)
                    lineTo(cx, cy + h * 0.32f)
                    lineTo(cx + w * 0.30f, cy + h * 0.04f)
                    close()
                }
                drawPath(heartTip, mainColor)
            }

            MonsterType.TECH_TRAFFIC_TURTLE -> {
                drawArc(mainColor, 180f, 180f, true, Offset(cx - w * 0.34f, cy - h * 0.24f), Size(w * 0.68f, h * 0.54f))
                if (!isSilhouette) {
                    drawCircle(Color(0xFFEF4444), w * 0.045f, Offset(cx - w * 0.14f, cy - h * 0.12f))
                    drawCircle(Color(0xFFFACC15), w * 0.045f, Offset(cx, cy - h * 0.15f))
                    drawCircle(Color(0xFF22C55E), w * 0.045f, Offset(cx + w * 0.14f, cy - h * 0.12f))
                }
                drawRoundRect(accentColor, Offset(cx - w * 0.36f, cy + h * 0.02f), Size(w * 0.72f, h * 0.16f), CornerRadius(w * 0.06f))
            }

            MonsterType.TECH_SPROUT_BUNNY -> {
                drawOval(mainColor, Offset(cx - w * 0.22f, cy - h * 0.38f), Size(w * 0.14f, h * 0.28f))
                drawOval(mainColor, Offset(cx + w * 0.08f, cy - h * 0.38f), Size(w * 0.14f, h * 0.28f))
                drawCircle(mainColor, w * 0.28f, Offset(cx, cy + h * 0.04f))
                drawCircle(Color(0xFF22C55E), w * 0.07f, Offset(cx, cy - h * 0.26f))
            }

            MonsterType.BOSS_AI_TITAN, MonsterType.BOSS_CITIZEN_DRAGON -> {
                if (!isSilhouette) {
                    drawCircle(accentColor.copy(alpha = 0.30f), w * 0.42f, Offset(cx, cy))
                }
                drawRoundRect(mainColor, Offset(cx - w * 0.32f, cy - h * 0.24f), Size(w * 0.64f, h * 0.54f), CornerRadius(w * 0.14f))
                drawRoundRect(accentColor, Offset(cx - w * 0.22f, cy - h * 0.06f), Size(w * 0.44f, h * 0.14f), CornerRadius(w * 0.05f))
                val crown = pathPool.next {
                    moveTo(cx - w * 0.20f, cy - h * 0.24f); lineTo(cx - w * 0.26f, cy - h * 0.42f); lineTo(cx, cy - h * 0.32f); lineTo(cx + w * 0.26f, cy - h * 0.42f); lineTo(cx + w * 0.20f, cy - h * 0.24f); close()
                }
                drawPath(crown, Color(0xFFFACC15))
            }

            else -> {
                // Goblin, Star Owl, Lava Turtle, Boss Math Lord, Eng Word Owl
                drawCircle(
                    color = mainColor,
                    radius = w * 0.28f,
                    center = Offset(cx, cy + h * 0.02f)
                )
                drawCircle(accentColor, w * 0.09f, Offset(cx - w * 0.24f, cy - h * 0.14f))
                drawCircle(accentColor, w * 0.09f, Offset(cx + w * 0.24f, cy - h * 0.14f))
                if (monster.isBoss) {
                    val crown = pathPool.next {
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
            val mouthPath = pathPool.next {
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

        } // end withTransform

        // Dynamic impact / attack / tap FX burst around monster!
        val fp = fxProgress.value
        if (fp > 0f && fp < 1f) {
            val alpha = (1f - fp).coerceIn(0f, 1f)
            val fxColor = when (activeFxColor) {
                0 -> Color(0xFFFACC15) // Hit impact gold
                1 -> Color(0xFFEF4444) // Attack lunge red
                else -> Color(0xFFA855F7) // Tap reaction violet
            }
            drawCircle(
                color = fxColor.copy(alpha = alpha * 0.72f),
                radius = w * (0.24f + fp * 0.26f),
                center = Offset(w / 2f, h * 0.50f),
                style = Stroke(width = w * 0.032f)
            )
            for (i in 0 until 8) {
                val angle = (i * 45.0 + fp * 40.0) * Math.PI / 180.0
                val dist = w * (0.18f + fp * 0.30f)
                drawCircle(
                    color = (if (i % 2 == 0) fxColor else Color.White).copy(alpha = alpha),
                    radius = w * 0.032f * (1f - fp * 0.35f),
                    center = Offset(
                        w / 2f + (cos(angle) * dist).toFloat(),
                        h * 0.50f + (sin(angle) * dist).toFloat()
                    )
                )
            }
        }
    }
}
