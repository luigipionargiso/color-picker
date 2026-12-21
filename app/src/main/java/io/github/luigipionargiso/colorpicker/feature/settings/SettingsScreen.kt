package io.github.luigipionargiso.colorpicker.feature.settings

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import io.github.luigipionargiso.colorpicker.R
import io.github.luigipionargiso.colorpicker.ui.components.PlaceholderScreen

/** Placeholder for Settings (spec §5.6). */
@Composable
fun SettingsScreen(onBack: () -> Unit, modifier: Modifier = Modifier) {
    PlaceholderScreen(
        title = stringResource(R.string.settings_title),
        modifier = modifier,
        onBack = onBack
    )
}
