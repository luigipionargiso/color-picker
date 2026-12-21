package io.github.luigipionargiso.colorpicker

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

/**
 * The app's [Application] class, registered in the manifest.
 *
 * [HiltAndroidApp] makes Hilt generate the app-wide dependency container here, at compile time.
 */
@HiltAndroidApp
class ColorPickerApp : Application()
