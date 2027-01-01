package io.github.luigipionargiso.colorpicker.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import io.github.luigipionargiso.colorpicker.feature.about.AboutScreen
import io.github.luigipionargiso.colorpicker.feature.camera.CameraScreen
import io.github.luigipionargiso.colorpicker.feature.colorvalues.ColorValuesScreen
import io.github.luigipionargiso.colorpicker.feature.history.HistoryScreen
import io.github.luigipionargiso.colorpicker.feature.namesimilar.NameAndSimilarScreen
import io.github.luigipionargiso.colorpicker.feature.palettes.PaletteEditorScreen
import io.github.luigipionargiso.colorpicker.feature.palettes.PalettesScreen
import io.github.luigipionargiso.colorpicker.feature.picker.PickerScreen
import io.github.luigipionargiso.colorpicker.feature.settings.SettingsScreen

/**
 * The app's navigation: a back stack of routes, and the screen each route shows.
 *
 * Opening a screen adds its route to the back stack; going back removes the last one. Screens
 * never touch the back stack: they get lambdas like `onOpenPicker` and `onBack`, wired here.
 */
@Composable
fun AppNavigation(modifier: Modifier = Modifier) {
    // Saved across rotation and process death, because routes are @Serializable.
    val backStack = rememberNavBackStack(CameraRoute)
    val goBack: () -> Unit = { backStack.removeLastOrNull() }

    NavDisplay(
        backStack = backStack,
        modifier = modifier,
        // Called by ← and the system Back. On the first screen NavDisplay disables it,
        // so the system closes the app instead of emptying the back stack.
        onBack = goBack,
        entryDecorators = listOf(
            // Keeps each screen's rememberSaveable state while it is on the back stack.
            rememberSaveableStateHolderNavEntryDecorator(),
            // Gives each screen its own ViewModels, cleared when it leaves the back stack.
            rememberViewModelStoreNavEntryDecorator()
        ),
        entryProvider = entryProvider {
            colorEntries(backStack, goBack)
            paletteEntries(backStack, goBack)
            menuEntries(backStack, goBack)
        }
    )
}

/** Picking a color and exploring it. */
private fun EntryProviderScope<NavKey>.colorEntries(
    backStack: NavBackStack<NavKey>,
    goBack: () -> Unit
) {
    entry<CameraRoute> {
        CameraScreen(
            onOpenPicker = { backStack.add(PickerRoute) },
            onOpenPalettes = { backStack.add(PalettesRoute) },
            onOpenHistory = { backStack.add(HistoryRoute) },
            onOpenSettings = { backStack.add(SettingsRoute) },
            onOpenAbout = { backStack.add(AboutRoute) }
        )
    }
    entry<PickerRoute> {
        PickerScreen(
            onOpenColorValues = { hex -> backStack.add(ColorValuesRoute(hex)) },
            onOpenNameAndSimilar = { hex -> backStack.add(NameAndSimilarRoute(hex)) },
            onBack = goBack
        )
    }
    entry<ColorValuesRoute> { route ->
        ColorValuesScreen(
            hex = route.hex,
            onOpenNameAndSimilar = { hex -> backStack.add(NameAndSimilarRoute(hex)) },
            onBack = goBack
        )
    }
    entry<NameAndSimilarRoute> { route ->
        NameAndSimilarScreen(
            hex = route.hex,
            onOpenColorValues = { hex -> backStack.add(ColorValuesRoute(hex)) },
            onOpenNameAndSimilar = { hex -> backStack.add(NameAndSimilarRoute(hex)) },
            onBack = goBack
        )
    }
}

/** Palettes and their editor. */
private fun EntryProviderScope<NavKey>.paletteEntries(
    backStack: NavBackStack<NavKey>,
    goBack: () -> Unit
) {
    entry<PalettesRoute> {
        PalettesScreen(
            onOpenPalette = { id -> backStack.add(PaletteEditorRoute(id)) },
            onBack = goBack
        )
    }
    entry<PaletteEditorRoute> { route ->
        PaletteEditorScreen(
            paletteId = route.paletteId,
            onOpenNameAndSimilar = { hex -> backStack.add(NameAndSimilarRoute(hex)) },
            onBack = goBack
        )
    }
}

/** The other screens of the ☰ menu. */
private fun EntryProviderScope<NavKey>.menuEntries(
    backStack: NavBackStack<NavKey>,
    goBack: () -> Unit
) {
    entry<HistoryRoute> {
        HistoryScreen(
            onOpenNameAndSimilar = { hex -> backStack.add(NameAndSimilarRoute(hex)) },
            onBack = goBack
        )
    }
    entry<SettingsRoute> { SettingsScreen(onBack = goBack) }
    entry<AboutRoute> { AboutScreen(onBack = goBack) }
}
