# Product Spec — Color Picker (working title)

> Living document. Last updated: 2027-01-02. Status: Phases 1 (product & design) and 2 (project skeleton) complete.

## 1. Vision

An Android **color picker for artists and designers**. Point the camera at anything (or open a photo), pick a color with pixel precision, learn its name and story, explore related colors, and collect palettes.

**What makes it different**
- **Evocative color names with a one-line description** for ~32,000 colors (from the open color.pizza dataset), instead of a bare HEX code.
- **Pixel-precise picking**: a fixed crosshair with the photo moving underneath, not a fingertip guess.
- **Built for creative work**: values in the formats designers use, contrast checks, named ramps and complements; comparison, calibration and pro exports in later releases.

**Distribution**: free and open source, published on Google Play.

## 2. Principles

| Principle | What it means in practice |
|---|---|
| Colors first | The UI is neutral (pure greys, ink accent) so it never competes with, or biases, the picked colors. |
| Offline & private | Everything runs on the device. No accounts. The app never stores photos on its own: a photo exists only while the Picker is open, unless the user taps *Save photo* (§5.2). Palettes never leave the phone unless the user shares them. |
| Precise | Sampling is pixel-exact and the sample area is explicit (1px / 3×3 / 5×5). |
| Thumb-friendly | Primary actions sit in the bottom third of the screen. |
| Accessible | Text contrast meets WCAG AA, every control has a TalkBack label, touch targets ≥ 48dp. |

## 3. Users

- **Painters & illustrators**: pick colors from references, study them, build palettes for a painting.
- **Designers (UI, graphic, interior)**: capture colors from the real world, get exact values, check contrast, take palettes into their tools.

## 4. Platform & constraints

- Android only, native **Kotlin + Jetpack Compose**, `minSdk 26`, `targetSdk` = latest.
- Free and open source under **MPL-2.0** (file-level copyleft: our files stay open source, while the app may include files under other licenses, e.g. Mixbox's CC BY-NC 4.0 if paint mixing uses it). The app stays non-commercial: no ads, no paid features.
- Public GitHub repository from the first commit.
- No internet permission planned for 1.0 (all data is bundled). The "View on color.pizza" link (§5.3) opens the system browser, so the app itself makes no network calls.
- No storage permission on Android 10+. On Android 8–9, *Save photo* (§5.2) asks for the storage permission at the first tap.
- Tech stack and tooling: see [TECH_STACK.md](TECH_STACK.md); build setup: see [BUILD.md](BUILD.md).

## 5. Release 1.0 — scope

### 5.1 Getting a color
- **Camera (home screen)**: in-app camera (CameraX) opens at launch. 4:3 viewfinder with a center crosshair. **Shot first**: no live color reading; the shutter freezes the frame and opens the Picker.
  - Tap to focus, pinch to zoom, 1×/2× chips, flashlight, flip camera.
- **Gallery**: system Photo Picker (no storage permission). What the gallery button shows is open (question 8): the earlier plan, the **last photo used in the app**, conflicts with storing no photos.
- **Camera permission flow**: explanation screen with *Grant access* and a gallery fallback when permission is missing or denied.

### 5.2 Picking (Picker screen)
- The photo is shown whole, keeping its aspect ratio (letterboxed), and can be panned and zoomed.
- **Fixed center crosshair**: the photo moves underneath it; the color under the crosshair is the picked color. The photo can be panned past its edges so every pixel can reach the crosshair.
- **Tap-to-jump**: tapping a spot animates it to the crosshair.
- **Magnifier**: a fixed magnifier directly above the crosshair shows the surrounding pixels enlarged, with the sample area outlined.
- **Crosshair and magnifier look**: they must stay visible on any photo, so each has a light and a dark edge (§8). The crosshair's ring, dot and ticks are white with a 1px ink 60% edge on both sides; the magnifier has a white border and a 1px ink 30% outer line.
- **Sample size chip**: labelled with the current size, e.g. "Sample 3×3". Tapping it lists 1 pixel, average of 3×3, average of 5×5.
- **Save photo**: a download icon in the top bar, only for photos taken with the app's camera (gallery photos are already on the phone).
  - Saves the shot as taken (full frame, no crosshair or balloons, no location data) to `Pictures/Color Picker`.
  - The icon then becomes a disabled ✓ and a snackbar confirms where the photo went.
  - Leaving without saving discards the photo, with no confirm dialog.
- **Suggestion balloons**: when a photo loads, the 5–8 dominant colors appear as balloons: a color disc with a thin outline (ink 30%) and a rounded tail whose tip marks the spot where the color occurs.
  - The tail points bottom-left or bottom-right. A stable rule picks the side: stay inside the photo, avoid overlaps, otherwise alternate. Near the photo's top edge the balloon flips to a top tail.
  - Tapping a balloon jumps its spot to the crosshair. Balloons hide as soon as the user touches the photo; a **Suggestions chip** toggles them back.
  - Full spec: Penpot, Foundations › "Spec – Suggestion balloon" (§8).
- **Bottom sheet** with two states:
  - **Expanded (default, "Option B")**: a "Your color" card with the picked swatch (→ Color values) and a card filled with the named color: name, match chip and an "Explore ●●●● ›" footer (→ Name & similar, from the top). The four dots are colors from that screen, light to dark: a lighter ramp step, the closest similar name, and two darker ramp steps (near either end of the ramp, the steps come from the side with room). No complement, so nothing competes with your color. Then *Add to palette*, Copy HEX, Share.
  - **Collapsed ("Option A")**: one row with the picked swatch, HEX as the main line and "≈ ● Name" below, Copy, Add. The user swipes down to collapse and up to expand.
- **After *Add to palette***: a snackbar above the sheet, "Added to <palette> · View". *View* opens that palette in the editor; Back returns to the Picker with the photo still there.

#### Special images (transparent, HDR, wide color)
How the pixels are read is in §7 ("Image input"); this is what the user sees.
- **Transparent images** (PNG, WebP… with an alpha channel):
  - The photo and the magnifier show a **checkerboard** where pixels are transparent (fixed colors, the same in both themes; §8).
  - The picked color is the pixel's color **with the alpha removed**, so a logo edge at 50% gives the full logo color. HEX, name and everything else use that solid color.
  - The Your color card shows an **"Alpha N%" chip** when the alpha is below 100%.
  - **Fully transparent samples follow the same rule**: the color is the one the file stores under the transparent pixels (it depends on the app that made the file, e.g. `#FFFFFF`), with "Alpha 0%", and the name card names that color. Nothing is forced to black.
- **HDR photos** (Ultra HDR with a gain map, or HDR transfer curves such as HLG/PQ):
  - An **"HDR" chip** in the image area, never on the swatch.
  - Picking uses the standard (SDR) image and ignores the gain map. No gain value is shown.
  - Detection needs Android 14+; on older versions the photo is treated as a normal photo, without the chip.
- **Wide-gamut photos** (e.g. Display P3):
  - A **"Wide color · <color space>" chip** in the image area whenever the image is wide gamut, even when the picked color fits sRGB.
  - The swatch always shows the color converted to sRGB. No badge on the swatch and no split swatch (it would look different on different phones). The real values are on Color values (§5.3).
- **Image info chips**: placed in the image area so they never overlap the balloons (bottom left in the wireframes); tapping a chip opens a short explanation sheet. HDR and wide color can appear together.

### 5.3 Understanding a color
- **Color values** (from the swatch card, or from Name & similar): HEX, RGB, HSL, HSV, CMYK, CIELAB, OKLCH, each copyable with a tap. **Contrast (WCAG)** of black and white text on the color, with the AA/AAA grade shown as a neutral badge. Color values is the place for information about a color.
  - The top card shows the color with its HEX and an **"≈ closest name ›"** chip, which opens Name & similar for that color.
  - **Picks from a wide-gamut photo**: the top card reads "Your color · converted to sRGB". A first section, **"In the photo · <color space>"**, lists the real values: the color-space values (e.g. P3 `0.349, 0.978, 0.512`, copied as CSS `color(display-p3 …)`) and the real OKLCH. When the color doesn't fit in sRGB, the section has an **"Outside sRGB"** badge and a caption explaining the conversion (same lightness and hue, less chroma, with the ΔE). The usual list follows as **"Converted to sRGB"**. When the color fits sRGB, the same sections appear without badge and caption.
- **Name & similar** (from the named-color card; one scrolling screen) is the place to **discover named colors**: every card is a real color from the name list and opens its own Name & similar screen.
  - Top swatch, depending on whether there is a **"your color"** that differs from the named color:
    - **yes** (arriving from the Picker, History, or a picked / typed color in a palette): split swatch, *your color* vs *the named color*, and a match chip (e.g. "very close match");
    - **no** (any Similar, ramp or Complements card, a palette color added by name, or your color equals the named HEX): one full-width swatch of the named color with its HEX, and no match chip.
  - Name + **tagline** (color.pizza description).
  - Below the tagline, next to the match chip: a **"View on color.pizza ↗"** chip (opens `names.color.pizza/color/<hex>/` in the browser).
  - **Actions row**: *Add to palette*, a button filled with the named color itself, and an outlined *Color values* button (in the app, for the named color).
  - **Add to palette** saves the **named** color (not "your color") with its exact name, through the same add-to-palette sheet and "Added to <palette> · View" snackbar as the Picker.
  - **Similar**: the 12 named colors closest to the named color, as big cards in one horizontal row.
  - **As a ramp**: 11 named colors from light to dark (steps 50–950) built around the named color (§7). The current color has an ink outline and a dot, and the row opens centered on it.
  - **Complements (hue only)**: the same kind of named ramp for the complement (§7), opening centered on the direct complement, marked with a dot.
  - Rows scroll horizontally. Tints/shades/tones and harmonies were removed; exact ramps of the picked color may come to Color values later (§10).
  - **✕ in the top bar** once two or more colors deep (a card has opened another Name & similar screen). ← goes back one color; ✕ closes the whole chain and returns to where it started (Picker, History or Palette editor).

### 5.4 Palettes
- **Palettes list**: 2-column grid of cards (stripes inset in the card, name, count, last edit); search, sort; *New palette* button (the grid ends with extra space so the last card can scroll above it); long-press multi-select (delete, duplicate); empty state.
- **Palette editor**: rename, stripe preview, drag to reorder, swipe to remove (with Undo), tap a color → Name & similar, *Add color* (from history / pick from a photo / type HEX), duplicate/delete in ⋮.
  - Each row shows the exact name for a color added from a named color, and "≈ closest name" for a picked color.
- **Export & share**: HEX list as text, image card (PNG), JSON, CSS variables.

### 5.5 History
- Every pick, newest first, grouped by day: swatch, HEX as the main line, "≈ name · time" below, and ›.
- Tap a row → Name & similar.
- Long-press multi-select (add to palette, delete). *Clear history* with confirmation.
- History keeps **colors only**: no source photos are stored, so there are no thumbnails and a photo can't be reopened (see §10 for an opt-in idea).

### 5.6 Menu, settings & about
- **Menu (☰ on the Camera)**: a Material 3 modal navigation drawer over the dimmed camera. Items:
  - **History**, with the 4 most recent picks as overlapping dots at the end of the row (a preview only: the whole row opens History; no dots when history is empty);
  - **Palettes** (same as the Camera's Palettes button), with a small stripe chip of the most recently edited palette at the end of the row (preview only; none when there are no palettes). Dots mean single picks, stripes mean a palette;
  - **Settings**;
  - **About & licenses**;
  - **Send feedback** (opens the email app) and **Rate on Google Play** (opens the Play Store page). Both use Android intents, so no internet permission is needed.
- **Settings**: theme (system / light / dark), default color format.
- **About & licenses**: version, **open-source licenses** (required attribution for the color datasets), privacy policy link.

## 6. Navigation

```mermaid
flowchart TD
    Camera["Camera (home)"] -->|shutter| Picker
    Camera -->|gallery| PhotoPicker["System Photo Picker"] --> Picker
    Camera -->|palettes button| Palettes
    Camera -->|☰| Menu["Menu (drawer)"]
    Menu --> History
    Menu --> Palettes
    Menu --> Settings
    Menu --> About["About & licenses"]
    Menu -->|feedback / rate| External["Email app / Play Store"]
    Picker -->|swatch card| Values["Color values"]
    Picker -->|named-color card| Name["Name & similar"]
    Picker -->|Add to palette| AddSheet["Add-to-palette sheet"]
    AddSheet -->|snackbar View| Editor
    Name -->|any card| Name
    Name -->|Color values| Values
    Values -->|≈ closest name chip| Name
    Name -->|Add to palette| AddSheet
    Name -->|View on color.pizza| Browser["System browser"]
    Palettes --> Editor["Palette editor"]
    Editor -->|color row| Name
    Editor -->|Export & share| Export["Export sheet"]
    History -->|row| Name
```

Inner screens only show ← (no hamburger); a deep Name & similar chain also has ✕ (§5.3). History, Settings and About live in the ☰ menu (drawer) of the Camera screen.

## 7. Color data & algorithms

| Item | Source / method | License |
|---|---|---|
| Color names (~32,000) | [`color-name-list`](https://github.com/meodai/color-names) (v14.86.0 at time of writing) | MIT, attribution required |
| Taglines (one per name) | `data/taglines.json` in [`color-name-api`](https://github.com/meodai/color-name-api) (synced from names.color.pizza) | MIT (repo); see open question on separate terms |
| Closest name & similar colors | Nearest neighbours by distance in **OKLab**. Similar = the 12 closest to the *named* color. | — |
| Dominant colors (suggestions) | Clustering of downscaled photo pixels in OKLab (e.g. k-means), keeping each cluster's location | — |
| Named ramp (50–950) | The "dittoTones" approach used by names.color.pizza: find the closest step across Tailwind-like reference ramps in OKLCH, blend the two closest ramps, rescale lightness and chroma so the color sits at its matched step, fit to sRGB, then snap each step to the nearest name. | To check (question 9) |
| Complement (hue only) | OKLCH hue + 180°, same lightness, chroma reduced only as much as needed to fit sRGB (e.g. #20F986 → #FFB6F3); then the named ramp of the result. Unlike names.color.pizza, lightness is never flipped. | — |
| Contrast | WCAG 2.x relative luminance ratio | — |

All conversion and color math lives in a pure-Kotlin `:core:color` module with unit tests. The datasets are bundled in the app (works offline).

**Match chip thresholds (proposal, ΔE in OKLab ×100)**: < 1 "very close match", < 2.5 "close match", < 5 "similar", otherwise "nearest available name".

### Image input
How the Picker reads pixels from any photo (what the user sees is in §5.2, "Special images").
- **Keep the original**: the decoded image keeps its own color space (a P3 photo stays P3) and its alpha. Only the sampled pixels are converted (at most 25 for 5×5), never the whole image.
- **Images with alpha** are also decoded **un-premultiplied** for sampling. Android's default bitmaps store the color multiplied by the alpha: fully transparent pixels lose their color (they read as `0,0,0`) and low alphas lose precision. Android can't draw an un-premultiplied bitmap, so the screen uses the normal copy. Opaque photos need only one decode.
- **A sample** is the original color (in a wide color space, as `Double`s) plus its alpha. The 3×3/5×5 average is weighted by alpha (so the hidden colors of transparent pixels don't leak in), computed in floating point and rounded once at the end.
- **The main color** is opaque 8-bit sRGB, because HEX and the names datasets are 8-bit sRGB. It drives HEX, the name, contrast and everything else.
- **Gamut mapping**: a color outside sRGB is brought inside by **reducing chroma in OKLCH**, keeping lightness and hue (the same method as the complements). Per-channel clipping, Android's default, can shift the hue.
- **More than 8 bits** (10-bit HEIF, 16-bit PNG, AVIF): rounded to 8 bits at the end; the error (at most ½/255 per channel) is invisible.
- **HDR**: Ultra HDR photos use the SDR base image and ignore the gain map; images with HDR transfer curves (HLG/PQ) are tone-mapped by Android's decoder.
- **In code**: `Rgb` in `:core:color` stays opaque 8-bit sRGB. A wide-color type (e.g. OKLab + alpha as `Double`s) and the OKLCH gamut mapping come in Phase 3.

## 8. Visual direction

- **Mood**: calm and minimal; the picked colors are the only strong color on screen.
- **Colors**: fixed brand theme (no wallpaper-based dynamic color). Accent = **monochrome ink** (#1B1B1F in light mode, #E4E4E9 in dark mode). Surfaces are **pure neutral greys** (zero chroma): Material 3's default seed-tinted neutrals are overridden. Only errors have a color of their own (Material's reds).

  | | Light | Dark |
  |---|---|---|
  | Background | #FAFAFA | #121212 |
  | Containers, low to high | #F3F3F3, #EDEDED, #E6E6E6 | #1D1D1D, #222222, #2C2C2C |
  | Text, main and secondary | #1B1B1B, #474747 | #E5E5E5, #C4C4C4 |
  | Outline, strong and subtle | #767676, #C6C6C6 | #8E8E8E, #474747 |

- **Type**: Inter everywhere (bundled), in Material 3 sizes: SemiBold titles, Regular body, Medium labels; tabular figures for HEX and numeric values.
- **Shapes**: generous rounding (chips 8dp, cards 16–20dp, sheets 28dp), Material 3 components.
- **Themes**: light and dark, following the system.
- **Icon**: the colorful identity lives in the app icon (to design once the app has a name). Adaptive + themed (monochrome) icon.
- **Color cards (contrast rule)**: on any card filled with a color, text is ink or white, whichever has the higher WCAG contrast.
  - Name band and chip: ink 6% when the color's contrast against white is below 1.3 (very light), white 14% when the color is dark, otherwise white 75%.
  - Grey rings around dots on very light colors.
  - Smaller or secondary text on a color must still reach 4.5:1 contrast with it; if a lighter tone would drop below that, use the full-strength text color. Prefer dropping a hint over showing it faintly (the "Your color" card has no subtitle: its › says it opens Color values).
  - A 1px outline on any swatch whose contrast against **the surface directly behind it** is below 1.25, in both themes (very light swatches on light surfaces, very dark ones on dark surfaces). On palette cards it goes around the stripe block, compared with the card. A swatch that fills the top of a card (Similar, ramp and Complements cards) is compared with the page behind the card.
- **Consistency rules**:
  - **One word per thing**: the closest named colors are called *Similar* on Name & similar. The Picker's footer is *Explore*, because it opens the whole screen, not just that row.
  - **Row order, per screen**: lists of picks (History, collapsed Picker sheet) lead with the HEX and show "≈ name" below; palettes lead with the name (exact, or "≈ closest name") and show the HEX below.
  - **Swatch shape**: a standalone color is a rounded square (radius 12 at 48dp). Small overlapping previews on a row (menu dots, the Picker's Explore dots) and the balloons on the photo are circles.
- **Overlays on photos** (crosshair, magnifier, balloons, image chips) must work on any photo, light, dark or transparent: each carries both a light and a dark edge, or sits on its own dark pill. The crosshair is white with a 1px ink 60% edge on both sides (a soft shadow alone disappears on white).
- **Transparency checkerboard**: white and #CCCCCC squares (16dp on the photo; one square per enlarged pixel in the magnifier). Fixed colors, the same in both themes, so a transparent image never takes on the theme's background.

**Design files**: mid-fi wireframes in the project's private Penpot file "Wireframes", edited through the official Penpot MCP:
- **Foundations**: library colors, Inter type styles, components, icon sheet, and the "Spec – Suggestion balloon" board.
- **Screens v4**, laid out in rows (Screens, States, Reference, Archive): 01 Camera, 02/03 Picker (expanded/collapsed), 04 Color values, 05 Name & similar, 06 Palettes, 07 Palette editor, 08 History, 09 Menu, each with a note; state boards for the Picker snackbar, the saved photo and Name & similar opened from a card (single swatch, ✕); the color card contrast rule board; special-image states (Picker with a transparent image, a fully transparent sample, an HDR + wide-color photo; Color values for a wide-color pick outside sRGB) and the crosshair comparison (old vs halo; the halo is on every Picker board); a quick dark-theme test (Picker, Name & similar, Palettes; the final dark colors are the ones above); older Name & similar versions (v1, v2) kept for comparison.

The earlier Figma file is kept only as an archive. Hi-fi mockups are skipped for now; the look is refined directly in Compose.

## 9. Non-functional requirements

- **Performance**: camera ready < 1s after launch on a mid-range phone (reference: moto g54 5G); suggestions computed in the background without blocking the UI; nearest-name lookup < 50ms. Memory to check on the reference phone: images with alpha are decoded twice (§7), and 10/16-bit images decode to a 16-bit-per-channel format (twice the memory of 8-bit).
- **Accessibility**: WCAG AA text contrast, TalkBack labels (including spoken color names), 48dp touch targets, supports font scaling.
- **Privacy**: no tracking, no network calls in 1.0 (the color.pizza link opens the browser). The app stores no photos on its own: a photo is held in memory only while the Picker is open. It reaches the gallery only if the user taps *Save photo*, and is then not tracked by the app (History stays colors only).
- **Localization**: English at launch; Italian as a candidate second language. (Color names and taglines are English-only.)
- **Quality**: unit tests for `:core:color`, UI tests for main flows, screenshot tests for key screens, CI on every pull request.

## 10. Roadmap & future features

### 1.1 — "Compare & calibrate"
- **Comparison mode**: the screen is split in half, each half holding one color (from the camera, a photo, history or a palette). A middle strip shows the overall difference (ΔE, with a verdict such as "barely visible" / "clearly different") and its direction in plain words: lighter/darker, warmer/cooler, more/less saturated.
- **Grey-card calibration**: tap a neutral area (white paper, grey card) to correct the photo's white balance; picks from that photo are marked "calibrated".

### Later release — designer features
- **Pro exports**: Adobe Swatch Exchange (.ase), Procreate (.swatches), GIMP (.gpl), design tokens (JSON), SCSS, Tailwind, Android/Compose and SwiftUI code.
- **Colorblindness simulation** for a color, a palette or a photo.
- **Palette contrast matrix** (WCAG contrast of every pair).
- **Tonal scale generator** (50–900 scale in OKLCH) with export.
- **Gradients** interpolated in OKLCH.
- **Pick from a video**: choose a video in the Photo Picker, find the frame with a proper scrubber (play/pause, frame-by-frame steps, a thumbnail strip), then pick from it in the normal Picker. A frame is just another image (§7). Main risks, all about color accuracy: HDR video (most phones record 10-bit HLG/HDR10) must be tone-mapped and devices differ; video stores less color (4:2:0 chroma subsampling) and is heavily compressed; the YUV → RGB conversion must use the right standard and range. Until then, a screenshot of a paused video works in the gallery flow.

### To study
- **Paint mixing suggestions**: "mix these 2–3 pigments to get this color". Study topics: libraries and pigment data with licenses compatible with an open-source app, solving from target color to recipe, realistic accuracy (paint brands, lighting, camera). Outcome: a go/no-go report, possibly with a prototype.
  - **Placement idea (if it goes ahead)**: its own *Paint mix* screen (target vs predicted mix, recipe in parts per paint, *My paints*), opened by a "Paint recipe ›" row on **Color values**, so it targets the color opened there (usually the picked one). Not from Name & similar, whose links act on the named color, nor from the Picker sheet or the ☰ menu.
  - Possible later entry points: Palette editor ⋮ → recipes for every color in the palette; a ☰ menu entry only if it grows into a tool that starts from paints ("what do these two make?").

### Backlog (not scheduled)
- **Value view**: greyscale / posterize (3–5 values, notan) toggle on the Picker photo.
- **Grid overlay** on the Picker photo (grid drawing method).
- **Share-to-app**: receive images shared from other apps straight into the Picker.
- **Auto palette from a photo** (one tap: dominant colors → new palette).
- **Live camera picking** (color under the crosshair updated in real time).
- **Physical color systems** (RAL, marker and paint brands) — each needs a licensing check; Pantone data cannot be shipped.
- **Keep source photos (opt-in)**: keep only photos a color was picked from, as a private 2048px copy with location data removed, excluded from backup and deleted with history. Would bring back History thumbnails and reopening a photo at the picked spot.
- **Save photo as a text button**: label the Picker's download icon "Save photo", either in the top bar (needs about 390dp of width) or as a pill on the photo's corner.
- **Exact ramps on Color values**: tints, shades or a tonal ramp of the exact picked color (not snapped to names).
- **Wide-color values in palettes**: keep a pick's real (wide-gamut) value next to its sRGB value, so pro exports can write CSS `oklch()` or `color(display-p3 …)`.
- **Gamut overlay** on the Picker: a toggle that highlights the parts of a wide-color photo outside sRGB.

## 11. Open questions

| # | Question | Notes |
|---|---|---|
| 1 | Show a plain everyday name (e.g. XKCD's ~950 names) as a secondary label? | Decide when building Name & similar. |
| 2 | Courtesy message to the color-name-list / color.pizza author before release? | Taglines have no separate stated license and their origin isn't documented. |
| 3 | Keep CMYK in Color values? | Without a print profile it is only approximate. |
| 4 | History retention: last N picks or N days? | e.g. 200 picks or 30 days. |
| 5 | ~~Harmonies computed in HSL or OKLCH?~~ | Resolved 2026-11-26: harmonies were dropped; complements use OKLCH (§7). |
| 6 | App name and icon | Candidates in [NAMING.md](NAMING.md). Decide before the first Google Play upload; working app ID until then: `io.github.luigipionargiso.colorpicker`. |
| 7 | Crash reporting in 1.0? | Play Console vitals need no extra code; Crashlytics would add a network dependency (conflicts with §4). |
| 8 | What does the Camera's gallery button show? | The 2026-11-12 plan ("last photo used in the app") needs a stored photo, which conflicts with the 2026-11-27 decision. Options: a plain gallery icon, or one tiny thumbnail of the last photo as the only stored image. |
| 9 | Named ramps: port the dittoTones code or reimplement it? | Check the license of the names.color.pizza / dittoTones code before reusing it; credit it in About either way. |
| 10 | Where else does a transparent pick show its alpha? | Decided so far: the Your color card's "Alpha N%" chip. Still open: the collapsed sheet row, Color values (e.g. `#RRGGBBAA`, `rgba()`), History and palettes. |
| 11 | Average the 3×3/5×5 sample in linear light or in sRGB values? | Linear light is physically more correct; for small samples the difference is tiny. Decide in Phase 3. |
| 12 | Wording of the image info chips and their explanation sheets | Wireframes use "HDR" and "Wide color · Display P3"; the chip should name the color space Android reports. |

## 12. Decision log

| Date | Decision |
|---|---|
| 2026-11-09 | Android-only, native Kotlin + Compose; stack plan approved. |
| 2026-11-10 | MVP scope: gallery + camera photo, names, explore (similar, tints/shades/tones, harmonies, contrast), palettes (edit, export), history. |
| 2026-11-12 | App opens on an in-app camera, shot first. History and Settings in the ☰ menu. |
| 2026-11-12 | Gallery button thumbnail = last photo used in the app (avoids broad photo permission). |
| 2026-11-12 | Separate Color values and Name & similar screens; closest match and similar colors together. |
| 2026-11-12 | color.pizza taglines as a distinctive feature, bundled offline. |
| 2026-11-12 | Picker bottom sheet: Option B expanded by default, collapsible to Option A. |
| 2026-11-14 | Visual direction: calm & minimal, monochrome ink accent, neutral surfaces, Inter, light + dark. |
| 2026-11-14 | Picker: fixed center crosshair, photo moves underneath, tap-to-jump. |
| 2026-11-14 | Positioning: "for artists and designers". 1.1 = comparison + grey-card calibration; designer features later; paint mixing study postponed. |
| 2026-11-14 | The app will be free and open source. |
| 2026-11-14 | License: MPL-2.0 (keeps the code open source, compatible with including Mixbox). Repository public from the first commit. |
| 2026-11-24 | Code quality: detekt pinned to 2.0.0-alpha.6, an exception to the "latest stable" rule (the stable 1.23 doesn't support AGP 9 or Kotlin 2.4). It is a build-only tool; move to 2.0 stable on release. |
| 2026-11-24 | CI: one GitHub Actions job (`check assembleDebug`) on every PR and push to `main`. Actions referenced by major tag, no Dependabot for now (dependencies updated by hand at phase boundaries). `main` protected by a ruleset: PR + green CI, linear history, rebase merges only. Line endings: LF everywhere (`eol=lf`). |
| 2026-11-25 | Time-boxed experiment: rebuild the wireframes in Penpot with the official Penpot MCP (the Figma MCP had hit the Starter plan's call limit). |
| 2026-11-26 | Picker: magnifier directly above the crosshair; suggestion balloons with a tail marking the spot; expanded sheet = "Your color" card + named-color card; collapsed sheet shows HEX first. |
| 2026-11-26 | Color card contrast rule (§8). Color values shows contrast grades as neutral badges. |
| 2026-11-26 | Name & similar is for discovering named colors: links to Color values and color.pizza, Neighbors, named ramp, hue-only complements. Tints/shades/tones and harmonies removed. |
| 2026-11-26 | Palettes: stripes inset in the card. Palette editor rows: exact name or "≈ closest name". |
| 2026-11-27 | The app stores no photos (no copies, nothing saved to the gallery). History keeps colors only. |
| 2026-11-28 | ☰ menu = Material 3 modal navigation drawer: History (with recent swatches), Palettes, Settings, About & licenses, Send feedback, Rate on Google Play. |
| 2026-11-28 | The ☰ menu stays on the Camera only. Two shortcuts cover the main costs: an "Added to <palette> · View" snackbar on the Picker, and ✕ on Name & similar two or more colors deep. |
| 2026-11-28 | Name & similar shows the split swatch and match chip only when "your color" differs from the named color; otherwise a single swatch of the named color. |
| 2026-11-28 | Name & similar gets "Add to palette" in its links group; it saves the named color with its exact name. |
| 2026-11-28 | *Save photo* button in the Picker's top bar, for camera shots only. Changes the 2026-11-27 decision: the app still stores nothing on its own, but the user can save a shot to the gallery. |
| 2026-11-28 | Save photo stays an icon; the text-button versions are kept as a future idea (§10). |
| 2026-11-28 | Penpot experiment outcome: Penpot replaces Figma for wireframes and design reviews. It reads and edits the file precisely and has no call limits; the condition is keeping the Penpot browser tab active. The Figma file stays as an archive. |
| 2026-11-29 | Menu: recent colors are dots on the History row, not separate swatches below it; they are no longer tappable on their own. |
| 2026-11-29 | Menu: the Palettes row shows a stripe chip of the most recently edited palette instead of the palette count. |
| 2026-11-29 | Swatch outline rule made theme-independent: compare with the surface directly behind the swatch (found in a quick dark-theme test). |
| 2026-11-30 | Consistency rules (§8): *Similar* replaces *Neighbors*; row order per screen (picks HEX-first, palettes name-first); standalone swatches are rounded squares, small previews are circles. |
| 2026-11-30 | Name & similar: the three link rows become a "View on color.pizza ↗" chip beside the match chip and an actions row (*Add to palette* filled with the named color, *Color values*), so similar colors appear sooner. |
| 2026-11-30 | Picker: the sample chip reads "Sample 3×3"; the faint "Values" hint on the Your color card is removed. Secondary text on colors must still reach 4.5:1. |
| 2026-11-30 | Picker: the named card's footer becomes "Explore" with four colors from Name & similar, light to dark; the complement was left out so it doesn't compete with the picked color. |
| 2026-12-19 | `:core:color` started: `Rgb` (8-bit sRGB) with `fromHexOrNull` (`#RRGGBB` or `#RGB`, `#` optional, case-insensitive; `null` when invalid; no alpha) and `toHex` (`#RRGGBB`, uppercase). Pure Kotlin modules use JUnit 6 + Truth and explicit API mode. |
| 2026-12-20 | Image input (§7): images keep their own color space and alpha; only sampled pixels are converted; images with alpha get an extra un-premultiplied decode for sampling; the main color is opaque 8-bit sRGB; out-of-sRGB colors are mapped by reducing chroma in OKLCH; more than 8 bits is rounded at the end. |
| 2026-12-20 | Transparent images: checkerboard behind the photo and in the magnifier; the picked color is the pixel color with the alpha removed (alpha-weighted average); "Alpha N%" chip on the Your color card; fully transparent samples follow the same rule (stored color, not forced to black). |
| 2026-12-20 | HDR photos: "HDR" chip in the image area; picking ignores the gain map; no gain value shown. |
| 2026-12-20 | Wide-gamut photos: a chip in the image area whenever the image is wide gamut; the swatch shows the sRGB conversion with no badge and no split swatch; Color values shows the real values and the converted ones in separate, labeled sections, with "Outside sRGB" when the color doesn't fit. |
| 2026-12-20 | Picker crosshair: halo version adopted (white with a 1px ink 60% edge on both sides; magnifier with a 1px ink 30% outer line), because the old shadowed crosshair disappeared on white and transparent areas. |
| 2026-12-20 | Picking from a video moves to a later release, with a full scrubber (play/pause, frame steps). |
| 2027-01-01 | Architecture skeleton: one activity, packages by feature, Hilt, Navigation 3 with serializable routes. Screens get navigation lambdas and never touch the back stack. Details in [ARCHITECTURE.md](ARCHITECTURE.md). |
| 2027-01-01 | Color values links to Name & similar through the "≈ closest name" chip. It was already in the Penpot wireframe; the spec now says so too. |
| 2027-01-01 | Regular Inter adopted for the app and all wireframes, bundled as one variable font. |
| 2027-01-02 | Theme foundation: final light and dark colors (§8), no dynamic color, and a launch background that follows dark mode. Text contrast is at least 6.4:1 in both themes. Details in [ARCHITECTURE.md](ARCHITECTURE.md#theme). |
