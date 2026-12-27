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
    onWinMiniGame: (gold: Int, exp: Int) -> Unit,
    onTapSound: () -> Unit,
    onCorrectSound: () -> Unit,
    onWrongSound: () -> Unit,
    onBackToAdventure: () -> Unit,
    onExitToHome: () -> Unit,
    modifier: Modifier = Modifier
) {
    var winInfo by remember(gameType) { mutableStateOf<Pair<Int, Int>?>(null) }
    var restartNonce by remember(gameType) { mutableIntStateOf(0) }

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
                winInfo = null
                restartNonce++
            }) {
                Text("🔄 새로고침", fontSize = 12.sp, fontWeight = FontWeight.Bold)
            }
        }

        // Quick 5-game switcher strip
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

        Spacer(modifier = Modifier.height(12.dp))

        // Active Mini-game Body
        Box(modifier = Modifier.weight(1f).fillMaxWidth()) {
            when (gameType) {
                MiniGameType.SLIDING_PUZZLE -> SlidingPuzzleGame(
                    nonce = restartNonce,
                    onTap = onTapSound,
                    onWin = {
                        if (winInfo == null) {
                            onWinMiniGame(30, 25)
                            winInfo = 30 to 25
                        }
                    }
                )
                MiniGameType.COLOR_SEQUENCE -> ColorSequenceGame(
                    nonce = restartNonce,
                    onTap = onTapSound,
                    onCorrect = onCorrectSound,
                    onWrong = onWrongSound,
                    onWin = {
                        if (winInfo == null) {
                            onWinMiniGame(30, 25)
                            winInfo = 30 to 25
                        }
                    }
                )
                MiniGameType.WHACK_MONSTER -> WhackMonsterGame(
                    nonce = restartNonce,
                    onCorrect = onCorrectSound,
                    onWrong = onWrongSound,
                    onWin = {
                        if (winInfo == null) {
                            onWinMiniGame(25, 20)
                            winInfo = 25 to 20
                        }
                    }
                )
                MiniGameType.SPEED_NUMBERS -> SpeedNumbersGame(
                    nonce = restartNonce,
                    onCorrect = onCorrectSound,
                    onWrong = onWrongSound,
                    onWin = {
                        if (winInfo == null) {
                            onWinMiniGame(30, 25)
                            winInfo = 30 to 25
                        }
                    }
                )
                MiniGameType.INSECT_QUIZ -> InsectQuizGame(
                    nonce = restartNonce,
                    onCorrect = onCorrectSound,
                    onWrong = onWrongSound,
                    onWin = {
                        if (winInfo == null) {
                            onWinMiniGame(30, 25)
                            winInfo = 30 to 25
                        }
                    }
                )
                MiniGameType.MEMORY_CARD -> Unit
            }
        }
    }

    winInfo?.let { (gold, exp) ->
        AlertDialog(
            onDismissRequest = {},
            title = { Text("🎉 미니게임 클리어!", fontWeight = FontWeight.ExtraBold) },
            text = {
                Text(
                    text = "${gameType.emoji} ${gameType.displayName}을(를) 멋지게 성공했어요!\n보상: +${gold}G · +${exp} EXP · 🧪 회복 포션 +1개\n하트 5개가 가득 충전되었어요!",
                    fontSize = 14.sp
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        winInfo = null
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
                        winInfo = null
                        restartNonce++
                    }) {
                        Text("다시 하기")
                    }
                    TextButton(onClick = {
                        winInfo = null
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
// 1. 🧩 3×3 숫자 슬라이딩 퍼즐 (Guaranteed solvable!)
// =========================================================================
@Composable
private fun SlidingPuzzleGame(
    nonce: Int,
    onTap: () -> Unit,
    onWin: () -> Unit
) {
    fun generateSolvableBoard(): List<Int> {
        val board = mutableListOf(1, 2, 3, 4, 5, 6, 7, 8, 0)
        var emptyIdx = 8
        var prevIdx = -1
        repeat(36) {
            val r = emptyIdx / 3
            val c = emptyIdx % 3
            val neighbors = mutableListOf<Int>()
            if (r > 0) neighbors.add((r - 1) * 3 + c)
            if (r < 2) neighbors.add((r + 1) * 3 + c)
            if (c > 0) neighbors.add(r * 3 + (c - 1))
            if (c < 2) neighbors.add(r * 3 + (c + 1))
            val candidates = neighbors.filter { it != prevIdx }.ifEmpty { neighbors }
            val pick = candidates[Random.nextInt(candidates.size)]
            board[emptyIdx] = board[pick]
            board[pick] = 0
            prevIdx = emptyIdx
            emptyIdx = pick
        }
        return board.toList()
    }

    var tiles by remember(nonce) { mutableStateOf(generateSolvableBoard()) }
    var moves by remember(nonce) { mutableIntStateOf(0) }
    val goal = remember { listOf(1, 2, 3, 4, 5, 6, 7, 8, 0) }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(14.dp)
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
                Text("빈칸 옆 숫자를 눌러 1~8 순서로 맞추세요!", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = PrimaryIndigo)
                Text("이동 ${moves}회", fontSize = 13.sp, fontWeight = FontWeight.ExtraBold, color = TextMuted)
            }
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .background(Color(0xFFE0E7FF))
                .padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            for (row in 0 until 3) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    for (col in 0 until 3) {
                        val idx = row * 3 + col
                        val value = tiles[idx]
                        val isCorrectSpot = value != 0 && value == idx + 1
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .aspectRatio(1f)
                                .clip(RoundedCornerShape(16.dp))
                                .background(
                                    when {
                                        value == 0 -> Color(0xFFC7D2FE).copy(alpha = 0.45f)
                                        isCorrectSpot -> AccentEmerald
                                        else -> PrimaryIndigo
                                    }
                                )
                                .clickable(enabled = value != 0) {
                                    val emptyIdx = tiles.indexOf(0)
                                    val er = emptyIdx / 3
                                    val ec = emptyIdx % 3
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
                                    fontSize = 34.sp,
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
// 2. 🎨 색깔 순서 기억 (Simon Says — 3 Rounds: 3 → 4 → 5 steps)
// =========================================================================
@Composable
private fun ColorSequenceGame(
    nonce: Int,
    onTap: () -> Unit,
    onCorrect: () -> Unit,
    onWrong: () -> Unit,
    onWin: () -> Unit
) {
    val pads = remember {
        listOf(
            Triple("빨강", Color(0xFFEF4444), "❤️"),
            Triple("파랑", Color(0xFF3B82F6), "💙"),
            Triple("노랑", Color(0xFFF59E0B), "💛"),
            Triple("초록", Color(0xFF10B981), "💚")
        )
    }
    var round by remember(nonce) { mutableIntStateOf(1) }
    var sequence by remember(nonce) { mutableStateOf(List(3) { Random.nextInt(4) }) }
    var activePad by remember(nonce) { mutableIntStateOf(-1) }
    var isShowing by remember(nonce) { mutableStateOf(true) }
    var inputIndex by remember(nonce) { mutableIntStateOf(0) }
    var playTrigger by remember(nonce) { mutableIntStateOf(0) }
    var feedback by remember(nonce) { mutableStateOf("반짝이는 순서를 잘 기억하세요!") }

    LaunchedEffect(nonce, round, playTrigger) {
        isShowing = true
        inputIndex = 0
        feedback = "👀 라운드 $round/3: 순서를 잘 보세요!"
        delay(500L)
        for (padIdx in sequence) {
            activePad = padIdx
            onTap()
            delay(480L)
            activePad = -1
            delay(220L)
        }
        isShowing = false
        feedback = "👆 이제 기억한 순서대로 눌러보세요! (0/${sequence.size})"
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(14.dp)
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

        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            for (row in 0 until 2) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    for (col in 0 until 2) {
                        val idx = row * 2 + col
                        val (label, baseColor, emoji) = pads[idx]
                        val lit = activePad == idx
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .aspectRatio(1.1f)
                                .clip(RoundedCornerShape(22.dp))
                                .background(if (lit) baseColor else baseColor.copy(alpha = 0.52f))
                                .border(
                                    width = if (lit) 4.dp else 1.dp,
                                    color = if (lit) Color.White else baseColor,
                                    shape = RoundedCornerShape(22.dp)
                                )
                                .clickable(enabled = !isShowing) {
                                    if (idx == sequence[inputIndex]) {
                                        onCorrect()
                                        val nextIdx = inputIndex + 1
                                        if (nextIdx >= sequence.size) {
                                            if (round >= 3) {
                                                feedback = "🎉 3라운드 모두 성공!"
                                                onWin()
                                            } else {
                                                round++
                                                sequence = List(round + 2) { Random.nextInt(4) }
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
                                Text(emoji, fontSize = 36.sp)
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(label, color = Color.White, fontWeight = FontWeight.ExtraBold, fontSize = 16.sp)
                            }
                        }
                    }
                }
            }
        }
    }
}

// =========================================================================
// 3. ⚡ 두더지(몬스터) 잡기 (20s Reflex Game — 10+ pts to win!)
// =========================================================================
@Composable
private fun WhackMonsterGame(
    nonce: Int,
    onCorrect: () -> Unit,
    onWrong: () -> Unit,
    onWin: () -> Unit
) {
    val monsters = remember { listOf("👾", "🐉", "👻", "🦊", "🐙") }
    var timeLeft by remember(nonce) { mutableIntStateOf(20) }
    var score by remember(nonce) { mutableIntStateOf(0) }
    var activeHole by remember(nonce) { mutableIntStateOf(-1) }
    var activeEmoji by remember(nonce) { mutableStateOf("👾") }
    var isBomb by remember(nonce) { mutableStateOf(false) }
    var finished by remember(nonce) { mutableStateOf(false) }
    var localRetry by remember(nonce) { mutableIntStateOf(0) }

    LaunchedEffect(nonce, localRetry) {
        timeLeft = 20
        score = 0
        finished = false
        while (timeLeft > 0) {
            delay(1000L)
            timeLeft--
        }
        activeHole = -1
        finished = true
        if (score >= 10) {
            onWin()
        }
    }

    LaunchedEffect(nonce, localRetry, finished) {
        while (!finished) {
            activeHole = Random.nextInt(9)
            isBomb = Random.nextInt(100) < 20
            activeEmoji = if (isBomb) "💣" else monsters[Random.nextInt(monsters.size)]
            delay(680L)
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
                Text("⏱️ ${timeLeft}초", fontSize = 15.sp, fontWeight = FontWeight.ExtraBold, color = DangerRose)
                Text("🎯 목표 10점", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = TextMuted)
                Text("점수 ${score}점", fontSize = 16.sp, fontWeight = FontWeight.ExtraBold, color = AccentEmerald)
            }
        }

        Text(
            text = "몬스터는 터치(+1점), 💣 폭탄은 피하세요(-1점)!",
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            color = PrimaryIndigo
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .background(Color(0xFFDCFCE7))
                .padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            for (row in 0 until 3) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    for (col in 0 until 3) {
                        val idx = row * 3 + col
                        val isHere = activeHole == idx && !finished
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .aspectRatio(1f)
                                .clip(RoundedCornerShape(18.dp))
                                .background(if (isHere) Color.White else Color(0xFF86EFAC))
                                .border(2.dp, Color(0xFF22C55E), RoundedCornerShape(18.dp))
                                .clickable(enabled = isHere) {
                                    if (isBomb) {
                                        onWrong()
                                        score = (score - 1).coerceAtLeast(0)
                                    } else {
                                        onCorrect()
                                        score++
                                    }
                                    activeHole = -1
                                },
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = if (isHere) activeEmoji else "🕳️",
                                fontSize = if (isHere) 38.sp else 24.sp
                            )
                        }
                    }
                }
            }
        }

        if (finished && score < 10) {
            Button(
                onClick = { localRetry++ },
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(containerColor = SecondaryAmber),
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 10.dp)
            ) {
                Text("😅 ${score}점! 10점 이상 다시 도전하기", fontWeight = FontWeight.ExtraBold)
            }
        }
    }
}

// =========================================================================
// 4. 🔢 1~16 순서 터치 (4×4 Speed Number Grid)
// =========================================================================
@Composable
private fun SpeedNumbersGame(
    nonce: Int,
    onCorrect: () -> Unit,
    onWrong: () -> Unit,
    onWin: () -> Unit
) {
    val numbers = remember(nonce) { (1..16).shuffled() }
    var nextTarget by remember(nonce) { mutableIntStateOf(1) }
    var elapsedTenths by remember(nonce) { mutableIntStateOf(0) }
    var completed by remember(nonce) { mutableStateOf(false) }

    LaunchedEffect(nonce, completed) {
        while (!completed) {
            delay(100L)
            elapsedTenths++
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
                Text(
                    text = if (completed) "🎉 완료!" else "👆 다음 숫자: $nextTarget",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = PrimaryIndigo
                )
                Text(
                    text = "⏱️ ${elapsedTenths / 10}.${elapsedTenths % 10}초",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextMuted
                )
            }
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(18.dp))
                .background(Color(0xFFFEF3C7))
                .padding(10.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            for (row in 0 until 4) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    for (col in 0 until 4) {
                        val value = numbers[row * 4 + col]
                        val cleared = value < nextTarget
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .aspectRatio(1f)
                                .clip(RoundedCornerShape(14.dp))
                                .background(
                                    when {
                                        cleared -> AccentEmerald.copy(alpha = 0.28f)
                                        else -> Color.White
                                    }
                                )
                                .border(
                                    width = 1.5.dp,
                                    color = if (cleared) AccentEmerald else SecondaryAmber,
                                    shape = RoundedCornerShape(14.dp)
                                )
                                .clickable(enabled = !cleared && !completed) {
                                    if (value == nextTarget) {
                                        onCorrect()
                                        if (nextTarget == 16) {
                                            nextTarget = 17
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
                                fontSize = 22.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = if (cleared) AccentEmerald else TextDark
                            )
                        }
                    }
                }
            }
        }
    }
}

// =========================================================================
// 5. 🐞 곤충 맞히기 게임 (18종 곤충 도감 퀴즈 · 5문제 클리어!)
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
    nonce: Int,
    onCorrect: () -> Unit,
    onWrong: () -> Unit,
    onWin: () -> Unit
) {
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
            InsectQuizItem("🦟", "💧 고인 물", "모기", "가늘고 뾰족한 주둥이로 피를 빨아먹고, 애벌레(장구벌레) 시절은 물속에서 사는 곤충은?", listOf("파리", "잠자리", "꿀벌"), "암컷 모기만 알을 낳기 위해 동물의 피를 빨아요!")
        )
    }

    val questions = remember(nonce) { bank.shuffled().take(5) }
    var currentIdx by remember(nonce) { mutableIntStateOf(0) }
    var feedback by remember(nonce) { mutableStateOf("특징을 잘 읽고 알맞은 곤충 이름을 골라보세요!") }
    var showHint by remember(nonce) { mutableStateOf(false) }
    var wrongChoice by remember(nonce) { mutableStateOf<String?>(null) }

    val item = questions[currentIdx]
    val choices = remember(nonce, currentIdx) {
        (item.distractors + item.name).shuffled()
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

        // Insect clue card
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
                Text(item.emoji, fontSize = 54.sp)
                Text(
                    text = item.clue,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextDark,
                    textAlign = TextAlign.Center
                )
                if (showHint) {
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

        // 2x2 Choices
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
                                        feedback = "🎉 5마리 곤충을 모두 맞혔어요!"
                                        onWin()
                                    } else {
                                        currentIdx++
                                        feedback = "✨ 정답! 다음 곤충을 맞혀 보세요!"
                                    }
                                } else {
                                    onWrong()
                                    wrongChoice = choice
                                    showHint = true
                                    feedback = "😅 아깝다! 아래 힌트를 보고 다시 골라보세요!"
                                }
                            },
                            shape = RoundedCornerShape(16.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (isWrong) DangerRose else PrimaryIndigo
                            ),
                            modifier = Modifier
                                .weight(1f)
                                .height(60.dp)
                        ) {
                            Text(
                                text = choice,
                                fontSize = 16.sp,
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

