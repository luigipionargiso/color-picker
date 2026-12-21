package io.github.luigipionargiso.colorpicker.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

// One route per screen (see the navigation diagram in docs/PRODUCT_SPEC.md §6).
// A route is a screen's address plus its arguments. Routes are @Serializable so the back stack
// can be saved and restored, e.g. after rotation or when the system kills the app.

/** Camera, the home screen shown at launch. */
@Serializable
data object CameraRoute : NavKey

/** Picker. It will receive the photo to pick from in Phase 3. */
@Serializable
data object PickerRoute : NavKey

/** Color values of the color [hex] (`#RRGGBB`). */
@Serializable
data class ColorValuesRoute(val hex: String) : NavKey

/** Name & similar for the color [hex] (`#RRGGBB`). */
@Serializable
data class NameAndSimilarRoute(val hex: String) : NavKey

/** The list of palettes. */
@Serializable
data object PalettesRoute : NavKey

/** The editor of the palette with id [paletteId]. */
@Serializable
data class PaletteEditorRoute(val paletteId: Long) : NavKey

/** History of picked colors. */
@Serializable
data object HistoryRoute : NavKey

/** Settings. */
@Serializable
data object SettingsRoute : NavKey

/** About & licenses. */
@Serializable
data object AboutRoute : NavKey
