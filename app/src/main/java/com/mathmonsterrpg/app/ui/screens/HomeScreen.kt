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
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mathmonsterrpg.app.model.GameData
import com.mathmonsterrpg.app.model.GameMode
import com.mathmonsterrpg.app.model.HeroCharacter
import com.mathmonsterrpg.app.model.HeroSpecies
import com.mathmonsterrpg.app.model.LearningSubject
import com.mathmonsterrpg.app.model.MiniGameType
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
    onUpdateProfile: (String, String, String) -> Unit,
    onSelectHero: (HeroCharacter) -> Unit,
    onSelectSubject: (LearningSubject) -> Unit,
    onSelectGrade: (Int) -> Unit,
    onStartMode: (GameMode) -> Unit,
    onStartMemoryGame: () -> Unit,
    onLaunchMiniGame: (MiniGameType) -> Unit,
    onOpenRanking: () -> Unit,
    onToggleSound: () -> Unit,
    onOpenSettings: () -> Unit,
    onOpenWrongNotes: () -> Unit,
    onStartRecommendedSubject: (LearningSubject) -> Unit,
    onHeroTap: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val scrollState = rememberScrollState()
    val nextMonster = GameData.monsterForStage(progress.currentStage, progress.selectedSubject)
    var selectedSpecies by remember(progress.selectedHero) { mutableStateOf(progress.selectedHero.species) }
    var showNameDialog by remember { mutableStateOf(false) }
    var nameInput by remember { mutableStateOf(progress.heroName) }
    var schoolInput by remember { mutableStateOf(progress.schoolName) }
    var bioInput by remember { mutableStateOf(progress.heroBio) }
    var heroSurpriseTrigger by remember { androidx.compose.runtime.mutableIntStateOf(0) }
    var heroReactionType by remember { androidx.compose.runtime.mutableIntStateOf(0) }
    var heroSpeechBubble by remember(progress.selectedHero) { mutableStateOf("") }

    val myRank = remember(progress) {
        val scores = (GameData.npcRankings.map { it.score } + progress.savedRankings.map { it.score } + progress.rankingScore)
            .sortedDescending()
        scores.indexOf(progress.rankingScore) + 1
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Hero banner card (tap HeroAvatar for startled gesture + intro speech bubble!)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(24.dp))
                .background(
                    Brush.verticalGradient(listOf(NightSkyTop, NightSkyBottom))
                )
                .padding(18.dp)
        ) {
            Column(modifier = Modifier.fillMaxWidth()) {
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
                                text = "에듀몬스터",
                                color = Color.White,
                                fontSize = 20.sp,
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
                            Box(
                                modifier = Modifier
                                    .clip(CircleShape)
                                    .background(Color.White.copy(alpha = 0.16f))
                                    .clickable { onOpenSettings() }
                                    .padding(horizontal = 8.dp, vertical = 3.dp)
                            ) {
                                Text(
                                    text = "⚙️",
                                    fontSize = 14.sp
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .clip(RoundedCornerShape(10.dp))
                                .background(Color.White.copy(alpha = 0.14f))
                                .clickable {
                                    nameInput = progress.heroName
                                    schoolInput = progress.schoolName
                                    bioInput = progress.heroBio
                                    showNameDialog = true
                                }
                                .padding(horizontal = 10.dp, vertical = 4.dp)
                        ) {
                            Text(
                                text = "Lv.${progress.level} ${progress.displayHeroName} ✏️",
                                color = Color.White,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        if (progress.schoolName.isNotBlank()) {
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "🏫 ${progress.schoolName}",
                                color = Color(0xFFBAE6FD),
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        if (progress.heroBio.isNotBlank()) {
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = "💬 ${progress.heroBio}",
                                color = Color(0xFFE0E7FF),
                                fontSize = 11.sp
                            )
                        }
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
                            text = "공격력 ${progress.totalAttack}  •  EXP ${progress.exp}/${progress.expToNextLevel}  •  💰 ${progress.gold}G",
                            color = Color(0xFFFDE68A),
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                    Spacer(modifier = Modifier.width(10.dp))
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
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
                            surpriseTrigger = heroSurpriseTrigger,
                            reactionType = heroReactionType,
                            size = 86.dp,
                            modifier = Modifier.clickable {
                                val nextReaction = com.mathmonsterrpg.app.ui.components.HeroReactions.nextRandom(heroReactionType)
                                heroReactionType = nextReaction
                                heroSurpriseTrigger++
                                onHeroTap(nextReaction)
                                heroSpeechBubble = com.mathmonsterrpg.app.ui.components.HeroReactions.message(
                                    nextReaction,
                                    progress.selectedHero
                                )
                            }
                        )
                        Text(
                            text = "눌러봐요! (24종)",
                            color = Color(0xFFC7D2FE),
                            fontSize = 10.sp
                        )
                    }
                }
                if (heroSpeechBubble.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(10.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(14.dp))
                            .background(Color.White.copy(alpha = 0.94f))
                            .clickable { heroSpeechBubble = "" }
                            .padding(horizontal = 12.dp, vertical = 9.dp)
                    ) {
                        Text(
                            text = "💬 $heroSpeechBubble",
                            color = TextDark,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }

        // Character Selector: Species (고양이 6 / 강아지 12 / 토끼 4 / 동물 친구 14 / 상상속 동물 6 = 42종)
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "🐾 동물·음식 믹스 & 상상속 친구 (${HeroCharacter.entries.size}종)",
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp,
                        color = TextDark
                    )
                    Text(
                        text = "프로필 수정 ✏️",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = PrimaryIndigo,
                        modifier = Modifier.clickable {
                            nameInput = progress.heroName
                            schoolInput = progress.schoolName
                            bioInput = progress.heroBio
                            showNameDialog = true
                        }
                    )
                }
                Spacer(modifier = Modifier.height(10.dp))
                // Species Tabs (6종족 가로 스크롤)
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(HeroSpecies.entries, key = { it.name }) { species ->
                        val active = selectedSpecies == species
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(12.dp))
                                .background(
                                    when {
                                        active && species == HeroSpecies.MYTHICAL -> Color(0xFF9333EA)
                                        active && species == HeroSpecies.FOOD_MIX -> Color(0xFFEA580C)
                                        active -> PrimaryIndigo
                                        species == HeroSpecies.MYTHICAL -> Color(0xFFF3E8FF)
                                        species == HeroSpecies.FOOD_MIX -> Color(0xFFFFEDD5)
                                        else -> Color(0xFFEEF2FF)
                                    }
                                )
                                .clickable { selectedSpecies = species }
                                .padding(horizontal = 12.dp, vertical = 8.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "${species.emoji} ${species.displayName}",
                                color = when {
                                    active -> Color.White
                                    species == HeroSpecies.MYTHICAL -> Color(0xFF7E22CE)
                                    species == HeroSpecies.FOOD_MIX -> Color(0xFFC2410C)
                                    else -> PrimaryIndigo
                                },
                                fontWeight = FontWeight.Bold,
                                fontSize = 12.sp
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(10.dp))
                // Breed list for selected species
                val breeds = HeroCharacter.bySpecies(selectedSpecies)
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(breeds, key = { it.id }) { breed ->
                        val selected = progress.selectedHero == breed
                        val unlocked = progress.isHeroUnlocked(breed)
                        Column(
                            modifier = Modifier
                                .width(108.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .background(
                                    when {
                                        !unlocked -> Color(0xFFF3E8FF)
                                        selected -> Color(0xFFEEF2FF)
                                        else -> Color(0xFFF8FAFC)
                                    }
                                )
                                .border(
                                    width = if (selected) 2.dp else 1.dp,
                                    color = if (selected) PrimaryIndigo else Color(0xFFE2E8F0),
                                    shape = RoundedCornerShape(16.dp)
                                )
                                .clickable {
                                    if (unlocked) {
                                        onSelectHero(breed)
                                    } else {
                                        heroSpeechBubble = "🧬 '${breed.displayName}'은(는) [꾸미기 → 🧬 창고·합성]에서 캐릭터를 합쳐서 얻을 수 있어요!"
                                    }
                                }
                                .padding(vertical = 8.dp, horizontal = 6.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            HeroAvatar(
                                hero = breed,
                                hat = progress.equippedHat,
                                faceAccessory = progress.equippedFaceAccessory,
                                capeColor = progress.equippedCapeColor,
                                size = 56.dp,
                                animate = false
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = if (unlocked) breed.displayName else "🔒 ${breed.displayName}",
                                fontWeight = FontWeight.Bold,
                                fontSize = 11.sp,
                                color = if (selected) PrimaryIndigo else TextDark,
                                textAlign = TextAlign.Center
                            )
                            if (breed.isMythical) {
                                Text(
                                    text = if (unlocked) "공격 +${breed.mythicalBonusAttack}" else "합성 해금",
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF9333EA)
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

        // Double-tap state: 두 번 클릭하면 바로 학습 시작!
        var lastSubjectTapId by remember { mutableStateOf<String?>(null) }
        var lastSubjectTapMs by remember { androidx.compose.runtime.mutableLongStateOf(0L) }
        var lastGradeTap by remember { mutableStateOf<Int?>(null) }
        var lastGradeTapMs by remember { androidx.compose.runtime.mutableLongStateOf(0L) }

        // v1.1.0 스마트 학습 도우미: 적응형 난이도 + 취약 과목 추천 + 오답 노트
        val effectiveGrade = com.mathmonsterrpg.app.viewmodel.GameViewModel.computeAdaptiveGrade(
            baseGrade = progress.selectedGrade,
            recentResults = progress.recentAnswerResults,
            enabled = progress.adaptiveDifficultyEnabled
        )
        val adaptiveBadge = com.mathmonsterrpg.app.viewmodel.GameViewModel.adaptiveLevelLabel(
            baseGrade = progress.selectedGrade,
            effectiveGrade = effectiveGrade
        )
        val weakSubject = progress.recommendedWeakSubject
        Card(
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFEEF2FF)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "🧠 스마트 맞춤 학습 · $adaptiveBadge",
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 12.sp,
                        color = PrimaryIndigo
                    )
                    if (progress.recentAnswerResults.isNotEmpty()) {
                        Text(
                            text = "최근 ${progress.recentAccuracyPercent}%",
                            fontWeight = FontWeight.Bold,
                            fontSize = 11.sp,
                            color = AccentEmerald
                        )
                    }
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    if (weakSubject != null) {
                        val st = progress.subjectStats[weakSubject.id]
                        val subLabel = if (st != null && st.attempted > 0) {
                            "${weakSubject.emoji} ${weakSubject.displayName} (${st.accuracyPercent}%)"
                        } else {
                            "${weakSubject.emoji} ${weakSubject.displayName} 추천"
                        }
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(12.dp))
                                .background(PrimaryIndigo)
                                .clickable { onStartRecommendedSubject(weakSubject) }
                                .padding(horizontal = 10.dp, vertical = 9.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "🎯 $subLabel 도전!",
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                fontSize = 11.sp
                            )
                        }
                    }
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(12.dp))
                            .background(if (progress.wrongNotes.isNotEmpty()) Color(0xFFF59E0B) else Color.White)
                            .clickable { onOpenWrongNotes() }
                            .padding(horizontal = 10.dp, vertical = 9.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "📒 오답 노트 (${progress.wrongNotes.size})",
                            color = if (progress.wrongNotes.isNotEmpty()) Color.White else TextDark,
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 11.sp
                        )
                    }
                }
            }
        }

        // Subject Selector (12개 영역)
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "🎯 과목 몬스터 선택 (${LearningSubject.entries.size}개 영역)",
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp,
                        color = TextDark
                    )
                    Text(
                        text = "⚡ 두 번 클릭 → 바로 시작!",
                        fontWeight = FontWeight.Bold,
                        fontSize = 11.sp,
                        color = PrimaryIndigo
                    )
                }
                Spacer(modifier = Modifier.height(10.dp))
                val subjectRows = remember { LearningSubject.entries.chunked(3) }
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    subjectRows.forEach { rowItems ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            rowItems.forEach { subject ->
                                val selected = progress.selectedSubject == subject
                                Column(
                                    modifier = Modifier
                                        .weight(1f)
                                        .clip(RoundedCornerShape(14.dp))
                                        .background(if (selected) PrimaryIndigo else Color(0xFFEEF2FF))
                                        .clickable {
                                            val now = System.currentTimeMillis()
                                            val isDoubleTap = lastSubjectTapId == subject.id && (now - lastSubjectTapMs) <= 650L
                                            lastSubjectTapId = subject.id
                                            lastSubjectTapMs = now
                                            onSelectSubject(subject)
                                            if (isDoubleTap && !progress.isTimeLimitReached) {
                                                lastSubjectTapId = null
                                                onStartMode(GameMode.ADVENTURE)
                                            }
                                        }
                                        .padding(vertical = 10.dp, horizontal = 4.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Text(subject.emoji, fontSize = 20.sp)
                                    Spacer(modifier = Modifier.height(2.dp))
                                    Text(
                                        text = subject.displayName,
                                        color = if (selected) Color.White else PrimaryIndigo,
                                        fontWeight = FontWeight.ExtraBold,
                                        fontSize = 13.sp
                                    )
                                }
                            }
                        }
                    }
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
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "📚 학년 선택 (초등 1~6학년)",
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = TextDark
                    )
                    Text(
                        text = "두 번 클릭해도 시작!",
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 11.sp,
                        color = TextMuted
                    )
                }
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
                                .clickable {
                                    val now = System.currentTimeMillis()
                                    val isDoubleTap = lastGradeTap == grade && (now - lastGradeTapMs) <= 650L
                                    lastGradeTap = grade
                                    lastGradeTapMs = now
                                    onSelectGrade(grade)
                                    if (isDoubleTap && !progress.isTimeLimitReached) {
                                        lastGradeTap = null
                                        onStartMode(GameMode.ADVENTURE)
                                    }
                                },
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
                    text = gradeCurriculumSummary(progress.selectedSubject, progress.selectedGrade),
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

        // Bonus Mini-Games Playground (5 offline mini-games)
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F3FF)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "🎮 미니게임 놀이터 (${MiniGameType.entries.size}종)",
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 15.sp,
                        color = Color(0xFF4C1D95)
                    )
                    Text(
                        text = "골드 · EXP · 🧪포션 획득!",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF6D28D9)
                    )
                }
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(MiniGameType.entries, key = { it.id }) { game ->
                        Column(
                            modifier = Modifier
                                .width(114.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .background(Color.White)
                                .border(1.dp, Color(0xFFDDD6FE), RoundedCornerShape(14.dp))
                                .clickable(enabled = !progress.isTimeLimitReached) {
                                    if (game == MiniGameType.MEMORY_CARD) {
                                        onStartMemoryGame()
                                    } else {
                                        onLaunchMiniGame(game)
                                    }
                                }
                                .padding(horizontal = 8.dp, vertical = 10.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(game.emoji, fontSize = 26.sp)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = game.displayName,
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 12.sp,
                                color = Color(0xFF4C1D95),
                                textAlign = TextAlign.Center
                            )
                            Text(
                                text = game.shortDesc,
                                fontSize = 10.sp,
                                color = TextMuted,
                                textAlign = TextAlign.Center,
                                maxLines = 2
                            )
                        }
                    }
                }
            }
        }

        // Quick summary badges + Ranking shortcut
        Card(
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            modifier = Modifier
                .fillMaxWidth()
                .clickable { onOpenRanking() }
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(14.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                StatChip("🏆 내 순위", "${myRank}위")
                StatChip("최고 콤보", "${progress.bestCombo}회")
                StatChip("도감", "${progress.defeatedMonsterCounts.size}/${GameData.allMonsters.size}")
                StatChip("정답률", "${progress.overallAccuracyPercent}%")
            }
        }

        // Extra bottom breathing room
        Spacer(modifier = Modifier.height(24.dp))
    }

    if (showNameDialog) {
        AlertDialog(
            onDismissRequest = { showNameDialog = false },
            title = { Text("✏️ 내 프로필 꾸미기", fontWeight = FontWeight.ExtraBold) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("이름, 다니는 학교, 한 줄 자기소개를 적어보세요!", fontSize = 12.sp, color = TextMuted)
                    OutlinedTextField(
                        value = nameInput,
                        onValueChange = { if (it.length <= 10) nameInput = it },
                        label = { Text("용사 이름 (최대 10글자)") },
                        placeholder = { Text(progress.selectedHero.displayName) },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = schoolInput,
                        onValueChange = { if (it.length <= 20) schoolInput = it },
                        label = { Text("학교 (선택 · 최대 20글자)") },
                        placeholder = { Text("예: 서울하늘초등학교 3학년") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = bioInput,
                        onValueChange = { if (it.length <= 40) bioInput = it },
                        label = { Text("자기소개 (선택 · 최대 40글자)") },
                        placeholder = { Text("예: 수학왕을 꿈꾸는 용사입니다!") },
                        minLines = 2,
                        maxLines = 2,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        onUpdateProfile(nameInput.trim(), schoolInput.trim(), bioInput.trim())
                        showNameDialog = false
                    }
                ) {
                    Text("저장")
                }
            },
            dismissButton = {
                TextButton(onClick = { showNameDialog = false }) {
                    Text("취소")
                }
            }
        )
    }
}

@Composable
private fun StatChip(label: String, value: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, fontWeight = FontWeight.ExtraBold, fontSize = 15.sp, color = PrimaryIndigo)
        Text(label, fontSize = 11.sp, color = TextMuted)
    }
}

private fun gradeCurriculumSummary(subject: LearningSubject, grade: Int): String = when (subject) {
    LearningSubject.MATH -> when (grade) {
        1 -> "1학년 수학: 기초 덧셈·뺄셈 + 서술형 문장제 + 시계(정각·30분)·기초 도형"
        2 -> "2학년 수학: 두 자리 연산·구구단 + 서술형 + 시계(몇 분 후)·다각형"
        3 -> "3학년 수학: 세 자리 연산·나눗셈·분수 + 서술형 + 시간 덧셈·원/직각 도형"
        4 -> "4학년 수학: 큰 수 곱·나눗셈·소수 + 서술형 + 시계 각도·삼각형/사각형 내각"
        5 -> "5학년 수학: 혼합 계산·약수/배수 + 서술형 + 시간·다각형 넓이·직육면체"
        else -> "6학년 수학: 백분율·비례식·방정식 + 서술형 + 속력/시차·원의 넓이·부피"
    }
    LearningSubject.SCIENCE -> when (grade) {
        1 -> "1학년 과학: 식물·태양·계절·얼음 등 기초 자연 관찰"
        2 -> "2학년 과학: 자석 놀이, 올챙이·꿀벌, 구름과 달의 변화"
        3 -> "3학년 과학: 물질의 상태(고체·기체), 자석 극, 나비 한살이, 소리"
        4 -> "4학년 과학: 물의 증발·응결, 화석·화산(마그마), 거울 반사"
        5 -> "5학년 과학: 태양계 행성, 열의 전도, 용해, 산과 염기, 속력"
        else -> "6학년 과학: 지구 자전·공전, 산소·이산화탄소, 광합성, 렌즈·심장"
    }
    LearningSubject.ENGLISH -> when (grade) {
        1 -> "1학년 영어: 기초 파닉스, 동물·과일·색깔 단어와 인사"
        2 -> "2학년 영어: 일상 단어(책·토끼·기분)와 아침/감사 인사"
        3 -> "3학년 영어: 정규 영어 시작! 학교·학용품·기본 회화"
        4 -> "4학년 영어: 요일·시간 묻기·장소(도서관)·계절 형용사"
        5 -> "5학년 영어: 3인칭 단수(goes), 위치 묻기, 필수 어휘·반대말"
        else -> "6학년 영어: 과거 시제(played), 비교급(taller), 미래(will), 환경 어휘"
    }
    LearningSubject.HANJA -> when (grade) {
        1 -> "1학년 한자: 8급 입문 자연 한자(山·水·火·木·日·月)"
        2 -> "2학년 한자: 8급 완성(大·小·人·王·土·金)"
        3 -> "3학년 한자: 7급 학교·계절·방위 한자(學·春·秋·東·北)"
        4 -> "4학년 한자: 6급(心·花·森) + 기초 사자성어(일석이조·작심삼일)"
        5 -> "5학년 한자: 5급(力·明·友·孝) + 사자성어(유비무환·백발백중)"
        else -> "6학년 한자: 4급(信·智) + 심화 사자성어(역지사지·청출어람·대기만성)"
    }
    LearningSubject.ANIMAL -> when (grade) {
        1 -> "1학년 동물: 기린·판다·코끼리·거북이 등 친숙한 동물 생김새"
        2 -> "2학년 동물: 캥거루·펭귄·곰·부엉이 등 동물 특징과 생활"
        3 -> "3학년 동물: 치타·낙타·코알라·제비 등 서식지와 이동 능력"
        4 -> "4학년 동물: 카멜레온·고래·박쥐·미어캣 등 생태와 적응"
        5 -> "5학년 동물: 대왕고래·문어·벌새·개구리 등 분류와 특수 생리"
        else -> "6학년 동물: 오리너구리·반달가슴곰·키위새·상어 등 심화 동물 상식"
    }
    LearningSubject.CAPITAL -> when (grade) {
        1, 2 -> "${grade}학년 수도(중상급 입문): 국기만 보고 헷갈리는 함정 수도 맞히기!"
        3 -> "3학년 수도(상급): 국기만 보고 발트 3국·중부유럽·지중해·유럽 소국 수도!"
        4 -> "4학년 수도(상급 심화): 국기만 보고 발칸·캅카스·중앙아시아·중동 수도!"
        5 -> "5학년 수도(고급): 동남아·남아시아·오세아니아 & 중남미 고난도 수도!"
        else -> "6학년 수도(최고급 마스터): 아프리카 전역 24개국 최고난도 국기 수도!"
    }
    LearningSubject.HISTORY -> when (grade) {
        1 -> "1학년 역사·인물: 세종대왕·이순신·단군·신사임당 등 기초 위인과 전통 문화"
        2 -> "2학년 역사·인물: 장영실·허준·김정호·에디슨·유관순 등 한국·세계 위인"
        3 -> "3학년 역사·인물: 광개토대왕·을지문덕·강감찬·갈릴레이·퀴리 등 삼국~고려·세계 위인"
        4 -> "4학년 역사·인물: 태조·정약용·김홍도·링컨·간디·만델라 등 조선·세계 인물"
        5 -> "5학년 역사·인물: 고조선~조선 후기 한국사(발해·팔만대장경·직지·임진왜란·실학)"
        else -> "6학년 역사·인물: 대한제국·독립운동·민주화 운동 + 르네상스·산업·프랑스 혁명"
    }
    LearningSubject.KOREAN -> when (grade) {
        1 -> "1학년 국어: 낱말·받침·흉내 내는 말·반대말·기초 맞춤법"
        2 -> "2학년 국어: 비슷한 말·높임말·문장 부호·기초 맞춤법"
        3 -> "3학년 국어: 헷갈리는 맞춤법(금세·오랜만에)·띄어쓰기·요약하기"
        4 -> "4학년 국어: 관용 표현·되/돼·안/않·왠지/웬지 맞춤법·설명문"
        5 -> "5학년 국어: 직유·은유·의인·과장법, 품사, 로서/로써, 합성어·파생어"
        else -> "6학년 국어: 논설문·반어/역설/설의법, 결재/결제, 율/률, 외래어 표기"
    }
    LearningSubject.IDIOM_PROVERB -> when (grade) {
        1 -> "1학년 사자성어·속담: 가는 말이 고와야·티끌 모아 태산·일석이조·작심삼일"
        2 -> "2학년 사자성어·속담: 세 살 버릇·소 잃고 외양간·십시일반·칠전팔기·유비무환"
        3 -> "3학년 사자성어·속담: 구슬이 서 말·벼는 익을수록·우공이산·고진감래·삼고초려"
        4 -> "4학년 사자성어·속담: 역지사지·청출어람·대기만성·새옹지마·화룡점정·결초보은"
        5 -> "5학년 사자성어·속담: 각주구검·형설지공·사면초가·조삼모사·와신상담·권토중래"
        else -> "6학년 사자성어·속담: 토사구팽·파죽지세·수주대토·전화위복·타산지석·읍참마속"
    }
    LearningSubject.SOCIAL -> when (grade) {
        1 -> "1학년 사회·경제: 우리 동네 기관(우체국·소방서), 명절, 교통수단, 기초 저축"
        2 -> "2학년 사회·경제: 동네 지도·방위, 직업과 생산, 태극기·무궁화, 알뜰 소비"
        3 -> "3학년 사회·경제: 지도 기호·범례, 봉수·파발, 온돌·대청마루, 우리 고장 산업"
        4 -> "4학년 사회·경제: 축척·등고선, 도시와 촌락, 지방자치·주민투표, 희소성·기회비용"
        5 -> "5학년 사회·경제: 독도·동고서저·리아스식 해안, 인권·헌법·기본권과 4대 의무"
        else -> "6학년 사회·경제: 민주주의·삼권분립·선거 4원칙, 수요와 공급·무역·환율·세계화"
    }
    LearningSubject.ARTS -> when (grade) {
        1 -> "1학년 음악·미술: 물감 색 혼합, 계이름, 리듬 타악기, 데칼코마니·배틱"
        2 -> "2학년 음악·미술: 프로타주·콜라주, 난색·한색, 3원색, 4분/2분음표·높은음자리표"
        3 -> "3학년 음악·미술: 온음표·8분음표·도돌이표, 색상·명도·채도, 가야금·장구·원근법"
        4 -> "4학년 음악·미술: 사물놀이·해금·거문고, 보색·오방색·사군자, 김홍도·신윤복 민화"
        5 -> "5학년 음악·미술: 알레그로·안단테·오케스트라, 판소리·추임새, 고려청자·점묘법"
        else -> "6학년 음악·미술: 베토벤·모차르트·비발디·쇼팽, 다빈치·고흐·모네·피카소·백남준"
    }
    LearningSubject.ETHICS_TECH -> when (grade) {
        1 -> "1학년 도덕·실과·코딩: 횡단보도·119·112 안전, 손 씻기, 화재 대피, 인사·정직 예절"
        2 -> "2학년 도덕·실과·코딩: 지진 대피·자전거 헬멧, 분리배출, 경청·약속·생명 존중"
        3 -> "3학년 도덕·실과·코딩: 정직·인내·공정, 나 전달법, 네티켓·개인정보·비밀번호 안전"
        4 -> "4학년 도덕·실과·코딩: 저작권·팩트체크, 다문화 존중, 심폐소생술(CPR)·업사이클링"
        5 -> "5학년 도덕·실과·코딩: 알고리즘(순차·반복·조건), 6대 영양소·식물 재배·발명"
        else -> "6학년 도덕·실과·코딩: 코딩 변수·함수·디버깅·이진수·AI 윤리, 탄소중립·세계시민"
    }
}
