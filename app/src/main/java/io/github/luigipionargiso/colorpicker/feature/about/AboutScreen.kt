package io.github.luigipionargiso.colorpicker.feature.about

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import io.github.luigipionargiso.colorpicker.R
import io.github.luigipionargiso.colorpicker.ui.components.PlaceholderScreen

/** Placeholder for About & licenses (spec §5.6). */
@Composable
fun AboutScreen(onBack: () -> Unit, modifier: Modifier = Modifier) {
    PlaceholderScreen(
        title = stringResource(R.string.about_title),
        modifier = modifier,
        onBack = onBack
    )
}
