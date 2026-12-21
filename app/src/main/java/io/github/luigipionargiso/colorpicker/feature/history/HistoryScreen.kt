package io.github.luigipionargiso.colorpicker.feature.history

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import io.github.luigipionargiso.colorpicker.R
import io.github.luigipionargiso.colorpicker.ui.components.PlaceholderLink
import io.github.luigipionargiso.colorpicker.ui.components.PlaceholderScreen

// Stands in for a row of the history.
private const val SAMPLE_HEX = "#2E8B57"

/** Placeholder for History (spec §5.5). */
@Composable
fun HistoryScreen(
    onOpenNameAndSimilar: (hex: String) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    PlaceholderScreen(
        title = stringResource(R.string.history_title),
        modifier = modifier,
        onBack = onBack
    ) {
        PlaceholderLink(
            text = stringResource(R.string.placeholder_color, SAMPLE_HEX),
            onClick = { onOpenNameAndSimilar(SAMPLE_HEX) }
        )
    }
}
