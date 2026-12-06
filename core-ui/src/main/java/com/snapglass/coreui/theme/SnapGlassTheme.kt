package com.snapglass.coreui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember

/**
 * Root theme wrapper for SnapGlass. Wrap your app's top-level composable in
 * this once; every screen underneath can then read [LocalGlassSettings] for
 * glass-specific tokens (blur, transparency, accent) and the normal
 * MaterialTheme.colorScheme / .typography for standard M3 components.
 *
 * Changing anything on [controller] recomposes this whole subtree, which is
 * how "theme changes update the entire application instantly" is satisfied —
 * there's exactly one state holder and everything downstream observes it.
 */
@Composable
fun SnapGlassTheme(
    controller: ThemeController = rememberThemeController(),
    content: @Composable () -> Unit
) {
    val settings = controller.settings
    val colorScheme = settings.toColorScheme()

    CompositionLocalProvider(
        LocalThemeController provides controller,
        LocalGlassSettings provides settings
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = SnapGlassTypography,
            content = content
        )
    }
}

private fun GlassThemeSettings.toColorScheme(): ColorScheme {
    val base = if (isDark) {
        darkColorScheme(
            primary = accent,
            background = background,
            surface = surfaceTint,
            onBackground = onSurface,
            onSurface = onSurface,
            onPrimary = if (accent.luminance() > 0.5f) LiquidDarkBackground else LiquidDarkOnSurface
        )
    } else {
        lightColorScheme(
            primary = accent,
            background = background,
            surface = surfaceTint,
            onBackground = onSurface,
            onSurface = onSurface,
            onPrimary = if (accent.luminance() > 0.5f) LiquidLightOnSurface else LiquidLightSurfaceTint
        )
    }
    return base
}

// Small local luminance helper so we don't pull in a whole color-utils dep
// just to decide whether text on the accent color should be light or dark.
private fun androidx.compose.ui.graphics.Color.luminance(): Float {
    return (0.299f * red + 0.587f * green + 0.114f * blue)
}

/** Convenience accessor: `GlassTheme.settings` from inside any composable. */
object GlassTheme {
    val settings: GlassThemeSettings
        @Composable get() = LocalGlassSettings.current

    val controller: ThemeController
        @Composable get() = LocalThemeController.current
}

@Composable
internal fun defaultModeForSystem(): GlassMode =
    if (isSystemInDarkTheme()) GlassMode.LIQUID_DARK else GlassMode.LIQUID_LIGHT

@Composable
internal fun rememberSettingsOrDefault(settings: GlassThemeSettings?): GlassThemeSettings =
    remember(settings) { settings ?: GlassThemeSettings() }
