package com.snapglass.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.snapglass.app.navigation.SnapGlassNavHost
import com.snapglass.coreui.theme.GlassTheme
import com.snapglass.coreui.theme.SnapGlassTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SnapGlassRoot()
        }
    }
}

@Composable
private fun SnapGlassRoot() {
    SnapGlassTheme {
        val settings = GlassTheme.settings
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = settings.background
        ) {
            SnapGlassNavHost()
        }
    }
}
