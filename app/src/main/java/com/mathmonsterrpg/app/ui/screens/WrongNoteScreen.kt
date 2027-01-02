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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedButton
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
import com.mathmonsterrpg.app.model.LearningSubject
import com.mathmonsterrpg.app.model.WrongAnswerEntry
import com.mathmonsterrpg.app.ui.theme.AccentEmerald
import com.mathmonsterrpg.app.ui.theme.DangerRose
import com.mathmonsterrpg.app.ui.theme.PrimaryIndigo
import com.mathmonsterrpg.app.ui.theme.SecondaryAmber
import com.mathmonsterrpg.app.ui.theme.TextDark
import com.mathmonsterrpg.app.ui.theme.TextMuted
import java.time.LocalDate

@Composable
fun WrongNoteScreen(
    wrongNotes: List<WrongAnswerEntry>,
    masteredCount: Int = 0,
    onSubmitReview: (entryId: String, selectedChoice: String) -> Pair<Boolean, String>,
    onDeleteEntry: (entryId: String) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val today = remember { LocalDate.now().toString() }
    var filterDueOnly by remember { mutableStateOf(false) }
    var activeReviewEntryId by remember { mutableStateOf<String?>(null) }
    var feedbackBanner by remember { mutableStateOf("") }
    var feedbackPositive by remember { mutableStateOf(true) }

    val dueCount = remember(wrongNotes, today) {
        wrongNotes.count { it.nextReviewDate.isBlank() || it.nextReviewDate <= today }
    }
    val visibleNotes = remember(wrongNotes, filterDueOnly, today) {
        if (filterDueOnly) {
            wrongNotes.filter { it.nextReviewDate.isBlank() || it.nextReviewDate <= today }
        } else {
            wrongNotes
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(
                    text = "📒 오답 노트 (${wrongNotes.size})",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = TextDark
                )
                Text(
                    text = "🎓 누적 정복 졸업: ${masteredCount}문제",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = AccentEmerald
                )
            }
            OutlinedButton(
                onClick = onBack,
                shape = RoundedCornerShape(12.dp),
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
            ) {
                Text("← 홈으로", fontSize = 12.sp, fontWeight = FontWeight.Bold)
            }
        }

        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = "틀린 문제를 1일 · 3일 · 7일 간격으로 3번 복습하면 완전 정복하고 보상을 받아요!",
            fontSize = 12.sp,
            color = TextMuted
        )
        Spacer(modifier = Modifier.height(10.dp))

        // Filter row
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            item {
                val active = !filterDueOnly
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(12.dp))
                        .background(if (active) PrimaryIndigo else Color.White)
                        .border(1.dp, if (active) PrimaryIndigo else Color(0xFFE2E8F0), RoundedCornerShape(12.dp))
                        .clickable { filterDueOnly = false }
                        .padding(horizontal = 12.dp, vertical = 7.dp)
                ) {
                    Text(
                        text = "전체 오답 (${wrongNotes.size})",
                        color = if (active) Color.White else TextDark,
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp
                    )
                }
            }
            item {
                val active = filterDueOnly
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(12.dp))
                        .background(if (active) SecondaryAmber else Color.White)
                        .border(1.dp, if (active) SecondaryAmber else Color(0xFFE2E8F0), RoundedCornerShape(12.dp))
                        .clickable { filterDueOnly = true }
                        .padding(horizontal = 12.dp, vertical = 7.dp)
                ) {
                    Text(
                        text = "⏰ 오늘 복습 추천 ($dueCount)",
                        color = if (active) Color.White else TextDark,
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp
                    )
                }
            }
        }

        if (feedbackBanner.isNotEmpty()) {
            Spacer(modifier = Modifier.height(8.dp))
            Card(
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (feedbackPositive) Color(0xFFECFDF5) else Color(0xFFFFF1F2)
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = feedbackBanner,
                    color = if (feedbackPositive) AccentEmerald else DangerRose,
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.sp,
                    modifier = Modifier.padding(12.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        if (visibleNotes.isEmpty()) {
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = if (wrongNotes.isEmpty()) "🎉 오답 노트가 깨끗해요!" else "✅ 오늘 복습할 문제를 모두 마쳤어요!",
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 16.sp,
                        color = AccentEmerald
                    )
                    Text(
                        text = "전투에서 틀린 문제가 생기면 이곳에 자동으로 저장되어 복습할 수 있어요.",
                        fontSize = 12.sp,
                        color = TextMuted
                    )
                }
            }
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(10.dp),
                contentPadding = PaddingValues(bottom = 28.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(visibleNotes, key = { it.id }) { entry ->
                    val subject = LearningSubject.fromId(entry.subjectId)
                    val isDue = entry.nextReviewDate.isBlank() || entry.nextReviewDate <= today
                    val isReviewing = activeReviewEntryId == entry.id

                    Card(
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "${subject.emoji} ${subject.displayName} · ${entry.grade}학년",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = PrimaryIndigo
                                )
                                Text(
                                    text = if (isDue) "⏰ 오늘 복습!" else "📅 ${entry.nextReviewDate}",
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isDue) SecondaryAmber else TextMuted
                                )
                            }

                            // 정복 진척 배지 (1/3 · 2/3 · 3/3)
                            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                val stages = listOf(
                                    1 to "🌱 1/3 (1일)",
                                    2 to "🔥 2/3 (3일)",
                                    3 to "👑 3/3 (정복)"
                                )
                                stages.forEach { (step, label) ->
                                    val reached = entry.reviewCount >= step
                                    Box(
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(8.dp))
                                            .background(if (reached) Color(0xFFECFDF5) else Color(0xFFF1F5F9))
                                            .border(
                                                1.dp,
                                                if (reached) AccentEmerald else Color(0xFFE2E8F0),
                                                RoundedCornerShape(8.dp)
                                            )
                                            .padding(horizontal = 7.dp, vertical = 3.dp)
                                    ) {
                                        Text(
                                            text = if (reached) "$label ✓" else label,
                                            fontSize = 10.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = if (reached) AccentEmerald else TextMuted
                                        )
                                    }
                                }
                            }

                            Text(
                                text = entry.question,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = TextDark
                            )

                            Text(
                                text = "내가 고른 오답: ${entry.userWrongAnswer}",
                                fontSize = 11.sp,
                                color = DangerRose,
                                fontWeight = FontWeight.SemiBold
                            )

                            if (isReviewing) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(Color(0xFFEEF2FF))
                                        .padding(10.dp)
                                ) {
                                    Text(
                                        text = "💡 힌트·해설: ${entry.hint}",
                                        fontSize = 12.sp,
                                        color = PrimaryIndigo,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                }
                                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                    entry.choices.forEach { choice ->
                                        OutlinedButton(
                                            onClick = {
                                                val (ok, msg) = onSubmitReview(entry.id, choice)
                                                feedbackPositive = ok
                                                feedbackBanner = msg
                                                if (ok) activeReviewEntryId = null
                                            },
                                            shape = RoundedCornerShape(10.dp),
                                            modifier = Modifier.fillMaxWidth()
                                        ) {
                                            Text(choice, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                                        }
                                    }
                                }
                            } else {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Button(
                                        onClick = { activeReviewEntryId = entry.id },
                                        shape = RoundedCornerShape(10.dp),
                                        colors = ButtonDefaults.buttonColors(containerColor = PrimaryIndigo),
                                        modifier = Modifier.weight(1f)
                                    ) {
                                        Text("📝 다시 풀기 (+10G)", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                                    }
                                    OutlinedButton(
                                        onClick = { onDeleteEntry(entry.id) },
                                        shape = RoundedCornerShape(10.dp)
                                    ) {
                                        Text("삭제", fontSize = 11.sp, color = TextMuted)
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
