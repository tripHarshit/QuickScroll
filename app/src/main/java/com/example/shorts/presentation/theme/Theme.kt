package com.example.shorts.presentation.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

/**
 * App color scheme
 */
private val DarkColorScheme = darkColorScheme(
    primary = Color.White,
    onPrimary = Color.Black,
    surface = Color.Black,
    onSurface = Color.White
)

/**
 * App theme colors
 */
object ShortsColors {
    val LikeRed = Color(0xFFFF0050)
    val GradientRed = Color(0xFFFF6B6B)
    val SemiTransparentWhite = Color.White.copy(alpha = 0.1f)
    val SemiTransparentBlack = Color.Black.copy(alpha = 0.5f)
    val ProgressBackground = Color.White.copy(alpha = 0.3f)
}

/**
 * Main app theme
 */
@Composable
fun ShortsAppTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = DarkColorScheme,
        content = content
    )
}
