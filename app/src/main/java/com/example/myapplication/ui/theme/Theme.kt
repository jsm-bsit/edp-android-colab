package com.example.myapplication.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val BlackYellowColorScheme = darkColorScheme(
    primary = Color(0xFFFFD700), // Gold/Yellow
    onPrimary = Color.Black,
    background = Color(0xFF000000), // Pure Black
    onBackground = Color(0xFFFFD700),
    surface = Color(0xFF121212), // Dark Grey
    onSurface = Color(0xFFFFD700),
    secondary = Color(0xFFFFD700),
    onSecondary = Color.Black
)

@Composable
fun MyApplicationTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = BlackYellowColorScheme,
        typography = Typography,
        content = content
    )
}
