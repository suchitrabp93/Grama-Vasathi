package com.example.grama_vasathi.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val LightColorScheme = lightColorScheme(
    primary = LightPrimary,
    onPrimary = LightOnPrimary,
    secondary = LightSecondary,
    onSecondary = LightOnPrimary,
    tertiary = LightTertiary,
    onTertiary = LightOnPrimary,
    background = LightBackground,
    onBackground = LightOnBackground,
    surface = LightSurface,
    onSurface = LightOnSurface,
    surfaceVariant = LightSurfaceVariant,
    onSurfaceVariant = LightOnSurface,
    outline = LightOutline,
    error = LightError,
    onError = LightOnPrimary,
    surfaceContainer = LightSurface,
    surfaceContainerHigh = LightSurfaceVariant,
    surfaceContainerLow = LightBackground
)

private val DarkColorScheme = darkColorScheme(
    primary = DarkPrimary,
    onPrimary = DarkOnPrimary,
    secondary = DarkSecondary,
    onSecondary = DarkOnPrimary,
    tertiary = DarkTertiary,
    onTertiary = DarkOnPrimary,
    background = DarkBackground,
    onBackground = DarkOnBackground,
    surface = DarkSurface,
    onSurface = DarkOnSurface,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = DarkOnSurface,
    outline = DarkOutline,
    error = DarkError,
    onError = DarkOnPrimary,
    surfaceContainer = DarkSurface,
    surfaceContainerHigh = DarkSurfaceVariant,
    surfaceContainerLow = DarkBackground
)

/** Extra colors not in Material3 color scheme */
data class ExtendedColors(
    val scoreGold: Color,
    val scoreAmber: Color,
    val scoreGreen: Color,
    val scoreRed: Color,
    val cardElevation: Float
)

val LocalExtendedColors = staticCompositionLocalOf {
    ExtendedColors(
        scoreGold = ScoreGoldLight,
        scoreAmber = ScoreAmberLight,
        scoreGreen = ScoreGreen,
        scoreRed = ScoreRed,
        cardElevation = 3f
    )
}

@Composable
fun GramaVasathiTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val extendedColors = if (darkTheme) {
        ExtendedColors(
            scoreGold = ScoreGoldDark,
            scoreAmber = ScoreAmberDark,
            scoreGreen = ScoreGreenDark,
            scoreRed = ScoreRedDark,
            cardElevation = 6f
        )
    } else {
        ExtendedColors(
            scoreGold = ScoreGoldLight,
            scoreAmber = ScoreAmberLight,
            scoreGreen = ScoreGreen,
            scoreRed = ScoreRed,
            cardElevation = 3f
        )
    }

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.background.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    androidx.compose.runtime.CompositionLocalProvider(
        LocalExtendedColors provides extendedColors
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            content = content
        )
    }
}

object GramaVasathiThemeExtended {
    val colors: ExtendedColors
        @Composable
        get() = LocalExtendedColors.current
}