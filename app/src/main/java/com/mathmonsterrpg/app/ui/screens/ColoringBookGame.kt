package com.mathmonsterrpg.app.ui.screens

import androidx.compose.animation.core.Animatable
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
import androidx.compose.runtime.mutableStateListOf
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mathmonsterrpg.app.model.ColoringCategory
import com.mathmonsterrpg.app.model.ColoringTemplate
import com.mathmonsterrpg.app.model.MiniGameDifficulty
import com.mathmonsterrpg.app.model.SavedColoringWork
import com.mathmonsterrpg.app.ui.theme.AccentEmerald
import com.mathmonsterrpg.app.ui.theme.DangerRose
import com.mathmonsterrpg.app.ui.theme.PrimaryIndigo
import com.mathmonsterrpg.app.ui.theme.SecondaryAmber
import com.mathmonsterrpg.app.ui.theme.TextDark
import com.mathmonsterrpg.app.ui.theme.TextMuted
import com.mathmonsterrpg.app.viewmodel.GameViewModel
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

internal fun coloringProgressPercent(coloredParts: Int, totalParts: Int): Int {
    if (totalParts <= 0) return 0
    return ((coloredParts.coerceIn(0, totalParts) * 100) / totalParts).coerceIn(0, 100)
}

@Composable
fun ColoringBookGame(
    difficulty: MiniGameDifficulty,
    nonce: Int,
    coloringDrafts: Map<String, Map<Int, Long>>,
    savedWorks: List<SavedColoringWork>,
    completedTemplateIds: Set<String>,
    onTap: () -> Unit,
    onCrySound: (String) -> Unit,
    onSaveDraft: (String, Map<Int, Long>) -> Unit,
    onClaimReward: (ColoringTemplate, Map<Int, Long>, MiniGameDifficulty, Int) -> Pair<Boolean, String>,
    onClaimQuizBonus: (String, Int) -> Pair<Boolean, String>
) {
    // 0 = 캐릭터 색칠, 1 = 자연환경 색칠, 2 = 내 작품 갤러리
    var activeTab by remember { mutableIntStateOf(0) }
    var selectedTemplate by remember { mutableStateOf(ColoringTemplate.CAT) }
    var selectedCrayon by remember { mutableStateOf(COLORING_PALETTE[1]) }
    val partColors = remember { mutableStateMapOf<Int, Color>() }
    val undoStack = remember { mutableStateListOf<Map<Int, Color>>() }
    val redoStack = remember { mutableStateListOf<Map<Int, Color>>() }

    var sessionId by remember { mutableIntStateOf(nonce + 1) }
    var hasPlayed75Cheer by remember { mutableStateOf(false) }
    var hasPlayedCompleteCry by remember { mutableStateOf(false) }
    var rewardMessage by remember { mutableStateOf("") }
    var rewardClaimed by remember { mutableStateOf(false) }
    var showEduFact by remember { mutableStateOf(false) }
    var quizAnswered by remember { mutableStateOf(false) }
    var quizResultMsg by remember { mutableStateOf("") }
    var tapBurstTrigger by remember { mutableIntStateOf(0) }
    var galleryPreviewWork by remember { mutableStateOf<SavedColoringWork?>(null) }

    // Restore auto-saved draft when switching templates
    LaunchedEffect(selectedTemplate) {
        partColors.clear()
        val draft = coloringDrafts[selectedTemplate.id]
        if (draft != null) {
            draft.forEach { (idx, hex) -> partColors[idx] = Color(hex.toInt()) }
        }
        undoStack.clear()
        redoStack.clear()
        hasPlayed75Cheer = partColors.size >= 4
        hasPlayedCompleteCry = partColors.size >= selectedTemplate.partNames.size
        rewardClaimed = false
        rewardMessage = ""
        showEduFact = false
        quizAnswered = false
        quizResultMsg = ""
        sessionId++
    }

    // Explicit restart via top "다시 시작" button
    LaunchedEffect(nonce) {
        if (nonce > 0) {
            partColors.clear()
            undoStack.clear()
            redoStack.clear()
            onSaveDraft(selectedTemplate.id, emptyMap())
            hasPlayed75Cheer = false
            hasPlayedCompleteCry = false
            rewardClaimed = false
            rewardMessage = ""
            showEduFact = false
            quizAnswered = false
            quizResultMsg = ""
            sessionId++
        }
    }

    val totalParts = selectedTemplate.partNames.size
    val coloredCount = partColors.size
    val progressPct = coloringProgressPercent(coloredCount, totalParts)
    val minCompleteParts = GameViewModel.minPartsForCompletion(totalParts)
    val canCelebrate = coloredCount >= minCompleteParts
    val isFullComplete = coloredCount >= totalParts

    // Progressive milestone reactions (75% cheer, 100% auto animal/nature cry!)
    LaunchedEffect(coloredCount, selectedTemplate) {
        if (progressPct in 75..99 && !hasPlayed75Cheer) {
            hasPlayed75Cheer = true
            onTap()
        }
        if (isFullComplete && !hasPlayedCompleteCry) {
            hasPlayedCompleteCry = true
            tapBurstTrigger++
            onCrySound(selectedTemplate.cryId)
        }
    }

    val tapBurstAnim = remember { Animatable(0f) }
    LaunchedEffect(tapBurstTrigger) {
        if (tapBurstTrigger > 0) {
            tapBurstAnim.snapTo(1f)
            tapBurstAnim.animateTo(0f, animationSpec = tween(durationMillis = 650, easing = FastOutSlowInEasing))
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

    fun persistCurrentDraft() {
        val hexMap = partColors.mapValues { (_, c) -> c.toArgb().toLong() and 0xFFFFFFFFL }
        onSaveDraft(selectedTemplate.id, hexMap)
    }

    fun paintPart(partIndex: Int) {
        if (partIndex !in 0 until totalParts) return
        val prevColor = partColors[partIndex]
        if (prevColor == selectedCrayon.color) {
            // If already completed & same color tapped, trigger fun interaction!
            if (canCelebrate) {
                tapBurstTrigger++
                showEduFact = !showEduFact
                onCrySound(selectedTemplate.cryId)
            }
            return
        }
        undoStack.add(partColors.toMap())
        if (undoStack.size > 20) undoStack.removeAt(0)
        redoStack.clear()
        partColors[partIndex] = selectedCrayon.color
        persistCurrentDraft()
        onTap()
    }

    fun undo() {
        if (undoStack.isEmpty()) return
        redoStack.add(partColors.toMap())
        val prev = undoStack.removeAt(undoStack.lastIndex)
        partColors.clear()
        partColors.putAll(prev)
        persistCurrentDraft()
        onTap()
    }

    fun redo() {
        if (redoStack.isEmpty()) return
        undoStack.add(partColors.toMap())
        val next = redoStack.removeAt(redoStack.lastIndex)
        partColors.clear()
        partColors.putAll(next)
        persistCurrentDraft()
        onTap()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // 3 Top Tabs: 캐릭터 색칠 / 자연환경 색칠 / 내 작품 갤러리
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            val tabs = listOf(
                Triple(0, "🐾 캐릭터", ColoringCategory.CHARACTER),
                Triple(1, "🌿 자연환경", ColoringCategory.NATURE),
                Triple(2, "🖼️ 갤러리(${savedWorks.size})", null)
            )
            tabs.forEach { (idx, label, cat) ->
                val active = activeTab == idx
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(12.dp))
                        .background(if (active) PrimaryIndigo else Color.White)
                        .border(1.dp, if (active) PrimaryIndigo else Color(0xFFE2E8F0), RoundedCornerShape(12.dp))
                        .clickable {
                            activeTab = idx
                            if (cat != null) {
                                galleryPreviewWork = null
                                if (selectedTemplate.category != cat) {
                                    selectedTemplate = ColoringTemplate.entries.first { it.category == cat }
                                }
                            }
                            onTap()
                        }
                        .padding(vertical = 8.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = label,
                        color = if (active) Color.White else TextDark,
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 12.sp
                    )
                }
            }
        }

        // TAB 2: 내 작품 갤러리 (나만의 색칠 도감)
        if (activeTab == 2) {
            ColoringGalleryTab(
                savedWorks = savedWorks,
                previewWork = galleryPreviewWork,
                animPhase = animPhase,
                bounceVal = bounceVal,
                onSelectPreview = { work ->
                    galleryPreviewWork = work
                    onCrySound(ColoringTemplate.fromId(work.templateId).cryId)
                },
                onRecolor = { work ->
                    val tpl = ColoringTemplate.fromId(work.templateId)
                    selectedTemplate = tpl
                    activeTab = if (tpl.category == ColoringCategory.CHARACTER) 0 else 1
                    galleryPreviewWork = null
                    partColors.clear()
                    undoStack.clear()
                    redoStack.clear()
                    onSaveDraft(tpl.id, emptyMap())
                    hasPlayed75Cheer = false
                    hasPlayedCompleteCry = false
                    rewardClaimed = false
                    rewardMessage = ""
                    showEduFact = false
                    quizAnswered = false
                    quizResultMsg = ""
                    sessionId++
                    onTap()
                }
            )
            return@Column
        }

        val currentCategory = if (activeTab == 0) ColoringCategory.CHARACTER else ColoringCategory.NATURE
        val templatesInCategory = remember(currentCategory) {
            ColoringTemplate.entries.filter { it.category == currentCategory }
        }

        // Template Chips (shows ✅ badge if already completed!)
        LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            items(templatesInCategory, key = { it.id }) { tpl ->
                val active = selectedTemplate == tpl
                val doneBefore = tpl.id in completedTemplateIds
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
                        text = "${tpl.emoji} ${tpl.displayName}${if (doneBefore) " ✅" else ""}",
                        color = if (active) Color.White else TextDark,
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp
                    )
                }
            }
        }

        // Milestone Progress Header + Undo / Redo / Clear toolbar
        val milestoneText = when {
            isFullComplete -> "🎉 100% 완벽 완성! 그림을 터치해 움직임과 비밀 이야기를 들어보세요!"
            canCelebrate -> "✨ ${progressPct}% 거의 완성! 지금 보상받거나 마지막 부위도 칠해 보세요!"
            progressPct >= 75 -> "🔥 ${progressPct}% 조금만 더! 캐릭터가 응원하고 있어요!"
            progressPct >= 50 -> "👀 ${progressPct}% 벌써 절반! 눈이 반짝반짝 빛나요!"
            else -> "🖍️ 그림이나 부위 버튼을 눌러 색칠해요 ($coloredCount/$totalParts · 자동저장)"
        }
        Text(
            text = milestoneText,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            color = if (canCelebrate) AccentEmerald else PrimaryIndigo
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            LinearProgressIndicator(
                progress = { coloredCount.toFloat() / totalParts.toFloat() },
                modifier = Modifier
                    .weight(1f)
                    .height(8.dp)
                    .clip(RoundedCornerShape(4.dp)),
                color = if (canCelebrate) AccentEmerald else PrimaryIndigo,
                trackColor = Color(0xFFE2E8F0)
            )
            Text(
                text = "↩️",
                fontSize = 15.sp,
                modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .background(if (undoStack.isNotEmpty()) Color(0xFFEEF2FF) else Color(0xFFF1F5F9))
                    .clickable(enabled = undoStack.isNotEmpty()) { undo() }
                    .padding(horizontal = 7.dp, vertical = 3.dp)
            )
            Text(
                text = "↪️",
                fontSize = 15.sp,
                modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .background(if (redoStack.isNotEmpty()) Color(0xFFEEF2FF) else Color(0xFFF1F5F9))
                    .clickable(enabled = redoStack.isNotEmpty()) { redo() }
                    .padding(horizontal = 7.dp, vertical = 3.dp)
            )
            if (coloredCount > 0) {
                Text(
                    text = "🗑️",
                    fontSize = 14.sp,
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(Color(0xFFFEE2E2))
                        .clickable {
                            undoStack.add(partColors.toMap())
                            redoStack.clear()
                            partColors.clear()
                            hasPlayed75Cheer = false
                            hasPlayedCompleteCry = false
                            persistCurrentDraft()
                            onTap()
                        }
                        .padding(horizontal = 7.dp, vertical = 3.dp)
                )
            }
        }

        // Interactive Coloring Canvas
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(250.dp)
                    .padding(10.dp)
            ) {
                Canvas(
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(RoundedCornerShape(16.dp))
                        .background(Color(0xFFF8FAFC))
                        .border(
                            width = if (canCelebrate) 3.dp else 1.5.dp,
                            color = if (canCelebrate) AccentEmerald else Color(0xFFCBD5E1),
                            shape = RoundedCornerShape(16.dp)
                        )
                        .pointerInput(selectedTemplate, selectedCrayon, isFullComplete) {
                            detectTapGestures { tapOffset ->
                                if (isFullComplete) {
                                    // Completed! Tapping the artwork triggers special burst + cry + edu fact toggle!
                                    tapBurstTrigger++
                                    showEduFact = !showEduFact
                                    onCrySound(selectedTemplate.cryId)
                                } else {
                                    val nx = (tapOffset.x / size.width).coerceIn(0f, 1f)
                                    val ny = (tapOffset.y / size.height).coerceIn(0f, 1f)
                                    val hitPart = hitTestColoringPart(selectedTemplate, nx, ny)
                                    paintPart(hitPart)
                                }
                            }
                        }
                ) {
                    val alive = canCelebrate
                    val blinkSmile = progressPct >= 50
                    val livePhase = if (alive) animPhase else if (progressPct >= 75) animPhase * 0.5f else 0f
                    val liveBounce = if (alive) (bounceVal + tapBurstAnim.value * 0.9f) else 0f
                    val colorFor: (Int) -> Color = { idx -> partColors[idx] ?: UNCOLORED_FILL }

                    drawColoringTemplateScene(
                        template = selectedTemplate,
                        colorFor = colorFor,
                        alive = alive,
                        happyEyes = blinkSmile,
                        phase = livePhase,
                        bounce = liveBounce
                    )

                    if (alive) {
                        drawAliveSparkles(livePhase, extraBurst = tapBurstAnim.value)
                    }
                }
            }
        }

        // Completion Speech Bubble + Interactive Fact + Duplicate-Safe Reward + Optional Bonus Quiz
        if (canCelebrate) {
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
                        text = if (showEduFact) {
                            selectedTemplate.eduFact
                        } else {
                            "${selectedTemplate.emoji} \"${selectedTemplate.crySpeech}\""
                        },
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 13.sp,
                        color = Color(0xFF065F46)
                    )
                    if (rewardMessage.isNotEmpty()) {
                        Text(
                            text = rewardMessage,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = PrimaryIndigo
                        )
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedButton(
                            onClick = {
                                tapBurstTrigger++
                                showEduFact = !showEduFact
                                onCrySound(selectedTemplate.cryId)
                            },
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(
                                text = if (showEduFact) "🔊 울음소리 듣기" else "💡 자연학습 이야기",
                                fontWeight = FontWeight.Bold,
                                fontSize = 11.sp
                            )
                        }
                        if (!rewardClaimed) {
                            val isFirst = selectedTemplate.id !in completedTemplateIds
                            Button(
                                onClick = {
                                    val hexMap = partColors.mapValues { (_, c) -> c.toArgb().toLong() and 0xFFFFFFFFL }
                                    val (ok, msg) = onClaimReward(selectedTemplate, hexMap, difficulty, sessionId)
                                    rewardMessage = msg
                                    if (ok) rewardClaimed = true
                                },
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = AccentEmerald),
                                modifier = Modifier.weight(1f)
                            ) {
                                Text(
                                    text = if (isFirst) "🎁 보상+저장 (+${difficulty.goldReward}G)" else "🖼️ 갤러리 저장 (+15G)",
                                    fontWeight = FontWeight.ExtraBold,
                                    fontSize = 11.sp
                                )
                            }
                        }
                    }
                }
            }

            // Optional Educational Bonus Quiz (+15G)
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFEEF2FF)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "🧠 선택 보너스 퀴즈 (+15G) · ${selectedTemplate.bonusQuiz.question}",
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 12.sp,
                        color = PrimaryIndigo
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        selectedTemplate.bonusQuiz.choices.forEachIndexed { cIdx, label ->
                            OutlinedButton(
                                onClick = {
                                    if (quizAnswered) return@OutlinedButton
                                    quizAnswered = true
                                    if (cIdx == selectedTemplate.bonusQuiz.correctIndex) {
                                        val (_, msg) = onClaimQuizBonus(selectedTemplate.id, sessionId)
                                        quizResultMsg = msg
                                    } else {
                                        val answer = selectedTemplate.bonusQuiz.choices[selectedTemplate.bonusQuiz.correctIndex]
                                        quizResultMsg = "아쉬워요! 정답은 '$answer'이에요. 다음 도안에서도 도전해 봐요!"
                                    }
                                },
                                enabled = !quizAnswered,
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                Text(label, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                    if (quizResultMsg.isNotEmpty()) {
                        Text(
                            text = quizResultMsg,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (quizResultMsg.startsWith("🌟")) AccentEmerald else DangerRose
                        )
                    }
                }
            }
        }

        // Quick-tap Part Buttons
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

@Composable
private fun ColoringGalleryTab(
    savedWorks: List<SavedColoringWork>,
    previewWork: SavedColoringWork?,
    animPhase: Float,
    bounceVal: Float,
    onSelectPreview: (SavedColoringWork) -> Unit,
    onRecolor: (SavedColoringWork) -> Unit
) {
    if (savedWorks.isEmpty()) {
        Card(
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text("🖼️ 나만의 색칠 도감이 비어 있어요!", fontWeight = FontWeight.ExtraBold, fontSize = 15.sp, color = TextDark)
                Text(
                    "캐릭터나 자연환경을 색칠하고 '보상+저장'을 누르면\n여기에 작품이 차곡차곡 모여서 언제든 다시 움직임과 울음소리를 볼 수 있어요!",
                    fontSize = 12.sp,
                    color = TextMuted
                )
            }
        }
        return
    }

    // Active Live Gallery Viewer
    val activeWork = previewWork ?: savedWorks.first()
    val activeTpl = ColoringTemplate.fromId(activeWork.templateId)
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "${activeTpl.emoji} ${activeTpl.displayName} (${activeWork.completedDate})",
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 14.sp,
                    color = PrimaryIndigo
                )
                OutlinedButton(
                    onClick = { onRecolor(activeWork) },
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text("🖍️ 다시 색칠", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                }
            }
            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(210.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(Color(0xFFF8FAFC))
                    .border(2.dp, AccentEmerald, RoundedCornerShape(14.dp))
                    .clickable { onSelectPreview(activeWork) }
            ) {
                val colorFor: (Int) -> Color = { idx ->
                    activeWork.partColorHexes[idx]?.let { Color(it.toInt()) } ?: UNCOLORED_FILL
                }
                drawColoringTemplateScene(
                    template = activeTpl,
                    colorFor = colorFor,
                    alive = true,
                    happyEyes = true,
                    phase = animPhase,
                    bounce = bounceVal
                )
                drawAliveSparkles(animPhase, extraBurst = 0f)
            }
            Text(
                text = activeTpl.eduFact,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF065F46)
            )
        }
    }

    // Saved Artwork Thumbnail Strip
    Text(
        text = "📚 저장된 내 작품 (${savedWorks.size}개) — 누르면 살아 움직이고 울어요!",
        fontSize = 12.sp,
        fontWeight = FontWeight.ExtraBold,
        color = TextDark
    )
    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        items(savedWorks, key = { it.id }) { work ->
            val tpl = ColoringTemplate.fromId(work.templateId)
            val isSel = work.id == activeWork.id
            Card(
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = if (isSel) Color(0xFFEEF2FF) else Color.White),
                modifier = Modifier
                    .width(126.dp)
                    .border(
                        width = if (isSel) 2.dp else 1.dp,
                        color = if (isSel) PrimaryIndigo else Color(0xFFE2E8F0),
                        shape = RoundedCornerShape(14.dp)
                    )
                    .clickable { onSelectPreview(work) }
            ) {
                Column(modifier = Modifier.padding(8.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Canvas(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(74.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(Color(0xFFF8FAFC))
                    ) {
                        val colorFor: (Int) -> Color = { idx ->
                            work.partColorHexes[idx]?.let { Color(it.toInt()) } ?: UNCOLORED_FILL
                        }
                        drawColoringTemplateScene(tpl, colorFor, alive = false, happyEyes = true, phase = 0f, bounce = 0f)
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text("${tpl.emoji} ${tpl.displayName}", fontSize = 11.sp, fontWeight = FontWeight.ExtraBold, color = TextDark)
                    Text(work.completedDate, fontSize = 9.sp, color = TextMuted)
                }
            }
        }
    }
    Spacer(modifier = Modifier.height(12.dp))
}

internal fun hitTestColoringPart(template: ColoringTemplate, nx: Float, ny: Float): Int {
    if (template == ColoringTemplate.DOG) {
        return when {
            (nx < 0.36f || nx > 0.64f) && ny in 0.20f..0.50f -> 0 // 귀
            ny in 0.42f..0.54f && nx in 0.38f..0.62f -> 2 // 볼·코
            ny < 0.54f && nx in 0.32f..0.68f -> 1 // 얼굴
            ny in 0.54f..0.64f && nx in 0.34f..0.66f -> 5 // 스카프
            nx > 0.65f && ny >= 0.56f -> 4 // 꼬리
            else -> 3 // 몸통
        }
    }
    return when (template.category) {
        ColoringCategory.CHARACTER -> when {
            ny < 0.24f && nx in 0.36f..0.64f -> 5
            ny < 0.34f -> 0
            ny < 0.58f && nx in 0.30f..0.70f -> 1
            nx > 0.68f -> 3
            nx < 0.30f -> 4
            else -> 2
        }
        ColoringCategory.NATURE -> when (template) {
            ColoringTemplate.FLOWER_MEADOW -> when {
                nx > 0.72f && ny < 0.34f -> 1
                ny < 0.42f && nx in 0.20f..0.72f -> 2
                ny < 0.48f -> 0
                nx > 0.68f -> 5
                nx < 0.42f && ny > 0.52f -> 4
                else -> 3
            }
            ColoringTemplate.OCEAN_REEF -> when {
                ny < 0.22f -> 2
                ny < 0.36f -> 1
                nx in 0.32f..0.72f && ny in 0.36f..0.66f -> 4
                ny > 0.76f -> 5
                nx < 0.35f || nx > 0.70f -> 3
                else -> 0
            }
            ColoringTemplate.STARRY_FOREST -> when {
                nx < 0.30f && ny < 0.34f -> 1
                ny < 0.36f && nx > 0.55f -> 2
                ny < 0.46f -> 0
                nx > 0.62f && ny in 0.44f..0.82f -> 5
                nx in 0.30f..0.62f && ny > 0.56f -> 4
                else -> 3
            }
            ColoringTemplate.SNOW_MOUNTAIN -> when {
                ny < 0.34f -> 0
                ny < 0.52f && nx in 0.30f..0.70f -> 2
                nx < 0.32f && ny > 0.56f -> 4
                nx in 0.34f..0.62f && ny > 0.56f -> 3
                nx > 0.64f && ny > 0.56f -> 5
                else -> 1
            }
            else -> 0
        }
    }
}

private fun DrawScope.drawColoringTemplateScene(
    template: ColoringTemplate,
    colorFor: (Int) -> Color,
    alive: Boolean,
    happyEyes: Boolean,
    phase: Float,
    bounce: Float
) {
    when (template) {
        ColoringTemplate.CAT -> drawColoringCat(colorFor, alive, happyEyes, phase, bounce)
        ColoringTemplate.DOG -> drawColoringDog(colorFor, alive, happyEyes, phase, bounce)
        ColoringTemplate.RABBIT -> drawColoringRabbit(colorFor, alive, happyEyes, phase, bounce)
        ColoringTemplate.MANDU_SQUIRREL -> drawColoringManduSquirrel(colorFor, alive, happyEyes, phase, bounce)
        ColoringTemplate.FLOWER_MEADOW -> drawColoringFlowerMeadow(colorFor, alive, phase, bounce)
        ColoringTemplate.OCEAN_REEF -> drawColoringOceanReef(colorFor, alive, phase, bounce)
        ColoringTemplate.STARRY_FOREST -> drawColoringStarryForest(colorFor, alive, happyEyes, phase, bounce)
        ColoringTemplate.SNOW_MOUNTAIN -> drawColoringSnowMountain(colorFor, alive, happyEyes, phase, bounce)
    }
}

private fun DrawScope.drawAliveSparkles(phase: Float, extraBurst: Float) {
    val w = size.width
    val h = size.height
    val colors = listOf(Color(0xFFFACC15), Color(0xFFEC4899), Color(0xFF38BDF8), Color(0xFF22C55E))
    for (i in 0 until 8) {
        val angle = (phase * 2.0 * PI + i * (PI / 4.0))
        val cx = w * (0.14f + 0.11f * i)
        val cy = h * (0.14f + 0.08f * sin(angle).toFloat())
        val r = 4.5f + 2.5f * cos(angle).toFloat() + extraBurst * 5f
        drawCircle(color = colors[i % colors.size].copy(alpha = 0.85f), radius = r, center = Offset(cx, cy))
    }
}

private fun DrawScope.drawColoringCat(colorFor: (Int) -> Color, alive: Boolean, happyEyes: Boolean, phase: Float, bounce: Float) {
    val w = size.width
    val h = size.height
    val jumpY = if (alive) -bounce * h * 0.06f else 0f
    val tilt = if (alive) sin(phase * 2.0 * PI).toFloat() * 6f else 0f
    val tailWag = if (alive) sin(phase * 4.0 * PI).toFloat() * 18f else 0f

    translate(top = jumpY) {
        rotate(degrees = tilt, pivot = Offset(w * 0.5f, h * 0.65f)) {
            val capePath = Path().apply {
                moveTo(w * 0.34f, h * 0.58f); lineTo(w * 0.18f, h * 0.86f); lineTo(w * 0.82f, h * 0.86f); lineTo(w * 0.66f, h * 0.58f); close()
            }
            drawPath(capePath, colorFor(4)); drawPath(capePath, OUTLINE_COLOR, style = Stroke(4f))

            rotate(degrees = tailWag, pivot = Offset(w * 0.64f, h * 0.76f)) {
                drawRoundRect(colorFor(3), Offset(w * 0.64f, h * 0.62f), Size(w * 0.16f, h * 0.09f), CornerRadius(18f, 18f))
                drawRoundRect(OUTLINE_COLOR, Offset(w * 0.64f, h * 0.62f), Size(w * 0.16f, h * 0.09f), CornerRadius(18f, 18f), style = Stroke(4f))
            }

            drawOval(colorFor(2), Offset(w * 0.35f, h * 0.56f), Size(w * 0.30f, h * 0.30f))
            drawOval(OUTLINE_COLOR, Offset(w * 0.35f, h * 0.56f), Size(w * 0.30f, h * 0.30f), style = Stroke(4f))

            val leftEar = Path().apply { moveTo(w * 0.35f, h * 0.36f); lineTo(w * 0.31f, h * 0.18f); lineTo(w * 0.45f, h * 0.28f); close() }
            val rightEar = Path().apply { moveTo(w * 0.65f, h * 0.36f); lineTo(w * 0.69f, h * 0.18f); lineTo(w * 0.55f, h * 0.28f); close() }
            drawPath(leftEar, colorFor(0)); drawPath(leftEar, OUTLINE_COLOR, style = Stroke(4f))
            drawPath(rightEar, colorFor(0)); drawPath(rightEar, OUTLINE_COLOR, style = Stroke(4f))

            drawCircle(colorFor(1), radius = h * 0.17f, center = Offset(w * 0.5f, h * 0.43f))
            drawCircle(OUTLINE_COLOR, radius = h * 0.17f, center = Offset(w * 0.5f, h * 0.43f), style = Stroke(4f))

            val crown = Path().apply {
                moveTo(w * 0.42f, h * 0.25f); lineTo(w * 0.44f, h * 0.12f); lineTo(w * 0.50f, h * 0.19f); lineTo(w * 0.56f, h * 0.12f); lineTo(w * 0.58f, h * 0.25f); close()
            }
            drawPath(crown, colorFor(5)); drawPath(crown, OUTLINE_COLOR, style = Stroke(3.5f))

            drawHappyFace(w * 0.5f, h * 0.43f, h * 0.16f, happyEyes)
        }
    }
}

private fun DrawScope.drawColoringDog(colorFor: (Int) -> Color, alive: Boolean, happyEyes: Boolean, phase: Float, bounce: Float) {
    val w = size.width
    val h = size.height
    val jumpY = if (alive) -bounce * h * 0.06f else 0f
    val earFlop = if (alive) sin(phase * 4.0 * PI).toFloat() * 10f else 0f

    translate(top = jumpY) {
        rotate(degrees = if (alive) sin(phase * 6.0 * PI).toFloat() * 22f else 0f, pivot = Offset(w * 0.65f, h * 0.72f)) {
            drawOval(colorFor(4), Offset(w * 0.65f, h * 0.60f), Size(w * 0.15f, h * 0.11f))
            drawOval(OUTLINE_COLOR, Offset(w * 0.65f, h * 0.60f), Size(w * 0.15f, h * 0.11f), style = Stroke(4f))
        }
        drawOval(colorFor(3), Offset(w * 0.34f, h * 0.56f), Size(w * 0.32f, h * 0.30f))
        drawOval(OUTLINE_COLOR, Offset(w * 0.34f, h * 0.56f), Size(w * 0.32f, h * 0.30f), style = Stroke(4f))
        drawRoundRect(colorFor(5), Offset(w * 0.36f, h * 0.54f), Size(w * 0.28f, h * 0.09f), CornerRadius(14f, 14f))
        drawRoundRect(OUTLINE_COLOR, Offset(w * 0.36f, h * 0.54f), Size(w * 0.28f, h * 0.09f), CornerRadius(14f, 14f), style = Stroke(3.5f))
        rotate(degrees = -earFlop, pivot = Offset(w * 0.34f, h * 0.34f)) {
            drawOval(colorFor(0), Offset(w * 0.24f, h * 0.25f), Size(w * 0.12f, h * 0.22f))
            drawOval(OUTLINE_COLOR, Offset(w * 0.24f, h * 0.25f), Size(w * 0.12f, h * 0.22f), style = Stroke(4f))
        }
        rotate(degrees = earFlop, pivot = Offset(w * 0.66f, h * 0.34f)) {
            drawOval(colorFor(0), Offset(w * 0.64f, h * 0.25f), Size(w * 0.12f, h * 0.22f))
            drawOval(OUTLINE_COLOR, Offset(w * 0.64f, h * 0.25f), Size(w * 0.12f, h * 0.22f), style = Stroke(4f))
        }
        drawCircle(colorFor(1), radius = h * 0.18f, center = Offset(w * 0.5f, h * 0.40f))
        drawCircle(OUTLINE_COLOR, radius = h * 0.18f, center = Offset(w * 0.5f, h * 0.40f), style = Stroke(4f))
        drawOval(colorFor(2), Offset(w * 0.40f, h * 0.42f), Size(w * 0.20f, h * 0.12f))
        drawOval(OUTLINE_COLOR, Offset(w * 0.40f, h * 0.42f), Size(w * 0.20f, h * 0.12f), style = Stroke(3f))
        drawHappyFace(w * 0.5f, h * 0.39f, h * 0.16f, happyEyes)
    }
}

private fun DrawScope.drawColoringRabbit(colorFor: (Int) -> Color, alive: Boolean, happyEyes: Boolean, phase: Float, bounce: Float) {
    val w = size.width
    val h = size.height
    val hopY = if (alive) -bounce * h * 0.08f else 0f

    translate(top = hopY) {
        drawCircle(colorFor(3), radius = h * 0.06f, center = Offset(w * 0.68f, h * 0.74f))
        drawCircle(OUTLINE_COLOR, radius = h * 0.06f, center = Offset(w * 0.68f, h * 0.74f), style = Stroke(3.5f))
        drawOval(colorFor(2), Offset(w * 0.36f, h * 0.56f), Size(w * 0.28f, h * 0.30f))
        drawOval(OUTLINE_COLOR, Offset(w * 0.36f, h * 0.56f), Size(w * 0.28f, h * 0.30f), style = Stroke(4f))
        val carrot = Path().apply { moveTo(w * 0.22f, h * 0.58f); lineTo(w * 0.33f, h * 0.64f); lineTo(w * 0.24f, h * 0.82f); close() }
        drawPath(carrot, colorFor(4)); drawPath(carrot, OUTLINE_COLOR, style = Stroke(3.5f))
        val earSway = if (alive) sin(phase * 4.0 * PI).toFloat() * 8f else 0f
        rotate(degrees = -earSway, pivot = Offset(w * 0.42f, h * 0.30f)) {
            drawOval(colorFor(0), Offset(w * 0.37f, h * 0.08f), Size(w * 0.09f, h * 0.26f))
            drawOval(OUTLINE_COLOR, Offset(w * 0.37f, h * 0.08f), Size(w * 0.09f, h * 0.26f), style = Stroke(4f))
        }
        rotate(degrees = earSway, pivot = Offset(w * 0.58f, h * 0.30f)) {
            drawOval(colorFor(0), Offset(w * 0.54f, h * 0.08f), Size(w * 0.09f, h * 0.26f))
            drawOval(OUTLINE_COLOR, Offset(w * 0.54f, h * 0.08f), Size(w * 0.09f, h * 0.26f), style = Stroke(4f))
        }
        drawCircle(colorFor(1), radius = h * 0.16f, center = Offset(w * 0.5f, h * 0.43f))
        drawCircle(OUTLINE_COLOR, radius = h * 0.16f, center = Offset(w * 0.5f, h * 0.43f), style = Stroke(4f))
        drawOval(colorFor(5), Offset(w * 0.43f, h * 0.24f), Size(w * 0.14f, h * 0.07f))
        drawOval(OUTLINE_COLOR, Offset(w * 0.43f, h * 0.24f), Size(w * 0.14f, h * 0.07f), style = Stroke(3.5f))
        drawHappyFace(w * 0.5f, h * 0.43f, h * 0.15f, happyEyes)
    }
}

private fun DrawScope.drawColoringManduSquirrel(colorFor: (Int) -> Color, alive: Boolean, happyEyes: Boolean, phase: Float, bounce: Float) {
    val w = size.width
    val h = size.height
    val jumpY = if (alive) -bounce * h * 0.06f else 0f
    val tailBounce = if (alive) sin(phase * 4.0 * PI).toFloat() * 14f else 0f

    translate(top = jumpY) {
        rotate(degrees = tailBounce, pivot = Offset(w * 0.64f, h * 0.70f)) {
            drawOval(colorFor(3), Offset(w * 0.60f, h * 0.34f), Size(w * 0.24f, h * 0.42f))
            drawOval(OUTLINE_COLOR, Offset(w * 0.60f, h * 0.34f), Size(w * 0.24f, h * 0.42f), style = Stroke(4f))
        }
        drawOval(colorFor(2), Offset(w * 0.31f, h * 0.52f), Size(w * 0.36f, h * 0.34f))
        drawOval(OUTLINE_COLOR, Offset(w * 0.31f, h * 0.52f), Size(w * 0.36f, h * 0.34f), style = Stroke(4f))
        drawRoundRect(colorFor(5), Offset(w * 0.40f, h * 0.62f), Size(w * 0.18f, h * 0.18f), CornerRadius(12f, 12f))
        drawRoundRect(OUTLINE_COLOR, Offset(w * 0.40f, h * 0.62f), Size(w * 0.18f, h * 0.18f), CornerRadius(12f, 12f), style = Stroke(3f))
        drawCircle(colorFor(4), radius = h * 0.07f, center = Offset(w * 0.25f, h * 0.68f))
        drawCircle(OUTLINE_COLOR, radius = h * 0.07f, center = Offset(w * 0.25f, h * 0.68f), style = Stroke(3.5f))
        drawCircle(colorFor(0), radius = h * 0.08f, center = Offset(w * 0.37f, h * 0.24f))
        drawCircle(OUTLINE_COLOR, radius = h * 0.08f, center = Offset(w * 0.37f, h * 0.24f), style = Stroke(4f))
        drawCircle(colorFor(0), radius = h * 0.08f, center = Offset(w * 0.61f, h * 0.24f))
        drawCircle(OUTLINE_COLOR, radius = h * 0.08f, center = Offset(w * 0.61f, h * 0.24f), style = Stroke(4f))
        drawOval(colorFor(1), Offset(w * 0.32f, h * 0.24f), Size(w * 0.34f, h * 0.32f))
        drawOval(OUTLINE_COLOR, Offset(w * 0.32f, h * 0.24f), Size(w * 0.34f, h * 0.32f), style = Stroke(4f))
        drawHappyFace(w * 0.49f, h * 0.41f, h * 0.15f, happyEyes)
    }
}

private fun DrawScope.drawColoringFlowerMeadow(colorFor: (Int) -> Color, alive: Boolean, phase: Float, bounce: Float) {
    val w = size.width
    val h = size.height
    val sway = if (alive) sin(phase * 2.0 * PI).toFloat() * 10f else 0f

    drawRect(colorFor(0), Offset.Zero, Size(w, h * 0.62f))
    drawArc(colorFor(2), 180f, 180f, false, Offset(w * 0.14f, h * 0.18f), Size(w * 0.66f, h * 0.66f), style = Stroke(if (alive) 22f + bounce * 6f else 22f))
    drawArc(OUTLINE_COLOR, 180f, 180f, false, Offset(w * 0.14f, h * 0.18f), Size(w * 0.66f, h * 0.66f), style = Stroke(3f))
    rotate(degrees = if (alive) phase * 360f else 0f, pivot = Offset(w * 0.82f, h * 0.20f)) {
        drawCircle(colorFor(1), radius = h * 0.11f, center = Offset(w * 0.82f, h * 0.20f))
        drawCircle(OUTLINE_COLOR, radius = h * 0.11f, center = Offset(w * 0.82f, h * 0.20f), style = Stroke(3.5f))
    }
    drawOval(colorFor(3), Offset(-w * 0.15f, h * 0.56f), Size(w * 1.3f, h * 0.65f))
    drawOval(OUTLINE_COLOR, Offset(-w * 0.15f, h * 0.56f), Size(w * 1.3f, h * 0.65f), style = Stroke(4f))
    drawRect(Color(0xFF92400E), Offset(w * 0.74f, h * 0.52f), Size(w * 0.06f, h * 0.24f))
    translate(left = sway * 0.35f) {
        drawCircle(colorFor(5), radius = h * 0.14f, center = Offset(w * 0.77f, h * 0.44f))
        drawCircle(OUTLINE_COLOR, radius = h * 0.14f, center = Offset(w * 0.77f, h * 0.44f), style = Stroke(4f))
    }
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

    drawRect(colorFor(0), Offset.Zero, Size(w, h))
    drawOval(colorFor(2), Offset(w * 0.12f, -h * 0.06f), Size(w * 0.76f, h * 0.24f))
    drawOval(OUTLINE_COLOR, Offset(w * 0.12f, -h * 0.06f), Size(w * 0.76f, h * 0.24f), style = Stroke(3f))
    translate(left = waveShift) {
        drawRoundRect(colorFor(1), Offset(-w * 0.08f, h * 0.22f), Size(w * 1.16f, h * 0.11f), CornerRadius(30f, 30f))
        drawRoundRect(OUTLINE_COLOR, Offset(-w * 0.08f, h * 0.22f), Size(w * 1.16f, h * 0.11f), CornerRadius(30f, 30f), style = Stroke(3f))
    }
    drawRect(colorFor(5), Offset(0f, h * 0.78f), Size(w, h * 0.22f))
    drawLine(OUTLINE_COLOR, Offset(0f, h * 0.78f), Offset(w, h * 0.78f), strokeWidth = 3.5f)
    drawOval(colorFor(3), Offset(w * 0.08f, h * 0.54f), Size(w * 0.18f, h * 0.28f))
    drawOval(OUTLINE_COLOR, Offset(w * 0.08f, h * 0.54f), Size(w * 0.18f, h * 0.28f), style = Stroke(3.5f))
    drawOval(colorFor(3), Offset(w * 0.76f, h * 0.56f), Size(w * 0.16f, h * 0.26f))
    drawOval(OUTLINE_COLOR, Offset(w * 0.76f, h * 0.56f), Size(w * 0.16f, h * 0.26f), style = Stroke(3.5f))
    translate(top = if (alive) -bounce * h * 0.09f else 0f) {
        rotate(degrees = if (alive) sin(phase * 2.0 * PI).toFloat() * 12f else 0f, pivot = Offset(w * 0.5f, h * 0.52f)) {
            drawOval(colorFor(4), Offset(w * 0.30f, h * 0.42f), Size(w * 0.40f, h * 0.20f))
            drawOval(OUTLINE_COLOR, Offset(w * 0.30f, h * 0.42f), Size(w * 0.40f, h * 0.20f), style = Stroke(4f))
            drawCircle(OUTLINE_COLOR, radius = 5f, center = Offset(w * 0.40f, h * 0.50f))
        }
    }
}

private fun DrawScope.drawColoringStarryForest(colorFor: (Int) -> Color, alive: Boolean, happyEyes: Boolean, phase: Float, bounce: Float) {
    val w = size.width
    val h = size.height

    drawRect(colorFor(0), Offset.Zero, Size(w, h))
    drawCircle(colorFor(1), radius = h * 0.11f, center = Offset(w * 0.18f, h * 0.22f))
    drawCircle(OUTLINE_COLOR, radius = h * 0.11f, center = Offset(w * 0.18f, h * 0.22f), style = Stroke(3.5f))
    val starScale = if (alive) 1f + bounce * 0.35f else 1f
    listOf(Offset(w * 0.56f, h * 0.18f), Offset(w * 0.76f, h * 0.24f), Offset(w * 0.42f, h * 0.26f)).forEach { pt ->
        drawCircle(colorFor(2), radius = 12f * starScale, center = pt)
        drawCircle(OUTLINE_COLOR, radius = 12f * starScale, center = pt, style = Stroke(2.5f))
    }
    val pine = Path().apply { moveTo(w * 0.18f, h * 0.40f); lineTo(w * 0.05f, h * 0.84f); lineTo(w * 0.31f, h * 0.84f); close() }
    drawPath(pine, colorFor(3)); drawPath(pine, OUTLINE_COLOR, style = Stroke(4f))
    val tent = Path().apply { moveTo(w * 0.46f, h * 0.54f); lineTo(w * 0.30f, h * 0.86f); lineTo(w * 0.62f, h * 0.86f); close() }
    drawPath(tent, colorFor(4)); drawPath(tent, OUTLINE_COLOR, style = Stroke(4f))
    translate(top = if (alive) -bounce * h * 0.07f else 0f) {
        drawOval(colorFor(5), Offset(w * 0.66f, h * 0.48f), Size(w * 0.22f, h * 0.32f))
        drawOval(OUTLINE_COLOR, Offset(w * 0.66f, h * 0.48f), Size(w * 0.22f, h * 0.32f), style = Stroke(4f))
        drawHappyFace(w * 0.77f, h * 0.60f, h * 0.10f, happyEyes)
    }
}

private fun DrawScope.drawColoringSnowMountain(colorFor: (Int) -> Color, alive: Boolean, happyEyes: Boolean, phase: Float, bounce: Float) {
    val w = size.width
    val h = size.height

    drawRect(colorFor(0), Offset.Zero, Size(w, h * 0.65f))
    val mtn = Path().apply { moveTo(w * 0.50f, h * 0.18f); lineTo(w * 0.08f, h * 0.86f); lineTo(w * 0.92f, h * 0.86f); close() }
    drawPath(mtn, colorFor(1)); drawPath(mtn, OUTLINE_COLOR, style = Stroke(4f))
    val cap = Path().apply { moveTo(w * 0.50f, h * 0.18f); lineTo(w * 0.34f, h * 0.44f); lineTo(w * 0.66f, h * 0.44f); close() }
    drawPath(cap, colorFor(2)); drawPath(cap, OUTLINE_COLOR, style = Stroke(3.5f))
    val tree = Path().apply { moveTo(w * 0.18f, h * 0.52f); lineTo(w * 0.07f, h * 0.86f); lineTo(w * 0.29f, h * 0.86f); close() }
    drawPath(tree, colorFor(4)); drawPath(tree, OUTLINE_COLOR, style = Stroke(3.5f))
    translate(top = if (alive) -bounce * h * 0.04f else 0f) {
        drawCircle(colorFor(3), radius = h * 0.10f, center = Offset(w * 0.47f, h * 0.76f))
        drawCircle(OUTLINE_COLOR, radius = h * 0.10f, center = Offset(w * 0.47f, h * 0.76f), style = Stroke(3.5f))
        drawCircle(colorFor(3), radius = h * 0.07f, center = Offset(w * 0.47f, h * 0.61f))
        drawCircle(OUTLINE_COLOR, radius = h * 0.07f, center = Offset(w * 0.47f, h * 0.61f), style = Stroke(3.5f))
    }
    translate(top = if (alive) -bounce * h * 0.07f else 0f) {
        drawCircle(colorFor(5), radius = h * 0.10f, center = Offset(w * 0.76f, h * 0.72f))
        drawCircle(OUTLINE_COLOR, radius = h * 0.10f, center = Offset(w * 0.76f, h * 0.72f), style = Stroke(3.5f))
        drawHappyFace(w * 0.76f, h * 0.72f, h * 0.09f, happyEyes)
    }
}

private fun DrawScope.drawHappyFace(cx: Float, cy: Float, radius: Float, happyEyes: Boolean) {
    val eyeDx = radius * 0.36f
    val eyeY = cy - radius * 0.10f
    if (happyEyes) {
        drawArc(OUTLINE_COLOR, 190f, 160f, false, Offset(cx - eyeDx - 8f, eyeY - 6f), Size(16f, 12f), style = Stroke(3.5f))
        drawArc(OUTLINE_COLOR, 190f, 160f, false, Offset(cx + eyeDx - 8f, eyeY - 6f), Size(16f, 12f), style = Stroke(3.5f))
    } else {
        drawCircle(OUTLINE_COLOR, radius = 5f, center = Offset(cx - eyeDx, eyeY))
        drawCircle(OUTLINE_COLOR, radius = 5f, center = Offset(cx + eyeDx, eyeY))
    }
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
