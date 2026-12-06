package com.snapglass.coreui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/** The three theme modes required by the SnapGlass spec. */
enum class GlassMode {
    LIQUID_LIGHT,
    LIQUID_DARK,
    AMOLED_BLACK
}

/**
 * Everything a glass surface needs to render itself. This is the single
 * source of truth the whole app reads from — changing any field here and
 * pushing it through [LocalGlassSettings] updates every screen instantly,
 * satisfying the "theme changes apply app-wide, live" requirement.
 */
@Immutable
data class GlassThemeSettings(
    val mode: GlassMode = GlassMode.LIQUID_DARK,
    val accent: Color = AccentSwatches.first(),
    /** 0f = fully opaque panels, 1f = maximum see-through. */
    val transparency: Float = 0.55f,
    /** Blur radius applied to content behind glass panels. 0 = off. */
    val blurRadius: Dp = 24.dp,
    /** Corner rounding used by glass components app-wide. */
    val cornerRadius: Dp = 28.dp
) {
    val background: Color
        get() = when (mode) {
            GlassMode.LIQUID_LIGHT -> LiquidLightBackground
            GlassMode.LIQUID_DARK -> LiquidDarkBackground
            GlassMode.AMOLED_BLACK -> AmoledBackground
        }

    val surfaceTint: Color
        get() = when (mode) {
            GlassMode.LIQUID_LIGHT -> LiquidLightSurfaceTint
            GlassMode.LIQUID_DARK -> LiquidDarkSurfaceTint
            GlassMode.AMOLED_BLACK -> AmoledSurfaceTint
        }

    val onSurface: Color
        get() = when (mode) {
            GlassMode.LIQUID_LIGHT -> LiquidLightOnSurface
            GlassMode.LIQUID_DARK -> LiquidDarkOnSurface
            GlassMode.AMOLED_BLACK -> AmoledOnSurface
        }

    val onSurfaceMuted: Color
        get() = when (mode) {
            GlassMode.LIQUID_LIGHT -> LiquidLightOnSurfaceMuted
            GlassMode.LIQUID_DARK -> LiquidDarkOnSurfaceMuted
            GlassMode.AMOLED_BLACK -> AmoledOnSurfaceMuted
        }

    val isDark: Boolean
        get() = mode != GlassMode.LIQUID_LIGHT

    /** Alpha used for the glass fill, derived from the transparency slider. */
    val surfaceAlpha: Float
        get() = (1f - transparency).coerceIn(0.08f, 0.95f)
}
