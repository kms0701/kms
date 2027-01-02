package com.mathmonsterrpg.app.ui.screens

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mathmonsterrpg.app.model.ColoringCategory
import com.mathmonsterrpg.app.model.ColoringTemplate
import com.mathmonsterrpg.app.model.MiniGameDifficulty
import com.mathmonsterrpg.app.ui.theme.AccentEmerald
import com.mathmonsterrpg.app.ui.theme.PrimaryIndigo
import com.mathmonsterrpg.app.ui.theme.SecondaryAmber
import com.mathmonsterrpg.app.ui.theme.TextDark
import com.mathmonsterrpg.app.ui.theme.TextMuted
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

private data class CrayonColor(val name: String, val color: Color)

private val COLORING_PALETTE = listOf(
    CrayonColor("빨강", Color(0xFFEF4444)),
    CrayonColor("주황", Color(0xFFF97316)),
    CrayonColor("노랑", Color(0xFFFACC15)),
    CrayonColor("연두", Color(0xFF84CC16)),
    CrayonColor("초록", Color(0xFF22C55E)),
    CrayonColor("민트", Color(0xFF14B8A6)),
    CrayonColor("하늘", Color(0xFF38BDF8)),
    CrayonColor("파랑", Color(0xFF3B82F6)),
    CrayonColor("보라", Color(0xFFA855F7)),
    CrayonColor("분홍", Color(0xFFEC4899)),
    CrayonColor("갈색", Color(0xFFA16207)),
    CrayonColor("하양", Color(0xFFFFFBEB))
)

private val UNCOLORED_FILL = Color(0xFFF8FAFC)
private val OUTLINE_COLOR = Color(0xFF1E293B)

@Composable
fun ColoringBookGame(
    difficulty: MiniGameDifficulty,
    nonce: Int,
    onTap: () -> Unit,
    onCrySound: (String) -> Unit,
    onWin: () -> Unit
) {
    var selectedCategory by remember { mutableStateOf(ColoringCategory.CHARACTER) }
    var selectedTemplate by remember { mutableStateOf(ColoringTemplate.CAT) }
    var selectedCrayon by remember { mutableStateOf(COLORING_PALETTE[1]) }
    val partColors = remember { mutableStateMapOf<Int, Color>() }
    var hasPlayedCompleteCry by remember { mutableStateOf(false) }
    var rewardClaimed by remember { mutableStateOf(false) }
    var cryPulseCount by remember { mutableIntStateOf(0) }

    LaunchedEffect(nonce, selectedTemplate) {
        partColors.clear()
        hasPlayedCompleteCry = false
        rewardClaimed = false
    }

    val totalParts = selectedTemplate.partNames.size
    val coloredCount = partColors.size
    val isComplete = coloredCount >= totalParts

    // Automatically play the animal / nature cry sound the moment all parts are colored!
    LaunchedEffect(isComplete, selectedTemplate) {
        if (isComplete && !hasPlayedCompleteCry) {
            hasPlayedCompleteCry = true
            cryPulseCount++
            onCrySound(selectedTemplate.cryId)
        }
    }

    val infiniteTransition = rememberInfiniteTransition(label = "coloring_alive")
    val animPhase by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1600, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "coloring_phase"
    )
    val bounceVal by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 520, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "coloring_bounce"
    )

    val templatesInCategory = remember(selectedCategory) {
        ColoringTemplate.entries.filter { it.category == selectedCategory }
    }

    fun paintPart(partIndex: Int) {
        if (partIndex !in 0 until totalParts) return
        partColors[partIndex] = selectedCrayon.color
        onTap()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // Category Tabs: 캐릭터 색칠 / 자연환경 색칠
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            ColoringCategory.entries.forEach { cat ->
                val active = selectedCategory == cat
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(12.dp))
                        .background(if (active) PrimaryIndigo else Color.White)
                        .border(1.dp, if (active) PrimaryIndigo else Color(0xFFE2E8F0), RoundedCornerShape(12.dp))
                        .clickable {
                            selectedCategory = cat
                            val first = ColoringTemplate.entries.first { it.category == cat }
                            selectedTemplate = first
                            onTap()
                        }
                        .padding(vertical = 8.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "${cat.emoji} ${cat.displayName}",
                        color = if (active) Color.White else TextDark,
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 13.sp
                    )
                }
            }
        }

        // Template Chips (4 Characters or 4 Nature Environments)
        LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            items(templatesInCategory, key = { it.id }) { tpl ->
                val active = selectedTemplate == tpl
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(12.dp))
                        .background(if (active) SecondaryAmber else Color.White)
                        .border(1.dp, if (active) SecondaryAmber else Color(0xFFE2E8F0), RoundedCornerShape(12.dp))
                        .clickable {
                            selectedTemplate = tpl
                            onTap()
                        }
                        .padding(horizontal = 11.dp, vertical = 7.dp)
                ) {
                    Text(
                        text = "${tpl.emoji} ${tpl.displayName}",
                        color = if (active) Color.White else TextDark,
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp
                    )
                }
            }
        }

        // Progress Bar
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = if (isComplete) {
                    "🎉 색칠 완성! 그림이 살아 움직이고 울음소리가 나요!"
                } else {
                    "🖍️ 그림이나 아래 부위 버튼을 눌러 색칠해요 ($coloredCount / $totalParts)"
                },
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = if (isComplete) AccentEmerald else PrimaryIndigo
            )
            if (coloredCount > 0) {
                Text(
                    text = "지우기",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextMuted,
                    modifier = Modifier.clickable {
                        partColors.clear()
                        hasPlayedCompleteCry = false
                        onTap()
                    }
                )
            }
        }
        LinearProgressIndicator(
            progress = { coloredCount.toFloat() / totalParts.toFloat() },
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .clip(RoundedCornerShape(4.dp)),
            color = if (isComplete) AccentEmerald else PrimaryIndigo,
            trackColor = Color(0xFFE2E8F0)
        )

        // Interactive Coloring Canvas (comes alive with movement when 100% colored!)
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(255.dp)
                    .padding(10.dp)
            ) {
                Canvas(
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(RoundedCornerShape(16.dp))
                        .background(Color(0xFFF8FAFC))
                        .border(
                            width = if (isComplete) 3.dp else 1.5.dp,
                            color = if (isComplete) AccentEmerald else Color(0xFFCBD5E1),
                            shape = RoundedCornerShape(16.dp)
                        )
                        .pointerInput(selectedTemplate, selectedCrayon) {
                            detectTapGestures { tapOffset ->
                                val nx = (tapOffset.x / size.width).coerceIn(0f, 1f)
                                val ny = (tapOffset.y / size.height).coerceIn(0f, 1f)
                                val hitPart = hitTestColoringPart(selectedTemplate, nx, ny)
                                paintPart(hitPart)
                            }
                        }
                ) {
                    val alive = isComplete
                    val livePhase = if (alive) animPhase else 0f
                    val liveBounce = if (alive) bounceVal else 0f
                    val colorFor: (Int) -> Color = { idx -> partColors[idx] ?: UNCOLORED_FILL }

                    when (selectedTemplate) {
                        ColoringTemplate.CAT -> drawColoringCat(colorFor, alive, livePhase, liveBounce)
                        ColoringTemplate.DOG -> drawColoringDog(colorFor, alive, livePhase, liveBounce)
                        ColoringTemplate.RABBIT -> drawColoringRabbit(colorFor, alive, livePhase, liveBounce)
                        ColoringTemplate.MANDU_SQUIRREL -> drawColoringManduSquirrel(colorFor, alive, livePhase, liveBounce)
                        ColoringTemplate.FLOWER_MEADOW -> drawColoringFlowerMeadow(colorFor, alive, livePhase, liveBounce)
                        ColoringTemplate.OCEAN_REEF -> drawColoringOceanReef(colorFor, alive, livePhase, liveBounce)
                        ColoringTemplate.STARRY_FOREST -> drawColoringStarryForest(colorFor, alive, livePhase, liveBounce)
                        ColoringTemplate.SNOW_MOUNTAIN -> drawColoringSnowMountain(colorFor, alive, livePhase, liveBounce)
                    }

                    // Joyful floating sparkles & musical notes when coloring is complete!
                    if (alive) {
                        drawAliveSparkles(livePhase)
                    }
                }
            }
        }

        // Cry Speech Bubble & Replay Cry / Claim Reward buttons when complete!
        if (isComplete) {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFECFDF5)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "${selectedTemplate.emoji} \"${selectedTemplate.crySpeech}\"",
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 13.sp,
                        color = Color(0xFF065F46)
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedButton(
                            onClick = {
                                cryPulseCount++
                                onCrySound(selectedTemplate.cryId)
                            },
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("🔊 울음소리 다시 듣기", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                        }
                        if (!rewardClaimed) {
                            Button(
                                onClick = {
                                    rewardClaimed = true
                                    onWin()
                                },
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = AccentEmerald),
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("🎁 보상 받기 (+${difficulty.goldReward}G)", fontWeight = FontWeight.ExtraBold, fontSize = 12.sp)
                            }
                        }
                    }
                }
            }
        }

        // Quick-tap Part Buttons (super easy for elementary kids to hit every region!)
        LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            items(totalParts) { idx ->
                val partName = selectedTemplate.partNames[idx]
                val painted = partColors[idx]
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .clip(RoundedCornerShape(10.dp))
                        .background(if (painted != null) Color(0xFFEEF2FF) else Color.White)
                        .border(1.dp, if (painted != null) PrimaryIndigo else Color(0xFFCBD5E1), RoundedCornerShape(10.dp))
                        .clickable { paintPart(idx) }
                        .padding(horizontal = 9.dp, vertical = 6.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(12.dp)
                            .clip(CircleShape)
                            .background(painted ?: UNCOLORED_FILL)
                            .border(1.dp, OUTLINE_COLOR, CircleShape)
                    )
                    Spacer(modifier = Modifier.width(5.dp))
                    Text(
                        text = if (painted != null) "$partName ✓" else partName,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextDark
                    )
                }
            }
        }

        // 12-Color Crayon Palette
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(10.dp)) {
                Text(
                    text = "🎨 크레파스 선택: ${selectedCrayon.name}",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = TextDark
                )
                Spacer(modifier = Modifier.height(6.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(COLORING_PALETTE, key = { it.name }) { crayon ->
                        val active = selectedCrayon == crayon
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.clickable {
                                selectedCrayon = crayon
                                onTap()
                            }
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(if (active) 36.dp else 30.dp)
                                    .clip(CircleShape)
                                    .background(crayon.color)
                                    .border(
                                        width = if (active) 3.dp else 1.5.dp,
                                        color = if (active) PrimaryIndigo else Color(0xFF94A3B8),
                                        shape = CircleShape
                                    )
                            )
                            Text(
                                text = crayon.name,
                                fontSize = 10.sp,
                                fontWeight = if (active) FontWeight.ExtraBold else FontWeight.Medium,
                                color = if (active) PrimaryIndigo else TextMuted
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))
    }
}

internal fun hitTestColoringPart(template: ColoringTemplate, nx: Float, ny: Float): Int {
    return when (template.category) {
        ColoringCategory.CHARACTER -> when {
            ny < 0.24f && nx in 0.36f..0.64f -> 5 // 왕관 / 스카프 / 리본 / 앞치마
            ny < 0.34f -> 0 // 귀
            ny < 0.58f && nx in 0.30f..0.70f -> 1 // 얼굴
            nx > 0.68f -> 3 // 꼬리
            nx < 0.30f -> 4 // 망토 / 당근 / 도토리
            ny < 0.68f && template == ColoringTemplate.DOG -> 2 // 볼·코
            else -> 2 // 몸통
        }
        ColoringCategory.NATURE -> when (template) {
            ColoringTemplate.FLOWER_MEADOW -> when {
                nx > 0.72f && ny < 0.34f -> 1 // 태양
                ny < 0.42f && nx in 0.20f..0.72f -> 2 // 무지개
                ny < 0.48f -> 0 // 하늘
                nx > 0.68f -> 5 // 나무
                nx < 0.42f && ny > 0.52f -> 4 // 꽃잎
                else -> 3 // 초록 언덕
            }
            ColoringTemplate.OCEAN_REEF -> when {
                ny < 0.22f -> 2 // 햇살
                ny < 0.36f -> 1 // 파도
                nx in 0.32f..0.72f && ny in 0.36f..0.66f -> 4 // 돌고래
                ny > 0.76f -> 5 // 모래·조개
                nx < 0.35f || nx > 0.70f -> 3 // 산호초
                else -> 0 // 바다
            }
            ColoringTemplate.STARRY_FOREST -> when {
                nx < 0.30f && ny < 0.34f -> 1 // 초승달
                ny < 0.36f && nx > 0.55f -> 2 // 별빛
                ny < 0.46f -> 0 // 밤하늘
                nx > 0.62f && ny in 0.44f..0.82f -> 5 // 부엉이
                nx in 0.30f..0.62f && ny > 0.56f -> 4 // 캠핑 텐트
                else -> 3 // 소나무
            }
            ColoringTemplate.SNOW_MOUNTAIN -> when {
                ny < 0.34f -> 0 // 오로라 하늘
                ny < 0.52f && nx in 0.30f..0.70f -> 2 // 눈 봉우리
                nx < 0.32f && ny > 0.56f -> 4 // 전나무
                nx in 0.34f..0.62f && ny > 0.56f -> 3 // 눈사람
                nx > 0.64f && ny > 0.56f -> 5 // 아기 여우
                else -> 1 // 설산
            }
            else -> 0
        }
    }
}

private fun DrawScope.drawAliveSparkles(phase: Float) {
    val w = size.width
    val h = size.height
    val colors = listOf(Color(0xFFFACC15), Color(0xFFEC4899), Color(0xFF38BDF8), Color(0xFF22C55E))
    for (i in 0 until 8) {
        val angle = (phase * 2.0 * PI + i * (PI / 4.0))
        val cx = w * (0.14f + 0.11f * i)
        val cy = h * (0.14f + 0.08f * sin(angle).toFloat())
        val r = 4.5f + 2.5f * cos(angle).toFloat()
        drawCircle(color = colors[i % colors.size].copy(alpha = 0.85f), radius = r, center = Offset(cx, cy))
    }
}

private fun DrawScope.drawColoringCat(colorFor: (Int) -> Color, alive: Boolean, phase: Float, bounce: Float) {
    val w = size.width
    val h = size.height
    val jumpY = if (alive) -bounce * h * 0.06f else 0f
    val tilt = if (alive) sin(phase * 2.0 * PI).toFloat() * 6f else 0f
    val tailWag = if (alive) sin(phase * 4.0 * PI).toFloat() * 18f else 0f

    translate(top = jumpY) {
        rotate(degrees = tilt, pivot = Offset(w * 0.5f, h * 0.65f)) {
            // 4: 망토
            val capePath = Path().apply {
                moveTo(w * 0.34f, h * 0.58f)
                lineTo(w * 0.18f, h * 0.86f)
                lineTo(w * 0.82f, h * 0.86f)
                lineTo(w * 0.66f, h * 0.58f)
                close()
            }
            drawPath(capePath, colorFor(4))
            drawPath(capePath, OUTLINE_COLOR, style = Stroke(width = 4f))

            // 3: 꼬리
            rotate(degrees = tailWag, pivot = Offset(w * 0.64f, h * 0.76f)) {
                drawRoundRect(
                    color = colorFor(3),
                    topLeft = Offset(w * 0.64f, h * 0.62f),
                    size = Size(w * 0.16f, h * 0.09f),
                    cornerRadius = CornerRadius(18f, 18f)
                )
                drawRoundRect(
                    color = OUTLINE_COLOR,
                    topLeft = Offset(w * 0.64f, h * 0.62f),
                    size = Size(w * 0.16f, h * 0.09f),
                    cornerRadius = CornerRadius(18f, 18f),
                    style = Stroke(width = 4f)
                )
            }

            // 2: 몸통
            drawOval(colorFor(2), Offset(w * 0.35f, h * 0.56f), Size(w * 0.30f, h * 0.30f))
            drawOval(OUTLINE_COLOR, Offset(w * 0.35f, h * 0.56f), Size(w * 0.30f, h * 0.30f), style = Stroke(4f))

            // 0: 귀 (좌/우)
            val leftEar = Path().apply {
                moveTo(w * 0.35f, h * 0.36f); lineTo(w * 0.31f, h * 0.18f); lineTo(w * 0.45f, h * 0.28f); close()
            }
            val rightEar = Path().apply {
                moveTo(w * 0.65f, h * 0.36f); lineTo(w * 0.69f, h * 0.18f); lineTo(w * 0.55f, h * 0.28f); close()
            }
            drawPath(leftEar, colorFor(0)); drawPath(leftEar, OUTLINE_COLOR, style = Stroke(4f))
            drawPath(rightEar, colorFor(0)); drawPath(rightEar, OUTLINE_COLOR, style = Stroke(4f))

            // 1: 얼굴
            drawCircle(colorFor(1), radius = h * 0.17f, center = Offset(w * 0.5f, h * 0.43f))
            drawCircle(OUTLINE_COLOR, radius = h * 0.17f, center = Offset(w * 0.5f, h * 0.43f), style = Stroke(4f))

            // 5: 왕관
            val crown = Path().apply {
                moveTo(w * 0.42f, h * 0.25f)
                lineTo(w * 0.44f, h * 0.12f)
                lineTo(w * 0.50f, h * 0.19f)
                lineTo(w * 0.56f, h * 0.12f)
                lineTo(w * 0.58f, h * 0.25f)
                close()
            }
            drawPath(crown, colorFor(5)); drawPath(crown, OUTLINE_COLOR, style = Stroke(3.5f))

            // 눈·코·입 (완성 시 활짝 웃는 표정!)
            drawHappyFace(w * 0.5f, h * 0.43f, h * 0.16f, alive)
        }
    }
}

private fun DrawScope.drawColoringDog(colorFor: (Int) -> Color, alive: Boolean, phase: Float, bounce: Float) {
    val w = size.width
    val h = size.height
    val jumpY = if (alive) -bounce * h * 0.06f else 0f
    val earFlop = if (alive) sin(phase * 4.0 * PI).toFloat() * 10f else 0f

    translate(top = jumpY) {
        // 4: 꼬리
        rotate(degrees = if (alive) sin(phase * 6.0 * PI).toFloat() * 22f else 0f, pivot = Offset(w * 0.65f, h * 0.72f)) {
            drawOval(colorFor(4), Offset(w * 0.65f, h * 0.60f), Size(w * 0.15f, h * 0.11f))
            drawOval(OUTLINE_COLOR, Offset(w * 0.65f, h * 0.60f), Size(w * 0.15f, h * 0.11f), style = Stroke(4f))
        }
        // 3: 몸통
        drawOval(colorFor(3), Offset(w * 0.34f, h * 0.56f), Size(w * 0.32f, h * 0.30f))
        drawOval(OUTLINE_COLOR, Offset(w * 0.34f, h * 0.56f), Size(w * 0.32f, h * 0.30f), style = Stroke(4f))
        // 5: 스카프
        drawRoundRect(colorFor(5), Offset(w * 0.36f, h * 0.54f), Size(w * 0.28f, h * 0.09f), CornerRadius(14f, 14f))
        drawRoundRect(OUTLINE_COLOR, Offset(w * 0.36f, h * 0.54f), Size(w * 0.28f, h * 0.09f), CornerRadius(14f, 14f), style = Stroke(3.5f))
        // 0: 귀
        rotate(degrees = -earFlop, pivot = Offset(w * 0.34f, h * 0.34f)) {
            drawOval(colorFor(0), Offset(w * 0.24f, h * 0.25f), Size(w * 0.12f, h * 0.22f))
            drawOval(OUTLINE_COLOR, Offset(w * 0.24f, h * 0.25f), Size(w * 0.12f, h * 0.22f), style = Stroke(4f))
        }
        rotate(degrees = earFlop, pivot = Offset(w * 0.66f, h * 0.34f)) {
            drawOval(colorFor(0), Offset(w * 0.64f, h * 0.25f), Size(w * 0.12f, h * 0.22f))
            drawOval(OUTLINE_COLOR, Offset(w * 0.64f, h * 0.25f), Size(w * 0.12f, h * 0.22f), style = Stroke(4f))
        }
        // 1: 얼굴
        drawCircle(colorFor(1), radius = h * 0.18f, center = Offset(w * 0.5f, h * 0.40f))
        drawCircle(OUTLINE_COLOR, radius = h * 0.18f, center = Offset(w * 0.5f, h * 0.40f), style = Stroke(4f))
        // 2: 볼·코
        drawOval(colorFor(2), Offset(w * 0.40f, h * 0.42f), Size(w * 0.20f, h * 0.12f))
        drawOval(OUTLINE_COLOR, Offset(w * 0.40f, h * 0.42f), Size(w * 0.20f, h * 0.12f), style = Stroke(3f))
        drawHappyFace(w * 0.5f, h * 0.39f, h * 0.16f, alive)
    }
}

private fun DrawScope.drawColoringRabbit(colorFor: (Int) -> Color, alive: Boolean, phase: Float, bounce: Float) {
    val w = size.width
    val h = size.height
    val hopY = if (alive) -bounce * h * 0.08f else 0f

    translate(top = hopY) {
        // 3: 솜털 꼬리
        drawCircle(colorFor(3), radius = h * 0.06f, center = Offset(w * 0.68f, h * 0.74f))
        drawCircle(OUTLINE_COLOR, radius = h * 0.06f, center = Offset(w * 0.68f, h * 0.74f), style = Stroke(3.5f))
        // 2: 몸통
        drawOval(colorFor(2), Offset(w * 0.36f, h * 0.56f), Size(w * 0.28f, h * 0.30f))
        drawOval(OUTLINE_COLOR, Offset(w * 0.36f, h * 0.56f), Size(w * 0.28f, h * 0.30f), style = Stroke(4f))
        // 4: 당근
        val carrot = Path().apply {
            moveTo(w * 0.22f, h * 0.58f); lineTo(w * 0.33f, h * 0.64f); lineTo(w * 0.24f, h * 0.82f); close()
        }
        drawPath(carrot, colorFor(4)); drawPath(carrot, OUTLINE_COLOR, style = Stroke(3.5f))
        // 0: 긴 귀
        val earSway = if (alive) sin(phase * 4.0 * PI).toFloat() * 8f else 0f
        rotate(degrees = -earSway, pivot = Offset(w * 0.42f, h * 0.30f)) {
            drawOval(colorFor(0), Offset(w * 0.37f, h * 0.08f), Size(w * 0.09f, h * 0.26f))
            drawOval(OUTLINE_COLOR, Offset(w * 0.37f, h * 0.08f), Size(w * 0.09f, h * 0.26f), style = Stroke(4f))
        }
        rotate(degrees = earSway, pivot = Offset(w * 0.58f, h * 0.30f)) {
            drawOval(colorFor(0), Offset(w * 0.54f, h * 0.08f), Size(w * 0.09f, h * 0.26f))
            drawOval(OUTLINE_COLOR, Offset(w * 0.54f, h * 0.08f), Size(w * 0.09f, h * 0.26f), style = Stroke(4f))
        }
        // 1: 얼굴
        drawCircle(colorFor(1), radius = h * 0.16f, center = Offset(w * 0.5f, h * 0.43f))
        drawCircle(OUTLINE_COLOR, radius = h * 0.16f, center = Offset(w * 0.5f, h * 0.43f), style = Stroke(4f))
        // 5: 리본
        drawOval(colorFor(5), Offset(w * 0.43f, h * 0.24f), Size(w * 0.14f, h * 0.07f))
        drawOval(OUTLINE_COLOR, Offset(w * 0.43f, h * 0.24f), Size(w * 0.14f, h * 0.07f), style = Stroke(3.5f))
        drawHappyFace(w * 0.5f, h * 0.43f, h * 0.15f, alive)
    }
}

private fun DrawScope.drawColoringManduSquirrel(colorFor: (Int) -> Color, alive: Boolean, phase: Float, bounce: Float) {
    val w = size.width
    val h = size.height
    val jumpY = if (alive) -bounce * h * 0.06f else 0f
    val tailBounce = if (alive) sin(phase * 4.0 * PI).toFloat() * 14f else 0f

    translate(top = jumpY) {
        // 3: 복슬 꼬리
        rotate(degrees = tailBounce, pivot = Offset(w * 0.64f, h * 0.70f)) {
            drawOval(colorFor(3), Offset(w * 0.60f, h * 0.34f), Size(w * 0.24f, h * 0.42f))
            drawOval(OUTLINE_COLOR, Offset(w * 0.60f, h * 0.34f), Size(w * 0.24f, h * 0.42f), style = Stroke(4f))
        }
        // 2: 동글 만두 몸통
        drawOval(colorFor(2), Offset(w * 0.31f, h * 0.52f), Size(w * 0.36f, h * 0.34f))
        drawOval(OUTLINE_COLOR, Offset(w * 0.31f, h * 0.52f), Size(w * 0.36f, h * 0.34f), style = Stroke(4f))
        // 5: 앞치마
        drawRoundRect(colorFor(5), Offset(w * 0.40f, h * 0.62f), Size(w * 0.18f, h * 0.18f), CornerRadius(12f, 12f))
        drawRoundRect(OUTLINE_COLOR, Offset(w * 0.40f, h * 0.62f), Size(w * 0.18f, h * 0.18f), CornerRadius(12f, 12f), style = Stroke(3f))
        // 4: 도토리
        drawCircle(colorFor(4), radius = h * 0.07f, center = Offset(w * 0.25f, h * 0.68f))
        drawCircle(OUTLINE_COLOR, radius = h * 0.07f, center = Offset(w * 0.25f, h * 0.68f), style = Stroke(3.5f))
        // 0: 만두 귀
        drawCircle(colorFor(0), radius = h * 0.08f, center = Offset(w * 0.37f, h * 0.24f))
        drawCircle(OUTLINE_COLOR, radius = h * 0.08f, center = Offset(w * 0.37f, h * 0.24f), style = Stroke(4f))
        drawCircle(colorFor(0), radius = h * 0.08f, center = Offset(w * 0.61f, h * 0.24f))
        drawCircle(OUTLINE_COLOR, radius = h * 0.08f, center = Offset(w * 0.61f, h * 0.24f), style = Stroke(4f))
        // 1: 만두 얼굴
        drawOval(colorFor(1), Offset(w * 0.32f, h * 0.24f), Size(w * 0.34f, h * 0.32f))
        drawOval(OUTLINE_COLOR, Offset(w * 0.32f, h * 0.24f), Size(w * 0.34f, h * 0.32f), style = Stroke(4f))
        drawHappyFace(w * 0.49f, h * 0.41f, h * 0.15f, alive)
    }
}

private fun DrawScope.drawColoringFlowerMeadow(colorFor: (Int) -> Color, alive: Boolean, phase: Float, bounce: Float) {
    val w = size.width
    val h = size.height
    val sway = if (alive) sin(phase * 2.0 * PI).toFloat() * 10f else 0f

    // 0: 하늘
    drawRect(colorFor(0), Offset.Zero, Size(w, h * 0.62f))
    // 2: 무지개 아치
    drawArc(
        color = colorFor(2),
        startAngle = 180f,
        sweepAngle = 180f,
        useCenter = false,
        topLeft = Offset(w * 0.14f, h * 0.18f),
        size = Size(w * 0.66f, h * 0.66f),
        style = Stroke(width = if (alive) 22f + bounce * 6f else 22f)
    )
    drawArc(
        color = OUTLINE_COLOR,
        startAngle = 180f,
        sweepAngle = 180f,
        useCenter = false,
        topLeft = Offset(w * 0.14f, h * 0.18f),
        size = Size(w * 0.66f, h * 0.66f),
        style = Stroke(width = 3f)
    )
    // 1: 태양
    rotate(degrees = if (alive) phase * 360f else 0f, pivot = Offset(w * 0.82f, h * 0.20f)) {
        drawCircle(colorFor(1), radius = h * 0.11f, center = Offset(w * 0.82f, h * 0.20f))
        drawCircle(OUTLINE_COLOR, radius = h * 0.11f, center = Offset(w * 0.82f, h * 0.20f), style = Stroke(3.5f))
    }
    // 3: 초록 언덕
    drawOval(colorFor(3), Offset(-w * 0.15f, h * 0.56f), Size(w * 1.3f, h * 0.65f))
    drawOval(OUTLINE_COLOR, Offset(-w * 0.15f, h * 0.56f), Size(w * 1.3f, h * 0.65f), style = Stroke(4f))
    // 5: 나무
    drawRect(Color(0xFF92400E), Offset(w * 0.74f, h * 0.52f), Size(w * 0.06f, h * 0.24f))
    translate(left = sway * 0.35f) {
        drawCircle(colorFor(5), radius = h * 0.14f, center = Offset(w * 0.77f, h * 0.44f))
        drawCircle(OUTLINE_COLOR, radius = h * 0.14f, center = Offset(w * 0.77f, h * 0.44f), style = Stroke(4f))
    }
    // 4: 큰 꽃잎 (바람에 살랑살랑)
    drawLine(Color(0xFF15803D), Offset(w * 0.28f, h * 0.68f), Offset(w * 0.28f, h * 0.86f), strokeWidth = 6f)
    rotate(degrees = sway, pivot = Offset(w * 0.28f, h * 0.64f)) {
        for (i in 0 until 6) {
            val a = i * 60.0 * PI / 180.0
            val px = w * 0.28f + cos(a).toFloat() * h * 0.08f
            val py = h * 0.64f + sin(a).toFloat() * h * 0.08f
            drawCircle(colorFor(4), radius = h * 0.055f, center = Offset(px, py))
            drawCircle(OUTLINE_COLOR, radius = h * 0.055f, center = Offset(px, py), style = Stroke(2.5f))
        }
        drawCircle(Color(0xFFFACC15), radius = h * 0.05f, center = Offset(w * 0.28f, h * 0.64f))
    }
}

private fun DrawScope.drawColoringOceanReef(colorFor: (Int) -> Color, alive: Boolean, phase: Float, bounce: Float) {
    val w = size.width
    val h = size.height
    val waveShift = if (alive) sin(phase * 2.0 * PI).toFloat() * 14f else 0f

    // 0: 깊은 바다
    drawRect(colorFor(0), Offset.Zero, Size(w, h))
    // 2: 햇살
    drawOval(colorFor(2), Offset(w * 0.12f, -h * 0.06f), Size(w * 0.76f, h * 0.24f))
    drawOval(OUTLINE_COLOR, Offset(w * 0.12f, -h * 0.06f), Size(w * 0.76f, h * 0.24f), style = Stroke(3f))
    // 1: 파도
    translate(left = waveShift) {
        drawRoundRect(colorFor(1), Offset(-w * 0.08f, h * 0.22f), Size(w * 1.16f, h * 0.11f), CornerRadius(30f, 30f))
        drawRoundRect(OUTLINE_COLOR, Offset(-w * 0.08f, h * 0.22f), Size(w * 1.16f, h * 0.11f), CornerRadius(30f, 30f), style = Stroke(3f))
    }
    // 5: 모래·조개
    drawRect(colorFor(5), Offset(0f, h * 0.78f), Size(w, h * 0.22f))
    drawLine(OUTLINE_COLOR, Offset(0f, h * 0.78f), Offset(w, h * 0.78f), strokeWidth = 3.5f)
    // 3: 산호초 (좌/우)
    drawOval(colorFor(3), Offset(w * 0.08f, h * 0.54f), Size(w * 0.18f, h * 0.28f))
    drawOval(OUTLINE_COLOR, Offset(w * 0.08f, h * 0.54f), Size(w * 0.18f, h * 0.28f), style = Stroke(3.5f))
    drawOval(colorFor(3), Offset(w * 0.76f, h * 0.56f), Size(w * 0.16f, h * 0.26f))
    drawOval(OUTLINE_COLOR, Offset(w * 0.76f, h * 0.56f), Size(w * 0.16f, h * 0.26f), style = Stroke(3.5f))
    // 4: 돌고래 (완성 시 점프!)
    translate(top = if (alive) -bounce * h * 0.09f else 0f) {
        rotate(degrees = if (alive) sin(phase * 2.0 * PI).toFloat() * 12f else 0f, pivot = Offset(w * 0.5f, h * 0.52f)) {
            drawOval(colorFor(4), Offset(w * 0.30f, h * 0.42f), Size(w * 0.40f, h * 0.20f))
            drawOval(OUTLINE_COLOR, Offset(w * 0.30f, h * 0.42f), Size(w * 0.40f, h * 0.20f), style = Stroke(4f))
            drawCircle(OUTLINE_COLOR, radius = 5f, center = Offset(w * 0.40f, h * 0.50f))
        }
    }
}

private fun DrawScope.drawColoringStarryForest(colorFor: (Int) -> Color, alive: Boolean, phase: Float, bounce: Float) {
    val w = size.width
    val h = size.height

    // 0: 밤하늘
    drawRect(colorFor(0), Offset.Zero, Size(w, h))
    // 1: 초승달
    drawCircle(colorFor(1), radius = h * 0.11f, center = Offset(w * 0.18f, h * 0.22f))
    drawCircle(OUTLINE_COLOR, radius = h * 0.11f, center = Offset(w * 0.18f, h * 0.22f), style = Stroke(3.5f))
    // 2: 별빛 (반짝임)
    val starScale = if (alive) 1f + bounce * 0.35f else 1f
    listOf(Offset(w * 0.56f, h * 0.18f), Offset(w * 0.76f, h * 0.24f), Offset(w * 0.42f, h * 0.26f)).forEach { pt ->
        drawCircle(colorFor(2), radius = 12f * starScale, center = pt)
        drawCircle(OUTLINE_COLOR, radius = 12f * starScale, center = pt, style = Stroke(2.5f))
    }
    // 3: 소나무
    val pine = Path().apply {
        moveTo(w * 0.18f, h * 0.40f); lineTo(w * 0.05f, h * 0.84f); lineTo(w * 0.31f, h * 0.84f); close()
    }
    drawPath(pine, colorFor(3)); drawPath(pine, OUTLINE_COLOR, style = Stroke(4f))
    // 4: 캠핑 텐트
    val tent = Path().apply {
        moveTo(w * 0.46f, h * 0.54f); lineTo(w * 0.30f, h * 0.86f); lineTo(w * 0.62f, h * 0.86f); close()
    }
    drawPath(tent, colorFor(4)); drawPath(tent, OUTLINE_COLOR, style = Stroke(4f))
    // 5: 부엉이 (완성 시 깡총!)
    translate(top = if (alive) -bounce * h * 0.07f else 0f) {
        drawOval(colorFor(5), Offset(w * 0.66f, h * 0.48f), Size(w * 0.22f, h * 0.32f))
        drawOval(OUTLINE_COLOR, Offset(w * 0.66f, h * 0.48f), Size(w * 0.22f, h * 0.32f), style = Stroke(4f))
        drawHappyFace(w * 0.77f, h * 0.60f, h * 0.10f, alive)
    }
}

private fun DrawScope.drawColoringSnowMountain(colorFor: (Int) -> Color, alive: Boolean, phase: Float, bounce: Float) {
    val w = size.width
    val h = size.height

    // 0: 오로라 하늘
    drawRect(colorFor(0), Offset.Zero, Size(w, h * 0.65f))
    // 1: 큰 설산
    val mtn = Path().apply {
        moveTo(w * 0.50f, h * 0.18f); lineTo(w * 0.08f, h * 0.86f); lineTo(w * 0.92f, h * 0.86f); close()
    }
    drawPath(mtn, colorFor(1)); drawPath(mtn, OUTLINE_COLOR, style = Stroke(4f))
    // 2: 눈 봉우리
    val cap = Path().apply {
        moveTo(w * 0.50f, h * 0.18f); lineTo(w * 0.34f, h * 0.44f); lineTo(w * 0.66f, h * 0.44f); close()
    }
    drawPath(cap, colorFor(2)); drawPath(cap, OUTLINE_COLOR, style = Stroke(3.5f))
    // 4: 전나무
    val tree = Path().apply {
        moveTo(w * 0.18f, h * 0.52f); lineTo(w * 0.07f, h * 0.86f); lineTo(w * 0.29f, h * 0.86f); close()
    }
    drawPath(tree, colorFor(4)); drawPath(tree, OUTLINE_COLOR, style = Stroke(3.5f))
    // 3: 눈사람
    translate(top = if (alive) -bounce * h * 0.04f else 0f) {
        drawCircle(colorFor(3), radius = h * 0.10f, center = Offset(w * 0.47f, h * 0.76f))
        drawCircle(OUTLINE_COLOR, radius = h * 0.10f, center = Offset(w * 0.47f, h * 0.76f), style = Stroke(3.5f))
        drawCircle(colorFor(3), radius = h * 0.07f, center = Offset(w * 0.47f, h * 0.61f))
        drawCircle(OUTLINE_COLOR, radius = h * 0.07f, center = Offset(w * 0.47f, h * 0.61f), style = Stroke(3.5f))
    }
    // 5: 아기 여우
    translate(top = if (alive) -bounce * h * 0.07f else 0f) {
        drawCircle(colorFor(5), radius = h * 0.10f, center = Offset(w * 0.76f, h * 0.72f))
        drawCircle(OUTLINE_COLOR, radius = h * 0.10f, center = Offset(w * 0.76f, h * 0.72f), style = Stroke(3.5f))
        drawHappyFace(w * 0.76f, h * 0.72f, h * 0.09f, alive)
    }
}

private fun DrawScope.drawHappyFace(cx: Float, cy: Float, radius: Float, alive: Boolean) {
    val eyeDx = radius * 0.36f
    val eyeY = cy - radius * 0.10f
    if (alive) {
        // 활짝 웃는 눈 (^ ^)
        drawArc(OUTLINE_COLOR, 190f, 160f, false, Offset(cx - eyeDx - 8f, eyeY - 6f), Size(16f, 12f), style = Stroke(3.5f))
        drawArc(OUTLINE_COLOR, 190f, 160f, false, Offset(cx + eyeDx - 8f, eyeY - 6f), Size(16f, 12f), style = Stroke(3.5f))
    } else {
        drawCircle(OUTLINE_COLOR, radius = 5f, center = Offset(cx - eyeDx, eyeY))
        drawCircle(OUTLINE_COLOR, radius = 5f, center = Offset(cx + eyeDx, eyeY))
    }
    // 코 & 웃는 입
    drawCircle(Color(0xFFEC4899), radius = 4f, center = Offset(cx, cy + radius * 0.10f))
    drawArc(
        color = OUTLINE_COLOR,
        startAngle = 15f,
        sweepAngle = 150f,
        useCenter = false,
        topLeft = Offset(cx - radius * 0.25f, cy + radius * 0.10f),
        size = Size(radius * 0.50f, radius * 0.30f),
        style = Stroke(width = 3f)
    )
}
