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
    onUpdateHeroName: (String) -> Unit,
    onSelectHero: (HeroCharacter) -> Unit,
    onSelectSubject: (LearningSubject) -> Unit,
    onSelectGrade: (Int) -> Unit,
    onStartMode: (GameMode) -> Unit,
    onStartMemoryGame: () -> Unit,
    onOpenRanking: () -> Unit,
    onToggleSound: () -> Unit,
    modifier: Modifier = Modifier
) {
    val scrollState = rememberScrollState()
    val nextMonster = GameData.monsterForStage(progress.currentStage, progress.selectedSubject)
    var selectedSpecies by remember(progress.selectedHero) { mutableStateOf(progress.selectedHero.species) }
    var showNameDialog by remember { mutableStateOf(false) }
    var nameInput by remember { mutableStateOf(progress.heroName) }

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
                            text = "초등 몬스터 RPG",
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
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .clip(RoundedCornerShape(10.dp))
                            .background(Color.White.copy(alpha = 0.14f))
                            .clickable {
                                nameInput = progress.heroName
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
                HeroAvatar(
                    hero = progress.selectedHero,
                    hat = progress.equippedHat,
                    faceAccessory = progress.equippedFaceAccessory,
                    capeColor = progress.equippedCapeColor,
                    equippedWeaponId = progress.equippedWeaponId,
                    size = 86.dp
                )
            }
        }

        // Character Selector: Species (고양이 / 강아지 / 토끼) + Breeds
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
                        text = "🐾 동물 친구 & 품종 선택",
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp,
                        color = TextDark
                    )
                    Text(
                        text = "이름 바꾸기 ✏️",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = PrimaryIndigo,
                        modifier = Modifier.clickable {
                            nameInput = progress.heroName
                            showNameDialog = true
                        }
                    )
                }
                Spacer(modifier = Modifier.height(10.dp))
                // Species Tabs
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    HeroSpecies.entries.forEach { species ->
                        val active = selectedSpecies == species
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(12.dp))
                                .background(if (active) PrimaryIndigo else Color(0xFFEEF2FF))
                                .clickable { selectedSpecies = species }
                                .padding(vertical = 8.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "${species.emoji} ${species.displayName}",
                                color = if (active) Color.White else PrimaryIndigo,
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp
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
                        Column(
                            modifier = Modifier
                                .width(104.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .background(if (selected) Color(0xFFEEF2FF) else Color(0xFFF8FAFC))
                                .border(
                                    width = if (selected) 2.dp else 1.dp,
                                    color = if (selected) PrimaryIndigo else Color(0xFFE2E8F0),
                                    shape = RoundedCornerShape(16.dp)
                                )
                                .clickable { onSelectHero(breed) }
                                .padding(vertical = 8.dp, horizontal = 6.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            HeroAvatar(
                                hero = breed,
                                hat = progress.equippedHat,
                                faceAccessory = progress.equippedFaceAccessory,
                                capeColor = progress.equippedCapeColor,
                                size = 56.dp
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = breed.displayName,
                                fontWeight = FontWeight.Bold,
                                fontSize = 12.sp,
                                color = if (selected) PrimaryIndigo else TextDark,
                                textAlign = TextAlign.Center
                            )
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

        // Subject Selector (3x2 grid: 수학/과학/영어 + 한자/동물/수도)
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Text(
                    text = "🎯 과목 몬스터 선택 (6개 영역)",
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                    color = TextDark
                )
                Spacer(modifier = Modifier.height(10.dp))
                val subjectRows = LearningSubject.entries.chunked(3)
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
                                        .clickable { onSelectSubject(subject) }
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
                            text = "미니게임: ${progress.selectedSubject.displayName} 기억력 카드",
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 15.sp,
                            color = Color(0xFF4C1D95)
                        )
                        Text(
                            text = "선택한 과목 카드를 짝지어 골드 & EXP 획득!",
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
            title = { Text("✏️ 캐릭터 이름 정하기", fontWeight = FontWeight.ExtraBold) },
            text = {
                Column {
                    Text("나만의 멋진 용사 이름을 지어주세요! (최대 10글자)", fontSize = 13.sp, color = TextMuted)
                    Spacer(modifier = Modifier.height(10.dp))
                    OutlinedTextField(
                        value = nameInput,
                        onValueChange = { if (it.length <= 10) nameInput = it },
                        placeholder = { Text(progress.selectedHero.displayName) },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        onUpdateHeroName(nameInput.trim())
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
        1 -> "1학년 수학: 한 자리 덧셈·뺄셈, 합이 20 이하인 연산"
        2 -> "2학년 수학: 받아올림·받아내림 두 자리 연산, 구구단(2~9단)"
        3 -> "3학년 수학: 세 자리 덧셈·뺄셈, 나눗셈 기초, 두 자리×한 자리"
        4 -> "4학년 수학: 두 자리×두 자리, 큰 수 나눗셈, 괄호 혼합 계산"
        5 -> "5학년 수학: 최대공약수·최소공배수, 혼합 계산, 소수 덧셈·뺄셈"
        else -> "6학년 수학: 백분율(%), 비례식, □ 구하기 기초 방정식"
    }
    LearningSubject.SCIENCE -> when (grade) {
        1, 2 -> "${grade}학년 과학: 자연 관찰, 계절, 동물·식물, 자석 기초"
        3, 4 -> "${grade}학년 과학: 물질의 상태, 자석, 물의 변화, 화석·화산·거울"
        else -> "${grade}학년 과학: 태양계, 온도와 열, 기체, 광합성, 자전·공전"
    }
    LearningSubject.ENGLISH -> when (grade) {
        1, 2 -> "${grade}학년 영어: 기초 영단어(과일·동물·색깔)와 인사말"
        3, 4 -> "${grade}학년 영어: 학교·요일·장소 단어와 기본 생활 영어"
        else -> "${grade}학년 영어: 고학년 필수 어휘, 시제·표현, 반대말"
    }
    LearningSubject.HANJA -> when (grade) {
        1, 2 -> "${grade}학년 한자: 8급 기초 한자(자연·수·요일) 훈과 음"
        3, 4 -> "${grade}학년 한자: 7~6급 한자 및 기초 사자성어(일석이조 등)"
        else -> "${grade}학년 한자: 5~4급 한자 및 사자성어(유비무환·역지사지 등)"
    }
    LearningSubject.ANIMAL -> when (grade) {
        1, 2 -> "${grade}학년 동물: 친숙한 동물의 생김새와 먹이 상식"
        3, 4 -> "${grade}학년 동물: 동물의 생태, 서식지, 특별한 능력"
        else -> "${grade}학년 동물: 신기한 해양·포유류·천연기념물 심화 상식"
    }
    LearningSubject.CAPITAL -> when (grade) {
        1, 2 -> "${grade}학년 수도(중급 입문): 국기만 보고 헷갈리는 유명국 수도 맞히기!"
        3, 4 -> "${grade}학년 수도(중급): 국기만 보고 유럽·오세아니아 핵심 수도 맞히기!"
        else -> "${grade}학년 수도(고급): 아프리카·중남미·동남아시아 국기 보고 수도 맞히기!"
    }
}
