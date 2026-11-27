package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

private val LightColorScheme = lightColorScheme(
    primary = PetrolPrimary,
    onPrimary = Color.White,
    primaryContainer = PetrolContainer,
    onPrimaryContainer = OnPetrolContainer,
    secondary = CoralSecondary,
    onSecondary = Color.White,
    secondaryContainer = CoralContainer,
    onSecondaryContainer = OnCoralContainer,
    tertiary = EmeraldTertiary,
    onTertiary = Color.White,
    tertiaryContainer = EmeraldContainer,
    onTertiaryContainer = OnEmeraldContainer,
    background = PorcelainBackground,
    onBackground = InkText,
    surface = CrispWhiteCard,
    onSurface = InkText,
    surfaceVariant = PorcelainSurfaceHigh,
    onSurfaceVariant = MutedSlateText,
    surfaceContainerLowest = CrispWhiteCard,
    surfaceContainerLow = PorcelainSurfaceLow,
    surfaceContainer = PorcelainSurface,
    surfaceContainerHigh = PorcelainSurfaceHigh,
    surfaceContainerHighest = PorcelainSurfaceHighest,
    outline = SlateOutline,
    outlineVariant = SlateOutlineVariant
)

private val DarkColorScheme = darkColorScheme(
    primary = PetrolPrimaryDark,
    onPrimary = Color(0xFF052230),
    primaryContainer = PetrolContainerDark,
    onPrimaryContainer = OnPetrolContainerDark,
    secondary = CoralSecondaryDark,
    onSecondary = Color(0xFF4D0A04),
    secondaryContainer = CoralContainerDark,
    onSecondaryContainer = OnCoralContainerDark,
    tertiary = EmeraldTertiaryDark,
    onTertiary = Color(0xFF04291B),
    tertiaryContainer = EmeraldContainerDark,
    onTertiaryContainer = OnEmeraldContainerDark,
    background = DarkPetrolBackground,
    onBackground = IceOnDark,
    surface = DarkPetrolSurface,
    onSurface = IceOnDark,
    surfaceVariant = DarkPetrolSurfaceHigh,
    onSurfaceVariant = MutedIceOnDark,
    surfaceContainerLowest = DarkPetrolBackground,
    surfaceContainerLow = DarkPetrolSurfaceLow,
    surfaceContainer = DarkPetrolSurface,
    surfaceContainerHigh = DarkPetrolSurfaceHigh,
    surfaceContainerHighest = DarkPetrolSurfaceHighest,
    outline = DarkSlateOutline,
    outlineVariant = DarkPetrolSurfaceHigh
)

val AmorShapes = Shapes(
    small = RoundedCornerShape(14.dp),
    medium = RoundedCornerShape(20.dp),
    large = RoundedCornerShape(26.dp),
    extraLarge = RoundedCornerShape(32.dp)
)

@Composable
fun AmorNoCoracaoTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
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
        typography = AmorTypography,
        shapes = AmorShapes,
        content = content
    )
}
