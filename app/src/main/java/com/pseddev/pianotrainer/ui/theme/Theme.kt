package com.pseddev.pianotrainer.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val PianoTrainerColorScheme = darkColorScheme(
    primary = PrimaryColor,
    secondary = SecondaryColor,
    tertiary = AccentColor,
    background = DarkBackground,
    surface = SurfaceColor,
    onPrimary = OnBackground,
    onSecondary = OnBackground,
    onTertiary = OnBackground,
    onBackground = OnBackground,
    onSurface = OnSurface,
)

@Composable
fun PianoTrainerTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = PianoTrainerColorScheme,
        content = content,
    )
}
