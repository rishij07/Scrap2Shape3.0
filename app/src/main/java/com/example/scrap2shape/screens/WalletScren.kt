package com.example.scrap2shape.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

import com.example.scrap2shape.utils.PointsManager
import com.example.scrap2shape.utils.EcoLevelManager

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WalletScreen(navController: NavController) {

    val points = PointsManager.totalPoints.value
    val level = EcoLevelManager.getLevel(points)
    val progress = EcoLevelManager.getProgress(points)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("My Wallet") }
            )
        }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .padding(paddingValues)
                .padding(16.dp)
        ) {

            Text("Total Points: $points")
            Spacer(modifier = Modifier.height(8.dp))

            Text("Eco Level: $level")
            Spacer(modifier = Modifier.height(8.dp))

            Text("Progress: $progress%")
        }
    }
}