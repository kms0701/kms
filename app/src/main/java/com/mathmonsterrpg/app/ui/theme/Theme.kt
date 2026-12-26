package com.mathmonsterrpg.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val PrimaryIndigo = Color(0xFF4F46E5)
val SecondaryAmber = Color(0xFFF59E0B)
val AccentEmerald = Color(0xFF10B981)
val DangerRose = Color(0xFFEF4444)
val NightSkyTop = Color(0xFF2B2D5C)
val NightSkyBottom = Color(0xFF1B1D3B)
val CardLight = Color(0xFFFFFFFF)
val SurfaceBg = Color(0xFFF3F6FF)
val TextDark = Color(0xFF1E293B)
val TextMuted = Color(0xFF64748B)

private val LightColors = lightColorScheme(
    primary = PrimaryIndigo,
    onPrimary = Color.White,
    secondary = SecondaryAmber,
    onSecondary = Color.White,
    tertiary = AccentEmerald,
    background = SurfaceBg,
    onBackground = TextDark,
    surface = CardLight,
    onSurface = TextDark,
    error = DangerRose
)

@Composable
fun MathMonsterTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColors,
        content = content
    )
}
