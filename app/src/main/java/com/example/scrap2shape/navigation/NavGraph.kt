package com.example.scrap2shape.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

// Import your screens
import com.example.scrap2shape.dashboard.CitizenDashboard
import com.example.scrap2shape.screens.AIDetectionScreen
import com.example.scrap2shape.screens.SubmitWasteScreen
import com.example.scrap2shape.dashboard.RecyclerDashboard
import com.example.scrap2shape.dashboard.MunicipalityDashboard
import com.example.scrap2shape.screens.GlobalImpactScreen
import com.example.scrap2shape.auth.LoginScreen
@Composable
fun AppNavGraph(navController: NavHostController) {

    NavHost(
        navController = navController,
        startDestination = "login"
    ) {

        composable("login") {
            LoginScreen(navController)
        }

        composable("citizen") {
            CitizenDashboard(navController)
        }

        composable("aidetection") {
            AIDetectionScreen(navController)
        }

        composable("submitwaste") {
            SubmitWasteScreen(navController)
        }

        composable("recycler") {
            RecyclerDashboard(navController)
        }

        composable("municipality") {
            MunicipalityDashboard(navController)
        }

        composable("globalimpact") {
            GlobalImpactScreen(navController)
        }
        composable("login") {
            LoginScreen(navController)
        }
    }
}