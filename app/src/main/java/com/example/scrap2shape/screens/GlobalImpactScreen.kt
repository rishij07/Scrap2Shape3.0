package com.example.scrap2shape.screens

import androidx.compose.animation.core.animateIntAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.scrap2shape.utils.ImpactManager

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GlobalImpactScreen(navController: NavController) {

    // Convert Double to Int for animation
    val totalImpact = ImpactManager.totalImpact.value.toInt()

    val animatedImpact by animateIntAsState(
        targetValue = totalImpact,
        animationSpec = tween(durationMillis = 1000),
        label = ""
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Global Impact") }
            )
        }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = "Total CO₂ Saved",
                style = MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "$animatedImpact kg",
                style = MaterialTheme.typography.displayLarge,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Keep recycling to increase your global impact 🌍",
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}