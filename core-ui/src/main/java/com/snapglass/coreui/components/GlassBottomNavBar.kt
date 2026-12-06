package com.snapglass.coreui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.snapglass.coreui.theme.GlassTheme

data class GlassNavItem(
    val route: String,
    val label: String,
    val icon: ImageVector,
    val isCameraTab: Boolean = false
)

/**
 * Floating pill nav bar, inset from the bottom edge (not flush) so it reads
 * as a panel hovering over the content rather than a docked system bar.
 * The camera tab is rendered as an oversized circular "shutter" button to
 * preserve Snapchat's camera-first visual hierarchy.
 */
@Composable
fun GlassBottomNavBar(
    items: List<GlassNavItem>,
    selectedRoute: String,
    onItemSelected: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val settings = GlassTheme.settings
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp)
            .height(76.dp)
            .liquidGlass(settings, cornerRadius = 38.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        items.forEach { item ->
            val selected = item.route == selectedRoute
            val tint by animateColorAsState(
                targetValue = if (selected) settings.accent else settings.onSurfaceMuted,
                label = "navIconTint"
            )

            if (item.isCameraTab) {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .padding(vertical = 5.dp)
                        .clip(CircleShape)
                        .background(
                            if (selected) settings.accent.copy(alpha = 0.92f)
                            else settings.accent.copy(alpha = 0.48f),
                            CircleShape
                        )
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null
                        ) { onItemSelected(item.route) },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = item.icon,
                        contentDescription = item.label,
                        tint = settings.background,
                        modifier = Modifier.size(26.dp)
                    )
                }
            } else {
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .height(64.dp)
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null
                        ) { onItemSelected(item.route) },
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Icon(
                        imageVector = item.icon,
                        contentDescription = item.label,
                        tint = tint,
                        modifier = Modifier.size(22.dp)
                    )
                    AnimatedVisibility(visible = selected) {
                        Text(
                            text = item.label,
                            color = settings.onSurface,
                            style = MaterialTheme.typography.labelSmall,
                            maxLines = 1
                        )
                    }
                }
            }
        }
    }
}
