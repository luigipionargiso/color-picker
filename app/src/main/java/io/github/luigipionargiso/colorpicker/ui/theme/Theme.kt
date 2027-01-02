package io.github.luigipionargiso.colorpicker.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable

/**
 * The app's theme: colors, typography and shapes for everything inside [content].
 *
 * It follows the system's light or dark mode. Dynamic color (from the wallpaper) is left out on
 * purpose: it would tint the surfaces next to the picked colors.
 */
@Composable
fun ColorPickerTheme(darkTheme: Boolean = isSystemInDarkTheme(), content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme,
        typography = AppTypography,
        shapes = AppShapes,
        content = content
    )
}
