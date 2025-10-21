package ru.petrovi4.rickandmortimobile.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val RickAndMortyDarkColorScheme = darkColorScheme(
    primary = SlimeGreen,
    onPrimary = SpaceBlack,
    primaryContainer = SlimeGreenDark,
    onPrimaryContainer = TextPrimary,

    secondary = PortalGreen,
    onSecondary = SpaceBlack,
    secondaryContainer = PortalGreenDark,
    onSecondaryContainer = TextPrimary,

    tertiary = MortyYellow,
    onTertiary = SpaceBlack,
    tertiaryContainer = DimensionPurple,
    onTertiaryContainer = TextPrimary,

    background = SpaceBlack,
    onBackground = TextPrimary,

    surface = SpaceDark,
    onSurface = TextPrimary,
    surfaceVariant = SpaceMedium,
    onSurfaceVariant = TextSecondary,

    error = ErrorRed,
    onError = TextPrimary,
    errorContainer = ErrorRed,
    onErrorContainer = TextPrimary,

    outline = SpaceLight,
    outlineVariant = SpaceMedium,
)

private val RickAndMortyLightColorScheme = lightColorScheme(
    primary = SlimeGreen,
    onPrimary = Color.White,
    primaryContainer = SlimeGreenLight,
    onPrimaryContainer = SpaceDark,

    secondary = PortalGreen,
    onSecondary = Color.White,
    secondaryContainer = PortalGreenDark,
    onSecondaryContainer = Color.White,

    tertiary = MortyYellow,
    onTertiary = SpaceDark,
    tertiaryContainer = MortyShirt,
    onTertiaryContainer = SpaceDark,

    background = SlimeGreenLight,
    onBackground = SpaceDark,

    surface = Color.White,
    onSurface = SpaceDark,
    surfaceVariant = RickLabCoat,
    onSurfaceVariant = TextTertiary,

    error = ErrorRed,
    onError = Color.White,
    errorContainer = ErrorRed,
    onErrorContainer = Color.White,

    outline = SpaceMedium,
    outlineVariant = SpaceLight,
)

@Composable
fun RickAndMortiMobileTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = when(darkTheme) {
        true -> RickAndMortyDarkColorScheme
        false -> RickAndMortyLightColorScheme
    }

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = 0xFF1F2F36.toInt()
            window.navigationBarColor = 0xFF1F2F36.toInt()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}