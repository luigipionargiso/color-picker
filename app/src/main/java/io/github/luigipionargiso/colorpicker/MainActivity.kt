package io.github.luigipionargiso.colorpicker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import dagger.hilt.android.AndroidEntryPoint
import io.github.luigipionargiso.colorpicker.navigation.AppNavigation
import io.github.luigipionargiso.colorpicker.ui.theme.ColorPickerTheme

/** The app's only activity: every screen is a composable shown by [AppNavigation]. */
@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ColorPickerTheme {
                AppNavigation()
            }
        }
    }
}
