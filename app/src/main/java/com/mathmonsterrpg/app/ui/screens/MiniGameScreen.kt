package com.mathmonsterrpg.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mathmonsterrpg.app.model.MiniGameDifficulty
import com.mathmonsterrpg.app.model.MiniGameType
import com.mathmonsterrpg.app.ui.theme.AccentEmerald
import com.mathmonsterrpg.app.ui.theme.DangerRose
import com.mathmonsterrpg.app.ui.theme.PrimaryIndigo
import com.mathmonsterrpg.app.ui.theme.SecondaryAmber
import com.mathmonsterrpg.app.ui.theme.SurfaceBg
import com.mathmonsterrpg.app.ui.theme.TextDark
import com.mathmonsterrpg.app.ui.theme.TextMuted
import kotlinx.coroutines.delay
import kotlin.math.abs
import kotlin.random.Random

@Composable
fun MiniGameScreen(
    gameType: MiniGameType,
    onSelectMiniGame: (MiniGameType) -> Unit,
    onWinMiniGame: (gold: Int, exp: Int, potions: Int) -> Unit,
    onTapSound: () -> Unit,
    onCorrectSound: () -> Unit,
    onWrongSound: () -> Unit,
    onCrySound: (String) -> Unit,
    coloringDrafts: Map<String, Map<Int, Long>> = emptyMap(),
    savedColoringWorks: List<com.mathmonsterrpg.app.model.SavedColoringWork> = emptyList(),
    completedColoringTemplateIds: Set<String> = emptySet(),
    onSaveColoringDraft: (String, Map<Int, Long>) -> Unit = { _, _ -> },
    onClaimColoringReward: (
        com.mathmonsterrpg.app.model.ColoringTemplate,
        Map<Int, Long>,
        MiniGameDifficulty,
        Int
    ) -> Pair<Boolean, String> = { _, _, _, _ -> false to "" },
    onClaimColoringQuizBonus: (String, Int) -> Pair<Boolean, String> = { _, _ -> false to "" },
    onBackToAdventure: () -> Unit,
    onExitToHome: () -> Unit,
    modifier: Modifier = Modifier
) {
    var difficulty by remember(gameType) { mutableStateOf(MiniGameDifficulty.NORMAL) }
    var winDifficulty by remember(gameType) { mutableStateOf<MiniGameDifficulty?>(null) }
    var restartNonce by remember(gameType) { mutableIntStateOf(0) }

    val triggerWin: () -> Unit = {
        if (winDifficulty == null) {
            onWinMiniGame(difficulty.goldReward, difficulty.expReward, difficulty.potionReward)
            winDifficulty = difficulty
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(SurfaceBg)
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(start = 16.dp, end = 16.dp, top = 10.dp, bottom = 28.dp)
    ) {
        // Top Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            IconButton(onClick = onExitToHome) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "홈으로",
                    tint = TextDark
                )
            }
            Text(
                text = "${gameType.emoji} ${gameType.displayName}",
                fontSize = 18.sp,
                fontWeight = FontWeight.ExtraBold,
                color = TextDark
            )
            TextButton(onClick = {
                winDifficulty = null
                restartNonce++
            }) {
                Text("🔄 새로고침", fontSize = 12.sp, fontWeight = FontWeight.Bold)
            }
        }

        // Quick 7-game switcher strip
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            items(MiniGameType.entries, key = { it.id }) { item ->
                val selected = item == gameType
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(14.dp))
                        .background(if (selected) PrimaryIndigo else Color.White)
                        .border(
                            width = 1.dp,
                            color = if (selected) PrimaryIndigo else Color(0xFFE2E8F0),
                            shape = RoundedCornerShape(14.dp)
                        )
                        .clickable { onSelectMiniGame(item) }
                        .padding(horizontal = 10.dp, vertical = 6.dp)
                ) {
                    Text(
                        text = "${item.emoji} ${item.displayName}",
                        color = if (selected) Color.White else TextDark,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Difficulty Selector (🌱 쉬움 / ⚡ 보통 / 🔥 어려움)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            MiniGameDifficulty.entries.forEach { diff ->
                val sel = difficulty == diff
                val bg = when {
                    !sel -> Color.White
                    diff == MiniGameDifficulty.EASY -> AccentEmerald
                    diff == MiniGameDifficulty.NORMAL -> PrimaryIndigo
                    else -> DangerRose
                }
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(12.dp))
                        .background(bg)
                        .border(1.dp, if (sel) bg else Color(0xFFE2E8F0), RoundedCornerShape(12.dp))
                        .clickable {
                            difficulty = diff
                            winDifficulty = null
                            restartNonce++
                        }
                        .padding(vertical = 7.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "${diff.emoji} ${diff.label} (+${diff.goldReward}G)",
                        color = if (sel) Color.White else TextDark,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Active Mini-game Body
        Box(modifier = Modifier.weight(1f).fillMaxWidth()) {
            when (gameType) {
                MiniGameType.SLIDING_PUZZLE -> SlidingPuzzleGame(
                    difficulty = difficulty,
                    nonce = restartNonce,
                    onTap = onTapSound,
                    onWin = triggerWin
                )
                MiniGameType.COLOR_SEQUENCE -> ColorSequenceGame(
                    difficulty = difficulty,
                    nonce = restartNonce,
                    onTap = onTapSound,
                    onCorrect = onCorrectSound,
                    onWrong = onWrongSound,
                    onWin = triggerWin
                )
                MiniGameType.WHACK_MONSTER -> WhackMonsterGame(
                    difficulty = difficulty,
                    nonce = restartNonce,
                    onCorrect = onCorrectSound,
                    onWrong = onWrongSound,
                    onWin = triggerWin
                )
                MiniGameType.SPEED_NUMBERS -> SpeedNumbersGame(
                    difficulty = difficulty,
                    nonce = restartNonce,
                    onCorrect = onCorrectSound,
                    onWrong = onWrongSound,
                    onWin = triggerWin
                )
                MiniGameType.INSECT_QUIZ -> InsectQuizGame(
                    difficulty = difficulty,
                    nonce = restartNonce,
                    onCorrect = onCorrectSound,
                    onWrong = onWrongSound,
                    onWin = triggerWin
                )
                MiniGameType.BRAIN_OX -> BrainOxQuizGame(
                    difficulty = difficulty,
                    nonce = restartNonce,
                    onCorrect = onCorrectSound,
                    onWrong = onWrongSound,
                    onWin = triggerWin
                )
                MiniGameType.COLORING_BOOK -> ColoringBookGame(
                    difficulty = difficulty,
                    nonce = restartNonce,
                    coloringDrafts = coloringDrafts,
                    savedWorks = savedColoringWorks,
                    completedTemplateIds = completedColoringTemplateIds,
                    onTap = onTapSound,
                    onCrySound = onCrySound,
                    onSaveDraft = onSaveColoringDraft,
                    onClaimReward = onClaimColoringReward,
                    onClaimQuizBonus = onClaimColoringQuizBonus
                )
                MiniGameType.MEMORY_CARD -> Unit
            }
        }
    }

    winDifficulty?.let { diff ->
        AlertDialog(
            onDismissRequest = {},
            title = { Text("🎉 ${diff.emoji} ${diff.label} 난이도 클리어!", fontWeight = FontWeight.ExtraBold) },
            text = {
                Text(
                    text = "${gameType.emoji} ${gameType.displayName} (${diff.label})을(를) 멋지게 성공했어요!\n보상: +${diff.goldReward}G · +${diff.expReward} EXP · 🧪 회복 포션 +${diff.potionReward}개\n하트 5개가 가득 충전되었어요!",
                    fontSize = 14.sp
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        winDifficulty = null
                        onBackToAdventure()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = AccentEmerald)
                ) {
                    Text("⚔️ 하트 충전! 다시 모험하기", fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                Row {
                    TextButton(onClick = {
                        winDifficulty = null
                        restartNonce++
                    }) {
                        Text("다시 하기")
                    }
                    TextButton(onClick = {
                        winDifficulty = null
                        onExitToHome()
                    }) {
                        Text("홈으로")
                    }
                }
            }
        )
    }
}

// =========================================================================
// 1. 🧩 숫자 슬라이딩 퍼즐 (쉬움/보통: 3×3, 어려움 🔥: 4×4 1~15 퍼즐!)
// =========================================================================
@Composable
private fun SlidingPuzzleGame(
    difficulty: MiniGameDifficulty,
    nonce: Int,
    onTap: () -> Unit,
    onWin: () -> Unit
) {
    val gridSize = if (difficulty == MiniGameDifficulty.HARD) 4 else 3
    val shuffleSteps = when (difficulty) {
        MiniGameDifficulty.EASY -> 28
        MiniGameDifficulty.NORMAL -> 55
        MiniGameDifficulty.HARD -> 95
    }

    fun generateSolvableBoard(n: Int, steps: Int): List<Int> {
        val total = n * n
        val board = MutableList(total) { if (it == total - 1) 0 else it + 1 }
        var emptyIdx = total - 1
        var prevIdx = -1
        repeat(steps) {
            val r = emptyIdx / n
            val c = emptyIdx % n
            val neighbors = mutableListOf<Int>()
            if (r > 0) neighbors.add((r - 1) * n + c)
            if (r < n - 1) neighbors.add((r + 1) * n + c)
            if (c > 0) neighbors.add(r * n + (c - 1))
            if (c < n - 1) neighbors.add(r * n + (c + 1))
            val candidates = neighbors.filter { it != prevIdx }.ifEmpty { neighbors }
            val pick = candidates[Random.nextInt(candidates.size)]
            board[emptyIdx] = board[pick]
            board[pick] = 0
            prevIdx = emptyIdx
            emptyIdx = pick
        }
        return board.toList()
    }

    val goal = remember(gridSize) { List(gridSize * gridSize) { if (it == gridSize * gridSize - 1) 0 else it + 1 } }
    var tiles by remember(difficulty, nonce) { mutableStateOf(generateSolvableBoard(gridSize, shuffleSteps)) }
    var moves by remember(difficulty, nonce) { mutableIntStateOf(0) }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(14.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "${gridSize}×${gridSize} 퍼즐! 1~${gridSize * gridSize - 1} 순서로 맞추세요",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = PrimaryIndigo
                )
                Text("이동 ${moves}회", fontSize = 13.sp, fontWeight = FontWeight.ExtraBold, color = TextMuted)
            }
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .background(Color(0xFFE0E7FF))
                .padding(if (gridSize == 4) 8.dp else 12.dp),
            verticalArrangement = Arrangement.spacedBy(if (gridSize == 4) 6.dp else 10.dp)
        ) {
            for (row in 0 until gridSize) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(if (gridSize == 4) 6.dp else 10.dp)
                ) {
                    for (col in 0 until gridSize) {
                        val idx = row * gridSize + col
                        val value = tiles[idx]
                        val isCorrectSpot = value != 0 && value == idx + 1
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .aspectRatio(1f)
                                .clip(RoundedCornerShape(if (gridSize == 4) 12.dp else 16.dp))
                                .background(
                                    when {
                                        value == 0 -> Color(0xFFC7D2FE).copy(alpha = 0.45f)
                                        isCorrectSpot -> AccentEmerald
                                        else -> PrimaryIndigo
                                    }
                                )
                                .clickable(enabled = value != 0) {
                                    val emptyIdx = tiles.indexOf(0)
                                    val er = emptyIdx / gridSize
                                    val ec = emptyIdx % gridSize
                                    if (abs(er - row) + abs(ec - col) == 1) {
                                        onTap()
                                        val next = tiles.toMutableList()
                                        next[emptyIdx] = value
                                        next[idx] = 0
                                        tiles = next
                                        moves++
                                        if (next == goal) {
                                            onWin()
                                        }
                                    }
                                },
                            contentAlignment = Alignment.Center
                        ) {
                            if (value != 0) {
                                Text(
                                    text = value.toString(),
                                    fontSize = if (gridSize == 4) 24.sp else 34.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = Color.White
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

// =========================================================================
// 2. 🎨 색깔 순서 기억 (쉬움: 4색 3R / 보통: 4색 4R / 어려움 🔥: 6색 5R 고속!)
// =========================================================================
@Composable
private fun ColorSequenceGame(
    difficulty: MiniGameDifficulty,
    nonce: Int,
    onTap: () -> Unit,
    onCorrect: () -> Unit,
    onWrong: () -> Unit,
    onWin: () -> Unit
) {
    val allPads = remember {
        listOf(
            Triple("빨강", Color(0xFFEF4444), "❤️"),
            Triple("파랑", Color(0xFF3B82F6), "💙"),
            Triple("노랑", Color(0xFFF59E0B), "💛"),
            Triple("초록", Color(0xFF10B981), "💚"),
            Triple("보라", Color(0xFF8B5CF6), "💜"),
            Triple("주황", Color(0xFFF97316), "🧡")
        )
    }
    val padCount = if (difficulty == MiniGameDifficulty.HARD) 6 else 4
    val totalRounds = when (difficulty) {
        MiniGameDifficulty.EASY -> 3
        MiniGameDifficulty.NORMAL -> 4
        MiniGameDifficulty.HARD -> 5
    }
    val baseLen = when (difficulty) {
        MiniGameDifficulty.EASY -> 3
        MiniGameDifficulty.NORMAL -> 4
        MiniGameDifficulty.HARD -> 4
    }
    val flashMs = when (difficulty) {
        MiniGameDifficulty.EASY -> 500L
        MiniGameDifficulty.NORMAL -> 390L
        MiniGameDifficulty.HARD -> 300L
    }

    var round by remember(difficulty, nonce) { mutableIntStateOf(1) }
    var sequence by remember(difficulty, nonce) { mutableStateOf(List(baseLen) { Random.nextInt(padCount) }) }
    var activePad by remember(difficulty, nonce) { mutableIntStateOf(-1) }
    var isShowing by remember(difficulty, nonce) { mutableStateOf(true) }
    var inputIndex by remember(difficulty, nonce) { mutableIntStateOf(0) }
    var playTrigger by remember(difficulty, nonce) { mutableIntStateOf(0) }
    var feedback by remember(difficulty, nonce) { mutableStateOf("반짝이는 순서를 잘 기억하세요!") }

    LaunchedEffect(difficulty, nonce, round, playTrigger) {
        isShowing = true
        inputIndex = 0
        feedback = "👀 라운드 $round/$totalRounds (${sequence.size}단계): 순서를 잘 보세요!"
        delay(480L)
        for (padIdx in sequence) {
            activePad = padIdx
            onTap()
            delay(flashMs)
            activePad = -1
            delay(180L)
        }
        isShowing = false
        feedback = "👆 기억한 순서대로 눌러보세요! (0/${sequence.size})"
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = feedback,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = PrimaryIndigo,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth().padding(14.dp)
            )
        }

        val rows = if (padCount == 6) 3 else 2
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            for (row in 0 until rows) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    for (col in 0 until 2) {
                        val idx = row * 2 + col
                        val (label, baseColor, emoji) = allPads[idx]
                        val lit = activePad == idx
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .aspectRatio(if (padCount == 6) 1.55f else 1.15f)
                                .clip(RoundedCornerShape(20.dp))
                                .background(if (lit) baseColor else baseColor.copy(alpha = 0.50f))
                                .border(
                                    width = if (lit) 4.dp else 1.dp,
                                    color = if (lit) Color.White else baseColor,
                                    shape = RoundedCornerShape(20.dp)
                                )
                                .clickable(enabled = !isShowing) {
                                    if (idx == sequence[inputIndex]) {
                                        onCorrect()
                                        val nextIdx = inputIndex + 1
                                        if (nextIdx >= sequence.size) {
                                            if (round >= totalRounds) {
                                                feedback = "🎉 모든 라운드 성공!"
                                                onWin()
                                            } else {
                                                round++
                                                sequence = List(baseLen + round - 1) { Random.nextInt(padCount) }
                                            }
                                        } else {
                                            inputIndex = nextIdx
                                            feedback = "✨ 좋아요! ($nextIdx/${sequence.size})"
                                        }
                                    } else {
                                        onWrong()
                                        feedback = "😅 아깝다! 순서를 다시 보여줄게요!"
                                        playTrigger++
                                    }
                                },
                            contentAlignment = Alignment.Center
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(emoji, fontSize = if (padCount == 6) 28.sp else 36.sp)
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(label, color = Color.White, fontWeight = FontWeight.ExtraBold, fontSize = 15.sp)
                            }
                        }
                    }
                }
            }
        }
    }
}

// =========================================================================
// 3. ⚡ 몬스터 잡기 (쉬움: 3×3 10점 / 보통: 3×3 15점 / 어려움 🔥: 4×4 22점 고속!)
// =========================================================================
@Composable
private fun WhackMonsterGame(
    difficulty: MiniGameDifficulty,
    nonce: Int,
    onCorrect: () -> Unit,
    onWrong: () -> Unit,
    onWin: () -> Unit
) {
    val gridSize = if (difficulty == MiniGameDifficulty.HARD) 4 else 3
    val targetScore = when (difficulty) {
        MiniGameDifficulty.EASY -> 10
        MiniGameDifficulty.NORMAL -> 15
        MiniGameDifficulty.HARD -> 22
    }
    val totalSeconds = if (difficulty == MiniGameDifficulty.HARD) 25 else 20
    val popIntervalMs = when (difficulty) {
        MiniGameDifficulty.EASY -> 720L
        MiniGameDifficulty.NORMAL -> 560L
        MiniGameDifficulty.HARD -> 440L
    }
    val bombChance = when (difficulty) {
        MiniGameDifficulty.EASY -> 15
        MiniGameDifficulty.NORMAL -> 24
        MiniGameDifficulty.HARD -> 30
    }

    val monsters = remember { listOf("👾", "🐉", "👻", "🦊", "🐙") }
    var timeLeft by remember(difficulty, nonce) { mutableIntStateOf(totalSeconds) }
    var score by remember(difficulty, nonce) { mutableIntStateOf(0) }
    var activeHole by remember(difficulty, nonce) { mutableIntStateOf(-1) }
    var activeEmoji by remember(difficulty, nonce) { mutableStateOf("👾") }
    var holeType by remember(difficulty, nonce) { mutableIntStateOf(0) } // 0=normal, 1=bomb, 2=golden boss(+3)
    var finished by remember(difficulty, nonce) { mutableStateOf(false) }
    var localRetry by remember(difficulty, nonce) { mutableIntStateOf(0) }

    LaunchedEffect(difficulty, nonce, localRetry) {
        timeLeft = totalSeconds
        score = 0
        finished = false
        while (timeLeft > 0) {
            delay(1000L)
            timeLeft--
        }
        activeHole = -1
        finished = true
        if (score >= targetScore) {
            onWin()
        }
    }

    LaunchedEffect(difficulty, nonce, localRetry, finished) {
        while (!finished) {
            activeHole = Random.nextInt(gridSize * gridSize)
            val roll = Random.nextInt(100)
            when {
                roll < bombChance -> {
                    holeType = 1
                    activeEmoji = "💣"
                }
                roll < bombChance + 14 -> {
                    holeType = 2
                    activeEmoji = "👑"
                }
                else -> {
                    holeType = 0
                    activeEmoji = monsters[Random.nextInt(monsters.size)]
                }
            }
            delay(popIntervalMs)
        }
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(14.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("⏱️ ${timeLeft}초", fontSize = 15.sp, fontWeight = FontWeight.ExtraBold, color = DangerRose)
                Text("🎯 목표 ${targetScore}점", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = TextMuted)
                Text("점수 ${score}점", fontSize = 16.sp, fontWeight = FontWeight.ExtraBold, color = AccentEmerald)
            }
        }

        Text(
            text = "몬스터(+1) · 👑 황금 보스(+3) · 💣 폭탄(-2) 피하기!",
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            color = PrimaryIndigo
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .background(Color(0xFFDCFCE7))
                .padding(if (gridSize == 4) 8.dp else 12.dp),
            verticalArrangement = Arrangement.spacedBy(if (gridSize == 4) 6.dp else 10.dp)
        ) {
            for (row in 0 until gridSize) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(if (gridSize == 4) 6.dp else 10.dp)
                ) {
                    for (col in 0 until gridSize) {
                        val idx = row * gridSize + col
                        val isHere = activeHole == idx && !finished
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .aspectRatio(1f)
                                .clip(RoundedCornerShape(if (gridSize == 4) 12.dp else 18.dp))
                                .background(
                                    when {
                                        !isHere -> Color(0xFF86EFAC)
                                        holeType == 2 -> Color(0xFFFEF08A)
                                        else -> Color.White
                                    }
                                )
                                .border(2.dp, Color(0xFF22C55E), RoundedCornerShape(if (gridSize == 4) 12.dp else 18.dp))
                                .clickable(enabled = isHere) {
                                    when (holeType) {
                                        1 -> {
                                            onWrong()
                                            score = (score - 2).coerceAtLeast(0)
                                        }
                                        2 -> {
                                            onCorrect()
                                            score += 3
                                        }
                                        else -> {
                                            onCorrect()
                                            score++
                                        }
                                    }
                                    activeHole = -1
                                },
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = if (isHere) activeEmoji else "🕳️",
                                fontSize = when {
                                    isHere && gridSize == 4 -> 28.sp
                                    isHere -> 38.sp
                                    gridSize == 4 -> 18.sp
                                    else -> 24.sp
                                }
                            )
                        }
                    }
                }
            }
        }

        if (finished && score < targetScore) {
            Button(
                onClick = { localRetry++ },
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(containerColor = SecondaryAmber),
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 10.dp)
            ) {
                Text("😅 ${score}점! ${targetScore}점 이상 다시 도전하기", fontWeight = FontWeight.ExtraBold)
            }
        }
    }
}

// =========================================================================
// 4. 🔢 순서 터치 (쉬움/보통: 4×4 1~16 / 어려움 🔥: 5×5 1~25 스피드 챌린지!)
// =========================================================================
@Composable
private fun SpeedNumbersGame(
    difficulty: MiniGameDifficulty,
    nonce: Int,
    onCorrect: () -> Unit,
    onWrong: () -> Unit,
    onWin: () -> Unit
) {
    val gridSize = if (difficulty == MiniGameDifficulty.HARD) 5 else 4
    val maxNum = gridSize * gridSize
    val timeLimitSec = when (difficulty) {
        MiniGameDifficulty.EASY -> 0
        MiniGameDifficulty.NORMAL -> 25
        MiniGameDifficulty.HARD -> 32
    }

    val numbers = remember(difficulty, nonce) { (1..maxNum).shuffled() }
    var nextTarget by remember(difficulty, nonce) { mutableIntStateOf(1) }
    var elapsedTenths by remember(difficulty, nonce) { mutableIntStateOf(0) }
    var completed by remember(difficulty, nonce) { mutableStateOf(false) }
    var timedOut by remember(difficulty, nonce) { mutableStateOf(false) }
    var localRetry by remember(difficulty, nonce) { mutableIntStateOf(0) }

    LaunchedEffect(difficulty, nonce, localRetry, completed, timedOut) {
        while (!completed && !timedOut) {
            delay(100L)
            elapsedTenths++
            if (timeLimitSec > 0 && elapsedTenths >= timeLimitSec * 10) {
                timedOut = true
                onWrong()
            }
        }
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(14.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = when {
                        completed -> "🎉 1~$maxNum 완료!"
                        timedOut -> "⏰ 시간 초과!"
                        else -> "👆 다음 숫자: $nextTarget / $maxNum"
                    },
                    fontSize = 15.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = if (timedOut) DangerRose else PrimaryIndigo
                )
                Text(
                    text = if (timeLimitSec > 0) {
                        val rem = ((timeLimitSec * 10) - elapsedTenths).coerceAtLeast(0)
                        "⏱️ 남음 ${rem / 10}.${rem % 10}초"
                    } else {
                        "⏱️ ${elapsedTenths / 10}.${elapsedTenths % 10}초"
                    },
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (timeLimitSec > 0) DangerRose else TextMuted
                )
            }
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(18.dp))
                .background(Color(0xFFFEF3C7))
                .padding(if (gridSize == 5) 6.dp else 10.dp),
            verticalArrangement = Arrangement.spacedBy(if (gridSize == 5) 5.dp else 8.dp)
        ) {
            for (row in 0 until gridSize) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(if (gridSize == 5) 5.dp else 8.dp)
                ) {
                    for (col in 0 until gridSize) {
                        val value = numbers[row * gridSize + col]
                        val cleared = value < nextTarget
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .aspectRatio(1f)
                                .clip(RoundedCornerShape(if (gridSize == 5) 10.dp else 14.dp))
                                .background(if (cleared) AccentEmerald.copy(alpha = 0.28f) else Color.White)
                                .border(
                                    width = 1.5.dp,
                                    color = if (cleared) AccentEmerald else SecondaryAmber,
                                    shape = RoundedCornerShape(if (gridSize == 5) 10.dp else 14.dp)
                                )
                                .clickable(enabled = !cleared && !completed && !timedOut) {
                                    if (value == nextTarget) {
                                        onCorrect()
                                        if (nextTarget == maxNum) {
                                            nextTarget = maxNum + 1
                                            completed = true
                                            onWin()
                                        } else {
                                            nextTarget++
                                        }
                                    } else {
                                        onWrong()
                                    }
                                },
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = if (cleared) "✓" else value.toString(),
                                fontSize = if (gridSize == 5) 17.sp else 22.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = if (cleared) AccentEmerald else TextDark
                            )
                        }
                    }
                }
            }
        }

        if (timedOut) {
            Button(
                onClick = {
                    nextTarget = 1
                    elapsedTenths = 0
                    timedOut = false
                    localRetry++
                },
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(containerColor = SecondaryAmber)
            ) {
                Text("⏱️ 시간 초과! 다시 도전하기", fontWeight = FontWeight.ExtraBold)
            }
        }
    }
}

// =========================================================================
// 5. 🐞 곤충 맞히기 게임 (36종 곤충 도감! 쉬움 5Q / 보통 7Q / 어려움 🔥 10Q!)
// =========================================================================
private data class InsectQuizItem(
    val emoji: String,
    val habitat: String,
    val name: String,
    val clue: String,
    val distractors: List<String>,
    val hint: String
)

@Composable
private fun InsectQuizGame(
    difficulty: MiniGameDifficulty,
    nonce: Int,
    onCorrect: () -> Unit,
    onWrong: () -> Unit,
    onWin: () -> Unit
) {
    val questionCount = when (difficulty) {
        MiniGameDifficulty.EASY -> 5
        MiniGameDifficulty.NORMAL -> 7
        MiniGameDifficulty.HARD -> 10
    }
    val bank = remember {
        listOf(
            InsectQuizItem("🐞", "🌿 꽃밭·풀숲", "무당벌레", "빨간 둥근 등에 까만 점 7개가 있고, 농작물의 진딧물을 잡아먹는 고마운 곤충은?", listOf("풍뎅이", "반딧불이", "소금쟁이"), "칠성무당벌레라고도 불리며 진딧물 천적이에요!"),
            InsectQuizItem("🐝", "🌻 꽃밭", "꿀벌", "노랑·검정 줄무늬를 가지고 꽃에서 꿀을 모아 육각형 벌집에 저장하는 곤충은?", listOf("파리", "매미", "잠자리"), "꽃가루를 옮겨 과일이 잘 열리도록 도와줘요!"),
            InsectQuizItem("🦋", "🌸 들판·산", "호랑나비", "노란 바탕에 호랑이 같은 검은 줄무늬 날개를 펼치고 우아하게 날아다니는 곤충은?", listOf("배추흰나비", "잠자리", "나방"), "애벌레 시절에는 귤나무나 산초나무 잎을 먹고 자라요!"),
            InsectQuizItem("🪲", "🌳 참나무 숲", "장수풍뎅이", "수컷 머리에 크고 멋진 Y자 뿔이 있어 나무 수액을 놓고 힘겨루기를 하는 곤충은?", listOf("사슴벌레", "무당벌레", "하늘소"), "우리나라 딱정벌레 중 가장 힘이 센 숲속의 장사예요!"),
            InsectQuizItem("🪲", "🌳 참나무 숲", "사슴벌레", "사슴 뿔처럼 생긴 튼튼한 큰 턱이 양옆으로 뻗어 있어 상대를 집어 올리는 곤충은?", listOf("장수풍뎅이", "소똥구리", "물방개"), "야행성으로 밤에 참나무 수액을 먹으러 나와요!"),
            InsectQuizItem("🦗", "🌾 풀숲", "사마귀", "초록색 몸에 낫처럼 뾰족하게 접힌 앞다리로 먹이를 순식간에 잡아채는 곤충은?", listOf("메뚜기", "여치", "귀뚜라미"), "삼각형 머리를 좌우로 빙글빙글 돌리며 사냥감을 노려요!"),
            InsectQuizItem("🪰", "💧 연못·하늘", "잠자리", "투명한 4장의 날개로 공중에 정지 비행도 하고, 커다란 겹눈으로 모기를 잡아먹는 곤충은?", listOf("나비", "매미", "하루살이"), "가을 하늘을 수놓는 고추잠자리가 대표적이에요!"),
            InsectQuizItem("🦗", "🌾 논·들판", "메뚜기", "아주 길고 튼튼한 뒷다리로 펄쩍펄쩍 멀리 뛰어오르며 벼나 풀잎을 먹는 곤충은?", listOf("사마귀", "개미", "바퀴벌레"), "가을 들판에서 뛰어다니는 방아깨비와 친척이에요!"),
            InsectQuizItem("🐜", "⛰️ 땅속 개미집", "개미", "여왕·일개미·병정개미가 역할을 나누어 땅속에 거대한 집을 짓고 협동해 사는 곤충은?", listOf("꿀벌", "흰개미", "무당벌레"), "자기 몸무게의 수십 배나 되는 먹이도 번쩍 들어 올려요!"),
            InsectQuizItem("✨", "🌙 깨끗한 시냇가", "반딧불이", "여름밤 배 끝에서 스스로 노란빛·초록빛을 반짝반짝 내며 짝을 찾는 청정 환경 곤충은?", listOf("매미", "나방", "모기"), "물이 아주 깨끗한 1급수 근처에서만 사는 귀한 곤충이에요!"),
            InsectQuizItem("🦗", "🍂 가을 풀숲", "귀뚜라미", "가을밤 수컷이 양쪽 앞날개를 비벼 '귀뚤귀뚤' 아름다운 소리를 내는 곤충은?", listOf("메뚜기", "사마귀", "소금쟁이"), "낮에는 돌 밑에 숨어 있다가 밤에 노래를 불러요!"),
            InsectQuizItem("🪲", "🌲 여름 나무", "매미", "땅속에서 여러 해 애벌레로 지내다 여름에 나무에 올라와 '맴맴' 크게 우는 곤충은?", listOf("귀뚜라미", "풍뎅이", "잠자리"), "수컷만 배에 있는 울음통으로 크게 노래해 짝을 찾아요!"),
            InsectQuizItem("🦋", "🥬 배추밭", "배추흰나비", "봄에 가장 먼저 흔히 볼 수 있으며, 하얀 날개에 까만 점이 찍힌 귀여운 나비는?", listOf("호랑나비", "제비나비", "잠자리"), "애벌레가 배추·무 같은 채소 잎을 먹고 자라요!"),
            InsectQuizItem("🪲", "💧 연못 물 위", "소금쟁이", "길고 가는 다리에 기름기가 있어 물 표면장력을 이용해 물 위를 스케이트처럼 미끄러지는 곤충은?", listOf("물방개", "장구애비", "잠자리"), "물 위를 걸으며 물에 빠진 작은 곤충을 사냥해요!"),
            InsectQuizItem("🪲", "💧 연못 속", "물방개", "유선형 매끈한 검은 몸에 털이 난 뒷다리를 노처럼 저어 물속을 빠르게 헤엄치는 곤충은?", listOf("소금쟁이", "장수풍뎅이", "사슴벌레"), "가끔 수면 위로 배 끝을 내밀어 숨을 쉬고 다시 잠수해요!"),
            InsectQuizItem("🪲", "🌳 나무줄기", "하늘소", "몸길이보다 훨씬 긴 마디진 더듬이를 가지고 나무껍질이나 속을 갉아먹는 딱정벌레는?", listOf("사슴벌레", "무당벌레", "풍뎅이"), "천연기념물 장수하늘소가 우리나라에서 가장 유명한 하늘소예요!"),
            InsectQuizItem("🪲", "🌾 초원", "소똥구리", "동물의 배설물을 동그란 공처럼 뭉쳐 뒷다리로 굴려 땅속에 묻어 두는 자연의 청소부 곤충은?", listOf("장수풍뎅이", "개미", "물방개"), "굴린 경단 속에 알을 낳아 애벌레의 먹이로 써요!"),
            InsectQuizItem("🦟", "💧 고인 물", "모기", "가늘고 뾰족한 주둥이로 피를 빨아먹고, 애벌레(장구벌레) 시절은 물속에서 사는 곤충은?", listOf("파리", "잠자리", "꿀벌"), "암컷 모기만 알을 낳기 위해 동물의 피를 빨아요!"),
            // 추가 18종 (총 36종!)
            InsectQuizItem("🐝", "🌲 산속 나무", "장수말벌", "세계에서 가장 큰 말벌로 강한 독침을 가져 마주치면 절대 건드리지 말고 피해야 하는 곤충은?", listOf("꿀벌", "호박벌", "등에"), "가을철 등산할 때 검은 옷이나 진한 향수를 피하는 것이 안전해요!"),
            InsectQuizItem("🦗", "🌾 풀밭", "방아깨비", "뒷다리를 잡으면 몸을 위아래로 까딱까딱 움직여 방아 찧는 모습 같아 이름 붙은 곤충은?", listOf("사마귀", "귀뚜라미", "여치"), "머리가 뾰족하고 길쭉한 초록빛 메뚜깃과 곤충이에요!"),
            InsectQuizItem("🦗", "🌿 여름 풀숲", "여치", "메뚜기보다 훨씬 긴 실 같은 더듬이를 가졌고, 여름 낮에 '찌르르~' 크게 우는 곤충은?", listOf("방아깨비", "소금쟁이", "하늘소"), "풀잎뿐 아니라 작은 곤충도 잡아먹는 잡식성 곤충이에요!"),
            InsectQuizItem("🪲", "💧 논·연못", "물장군", "물속의 최상위 포식자로 개구리나 작은 물고기까지 앞다리로 잡아먹는 멸종위기 수서곤충은?", listOf("소금쟁이", "하루살이", "배추흰나비"), "수컷이 등이나 풀줄기에 낳은 알을 정성껏 지키는 부성애가 강해요!"),
            InsectQuizItem("🪲", "💧 연못 바닥", "장구애비", "긴 숨관을 꼬리 끝에 달고 물속에 숨어 있다가 지나가는 먹이를 낚아채는 수서곤충은?", listOf("물방개", "꿀벌", "매미"), "납작한 갈색 몸이 마른 나뭇잎처럼 위장되어 있어요!"),
            InsectQuizItem("🪲", "💧 맑은 늪", "게아재비", "대벌레처럼 길쭉한 몸에 꼬리 숨관을 가진 수서곤충으로, 사마귀 같은 앞다리로 사냥하는 곤충은?", listOf("잠자리", "소똥구리", "무당벌레"), "물에 사는 사마귀라는 별명이 있을 정도로 사냥 솜씨가 좋아요!"),
            InsectQuizItem("🌿", "🌳 나뭇가지", "대벌레", "몸과 다리가 가늘고 길어 영락없는 나뭇가지처럼 완벽하게 위장하는 곤충은?", listOf("사마귀", "방아깨비", "하늘소"), "천적이 다가오면 바람에 흔들리는 나뭇가지인 척 꼼짝도 안 해요!"),
            InsectQuizItem("🪰", "💧 맑은 하천", "하루살이", "애벌레로 물속에서 1년 넘게 살다가 어른벌레가 되면 입이 퇴화해 단 며칠만 살다 가는 곤충은?", listOf("잠자리", "모기", "매미"), "어른벌레 수명이 매우 짧아 '하루살이'라는 이름이 붙었어요!"),
            InsectQuizItem("🪲", "☀️ 산길·모래밭", "길앞잡이", "알록달록한 금속 광택을 띠며, 사람이 다가가면 몇 미터 앞으로 날아가 앉아 길을 안내하는 듯한 곤충은?", listOf("무당벌레", "물방개", "귀뚜라미"), "날카로운 큰 턱으로 작은 벌레를 빠르게 쫓아가 사냥해요!"),
            InsectQuizItem("🦋", "🌸 산과 들", "제비나비", "검은 날개에 영롱한 청록빛 광택이 돌고 뒷날개 꼬리가 제비처럼 길게 뻗은 아름다운 나비는?", listOf("배추흰나비", "호랑나비", "노랑나비"), "햇빛을 받으면 검은 날개가 에메랄드빛으로 반짝여요!"),
            InsectQuizItem("🪲", "🌳 나무 수액", "풍뎅이(꽃무지)", "초록빛·구릿빛 광택이 반짝이며 여름철 꽃가루나 나무 수액을 좋아하는 둥근 딱정벌레는?", listOf("사마귀", "잠자리", "메뚜기"), "흰점박이꽃무지 애벌레는 '꽃벵이'로도 불려요!"),
            InsectQuizItem("🪲", "💧 연못 물속", "송장헤엄치게", "등을 아래로 하고 배를 하늘로 향한 채 뒤집혀서 헤엄치는 독특한 물속 곤충은?", listOf("소금쟁이", "물방개", "장수풍뎅이"), "긴 뒷다리를 노처럼 저으며 거꾸로 헤엄쳐요!"),
            InsectQuizItem("🪰", "💧 연못가 풀숲", "실잠자리", "몸이 실처럼 가늘고 앉을 때 네 날개를 등 위로 가지런히 접는 작은 잠자리는?", listOf("고추잠자리", "장수잠자리", "매미"), "왕잠자리와 달리 쉬는 동안 날개를 접는 것이 큰 특징이에요!"),
            InsectQuizItem("🦋", "🌙 밤하늘·불빛", "나방", "나비와 비슷하지만 주로 밤에 활동하고, 더듬이가 깃털이나 빗살 모양인 곤충은?", listOf("호랑나비", "꿀벌", "잠자리"), "앉을 때 날개를 지붕처럼 넓게 펴고 쉬는 종류가 많아요!"),
            InsectQuizItem("🪲", "🌳 나무 껍질", "비단벌레", "무지개처럼 영롱한 초록·황금 금속 빛깔을 띠어 신라 시대 왕관 장식에도 쓰였던 천연기념물 곤충은?", listOf("소똥구리", "장수풍뎅이", "하늘소"), "경주 황남대총에서 비단벌레 날개로 꾸민 말안장이 발견됐어요!"),
            InsectQuizItem("🦗", "🍂 땅굴", "땅강아지", "두더지처럼 넓적한 앞다리로 땅속을 파고 다니며 지렁이나 식물 뿌리를 먹는 곤충은?", listOf("개미", "귀뚜라미", "방아깨비"), "땅속에서 굴을 파고 살지만 날개도 있어 밤에 불빛으로 날아오기도 해요!"),
            InsectQuizItem("🐜", "🏖️ 모래땅", "명주잠자리(개미귀신)", "애벌레 시절 모래에 깔때기 함정을 파고 빠져든 개미를 잡아먹는 '개미지옥'의 주인공 곤충은?", listOf("잠자리", "사마귀", "소금쟁이"), "어른벌레가 되면 가늘고 우아한 명주잠자리가 돼요!"),
            InsectQuizItem("🪲", "🌳 낙엽 밑", "폭탄먼지벌레", "위험을 느끼면 꽁무니에서 100°C 가까운 뜨거운 화학 가스를 '펑!' 뿜어 천적을 쫓는 곤충은?", listOf("무당벌레", "반딧불이", "소금쟁이"), "몸속 두 가지 화학 물질이 만나 폭발적인 방어 가스를 만들어요!")
        )
    }

    val questions = remember(difficulty, nonce) { bank.shuffled().take(questionCount) }
    var currentIdx by remember(difficulty, nonce) { mutableIntStateOf(0) }
    var feedback by remember(difficulty, nonce) { mutableStateOf("특징을 잘 읽고 알맞은 곤충 이름을 골라보세요!") }
    var showHint by remember(difficulty, nonce) { mutableStateOf(false) }
    var wrongChoice by remember(difficulty, nonce) { mutableStateOf<String?>(null) }

    val item = questions[currentIdx]
    val choices = remember(difficulty, nonce, currentIdx) {
        (item.distractors + item.name).shuffled()
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(14.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "🐞 곤충 탐험 ${currentIdx + 1} / ${questions.size}",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = AccentEmerald
                )
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(10.dp))
                        .background(Color(0xFFECFDF5))
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = item.habitat,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = AccentEmerald
                    )
                }
            }
        }

        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(item.emoji, fontSize = 50.sp)
                Text(
                    text = item.clue,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextDark,
                    textAlign = TextAlign.Center
                )
                if (showHint && difficulty != MiniGameDifficulty.HARD) {
                    Text(
                        text = "💡 힌트: ${item.hint}",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFB45309),
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(10.dp))
                            .background(Color(0xFFFEF3C7))
                            .padding(8.dp)
                    )
                }
            }
        }

        Text(
            text = feedback,
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            color = if (showHint) DangerRose else PrimaryIndigo,
            textAlign = TextAlign.Center
        )

        val row1 = choices.take(2)
        val row2 = choices.drop(2).take(2)
        Column(verticalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
            listOf(row1, row2).forEach { row ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    row.forEach { choice ->
                        val isWrong = wrongChoice == choice
                        Button(
                            onClick = {
                                if (choice == item.name) {
                                    onCorrect()
                                    showHint = false
                                    wrongChoice = null
                                    if (currentIdx + 1 >= questions.size) {
                                        feedback = "🎉 ${questions.size}마리 곤충을 모두 맞혔어요!"
                                        onWin()
                                    } else {
                                        currentIdx++
                                        feedback = "✨ 정답! 다음 곤충을 맞혀 보세요!"
                                    }
                                } else {
                                    onWrong()
                                    wrongChoice = choice
                                    showHint = true
                                    feedback = if (difficulty == MiniGameDifficulty.HARD) {
                                        "🔥 어려움 모드(힌트 없음)! 다시 신중히 골라보세요!"
                                    } else {
                                        "😅 아깝다! 아래 힌트를 보고 다시 골라보세요!"
                                    }
                                }
                            },
                            shape = RoundedCornerShape(16.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (isWrong) DangerRose else PrimaryIndigo
                            ),
                            modifier = Modifier
                                .weight(1f)
                                .height(58.dp)
                        ) {
                            Text(
                                text = choice,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.ExtraBold,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            }
        }
    }
}

// =========================================================================
// 6. ⭕ 초등 전 교과 상식 OX 스피드 퀴즈 (30문제 은행 · 쉬움 6 / 보통 8 / 어려움 12!)
// =========================================================================
private data class OxQuizItem(
    val category: String,
    val statement: String,
    val isTrue: Boolean,
    val explanation: String
)

@Composable
private fun BrainOxQuizGame(
    difficulty: MiniGameDifficulty,
    nonce: Int,
    onCorrect: () -> Unit,
    onWrong: () -> Unit,
    onWin: () -> Unit
) {
    val totalQuestions = when (difficulty) {
        MiniGameDifficulty.EASY -> 6
        MiniGameDifficulty.NORMAL -> 8
        MiniGameDifficulty.HARD -> 12
    }
    val bank = remember {
        listOf(
            OxQuizItem("🔬 과학", "태양계에서 가장 큰 행성은 토성이다.", false, "가장 큰 행성은 '목성'이에요! 토성은 아름다운 고리가 유명해요."),
            OxQuizItem("🔬 과학", "식물의 잎은 햇빛을 받아 광합성을 하며 산소를 만든다.", true, "광합성으로 양분(녹말)과 산소를 만들어 내요!"),
            OxQuizItem("🔬 과학", "거미는 다리가 6개이므로 곤충에 속한다.", false, "거미는 다리가 8개이고 머리가슴·배로 나뉘어 곤충이 아니에요!"),
            OxQuizItem("🔬 과학", "물은 0°C 이하에서 얼어 고체인 얼음이 된다.", true, "1기압에서 물의 어는점은 0°C, 끓는점은 100°C예요!"),
            OxQuizItem("🔬 과학", "고래와 박쥐는 모두 새끼를 낳아 젖을 먹이는 포유류이다.", true, "물속과 하늘에 살지만 둘 다 포유류예요!"),
            OxQuizItem("🔬 과학", "자석의 같은 극(N극과 N극)끼리는 서로 강하게 끌어당긴다.", false, "같은 극은 밀어내고, 다른 극(N극과 S극)이 끌어당겨요!"),
            OxQuizItem("🏛️ 역사", "훈민정음은 조선의 제4대 임금인 세종대왕이 창제했다.", true, "1443년에 창제하고 1446년에 반포했어요!"),
            OxQuizItem("🏛️ 역사", "거북선은 고려 시대 강감찬 장군이 만든 배이다.", false, "조선 시대 임진왜란 때 이순신 장군이 활약시킨 돌격선이에요!"),
            OxQuizItem("🏛️ 역사", "팔만대장경은 고려 시대에 몽골 침략을 물리치기 위해 새겼다.", true, "지금도 해인사 장경판전에 완벽하게 보존되어 있어요!"),
            OxQuizItem("🏛️ 역사", "대동여지도는 조선 후기 김정호가 전국을 답사해 만든 지도이다.", true, "접어서 들고 다닐 수 있는 정밀한 목판 지도예요!"),
            OxQuizItem("🗺️ 사회", "대한민국의 가장 동쪽 끝에 있는 섬은 독도이다.", true, "경상북도 울릉군에 속한 우리 고유의 영토예요!"),
            OxQuizItem("🗺️ 사회", "대한민국의 삼권분립 기관은 국회·정부·법원이다.", true, "입법·행정·사법부가 서로 견제하고 균형을 이뤄요!"),
            OxQuizItem("🗺️ 사회", "호주의 수도는 시드니이다.", false, "시드니는 가장 큰 도시이고, 공식 수도는 '캔버라'예요!"),
            OxQuizItem("🗺️ 사회", "지도에서 등고선 간격이 좁을수록 경사가 완만한 평지이다.", false, "간격이 좁고 촘촘할수록 경사가 가파른 산이에요!"),
            OxQuizItem("🗺️ 사회", "우리나라의 화폐를 발행하는 중앙은행은 한국은행이다.", true, "물가 안정과 화폐 발행을 담당하는 중앙은행이에요!"),
            OxQuizItem("📐 수학", "삼각형의 세 내각의 합은 항상 180도이다.", true, "어떤 모양의 삼각형이든 세 각을 합하면 180°예요!"),
            OxQuizItem("📐 수학", "1은 약수가 1개뿐이므로 소수(Prime number)이다.", false, "소수는 1과 자기 자신만 약수로 가지는 2 이상의 수예요! (가장 작은 소수는 2)"),
            OxQuizItem("📐 수학", "1m는 100cm와 같다.", true, "1km = 1000m, 1m = 100cm, 1cm = 10mm예요!"),
            OxQuizItem("📐 수학", "정사각형의 네 변의 길이는 모두 같고 네 각은 모두 직각(90°)이다.", true, "네 변과 네 각이 모두 같은 완벽한 사각형이에요!"),
            OxQuizItem("🎨 예체능", "빨간색 물감과 파란색 물감을 섞으면 초록색이 된다.", false, "빨강+파랑=보라색! 파랑+노랑이 초록색이에요!"),
            OxQuizItem("🎨 예체능", "사물놀이의 네 악기는 꽹과리·징·장구·북이다.", true, "번개·바람·비·구름의 자연 소리를 담고 있어요!"),
            OxQuizItem("🎨 예체능", "'모나리자'를 그린 화가는 빈센트 반 고흐이다.", false, "르네상스 천재 화가 '레오나르도 다 빈치'의 작품이에요!"),
            OxQuizItem("🎨 예체능", "가야금은 12개의 줄을 손가락으로 뜯어 연주하는 우리나라 전통 악기이다.", true, "가야의 우륵이 발전시킨 아름다운 현악기예요!"),
            OxQuizItem("🤖 코딩·안전", "화재가 발생했을 때는 엘리베이터 대신 비상 계단으로 대피해야 한다.", true, "정전으로 갇힐 수 있어 반드시 낮은 자세로 계단을 이용해요!"),
            OxQuizItem("🤖 코딩·안전", "컴퓨터가 모든 정보를 표현할 때 사용하는 이진수는 0과 1로 이루어져 있다.", true, "전기 신호의 꺼짐(0)과 켜짐(1)으로 모든 데이터를 처리해요!"),
            OxQuizItem("🤖 코딩·안전", "프로그램의 오류(버그)를 찾아 고치는 과정을 '디버깅'이라고 한다.", true, "오류를 고치며 코드를 완성하는 핵심 과정이에요!"),
            OxQuizItem("🤖 코딩·안전", "남이 만든 그림이나 글을 허락 없이 출처도 없이 베껴 쓰면 저작권 침해이다.", true, "창작자의 권리를 존중하고 반드시 출처를 밝혀야 해요!"),
            OxQuizItem("📖 국어", "'금새'와 '금세' 중 올바른 맞춤법 표기는 '금세'이다.", true, "'금시에'가 줄어든 말이므로 '금세'가 맞아요!"),
            OxQuizItem("📖 국어", "사자성어 '일석이조'는 돌 하나를 던져 새 두 마리를 잡는다는 뜻이다.", true, "한 가지 일로 두 가지 이익을 얻는다는 뜻이에요!"),
            OxQuizItem("🦁 동물", "펭귄은 북극에만 살고 북극곰과 함께 지낸다.", false, "펭귄은 남반구(남극), 북극곰은 북극에 살아 서로 만나지 않아요!")
        )
    }

    val questions = remember(difficulty, nonce) { bank.shuffled().take(totalQuestions) }
    var currentIdx by remember(difficulty, nonce) { mutableIntStateOf(0) }
    var wrongCount by remember(difficulty, nonce) { mutableIntStateOf(0) }
    var feedback by remember(difficulty, nonce) { mutableStateOf("문장이 맞으면 ⭕, 틀리면 ❌를 빠르게 눌러보세요!") }
    var timeLeft by remember(difficulty, nonce, currentIdx) { mutableIntStateOf(if (difficulty == MiniGameDifficulty.HARD) 8 else 15) }
    var failed by remember(difficulty, nonce) { mutableStateOf(false) }

    val item = questions[currentIdx]

    LaunchedEffect(difficulty, nonce, currentIdx, failed) {
        if (failed) return@LaunchedEffect
        val limit = if (difficulty == MiniGameDifficulty.HARD) 8 else 15
        timeLeft = limit
        while (timeLeft > 0) {
            delay(1000L)
            timeLeft--
        }
        onWrong()
        wrongCount++
        feedback = "⏰ 시간 초과! ${item.explanation}"
        if (difficulty == MiniGameDifficulty.HARD && wrongCount >= 2) {
            failed = true
        } else if (currentIdx + 1 < questions.size) {
            currentIdx++
        } else {
            onWin()
        }
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(14.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("⭕ OX 퀴즈 ${currentIdx + 1}/${questions.size}", fontWeight = FontWeight.ExtraBold, fontSize = 15.sp, color = PrimaryIndigo)
                Text("⏱️ ${timeLeft}초", fontWeight = FontWeight.ExtraBold, fontSize = 15.sp, color = DangerRose)
            }
        }

        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.fillMaxWidth().padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(10.dp))
                        .background(Color(0xFFEEF2FF))
                        .padding(horizontal = 10.dp, vertical = 4.dp)
                ) {
                    Text(item.category, fontSize = 12.sp, fontWeight = FontWeight.Bold, color = PrimaryIndigo)
                }
                Text(
                    text = item.statement,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = TextDark,
                    textAlign = TextAlign.Center
                )
            }
        }

        Text(
            text = feedback,
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            color = PrimaryIndigo,
            textAlign = TextAlign.Center
        )

        if (!failed) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Button(
                    onClick = {
                        if (item.isTrue) {
                            onCorrect()
                            feedback = "✅ 정답! ${item.explanation}"
                            if (currentIdx + 1 >= questions.size) onWin() else currentIdx++
                        } else {
                            onWrong()
                            wrongCount++
                            feedback = "❌ 오답! ${item.explanation}"
                            if (difficulty == MiniGameDifficulty.HARD && wrongCount >= 2) failed = true
                        }
                    },
                    shape = RoundedCornerShape(20.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = AccentEmerald),
                    modifier = Modifier.weight(1f).height(88.dp)
                ) {
                    Text("⭕ 맞아요", fontSize = 22.sp, fontWeight = FontWeight.ExtraBold)
                }
                Button(
                    onClick = {
                        if (!item.isTrue) {
                            onCorrect()
                            feedback = "✅ 정답! ${item.explanation}"
                            if (currentIdx + 1 >= questions.size) onWin() else currentIdx++
                        } else {
                            onWrong()
                            wrongCount++
                            feedback = "❌ 오답! ${item.explanation}"
                            if (difficulty == MiniGameDifficulty.HARD && wrongCount >= 2) failed = true
                        }
                    },
                    shape = RoundedCornerShape(20.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = DangerRose),
                    modifier = Modifier.weight(1f).height(88.dp)
                ) {
                    Text("❌ 틀려요", fontSize = 22.sp, fontWeight = FontWeight.ExtraBold)
                }
            }
        } else {
            Button(
                onClick = {
                    currentIdx = 0
                    wrongCount = 0
                    failed = false
                    feedback = "🔥 어려움 모드 재도전! 2번 틀리기 전에 12문제를 풀어보세요!"
                },
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(containerColor = SecondaryAmber)
            ) {
                Text("🔥 2번 틀려서 실패! 다시 도전하기", fontWeight = FontWeight.ExtraBold)
            }
        }
    }
}
