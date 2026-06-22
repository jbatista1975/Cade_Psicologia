package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = ClinicPrimary,
    onPrimary = ClinicOnPrimary,
    primaryContainer = ClinicPrimary,
    onPrimaryContainer = ClinicOnPrimary,
    secondary = ClinicSecondary,
    onSecondary = ClinicOnSecondary,
    secondaryContainer = ClinicSecondaryContainer,
    onSecondaryContainer = ClinicOnSecondaryContainer,
    tertiary = ClinicTertiary,
    onTertiary = ClinicOnTertiary,
    tertiaryContainer = ClinicTertiaryContainer,
    onTertiaryContainer = ClinicOnTertiaryContainer,
    error = ClinicError,
    onError = ClinicOnError,
    errorContainer = ClinicErrorContainer,
    onErrorContainer = ClinicOnErrorContainer,
    background = ClinicOnBackground,
    onBackground = ClinicBackground,
    surface = ClinicOnBackground,
    onSurface = ClinicBackground,
    surfaceVariant = ClinicOnSurfaceVariant,
    onSurfaceVariant = ClinicSurfaceVariant,
    outline = ClinicOutline
)

private val LightColorScheme = lightColorScheme(
    primary = ClinicPrimary,
    onPrimary = ClinicOnPrimary,
    primaryContainer = ClinicPrimaryContainer,
    onPrimaryContainer = ClinicOnPrimaryContainer,
    secondary = ClinicSecondary,
    onSecondary = ClinicOnSecondary,
    secondaryContainer = ClinicSecondaryContainer,
    onSecondaryContainer = ClinicOnSecondaryContainer,
    tertiary = ClinicTertiary,
    onTertiary = ClinicOnTertiary,
    tertiaryContainer = ClinicTertiaryContainer,
    onTertiaryContainer = ClinicOnTertiaryContainer,
    error = ClinicError,
    onError = ClinicOnError,
    errorContainer = ClinicErrorContainer,
    onErrorContainer = ClinicOnErrorContainer,
    background = ClinicBackground,
    onBackground = ClinicOnBackground,
    surface = ClinicSurface,
    onSurface = ClinicOnSurface,
    surfaceVariant = ClinicSurfaceVariant,
    onSurfaceVariant = ClinicOnSurfaceVariant,
    outline = ClinicOutline
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Desabilitado por padrão para preservar as cores da marca Clinical Clarity
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
