package io.github.luigipionargiso.colorpicker.feature.namesimilar

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import io.github.luigipionargiso.colorpicker.R
import io.github.luigipionargiso.colorpicker.ui.components.PlaceholderLink
import io.github.luigipionargiso.colorpicker.ui.components.PlaceholderScreen

// Stands in for a card in the Similar row, to try a chain of Name & similar screens.
private const val SIMILAR_HEX = "#FFA500"

/** Placeholder for Name & similar (spec §5.3) of the color [hex]. */
@Composable
fun NameAndSimilarScreen(
    hex: String,
    onOpenColorValues: (hex: String) -> Unit,
    onOpenNameAndSimilar: (hex: String) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    PlaceholderScreen(
        title = stringResource(R.string.name_similar_title),
        modifier = modifier,
        onBack = onBack
    ) {
        Text(stringResource(R.string.placeholder_color, hex))
        PlaceholderLink(
            text = stringResource(R.string.color_values_title),
            onClick = { onOpenColorValues(hex) }
        )
        PlaceholderLink(
            text = stringResource(R.string.placeholder_similar_color, SIMILAR_HEX),
            onClick = { onOpenNameAndSimilar(SIMILAR_HEX) }
        )
    }
}
