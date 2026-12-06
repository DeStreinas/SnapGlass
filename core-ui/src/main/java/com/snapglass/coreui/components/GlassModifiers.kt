package com.snapglass.coreui.components

import android.os.Build
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.CompositingStrategy
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.Dp
import com.snapglass.coreui.theme.GlassHighlightWhite
import com.snapglass.coreui.theme.GlassThemeSettings
import com.snapglass.coreui.theme.GlassTheme

/**
 * The single building block every glass surface is made of:
 *  1. clip to a rounded shape
 *  2. real-time background blur of whatever is BEHIND this composable
 *     (API 31+ only — Modifier.blur needs RenderEffect; below that we fall
 *     back to a slightly higher fill alpha so panels still read as "frosted"
 *     rather than fully flat)
 *  3. a translucent tinted fill on top of the blur
 *  4. a soft specular highlight along the top edge to sell the "glass" look
 *
 * This keeps every screen from re-deriving the same blur/fallback logic —
 * GlassCard / GlassTopBar / GlassBottomNavBar all delegate to this.
 */
fun Modifier.liquidGlass(
    settings: GlassThemeSettings,
    cornerRadius: Dp = settings.cornerRadius,
    extraAlpha: Float = 0f,
    tintOverride: Color? = null
): Modifier {
    val shape = RoundedCornerShape(cornerRadius)
    val blurSupported = Build.VERSION.SDK_INT >= Build.VERSION_CODES.S // API 31
    val fillAlpha = (settings.surfaceAlpha + extraAlpha).coerceIn(0.08f, 0.98f)
    // Below API 31 there's no live background blur available to Compose, so
    // we compensate by raising the fill alpha — still translucent, just not
    // literally blurring what's underneath.
    val compensatedAlpha = if (blurSupported) fillAlpha else (fillAlpha + 0.18f).coerceAtMost(0.98f)
    val tint = tintOverride ?: settings.surfaceTint

    return this
        .clip(shape)
        .then(
            if (blurSupported && settings.blurRadius.value > 0f) {
                Modifier
                    .graphicsLayer { compositingStrategy = CompositingStrategy.Offscreen }
                    .blur(settings.blurRadius)
            } else Modifier
        )
        .background(tint.copy(alpha = compensatedAlpha), shape)
        .background(
            Brush.verticalGradient(
                colors = listOf(GlassHighlightWhite.copy(alpha = 0.10f), Color.Transparent),
                startY = 0f,
                endY = 120f
            ),
            shape
        )
}

/** Reads the current [GlassThemeSettings] and applies [liquidGlass] with it. */
@Composable
fun Modifier.liquidGlassAuto(
    cornerRadius: Dp? = null,
    extraAlpha: Float = 0f,
    tintOverride: Color? = null
): Modifier {
    val settings = GlassTheme.settings
    return this.liquidGlass(
        settings = settings,
        cornerRadius = cornerRadius ?: settings.cornerRadius,
        extraAlpha = extraAlpha,
        tintOverride = tintOverride
    )
}
