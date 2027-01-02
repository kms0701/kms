package com.mathmonsterrpg.app.ui.screens

import android.content.Intent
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mathmonsterrpg.app.model.FeedbackCategory
import com.mathmonsterrpg.app.model.FeedbackPost
import com.mathmonsterrpg.app.model.GameData
import com.mathmonsterrpg.app.model.HeroCharacter
import com.mathmonsterrpg.app.model.LearningSubject
import com.mathmonsterrpg.app.model.PlayerProgress
import com.mathmonsterrpg.app.ui.theme.AccentEmerald
import com.mathmonsterrpg.app.ui.theme.DangerRose
import com.mathmonsterrpg.app.ui.theme.PrimaryIndigo
import com.mathmonsterrpg.app.ui.theme.SecondaryAmber
import com.mathmonsterrpg.app.ui.theme.TextDark
import com.mathmonsterrpg.app.ui.theme.TextMuted

private const val FEEDBACK_EMAIL = "koyuote1024@gmail.com"

private fun sendFeedbackEmail(context: android.content.Context, subject: String, body: String) {
    val mailtoIntent = Intent(Intent.ACTION_SENDTO).apply {
        data = android.net.Uri.parse("mailto:$FEEDBACK_EMAIL")
        putExtra(Intent.EXTRA_EMAIL, arrayOf(FEEDBACK_EMAIL))
        putExtra(Intent.EXTRA_SUBJECT, subject)
        putExtra(Intent.EXTRA_TEXT, body)
    }
    try {
        context.startActivity(Intent.createChooser(mailtoIntent, "피드백 이메일 보내기 ($FEEDBACK_EMAIL)"))
    } catch (_: Exception) {
        try {
            val fallback = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_EMAIL, arrayOf(FEEDBACK_EMAIL))
                putExtra(Intent.EXTRA_SUBJECT, subject)
                putExtra(Intent.EXTRA_TEXT, body)
            }
            context.startActivity(Intent.createChooser(fallback, "피드백 보내기 ($FEEDBACK_EMAIL)"))
        } catch (_: Exception) {
            android.os.Handler(android.os.Looper.getMainLooper()).post {
                android.widget.Toast.makeText(
                    context,
                    "이메일 앱을 찾을 수 없어요. $FEEDBACK_EMAIL 로 문의해 주세요.",
                    android.widget.Toast.LENGTH_LONG
                ).show()
            }
        }
    }
}

@Composable
fun SettingsScreen(
    progress: PlayerProgress,
    feedbackPosts: List<FeedbackPost>,
    onToggleSound: () -> Unit,
    onToggleBgm: () -> Unit,
    onToggleAdaptiveDifficulty: () -> Unit,
    onToggleReviewReminder: (Boolean) -> Unit,
    onSelectGrade: (Int) -> Unit,
    onUpdateProfile: (heroName: String, schoolName: String, heroBio: String) -> Unit,
    onUpdateTimeLimit: (Int) -> Unit,
    onResetProgress: () -> Unit,
    onAddFeedback: (FeedbackCategory, String, String, String) -> String,
    onToggleFeedbackResolved: (String) -> Unit,
    onDeleteFeedback: (String) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedTab by remember { mutableIntStateOf(0) }
    var showResetDialog by remember { mutableStateOf(false) }
    var nameInput by remember(progress.heroName) { mutableStateOf(progress.heroName) }
    var schoolInput by remember(progress.schoolName) { mutableStateOf(progress.schoolName) }
    var bioInput by remember(progress.heroBio) { mutableStateOf(progress.heroBio) }
    var settingsNotice by remember { mutableStateOf("") }

    val notificationPermissionLauncher = androidx.activity.compose.rememberLauncherForActivityResult(
        contract = androidx.activity.result.contract.ActivityResultContracts.RequestPermission()
    ) { granted ->
        onToggleReviewReminder(granted)
        settingsNotice = if (granted) {
            "🔔 오답 복습 로컬 알림(D+1/D+3/D+7)이 켜졌어요!"
        } else {
            "알림 권한이 거부되어 복습 알림을 켤 수 없어요."
        }
    }

    // Feedback board states
    var selectedCategory by remember { mutableStateOf(FeedbackCategory.FEATURE) }
    var filterCategory by remember { mutableStateOf<FeedbackCategory?>(null) }
    var authorInput by remember(progress.displayHeroName) { mutableStateOf(progress.displayHeroName) }
    var titleInput by remember { mutableStateOf("") }
    var contentInput by remember { mutableStateOf("") }
    var boardNotice by remember { mutableStateOf("") }

    val context = LocalContext.current
    val filteredPosts = remember(feedbackPosts, filterCategory) {
        if (filterCategory == null) feedbackPosts else feedbackPosts.filter { it.category == filterCategory }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        // Top header bar
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "⚙️ 설정 & 피드백·문의",
                fontSize = 20.sp,
                fontWeight = FontWeight.ExtraBold,
                color = TextDark
            )
            OutlinedButton(
                onClick = onBack,
                shape = RoundedCornerShape(12.dp),
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
            ) {
                Text("← 홈으로", fontSize = 12.sp, fontWeight = FontWeight.Bold)
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        TabRow(
            selectedTabIndex = selectedTab,
            containerColor = Color.White,
            modifier = Modifier.clip(RoundedCornerShape(14.dp))
        ) {
            Tab(
                selected = selectedTab == 0,
                onClick = { selectedTab = 0 },
                text = { Text("⚙️ 앱 설정", fontWeight = FontWeight.Bold, fontSize = 13.sp) }
            )
            Tab(
                selected = selectedTab == 1,
                onClick = { selectedTab = 1 },
                text = {
                    Text(
                        text = "📮 피드백·문의 (${feedbackPosts.size})",
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp
                    )
                }
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        if (selectedTab == 0) {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(bottom = 28.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                if (settingsNotice.isNotEmpty()) {
                    item {
                        Card(
                            shape = RoundedCornerShape(12.dp),
                            colors = CardDefaults.cardColors(containerColor = Color(0xFFECFDF5)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = settingsNotice,
                                color = AccentEmerald,
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp,
                                modifier = Modifier.padding(12.dp)
                            )
                        }
                    }
                }

                // Sound setting
                item {
                    Card(
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "🔊 게임 효과음",
                                    fontWeight = FontWeight.ExtraBold,
                                    fontSize = 15.sp,
                                    color = TextDark
                                )
                                Text(
                                    text = "정답·오답·레벨업·아이템 장착 사운드를 켜고 끌 수 있어요.",
                                    fontSize = 12.sp,
                                    color = TextMuted
                                )
                            }
                            Switch(
                                checked = progress.soundEnabled,
                                onCheckedChange = { onToggleSound() }
                            )
                        }
                    }
                }

                // Calm BGM setting
                item {
                    Card(
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "🎵 잔잔한 배경음악 (BGM)",
                                    fontWeight = FontWeight.ExtraBold,
                                    fontSize = 15.sp,
                                    color = TextDark
                                )
                                Text(
                                    text = "공부에 집중할 수 있는 부드러운 오르골·피아노 배경음악이에요.",
                                    fontSize = 12.sp,
                                    color = TextMuted
                                )
                            }
                            Switch(
                                checked = progress.bgmEnabled && progress.soundEnabled,
                                enabled = progress.soundEnabled,
                                onCheckedChange = { onToggleBgm() }
                            )
                        }
                    }
                }

                // Adaptive difficulty toggle
                item {
                    Card(
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "🧠 적응형 난이도 자동 조절",
                                    fontWeight = FontWeight.ExtraBold,
                                    fontSize = 15.sp,
                                    color = TextDark
                                )
                                Text(
                                    text = "최근 10문제 정답률에 따라 +1 도전 / -1 기초 문제로 자동 조절해요.",
                                    fontSize = 12.sp,
                                    color = TextMuted
                                )
                            }
                            Switch(
                                checked = progress.adaptiveDifficultyEnabled,
                                onCheckedChange = { onToggleAdaptiveDifficulty() }
                            )
                        }
                    }
                }

                // Local Review Reminder (WorkManager) toggle
                item {
                    Card(
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "🔔 오답 복습 로컬 알림 (D+1/D+3/D+7)",
                                    fontWeight = FontWeight.ExtraBold,
                                    fontSize = 15.sp,
                                    color = TextDark
                                )
                                Text(
                                    text = "오프라인 WorkManager로 복습할 오답이 있을 때 하루 1회 알려드려요.",
                                    fontSize = 12.sp,
                                    color = TextMuted
                                )
                            }
                            Switch(
                                checked = progress.reviewReminderEnabled,
                                onCheckedChange = { wantEnable ->
                                    if (!wantEnable) {
                                        onToggleReviewReminder(false)
                                        settingsNotice = "오답 복습 로컬 알림을 껐어요."
                                    } else if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.TIRAMISU) {
                                        val granted = androidx.core.content.ContextCompat.checkSelfPermission(
                                            context,
                                            android.Manifest.permission.POST_NOTIFICATIONS
                                        ) == android.content.pm.PackageManager.PERMISSION_GRANTED
                                        if (granted) {
                                            onToggleReviewReminder(true)
                                            settingsNotice = "🔔 오답 복습 로컬 알림(D+1/D+3/D+7)이 켜졌어요!"
                                        } else {
                                            notificationPermissionLauncher.launch(android.Manifest.permission.POST_NOTIFICATIONS)
                                        }
                                    } else {
                                        onToggleReviewReminder(true)
                                        settingsNotice = "🔔 오답 복습 로컬 알림(D+1/D+3/D+7)이 켜졌어요!"
                                    }
                                }
                            )
                        }
                    }
                }

                // Hero profile setting (이름 · 학교 · 자기소개)
                item {
                    Card(
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = "✏️ 내 프로필 (이름 · 학교 · 소개)",
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 15.sp,
                                color = TextDark
                            )
                            OutlinedTextField(
                                value = nameInput,
                                onValueChange = { if (it.length <= 10) nameInput = it },
                                singleLine = true,
                                label = { Text("캐릭터 이름 (최대 10자)") },
                                placeholder = { Text(progress.selectedHero.displayName) },
                                modifier = Modifier.fillMaxWidth()
                            )
                            OutlinedTextField(
                                value = schoolInput,
                                onValueChange = { if (it.length <= 20) schoolInput = it },
                                singleLine = true,
                                label = { Text("🏫 내 학교 (예: 행복초등학교)") },
                                placeholder = { Text("학교 이름을 입력해요") },
                                modifier = Modifier.fillMaxWidth()
                            )
                            OutlinedTextField(
                                value = bioInput,
                                onValueChange = { if (it.length <= 40) bioInput = it },
                                singleLine = true,
                                label = { Text("💬 한 줄 자기소개 (최대 40자)") },
                                placeholder = { Text("예: 수학 왕이 되고 싶은 3학년!") },
                                modifier = Modifier.fillMaxWidth()
                            )
                            Button(
                                onClick = {
                                    onUpdateProfile(nameInput, schoolInput, bioInput)
                                    settingsNotice = "이름·학교·자기소개가 저장되었어요!"
                                },
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = PrimaryIndigo),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text("프로필 저장", fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }

                // Grade selector
                item {
                    Card(
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text(
                                text = "🎓 기본 학습 학년 (${progress.selectedGrade}학년)",
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 15.sp,
                                color = TextDark
                            )
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                (1..6).forEach { g ->
                                    val selected = progress.selectedGrade == g
                                    Box(
                                        modifier = Modifier
                                            .weight(1f)
                                            .clip(RoundedCornerShape(10.dp))
                                            .background(if (selected) PrimaryIndigo else Color(0xFFF1F5F9))
                                            .clickable {
                                                onSelectGrade(g)
                                                settingsNotice = "기본 학년이 ${g}학년으로 변경되었어요!"
                                            }
                                            .padding(vertical = 10.dp),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = "${g}학년",
                                            color = if (selected) Color.White else TextDark,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 12.sp
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                // Daily play time limit
                item {
                    val limits = listOf(0 to "무제한", 15 to "15분", 30 to "30분", 45 to "45분", 60 to "60분")
                    Card(
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text(
                                text = "⏰ 하루 플레이 시간 제한",
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 15.sp,
                                color = TextDark
                            )
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                limits.forEach { (mins, label) ->
                                    val selected = progress.dailyTimeLimitMinutes == mins
                                    Box(
                                        modifier = Modifier
                                            .weight(1f)
                                            .clip(RoundedCornerShape(10.dp))
                                            .background(if (selected) SecondaryAmber else Color(0xFFF1F5F9))
                                            .clickable {
                                                onUpdateTimeLimit(mins)
                                                settingsNotice = "하루 플레이 시간 제한이 '${label}'(으)로 설정되었어요!"
                                            }
                                            .padding(vertical = 9.dp),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = label,
                                            color = if (selected) Color.White else TextDark,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 11.sp
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                // App info
                item {
                    Card(
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFEEF2FF)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = "ℹ️ 에듀몬스터 앱 정보",
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 14.sp,
                                color = PrimaryIndigo
                            )
                            Text(
                                text = "• 교과 구성: 초등 전 학년 ${LearningSubject.entries.size}개 과목 (수학·국어·영어·과학·사회·음악·미술·도덕·실과·코딩·역사·한자·사자성어·동물·수도)",
                                fontSize = 12.sp,
                                color = TextDark
                            )
                            Text(
                                text = "• 콘텐츠: ${HeroCharacter.entries.size}종 캐릭터 · ${GameData.allMonsters.size}종 몬스터 · ${GameData.weapons.size}종 무기 · 1,730+ 커리큘럼 문제",
                                fontSize = 12.sp,
                                color = TextDark
                            )
                            Text(
                                text = "• 100% 오프라인 동작 (광고 없음 · 개인정보 외부 전송 없음)",
                                fontSize = 12.sp,
                                color = TextMuted
                            )
                        }
                    }
                }

                // Reset progress
                item {
                    OutlinedButton(
                        onClick = { showResetDialog = true },
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = DangerRose),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("🗑️ 학습 기록 초기화", fontWeight = FontWeight.Bold)
                    }
                }
            }
        } else {
            // TAB 1: 📮 피드백 및 문의사항 게시판
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(bottom = 28.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                // Compose new feedback/inquiry card
                item {
                    Card(
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text(
                                text = "✍️ 새 피드백 · 문의사항 남기기",
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 15.sp,
                                color = TextDark
                            )
                            Text(
                                text = "원하는 과목·문제 요청, 오류 제보, 개선 의견을 남겨 두면 기기에 저장되고 공유 버튼으로 전달할 수 있어요.",
                                fontSize = 11.sp,
                                color = TextMuted
                            )

                            LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                items(FeedbackCategory.entries) { cat ->
                                    val sel = selectedCategory == cat
                                    Box(
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(20.dp))
                                            .background(if (sel) PrimaryIndigo else Color(0xFFF1F5F9))
                                            .clickable { selectedCategory = cat }
                                            .padding(horizontal = 10.dp, vertical = 6.dp)
                                    ) {
                                        Text(
                                            text = "${cat.emoji} ${cat.displayName}",
                                            color = if (sel) Color.White else TextDark,
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }

                            OutlinedTextField(
                                value = authorInput,
                                onValueChange = { if (it.length <= 16) authorInput = it },
                                label = { Text("작성자 (예: 부모님, 민수)") },
                                singleLine = true,
                                modifier = Modifier.fillMaxWidth()
                            )

                            OutlinedTextField(
                                value = titleInput,
                                onValueChange = { if (it.length <= 50) titleInput = it },
                                label = { Text("제목") },
                                singleLine = true,
                                modifier = Modifier.fillMaxWidth()
                            )

                            OutlinedTextField(
                                value = contentInput,
                                onValueChange = { if (it.length <= 400) contentInput = it },
                                label = { Text("문의 또는 피드백 내용") },
                                minLines = 3,
                                maxLines = 5,
                                modifier = Modifier.fillMaxWidth()
                            )

                            if (boardNotice.isNotEmpty()) {
                                Text(
                                    text = boardNotice,
                                    color = AccentEmerald,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }

                            Text(
                                text = "📧 피드백·문의 수신 이메일: $FEEDBACK_EMAIL",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = PrimaryIndigo
                            )
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Button(
                                    onClick = {
                                        val result = onAddFeedback(
                                            selectedCategory,
                                            authorInput,
                                            titleInput,
                                            contentInput
                                        )
                                        boardNotice = result
                                        if (titleInput.isNotBlank() && contentInput.isNotBlank()) {
                                            titleInput = ""
                                            contentInput = ""
                                        }
                                    },
                                    shape = RoundedCornerShape(12.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = PrimaryIndigo),
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Text("📮 게시판 등록", fontWeight = FontWeight.ExtraBold, fontSize = 12.sp)
                                }
                                Button(
                                    onClick = {
                                        val subj = "[에듀몬스터 ${selectedCategory.displayName}] ${titleInput.ifBlank { "피드백·문의" }}"
                                        val schoolLine = if (progress.schoolName.isNotBlank()) "학교: ${progress.schoolName}\n" else ""
                                        val body = "분류: ${selectedCategory.displayName}\n작성자: ${authorInput.ifBlank { progress.displayHeroName }}\n${schoolLine}내용:\n${contentInput.ifBlank { "(내용을 입력해 주세요)" }}"
                                        if (titleInput.isNotBlank() && contentInput.isNotBlank()) {
                                            onAddFeedback(selectedCategory, authorInput, titleInput, contentInput)
                                        }
                                        sendFeedbackEmail(context, subj, body)
                                    },
                                    shape = RoundedCornerShape(12.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = AccentEmerald),
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Text("📧 메일 전송", fontWeight = FontWeight.ExtraBold, fontSize = 12.sp)
                                }
                            }
                        }
                    }
                }

                // Filter & export header
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "📋 등록된 게시글 (${filteredPosts.size}건)",
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 15.sp,
                            color = TextDark
                        )
                        if (feedbackPosts.isNotEmpty()) {
                            TextButton(
                                onClick = {
                                    val summary = buildString {
                                        appendLine("[에듀몬스터 피드백·문의 목록]")
                                        if (progress.schoolName.isNotBlank()) {
                                            appendLine("학교: ${progress.schoolName}")
                                        }
                                        feedbackPosts.forEachIndexed { idx, p ->
                                            val status = if (p.isResolved) "확인완료" else "접수됨"
                                            appendLine("${idx + 1}. [${p.category.displayName}/$status] ${p.title} (${p.author}, ${p.createdDate})")
                                            appendLine("   ${p.content}")
                                        }
                                    }
                                    sendFeedbackEmail(context, "에듀몬스터 피드백·문의 모음", summary)
                                }
                            ) {
                                Text("📤 전체 내보내기", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    }

                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        item {
                            val sel = filterCategory == null
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(16.dp))
                                    .background(if (sel) TextDark else Color(0xFFE2E8F0))
                                    .clickable { filterCategory = null }
                                    .padding(horizontal = 10.dp, vertical = 5.dp)
                            ) {
                                Text(
                                    text = "전체",
                                    color = if (sel) Color.White else TextDark,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                        items(FeedbackCategory.entries) { cat ->
                            val sel = filterCategory == cat
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(16.dp))
                                    .background(if (sel) PrimaryIndigo else Color(0xFFE2E8F0))
                                    .clickable { filterCategory = cat }
                                    .padding(horizontal = 10.dp, vertical = 5.dp)
                            ) {
                                Text(
                                    text = "${cat.emoji} ${cat.displayName}",
                                    color = if (sel) Color.White else TextDark,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }

                if (filteredPosts.isEmpty()) {
                    item {
                        Card(
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = Color.White),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(24.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text("📭 아직 등록된 글이 없어요!", fontWeight = FontWeight.Bold, color = TextDark)
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "위 입력창에서 첫 번째 피드백이나 문의사항을 남겨 보세요.",
                                    fontSize = 12.sp,
                                    color = TextMuted
                                )
                            }
                        }
                    }
                } else {
                    items(filteredPosts, key = { it.id }) { post ->
                        Card(
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = if (post.isResolved) Color(0xFFF8FAFC) else Color.White
                            ),
                            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .clip(RoundedCornerShape(8.dp))
                                                .background(Color(0xFFEEF2FF))
                                                .padding(horizontal = 8.dp, vertical = 3.dp)
                                        ) {
                                            Text(
                                                text = "${post.category.emoji} ${post.category.displayName}",
                                                fontSize = 11.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = PrimaryIndigo
                                            )
                                        }
                                        Box(
                                            modifier = Modifier
                                                .clip(RoundedCornerShape(8.dp))
                                                .background(
                                                    if (post.isResolved) Color(0xFFDCFCE7) else Color(0xFFFEF3C7)
                                                )
                                                .clickable { onToggleFeedbackResolved(post.id) }
                                                .padding(horizontal = 8.dp, vertical = 3.dp)
                                        ) {
                                            Text(
                                                text = if (post.isResolved) "✅ 확인완료" else "📝 접수됨",
                                                fontSize = 11.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = if (post.isResolved) AccentEmerald else Color(0xFFB45309)
                                            )
                                        }
                                    }
                                    Text(
                                        text = post.createdDate,
                                        fontSize = 11.sp,
                                        color = TextMuted
                                    )
                                }

                                Text(
                                    text = post.title,
                                    fontWeight = FontWeight.ExtraBold,
                                    fontSize = 15.sp,
                                    color = TextDark
                                )
                                Text(
                                    text = post.content,
                                    fontSize = 13.sp,
                                    color = TextDark
                                )
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        text = "작성자: ${post.author}",
                                        fontSize = 11.sp,
                                        color = TextMuted
                                    )
                                    Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                        TextButton(
                                            onClick = {
                                                val schoolLine = if (progress.schoolName.isNotBlank()) "학교: ${progress.schoolName}\n" else ""
                                                sendFeedbackEmail(
                                                    context = context,
                                                    subject = "[에듀몬스터 ${post.category.displayName}] ${post.title}",
                                                    body = "분류: ${post.category.displayName}\n작성자: ${post.author}\n${schoolLine}날짜: ${post.createdDate}\n제목: ${post.title}\n\n${post.content}"
                                                )
                                            },
                                            contentPadding = PaddingValues(horizontal = 8.dp, vertical = 2.dp)
                                        ) {
                                            Text("📧 메일", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                        }
                                        TextButton(
                                            onClick = { onDeleteFeedback(post.id) },
                                            contentPadding = PaddingValues(horizontal = 8.dp, vertical = 2.dp)
                                        ) {
                                            Text("삭제", fontSize = 11.sp, color = DangerRose, fontWeight = FontWeight.Bold)
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    if (showResetDialog) {
        AlertDialog(
            onDismissRequest = { showResetDialog = false },
            title = { Text("학습 기록 초기화", fontWeight = FontWeight.ExtraBold) },
            text = { Text("레벨, 골드, 도감, 캐릭터 성장 기록이 모두 초기화됩니다.\n(피드백·문의 게시판 글은 유지됩니다.)\n정말 초기화할까요?") },
            confirmButton = {
                Button(
                    onClick = {
                        onResetProgress()
                        showResetDialog = false
                        settingsNotice = "모든 학습 기록이 초기화되었어요."
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = DangerRose)
                ) {
                    Text("초기화")
                }
            },
            dismissButton = {
                TextButton(onClick = { showResetDialog = false }) {
                    Text("취소")
                }
            }
        )
    }
}
