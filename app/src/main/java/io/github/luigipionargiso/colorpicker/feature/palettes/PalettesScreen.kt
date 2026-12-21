package io.github.luigipionargiso.colorpicker.feature.palettes

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import io.github.luigipionargiso.colorpicker.R
import io.github.luigipionargiso.colorpicker.ui.components.PlaceholderLink
import io.github.luigipionargiso.colorpicker.ui.components.PlaceholderScreen

// Stands in for a palette card until palettes are stored.
private const val SAMPLE_PALETTE_ID = 1L

/** Placeholder for the Palettes list (spec §5.4). */
@Composable
fun PalettesScreen(
    onOpenPalette: (paletteId: Long) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    PlaceholderScreen(
        title = stringResource(R.string.palettes_title),
        modifier = modifier,
        onBack = onBack
    ) {
        PlaceholderLink(
            text = stringResource(R.string.placeholder_palette, SAMPLE_PALETTE_ID),
            onClick = { onOpenPalette(SAMPLE_PALETTE_ID) }
        )
    }
}
