package com.mathmonsterrpg.app.ui.screens

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mathmonsterrpg.app.model.PlayerProgress
import com.mathmonsterrpg.app.ui.components.HeroAvatar
import kotlinx.coroutines.delay

private val SPLASH_BG_COLORS = listOf(
    Color(0xFF1E1B4B),
    Color(0xFF3730A3),
    Color(0xFF4F46E5),
    Color(0xFF6366F1)
)
private val SPLASH_STAR_POSITIONS = listOf(
    0.12f to 0.10f, 0.85f to 0.14f, 0.25f to 0.22f,
    0.76f to 0.26f, 0.10f to 0.42f, 0.90f to 0.46f,
    0.18f to 0.68f, 0.82f to 0.72f, 0.30f to 0.86f,
    0.72f to 0.88f, 0.50f to 0.08f, 0.62f to 0.18f
)

@Composable
fun SplashLoadingScreen(
    progress: PlayerProgress,
    onFinished: () -> Unit
) {
    val loadProgress = remember { Animatable(0f) }
    val contentAlpha = remember { Animatable(0f) }
    val heroPopScale = remember { Animatable(0.7f) }

    val infiniteTransition = rememberInfiniteTransition(label = "splash_stars")
    val starPulse by infiniteTransition.animateFloat(
        initialValue = 0.35f,
        targetValue = 1.0f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 800, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "star_pulse"
    )

    LaunchedEffect(Unit) {
        contentAlpha.animateTo(1f, tween(320))
        heroPopScale.animateTo(1.06f, tween(350, easing = FastOutSlowInEasing))
        heroPopScale.animateTo(1.0f, tween(180))
        loadProgress.animateTo(0.38f, tween(450, easing = FastOutSlowInEasing))
        loadProgress.animateTo(0.76f, tween(520, easing = FastOutSlowInEasing))
        loadProgress.animateTo(1.0f, tween(480, easing = FastOutSlowInEasing))
        delay(220L)
        onFinished()
    }

    val pct = (loadProgress.value * 100).toInt().coerceIn(0, 100)
    val statusText = when {
        pct < 30 -> "📚 12과목 초등 커리큘럼 문제집 펼치는 중..."
        pct < 65 -> "🐾 귀여운 영웅 친구들과 몬스터 깨우는 중..."
        pct < 92 -> "✨ 반짝이는 장비와 미니게임 준비 완료!"
        else -> "🚀 모험을 시작할 준비가 되었어요!"
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(colors = SPLASH_BG_COLORS))
    ) {
        // Twinkling cosmic background stars (zero per-frame list allocations)
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            SPLASH_STAR_POSITIONS.forEachIndexed { idx, (rx, ry) ->
                val alpha = if (idx % 2 == 0) starPulse else (1.35f - starPulse).coerceIn(0.25f, 1f)
                drawCircle(
                    color = (if (idx % 3 == 0) Color(0xFFFDE047) else Color.White).copy(alpha = alpha * 0.85f),
                    radius = if (idx % 3 == 0) 6f else 4f,
                    center = Offset(w * rx, h * ry)
                )
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .alpha(contentAlpha.value)
                .padding(horizontal = 28.dp, vertical = 48.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Glowing badge frame around live hero avatar
            Box(
                modifier = Modifier
                    .size(164.dp)
                    .scale(heroPopScale.value)
                    .clip(CircleShape)
                    .background(
                        Brush.radialGradient(
                            colors = listOf(
                                Color(0xFFFACC15).copy(alpha = 0.45f),
                                Color(0xFF818CF8).copy(alpha = 0.28f),
                                Color.Transparent
                            )
                        )
                    )
                    .border(3.dp, Color(0xFFFDE047).copy(alpha = 0.85f), CircleShape),
                contentAlignment = Alignment.Center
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
                    size = 128.dp
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "⚔️ 에듀몬스터",
                color = Color.White,
                fontSize = 30.sp,
                fontWeight = FontWeight.ExtraBold,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "12과목 공부하고 몬스터를 물리치는 나만의 영웅!",
                color = Color(0xFFE0E7FF),
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(36.dp))

            // Loading progress card
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(20.dp))
                    .background(Color.White.copy(alpha = 0.14f))
                    .border(1.dp, Color.White.copy(alpha = 0.28f), RoundedCornerShape(20.dp))
                    .padding(horizontal = 20.dp, vertical = 18.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = statusText,
                    color = Color(0xFFFEF08A),
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(12.dp))
                LinearProgressIndicator(
                    progress = { loadProgress.value },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(12.dp)
                        .clip(RoundedCornerShape(6.dp)),
                    color = Color(0xFFFACC15),
                    trackColor = Color.White.copy(alpha = 0.22f)
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "로딩 중... $pct%",
                    color = Color.White,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.ExtraBold
                )
            }
        }
    }
}
