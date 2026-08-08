package com.example.skypulse

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.core.view.WindowCompat
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.skypulse.Navigation.AppNavigation
import com.example.skypulse.ui.theme.SkyPulseTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        WindowCompat.getInsetsController(window, window.decorView).isAppearanceLightStatusBars = false

        setContent {
            val viewModel: WeatherViewModel = viewModel()

            // DarkTheme ko viewModel ki state ke sath link kar diya hai
            SkyPulseTheme(darkTheme = viewModel.isDarkMode) {
                AppNavigation(viewModel = viewModel)
            }
        }
    }
}