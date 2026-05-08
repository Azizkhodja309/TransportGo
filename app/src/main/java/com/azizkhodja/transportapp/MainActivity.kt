package com.azizkhodja.transportapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.azizkhodja.transportapp.navigation.AppNavigation
import com.azizkhodja.transportapp.ui.theme.DarkNavy
import com.azizkhodja.transportapp.ui.theme.TransportGoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TransportGoTheme {
                Surface(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(DarkNavy)
                ) {
                    AppNavigation()
                }
            }
        }
    }
}
