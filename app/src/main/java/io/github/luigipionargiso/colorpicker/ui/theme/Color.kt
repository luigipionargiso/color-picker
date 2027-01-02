package io.github.luigipionargiso.colorpicker.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

// The app's colors (docs/PRODUCT_SPEC.md §8): neutral greys and an ink accent, so that the picked
// colors are the only strong color on screen. Screens use the roles of MaterialTheme.colorScheme,
// never these values. Every role is set: a missing one would fall back to Material's purple.

// Accent: near-black ink in light mode, inverted in dark mode.
private val Ink = Color(0xFF1B1B1F)
private val InkInverted = Color(0xFFE4E4E9)

// Pure neutral greys (zero chroma), named by lightness from 0 (black) to 100 (white).
private val Grey0 = Color(0xFF000000)
private val Grey4 = Color(0xFF0D0D0D)
private val Grey6 = Color(0xFF121212)
private val Grey10 = Color(0xFF1B1B1B)
private val Grey11 = Color(0xFF1D1D1D)
private val Grey13 = Color(0xFF222222)
private val Grey18 = Color(0xFF2C2C2C)
private val Grey23 = Color(0xFF363636)
private val Grey25 = Color(0xFF3B3B3B)
private val Grey30 = Color(0xFF474747)
private val Grey50 = Color(0xFF767676)
private val Grey59 = Color(0xFF8E8E8E)
private val Grey79 = Color(0xFFC4C4C4)
private val Grey80 = Color(0xFFC6C6C6)
private val Grey87 = Color(0xFFDADADA)
private val Grey89 = Color(0xFFE0E0E0)
private val Grey91 = Color(0xFFE5E5E5)
private val Grey92 = Color(0xFFE6E6E6)
private val Grey94 = Color(0xFFEDEDED)
private val Grey96 = Color(0xFFF3F3F3)
private val Grey98 = Color(0xFFFAFAFA)
private val Grey100 = Color(0xFFFFFFFF)

// Errors are the one role with a color of its own (Material 3's default reds).
private val Red10 = Color(0xFF410E0B)
private val Red20 = Color(0xFF601410)
private val Red30 = Color(0xFF8C1D18)
private val Red40 = Color(0xFFB3261E)
private val Red80 = Color(0xFFF2B8B5)
private val Red90 = Color(0xFFF9DEDC)

internal val LightColorScheme = lightColorScheme(
    primary = Ink,
    onPrimary = Grey100,
    primaryContainer = Ink,
    onPrimaryContainer = Grey100,
    inversePrimary = InkInverted,
    secondary = Grey30,
    onSecondary = Grey100,
    secondaryContainer = Grey92,
    onSecondaryContainer = Grey10,
    tertiary = Grey30,
    onTertiary = Grey100,
    tertiaryContainer = Grey92,
    onTertiaryContainer = Grey10,
    background = Grey98,
    onBackground = Grey10,
    surface = Grey98,
    onSurface = Grey10,
    surfaceVariant = Grey92,
    onSurfaceVariant = Grey30,
    surfaceTint = Ink,
    inverseSurface = Grey18,
    inverseOnSurface = Grey91,
    error = Red40,
    onError = Grey100,
    errorContainer = Red90,
    onErrorContainer = Red10,
    outline = Grey50,
    outlineVariant = Grey80,
    scrim = Grey0,
    surfaceBright = Grey98,
    surfaceDim = Grey87,
    surfaceContainerLowest = Grey100,
    surfaceContainerLow = Grey96,
    surfaceContainer = Grey94,
    surfaceContainerHigh = Grey92,
    surfaceContainerHighest = Grey89,
    primaryFixed = InkInverted,
    primaryFixedDim = Grey80,
    onPrimaryFixed = Ink,
    onPrimaryFixedVariant = Grey30,
    secondaryFixed = Grey92,
    secondaryFixedDim = Grey80,
    onSecondaryFixed = Grey10,
    onSecondaryFixedVariant = Grey30,
    tertiaryFixed = Grey92,
    tertiaryFixedDim = Grey80,
    onTertiaryFixed = Grey10,
    onTertiaryFixedVariant = Grey30
)

internal val DarkColorScheme = darkColorScheme(
    primary = InkInverted,
    onPrimary = Ink,
    primaryContainer = InkInverted,
    onPrimaryContainer = Ink,
    inversePrimary = Ink,
    secondary = Grey79,
    onSecondary = Ink,
    secondaryContainer = Grey18,
    onSecondaryContainer = Grey91,
    tertiary = Grey79,
    onTertiary = Ink,
    tertiaryContainer = Grey18,
    onTertiaryContainer = Grey91,
    background = Grey6,
    onBackground = Grey91,
    surface = Grey6,
    onSurface = Grey91,
    surfaceVariant = Grey18,
    onSurfaceVariant = Grey79,
    surfaceTint = InkInverted,
    inverseSurface = Grey91,
    inverseOnSurface = Grey10,
    error = Red80,
    onError = Red20,
    errorContainer = Red30,
    onErrorContainer = Red90,
    outline = Grey59,
    outlineVariant = Grey30,
    scrim = Grey0,
    surfaceBright = Grey25,
    surfaceDim = Grey6,
    surfaceContainerLowest = Grey4,
    surfaceContainerLow = Grey11,
    surfaceContainer = Grey13,
    surfaceContainerHigh = Grey18,
    surfaceContainerHighest = Grey23,
    // "Fixed" roles are the same in both themes by definition.
    primaryFixed = InkInverted,
    primaryFixedDim = Grey80,
    onPrimaryFixed = Ink,
    onPrimaryFixedVariant = Grey30,
    secondaryFixed = Grey92,
    secondaryFixedDim = Grey80,
    onSecondaryFixed = Grey10,
    onSecondaryFixedVariant = Grey30,
    tertiaryFixed = Grey92,
    tertiaryFixedDim = Grey80,
    onTertiaryFixed = Grey10,
    onTertiaryFixedVariant = Grey30
)
