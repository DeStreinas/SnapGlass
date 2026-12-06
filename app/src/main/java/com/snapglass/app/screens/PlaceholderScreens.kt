package com.snapglass.app.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.snapglass.coreui.components.GlassCard
import com.snapglass.coreui.theme.GlassTheme

/**
 * Shared scaffold for the four non-camera, non-settings tabs during the
 * foundation milestone: a title + a glass card explaining what lands here
 * next. Each of these becomes a real screen in milestones 4–5; for now they
 * exist so the navigation shell and design system are fully demonstrable.
 */
@Composable
private fun PlaceholderScreen(title: String, bodyText: String) {
    val settings = GlassTheme.settings
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.displayLarge,
            color = settings.onSurface
        )
        androidx.compose.foundation.layout.Spacer(Modifier.padding(top = 12.dp))
        GlassCard(modifier = Modifier.fillMaxSize().padding(top = 16.dp)) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopStart) {
                Text(
                    text = bodyText,
                    style = MaterialTheme.typography.bodyLarge,
                    color = settings.onSurfaceMuted
                )
            }
        }
    }
}

@Composable
fun ChatsScreen() = PlaceholderScreen(
    title = "Chats",
    bodyText = "Conversation list, unread indicators, search, and individual " +
        "chat threads land here in Milestone 4, rendered as GlassCard rows " +
        "over the frosted background."
)

@Composable
fun StoriesScreen() = PlaceholderScreen(
    title = "Stories",
    bodyText = "Friends' story rail, the full-bleed story viewer, and the " +
        "story creation flow land here in Milestone 4."
)

@Composable
fun FriendsScreen() = PlaceholderScreen(
    title = "Friends",
    bodyText = "Friends list, individual friend profiles, and the add-friend " +
        "flow land here in Milestone 5."
)
