package com.mathmonsterrpg.app.ui.screens

import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mathmonsterrpg.app.model.MemoryCard
import com.mathmonsterrpg.app.model.MemoryGameState
import com.mathmonsterrpg.app.ui.theme.AccentEmerald
import com.mathmonsterrpg.app.ui.theme.PrimaryIndigo
import com.mathmonsterrpg.app.ui.theme.SecondaryAmber
import com.mathmonsterrpg.app.ui.theme.SurfaceBg
import com.mathmonsterrpg.app.ui.theme.TextDark
import com.mathmonsterrpg.app.ui.theme.TextMuted

@Composable
fun MemoryGameScreen(
    grade: Int,
    state: MemoryGameState,
    onFlipCard: (Int) -> Unit,
    onPlayAgain: () -> Unit,
    onExitToHome: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(SurfaceBg)
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(start = 16.dp, end = 16.dp, top = 10.dp, bottom = 36.dp)
    ) {
        // Top Bar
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
                text = "${state.subject.emoji} ${state.subject.displayName} 기억력 카드 (${grade}학년)",
                fontSize = 16.sp,
                fontWeight = FontWeight.ExtraBold,
                color = TextDark
            )
            Text(
                text = "${state.matchedPairs}/${state.totalPairs}쌍",
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = PrimaryIndigo
            )
        }

        // Info & Feedback Card
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = state.feedback,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = PrimaryIndigo,
                    modifier = Modifier.weight(1f)
                )
                Text(
                    text = "시도 ${state.moves}회",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextMuted
                )
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // 3x4 Portrait Card Grid (12 cards = 6 pairs)
        LazyVerticalGrid(
            columns = GridCells.Fixed(3),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            contentPadding = PaddingValues(bottom = 16.dp),
            modifier = Modifier.weight(1f)
        ) {
            items(state.cards, key = { it.id }) { card ->
                MemoryCardTile(
                    card = card,
                    enabled = !state.isLocked && !card.isFlipped && !card.isMatched,
                    onClick = { onFlipCard(card.id) }
                )
            }
        }
    }

    if (state.isCompleted) {
        AlertDialog(
            onDismissRequest = {},
            title = { Text("🎉 카드 짝맞추기 완료!", fontWeight = FontWeight.ExtraBold) },
            text = {
                Text(
                    "총 ${state.moves}번 만에 모든 수학 카드를 맞췄어요!\n" +
                        "보상: +${state.earnedGold}G, +${state.earnedExp} EXP",
                    fontSize = 15.sp
                )
            },
            confirmButton = {
                Button(onClick = onPlayAgain) {
                    Text("한 판 더!")
                }
            },
            dismissButton = {
                TextButton(onClick = onExitToHome) {
                    Text("홈으로")
                }
            }
        )
    }
}

@Composable
private fun MemoryCardTile(
    card: MemoryCard,
    enabled: Boolean,
    onClick: () -> Unit
) {
    val revealed = card.isFlipped || card.isMatched
    val bgColor = when {
        card.isMatched -> Color(0xFFD1FAE5)
        card.isFlipped && card.isQuestion -> Color(0xFFEEF2FF)
        card.isFlipped -> Color(0xFFFEF3C7)
        else -> PrimaryIndigo
    }
    val textColor = when {
        card.isMatched -> Color(0xFF065F46)
        card.isFlipped && card.isQuestion -> PrimaryIndigo
        card.isFlipped -> Color(0xFF92400E)
        else -> Color.White
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(0.85f)
            .clip(RoundedCornerShape(18.dp))
            .background(bgColor)
            .clickable(enabled = enabled, onClick = onClick)
            .padding(8.dp),
        contentAlignment = Alignment.Center
    ) {
        if (revealed) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = if (card.isQuestion) "문제" else "정답",
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (card.isMatched) AccentEmerald else if (card.isQuestion) PrimaryIndigo else SecondaryAmber
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = card.label,
                    fontSize = if (card.label.length > 8) 14.sp else 19.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = textColor,
                    textAlign = TextAlign.Center
                )
            }
        } else {
            Text(
                text = "?",
                fontSize = 30.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color.White.copy(alpha = 0.9f)
            )
        }
    }
}
