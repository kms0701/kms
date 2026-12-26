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
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import com.mathmonsterrpg.app.model.BattleResult
import com.mathmonsterrpg.app.model.BattleState
import com.mathmonsterrpg.app.model.GameMode
import com.mathmonsterrpg.app.model.HeroCapeColor
import com.mathmonsterrpg.app.model.HeroCharacter
import com.mathmonsterrpg.app.model.HeroHat
import com.mathmonsterrpg.app.ui.components.HeroAvatar
import com.mathmonsterrpg.app.ui.components.MonsterAvatar
import com.mathmonsterrpg.app.ui.theme.AccentEmerald
import com.mathmonsterrpg.app.ui.theme.DangerRose
import com.mathmonsterrpg.app.ui.theme.NightSkyBottom
import com.mathmonsterrpg.app.ui.theme.NightSkyTop
import com.mathmonsterrpg.app.ui.theme.PrimaryIndigo
import com.mathmonsterrpg.app.ui.theme.SecondaryAmber
import com.mathmonsterrpg.app.ui.theme.TextDark
import com.mathmonsterrpg.app.ui.theme.TextMuted

@Composable
fun BattleScreen(
    hero: HeroCharacter,
    hat: HeroHat,
    capeColor: HeroCapeColor,
    battle: BattleState,
    onSubmitAnswer: (String) -> Unit,
    onNextStage: () -> Unit,
    onRetry: () -> Unit,
    onExitToHome: () -> Unit,
    modifier: Modifier = Modifier
) {
    val problem = battle.currentProblem

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFF3F6FF))
    ) {
        // TOP ZONE (approx 42%): Hero vs Monster Stage
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(0.42f)
                .background(
                    Brush.verticalGradient(
                        if (battle.isPlayerHitAnim) listOf(Color(0xFF7F1D1D), NightSkyBottom)
                        else listOf(NightSkyTop, NightSkyBottom)
                    )
                )
                .padding(horizontal = 16.dp, vertical = 10.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                // Header: Back + Stage/Mode + Hearts
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    IconButton(onClick = onExitToHome) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "홈으로",
                            tint = Color.White
                        )
                    }
                    Text(
                        text = when (battle.mode) {
                            GameMode.ADVENTURE -> "스테이지 ${battle.stageNumber}"
                            GameMode.DAILY_CHALLENGE -> "일일 도전 ${battle.dailyProgressCount}/${battle.dailyTargetCount}"
                            GameMode.BOSS_RUSH -> "👑 보스전"
                        },
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp
                    )
                    Text(
                        text = "❤️".repeat(battle.playerCurrentHearts) +
                            "🤍".repeat((battle.playerMaxHearts - battle.playerCurrentHearts).coerceAtLeast(0)),
                        fontSize = 18.sp
                    )
                }

                // Hero (Cat or Rabbit) vs Monster Arena
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    HeroAvatar(
                        hero = hero,
                        hat = hat,
                        capeColor = capeColor,
                        size = 92.dp,
                        isAttacking = battle.isMonsterHitAnim,
                        isHit = battle.isPlayerHitAnim
                    )
                    Text(
                        text = if (battle.isMonsterHitAnim) "💥" else "VS",
                        color = Color(0xFFFDE68A),
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = if (battle.isMonsterHitAnim) 28.sp else 18.sp
                    )
                    Box(contentAlignment = Alignment.TopEnd) {
                        MonsterAvatar(
                            monster = battle.monster,
                            size = 126.dp,
                            isHit = battle.isMonsterHitAnim
                        )
                        if (battle.combo >= 2) {
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(if (battle.combo >= 3) SecondaryAmber else PrimaryIndigo)
                                    .padding(horizontal = 10.dp, vertical = 4.dp)
                            ) {
                                Text(
                                    text = "${battle.combo} 콤보!",
                                    color = Color.White,
                                    fontWeight = FontWeight.ExtraBold,
                                    fontSize = 12.sp
                                )
                            }
                        }
                    }
                }

                // Monster Name & HP Bar
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = if (battle.monster.isBoss) "👑 ${battle.monster.name}" else battle.monster.name,
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp
                        )
                        Text(
                            text = "HP ${battle.monsterCurrentHp} / ${battle.monsterMaxHp}",
                            color = Color(0xFFFCA5A5),
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp
                        )
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    val hpFraction = if (battle.monsterMaxHp > 0) {
                        (battle.monsterCurrentHp.toFloat() / battle.monsterMaxHp.toFloat()).coerceIn(0f, 1f)
                    } else 0f
                    LinearProgressIndicator(
                        progress = { hpFraction },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(12.dp)
                            .clip(RoundedCornerShape(6.dp)),
                        color = if (battle.monster.isBoss) SecondaryAmber else DangerRose,
                        trackColor = Color.White.copy(alpha = 0.25f)
                    )
                }
            }
        }

        // MIDDLE ZONE (approx 24%): Problem Card & Hint
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(0.24f)
                .padding(horizontal = 16.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.Center
        ) {
            if (battle.lastFeedback.isNotEmpty()) {
                Text(
                    text = battle.lastFeedback,
                    color = if (battle.showHint) DangerRose else AccentEmerald,
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 6.dp)
                )
            }

            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 14.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    if (problem != null) {
                        Text(
                            text = "${problem.grade}학년 • ${problem.topic.displayName}",
                            color = TextMuted,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = problem.question,
                            color = TextDark,
                            fontSize = if (problem.question.length > 16) 22.sp else 30.sp,
                            fontWeight = FontWeight.ExtraBold,
                            textAlign = TextAlign.Center
                        )
                        if (battle.showHint) {
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = "💡 힌트: ${problem.hint}",
                                color = Color(0xFFB45309),
                                fontSize = 12.sp,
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
            }
        }

        // BOTTOM ZONE (approx 34%): 2x2 Large Answer Buttons
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(0.34f)
                .padding(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            val choices = problem?.choices.orEmpty()
            val row1 = choices.take(2)
            val row2 = choices.drop(2).take(2)

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                row1.forEach { choice ->
                    AnswerButton(
                        text = choice,
                        enabled = battle.battleResult == BattleResult.ONGOING,
                        onClick = { onSubmitAnswer(choice) },
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxSize()
                    )
                }
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                row2.forEach { choice ->
                    AnswerButton(
                        text = choice,
                        enabled = battle.battleResult == BattleResult.ONGOING,
                        onClick = { onSubmitAnswer(choice) },
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxSize()
                    )
                }
            }
        }
    }

    // Victory / Defeat / Daily Completed Dialog
    if (battle.battleResult != BattleResult.ONGOING) {
        val title = when (battle.battleResult) {
            BattleResult.VICTORY -> if (battle.leveledUp) "🎉 승리 & 레벨 업!" else "🏆 몬스터 처치!"
            BattleResult.DAILY_COMPLETED -> "🎯 일일 도전 완료!"
            BattleResult.DEFEAT -> "💪 다시 도전해 볼까요?"
            BattleResult.ONGOING -> ""
        }
        val body = when (battle.battleResult) {
            BattleResult.VICTORY -> "${battle.monster.name}을(를) 물리쳤어요!\n경험치 +${battle.earnedExp} EXP\n골드 +${battle.earnedGold} G"
            BattleResult.DAILY_COMPLETED -> "오늘의 10문제를 모두 풀었어요!\n보너스 경험치 +${battle.earnedExp} EXP\n보너스 골드 +${battle.earnedGold} G"
            BattleResult.DEFEAT -> "하트가 모두 소진되었어요.\n그래도 여기까지 아주 잘 풀었어요!"
            BattleResult.ONGOING -> ""
        }

        AlertDialog(
            onDismissRequest = {},
            title = { Text(title, fontWeight = FontWeight.ExtraBold) },
            text = { Text(body, fontSize = 15.sp) },
            confirmButton = {
                Button(
                    onClick = {
                        when (battle.battleResult) {
                            BattleResult.VICTORY -> onNextStage()
                            BattleResult.DEFEAT -> onRetry()
                            BattleResult.DAILY_COMPLETED -> onExitToHome()
                            BattleResult.ONGOING -> Unit
                        }
                    }
                ) {
                    Text(
                        when (battle.battleResult) {
                            BattleResult.VICTORY -> "다음 몬스터!"
                            BattleResult.DEFEAT -> "다시 도전"
                            BattleResult.DAILY_COMPLETED -> "홈으로"
                            BattleResult.ONGOING -> ""
                        }
                    )
                }
            },
            dismissButton = {
                if (battle.battleResult != BattleResult.DAILY_COMPLETED) {
                    TextButton(onClick = onExitToHome) {
                        Text("홈으로")
                    }
                }
            }
        )
    }
}

@Composable
private fun AnswerButton(
    text: String,
    enabled: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onClick,
        enabled = enabled,
        shape = RoundedCornerShape(20.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = PrimaryIndigo,
            contentColor = Color.White
        ),
        contentPadding = PaddingValues(8.dp),
        modifier = modifier
    ) {
        Text(
            text = text,
            fontSize = 26.sp,
            fontWeight = FontWeight.ExtraBold,
            textAlign = TextAlign.Center
        )
    }
}
