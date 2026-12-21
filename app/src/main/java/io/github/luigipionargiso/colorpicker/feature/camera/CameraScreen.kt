package io.github.luigipionargiso.colorpicker.feature.camera

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import io.github.luigipionargiso.colorpicker.R
import io.github.luigipionargiso.colorpicker.ui.components.PlaceholderLink
import io.github.luigipionargiso.colorpicker.ui.components.PlaceholderScreen

/**
 * Placeholder for Camera, the home screen (spec §5.1). History, Settings and About will move into
 * the ☰ drawer (§5.6) when the real screen is built.
 */
@Composable
fun CameraScreen(
    onOpenPicker: () -> Unit,
    onOpenPalettes: () -> Unit,
    onOpenHistory: () -> Unit,
    onOpenSettings: () -> Unit,
    onOpenAbout: () -> Unit,
    modifier: Modifier = Modifier
) {
    PlaceholderScreen(title = stringResource(R.string.camera_title), modifier = modifier) {
        PlaceholderLink(text = stringResource(R.string.picker_title), onClick = onOpenPicker)
        PlaceholderLink(text = stringResource(R.string.palettes_title), onClick = onOpenPalettes)
        PlaceholderLink(text = stringResource(R.string.history_title), onClick = onOpenHistory)
        PlaceholderLink(text = stringResource(R.string.settings_title), onClick = onOpenSettings)
        PlaceholderLink(text = stringResource(R.string.about_title), onClick = onOpenAbout)
    }
}
