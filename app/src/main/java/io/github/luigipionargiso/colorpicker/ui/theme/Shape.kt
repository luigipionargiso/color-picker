package io.github.luigipionargiso.colorpicker.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

internal val AppShapes = Shapes(
    extraSmall = RoundedCornerShape(4.dp),
    small = RoundedCornerShape(8.dp), // Chips
    medium = RoundedCornerShape(16.dp), // Cards (Material's default for them)
    large = RoundedCornerShape(20.dp), // Large cards, e.g. the Picker's two color cards
    extraLarge = RoundedCornerShape(28.dp) // Sheets and dialogs
)
