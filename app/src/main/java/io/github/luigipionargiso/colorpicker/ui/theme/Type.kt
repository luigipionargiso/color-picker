package io.github.luigipionargiso.colorpicker.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.ExperimentalTextApi
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontVariation
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import io.github.luigipionargiso.colorpicker.R

// Inter, bundled as one variable font: the same file draws every weight.
private val Inter = FontFamily(
    interFont(FontWeight.Normal),
    interFont(FontWeight.Medium),
    interFont(FontWeight.SemiBold),
    interFont(FontWeight.Bold)
)

@OptIn(ExperimentalTextApi::class) // Font variation settings are still experimental in Compose.
private fun interFont(weight: FontWeight) = Font(
    resId = R.font.inter,
    weight = weight,
    variationSettings = FontVariation.Settings(FontVariation.weight(weight.weight))
)

/** This style in Inter, keeping Material's size and line height. */
private fun TextStyle.inter(weight: FontWeight) =
    copy(fontFamily = Inter, fontWeight = weight, letterSpacing = 0.sp)

// Sizes and line heights are Material 3's defaults, which the wireframes also use.
internal val AppTypography = with(Typography()) {
    Typography(
        displayLarge = displayLarge.inter(FontWeight.SemiBold),
        displayMedium = displayMedium.inter(FontWeight.SemiBold),
        displaySmall = displaySmall.inter(FontWeight.SemiBold),
        headlineLarge = headlineLarge.inter(FontWeight.SemiBold),
        headlineMedium = headlineMedium.inter(FontWeight.SemiBold),
        headlineSmall = headlineSmall.inter(FontWeight.SemiBold),
        titleLarge = titleLarge.inter(FontWeight.SemiBold),
        titleMedium = titleMedium.inter(FontWeight.SemiBold),
        titleSmall = titleSmall.inter(FontWeight.SemiBold),
        bodyLarge = bodyLarge.inter(FontWeight.Normal),
        bodyMedium = bodyMedium.inter(FontWeight.Normal),
        bodySmall = bodySmall.inter(FontWeight.Normal),
        labelLarge = labelLarge.inter(FontWeight.Medium),
        labelMedium = labelMedium.inter(FontWeight.Medium),
        labelSmall = labelSmall.inter(FontWeight.Medium)
    )
}

/**
 * Style for HEX codes and other color values: `MaterialTheme.typography.value`.
 *
 * It uses tabular figures ("tnum"): every digit has the same width, so numbers line up in lists
 * and don't shift while they change.
 */
val Typography.value: TextStyle
    get() = labelLarge.copy(fontFeatureSettings = "tnum")
