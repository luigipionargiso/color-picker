# App Architecture

> How the app's code is organized and how screens connect. Last updated: 2027-01-02 (Phase 2 step 9: theme foundation). The screens are placeholders for now; the real ones come in Phase 4 of the [development plan](DEVELOPMENT_PLAN.md).

## Overview

- **One activity**: `MainActivity` only sets the theme and shows `AppNavigation()`. Every screen is a composable.
- **Two modules**: `:app` (everything Android) depends on `:core:color` (color science in pure Kotlin). Never the other way around.
- **Dependency injection with Hilt**: classes receive what they need through their constructor, and Hilt builds them.

```mermaid
flowchart LR
    App["ColorPickerApp<br/>@HiltAndroidApp"] -.->|dependencies| Main
    Main["MainActivity<br/>@AndroidEntryPoint"] --> Nav["AppNavigation<br/>back stack + route → screen"]
    Nav --> Screens["feature/*<br/>screens"]
    Screens --> UI["ui/<br/>theme + shared components"]
    Screens --> Color[":core:color"]
```

## Packages in `:app`

The code is organized **by feature**: everything about one screen lives together, instead of one package for all screens and another for all ViewModels.

```
io.github.luigipionargiso.colorpicker
├── ColorPickerApp.kt      Application class, Hilt's entry point
├── MainActivity.kt        the only activity
├── navigation/
│   ├── Routes.kt          one route per screen
│   └── AppNavigation.kt   the back stack and the screen each route shows
├── feature/
│   ├── camera/  picker/  colorvalues/  namesimilar/
│   └── palettes/ (list + editor)  history/  settings/  about/
└── ui/
    ├── theme/             colors, typography, shapes, theme
    └── components/        composables shared by several screens
```

The data layer (repositories, Room, DataStore) gets its own packages when its first class arrives.

## Navigation

The app uses **Navigation 3**, where the back stack is a list that we own:

| Action | What happens |
|---|---|
| Open a screen | `backStack.add(ColorValuesRoute("#FF8800"))` |
| ← or the system Back | `backStack.removeLastOrNull()` |
| Back on Camera | `NavDisplay` ignores it on the first screen, so the system closes the app |

### Routes

A route is a screen's address plus its arguments. Routes are `@Serializable`, so the back stack survives rotation and the system killing the app.

| Route | Argument | Opened from |
|---|---|---|
| `CameraRoute` (start) | | |
| `PickerRoute` | none yet (it will receive the photo) | Camera |
| `ColorValuesRoute` | `hex: String` | Picker, Name & similar |
| `NameAndSimilarRoute` | `hex: String` | Picker, Color values, History, Palette editor, itself |
| `PalettesRoute` | | Camera |
| `PaletteEditorRoute` | `paletteId: Long` | Palettes |
| `HistoryRoute`, `SettingsRoute`, `AboutRoute` | | Camera (the ☰ drawer, once it exists) |

- Arguments are **small and simple** (a HEX code, an id). A screen loads the rest itself.
- A HEX argument is a plain `String`, so it could be invalid. Screens parse it with `Rgb.fromHexOrNull` and handle `null`.
- The ☰ drawer and the two sheets (*Add to palette*, *Export*) belong to other screens, so they aren't routes.

The full map, including the external apps, is in the [spec, §6](PRODUCT_SPEC.md#6-navigation).

### `AppNavigation`

`NavDisplay` shows the screen of the last route in the back stack. Two **decorators** add something to every screen:

- `rememberSaveableStateHolderNavEntryDecorator()` keeps a screen's `rememberSaveable` state (e.g. scroll position) while it is on the back stack.
- `rememberViewModelStoreNavEntryDecorator()` gives each screen its own ViewModels, cleared when it leaves the back stack. Two Name & similar screens in a chain don't share one.

The route → screen table is split into `colorEntries`, `paletteEntries` and `menuEntries`: extension functions on `EntryProviderScope`, the scope in which `entry<…>` is available. A route without an entry compiles, but crashes when opened (`Unknown screen …`).

### Screens don't know about navigation

A screen receives lambdas and never sees the back stack:

```kotlin
@Composable
fun HistoryScreen(
    onOpenNameAndSimilar: (hex: String) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
)
```

Only `AppNavigation.kt` decides what those lambdas do, so a screen can be previewed, tested and reused on its own.

## Theme

`ColorPickerTheme` (in `ui/theme/`) wraps the whole app and fills `MaterialTheme` with our own colors, type and shapes. The reasons behind the look are in the [spec, §8](PRODUCT_SPEC.md#8-visual-direction).

| File | Contents |
|---|---|
| `Color.kt` | The light and dark color schemes |
| `Type.kt` | Inter and the text styles |
| `Shape.kt` | Corner rounding |
| `Theme.kt` | `ColorPickerTheme`, which picks the scheme from the system's dark mode |
| `ThemePreview.kt` | Previews of all of the above, in light and dark |

- **Colors**: use roles such as `MaterialTheme.colorScheme.surface`, never a `Color(0x…)` in a screen, or dark mode breaks. Every role is set in both schemes, because a missing one falls back to Material's purple. The exception is colors that must not change with the theme: picked colors and overlays on photos.
- **Type**: Inter is one variable font file (`res/font/inter.ttf`) that draws every weight. Sizes are Material's defaults. Its license is in `assets/licenses/`.
- **Color values**: show HEX codes and numbers with `MaterialTheme.typography.value`. Its tabular figures give every digit the same width, so numbers line up and don't shift while they change.
- **Launch screen**: Android draws the window before Compose starts, so its background is set in XML (`window_background` in `values/` and `values-night/`). It must match `surface` in `Color.kt`, or the app flashes when it opens.

## Adding a screen

1. Add a `@Serializable` route to `Routes.kt`: a `data object`, or a `data class` if it has arguments.
2. Create `feature/<name>/<Name>Screen.kt`, with navigation lambdas and `modifier: Modifier = Modifier`.
3. Add its `entry<…>` to the matching function in `AppNavigation.kt`.
4. Put its texts in `res/values/strings.xml`.
5. Open it on a phone: a missing `entry` only shows up at runtime.

Until a screen is built, it uses `PlaceholderScreen` and `PlaceholderLink` from `ui/components/`. Both go away with the last placeholder.

## ViewModels (from Phase 4)

No screen has a ViewModel yet, because placeholders have no state. The plan is MVVM with unidirectional data flow: **state goes down, events go up**.

- The ViewModel is an `@HiltViewModel` class that exposes one immutable UI state as a `StateFlow`.
- The screen gets it as a **parameter with a default value**, `viewModel: HistoryViewModel = hiltViewModel()`, so tests can pass their own. The Compose rule `ViewModelInjection` enforces this.
- `hiltViewModel()` needs one more library, `androidx.hilt:hilt-lifecycle-viewmodel-compose`, added with the first ViewModel.
