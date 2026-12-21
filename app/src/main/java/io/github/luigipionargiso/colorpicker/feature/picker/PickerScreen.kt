package io.github.luigipionargiso.colorpicker.feature.picker

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import io.github.luigipionargiso.colorpicker.R
import io.github.luigipionargiso.colorpicker.ui.components.PlaceholderLink
import io.github.luigipionargiso.colorpicker.ui.components.PlaceholderScreen

// Stands in for the color under the crosshair until picking exists.
private const val SAMPLE_HEX = "#FF8800"

/** Placeholder for the Picker (spec §5.2). */
@Composable
fun PickerScreen(
    onOpenColorValues: (hex: String) -> Unit,
    onOpenNameAndSimilar: (hex: String) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    PlaceholderScreen(
        title = stringResource(R.string.picker_title),
        modifier = modifier,
        onBack = onBack
    ) {
        PlaceholderLink(
            text = stringResource(R.string.color_values_title),
            onClick = { onOpenColorValues(SAMPLE_HEX) }
        )
        PlaceholderLink(
            text = stringResource(R.string.name_similar_title),
            onClick = { onOpenNameAndSimilar(SAMPLE_HEX) }
        )
    }
}
