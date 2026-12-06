package com.snapglass.app.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Cameraswitch
import androidx.compose.material.icons.filled.Photo
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.snapglass.coreui.components.liquidGlassAuto
import com.snapglass.coreui.theme.GlassTheme

/**
 * Camera tab placeholder for the foundation milestone. This is intentionally
 * NOT wired to CameraX yet — that's Milestone 3. What's real here is the
 * floating-glass control layout: a gallery button, a capture shutter, and a
 * flip-camera button, all sitting on glass pills over a mock viewfinder, so
 * the design language is validated against the one screen that needs the
 * heaviest transparency (a live feed behind the controls).
 */
@Composable
fun CameraScreen() {
    val settings = GlassTheme.settings
    Box(modifier = Modifier.fillMaxSize()) {
        // Mock viewfinder — swapped for an actual CameraX PreviewView in Milestone 3.
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(androidx.compose.ui.graphics.Color(0xFF1A1A1C)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Camera preview\n(CameraX wiring — Milestone 3)",
                style = MaterialTheme.typography.bodyMedium,
                color = settings.onSurfaceMuted,
                textAlign = androidx.compose.ui.text.style.TextAlign.Center
            )
        }

        Row(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 110.dp, start = 32.dp, end = 32.dp)
                .liquidGlassAuto(cornerRadius = 40.dp)
                .padding(horizontal = 24.dp, vertical = 14.dp),
            horizontalArrangement = androidx.compose.foundation.layout.Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Filled.Photo,
                contentDescription = "Gallery",
                tint = settings.onSurface,
                modifier = Modifier.size(28.dp)
            )
            Box(
                modifier = Modifier
                    .padding(horizontal = 32.dp)
                    .size(64.dp)
                    .clip(CircleShape)
                    .background(settings.accent.copy(alpha = 0.95f), CircleShape)
            )
            Icon(
                imageVector = Icons.Filled.Cameraswitch,
                contentDescription = "Flip camera",
                tint = settings.onSurface,
                modifier = Modifier.size(28.dp)
            )
        }
    }
}
