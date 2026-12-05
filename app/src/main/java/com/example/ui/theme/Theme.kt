package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val LightColorScheme = lightColorScheme(
    primary = HerbalGreenPrimary,
    onPrimary = OnHerbalGreen,
    primaryContainer = HerbalGreenContainer,
    onPrimaryContainer = OnHerbalGreenContainer,
    secondary = SageSecondary,
    onSecondary = OnSageSecondary,
    secondaryContainer = SageContainer,
    onSecondaryContainer = OnSageContainer,
    tertiary = TurmericTertiary,
    onTertiary = OnTurmericTertiary,
    tertiaryContainer = TurmericContainer,
    onTertiaryContainer = OnTurmericContainer,
    background = EarthyCreamBackground,
    onBackground = OnEarthyCream,
    surface = EarthyCreamSurface,
    onSurface = OnEarthyCream,
    surfaceVariant = EarthyCreamSurfaceContainer,
    onSurfaceVariant = OnEarthySurfaceVariant,
    surfaceContainerLowest = EarthyCreamBackground,
    surfaceContainerLow = EarthyCreamSurfaceLow,
    surfaceContainer = EarthyCreamSurfaceContainer,
    surfaceContainerHigh = EarthyCreamSurfaceHigh,
    outline = EarthyOutline,
    outlineVariant = EarthyOutlineVariant,
    error = ErrorTerracotta,
    onError = OnErrorTerracotta,
    errorContainer = ErrorContainerLight,
    onErrorContainer = OnErrorContainerLight
)

private val DarkColorScheme = darkColorScheme(
    primary = DarkHerbalPrimary,
    onPrimary = DarkOnHerbalPrimary,
    primaryContainer = DarkHerbalContainer,
    onPrimaryContainer = DarkOnHerbalContainer,
    secondary = DarkSageSecondary,
    onSecondary = DarkOnSageSecondary,
    secondaryContainer = DarkSageContainer,
    onSecondaryContainer = DarkOnSageContainer,
    tertiary = DarkTurmericTertiary,
    onTertiary = DarkOnTurmericTertiary,
    tertiaryContainer = DarkTurmericContainer,
    onTertiaryContainer = DarkOnTurmericContainer,
    background = DarkForestBackground,
    onBackground = DarkOnForest,
    surface = DarkForestBackground,
    onSurface = DarkOnForest,
    surfaceVariant = DarkForestSurfaceContainer,
    onSurfaceVariant = DarkOnSurfaceVariant,
    surfaceContainerLowest = DarkForestBackground,
    surfaceContainerLow = DarkForestSurfaceLow,
    surfaceContainer = DarkForestSurfaceContainer,
    surfaceContainerHigh = DarkForestSurfaceHigh,
    outline = DarkOutline,
    outlineVariant = DarkOutline
)

val AppShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun AshtangaHridayamTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = AppTypography,
        shapes = AppShapes,
        content = content
    )
}
