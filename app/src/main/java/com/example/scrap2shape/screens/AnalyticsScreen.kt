package com.example.scrap2shape.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

import com.example.scrap2shape.utils.WasteManager
import com.example.scrap2shape.utils.ImpactManager

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AnalyticsScreen(navController: NavController) {

    // ✅ Correct way
    val requests = WasteManager.requests
    val totalImpact = ImpactManager.totalImpact.value

    val totalRequests = requests.size
    val collected = requests.count { it.wasCollected }
    val pending = totalRequests - collected

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Analytics Dashboard") }
            )
        }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .padding(paddingValues)
                .padding(16.dp)
        ) {

            Text("Total Requests: $totalRequests")
            Spacer(modifier = Modifier.height(8.dp))

            Text("Collected: $collected")
            Spacer(modifier = Modifier.height(8.dp))

            Text("Pending: $pending")
            Spacer(modifier = Modifier.height(8.dp))

            Text("Total Environmental Impact: $totalImpact kg CO₂ Saved")
        }
    }
}