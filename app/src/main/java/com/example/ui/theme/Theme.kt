package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val SorellaLightColorScheme = lightColorScheme(
    primary = CharcoalInk,
    onPrimary = WarmIvory,
    primaryContainer = SandWash,
    onPrimaryContainer = CharcoalInk,
    secondary = BronzeAccent,
    onSecondary = SoftCream,
    secondaryContainer = LinenTint,
    onSecondaryContainer = CharcoalInk,
    tertiary = SandAccent,
    onTertiary = CharcoalInk,
    background = WarmIvory,
    onBackground = CharcoalInk,
    surface = SoftCream,
    onSurface = CharcoalInk,
    surfaceVariant = LinenTint,
    onSurfaceVariant = MutedStone,
    outline = SandDivider,
    outlineVariant = SandWash,
    error = TerracottaError,
    onError = SoftCream,
    scrim = EspressoDeep
)

private val SorellaDarkColorScheme = darkColorScheme(
    primary = WarmIvory,
    onPrimary = CharcoalInk,
    primaryContainer = DarkSurfaceHigh,
    onPrimaryContainer = WarmIvory,
    secondary = LightSandAccent,
    onSecondary = EspressoDeep,
    secondaryContainer = DarkSurface,
    onSecondaryContainer = WarmIvory,
    tertiary = SandAccent,
    onTertiary = EspressoDeep,
    background = DarkObsidian,
    onBackground = WarmIvory,
    surface = DarkSurface,
    onSurface = WarmIvory,
    surfaceVariant = DarkSurfaceHigh,
    onSurfaceVariant = DarkMutedText,
    outline = DarkDivider,
    outlineVariant = DarkSurfaceHigh,
    error = TerracottaError,
    onError = SoftCream,
    scrim = EspressoDeep
)

// Refined architectural geometry: crisp subtle corners fitting a luxury atelier
val SorellaShapes = Shapes(
    extraSmall = RoundedCornerShape(2.dp),
    small = RoundedCornerShape(4.dp),
    medium = RoundedCornerShape(8.dp),
    large = RoundedCornerShape(14.dp),
    extraLarge = RoundedCornerShape(20.dp)
)

@Composable
fun SorellaKenyaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) SorellaDarkColorScheme else SorellaLightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = SorellaTypography,
        shapes = SorellaShapes,
        content = content
    )
}
