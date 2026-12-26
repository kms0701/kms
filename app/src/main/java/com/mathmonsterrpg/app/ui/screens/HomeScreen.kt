package com.mathmonsterrpg.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mathmonsterrpg.app.model.GameData
import com.mathmonsterrpg.app.model.GameMode
import com.mathmonsterrpg.app.model.HeroCharacter
import com.mathmonsterrpg.app.model.PlayerProgress
import com.mathmonsterrpg.app.ui.components.HeroAvatar
import com.mathmonsterrpg.app.ui.theme.AccentEmerald
import com.mathmonsterrpg.app.ui.theme.DangerRose
import com.mathmonsterrpg.app.ui.theme.NightSkyBottom
import com.mathmonsterrpg.app.ui.theme.NightSkyTop
import com.mathmonsterrpg.app.ui.theme.PrimaryIndigo
import com.mathmonsterrpg.app.ui.theme.SecondaryAmber
import com.mathmonsterrpg.app.ui.theme.TextDark
import com.mathmonsterrpg.app.ui.theme.TextMuted

@Composable
fun HomeScreen(
    progress: PlayerProgress,
    onSelectHero: (HeroCharacter) -> Unit,
    onSelectGrade: (Int) -> Unit,
    onStartMode: (GameMode) -> Unit,
    onStartMemoryGame: () -> Unit,
    onToggleSound: () -> Unit,
    modifier: Modifier = Modifier
) {
    val scrollState = rememberScrollState()
    val nextMonster = GameData.monsterForStage(progress.currentStage)

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Hero banner card
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(24.dp))
                .background(
                    Brush.verticalGradient(listOf(NightSkyTop, NightSkyBottom))
                )
                .padding(18.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "수학 몬스터 RPG",
                            color = Color.White,
                            fontSize = 21.sp,
                            fontWeight = FontWeight.ExtraBold
                        )
                        Box(
                            modifier = Modifier
                                .clip(CircleShape)
                                .background(Color.White.copy(alpha = 0.16f))
                                .clickable { onToggleSound() }
                                .padding(horizontal = 8.dp, vertical = 3.dp)
                        ) {
                            Text(
                                text = if (progress.soundEnabled) "🔊" else "🔇",
                                fontSize = 14.sp
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "Lv.${progress.level} ${progress.selectedHero.displayName}  |  공격력 ${progress.totalAttack}",
                        color = Color(0xFFE0E7FF),
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    val expFraction = (progress.exp.toFloat() / progress.expToNextLevel.toFloat()).coerceIn(0f, 1f)
                    LinearProgressIndicator(
                        progress = { expFraction },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(10.dp)
                            .clip(RoundedCornerShape(5.dp)),
                        color = SecondaryAmber,
                        trackColor = Color.White.copy(alpha = 0.2f)
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "EXP ${progress.exp} / ${progress.expToNextLevel}   •   💰 ${progress.gold}G",
                        color = Color(0xFFFDE68A),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
                Spacer(modifier = Modifier.width(10.dp))
                HeroAvatar(
                    hero = progress.selectedHero,
                    hat = progress.equippedHat,
                    capeColor = progress.equippedCapeColor,
                    size = 86.dp
                )
            }
        }

        // Character Selector (고양이 / 토끼)
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Text(
                    text = "🐾 나의 캐릭터 선택",
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                    color = TextDark
                )
                Spacer(modifier = Modifier.height(10.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    HeroCharacter.entries.forEach { hero ->
                        val selected = progress.selectedHero == hero
                        Row(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(16.dp))
                                .background(if (selected) Color(0xFFEEF2FF) else Color(0xFFF8FAFC))
                                .clickable { onSelectHero(hero) }
                                .padding(horizontal = 10.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            HeroAvatar(hero = hero, size = 48.dp)
                            Spacer(modifier = Modifier.width(8.dp))
                            Column {
                                Text(
                                    text = hero.displayName,
                                    fontWeight = FontWeight.ExtraBold,
                                    fontSize = 13.sp,
                                    color = if (selected) PrimaryIndigo else TextDark
                                )
                                Text(
                                    text = if (selected) "선택됨 ✓" else "선택하기",
                                    fontSize = 11.sp,
                                    color = if (selected) PrimaryIndigo else TextMuted
                                )
                            }
                        }
                    }
                }
            }
        }

        // Play time limit warning banner
        if (progress.isTimeLimitReached) {
            Card(
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFEE2E2)),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text(
                        text = "⏰ 오늘의 플레이 시간이 끝났어요!",
                        color = DangerRose,
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp
                    )
                    Text(
                        text = "눈을 쉬고 내일 다시 모험을 떠나요. (부모 탭에서 시간 설정 변경 가능)",
                        color = TextDark,
                        fontSize = 13.sp
                    )
                }
            }
        }

        // Grade Selector (1~6학년)
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "📚 학년 선택 (초등 1~6학년)",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = TextDark
                )
                Spacer(modifier = Modifier.height(10.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    (1..6).forEach { grade ->
                        val selected = progress.selectedGrade == grade
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .height(46.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .background(if (selected) PrimaryIndigo else Color(0xFFEEF2FF))
                                .clickable { onSelectGrade(grade) },
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "${grade}학년",
                                color = if (selected) Color.White else PrimaryIndigo,
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = gradeCurriculumSummary(progress.selectedGrade),
                    color = TextMuted,
                    fontSize = 12.sp
                )
            }
        }

        // Primary Adventure CTA
        Button(
            onClick = { onStartMode(GameMode.ADVENTURE) },
            enabled = !progress.isTimeLimitReached,
            shape = RoundedCornerShape(20.dp),
            colors = ButtonDefaults.buttonColors(containerColor = PrimaryIndigo),
            contentPadding = PaddingValues(vertical = 18.dp, horizontal = 20.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "⚔️ 스테이지 ${progress.currentStage} 모험 시작!",
                    fontSize = 19.sp,
                    fontWeight = FontWeight.ExtraBold
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = "등장 몬스터: ${nextMonster.name}" + if (nextMonster.isBoss) " (보스!)" else "",
                    fontSize = 13.sp,
                    color = Color(0xFFE0E7FF)
                )
            }
        }

        // Daily Challenge + Boss Rush
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFECFDF5)),
                modifier = Modifier
                    .weight(1f)
                    .clickable(enabled = !progress.isTimeLimitReached) {
                        onStartMode(GameMode.DAILY_CHALLENGE)
                    }
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("🎯", fontSize = 28.sp)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "일일 도전",
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp,
                        color = Color(0xFF065F46)
                    )
                    Text(
                        text = if (progress.dailyCompletedToday) "오늘 완료! (${progress.dailyStreak}일 연속)"
                        else "${progress.dailySolvedCount}/10 문제",
                        fontSize = 12.sp,
                        color = AccentEmerald,
                        textAlign = TextAlign.Center
                    )
                }
            }

            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFFFBEB)),
                modifier = Modifier
                    .weight(1f)
                    .clickable(enabled = !progress.isTimeLimitReached) {
                        onStartMode(GameMode.BOSS_RUSH)
                    }
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("👑", fontSize = 28.sp)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "보스전 도전",
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp,
                        color = Color(0xFF92400E)
                    )
                    Text(
                        text = "강력한 보스 + 큰 보상",
                        fontSize = 12.sp,
                        color = SecondaryAmber,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }

        // Bonus Mini-Game: Math Memory Card Match
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F3FF)),
            modifier = Modifier
                .fillMaxWidth()
                .clickable(enabled = !progress.isTimeLimitReached) {
                    onStartMemoryGame()
                }
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 18.dp, vertical = 14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("🃏", fontSize = 30.sp)
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = "미니게임: 수학 기억력 카드",
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 15.sp,
                            color = Color(0xFF4C1D95)
                        )
                        Text(
                            text = "수식과 정답 카드를 짝지어 골드 & EXP 획득!",
                            fontSize = 12.sp,
                            color = Color(0xFF6D28D9)
                        )
                    }
                }
                Text(
                    text = "PLAY ▶",
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 13.sp,
                    color = PrimaryIndigo
                )
            }
        }

        // Quick summary badges
        Card(
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(14.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                StatChip("최고 콤보", "${progress.bestCombo}회")
                StatChip("도감 수집", "${progress.defeatedMonsterCounts.size}/${GameData.allMonsters.size}")
                StatChip("정답률", "${progress.overallAccuracyPercent}%")
            }
        }
    }
}

@Composable
private fun StatChip(label: String, value: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, fontWeight = FontWeight.ExtraBold, fontSize = 16.sp, color = PrimaryIndigo)
        Text(label, fontSize = 12.sp, color = TextMuted)
    }
}

private fun gradeCurriculumSummary(grade: Int): String = when (grade) {
    1 -> "1학년: 한 자리 덧셈·뺄셈, 합이 20 이하인 연산"
    2 -> "2학년: 받아올림·받아내림 두 자리 연산, 구구단(2~9단)"
    3 -> "3학년: 세 자리 덧셈·뺄셈, 나눗셈 기초, 두 자리×한 자리"
    4 -> "4학년: 두 자리×두 자리, 큰 수 나눗셈, 괄호 혼합 계산"
    5 -> "5학년: 최대공약수·최소공배수, 혼합 계산, 소수 덧셈·뺄셈"
    else -> "6학년: 백분율(%), 비례식, □ 구하기 기초 방정식"
}
