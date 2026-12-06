package com.snapglass.coreui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.snapglass.coreui.theme.GlassTheme

/**
 * General-purpose frosted panel. Use for story tiles, chat row backgrounds,
 * profile sections — anywhere content needs to sit on a glass plate rather
 * than a flat Material surface.
 */
@Composable
fun GlassCard(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    val settings = GlassTheme.settings
    Box(
        modifier = modifier
            .liquidGlass(settings)
            .padding(16.dp)
    ) {
        content()
    }
}
