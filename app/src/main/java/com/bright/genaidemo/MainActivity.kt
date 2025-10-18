package com.bright.genaidemo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.bright.genaidemo.feature.outdoorimage.ui.screen.ImageScreen
import com.bright.genaidemo.ui.theme.GenAIDemoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GenAIDemoTheme {
                ImageScreen()
            }
        }
    }
}