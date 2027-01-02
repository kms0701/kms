package com.mathmonsterrpg.app.ui.screens

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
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
import androidx.compose.material3.LinearProgressIndicator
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mathmonsterrpg.app.model.BattleResult
import com.mathmonsterrpg.app.model.BattleState
import com.mathmonsterrpg.app.model.GameMode
import com.mathmonsterrpg.app.model.HeroCapeColor
import com.mathmonsterrpg.app.model.HeroCharacter
import com.mathmonsterrpg.app.model.HeroFaceAccessory
import com.mathmonsterrpg.app.model.HeroHat
import com.mathmonsterrpg.app.model.LearningSubject
import com.mathmonsterrpg.app.model.MiniGameType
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
import kotlinx.coroutines.delay
import kotlin.math.roundToInt

@Composable
fun BattleScreen(
    heroName: String,
    hero: HeroCharacter,
    hat: HeroHat,
    faceAccessory: HeroFaceAccessory,
    capeColor: HeroCapeColor,
    capeEnhanceLevel: Int = 0,
    weaponDyeColor: com.mathmonsterrpg.app.model.EquipmentDyeColor = com.mathmonsterrpg.app.model.EquipmentDyeColor.GRAY,
    shieldDyeColor: com.mathmonsterrpg.app.model.EquipmentDyeColor = com.mathmonsterrpg.app.model.EquipmentDyeColor.GRAY,
    necklaceDyeColor: com.mathmonsterrpg.app.model.EquipmentDyeColor = com.mathmonsterrpg.app.model.EquipmentDyeColor.GRAY,
    hatDyeColor: com.mathmonsterrpg.app.model.EquipmentDyeColor = com.mathmonsterrpg.app.model.EquipmentDyeColor.GRAY,
    equippedWeaponId: String,
    currentSubject: LearningSubject,
    potionCount: Int,
    battle: BattleState,
    onSubmitAnswer: (String) -> Unit,
    onConfirmNext: () -> Unit,
    onUsePotion: () -> Unit,
    onRevealHint: () -> Unit,
    onNextStage: () -> Unit,
    onRetry: () -> Unit,
    onSwitchSubject: (LearningSubject) -> Unit,
    onLaunchMiniGame: (MiniGameType) -> Unit,
    onHeroTap: (Int) -> Unit = {},
    onMonsterTap: (Int) -> Unit = {},
    onDefeatCrySound: () -> Unit = {},
    onExitToHome: () -> Unit,
    modifier: Modifier = Modifier
) {
    val problem = battle.currentProblem
    var showHintConfirmDialog by remember { mutableStateOf(false) }
    var heroActionTrigger by remember { mutableIntStateOf(0) }
    var heroReactionType by remember { mutableIntStateOf(0) }
    var monsterActionTrigger by remember { mutableIntStateOf(0) }
    var monsterActionType by remember { mutableIntStateOf(0) }
    var stageActionBubble by remember(battle.stageNumber, battle.monster.id) { mutableStateOf("") }

    // Horizontal shake animation triggered every time the player picks a wrong answer
    val shakeOffset = remember { Animatable(0f) }
    LaunchedEffect(battle.wrongShakeTrigger) {
        if (battle.wrongShakeTrigger > 0) {
            val keyframes = listOf(-24f, 24f, -18f, 18f, -10f, 10f, -4f, 0f)
            for (target in keyframes) {
                shakeOffset.animateTo(target, animationSpec = tween(durationMillis = 45))
            }
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFF3F6FF))
            .navigationBarsPadding()
    ) {
        // TOP ZONE: Hero vs Monster Stage
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(0.36f)
                .background(
                    Brush.verticalGradient(
                        if (battle.isPlayerHitAnim) listOf(Color(0xFF7F1D1D), NightSkyBottom)
                        else listOf(NightSkyTop, NightSkyBottom)
                    )
                )
                .statusBarsPadding()
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                // Header: Back + Stage/Mode + 5 Hearts (supports half hearts!)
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
                        fontSize = 15.sp
                    )
                    val fullHearts = battle.playerCurrentHalfHearts / 2
                    val hasHalfHeart = battle.playerCurrentHalfHearts % 2 == 1
                    val emptyHearts = (battle.playerMaxHearts - fullHearts - if (hasHalfHeart) 1 else 0).coerceAtLeast(0)
                    Column(horizontalAlignment = Alignment.End) {
                        Text(
                            text = "❤️".repeat(fullHearts) +
                                (if (hasHalfHeart) "💔" else "") +
                                "🤍".repeat(emptyHearts),
                            fontSize = 15.sp
                        )
                        Text(
                            text = "하트 ${battle.playerCurrentHeartsText}",
                            color = Color(0xFFFDE68A),
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                // Hero vs Monster Interactive Arena (tap either hero or monster for dynamic stage actions!)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        HeroAvatar(
                            hero = hero,
                            hat = hat,
                            faceAccessory = faceAccessory,
                            capeColor = capeColor,
                            capeEnhanceLevel = capeEnhanceLevel,
                            weaponDyeColor = weaponDyeColor,
                            shieldDyeColor = shieldDyeColor,
                            necklaceDyeColor = necklaceDyeColor,
                            hatDyeColor = hatDyeColor,
                            equippedWeaponId = equippedWeaponId,
                            surpriseTrigger = heroActionTrigger,
                            reactionType = heroReactionType,
                            size = 82.dp,
                            isAttacking = battle.isMonsterHitAnim,
                            isHit = battle.isPlayerHitAnim,
                            isCrying = battle.battleResult == BattleResult.DEFEAT,
                            isVictory = battle.battleResult == BattleResult.VICTORY || battle.battleResult == BattleResult.DAILY_COMPLETED,
                            modifier = Modifier.clickable {
                                if (battle.battleResult == BattleResult.ONGOING) {
                                    val next = com.mathmonsterrpg.app.ui.components.HeroReactions.nextRandom(heroReactionType)
                                    heroReactionType = next
                                    heroActionTrigger++
                                    onHeroTap(next)
                                    stageActionBubble = com.mathmonsterrpg.app.ui.components.HeroReactions.shortMessage(next)
                                }
                            }
                        )
                        Text(
                            text = heroName,
                            color = Color(0xFFE0E7FF),
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Text(
                        text = when {
                            battle.isMonsterHitAnim -> "💥"
                            battle.isPlayerHitAnim -> "💢"
                            else -> "VS"
                        },
                        color = Color(0xFFFDE68A),
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = if (battle.isMonsterHitAnim || battle.isPlayerHitAnim) 26.sp else 17.sp
                    )
                    Box(contentAlignment = Alignment.TopEnd) {
                        MonsterAvatar(
                            monster = battle.monster,
                            size = 114.dp,
                            isHit = battle.isMonsterHitAnim,
                            isAttacking = battle.isPlayerHitAnim,
                            actionTrigger = monsterActionTrigger,
                            actionType = monsterActionType,
                            modifier = Modifier.clickable {
                                if (battle.battleResult == BattleResult.ONGOING) {
                                    val next = com.mathmonsterrpg.app.ui.components.MonsterReactions.nextRandom(monsterActionType)
                                    monsterActionType = next
                                    monsterActionTrigger++
                                    onMonsterTap(next)
                                    stageActionBubble = com.mathmonsterrpg.app.ui.components.MonsterReactions.message(
                                        next,
                                        battle.monster.name
                                    )
                                }
                            }
                        )
                        if (battle.isMonsterHitAnim && battle.lastDamageDealt > 0) {
                            Box(
                                modifier = Modifier
                                    .align(Alignment.TopStart)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(if (battle.isCriticalHit) SecondaryAmber else DangerRose)
                                    .padding(horizontal = 8.dp, vertical = 3.dp)
                            ) {
                                Text(
                                    text = if (battle.isCriticalHit) "🔥 -${battle.lastDamageDealt}!" else "-${battle.lastDamageDealt}!",
                                    color = Color.White,
                                    fontWeight = FontWeight.ExtraBold,
                                    fontSize = 13.sp
                                )
                            }
                        } else if (battle.combo >= 2) {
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

                // Compact live stage action bubble when tapping hero or monster
                if (stageActionBubble.isNotEmpty()) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .background(Color.White.copy(alpha = 0.90f))
                            .clickable { stageActionBubble = "" }
                            .padding(horizontal = 10.dp, vertical = 3.dp)
                    ) {
                        Text(
                            text = stageActionBubble,
                            color = TextDark,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1
                        )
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
                            fontSize = 14.sp
                        )
                        Text(
                            text = "HP ${battle.monsterCurrentHp} / ${battle.monsterMaxHp}",
                            color = Color(0xFFFCA5A5),
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp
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
                            .height(10.dp)
                            .clip(RoundedCornerShape(5.dp)),
                        color = if (battle.monster.isBoss) SecondaryAmber else DangerRose,
                        trackColor = Color.White.copy(alpha = 0.25f)
                    )
                }
            }
        }

        // MIDDLE + BUTTONS ZONE (with shake animation on wrong answer and comfortable bottom breathing room)
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(0.64f)
                .padding(horizontal = 16.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.Top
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

            // Problem Card (shakes horizontally on wrong answer)
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = when {
                        battle.isAwaitingNextConfirm -> Color(0xFFECFDF5)
                        battle.isPlayerHitAnim -> Color(0xFFFEF2F2)
                        else -> Color.White
                    }
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .offset { IntOffset(shakeOffset.value.roundToInt(), 0) }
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
                        val displayQuestion = if (battle.isAwaitingNextConfirm && problem.question.endsWith("= ?")) {
                            problem.question.replace("= ?", "= ${problem.correctAnswer} ✅")
                        } else {
                            problem.question
                        }
                        if (problem.topic == com.mathmonsterrpg.app.model.MathTopic.CAPITAL_QUIZ && displayQuestion.contains("\n")) {
                            val parts = displayQuestion.split("\n", limit = 2)
                            Text(
                                text = parts[0],
                                fontSize = 54.sp,
                                textAlign = TextAlign.Center
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = if (battle.isAwaitingNextConfirm) "${parts[1]} → ${problem.correctAnswer} ✅" else parts[1],
                                color = if (battle.isAwaitingNextConfirm) Color(0xFF065F46) else TextDark,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.ExtraBold,
                                textAlign = TextAlign.Center
                            )
                        } else {
                            Text(
                                text = displayQuestion,
                                color = if (battle.isAwaitingNextConfirm) Color(0xFF065F46) else TextDark,
                                fontSize = if (displayQuestion.length > 16) 21.sp else 28.sp,
                                fontWeight = FontWeight.ExtraBold,
                                textAlign = TextAlign.Center
                            )
                        }
                        if (battle.showHint) {
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "💡 단계 힌트: ${problem.hint}",
                                color = Color(0xFFB45309),
                                fontSize = 12.sp,
                                textAlign = TextAlign.Center,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(Color(0xFFFEF3C7))
                                    .padding(8.dp)
                            )
                        } else if (battle.isAwaitingNextConfirm) {
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "📘 학습 해설 · 정답은 '${problem.correctAnswer}'! (${problem.hint})",
                                color = Color(0xFF065F46),
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold,
                                textAlign = TextAlign.Center,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(Color(0xFFD1FAE5))
                                    .padding(8.dp)
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Quick RPG Action Row: Hint (costs 0.5 heart) & Heart Potion
            if (battle.battleResult == BattleResult.ONGOING && !battle.isAwaitingNextConfirm) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    if (!battle.showHint) {
                        Button(
                            onClick = { showHintConfirmDialog = true },
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color(0xFFFEF3C7),
                                contentColor = Color(0xFFB45309)
                            ),
                            contentPadding = PaddingValues(vertical = 8.dp, horizontal = 12.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("💡 힌트 보기 (-0.5❤️)", fontSize = 13.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                    if (potionCount > 0 && battle.playerCurrentHalfHearts < battle.playerMaxHalfHearts) {
                        Button(
                            onClick = onUsePotion,
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color(0xFFDCFCE7),
                                contentColor = Color(0xFF15803D)
                            ),
                            contentPadding = PaddingValues(vertical = 8.dp, horizontal = 12.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("🧪 포션 회복 (x$potionCount)", fontSize = 13.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
                Spacer(modifier = Modifier.height(10.dp))
            }

            // 2x2 Answer Buttons (fixed comfortable height so bottom of screen stays open)
            val choices = problem?.choices.orEmpty()
            val row1 = choices.take(2)
            val row2 = choices.drop(2).take(2)

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .offset { IntOffset(shakeOffset.value.roundToInt(), 0) },
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    row1.forEach { choice ->
                        AnswerButton(
                            text = choice,
                            isCorrectHighlighted = battle.isAwaitingNextConfirm && choice == problem?.correctAnswer,
                            isWrongHighlighted = !battle.isAwaitingNextConfirm && battle.showHint && choice == battle.selectedChoice,
                            enabled = battle.battleResult == BattleResult.ONGOING && !battle.isAwaitingNextConfirm,
                            onClick = { onSubmitAnswer(choice) },
                            modifier = Modifier
                                .weight(1f)
                                .height(64.dp)
                        )
                    }
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    row2.forEach { choice ->
                        AnswerButton(
                            text = choice,
                            isCorrectHighlighted = battle.isAwaitingNextConfirm && choice == problem?.correctAnswer,
                            isWrongHighlighted = !battle.isAwaitingNextConfirm && battle.showHint && choice == battle.selectedChoice,
                            enabled = battle.battleResult == BattleResult.ONGOING && !battle.isAwaitingNextConfirm,
                            onClick = { onSubmitAnswer(choice) },
                            modifier = Modifier
                                .weight(1f)
                                .height(64.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Confirm & Advance Button after answering correctly
            if (battle.isAwaitingNextConfirm) {
                Button(
                    onClick = onConfirmNext,
                    shape = RoundedCornerShape(18.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = AccentEmerald,
                        contentColor = Color.White
                    ),
                    contentPadding = PaddingValues(vertical = 15.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "✅ 정답 확인! 다음 문제로 ▶",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                }
            }

            // Generous bottom breathing space so the bottom of the screen stays clear
            Spacer(modifier = Modifier.weight(1f))
            Spacer(modifier = Modifier.height(28.dp))
        }
    }

    // Hint Confirmation Dialog: warns that half a heart will disappear!
    if (showHintConfirmDialog && battle.battleResult == BattleResult.ONGOING) {
        AlertDialog(
            onDismissRequest = { showHintConfirmDialog = false },
            title = { Text("💡 힌트를 볼까요?", fontWeight = FontWeight.ExtraBold) },
            text = {
                Text(
                    text = "힌트는 하트가 절반이 사라져요!\n그래도 힌트를 확인할까요? (현재 하트: ${battle.playerCurrentHeartsText})",
                    fontSize = 14.sp
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        showHintConfirmDialog = false
                        onRevealHint()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = SecondaryAmber)
                ) {
                    Text("힌트 보기 (-0.5❤️)", fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showHintConfirmDialog = false }) {
                    Text("취소", fontWeight = FontWeight.Bold)
                }
            }
        )
    }

    // Victory / Defeat / Daily Completed Dialog
    if (battle.battleResult == BattleResult.DEFEAT) {
        var countdownSeconds by remember(battle.battleResult) { mutableIntStateOf(10) }
        val otherSubjects = remember(currentSubject) {
            LearningSubject.entries.filter { it != currentSubject }
        }

        LaunchedEffect(battle.battleResult) {
            onDefeatCrySound()
            for (sec in 10 downTo 1) {
                countdownSeconds = sec
                delay(1000L)
            }
            countdownSeconds = 0
            onRetry()
        }

        AlertDialog(
            onDismissRequest = {},
            title = { Text("😭 하트 5개를 모두 잃었어요!", fontWeight = FontWeight.ExtraBold) },
            text = {
                Column(
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    HeroAvatar(
                        hero = hero,
                        hat = hat,
                        faceAccessory = faceAccessory,
                        capeColor = capeColor,
                        capeEnhanceLevel = capeEnhanceLevel,
                        weaponDyeColor = weaponDyeColor,
                        shieldDyeColor = shieldDyeColor,
                        necklaceDyeColor = necklaceDyeColor,
                        hatDyeColor = hatDyeColor,
                        equippedWeaponId = equippedWeaponId,
                        size = 86.dp,
                        isCrying = true
                    )
                    Text(
                        text = "💧 훌쩍훌쩍... ${heroName}(이)가 속상해서 눈물을 흘리고 있어요!",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color(0xFF0284C7)
                    )
                    Text(
                        text = "⏱️ ${countdownSeconds}초 후에 자동으로 다시 진행돼요!\n지금 바로 추천 미니게임으로 하트를 충전하거나 다른 과목으로 이동할 수 있어요.",
                        fontSize = 13.sp,
                        color = TextDark
                    )
                    LinearProgressIndicator(
                        progress = { countdownSeconds / 10f },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(RoundedCornerShape(4.dp)),
                        color = DangerRose,
                        trackColor = Color(0xFFE2E8F0)
                    )
                    Text(
                        text = "🎮 추천 미니게임 바로 들어가기 (클리어 시 포션 +1!)",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color(0xFF7C3AED)
                    )
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        items(MiniGameType.entries, key = { it.id }) { game ->
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(Color(0xFFF3E8FF))
                                    .clickable { onLaunchMiniGame(game) }
                                    .padding(horizontal = 10.dp, vertical = 8.dp)
                            ) {
                                Text(
                                    text = "${game.emoji} ${game.displayName}",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = Color(0xFF6B21A8)
                                )
                            }
                        }
                    }
                    Text(
                        text = "📚 다른 커리큘럼으로 바로 넘어가기",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = PrimaryIndigo
                    )
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        items(otherSubjects, key = { it.id }) { subject ->
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(Color(0xFFEEF2FF))
                                    .clickable { onSwitchSubject(subject) }
                                    .padding(horizontal = 10.dp, vertical = 7.dp)
                            ) {
                                Text(
                                    text = "${subject.emoji} ${subject.displayName}",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = PrimaryIndigo
                                )
                            }
                        }
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = onRetry,
                    enabled = countdownSeconds == 0
                ) {
                    Text(
                        text = if (countdownSeconds > 0) "⏱️ ${countdownSeconds}초 후 진행" else "⚔️ 다시 도전",
                        fontWeight = FontWeight.Bold
                    )
                }
            },
            dismissButton = {
                TextButton(onClick = onExitToHome) {
                    Text("홈으로", fontWeight = FontWeight.Bold)
                }
            }
        )
    } else if (battle.battleResult != BattleResult.ONGOING) {
        val title = when (battle.battleResult) {
            BattleResult.VICTORY -> if (battle.leveledUp) "🎉 승리 & 레벨 업!" else "🏆 몬스터 처치!"
            BattleResult.DAILY_COMPLETED -> "🎯 일일 도전 완료!"
            else -> ""
        }
        val solvedLine = problem?.let { "마지막 문제 정답: ${it.correctAnswer}\n" }.orEmpty()
        val body = when (battle.battleResult) {
            BattleResult.VICTORY -> "${solvedLine}${battle.monster.name}을(를) 물리쳤어요!\n경험치 +${battle.earnedExp} EXP\n골드 +${battle.earnedGold} G"
            BattleResult.DAILY_COMPLETED -> "${solvedLine}오늘의 10문제를 모두 풀었어요!\n보너스 경험치 +${battle.earnedExp} EXP\n보너스 골드 +${battle.earnedGold} G"
            else -> ""
        }

        AlertDialog(
            onDismissRequest = {},
            title = { Text(title, fontWeight = FontWeight.ExtraBold) },
            text = {
                Column(
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    HeroAvatar(
                        hero = hero,
                        hat = hat,
                        faceAccessory = faceAccessory,
                        capeColor = capeColor,
                        capeEnhanceLevel = capeEnhanceLevel,
                        weaponDyeColor = weaponDyeColor,
                        shieldDyeColor = shieldDyeColor,
                        necklaceDyeColor = necklaceDyeColor,
                        hatDyeColor = hatDyeColor,
                        equippedWeaponId = equippedWeaponId,
                        size = 96.dp,
                        isVictory = true
                    )
                    Text(
                        text = "🎉 만세!! ${heroName}(이)가 멋진 승리 포즈를 취하고 있어요!",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = PrimaryIndigo,
                        textAlign = TextAlign.Center
                    )
                    Text(body, fontSize = 14.sp, textAlign = TextAlign.Center)
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        when (battle.battleResult) {
                            BattleResult.VICTORY -> onNextStage()
                            BattleResult.DAILY_COMPLETED -> onExitToHome()
                            else -> Unit
                        }
                    }
                ) {
                    Text(
                        when (battle.battleResult) {
                            BattleResult.VICTORY -> "다음 몬스터!"
                            BattleResult.DAILY_COMPLETED -> "홈으로"
                            else -> ""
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
    isCorrectHighlighted: Boolean,
    isWrongHighlighted: Boolean,
    enabled: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val containerColor = when {
        isCorrectHighlighted -> AccentEmerald
        isWrongHighlighted -> DangerRose
        else -> PrimaryIndigo
    }
    val disabledContainerColor = when {
        isCorrectHighlighted -> AccentEmerald
        else -> Color(0xFFCBD5E1)
    }

    Button(
        onClick = onClick,
        enabled = enabled,
        shape = RoundedCornerShape(18.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = containerColor,
            contentColor = Color.White,
            disabledContainerColor = disabledContainerColor,
            disabledContentColor = Color.White
        ),
        contentPadding = PaddingValues(6.dp),
        modifier = modifier
    ) {
        Text(
            text = if (isCorrectHighlighted) "✓ $text" else text,
            fontSize = when {
                text.length > 14 -> 13.sp
                text.length > 9 -> 15.sp
                text.length > 5 -> 18.sp
                else -> 23.sp
            },
            fontWeight = FontWeight.ExtraBold,
            textAlign = TextAlign.Center,
            maxLines = 2
        )
    }
}
