package com.mathmonsterrpg.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mathmonsterrpg.app.model.GameData
import com.mathmonsterrpg.app.model.PlayerProgress
import com.mathmonsterrpg.app.model.RankingEntry
import com.mathmonsterrpg.app.ui.components.HeroAvatar
import com.mathmonsterrpg.app.ui.theme.AccentEmerald
import com.mathmonsterrpg.app.ui.theme.PrimaryIndigo
import com.mathmonsterrpg.app.ui.theme.SecondaryAmber
import com.mathmonsterrpg.app.ui.theme.TextDark
import com.mathmonsterrpg.app.ui.theme.TextMuted

@Composable
fun RankingScreen(
    progress: PlayerProgress,
    onSaveMyRanking: () -> String,
    modifier: Modifier = Modifier
) {
    var statusMessage by remember { mutableStateOf("") }

    val currentPlayerEntry = RankingEntry(
        name = progress.displayHeroName,
        hero = progress.selectedHero,
        hat = progress.equippedHat,
        faceAccessory = progress.equippedFaceAccessory,
        capeColor = progress.equippedCapeColor,
        grade = progress.selectedGrade,
        level = progress.level,
        score = progress.rankingScore,
        accuracyPercent = progress.overallAccuracyPercent,
        isCurrentPlayer = true
    )

    val allEntries = remember(progress) {
        (GameData.npcRankings + progress.savedRankings + currentPlayerEntry)
            .sortedByDescending { it.score }
    }
    val myRank = allEntries.indexOfFirst { it.isCurrentPlayer } + 1

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        // My Rank Summary Banner
        Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = PrimaryIndigo),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                HeroAvatar(
                    hero = progress.selectedHero,
                    hat = progress.equippedHat,
                    faceAccessory = progress.equippedFaceAccessory,
                    capeColor = progress.equippedCapeColor,
                    capeEnhanceLevel = progress.capeEnhanceLevel,
                    weaponDyeColor = progress.weaponDyeColor,
                    shieldDyeColor = progress.shieldDyeColor,
                    necklaceDyeColor = progress.necklaceDyeColor,
                    hatDyeColor = progress.hatDyeColor,
                    equippedWeaponId = progress.equippedWeaponId,
                    size = 66.dp
                )
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "🏆 명예의 전당 랭킹",
                        color = Color(0xFFFDE68A),
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "${progress.displayHeroName} • 현재 ${myRank}위!",
                        color = Color.White,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                    if (progress.schoolName.isNotBlank()) {
                        Text(
                            text = "🏫 ${progress.schoolName}",
                            color = Color(0xFFBAE6FD),
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    if (progress.heroBio.isNotBlank()) {
                        Text(
                            text = "💬 ${progress.heroBio}",
                            color = Color(0xFFFDE68A),
                            fontSize = 11.sp
                        )
                    }
                    Text(
                        text = "종합 점수 ${progress.rankingScore}점 (정답률 ${progress.overallAccuracyPercent}%)",
                        color = Color(0xFFE0E7FF),
                        fontSize = 12.sp
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "점수 = 레벨×100 + 정답×15 + 최고콤보×25 + 도감×30",
                fontSize = 11.sp,
                color = TextMuted,
                modifier = Modifier.weight(1f)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Button(
                onClick = { statusMessage = onSaveMyRanking() },
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = SecondaryAmber),
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
            ) {
                Text("기록 저장", fontSize = 12.sp, fontWeight = FontWeight.Bold)
            }
        }

        if (statusMessage.isNotEmpty()) {
            Spacer(modifier = Modifier.height(6.dp))
            Text(statusMessage, color = AccentEmerald, fontWeight = FontWeight.Bold, fontSize = 12.sp)
        }

        Spacer(modifier = Modifier.height(10.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(10.dp),
            contentPadding = PaddingValues(bottom = 24.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            itemsIndexed(allEntries) { index, entry ->
                val rank = index + 1
                val medal = when (rank) {
                    1 -> "🥇"
                    2 -> "🥈"
                    3 -> "🥉"
                    else -> "${rank}위"
                }
                val cardColor = when {
                    entry.isCurrentPlayer -> Color(0xFFEEF2FF)
                    rank == 1 -> Color(0xFFFFFBEB)
                    else -> Color.White
                }

                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = cardColor),
                    elevation = CardDefaults.cardElevation(defaultElevation = if (entry.isCurrentPlayer) 4.dp else 1.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier.width(38.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = medal,
                                fontSize = if (rank <= 3) 22.sp else 14.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = PrimaryIndigo
                            )
                        }
                        HeroAvatar(
                            hero = entry.hero,
                            hat = entry.hat,
                            faceAccessory = entry.faceAccessory,
                            capeColor = entry.capeColor,
                            size = 48.dp,
                            animate = false
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = entry.name,
                                    fontWeight = FontWeight.ExtraBold,
                                    fontSize = 15.sp,
                                    color = if (entry.isCurrentPlayer) PrimaryIndigo else TextDark
                                )
                                if (entry.isCurrentPlayer) {
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = "나",
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color.White,
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(6.dp))
                                            .background(PrimaryIndigo)
                                            .padding(horizontal = 6.dp, vertical = 2.dp)
                                    )
                                }
                            }
                            Text(
                                text = "${entry.grade}학년 • Lv.${entry.level} ${entry.hero.displayName} • 정답률 ${entry.accuracyPercent}%",
                                fontSize = 11.sp,
                                color = TextMuted
                            )
                        }
                        Text(
                            text = "${entry.score}점",
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 15.sp,
                            color = if (rank == 1) SecondaryAmber else PrimaryIndigo
                        )
                    }
                }
            }
        }
    }
}
