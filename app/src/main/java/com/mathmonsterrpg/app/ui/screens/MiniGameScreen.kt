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
