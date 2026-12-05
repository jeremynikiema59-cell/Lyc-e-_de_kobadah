package com.example.suividepenses.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val GreenPrimary = Color(0xFF2E7D32)
private val GreenSecondary = Color(0xFF66BB6A)
private val GreenContainer = Color(0xFFB9F6CA)

private val LightColors = lightColorScheme(
    primary = GreenPrimary,
    secondary = GreenSecondary,
    primaryContainer = GreenContainer,
    tertiary = Color(0xFF00897B)
)

private val DarkColors = darkColorScheme(
    primary = GreenSecondary,
    secondary = Color(0xFFA5D6A7),
    primaryContainer = Color(0xFF1B5E20)
)

@Composable
fun SuiviDepensesTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        content = content
    )
}
