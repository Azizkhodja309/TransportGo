package com.azizkhodja.transportapp.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val AppDarkColorScheme = darkColorScheme(
    primary = AccentYellow,
    onPrimary = DarkNavy,
    primaryContainer = AccentSoft,
    onPrimaryContainer = DarkNavy,
    secondary = AccentSoft,
    onSecondary = DarkNavy,
    background = DarkNavy,
    onBackground = TextPrimary,
    surface = CardBlue,
    onSurface = TextPrimary,
    surfaceVariant = CardBlue,
    onSurfaceVariant = TextMuted,
    outline = TextMuted,
    error = Danger,
    onError = TextPrimary
)

private val AppLightColorScheme = lightColorScheme(
    primary = AccentYellow,
    onPrimary = DarkNavy,
    background = DarkNavy,
    onBackground = TextPrimary,
    surface = CardBlue,
    onSurface = TextPrimary,
    error = Danger
)

@Composable
fun TransportGoTheme(
    darkTheme: Boolean = true, // Dark theme asosiy
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) AppDarkColorScheme else AppLightColorScheme
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = DarkNavy.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = false
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = AppTypography,
        content = content
    )
}
