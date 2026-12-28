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
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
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
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

object HeroReactions {
    const val COUNT = 24

    private val reactionLines: List<Pair<String, String>> = listOf(
        "⚡ 깜짝 점프!" to "앗! 깜짝이야! 방금 엄청 놀랐어!",
        "🤸 360° 공중제비!" to "빙글~ 공중제비 대성공! 멋지지?",
        "💃 흥겨운 댄스!" to "둠칫 두둠칫~ 신나게 춤춰 볼까?",
        "🚀 로켓 발사!" to "3, 2, 1 발사~! 우주 끝까지 날아가자!",
        "🦸 슈퍼 히어로 팡파레!" to "빠밤! 정의의 용사가 여기 왔다!",
        "💖 하트 뿅뿅 애교!" to "하트 뿅뿅~ 오늘도 나랑 같이 공부해줘!",
        "✨ 별빛 마법 쇼!" to "반짝반짝 별빛 마법이 쏟아진다~!",
        "😳 부끄부끄 모션!" to "에헤헤~ 자꾸 누르면 부끄럽단 말이야!",
        "🙆 기지개 쭉쭉!" to "으쌰~ 기지개 쭉 피고 힘내자!",
        "⚡ 번개 대시!" to "슈웅~! 빛보다 빠른 번개 대시!",
        "😴 하품 꾸벅꾸벅!" to "하암~ 살짝 졸리지만 퀴즈 풀면 잠이 확 깨!",
        "🦁 용사의 포효!" to "어흥!! 어떤 몬스터든 다 덤벼라!",
        "😉 윙크 찡긋!" to "찡긋~ 나만의 비밀 응원 윙크야!",
        "🌪️ 720° 팽이 회전!" to "슈루루룩! 어지러울 만큼 초고속 회전!",
        "🎆 폭죽 팡팡 축제!" to "팡팡팡! 우리 공부는 매일매일이 축제야!",
        "🌈 무지개 점프!" to "도레미파솔라시도~ 무지개 다리를 건너자!",
        "🥷 닌자 분신술!" to "펑! 사라졌다가 짠! 닌자 분신술 성공!",
        "🌙 달빛 세레나데!" to "은은한 달빛 아래서 우아하게 한 바퀴~",
        "🔋 파워업 충전!" to "우오오! 공부 에너지 100% 풀충전 완료!",
        "🎵 재잘재잘 노래!" to "랄랄라~ 기분 좋은 노래가 절로 나와!",
        "👑 황금 왕관 행진!" to "척척척! 오늘의 공부 챔피언 행진이다!",
        "🪐 우주 무중력 둥실!" to "둥실둥실~ 우주 유영 기분 최고야!",
        "🎧 리듬 비트박스!" to "북치기 박치기! 비트에 몸을 맡겨봐!",
        "💡 천재 유레카!" to "띠링! 엄청난 아이디어가 번뜩 떠올랐어!"
    )

    fun message(index: Int, hero: HeroCharacter): String {
        val safeIdx = ((index % COUNT) + COUNT) % COUNT
        val (title, speech) = reactionLines[safeIdx]
        return "$title  $speech (${hero.subtitle})"
    }

    fun shortMessage(index: Int): String {
        val safeIdx = ((index % COUNT) + COUNT) % COUNT
        val (title, speech) = reactionLines[safeIdx]
        return "$title $speech"
    }

    fun nextRandom(current: Int): Int {
        val candidate = kotlin.random.Random.nextInt(COUNT - 1)
        return if (candidate >= current) candidate + 1 else candidate
    }
}

private val SURPRISED_REACTION_TYPES = setOf(0, 3, 9, 11, 13, 16, 23)
private val RAINBOW_CAPE_COLORS = listOf(
    Color(0xFFEF4444), Color(0xFFF97316), Color(0xFFFACC15),
    Color(0xFF22C55E), Color(0xFF38BDF8), Color(0xFFA855F7)
)
private val RAINBOW_DYE_COLORS = listOf(
    Color(0xFFEF4444), Color(0xFFFACC15), Color(0xFF22C55E),
    Color(0xFF38BDF8), Color(0xFFA855F7), Color(0xFFEF4444)
)
private val RAINBOW_ARC_COLORS = listOf(
    Color(0xFFEF4444), Color(0xFFF97316), Color(0xFFFACC15),
    Color(0xFF22C55E), Color(0xFF38BDF8), Color(0xFF6366F1), Color(0xFFA855F7)
)
private val CONFETTI_COLORS = listOf(
    Color(0xFFEF4444), Color(0xFFFACC15), Color(0xFF22C55E),
    Color(0xFF38BDF8), Color(0xFFA855F7), Color(0xFFEC4899)
)
private val HEART_FX_COLORS = listOf(Color(0xFFEC4899), Color(0xFFF43F5E), Color(0xFFF472B6))
private val BLOOM_COLORS = listOf(
    Color(0xFFF472B6), Color(0xFFFACC15), Color(0xFF38BDF8),
    Color(0xFFA855F7), Color(0xFFFB7185)
)
private val BEANIE_COLORS = listOf(Color(0xFFEC4899), Color(0xFFFACC15), Color(0xFF38BDF8))
private val TIARA_COLORS = listOf(Color(0xFF38BDF8), Color(0xFFA855F7), Color(0xFFEC4899))

/** Reuses native Skia Path objects across 60fps Canvas draw frames to avoid C++ heap churn. */
internal class CanvasPathPool(capacity: Int = 8) {
    private val paths = Array(capacity) { Path() }
    private var cursor = 0

    fun reset() {
        cursor = 0
    }

    fun next(block: Path.() -> Unit): Path {
        val p = paths[cursor % paths.size]
        cursor++
        p.reset()
        p.block()
        return p
    }
}

@Composable
fun HeroAvatar(
    hero: HeroCharacter,
    modifier: Modifier = Modifier,
    size: Dp = 84.dp,
    hat: HeroHat = HeroHat.NONE,
    faceAccessory: HeroFaceAccessory = HeroFaceAccessory.NONE,
    capeColor: HeroCapeColor = HeroCapeColor.GRAY,
    capeEnhanceLevel: Int = 0,
    weaponDyeColor: com.mathmonsterrpg.app.model.EquipmentDyeColor = com.mathmonsterrpg.app.model.EquipmentDyeColor.GRAY,
    shieldDyeColor: com.mathmonsterrpg.app.model.EquipmentDyeColor = com.mathmonsterrpg.app.model.EquipmentDyeColor.GRAY,
    necklaceDyeColor: com.mathmonsterrpg.app.model.EquipmentDyeColor = com.mathmonsterrpg.app.model.EquipmentDyeColor.GRAY,
    hatDyeColor: com.mathmonsterrpg.app.model.EquipmentDyeColor = com.mathmonsterrpg.app.model.EquipmentDyeColor.GRAY,
    equippedWeaponId: String = "wood_sword",
    equipEffectTrigger: Int = 0,
    surpriseTrigger: Int = 0,
    reactionType: Int = 0,
    isAttacking: Boolean = false,
    isHit: Boolean = false,
    isCrying: Boolean = false,
    isVictory: Boolean = false,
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
    val reactionOffsetX = remember { Animatable(0f) }
    val reactionScaleX = remember { Animatable(1f) }
    val reactionScaleY = remember { Animatable(1f) }
    val sparkleProgress = remember { Animatable(0f) }
    val reactionFxProgress = remember { Animatable(0f) }
    var activeReactionType by remember { mutableIntStateOf(0) }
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

    // 24 dynamic randomized character tap reactions with unique motion choreography & visual FX!
    LaunchedEffect(surpriseTrigger) {
        if (surpriseTrigger > 0) {
            val type = ((reactionType % HeroReactions.COUNT) + HeroReactions.COUNT) % HeroReactions.COUNT
            activeReactionType = type
            isSurprised = type in SURPRISED_REACTION_TYPES

            // Reset transform before starting new choreography
            equipRotation.snapTo(0f)
            reactionOffsetX.snapTo(0f)
            reactionScaleX.snapTo(1f)
            reactionScaleY.snapTo(1f)
            equipScale.snapTo(1f)
            equipJumpY.snapTo(0f)

            val fxJob = launch {
                reactionFxProgress.snapTo(0.01f)
                reactionFxProgress.animateTo(1f, animationSpec = tween(650))
                reactionFxProgress.snapTo(0f)
            }

            when (type) {
                0 -> { // 깜짝 점프 + 부들부들
                    equipScale.animateTo(1.22f, tween(75))
                    equipJumpY.animateTo(-30f, tween(95))
                    equipRotation.animateTo(-16f, tween(50))
                    equipRotation.animateTo(16f, tween(50))
                    equipRotation.animateTo(-10f, tween(45))
                    equipRotation.animateTo(10f, tween(45))
                    equipJumpY.animateTo(2f, tween(80))
                }
                1 -> { // 360° 공중제비 백플립
                    val j = launch {
                        equipJumpY.animateTo(-38f, tween(180))
                        equipJumpY.animateTo(0f, tween(200))
                    }
                    equipRotation.animateTo(360f, tween(380, easing = FastOutSlowInEasing))
                    j.join()
                    equipRotation.snapTo(0f)
                }
                2 -> { // 흥겨운 3박자 댄스
                    repeat(2) {
                        launch { reactionOffsetX.animateTo(-16f, tween(85)) }
                        equipRotation.animateTo(-14f, tween(85))
                        equipJumpY.animateTo(-14f, tween(65))
                        equipJumpY.animateTo(0f, tween(65))
                        launch { reactionOffsetX.animateTo(16f, tween(85)) }
                        equipRotation.animateTo(14f, tween(85))
                        equipJumpY.animateTo(-14f, tween(65))
                        equipJumpY.animateTo(0f, tween(65))
                    }
                }
                3 -> { // 로켓 발사 점프
                    reactionScaleX.animateTo(1.25f, tween(90))
                    reactionScaleY.animateTo(0.75f, tween(90))
                    launch { reactionScaleX.animateTo(0.84f, tween(130)) }
                    launch { reactionScaleY.animateTo(1.28f, tween(130)) }
                    equipJumpY.animateTo(-48f, tween(180, easing = FastOutSlowInEasing))
                    delay(110L)
                    equipJumpY.animateTo(4f, tween(140))
                }
                4 -> { // 슈퍼 히어로 팡파레 포즈
                    equipScale.animateTo(1.28f, tween(120))
                    equipJumpY.animateTo(-26f, tween(120))
                    equipRotation.animateTo(-12f, tween(80))
                    delay(140L)
                    equipRotation.animateTo(12f, tween(90))
                    delay(100L)
                }
                5 -> { // 하트 뿅뿅 애교 흔들기
                    equipScale.animateTo(1.14f, tween(90))
                    repeat(3) {
                        equipRotation.animateTo(-18f, tween(80))
                        equipJumpY.animateTo(-12f, tween(60))
                        equipRotation.animateTo(18f, tween(80))
                        equipJumpY.animateTo(0f, tween(60))
                    }
                }
                6 -> { // 별빛 마법 부유 회전
                    val j = launch {
                        equipJumpY.animateTo(-30f, tween(220))
                        equipJumpY.animateTo(-16f, tween(140))
                        equipJumpY.animateTo(0f, tween(180))
                    }
                    equipScale.animateTo(1.18f, tween(200))
                    equipRotation.animateTo(-360f, tween(520))
                    j.join()
                    equipRotation.snapTo(0f)
                }
                7 -> { // 부끄부끄 쑥스러움 좌우 까딱
                    reactionScaleX.animateTo(0.92f, tween(80))
                    reactionScaleY.animateTo(0.92f, tween(80))
                    repeat(3) {
                        reactionOffsetX.animateTo(-8f, tween(70))
                        equipRotation.animateTo(-10f, tween(60))
                        reactionOffsetX.animateTo(8f, tween(70))
                        equipRotation.animateTo(10f, tween(60))
                    }
                }
                8 -> { // 기지개 쭉쭉 스트레칭
                    launch { reactionScaleX.animateTo(0.82f, tween(200)) }
                    reactionScaleY.animateTo(1.30f, tween(200))
                    equipJumpY.animateTo(-14f, tween(160))
                    delay(120L)
                    launch { reactionScaleX.animateTo(1.14f, tween(110)) }
                    reactionScaleY.animateTo(0.88f, tween(110))
                }
                9 -> { // 번개 대시 지그재그 질주
                    equipRotation.animateTo(18f, tween(45))
                    reactionOffsetX.animateTo(28f, tween(65))
                    equipRotation.animateTo(-18f, tween(45))
                    reactionOffsetX.animateTo(-28f, tween(75))
                    equipRotation.animateTo(15f, tween(45))
                    reactionOffsetX.animateTo(20f, tween(65))
                    reactionOffsetX.animateTo(0f, tween(70))
                }
                10 -> { // 졸림 하품 꾸벅꾸벅
                    equipRotation.animateTo(14f, tween(160))
                    reactionScaleY.animateTo(0.86f, tween(140))
                    equipJumpY.animateTo(6f, tween(120))
                    delay(120L)
                    equipRotation.animateTo(-8f, tween(120))
                    reactionScaleY.animateTo(1.10f, tween(120))
                    equipJumpY.animateTo(-10f, tween(100))
                }
                11 -> { // 웅장한 용사의 포효 (확대+진동)
                    equipScale.animateTo(1.34f, tween(130))
                    equipJumpY.animateTo(-16f, tween(90))
                    repeat(4) {
                        reactionOffsetX.animateTo(if (it % 2 == 0) -7f else 7f, tween(40))
                    }
                    delay(90L)
                }
                12 -> { // 윙크 찡긋 통통 점프
                    equipRotation.animateTo(16f, tween(80))
                    equipJumpY.animateTo(-20f, tween(90))
                    equipScale.animateTo(1.16f, tween(90))
                    equipJumpY.animateTo(0f, tween(90))
                    equipRotation.animateTo(-8f, tween(80))
                }
                13 -> { // 720° 초고속 팽이 회전
                    val j = launch {
                        equipJumpY.animateTo(-28f, tween(180))
                        delay(160L)
                        equipJumpY.animateTo(0f, tween(140))
                    }
                    equipRotation.animateTo(720f, tween(480, easing = FastOutSlowInEasing))
                    j.join()
                    equipRotation.snapTo(0f)
                }
                14 -> { // 폭죽 팡팡 3단 점프
                    repeat(3) { idx ->
                        equipScale.animateTo(1.15f + idx * 0.04f, tween(65))
                        equipJumpY.animateTo(-22f - idx * 6f, tween(80))
                        equipRotation.animateTo(if (idx % 2 == 0) -14f else 14f, tween(60))
                        equipJumpY.animateTo(0f, tween(75))
                    }
                }
                15 -> { // 무지개 아치 점프
                    launch {
                        reactionOffsetX.animateTo(-24f, tween(110))
                        reactionOffsetX.animateTo(24f, tween(220))
                        reactionOffsetX.animateTo(0f, tween(120))
                    }
                    equipJumpY.animateTo(-36f, tween(180))
                    equipRotation.animateTo(20f, tween(120))
                    equipJumpY.animateTo(0f, tween(150))
                }
                16 -> { // 닌자 분신술 (순간 축소 -> 순간 이동 등장!)
                    equipScale.animateTo(0.25f, tween(90))
                    reactionOffsetX.snapTo(26f)
                    equipScale.animateTo(1.22f, tween(90))
                    delay(90L)
                    equipScale.animateTo(0.25f, tween(80))
                    reactionOffsetX.snapTo(-26f)
                    equipScale.animateTo(1.22f, tween(90))
                    delay(80L)
                    reactionOffsetX.animateTo(0f, tween(90))
                }
                17 -> { // 달빛 세레나데 우아한 스웨이
                    equipJumpY.animateTo(-18f, tween(160))
                    equipRotation.animateTo(-20f, tween(150))
                    equipRotation.animateTo(20f, tween(180))
                    equipRotation.animateTo(-10f, tween(120))
                    equipJumpY.animateTo(0f, tween(140))
                }
                18 -> { // 파워업 충전 젤리 펄스
                    repeat(3) {
                        launch { reactionScaleX.animateTo(1.24f, tween(70)) }
                        reactionScaleY.animateTo(0.80f, tween(70))
                        launch { reactionScaleX.animateTo(0.86f, tween(75)) }
                        reactionScaleY.animateTo(1.24f, tween(75))
                    }
                    equipJumpY.animateTo(-26f, tween(110))
                }
                19 -> { // 재잘재잘 리듬 홉
                    repeat(4) { idx ->
                        equipJumpY.animateTo(-16f, tween(60))
                        reactionOffsetX.animateTo(if (idx % 2 == 0) -10f else 10f, tween(60))
                        equipJumpY.animateTo(0f, tween(60))
                    }
                }
                20 -> { // 황금 왕관 행진
                    repeat(2) {
                        equipRotation.animateTo(-10f, tween(85))
                        equipJumpY.animateTo(-16f, tween(75))
                        equipScale.animateTo(1.16f, tween(75))
                        equipJumpY.animateTo(0f, tween(75))
                        equipRotation.animateTo(10f, tween(85))
                        equipJumpY.animateTo(-16f, tween(75))
                        equipJumpY.animateTo(0f, tween(75))
                    }
                }
                21 -> { // 우주 무중력 둥실 유영
                    launch {
                        reactionOffsetX.animateTo(-14f, tween(180))
                        reactionOffsetX.animateTo(14f, tween(200))
                        reactionOffsetX.animateTo(0f, tween(140))
                    }
                    equipJumpY.animateTo(-34f, tween(220))
                    equipRotation.animateTo(-25f, tween(160))
                    equipRotation.animateTo(22f, tween(160))
                    equipJumpY.animateTo(0f, tween(160))
                }
                22 -> { // 리듬 비트박스 바운스
                    repeat(3) {
                        equipScale.animateTo(1.22f, tween(55))
                        equipJumpY.animateTo(-10f, tween(55))
                        equipRotation.animateTo(if (it % 2 == 0) -12f else 12f, tween(55))
                        equipScale.animateTo(0.92f, tween(55))
                        equipJumpY.animateTo(4f, tween(55))
                    }
                }
                else -> { // 23: 천재 번뜩임 유레카!
                    equipJumpY.animateTo(-34f, tween(100))
                    equipScale.animateTo(1.26f, tween(100))
                    equipRotation.animateTo(-10f, tween(60))
                    equipRotation.animateTo(10f, tween(60))
                    equipRotation.animateTo(0f, tween(60))
                    delay(140L)
                }
            }

            // Smoothly settle back to neutral pose
            launch { equipScale.animateTo(1.0f, tween(90)) }
            launch { equipJumpY.animateTo(0f, tween(90)) }
            launch { equipRotation.animateTo(0f, tween(90)) }
            launch { reactionOffsetX.animateTo(0f, tween(90)) }
            launch { reactionScaleX.animateTo(1.0f, tween(90)) }
            launch { reactionScaleY.animateTo(1.0f, tween(90)) }
            fxJob.join()
            isSurprised = false
        }
    }

    val furColor = if (isHit) Color(0xFFFFCDD2) else Color(hero.primaryColorHex)
    val accentColor = Color(hero.accentColorHex)
    val secondaryColor = Color(hero.secondaryColorHex)
    val cape = Color(capeColor.colorHex)
    val combatOffsetX = remember { Animatable(0f) }
    val combatJumpY = remember { Animatable(0f) }
    val combatRotation = remember { Animatable(0f) }
    val tearFall = remember { Animatable(0f) }
    val victoryPhase = remember { Animatable(0f) }

    // Joyful continuous Victory Pose & Cheer Dance when defeating a monster!
    LaunchedEffect(isVictory) {
        if (isVictory) {
            val fxJob = launch {
                while (true) {
                    victoryPhase.snapTo(0f)
                    victoryPhase.animateTo(1f, tween(900))
                }
            }
            val danceJob = launch {
                while (true) {
                    launch { equipScale.animateTo(1.14f, tween(130)) }
                    combatJumpY.animateTo(-24f, tween(140, easing = FastOutSlowInEasing))
                    combatRotation.animateTo(-14f, tween(110))
                    combatJumpY.animateTo(0f, tween(130))
                    launch { equipScale.animateTo(1.0f, tween(100)) }
                    combatRotation.animateTo(0f, tween(90))
                    delay(80L)
                    launch { equipScale.animateTo(1.14f, tween(130)) }
                    combatJumpY.animateTo(-24f, tween(140, easing = FastOutSlowInEasing))
                    combatRotation.animateTo(14f, tween(110))
                    combatJumpY.animateTo(0f, tween(130))
                    launch { equipScale.animateTo(1.0f, tween(100)) }
                    combatRotation.animateTo(0f, tween(90))
                    delay(120L)
                }
            }
            try {
                fxJob.join()
                danceJob.join()
            } finally {
                fxJob.cancel()
                danceJob.cancel()
            }
        } else {
            victoryPhase.snapTo(0f)
        }
    }

    // Dynamic dash-slash forward when hero attacks a monster!
    LaunchedEffect(isAttacking) {
        if (isAttacking) {
            launch { combatJumpY.animateTo(-20f, tween(85)) }
            launch { combatRotation.animateTo(16f, tween(85)) }
            combatOffsetX.animateTo(32f, tween(105, easing = FastOutSlowInEasing))
            launch { combatJumpY.animateTo(2f, tween(90)) }
            launch { combatRotation.animateTo(-4f, tween(80)) }
            combatOffsetX.animateTo(0f, tween(130))
            launch { combatJumpY.animateTo(0f, tween(70)) }
            combatRotation.animateTo(0f, tween(70))
        }
    }

    // Dynamic recoil + shudder when hero takes damage!
    LaunchedEffect(isHit) {
        if (isHit) {
            launch { combatRotation.animateTo(-16f, tween(65)) }
            combatOffsetX.animateTo(-22f, tween(75))
            combatOffsetX.animateTo(-8f, tween(55))
            combatOffsetX.animateTo(-16f, tween(55))
            launch { combatRotation.animateTo(0f, tween(100)) }
            combatOffsetX.animateTo(0f, tween(100))
        }
    }

    // Continuous adorable crying / sobbing shudder & falling teardrops on stage failure!
    LaunchedEffect(isCrying) {
        if (isCrying) {
            val tearJob = launch {
                while (true) {
                    tearFall.snapTo(0f)
                    tearFall.animateTo(1f, tween(720))
                }
            }
            val sobJob = launch {
                while (true) {
                    combatJumpY.animateTo(8f, tween(220))
                    combatRotation.animateTo(-6f, tween(140))
                    combatRotation.animateTo(6f, tween(140))
                    combatJumpY.animateTo(3f, tween(180))
                    combatRotation.animateTo(-4f, tween(140))
                    combatRotation.animateTo(4f, tween(140))
                }
            }
            try {
                tearJob.join()
                sobJob.join()
            } finally {
                tearJob.cancel()
                sobJob.cancel()
            }
        } else {
            tearFall.snapTo(0f)
            combatJumpY.snapTo(0f)
            combatRotation.snapTo(0f)
        }
    }

    val pathPool = remember { CanvasPathPool() }

    Canvas(modifier = modifier.size(size)) {
        pathPool.reset()
        val w = this.size.width
        val h = this.size.height
        val cx = w / 2f + combatOffsetX.value + reactionOffsetX.value
        val cy = h * 0.58f + (if (isCrying) 0f else bounce) + equipJumpY.value + combatJumpY.value

        withTransform({
            rotate(degrees = equipRotation.value + combatRotation.value, pivot = Offset(cx, h * 0.54f))
            scale(
                scaleX = equipScale.value * reactionScaleX.value,
                scaleY = equipScale.value * reactionScaleY.value,
                pivot = Offset(cx, h * 0.54f)
            )
        }) {

        // Ground shadow
        drawOval(
            color = Color.Black.copy(alpha = 0.18f),
            topLeft = Offset(w * 0.24f, h * 0.87f),
            size = Size(w * 0.52f, h * 0.09f)
        )

        // Hero cape / scarf (supports Rainbow Prism gradient!)
        if (capeColor.isRainbow) {
            drawRoundRect(
                brush = Brush.horizontalGradient(
                    colors = RAINBOW_CAPE_COLORS,
                    startX = cx - w * 0.22f,
                    endX = cx + w * 0.22f
                ),
                topLeft = Offset(cx - w * 0.22f, cy + h * 0.14f),
                size = Size(w * 0.44f, h * 0.20f),
                cornerRadius = CornerRadius(w * 0.12f)
            )
        } else {
            drawRoundRect(
                color = cape,
                topLeft = Offset(cx - w * 0.22f, cy + h * 0.14f),
                size = Size(w * 0.44f, h * 0.20f),
                cornerRadius = CornerRadius(w * 0.12f)
            )
        }
        // Cape enhancement golden trim & aura
        if (capeEnhanceLevel > 0) {
            val auraAlpha = (0.35f + capeEnhanceLevel * 0.12f).coerceAtMost(0.95f)
            drawRoundRect(
                color = Color(0xFFFACC15).copy(alpha = auraAlpha),
                topLeft = Offset(cx - w * 0.22f, cy + h * 0.14f),
                size = Size(w * 0.44f, h * 0.20f),
                cornerRadius = CornerRadius(w * 0.12f),
                style = Stroke(width = w * (0.018f + capeEnhanceLevel * 0.004f))
            )
            if (capeEnhanceLevel >= 3) {
                drawCircle(Color(0xFFFDE047), w * 0.022f, Offset(cx - w * 0.16f, cy + h * 0.29f))
                drawCircle(Color(0xFFFDE047), w * 0.022f, Offset(cx + w * 0.16f, cy + h * 0.29f))
            }
        }

        when (hero.species) {
            HeroSpecies.CAT -> {
                // Pointed cat ears
                val leftEar = pathPool.next {
                    moveTo(cx - w * 0.26f, cy - h * 0.08f)
                    lineTo(cx - w * 0.30f, cy - h * 0.36f)
                    lineTo(cx - w * 0.06f, cy - h * 0.22f)
                    close()
                }
                val rightEar = pathPool.next {
                    moveTo(cx + w * 0.26f, cy - h * 0.08f)
                    lineTo(cx + w * 0.30f, cy - h * 0.36f)
                    lineTo(cx + w * 0.06f, cy - h * 0.22f)
                    close()
                }
                drawPath(leftEar, if (hero == HeroCharacter.CAT_CALICO) secondaryColor else furColor)
                drawPath(rightEar, if (hero == HeroCharacter.CAT_CALICO) Color(0xFF334155) else furColor)

                // Inner ears
                val leftInner = pathPool.next {
                    moveTo(cx - w * 0.23f, cy - h * 0.12f)
                    lineTo(cx - w * 0.26f, cy - h * 0.30f)
                    lineTo(cx - w * 0.11f, cy - h * 0.21f)
                    close()
                }
                val rightInner = pathPool.next {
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
                        val earL = pathPool.next {
                            moveTo(cx - w * 0.20f, cy - h * 0.14f)
                            lineTo(cx - w * 0.22f, cy - h * 0.34f)
                            lineTo(cx - w * 0.07f, cy - h * 0.22f)
                            close()
                        }
                        val earR = pathPool.next {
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
                        val earL = pathPool.next {
                            moveTo(cx - w * 0.25f, cy - h * 0.10f)
                            lineTo(cx - w * 0.29f, cy - h * 0.38f)
                            lineTo(cx - w * 0.07f, cy - h * 0.22f)
                            close()
                        }
                        val earR = pathPool.next {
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
                        val earL = pathPool.next {
                            moveTo(cx - w * 0.24f, cy - h * 0.12f)
                            lineTo(cx - w * 0.27f, cy - h * 0.35f)
                            lineTo(cx - w * 0.07f, cy - h * 0.22f)
                            close()
                        }
                        val earR = pathPool.next {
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
                        val earL = pathPool.next {
                            moveTo(cx - w * 0.25f, cy - h * 0.08f)
                            lineTo(cx - w * 0.36f, cy - h * 0.40f)
                            lineTo(cx - w * 0.06f, cy - h * 0.22f)
                            close()
                        }
                        val earR = pathPool.next {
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
                        val earL = pathPool.next {
                            moveTo(cx - w * 0.25f, cy - h * 0.10f)
                            lineTo(cx - w * 0.28f, cy - h * 0.35f)
                            lineTo(cx - w * 0.07f, cy - h * 0.22f)
                            close()
                        }
                        val earR = pathPool.next {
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
                        val leftEar = pathPool.next {
                            moveTo(cx - w * 0.22f, cy - h * 0.08f)
                            lineTo(cx - w * 0.42f, cy - h * 0.42f)
                            lineTo(cx - w * 0.04f, cy - h * 0.22f)
                            close()
                        }
                        val rightEar = pathPool.next {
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
                        val beak = pathPool.next {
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
                    HeroCharacter.SPEC_FLYING_SQUIRREL -> {
                        // Fluffy big curled squirrel tail behind right side
                        drawOval(furColor, Offset(cx + w * 0.14f, cy - h * 0.28f), Size(w * 0.28f, h * 0.44f))
                        drawOval(secondaryColor, Offset(cx + w * 0.22f, cy - h * 0.22f), Size(w * 0.12f, h * 0.30f))
                        // Rounded squirrel ears + chubby cheeks
                        drawOval(furColor, Offset(cx - w * 0.25f, cy - h * 0.31f), Size(w * 0.13f, h * 0.16f))
                        drawOval(furColor, Offset(cx + w * 0.12f, cy - h * 0.31f), Size(w * 0.13f, h * 0.16f))
                        drawOval(accentColor, Offset(cx - w * 0.22f, cy - h * 0.28f), Size(w * 0.07f, h * 0.09f))
                        drawOval(accentColor, Offset(cx + w * 0.15f, cy - h * 0.28f), Size(w * 0.07f, h * 0.09f))
                        drawCircle(furColor, w * 0.27f, Offset(cx, cy))
                        // Chubby acorn-stuffed lower cheeks
                        drawOval(accentColor, Offset(cx - w * 0.27f, cy + h * 0.01f), Size(w * 0.22f, h * 0.17f))
                        drawOval(accentColor, Offset(cx + w * 0.05f, cy + h * 0.01f), Size(w * 0.22f, h * 0.17f))
                        // Cute squirrel forehead stripes
                        drawLine(secondaryColor, Offset(cx, cy - h * 0.26f), Offset(cx, cy - h * 0.15f), strokeWidth = w * 0.032f, cap = StrokeCap.Round)
                        drawLine(secondaryColor, Offset(cx - w * 0.08f, cy - h * 0.24f), Offset(cx - w * 0.06f, cy - h * 0.15f), strokeWidth = w * 0.024f, cap = StrokeCap.Round)
                        drawLine(secondaryColor, Offset(cx + w * 0.08f, cy - h * 0.24f), Offset(cx + w * 0.06f, cy - h * 0.15f), strokeWidth = w * 0.024f, cap = StrokeCap.Round)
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
                        val horn = pathPool.next {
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
                        val crest = pathPool.next {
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
                        val hornL = pathPool.next {
                            moveTo(cx - w * 0.16f, cy - h * 0.20f)
                            lineTo(cx - w * 0.28f, cy - h * 0.44f)
                            lineTo(cx - w * 0.04f, cy - h * 0.24f)
                            close()
                        }
                        val hornR = pathPool.next {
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
                        val earL = pathPool.next {
                            moveTo(cx - w * 0.22f, cy - h * 0.08f)
                            lineTo(cx - w * 0.34f, cy - h * 0.42f)
                            lineTo(cx - w * 0.04f, cy - h * 0.22f)
                            close()
                        }
                        val earR = pathPool.next {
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

            HeroSpecies.FOOD_MIX -> {
                when (hero) {
                    HeroCharacter.FOOD_PIZZA_CAT -> {
                        // Pizza crust cat ears + cheesy head + pepperoni dots
                        val earL = pathPool.next {
                            moveTo(cx - w * 0.25f, cy - h * 0.10f)
                            lineTo(cx - w * 0.29f, cy - h * 0.36f)
                            lineTo(cx - w * 0.06f, cy - h * 0.22f)
                            close()
                        }
                        val earR = pathPool.next {
                            moveTo(cx + w * 0.25f, cy - h * 0.10f)
                            lineTo(cx + w * 0.29f, cy - h * 0.36f)
                            lineTo(cx + w * 0.06f, cy - h * 0.22f)
                            close()
                        }
                        drawPath(earL, secondaryColor)
                        drawPath(earR, secondaryColor)
                        drawCircle(secondaryColor, w * 0.30f, Offset(cx, cy))
                        drawCircle(furColor, w * 0.25f, Offset(cx, cy))
                        // Pepperoni toppings on forehead & cheeks
                        drawCircle(accentColor, w * 0.045f, Offset(cx - w * 0.12f, cy - h * 0.14f))
                        drawCircle(accentColor, w * 0.042f, Offset(cx + w * 0.11f, cy - h * 0.13f))
                        drawCircle(accentColor, w * 0.036f, Offset(cx, cy - h * 0.20f))
                    }
                    HeroCharacter.FOOD_STRAWBERRY_RABBIT -> {
                        // Tall cream bunny ears + whipped cream head + bright strawberry on top
                        drawOval(furColor, Offset(cx - w * 0.20f, cy - h * 0.48f), Size(w * 0.13f, h * 0.30f))
                        drawOval(furColor, Offset(cx + w * 0.07f, cy - h * 0.48f), Size(w * 0.13f, h * 0.30f))
                        drawOval(secondaryColor, Offset(cx - w * 0.17f, cy - h * 0.43f), Size(w * 0.07f, h * 0.21f))
                        drawOval(secondaryColor, Offset(cx + w * 0.10f, cy - h * 0.43f), Size(w * 0.07f, h * 0.21f))
                        drawCircle(furColor, w * 0.28f, Offset(cx, cy))
                        // Pink cream drip & red strawberry crown
                        drawArc(secondaryColor, 180f, 180f, true, Offset(cx - w * 0.25f, cy - h * 0.26f), Size(w * 0.50f, h * 0.18f))
                        drawCircle(accentColor, w * 0.075f, Offset(cx, cy - h * 0.25f))
                        drawCircle(Color(0xFF22C55E), w * 0.030f, Offset(cx, cy - h * 0.31f))
                    }
                    HeroCharacter.FOOD_BURGER_DOG -> {
                        // Floppy bun ears + burger bun head + sesame seeds + lettuce & patty collar
                        drawOval(secondaryColor, Offset(cx - w * 0.36f, cy - h * 0.10f), Size(w * 0.14f, h * 0.24f))
                        drawOval(secondaryColor, Offset(cx + w * 0.22f, cy - h * 0.10f), Size(w * 0.14f, h * 0.24f))
                        drawOval(accentColor, Offset(cx - w * 0.30f, cy + h * 0.12f), Size(w * 0.60f, h * 0.11f))
                        drawOval(secondaryColor, Offset(cx - w * 0.28f, cy + h * 0.17f), Size(w * 0.56f, h * 0.10f))
                        drawCircle(furColor, w * 0.28f, Offset(cx, cy))
                        // Sesame seeds on bun top
                        drawOval(Color(0xFFFEF3C7), Offset(cx - w * 0.12f, cy - h * 0.20f), Size(w * 0.045f, h * 0.024f))
                        drawOval(Color(0xFFFEF3C7), Offset(cx + w * 0.06f, cy - h * 0.21f), Size(w * 0.045f, h * 0.024f))
                        drawOval(Color(0xFFFEF3C7), Offset(cx - w * 0.02f, cy - h * 0.15f), Size(w * 0.045f, h * 0.024f))
                    }
                    HeroCharacter.FOOD_SUSHI_CAT -> {
                        // White rice cat head + bright salmon slice on top + black nori band
                        val earL = pathPool.next {
                            moveTo(cx - w * 0.24f, cy - h * 0.10f)
                            lineTo(cx - w * 0.28f, cy - h * 0.34f)
                            lineTo(cx - w * 0.06f, cy - h * 0.22f)
                            close()
                        }
                        val earR = pathPool.next {
                            moveTo(cx + w * 0.24f, cy - h * 0.10f)
                            lineTo(cx + w * 0.28f, cy - h * 0.34f)
                            lineTo(cx + w * 0.06f, cy - h * 0.22f)
                            close()
                        }
                        drawPath(earL, furColor)
                        drawPath(earR, furColor)
                        drawCircle(furColor, w * 0.28f, Offset(cx, cy))
                        // Salmon fillet cap with white stripes
                        drawRoundRect(accentColor, Offset(cx - w * 0.25f, cy - h * 0.28f), Size(w * 0.50f, h * 0.14f), CornerRadius(w * 0.08f))
                        drawLine(Color.White.copy(alpha = 0.7f), Offset(cx - w * 0.14f, cy - h * 0.27f), Offset(cx - w * 0.08f, cy - h * 0.15f), strokeWidth = w * 0.022f)
                        drawLine(Color.White.copy(alpha = 0.7f), Offset(cx + w * 0.08f, cy - h * 0.27f), Offset(cx + w * 0.14f, cy - h * 0.15f), strokeWidth = w * 0.022f)
                        // Nori seaweed ribbon around middle
                        drawRoundRect(secondaryColor, Offset(cx - w * 0.055f, cy - h * 0.29f), Size(w * 0.11f, h * 0.16f), CornerRadius(w * 0.02f))
                    }
                    HeroCharacter.FOOD_ICE_CREAM_BEAR -> {
                        // Round mint bear ears + mint scoop head + choco chips + waffle cone top
                        drawCircle(furColor, w * 0.11f, Offset(cx - w * 0.22f, cy - h * 0.21f))
                        drawCircle(furColor, w * 0.11f, Offset(cx + w * 0.22f, cy - h * 0.21f))
                        drawCircle(furColor, w * 0.28f, Offset(cx, cy))
                        // Waffle cone tilted on top
                        val cone = pathPool.next {
                            moveTo(cx + w * 0.04f, cy - h * 0.44f)
                            lineTo(cx - w * 0.12f, cy - h * 0.22f)
                            lineTo(cx + w * 0.16f, cy - h * 0.22f)
                            close()
                        }
                        drawPath(cone, secondaryColor)
                        // Choco chips
                        drawCircle(accentColor, w * 0.026f, Offset(cx - w * 0.14f, cy - h * 0.12f))
                        drawCircle(accentColor, w * 0.026f, Offset(cx + w * 0.13f, cy - h * 0.11f))
                        drawCircle(accentColor, w * 0.024f, Offset(cx - w * 0.04f, cy - h * 0.18f))
                    }
                    HeroCharacter.FOOD_DONUT_HAMSTER -> {
                        // Round hamster ears + golden donut head + pink icing glaze + colorful sprinkles
                        drawCircle(furColor, w * 0.10f, Offset(cx - w * 0.22f, cy - h * 0.20f))
                        drawCircle(furColor, w * 0.10f, Offset(cx + w * 0.22f, cy - h * 0.20f))
                        drawCircle(furColor, w * 0.29f, Offset(cx, cy))
                        drawArc(accentColor, 180f, 180f, true, Offset(cx - w * 0.28f, cy - h * 0.28f), Size(w * 0.56f, h * 0.30f))
                        // Colorful sprinkles
                        drawLine(Color(0xFFFDE047), Offset(cx - w * 0.14f, cy - h * 0.19f), Offset(cx - w * 0.08f, cy - h * 0.16f), strokeWidth = w * 0.022f, cap = StrokeCap.Round)
                        drawLine(secondaryColor, Offset(cx + w * 0.06f, cy - h * 0.20f), Offset(cx + w * 0.12f, cy - h * 0.17f), strokeWidth = w * 0.022f, cap = StrokeCap.Round)
                        drawLine(Color.White, Offset(cx - w * 0.02f, cy - h * 0.24f), Offset(cx + w * 0.03f, cy - h * 0.21f), strokeWidth = w * 0.022f, cap = StrokeCap.Round)
                    }
                    HeroCharacter.FOOD_TACO_FOX -> {
                        // Big crispy taco fox ears + lettuce & salsa trim + golden fox head
                        val earL = pathPool.next {
                            moveTo(cx - w * 0.22f, cy - h * 0.08f)
                            lineTo(cx - w * 0.36f, cy - h * 0.40f)
                            lineTo(cx - w * 0.04f, cy - h * 0.22f)
                            close()
                        }
                        val earR = pathPool.next {
                            moveTo(cx + w * 0.22f, cy - h * 0.08f)
                            lineTo(cx + w * 0.36f, cy - h * 0.40f)
                            lineTo(cx + w * 0.04f, cy - h * 0.22f)
                            close()
                        }
                        drawPath(earL, furColor)
                        drawPath(earR, furColor)
                        // Lettuce & tomato salsa halo behind head
                        drawCircle(accentColor, w * 0.30f, Offset(cx, cy - h * 0.03f))
                        drawCircle(secondaryColor, w * 0.055f, Offset(cx - w * 0.16f, cy - h * 0.24f))
                        drawCircle(secondaryColor, w * 0.055f, Offset(cx + w * 0.16f, cy - h * 0.24f))
                        drawCircle(furColor, w * 0.27f, Offset(cx, cy))
                    }
                    HeroCharacter.FOOD_RAMEN_PANDA -> {
                        // Black panda ears + creamy ramen head + pink swirl narutomaki on forehead
                        drawCircle(secondaryColor, w * 0.11f, Offset(cx - w * 0.22f, cy - h * 0.21f))
                        drawCircle(secondaryColor, w * 0.11f, Offset(cx + w * 0.22f, cy - h * 0.21f))
                        drawCircle(furColor, w * 0.28f, Offset(cx, cy))
                        // Red ramen bowl rim collar
                        drawArc(accentColor, 0f, 180f, true, Offset(cx - w * 0.28f, cy + h * 0.08f), Size(w * 0.56f, h * 0.24f))
                        // Narutomaki fish cake on top
                        drawCircle(Color.White, w * 0.085f, Offset(cx, cy - h * 0.22f))
                        drawCircle(Color(0xFFEC4899), w * 0.045f, Offset(cx, cy - h * 0.22f), style = Stroke(width = w * 0.022f))
                    }
                    HeroCharacter.FOOD_WATERMELON_FROG -> {
                        // Frog top eyes bumps + green watermelon rind head + red melon cheeks & black seeds
                        drawCircle(furColor, w * 0.12f, Offset(cx - w * 0.15f, cy - h * 0.22f))
                        drawCircle(furColor, w * 0.12f, Offset(cx + w * 0.15f, cy - h * 0.22f))
                        drawCircle(furColor, w * 0.29f, Offset(cx, cy))
                        drawCircle(accentColor, w * 0.22f, Offset(cx, cy + h * 0.02f))
                        // Dark green rind stripes + black watermelon seeds
                        drawLine(secondaryColor, Offset(cx, cy - h * 0.28f), Offset(cx, cy - h * 0.16f), strokeWidth = w * 0.03f, cap = StrokeCap.Round)
                        drawCircle(Color(0xFF1E293B), w * 0.018f, Offset(cx - w * 0.13f, cy - h * 0.09f))
                        drawCircle(Color(0xFF1E293B), w * 0.018f, Offset(cx + w * 0.13f, cy - h * 0.09f))
                        drawCircle(Color(0xFF1E293B), w * 0.018f, Offset(cx, cy - h * 0.14f))
                    }
                    HeroCharacter.FOOD_MACARON_BUNNY -> {
                        // Pastel macaron bunny ears + layered macaron shell & cream center
                        drawOval(accentColor, Offset(cx - w * 0.20f, cy - h * 0.46f), Size(w * 0.13f, h * 0.28f))
                        drawOval(accentColor, Offset(cx + w * 0.07f, cy - h * 0.46f), Size(w * 0.13f, h * 0.28f))
                        drawOval(secondaryColor, Offset(cx - w * 0.17f, cy - h * 0.41f), Size(w * 0.07f, h * 0.19f))
                        drawOval(secondaryColor, Offset(cx + w * 0.10f, cy - h * 0.41f), Size(w * 0.07f, h * 0.19f))
                        drawCircle(furColor, w * 0.28f, Offset(cx, cy))
                        // Cream macaron filling stripe
                        drawRoundRect(secondaryColor, Offset(cx - w * 0.28f, cy + h * 0.14f), Size(w * 0.56f, h * 0.07f), CornerRadius(w * 0.04f))
                    }
                    HeroCharacter.FOOD_ONIGIRI_PENGUIN -> {
                        // Rounded triangular rice ball head + dark nori wrap at bottom + cute beak accent
                        val onigiri = pathPool.next {
                            moveTo(cx, cy - h * 0.34f)
                            lineTo(cx + w * 0.31f, cy + h * 0.22f)
                            lineTo(cx - w * 0.31f, cy + h * 0.22f)
                            close()
                        }
                        drawPath(onigiri, furColor)
                        drawCircle(furColor, w * 0.25f, Offset(cx, cy + h * 0.02f))
                        // Nori seaweed wrapper at bottom
                        drawRoundRect(accentColor, Offset(cx - w * 0.16f, cy + h * 0.12f), Size(w * 0.32f, h * 0.14f), CornerRadius(w * 0.03f))
                    }
                    HeroCharacter.FOOD_MANDU -> {
                        // Authentic pleated Mandu (dumpling) silhouette with wavy crimped crest & steam!
                        // Crimped wavy dumpling top crest
                        for (i in -2..2) {
                            drawCircle(
                                furColor,
                                w * 0.085f,
                                Offset(cx + i * w * 0.10f, cy - h * 0.20f + kotlin.math.abs(i) * h * 0.035f)
                            )
                        }
                        // Plump wide dumpling body
                        drawOval(furColor, Offset(cx - w * 0.34f, cy - h * 0.20f), Size(w * 0.68f, h * 0.45f))
                        // Subtle dumpling pleats radiating from top
                        for (i in -2..2) {
                            drawLine(
                                secondaryColor,
                                Offset(cx + i * w * 0.09f, cy - h * 0.23f + kotlin.math.abs(i) * h * 0.025f),
                                Offset(cx + i * w * 0.05f, cy - h * 0.12f),
                                strokeWidth = w * 0.022f,
                                cap = StrokeCap.Round
                            )
                        }
                        // Soft steam puffs above hot dumpling
                        drawCircle(Color.White.copy(alpha = 0.65f), w * 0.032f, Offset(cx - w * 0.12f, cy - h * 0.35f))
                        drawCircle(Color.White.copy(alpha = 0.65f), w * 0.038f, Offset(cx + w * 0.02f, cy - h * 0.39f))
                        drawCircle(Color.White.copy(alpha = 0.65f), w * 0.030f, Offset(cx + w * 0.14f, cy - h * 0.34f))
                    }
                    HeroCharacter.FOOD_MANDU_SQUIRREL -> {
                        // Fluffy squirrel tail behind + dumpling-pleated chubby squirrel head!
                        drawOval(accentColor, Offset(cx + w * 0.15f, cy - h * 0.26f), Size(w * 0.27f, h * 0.42f))
                        drawOval(secondaryColor, Offset(cx + w * 0.22f, cy - h * 0.20f), Size(w * 0.11f, h * 0.28f))
                        // Squirrel ears peeking out of dumpling top
                        drawOval(accentColor, Offset(cx - w * 0.25f, cy - h * 0.33f), Size(w * 0.12f, h * 0.15f))
                        drawOval(accentColor, Offset(cx + w * 0.13f, cy - h * 0.33f), Size(w * 0.12f, h * 0.15f))
                        // Dumpling pleated crest + plump dumpling-cheek head
                        for (i in -2..2) {
                            drawCircle(
                                furColor,
                                w * 0.075f,
                                Offset(cx + i * w * 0.09f, cy - h * 0.20f + kotlin.math.abs(i) * h * 0.03f)
                            )
                        }
                        drawOval(furColor, Offset(cx - w * 0.33f, cy - h * 0.19f), Size(w * 0.66f, h * 0.44f))
                        for (i in -1..1) {
                            drawLine(
                                accentColor.copy(alpha = 0.55f),
                                Offset(cx + i * w * 0.08f, cy - h * 0.22f),
                                Offset(cx + i * w * 0.05f, cy - h * 0.12f),
                                strokeWidth = w * 0.022f,
                                cap = StrokeCap.Round
                            )
                        }
                    }
                    else -> {
                        // FOOD_PUDDING_CORGI: corgi ears + creamy yellow pudding head + glossy caramel syrup cap
                        val earL = pathPool.next {
                            moveTo(cx - w * 0.24f, cy - h * 0.08f)
                            lineTo(cx - w * 0.31f, cy - h * 0.38f)
                            lineTo(cx - w * 0.05f, cy - h * 0.22f)
                            close()
                        }
                        val earR = pathPool.next {
                            moveTo(cx + w * 0.24f, cy - h * 0.08f)
                            lineTo(cx + w * 0.31f, cy - h * 0.38f)
                            lineTo(cx + w * 0.05f, cy - h * 0.22f)
                            close()
                        }
                        drawPath(earL, secondaryColor)
                        drawPath(earR, secondaryColor)
                        drawCircle(furColor, w * 0.28f, Offset(cx, cy))
                        // Glossy caramel syrup cap on top
                        drawArc(accentColor, 180f, 180f, true, Offset(cx - w * 0.26f, cy - h * 0.29f), Size(w * 0.52f, h * 0.24f))
                        drawCircle(accentColor, w * 0.045f, Offset(cx - w * 0.12f, cy - h * 0.15f))
                        drawCircle(accentColor, w * 0.038f, Offset(cx + w * 0.10f, cy - h * 0.16f))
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

        // Sparkling eyes (or crying T_T + teardrops on defeat, or wide-open shocked eyes when surprised!)
        val eyeY = cy - h * 0.02f
        val eyeSpread = w * 0.10f
        if (isCrying) {
            val tf = tearFall.value
            // Cute squeezed crying T_T eyes
            drawLine(Color(0xFF1E293B), Offset(cx - eyeSpread - w * 0.055f, eyeY), Offset(cx - eyeSpread + w * 0.055f, eyeY), strokeWidth = w * 0.028f, cap = StrokeCap.Round)
            drawLine(Color(0xFF1E293B), Offset(cx + eyeSpread - w * 0.055f, eyeY), Offset(cx + eyeSpread + w * 0.055f, eyeY), strokeWidth = w * 0.028f, cap = StrokeCap.Round)
            // Streaming blue tear rivers down both cheeks
            val tearColor = Color(0xFF38BDF8)
            drawRoundRect(
                color = tearColor.copy(alpha = 0.72f),
                topLeft = Offset(cx - eyeSpread - w * 0.024f, eyeY + h * 0.01f),
                size = Size(w * 0.048f, h * (0.14f + tf * 0.05f)),
                cornerRadius = CornerRadius(w * 0.024f)
            )
            drawRoundRect(
                color = tearColor.copy(alpha = 0.72f),
                topLeft = Offset(cx + eyeSpread - w * 0.024f, eyeY + h * 0.01f),
                size = Size(w * 0.048f, h * (0.14f + tf * 0.05f)),
                cornerRadius = CornerRadius(w * 0.024f)
            )
            // Animated falling tear droplets!
            val dropY = eyeY + h * (0.06f + tf * 0.22f)
            val dropAlpha = (1f - tf * 0.65f).coerceIn(0.25f, 1f)
            drawCircle(Color(0xFF0EA5E9).copy(alpha = dropAlpha), w * 0.030f, Offset(cx - eyeSpread, dropY))
            drawCircle(Color(0xFF0EA5E9).copy(alpha = dropAlpha), w * 0.030f, Offset(cx + eyeSpread, dropY))
            drawCircle(Color.White.copy(alpha = dropAlpha), w * 0.011f, Offset(cx - eyeSpread - w * 0.008f, dropY - h * 0.008f))
            drawCircle(Color.White.copy(alpha = dropAlpha), w * 0.011f, Offset(cx + eyeSpread - w * 0.008f, dropY - h * 0.008f))
        } else if (isVictory) {
            // Super happy smiling ^_^ victory eyes!
            drawArc(
                color = Color(0xFF1E293B),
                startAngle = 200f,
                sweepAngle = 140f,
                useCenter = false,
                topLeft = Offset(cx - eyeSpread - w * 0.055f, eyeY - h * 0.045f),
                size = Size(w * 0.11f, h * 0.09f),
                style = Stroke(width = w * 0.028f, cap = StrokeCap.Round)
            )
            drawArc(
                color = Color(0xFF1E293B),
                startAngle = 200f,
                sweepAngle = 140f,
                useCenter = false,
                topLeft = Offset(cx + eyeSpread - w * 0.055f, eyeY - h * 0.045f),
                size = Size(w * 0.11f, h * 0.09f),
                style = Stroke(width = w * 0.028f, cap = StrokeCap.Round)
            )
        } else if (isSurprised) {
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
        if (isCrying) {
            // Trembling sad crying mouth
            val sadMouth = pathPool.next {
                val my = cy + h * 0.11f
                moveTo(cx - w * 0.065f, my + h * 0.015f)
                quadraticTo(cx, my - h * 0.045f, cx + w * 0.065f, my + h * 0.015f)
            }
            drawPath(sadMouth, Color(0xFF1E293B), style = Stroke(width = w * 0.024f, cap = StrokeCap.Round))
        } else if (isSurprised) {
            // Cute surprised "O" mouth
            drawCircle(Color(0xFFEF4444), w * 0.042f, Offset(cx, cy + h * 0.10f))
            drawCircle(Color(0xFF1E293B), w * 0.042f, Offset(cx, cy + h * 0.10f), style = Stroke(width = w * 0.016f))
            // Comic startled "!" shock lines above head
            val shockColor = Color(0xFFFACC15)
            drawLine(shockColor, Offset(cx - w * 0.34f, cy - h * 0.34f), Offset(cx - w * 0.42f, cy - h * 0.46f), strokeWidth = w * 0.035f, cap = StrokeCap.Round)
            drawLine(Color(0xFFEF4444), Offset(cx, cy - h * 0.42f), Offset(cx, cy - h * 0.54f), strokeWidth = w * 0.038f, cap = StrokeCap.Round)
            drawLine(shockColor, Offset(cx + w * 0.34f, cy - h * 0.34f), Offset(cx + w * 0.42f, cy - h * 0.46f), strokeWidth = w * 0.035f, cap = StrokeCap.Round)
        } else {
            val mouth = pathPool.next {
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
                val tip = pathPool.next {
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
                val diamond = pathPool.next {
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

            HeroFaceAccessory.BLUSH_SPARKLE -> {
                drawOval(
                    color = Color(0xFFFB7185).copy(alpha = 0.55f),
                    topLeft = Offset(cx - w * 0.22f, cy + h * 0.02f),
                    size = Size(w * 0.12f, h * 0.065f)
                )
                drawOval(
                    color = Color(0xFFFB7185).copy(alpha = 0.55f),
                    topLeft = Offset(cx + w * 0.10f, cy + h * 0.02f),
                    size = Size(w * 0.12f, h * 0.065f)
                )
                drawCircle(Color.White, w * 0.018f, Offset(cx - w * 0.18f, cy + h * 0.04f))
                drawCircle(Color.White, w * 0.018f, Offset(cx + w * 0.18f, cy + h * 0.04f))
            }

            HeroFaceAccessory.CAT_WHISKERS -> {
                val wc = Color(0xFFF472B6)
                for (i in -1..1) {
                    val dy = i * h * 0.028f
                    drawLine(wc, Offset(cx - w * 0.12f, cy + h * 0.05f + dy), Offset(cx - w * 0.28f, cy + h * 0.03f + dy * 1.4f), strokeWidth = w * 0.018f, cap = StrokeCap.Round)
                    drawLine(wc, Offset(cx + w * 0.12f, cy + h * 0.05f + dy), Offset(cx + w * 0.28f, cy + h * 0.03f + dy * 1.4f), strokeWidth = w * 0.018f, cap = StrokeCap.Round)
                }
            }

            HeroFaceAccessory.BAND_AID -> {
                drawRoundRect(
                    color = Color(0xFFFDE68A),
                    topLeft = Offset(cx + w * 0.09f, cy + h * 0.02f),
                    size = Size(w * 0.13f, h * 0.055f),
                    cornerRadius = CornerRadius(w * 0.025f)
                )
                drawRoundRect(
                    color = Color(0xFFF59E0B),
                    topLeft = Offset(cx + w * 0.09f, cy + h * 0.02f),
                    size = Size(w * 0.13f, h * 0.055f),
                    cornerRadius = CornerRadius(w * 0.025f),
                    style = Stroke(width = w * 0.012f)
                )
                drawCircle(Color(0xFFD97706), w * 0.008f, Offset(cx + w * 0.13f, cy + h * 0.047f))
                drawCircle(Color(0xFFD97706), w * 0.008f, Offset(cx + w * 0.18f, cy + h * 0.047f))
            }

            HeroFaceAccessory.STAR_GLASSES -> {
                listOf(cx - eyeSpread, cx + eyeSpread).forEach { sx ->
                    val star = pathPool.next {
                        moveTo(sx, eyeY - h * 0.08f)
                        lineTo(sx + w * 0.03f, eyeY - h * 0.02f)
                        lineTo(sx + w * 0.09f, eyeY - h * 0.01f)
                        lineTo(sx + w * 0.04f, eyeY + h * 0.03f)
                        lineTo(sx + w * 0.06f, eyeY + h * 0.08f)
                        lineTo(sx, eyeY + h * 0.045f)
                        lineTo(sx - w * 0.06f, eyeY + h * 0.08f)
                        lineTo(sx - w * 0.04f, eyeY + h * 0.03f)
                        lineTo(sx - w * 0.09f, eyeY - h * 0.01f)
                        lineTo(sx - w * 0.03f, eyeY - h * 0.02f)
                        close()
                    }
                    drawPath(star, Color(0xFFFACC15))
                    drawPath(star, Color(0xFFEC4899), style = Stroke(width = w * 0.018f))
                }
                drawLine(Color(0xFFEC4899), Offset(cx - w * 0.04f, eyeY), Offset(cx + w * 0.04f, eyeY), strokeWidth = w * 0.022f)
            }

            HeroFaceAccessory.BUTTERFLY_MASK -> {
                val leftWing = pathPool.next {
                    moveTo(cx, eyeY)
                    lineTo(cx - w * 0.24f, eyeY - h * 0.09f)
                    lineTo(cx - w * 0.22f, eyeY + h * 0.07f)
                    close()
                }
                val rightWing = pathPool.next {
                    moveTo(cx, eyeY)
                    lineTo(cx + w * 0.24f, eyeY - h * 0.09f)
                    lineTo(cx + w * 0.22f, eyeY + h * 0.07f)
                    close()
                }
                drawPath(leftWing, Color(0xFFA855F7).copy(alpha = 0.78f))
                drawPath(rightWing, Color(0xFFA855F7).copy(alpha = 0.78f))
                drawCircle(Color(0xFF38BDF8), w * 0.025f, Offset(cx - w * 0.16f, eyeY - h * 0.02f))
                drawCircle(Color(0xFF38BDF8), w * 0.025f, Offset(cx + w * 0.16f, eyeY - h * 0.02f))
                drawCircle(Color(0xFFFACC15), w * 0.022f, Offset(cx, eyeY))
            }

            HeroFaceAccessory.AURORA_AURA -> {
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(Color(0xFF38BDF8).copy(alpha = 0.45f), Color(0xFFA855F7).copy(alpha = 0.25f), Color.Transparent),
                        center = Offset(cx, eyeY),
                        radius = w * 0.34f
                    ),
                    radius = w * 0.34f,
                    center = Offset(cx, eyeY)
                )
                drawCircle(Color(0xFF67E8F9), w * 0.026f, Offset(cx - w * 0.20f, eyeY - h * 0.06f))
                drawCircle(Color(0xFFF472B6), w * 0.024f, Offset(cx + w * 0.21f, eyeY - h * 0.05f))
                drawCircle(Color(0xFFFDE047), w * 0.022f, Offset(cx, eyeY - h * 0.12f))
            }
        }

        // Hat / Head Accessory overlay!
        val topY = cy - h * 0.26f
        when (hat) {
            HeroHat.NONE -> Unit

            HeroHat.RIBBON -> {
                val rx = cx + w * 0.14f
                val ry = topY + h * 0.03f
                val leftBow = pathPool.next {
                    moveTo(rx, ry)
                    lineTo(rx - w * 0.11f, ry - h * 0.07f)
                    lineTo(rx - w * 0.11f, ry + h * 0.07f)
                    close()
                }
                val rightBow = pathPool.next {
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
                val cone = pathPool.next {
                    moveTo(cx - w * 0.16f, topY)
                    lineTo(cx + w * 0.04f, topY - h * 0.28f)
                    lineTo(cx + w * 0.16f, topY)
                    close()
                }
                drawPath(cone, Color(0xFF4F46E5))
                drawCircle(Color(0xFFFACC15), w * 0.035f, Offset(cx, topY - h * 0.10f))
            }

            HeroHat.GRADUATION_CAP -> {
                val board = pathPool.next {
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
                val crown = pathPool.next {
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

            HeroHat.CAT_BEANIE -> {
                drawArc(
                    brush = Brush.horizontalGradient(
                        BEANIE_COLORS,
                        startX = cx - w * 0.24f,
                        endX = cx + w * 0.24f
                    ),
                    startAngle = 180f,
                    sweepAngle = 180f,
                    useCenter = true,
                    topLeft = Offset(cx - w * 0.24f, topY - h * 0.14f),
                    size = Size(w * 0.48f, h * 0.28f)
                )
                drawRoundRect(
                    color = Color(0xFFFFFFFF),
                    topLeft = Offset(cx - w * 0.25f, topY - h * 0.02f),
                    size = Size(w * 0.50f, h * 0.06f),
                    cornerRadius = CornerRadius(w * 0.03f)
                )
                drawCircle(Color(0xFFF472B6), w * 0.055f, Offset(cx, topY - h * 0.15f))
            }

            HeroHat.PARTY_HAT -> {
                val cone = pathPool.next {
                    moveTo(cx, topY - h * 0.24f)
                    lineTo(cx - w * 0.15f, topY + h * 0.02f)
                    lineTo(cx + w * 0.15f, topY + h * 0.02f)
                    close()
                }
                drawPath(cone, Color(0xFFEC4899))
                drawLine(Color(0xFFFACC15), Offset(cx - w * 0.09f, topY - h * 0.08f), Offset(cx + w * 0.11f, topY - h * 0.04f), strokeWidth = w * 0.025f, cap = StrokeCap.Round)
                drawLine(Color(0xFF38BDF8), Offset(cx - w * 0.05f, topY - h * 0.15f), Offset(cx + w * 0.07f, topY - h * 0.12f), strokeWidth = w * 0.025f, cap = StrokeCap.Round)
                drawCircle(Color(0xFFFDE047), w * 0.042f, Offset(cx, topY - h * 0.25f))
            }

            HeroHat.VIKING_HELMET -> {
                drawArc(
                    color = Color(0xFF94A3B8),
                    startAngle = 180f,
                    sweepAngle = 180f,
                    useCenter = true,
                    topLeft = Offset(cx - w * 0.23f, topY - h * 0.14f),
                    size = Size(w * 0.46f, h * 0.28f)
                )
                drawRoundRect(Color(0xFFF59E0B), Offset(cx - w * 0.24f, topY - h * 0.02f), Size(w * 0.48f, h * 0.05f), CornerRadius(w * 0.02f))
                val leftHorn = pathPool.next {
                    moveTo(cx - w * 0.20f, topY - h * 0.04f)
                    lineTo(cx - w * 0.34f, topY - h * 0.18f)
                    lineTo(cx - w * 0.16f, topY - h * 0.10f)
                    close()
                }
                val rightHorn = pathPool.next {
                    moveTo(cx + w * 0.20f, topY - h * 0.04f)
                    lineTo(cx + w * 0.34f, topY - h * 0.18f)
                    lineTo(cx + w * 0.16f, topY - h * 0.10f)
                    close()
                }
                drawPath(leftHorn, Color(0xFFFEF3C7))
                drawPath(rightHorn, Color(0xFFFEF3C7))
            }

            HeroHat.FLOWER_CROWN -> {
                drawArc(
                    color = Color(0xFF22C55E),
                    startAngle = 190f,
                    sweepAngle = 160f,
                    useCenter = false,
                    topLeft = Offset(cx - w * 0.24f, topY - h * 0.06f),
                    size = Size(w * 0.48f, h * 0.14f),
                    style = Stroke(width = w * 0.032f, cap = StrokeCap.Round)
                )
                BLOOM_COLORS.forEachIndexed { idx, col ->
                    val bx = cx - w * 0.18f + idx * w * 0.09f
                    val by = topY - h * 0.02f - (if (idx == 2) h * 0.035f else if (idx == 1 || idx == 3) h * 0.02f else 0f)
                    drawCircle(col, w * 0.042f, Offset(bx, by))
                    drawCircle(Color.White, w * 0.015f, Offset(bx, by))
                }
            }

            HeroHat.DEVIL_HORNS -> {
                val leftH = pathPool.next {
                    moveTo(cx - w * 0.16f, topY + h * 0.01f)
                    lineTo(cx - w * 0.22f, topY - h * 0.18f)
                    lineTo(cx - w * 0.06f, topY - h * 0.03f)
                    close()
                }
                val rightH = pathPool.next {
                    moveTo(cx + w * 0.16f, topY + h * 0.01f)
                    lineTo(cx + w * 0.22f, topY - h * 0.18f)
                    lineTo(cx + w * 0.06f, topY - h * 0.03f)
                    close()
                }
                drawPath(leftH, Color(0xFFDC2626))
                drawPath(rightH, Color(0xFFDC2626))
            }

            HeroHat.GALAXY_TIARA -> {
                val tiara = pathPool.next {
                    moveTo(cx - w * 0.20f, topY + h * 0.01f)
                    lineTo(cx - w * 0.14f, topY - h * 0.12f)
                    lineTo(cx - w * 0.06f, topY - h * 0.06f)
                    lineTo(cx, topY - h * 0.21f)
                    lineTo(cx + w * 0.06f, topY - h * 0.06f)
                    lineTo(cx + w * 0.14f, topY - h * 0.12f)
                    lineTo(cx + w * 0.20f, topY + h * 0.01f)
                    close()
                }
                drawPath(
                    tiara,
                    Brush.horizontalGradient(
                        TIARA_COLORS,
                        startX = cx - w * 0.20f,
                        endX = cx + w * 0.20f
                    )
                )
                drawCircle(Color.White, w * 0.032f, Offset(cx, topY - h * 0.11f))
                drawCircle(Color(0xFFFDE047), w * 0.022f, Offset(cx - w * 0.11f, topY - h * 0.05f))
                drawCircle(Color(0xFFFDE047), w * 0.022f, Offset(cx + w * 0.11f, topY - h * 0.05f))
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

        // ⚔️ Weapon Dye Aura / Blade Color Enhancement overlay
        if (weaponDyeColor != com.mathmonsterrpg.app.model.EquipmentDyeColor.GRAY) {
            if (weaponDyeColor.isRainbow) {
                drawLine(
                    brush = Brush.verticalGradient(
                        RAINBOW_DYE_COLORS,
                        startY = wy - h * 0.28f,
                        endY = wy + h * 0.12f
                    ),
                    start = Offset(wx, wy + h * 0.12f),
                    end = Offset(wx + w * 0.08f, wy - h * 0.28f),
                    strokeWidth = w * 0.095f,
                    cap = StrokeCap.Round
                )
            } else {
                val wDye = Color(weaponDyeColor.colorHex)
                drawLine(
                    color = wDye.copy(alpha = 0.50f),
                    start = Offset(wx, wy + h * 0.12f),
                    end = Offset(wx + w * 0.08f, wy - h * 0.28f),
                    strokeWidth = w * 0.115f,
                    cap = StrokeCap.Round
                )
                drawLine(
                    color = wDye.copy(alpha = 0.88f),
                    start = Offset(wx, wy + h * 0.10f),
                    end = Offset(wx + w * 0.075f, wy - h * 0.25f),
                    strokeWidth = w * 0.048f,
                    cap = StrokeCap.Round
                )
            }
        }

        // 🛡️ Knight Shield on the left side (colored with shieldDyeColor!)
        val sx = cx - w * 0.32f
        val sy = cy + h * 0.14f
        val shieldPath = pathPool.next {
            moveTo(sx - w * 0.095f, sy - h * 0.09f)
            lineTo(sx + w * 0.095f, sy - h * 0.09f)
            lineTo(sx + w * 0.095f, sy + h * 0.03f)
            lineTo(sx, sy + h * 0.13f)
            lineTo(sx - w * 0.095f, sy + h * 0.03f)
            close()
        }
        if (shieldDyeColor.isRainbow) {
            drawPath(
                shieldPath,
                Brush.linearGradient(
                    RAINBOW_DYE_COLORS,
                    start = Offset(sx - w * 0.1f, sy - h * 0.1f),
                    end = Offset(sx + w * 0.1f, sy + h * 0.13f)
                )
            )
        } else {
            drawPath(shieldPath, Color(shieldDyeColor.colorHex))
        }
        drawPath(shieldPath, Color(0xFFF8FAFC), style = Stroke(width = w * 0.022f))
        drawCircle(Color(0xFFFDE047), w * 0.028f, Offset(sx, sy))

        // 📿 Gem Pendant Necklace around the neck (colored with necklaceDyeColor!)
        val neckY = cy + h * 0.17f
        drawArc(
            color = Color(0xFFFACC15),
            startAngle = 20f,
            sweepAngle = 140f,
            useCenter = false,
            topLeft = Offset(cx - w * 0.14f, neckY - h * 0.04f),
            size = Size(w * 0.28f, h * 0.10f),
            style = Stroke(width = w * 0.022f, cap = StrokeCap.Round)
        )
        val gemCenter = Offset(cx, neckY + h * 0.06f)
        if (necklaceDyeColor.isRainbow) {
            drawCircle(
                brush = Brush.sweepGradient(RAINBOW_DYE_COLORS, center = gemCenter),
                radius = w * 0.044f,
                center = gemCenter
            )
        } else {
            drawCircle(Color(necklaceDyeColor.colorHex), w * 0.042f, gemCenter)
        }
        drawCircle(Color.White, w * 0.015f, Offset(gemCenter.x - w * 0.012f, gemCenter.y - h * 0.012f))

        // 👑 Hat Dye Aura / Shimmer Accent when hatDyeColor != GRAY
        if (hatDyeColor != com.mathmonsterrpg.app.model.EquipmentDyeColor.GRAY) {
            val hatAuraCenter = Offset(cx, topY - h * 0.06f)
            if (hatDyeColor.isRainbow) {
                drawCircle(
                    brush = Brush.sweepGradient(RAINBOW_DYE_COLORS, center = hatAuraCenter),
                    radius = w * 0.17f,
                    center = hatAuraCenter,
                    style = Stroke(width = w * 0.022f)
                )
            } else {
                drawCircle(
                    color = Color(hatDyeColor.colorHex).copy(alpha = 0.65f),
                    radius = w * 0.16f,
                    center = hatAuraCenter,
                    style = Stroke(width = w * 0.022f)
                )
            }
            drawCircle(Color.White, w * 0.020f, Offset(cx + w * 0.13f, topY - h * 0.12f))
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

        // Dynamic themed particle FX for each of the 24 tap reactions!
        val rp = reactionFxProgress.value
        if (rp > 0f && rp < 1f) {
            val alpha = (1f - rp).coerceIn(0f, 1f)
            val center = Offset(w / 2f + reactionOffsetX.value * 0.5f, h * 0.50f)
            when (activeReactionType) {
                3 -> { // 로켓 발사 불꽃 & 연기
                    for (i in 0 until 6) {
                        val spread = (i - 2.5f) * w * 0.07f
                        val flameY = h * (0.76f + rp * 0.16f) + (i % 2) * h * 0.04f
                        drawCircle(
                            color = (if (i % 2 == 0) Color(0xFFF97316) else Color(0xFFFACC15)).copy(alpha = alpha),
                            radius = w * (0.06f * (1f - rp * 0.4f)),
                            center = Offset(w / 2f + spread, flameY)
                        )
                    }
                }
                5, 7 -> { // 하트 뿅뿅 & 부끄부끄 핑크 파티클
                    for (i in 0 until 6) {
                        val angle = (i * 60.0 - 90.0) * Math.PI / 180.0
                        val dist = w * (0.18f + rp * 0.30f)
                        val hx = center.x + (cos(angle) * dist).toFloat()
                        val hy = center.y + (sin(angle) * dist).toFloat() - rp * h * 0.12f
                        val hc = HEART_FX_COLORS[i % HEART_FX_COLORS.size].copy(alpha = alpha)
                        val r = w * 0.034f
                        drawCircle(hc, r, Offset(hx - r * 0.6f, hy))
                        drawCircle(hc, r, Offset(hx + r * 0.6f, hy))
                        drawCircle(hc, r * 0.9f, Offset(hx, hy + r * 0.7f))
                    }
                }
                9, 23 -> { // 번개 대시 & 천재 유레카 번뜩임
                    val boltColor = if (activeReactionType == 9) Color(0xFF38BDF8) else Color(0xFFFACC15)
                    for (i in 0 until 8) {
                        val angle = (i * 45.0) * Math.PI / 180.0
                        val r1 = w * (0.18f + rp * 0.12f)
                        val r2 = w * (0.30f + rp * 0.22f)
                        drawLine(
                            color = boltColor.copy(alpha = alpha),
                            start = Offset(center.x + (cos(angle) * r1).toFloat(), center.y + (sin(angle) * r1).toFloat()),
                            end = Offset(center.x + (cos(angle) * r2).toFloat(), center.y + (sin(angle) * r2).toFloat()),
                            strokeWidth = w * 0.032f,
                            cap = StrokeCap.Round
                        )
                    }
                }
                15 -> { // 무지개 아치!
                    RAINBOW_ARC_COLORS.forEachIndexed { idx, col ->
                        val inset = w * (0.04f + idx * 0.032f)
                        drawArc(
                            color = col.copy(alpha = alpha * 0.85f),
                            startAngle = 180f,
                            sweepAngle = 180f * (0.4f + rp * 0.6f).coerceAtMost(1f),
                            useCenter = false,
                            topLeft = Offset(inset, h * 0.14f + inset * 0.5f),
                            size = Size((w - inset * 2f).coerceAtLeast(8f), (h * 0.72f - inset).coerceAtLeast(8f)),
                            style = Stroke(width = w * 0.026f, cap = StrokeCap.Round)
                        )
                    }
                }
                14, 2, 19, 20 -> { // 폭죽/댄스/노래/황금행진 컬러풀 콘페티
                    for (i in 0 until 12) {
                        val angle = (i * 30.0 + rp * 45.0) * Math.PI / 180.0
                        val dist = w * (0.14f + rp * 0.36f)
                        val px = center.x + (cos(angle) * dist).toFloat()
                        val py = center.y + (sin(angle) * dist).toFloat()
                        drawCircle(
                            color = CONFETTI_COLORS[i % CONFETTI_COLORS.size].copy(alpha = alpha),
                            radius = w * (0.038f * (1f - rp * 0.35f)),
                            center = Offset(px, py)
                        )
                    }
                }
                11, 18, 22 -> { // 용사 포효 / 파워업 / 비트박스 파동 링
                    val ringColor = when (activeReactionType) {
                        11 -> Color(0xFFEF4444)
                        18 -> Color(0xFF10B981)
                        else -> Color(0xFF8B5CF6)
                    }
                    repeat(2) { ringIdx ->
                        val offset = (rp + ringIdx * 0.25f).coerceAtMost(1f)
                        drawCircle(
                            color = ringColor.copy(alpha = (1f - offset) * 0.8f),
                            radius = w * (0.18f + offset * 0.34f),
                            center = center,
                            style = Stroke(width = w * 0.035f)
                        )
                    }
                }
                10, 17, 21 -> { // 졸림/달빛/우주 몽환 버블
                    val bubbleColor = when (activeReactionType) {
                        10 -> Color(0xFF93C5FD)
                        17 -> Color(0xFFE0E7FF)
                        else -> Color(0xFFC084FC)
                    }
                    for (i in 0 until 5) {
                        val bx = w * (0.28f + i * 0.12f)
                        val by = h * (0.52f - rp * 0.34f - (i % 3) * 0.06f)
                        drawCircle(
                            color = bubbleColor.copy(alpha = alpha * 0.85f),
                            radius = w * (0.025f + (i % 3) * 0.012f),
                            center = Offset(bx, by),
                            style = Stroke(width = w * 0.018f)
                        )
                    }
                }
                else -> { // 깜짝/공중제비/별빛/닌자/팽이/윙크 스타버스트 링
                    val accentFx = when (activeReactionType) {
                        1, 13 -> Color(0xFF38BDF8)
                        6 -> Color(0xFFA855F7)
                        16 -> Color(0xFF475569)
                        else -> Color(0xFFFACC15)
                    }
                    drawCircle(
                        color = accentFx.copy(alpha = alpha * 0.75f),
                        radius = w * (0.22f + rp * 0.28f),
                        center = center,
                        style = Stroke(width = w * 0.032f)
                    )
                    for (i in 0 until 8) {
                        val angle = (i * 45.0 + rp * 60.0) * Math.PI / 180.0
                        val dist = w * (0.18f + rp * 0.32f)
                        drawCircle(
                            color = (if (i % 2 == 0) accentFx else Color.White).copy(alpha = alpha),
                            radius = w * 0.034f * (1f - rp * 0.35f),
                            center = Offset(
                                center.x + (cos(angle) * dist).toFloat(),
                                center.y + (sin(angle) * dist).toFloat()
                            )
                        )
                    }
                }
            }
        }

        // Golden victory halo & orbiting celebration confetti when hero wins!
        if (isVictory) {
            val vp = victoryPhase.value
            val haloAlpha = (0.45f + 0.35f * sin(vp * Math.PI).toFloat()).coerceIn(0.2f, 0.9f)
            drawCircle(
                color = Color(0xFFFACC15).copy(alpha = haloAlpha),
                radius = w * (0.34f + 0.05f * sin(vp * Math.PI).toFloat()),
                center = Offset(w / 2f, h * 0.50f),
                style = Stroke(width = w * 0.032f)
            )
            for (i in 0 until 10) {
                val angle = (i * 36.0 + vp * 360.0) * Math.PI / 180.0
                val dist = w * (0.36f + (i % 2) * 0.07f)
                val sx = w / 2f + (cos(angle) * dist).toFloat()
                val sy = h * 0.48f + (sin(angle) * dist).toFloat()
                drawCircle(
                    color = CONFETTI_COLORS[i % CONFETTI_COLORS.size].copy(alpha = 0.92f),
                    radius = w * (if (i % 2 == 0) 0.034f else 0.024f),
                    center = Offset(sx, sy)
                )
            }
        }
    }
}
