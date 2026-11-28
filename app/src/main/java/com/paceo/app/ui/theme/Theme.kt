package com.paceo.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val PaceoDarkScheme = darkColorScheme(
    primary = PaceoColors.Orange,
    onPrimary = Color.White,
    background = PaceoColors.Background,
    onBackground = PaceoColors.TextPrimary,
    surface = PaceoColors.Surface,
    onSurface = PaceoColors.TextPrimary,
)

@Composable
fun PaceoTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = PaceoDarkScheme,
        typography = PaceoTypography,
        content = content,
    )
}
