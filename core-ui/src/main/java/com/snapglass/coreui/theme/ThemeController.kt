package com.snapglass.coreui.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.unit.dp

/**
 * Holds the live [GlassThemeSettings] and the mutators screens use to change it.
 * Kept deliberately framework-light (no DataStore/Hilt yet) so the design
 * system can be demoed standalone; persistence is a drop-in addition for the
 * Profile/Settings milestone — swap [rememberThemeController]'s backing store
 * for a DataStore-backed one without touching any call site, since every
 * screen reads through [LocalGlassSettings] / [LocalThemeController].
 */
class ThemeController internal constructor(
    initial: GlassThemeSettings
) {
    var settings by mutableStateOf(initial)
        private set

    fun setMode(mode: GlassMode) {
        settings = settings.copy(mode = mode)
    }

    fun setAccent(color: Color) {
        settings = settings.copy(accent = color)
    }

    fun setTransparency(value: Float) {
        settings = settings.copy(transparency = value.coerceIn(0f, 1f))
    }

    fun setBlurRadius(radiusDp: Float) {
        settings = settings.copy(blurRadius = radiusDp.coerceIn(0f, 48f).dp)
    }

    fun setCornerRadius(radiusDp: Float) {
        settings = settings.copy(cornerRadius = radiusDp.coerceIn(8f, 40f).dp)
    }

    /** Cycles light -> dark -> amoled -> light, handy for a quick toggle button. */
    fun cycleMode() {
        settings = settings.copy(
            mode = when (settings.mode) {
                GlassMode.LIQUID_LIGHT -> GlassMode.LIQUID_DARK
                GlassMode.LIQUID_DARK -> GlassMode.AMOLED_BLACK
                GlassMode.AMOLED_BLACK -> GlassMode.LIQUID_LIGHT
            }
        )
    }
}

val LocalThemeController = compositionLocalOf<ThemeController> {
    error("ThemeController not provided — wrap your content in SnapGlassTheme { }")
}

val LocalGlassSettings = compositionLocalOf { GlassThemeSettings() }

/**
 * Remembers a [ThemeController] across recompositions. Accent color is saved
 * via its ARGB int since Color isn't directly Saveable; everything else is
 * primitive-backed already.
 */
@Composable
fun rememberThemeController(): ThemeController {
    val defaults = GlassThemeSettings()
    var modeOrdinal by rememberSaveable { mutableStateOf(defaults.mode.ordinal) }
    var accentArgb by rememberSaveable { mutableStateOf(defaults.accent.toArgb()) }
    var transparency by rememberSaveable { mutableStateOf(defaults.transparency) }
    var blur by rememberSaveable { mutableStateOf(defaults.blurRadius.value) }
    var corner by rememberSaveable { mutableStateOf(defaults.cornerRadius.value) }

    val controller = rememberSaveableThemeController(
        modeOrdinal, accentArgb, transparency, blur, corner
    )

    // Keep the saveable primitives mirrored whenever the controller changes,
    // so process death / config change restores the user's last theme.
    SyncSavedState(
        controller = controller,
        onModeChange = { modeOrdinal = it },
        onAccentChange = { accentArgb = it },
        onTransparencyChange = { transparency = it },
        onBlurChange = { blur = it },
        onCornerChange = { corner = it }
    )

    return controller
}

@Composable
private fun rememberSaveableThemeController(
    modeOrdinal: Int,
    accentArgb: Int,
    transparency: Float,
    blur: Float,
    corner: Float
): ThemeController {
    val initial = GlassThemeSettings(
        mode = GlassMode.entries[modeOrdinal],
        accent = Color(accentArgb),
        transparency = transparency,
        blurRadius = blur.dp,
        cornerRadius = corner.dp
    )
    return androidx.compose.runtime.remember { ThemeController(initial) }
}

@Composable
private fun SyncSavedState(
    controller: ThemeController,
    onModeChange: (Int) -> Unit,
    onAccentChange: (Int) -> Unit,
    onTransparencyChange: (Float) -> Unit,
    onBlurChange: (Float) -> Unit,
    onCornerChange: (Float) -> Unit
) {
    val s = controller.settings
    androidx.compose.runtime.LaunchedEffect(s) {
        onModeChange(s.mode.ordinal)
        onAccentChange(s.accent.toArgb())
        onTransparencyChange(s.transparency)
        onBlurChange(s.blurRadius.value)
        onCornerChange(s.cornerRadius.value)
    }
}
