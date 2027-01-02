package io.github.luigipionargiso.colorpicker.ui.theme

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp

// The theme at a glance, in light and dark. Only for Android Studio's preview pane.

@PreviewLightDark
@Composable
private fun ColorsPreview() {
    PreviewPage {
        with(MaterialTheme.colorScheme) {
            ColorRow("primary", primary, onPrimary)
            ColorRow("secondaryContainer", secondaryContainer, onSecondaryContainer)
            ColorRow("surface", surface, onSurface)
            ColorRow("surface, secondary text", surface, onSurfaceVariant)
            ColorRow("surfaceContainerLow", surfaceContainerLow, onSurface)
            ColorRow("surfaceContainer", surfaceContainer, onSurface)
            ColorRow("surfaceContainerHigh", surfaceContainerHigh, onSurface)
            ColorRow("inverseSurface", inverseSurface, inverseOnSurface)
            ColorRow("error", error, onError)
            ColorRow("outline", surface, onSurface, border = outline)
            ColorRow("outlineVariant", surface, onSurface, border = outlineVariant)
        }
    }
}

@PreviewLightDark
@Composable
private fun TypographyPreview() {
    PreviewPage {
        with(MaterialTheme.typography) {
            Text("Headline small", style = headlineSmall)
            Text("Title large", style = titleLarge)
            Text("Title medium", style = titleMedium)
            Text("Body large", style = bodyLarge)
            Text("Body medium", style = bodyMedium)
            Text("Body small", style = bodySmall)
            Text("Label large", style = labelLarge)
            Text("Label medium", style = labelMedium)
            Text("Value: digits line up", style = value)
            Text("111, 111, 111", style = value)
            Text("888, 888, 888", style = value)
        }
    }
}

@PreviewLightDark
@Composable
private fun ShapesPreview() {
    PreviewPage {
        with(MaterialTheme.shapes) {
            ShapeRow("small: chips", small)
            ShapeRow("medium: cards", medium)
            ShapeRow("large: large cards", large)
            ShapeRow("extraLarge: sheets", extraLarge)
        }
    }
}

@Composable
private fun PreviewPage(content: @Composable () -> Unit) {
    ColorPickerTheme {
        Surface {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                content()
            }
        }
    }
}

@Composable
private fun ColorRow(
    name: String,
    color: Color,
    contentColor: Color,
    border: Color = Color.Transparent
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = color,
        contentColor = contentColor,
        shape = MaterialTheme.shapes.small,
        border = BorderStroke(1.dp, border)
    ) {
        Text(name, modifier = Modifier.padding(12.dp), style = MaterialTheme.typography.bodyMedium)
    }
}

@Composable
private fun ShapeRow(name: String, shape: Shape) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.surfaceContainer,
        shape = shape
    ) {
        Row(modifier = Modifier.padding(24.dp)) { Text(name) }
    }
}
