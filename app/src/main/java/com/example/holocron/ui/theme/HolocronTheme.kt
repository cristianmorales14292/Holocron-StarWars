package com.example.holocron.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val GalaxyColors = darkColorScheme(
    primary = Color(0xFFE5C453),
    onPrimary = Color(0xFF171717),
    secondary = Color(0xFF9BA7B4),
    tertiary = Color(0xFFFFD95A),
    background = Color(0xFF10131A),
    surface = Color(0xFF1B202A),
    onBackground = Color(0xFFF4F1E8),
    onSurface = Color(0xFFF4F1E8)
)

@Composable
fun HolocronTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = GalaxyColors, content = content)
}
