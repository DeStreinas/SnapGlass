package com.snapglass.coreui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.snapglass.coreui.theme.GlassTheme

/**
 * Pill-shaped translucent action button (e.g. "Add Friend", "Send"). Uses
 * the accent color as its tint rather than the neutral glass fill, so it
 * reads as an actionable control against the rest of the frosted UI.
 */
@Composable
fun GlassButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true
) {
    val settings = GlassTheme.settings
    Box(
        modifier = modifier
            .liquidGlass(
                settings = settings,
                cornerRadius = settings.cornerRadius,
                extraAlpha = if (enabled) 0.1f else -0.2f,
                tintOverride = settings.accent
            )
            .clickable(
                enabled = enabled,
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = onClick
            )
            .padding(horizontal = 24.dp, vertical = 12.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.titleMedium,
            color = settings.background
        )
    }
}
