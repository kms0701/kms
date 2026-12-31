package com.mathmonsterrpg.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mathmonsterrpg.app.model.GameData
import com.mathmonsterrpg.app.model.LearningSubject
import com.mathmonsterrpg.app.model.PlayerProgress
import com.mathmonsterrpg.app.ui.components.MonsterAvatar
import com.mathmonsterrpg.app.ui.theme.AccentEmerald
import com.mathmonsterrpg.app.ui.theme.PrimaryIndigo
import com.mathmonsterrpg.app.ui.theme.SecondaryAmber
import com.mathmonsterrpg.app.ui.theme.TextDark
import com.mathmonsterrpg.app.ui.theme.TextMuted

@Composable
fun DexScreen(
    progress: PlayerProgress,
    modifier: Modifier = Modifier
) {
    var selectedFilter by remember { mutableStateOf<LearningSubject?>(null) } // null = 전체
    val allMonsters = GameData.allMonsters
    val discoveredCount = progress.defeatedMonsterCounts.size
    val filteredMonsters = remember(selectedFilter) {
        val filter = selectedFilter
        if (filter == null) {
            allMonsters
        } else {
            GameData.normalMonstersFor(filter) + GameData.bossMonstersFor(filter)
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        Text(
            text = "📖 몬스터 도감 ($discoveredCount / ${allMonsters.size})",
            fontSize = 20.sp,
            fontWeight = FontWeight.ExtraBold,
            color = TextDark
        )
        Spacer(modifier = Modifier.height(6.dp))
        val ratio = if (allMonsters.isNotEmpty()) discoveredCount.toFloat() / allMonsters.size else 0f
        LinearProgressIndicator(
            progress = { ratio.coerceIn(0f, 1f) },
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .clip(RoundedCornerShape(4.dp)),
            color = AccentEmerald,
            trackColor = Color(0xFFE2E8F0)
        )
        Spacer(modifier = Modifier.height(10.dp))

        // Subject filter chips
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            item {
                FilterChip(
                    label = "전체 (${allMonsters.size})",
                    selected = selectedFilter == null,
                    onClick = { selectedFilter = null }
                )
            }
            items(LearningSubject.entries) { subject ->
                FilterChip(
                    label = "${subject.emoji} ${subject.displayName}",
                    selected = selectedFilter == subject,
                    onClick = { selectedFilter = subject }
                )
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(bottom = 24.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            items(filteredMonsters, key = { it.id }) { monster ->
                val count = progress.defeatedMonsterCounts[monster.id] ?: 0
                val discovered = count > 0

                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (discovered && monster.isBoss) Color(0xFFFFFBEB) else Color.White
                    ),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        MonsterAvatar(
                            monster = monster,
                            size = 84.dp,
                            isSilhouette = !discovered,
                            animate = false
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = if (discovered) {
                                if (monster.isBoss) "👑 ${monster.name}" else monster.name
                            } else {
                                "???"
                            },
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp,
                            color = if (discovered) TextDark else TextMuted,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = if (discovered) monster.description else "아직 만나지 못한 몬스터",
                            fontSize = 11.sp,
                            color = TextMuted,
                            textAlign = TextAlign.Center,
                            minLines = 2
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = if (discovered) "처치 ${count}회" else "미발견",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (discovered) {
                                if (monster.isBoss) SecondaryAmber else PrimaryIndigo
                            } else TextMuted
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun FilterChip(
    label: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(14.dp))
            .background(if (selected) PrimaryIndigo else Color.White)
            .clickable(onClick = onClick)
            .padding(horizontal = 12.dp, vertical = 7.dp)
    ) {
        Text(
            text = label,
            color = if (selected) Color.White else TextDark,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold
        )
    }
}
