package io.github.luigipionargiso.colorpicker.feature.colorvalues

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import io.github.luigipionargiso.colorpicker.R
import io.github.luigipionargiso.colorpicker.core.color.Rgb
import io.github.luigipionargiso.colorpicker.ui.components.PlaceholderLink
import io.github.luigipionargiso.colorpicker.ui.components.PlaceholderScreen
import io.github.luigipionargiso.colorpicker.ui.theme.value

/** Placeholder for Color Values (spec §5.3) of the color [hex]. */
@Composable
fun ColorValuesScreen(
    hex: String,
    onOpenNameAndSimilar: (hex: String) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    PlaceholderScreen(
        title = stringResource(R.string.color_values_title),
        modifier = modifier,
        onBack = onBack
    ) {
        val message = when (val color = Rgb.fromHexOrNull(hex)) {
            null -> stringResource(R.string.placeholder_invalid_hex, hex)

            else -> stringResource(
                R.string.placeholder_rgb_values,
                color.red,
                color.green,
                color.blue
            )
        }

        Text(message, style = MaterialTheme.typography.value)
        Text(
            stringResource(R.string.placeholder_color, hex),
            style = MaterialTheme.typography.value
        )
        PlaceholderLink(
            text = stringResource(R.string.name_similar_title),
            onClick = { onOpenNameAndSimilar(hex) }
        )
    }
}
