package com.example.morsecode.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = MorseYellow,
    onPrimary = MorseDark,
    primaryContainer = MorseDarkCard,
    onPrimaryContainer = MorseYellow,
    secondary = MorseOrange,
    onSecondary = MorseDark,
    secondaryContainer = MorseDarkCard,
    onSecondaryContainer = MorseAmber,
    background = MorseDark,
    onBackground = MorseWhite,
    surface = MorseDarkSurface,
    onSurface = MorseWhite,
    surfaceVariant = MorseDarkCard,
    onSurfaceVariant = MorseAmber,
    error = MorseRed,
    onError = MorseWhite
)

@Composable
fun MorseCodeTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = DarkColorScheme,
        typography = Typography,
        content = content
    )
}
