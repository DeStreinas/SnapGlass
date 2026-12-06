package com.snapglass.coreui.theme

import androidx.compose.ui.graphics.Color

/**
 * Base palette for the Liquid Glass design language.
 * These are starting points — GlassThemeSettings.accent overrides
 * the accent at runtime, everything else derives from [mode].
 */

// Liquid Glass — Light
val LiquidLightBackground = Color(0xFFF2F1F6)
val LiquidLightSurfaceTint = Color(0xFFFFFFFF)
val LiquidLightOnSurface = Color(0xFF1C1C1E)
val LiquidLightOnSurfaceMuted = Color(0xFF6B6B70)

// Liquid Glass — Dark
val LiquidDarkBackground = Color(0xFF121214)
val LiquidDarkSurfaceTint = Color(0xFF2C2C2E)
val LiquidDarkOnSurface = Color(0xFFF2F2F7)
val LiquidDarkOnSurfaceMuted = Color(0xFFA1A1A6)

// AMOLED Black — true black for OLED power savings + max glass contrast
val AmoledBackground = Color(0xFF000000)
val AmoledSurfaceTint = Color(0xFF1A1A1C)
val AmoledOnSurface = Color(0xFFF5F5F7)
val AmoledOnSurfaceMuted = Color(0xFF8E8E93)

// Default accent swatches offered in the theme picker (user can go custom too)
val AccentSwatches = listOf(
    Color(0xFF5B8CFF), // glass blue (default)
    Color(0xFFFF6B6B), // coral
    Color(0xFF32D74B), // mint green
    Color(0xFFFFD166), // amber
    Color(0xFFBF5AF2), // violet
    Color(0xFF64D2FF), // ice
)

val GlassHighlightWhite = Color(0x59FFFFFF) // specular highlight overlay
val GlassShadowBlack = Color(0x33000000)    // depth shadow under glass panels
