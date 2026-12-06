package com.snapglass.app.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.snapglass.app.screens.CameraScreen
import com.snapglass.app.screens.ChatsScreen
import com.snapglass.app.screens.FriendsScreen
import com.snapglass.app.screens.ProfileScreen
import com.snapglass.app.screens.StoriesScreen
import com.snapglass.coreui.components.GlassBottomNavBar
import com.snapglass.coreui.theme.GlassTheme

/**
 * Top-level nav host for the five main tabs. The bottom bar is drawn OVER
 * the content (not as a separate Scaffold slot) so screens can extend full
 * bleed behind the floating glass pill, matching Snapchat's camera-first
 * layout where the viewfinder runs edge-to-edge under the controls.
 */
@Composable
fun SnapGlassNavHost() {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route ?: Destinations.CAMERA

    Box(modifier = Modifier.fillMaxSize()) {
        NavHost(
            navController = navController,
            startDestination = Destinations.CAMERA,
            modifier = Modifier.fillMaxSize()
        ) {
            composable(Destinations.CAMERA) { CameraScreen() }
            composable(Destinations.CHATS) { ChatsScreen() }
            composable(Destinations.STORIES) { StoriesScreen() }
            composable(Destinations.FRIENDS) { FriendsScreen() }
            composable(Destinations.PROFILE) { ProfileScreen() }
        }

        GlassBottomNavBar(
            items = BottomNavItems,
            selectedRoute = currentRoute,
            onItemSelected = { route ->
                navController.navigate(route) {
                    popUpTo(navController.graph.findStartDestination().id) {
                        saveState = true
                    }
                    launchSingleTop = true
                    restoreState = true
                }
            },
            modifier = Modifier.align(Alignment.BottomCenter)
        )
    }
}
