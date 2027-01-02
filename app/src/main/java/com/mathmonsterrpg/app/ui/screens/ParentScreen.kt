package com.mathmonsterrpg.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.OutlinedButton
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mathmonsterrpg.app.model.MathTopic
import com.mathmonsterrpg.app.model.PlayerProgress
import com.mathmonsterrpg.app.ui.theme.AccentEmerald
import com.mathmonsterrpg.app.ui.theme.DangerRose
import com.mathmonsterrpg.app.ui.theme.PrimaryIndigo
import com.mathmonsterrpg.app.ui.theme.TextDark
import com.mathmonsterrpg.app.ui.theme.TextMuted

@Composable
fun ParentScreen(
    progress: PlayerProgress,
    onUpdateTimeLimit: (Int) -> Unit,
    onResetProgress: () -> Unit,
    modifier: Modifier = Modifier
) {
    var unlocked by remember { mutableStateOf(false) }
    var gateInput by remember { mutableStateOf("") }
    var gateError by remember { mutableStateOf(false) }
    var showResetDialog by remember { mutableStateOf(false) }

    if (!unlocked) {
        // Simple adult math gate so young kids don't accidentally change parent settings
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("🔒 부모님 확인", fontSize = 20.sp, fontWeight = FontWeight.ExtraBold, color = TextDark)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        "자녀 학습 결과 및 플레이 시간 설정을 보려면 아래 문제를 풀어주세요.",
                        fontSize = 13.sp,
                        color = TextMuted
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text("13 × 7 = ?", fontSize = 26.sp, fontWeight = FontWeight.ExtraBold, color = PrimaryIndigo)
                    Spacer(modifier = Modifier.height(12.dp))
                    OutlinedTextField(
                        value = gateInput,
                        onValueChange = {
                            gateInput = it.filter { ch -> ch.isDigit() }
                            gateError = false
                        },
                        label = { Text("정답 입력") },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        isError = gateError,
                        modifier = Modifier.fillMaxWidth()
                    )
                    if (gateError) {
                        Spacer(modifier = Modifier.height(4.dp))
                        Text("정답이 아닙니다. 다시 확인해주세요.", color = DangerRose, fontSize = 12.sp)
                    }
                    Spacer(modifier = Modifier.height(14.dp))
                    Button(
                        onClick = {
                            if (gateInput == "91") {
                                unlocked = true
                            } else {
                                gateError = true
                            }
                        },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Text("확인", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
        return
    }

    val scrollState = rememberScrollState()
    val playedMinutes = progress.todayPlaySeconds / 60

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text("👨‍👩‍👧 부모님 학습 리포트", fontSize = 20.sp, fontWeight = FontWeight.ExtraBold, color = TextDark)

        // Overall learning summary
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text("📊 종합 학습 현황", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = TextDark)
                Text("• 현재 선택 학년: 초등 ${progress.selectedGrade}학년", fontSize = 14.sp, color = TextDark)
                Text("• 누적 풀이 문제: ${progress.totalSolved}문제 (정답 ${progress.totalCorrect}문제)", fontSize = 14.sp, color = TextDark)
                Text("• 전체 정답률: ${progress.overallAccuracyPercent}% (최근 10문제: ${progress.recentAccuracyPercent}%)", fontSize = 14.sp, color = PrimaryIndigo, fontWeight = FontWeight.Bold)
                Text("• 오답 노트: 대기 ${progress.wrongNotes.size}문제 · 🎓 정복 완료 ${progress.masteredWrongNoteCount}문제", fontSize = 14.sp, color = DangerRose, fontWeight = FontWeight.SemiBold)
                Text("• 오늘 플레이 시간: 약 ${playedMinutes}분", fontSize = 14.sp, color = TextDark)
                Text("• 일일 도전 연속 출석: ${progress.dailyStreak}일", fontSize = 14.sp, color = AccentEmerald, fontWeight = FontWeight.Bold)
            }
        }

        // Weekly 7-day accuracy trend line chart
        val weeklyPoints = progress.dailyAccuracyHistory.entries.sortedBy { it.key }.takeLast(7)
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("📈 주간 정답률 추이 (최근 7일)", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = TextDark)
                if (weeklyPoints.isEmpty()) {
                    Text("아직 일별 학습 기록이 없어요. 문제를 풀면 주간 정답률 그래프가 그려집니다.", fontSize = 12.sp, color = TextMuted)
                } else {
                    androidx.compose.foundation.Canvas(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(120.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(Color(0xFFF8FAFC))
                            .padding(horizontal = 14.dp, vertical = 12.dp)
                    ) {
                        val w = size.width
                        val h = size.height
                        // Horizontal guide lines (0%, 50%, 100%)
                        listOf(0f, 0.5f, 1f).forEach { frac ->
                            val y = h * (1f - frac)
                            drawLine(
                                color = Color(0xFFE2E8F0),
                                start = androidx.compose.ui.geometry.Offset(0f, y),
                                end = androidx.compose.ui.geometry.Offset(w, y),
                                strokeWidth = 2f
                            )
                        }
                        val pts = weeklyPoints.mapIndexed { idx, entry ->
                            val x = if (weeklyPoints.size == 1) w * 0.5f else w * (idx.toFloat() / (weeklyPoints.size - 1))
                            val pct = entry.value.accuracyPercent.coerceIn(0, 100) / 100f
                            val y = h * (1f - pct)
                            androidx.compose.ui.geometry.Offset(x, y)
                        }
                        if (pts.size >= 2) {
                            val linePath = androidx.compose.ui.graphics.Path().apply {
                                moveTo(pts.first().x, pts.first().y)
                                for (i in 1 until pts.size) lineTo(pts[i].x, pts[i].y)
                            }
                            drawPath(
                                path = linePath,
                                color = PrimaryIndigo,
                                style = androidx.compose.ui.graphics.drawscope.Stroke(width = 5f)
                            )
                        }
                        pts.forEach { pt ->
                            drawCircle(color = Color.White, radius = 8f, center = pt)
                            drawCircle(color = AccentEmerald, radius = 5.5f, center = pt)
                        }
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        weeklyPoints.forEach { (dateKey, st) ->
                            val shortDate = if (dateKey.length >= 10) dateKey.substring(5) else dateKey
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text("${st.accuracyPercent}%", fontSize = 10.sp, fontWeight = FontWeight.ExtraBold, color = PrimaryIndigo)
                                Text(shortDate, fontSize = 9.sp, color = TextMuted)
                            }
                        }
                    }
                }
            }
        }

        // Per-subject accuracy breakdown
        val attemptedSubjects = com.mathmonsterrpg.app.model.LearningSubject.entries.filter {
            (progress.subjectStats[it.id]?.attempted ?: 0) > 0
        }
        if (attemptedSubjects.isNotEmpty()) {
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("📚 과목별 정답률 리포트", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = TextDark)
                    attemptedSubjects.forEach { subj ->
                        val st = progress.subjectStats[subj.id] ?: return@forEach
                        val pct = st.accuracyPercent
                        Column {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text("${subj.emoji} ${subj.displayName}", fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = TextDark)
                                Text("${st.correct}/${st.attempted} ($pct%)", fontSize = 13.sp, color = TextMuted)
                            }
                            Spacer(modifier = Modifier.height(3.dp))
                            LinearProgressIndicator(
                                progress = { pct / 100f },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(7.dp)
                                    .clip(RoundedCornerShape(4.dp)),
                                color = if (pct >= 80) AccentEmerald else if (pct >= 50) PrimaryIndigo else DangerRose,
                                trackColor = Color(0xFFE2E8F0)
                            )
                        }
                    }
                }
            }
        }

        // Topic accuracy breakdown
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("📈 영역별 정답률 (취약 단원 파악)", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = TextDark)
                val attemptedTopics = MathTopic.entries.filter { (progress.topicStats[it]?.attempted ?: 0) > 0 }
                if (attemptedTopics.isEmpty()) {
                    Text("아직 풀이 기록이 없어요. 아이가 문제를 풀면 영역별 정답률이 표시됩니다.", fontSize = 13.sp, color = TextMuted)
                } else {
                    attemptedTopics.forEach { topic ->
                        val stats = progress.topicStats[topic] ?: return@forEach
                        val pct = stats.accuracyPercent
                        Column {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(topic.displayName, fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = TextDark)
                                Text("${stats.correct}/${stats.attempted} ($pct%)", fontSize = 13.sp, color = TextMuted)
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            LinearProgressIndicator(
                                progress = { pct / 100f },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(8.dp)
                                    .clip(RoundedCornerShape(4.dp)),
                                color = if (pct >= 80) AccentEmerald else if (pct >= 50) PrimaryIndigo else DangerRose,
                                trackColor = Color(0xFFE2E8F0)
                            )
                        }
                    }
                }
            }
        }

        // Daily Play Time Limit Setting
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("⏱️ 하루 플레이 시간 제한", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = TextDark)
                Spacer(modifier = Modifier.height(8.dp))
                val options = listOf(15 to "15분", 30 to "30분", 45 to "45분", 0 to "무제한")
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    options.forEach { (mins, label) ->
                        val selected = progress.dailyTimeLimitMinutes == mins
                        if (selected) {
                            Button(
                                onClick = { onUpdateTimeLimit(mins) },
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                Text(label, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                            }
                        } else {
                            OutlinedButton(
                                onClick = { onUpdateTimeLimit(mins) },
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                Text(label, fontSize = 12.sp)
                            }
                        }
                    }
                }
            }
        }

        // Reset button
        OutlinedButton(
            onClick = { showResetDialog = true },
            colors = ButtonDefaults.outlinedButtonColors(contentColor = DangerRose),
            shape = RoundedCornerShape(14.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("🗑️ 학습 및 게임 기록 초기화", fontWeight = FontWeight.Bold)
        }
    }

    if (showResetDialog) {
        AlertDialog(
            onDismissRequest = { showResetDialog = false },
            title = { Text("기록을 초기화할까요?") },
            text = { Text("레벨, 골드, 무기, 도감 및 학습 통계가 모두 처음 상태로 돌아갑니다.") },
            confirmButton = {
                Button(
                    onClick = {
                        onResetProgress()
                        showResetDialog = false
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
