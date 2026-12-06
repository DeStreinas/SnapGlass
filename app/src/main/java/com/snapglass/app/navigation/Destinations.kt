package com.snapglass.app.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.ChatBubble
import androidx.compose.material.icons.filled.People
import com.snapglass.coreui.components.GlassNavItem

object Destinations {
    const val CAMERA = "camera"
    const val CHATS = "chats"
    const val STORIES = "stories"
    const val FRIENDS = "friends"
    const val PROFILE = "profile"
}

val BottomNavItems = listOf(
    GlassNavItem(Destinations.CHATS, "Chats", Icons.Filled.ChatBubble),
    GlassNavItem(Destinations.STORIES, "Stories", Icons.Filled.AutoStories),
    GlassNavItem(Destinations.CAMERA, "Camera", Icons.Filled.CameraAlt, isCameraTab = true),
    GlassNavItem(Destinations.FRIENDS, "Friends", Icons.Filled.People),
    GlassNavItem(Destinations.PROFILE, "Profile", Icons.Filled.AccountCircle)
)
