package com.himphen.playground.developeroptionstoggle.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val ColorOnDark = androidx.compose.ui.graphics.Color(0xFFE7EEF7)
private val ColorOutline = androidx.compose.ui.graphics.Color(0xFF8B9AAA)

private val DarkColorScheme = darkColorScheme(
    primary = ElectricBlue,
    onPrimary = OnElectricBlue,
    primaryContainer = ElectricBlueContainer,
    onPrimaryContainer = ElectricBlue,
    secondary = MistBlue,
    onSecondary = ColorOnDark,
    secondaryContainer = NightSurfaceVariant,
    onSecondaryContainer = MistBlue,
    tertiary = MintAccent,
    onTertiary = ColorOnDark,
    tertiaryContainer = MintContainer,
    onTertiaryContainer = OnMintContainer,
    background = NightBackground,
    onBackground = ColorOnDark,
    surface = NightSurface,
    onSurface = ColorOnDark,
    surfaceVariant = NightSurfaceVariant,
    onSurfaceVariant = MistBlue,
    outline = ColorOutline,
    error = ErrorContainer,
    onError = OnErrorContainer,
    errorContainer = ErrorContainer,
    onErrorContainer = OnErrorContainer
)

@Composable
fun DeveloperOptionsToggleTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = DarkColorScheme,
        typography = Typography,
        content = content
    )
}
