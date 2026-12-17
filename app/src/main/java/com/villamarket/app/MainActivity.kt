package com.villamarket.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.villamarket.app.ui.theme.VillaMarketTheme
import com.villamarket.app.ui.welcome.WelcomeScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            VillaMarketTheme {
                // Navigation to the villa list will be added in the next step.
                WelcomeScreen(onBrowseClick = {})
            }
        }
    }
}
