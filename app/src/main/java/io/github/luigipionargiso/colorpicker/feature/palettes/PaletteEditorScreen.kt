package io.github.luigipionargiso.colorpicker.feature.palettes

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import io.github.luigipionargiso.colorpicker.R
import io.github.luigipionargiso.colorpicker.ui.components.PlaceholderLink
import io.github.luigipionargiso.colorpicker.ui.components.PlaceholderScreen

// Stands in for a color row of the palette.
private const val SAMPLE_HEX = "#3366CC"

/** Placeholder for the Palette editor (spec §5.4) of the palette with id [paletteId]. */
@Composable
fun PaletteEditorScreen(
    paletteId: Long,
    onOpenNameAndSimilar: (hex: String) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    PlaceholderScreen(
        title = stringResource(R.string.palette_editor_title),
        modifier = modifier,
        onBack = onBack
    ) {
        Text(stringResource(R.string.placeholder_palette, paletteId))
        PlaceholderLink(
            text = stringResource(R.string.placeholder_color, SAMPLE_HEX),
            onClick = { onOpenNameAndSimilar(SAMPLE_HEX) }
        )
    }
}
