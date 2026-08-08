package com.example.skypulse.Navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.skypulse.Screen.SettingsScreen
import com.example.skypulse.Screen.WeatherScreen
import com.example.skypulse.WeatherViewModel

sealed class Screen(val route: String) {
    object Weather : Screen("weather_screen")
    object Settings : Screen("settings_screen")
}

@Composable
fun AppNavigation(viewModel: WeatherViewModel) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Weather.route
    ) {
        composable(Screen.Weather.route) {
            WeatherScreen(
                viewModel = viewModel,
                onSettingsClick = {
                    navController.navigate(Screen.Settings.route)
                }
            )
        }
        composable(Screen.Settings.route) {
            SettingsScreen(
                viewModel = viewModel, // <-- Yeh parameter pass karna zaroori hai
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}