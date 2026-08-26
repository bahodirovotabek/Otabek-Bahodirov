package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val LightColorScheme = lightColorScheme(
    primary = UzbekPrimaryLight,
    onPrimary = UzbekOnPrimaryLight,
    primaryContainer = UzbekPrimaryContainerLight,
    onPrimaryContainer = UzbekOnPrimaryContainerLight,
    secondary = UzbekSecondaryLight,
    onSecondary = UzbekOnSecondaryLight,
    secondaryContainer = UzbekSecondaryContainerLight,
    onSecondaryContainer = UzbekOnSecondaryContainerLight,
    tertiary = UzbekTertiaryLight,
    onTertiary = UzbekOnTertiaryLight,
    tertiaryContainer = UzbekTertiaryContainerLight,
    onTertiaryContainer = UzbekOnTertiaryContainerLight,
    background = UzbekBackgroundLight,
    onBackground = UzbekOnBackgroundLight,
    surface = UzbekSurfaceLight,
    onSurface = UzbekOnSurfaceLight,
    surfaceVariant = UzbekSurfaceVariantLight,
    onSurfaceVariant = UzbekOnSurfaceVariantLight
)

private val DarkColorScheme = darkColorScheme(
    primary = UzbekPrimaryDark,
    onPrimary = UzbekOnPrimaryDark,
    primaryContainer = UzbekPrimaryContainerDark,
    onPrimaryContainer = UzbekOnPrimaryContainerDark,
    secondary = UzbekSecondaryDark,
    onSecondary = UzbekOnSecondaryDark,
    secondaryContainer = UzbekSecondaryContainerDark,
    onSecondaryContainer = UzbekOnSecondaryContainerDark,
    tertiary = UzbekTertiaryDark,
    onTertiary = UzbekOnTertiaryDark,
    tertiaryContainer = UzbekTertiaryContainerDark,
    onTertiaryContainer = UzbekOnTertiaryContainerDark,
    background = UzbekBackgroundDark,
    onBackground = UzbekOnBackgroundDark,
    surface = UzbekSurfaceDark,
    onSurface = UzbekOnSurfaceDark,
    surfaceVariant = UzbekSurfaceVariantDark,
    onSurfaceVariant = UzbekOnSurfaceVariantDark
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false, // Keep consistent branding
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
