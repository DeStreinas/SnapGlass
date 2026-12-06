package com.snapglass.app.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.snapglass.coreui.components.GlassCard
import com.snapglass.coreui.theme.AccentSwatches
import com.snapglass.coreui.theme.GlassMode
import com.snapglass.coreui.theme.GlassTheme

/**
 * Doubles as the Profile tab AND the live Liquid Glass theme showcase for
 * Milestone 2 — every control here writes straight into ThemeController, so
 * moving a slider restyles every glass surface in the app instantly, which
 * is the actual deliverable for this milestone (not just static mockups).
 * Profile fields (avatar, display name, settings list) are stubbed for
 * Milestone 5.
 */
@Composable
fun ProfileScreen() {
    val settings = GlassTheme.settings
    val controller = GlassTheme.controller

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = "Profile",
                style = MaterialTheme.typography.displayLarge,
                color = settings.onSurface,
                modifier = Modifier.padding(top = 24.dp)
            )
        }

        item {
            GlassCard(modifier = Modifier.fillMaxWidth()) {
                Column {
                    Text(
                        "Appearance",
                        style = MaterialTheme.typography.titleLarge,
                        color = settings.onSurface
                    )
                    Text(
                        "Live preview — changes apply across the whole app instantly.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = settings.onSurfaceMuted,
                        modifier = Modifier.padding(top = 4.dp, bottom = 16.dp)
                    )

                    Text("Theme mode", style = MaterialTheme.typography.titleMedium, color = settings.onSurface)
                    Row(
                        modifier = Modifier.padding(top = 8.dp, bottom = 16.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        listOf(
                            GlassMode.LIQUID_LIGHT to "Light",
                            GlassMode.LIQUID_DARK to "Dark",
                            GlassMode.AMOLED_BLACK to "AMOLED"
                        ).forEach { (mode, label) ->
                            val isSelected = settings.mode == mode
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(16.dp))
                                    .background(
                                        if (isSelected) settings.accent.copy(alpha = 0.85f)
                                        else settings.onSurfaceMuted.copy(alpha = 0.15f),
                                        RoundedCornerShape(16.dp)
                                    )
                                    .clickable { controller.setMode(mode) }
                                    .padding(horizontal = 16.dp, vertical = 10.dp)
                            ) {
                                Text(
                                    label,
                                    color = if (isSelected) settings.background else settings.onSurface,
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            }
                        }
                    }

                    Text("Accent color", style = MaterialTheme.typography.titleMedium, color = settings.onSurface)
                    Row(
                        modifier = Modifier.padding(top = 8.dp, bottom = 16.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        AccentSwatches.forEach { swatch ->
                            Box(
                                modifier = Modifier
                                    .size(36.dp)
                                    .clip(CircleShape)
                                    .background(swatch, CircleShape)
                                    .border(
                                        width = if (settings.accent == swatch) 3.dp else 0.dp,
                                        color = settings.onSurface,
                                        shape = CircleShape
                                    )
                                    .clickable { controller.setAccent(swatch) }
                            )
                        }
                    }

                    LabeledSlider(
                        label = "Transparency",
                        value = settings.transparency,
                        onChange = controller::setTransparency,
                        onSurface = settings.onSurface,
                        accent = settings.accent
                    )
                    LabeledSlider(
                        label = "Blur intensity",
                        value = (settings.blurRadius.value / 48f).coerceIn(0f, 1f),
                        onChange = { controller.setBlurRadius(it * 48f) },
                        onSurface = settings.onSurface,
                        accent = settings.accent
                    )
                    LabeledSlider(
                        label = "Corner roundness",
                        value = ((settings.cornerRadius.value - 8f) / 32f).coerceIn(0f, 1f),
                        onChange = { controller.setCornerRadius(8f + it * 32f) },
                        onSurface = settings.onSurface,
                        accent = settings.accent
                    )
                }
            }
        }

        item {
            GlassCard(modifier = Modifier.fillMaxWidth()) {
                Column {
                    Text(
                        "Account",
                        style = MaterialTheme.typography.titleLarge,
                        color = settings.onSurface
                    )
                    Text(
                        "Avatar, display name, and account settings land here in Milestone 5.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = settings.onSurfaceMuted,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun LabeledSlider(
    label: String,
    value: Float,
    onChange: (Float) -> Unit,
    onSurface: androidx.compose.ui.graphics.Color,
    accent: androidx.compose.ui.graphics.Color
) {
    Column(modifier = Modifier.padding(bottom = 8.dp)) {
        Text(label, style = MaterialTheme.typography.bodyMedium, color = onSurface)
        Slider(
            value = value,
            onValueChange = onChange,
            colors = SliderDefaults.colors(
                thumbColor = accent,
                activeTrackColor = accent
            )
        )
    }
}
