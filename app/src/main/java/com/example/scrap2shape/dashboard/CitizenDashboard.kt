package com.example.scrap2shape.dashboard

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.scrap2shape.utils.EcoLevelManager
import com.example.scrap2shape.utils.ImpactManager
import com.example.scrap2shape.utils.PointsManager
import androidx.compose.material3.ExperimentalMaterial3Api
import com.example.scrap2shape.dashboard.CitizenDashboard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CitizenDashboard(navController: NavController) {

    val points = PointsManager.totalPoints.value
    val totalImpact = ImpactManager.totalImpact.value
    val progress = EcoLevelManager.getProgress(points)
    val level = EcoLevelManager.getLevel(points)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Citizen Dashboard") }
            )
        }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {

            // 📊 Stats Section
            Text("Points: $points")
            Spacer(modifier = Modifier.height(8.dp))

            Text("Total Impact: $totalImpact kg CO₂ Saved")
            Spacer(modifier = Modifier.height(8.dp))

            Text("Eco Level: $level")
            Spacer(modifier = Modifier.height(8.dp))

            Text("Progress: ${(progress * 100).toInt()}%")
            Spacer(modifier = Modifier.height(16.dp))

            Divider()

            Spacer(modifier = Modifier.height(24.dp))

            // 🤖 AI Detection
            Button(
                onClick = {
                    navController.navigate("aidetection")
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("AI Waste Detection")
            }

            Spacer(modifier = Modifier.height(12.dp))

            // 📤 Submit Waste
            Button(
                onClick = {
                    navController.navigate("submitwaste")
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Submit Waste / Upload Photo")
            }

            Spacer(modifier = Modifier.height(12.dp))

            // ♻ Recycler Dashboard
            Button(
                onClick = {
                    navController.navigate("recycler")
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Recycler Dashboard")
            }

            Spacer(modifier = Modifier.height(12.dp))

            // 🏢 Municipality Dashboard
            Button(
                onClick = {
                    navController.navigate("municipality")
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Municipality Dashboard")
            }

            Spacer(modifier = Modifier.height(12.dp))

            // 🌍 Global Impact
            Button(
                onClick = {
                    navController.navigate("globalimpact")
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Global Impact")
            }
        }
    }
}