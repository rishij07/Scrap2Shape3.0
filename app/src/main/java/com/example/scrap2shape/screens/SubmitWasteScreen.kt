package com.example.scrap2shape.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

import com.example.scrap2shape.utils.WasteManager
import com.example.scrap2shape.utils.PointsManager
import com.example.scrap2shape.utils.ImpactManager
import com.example.scrap2shape.utils.RecyclerEarningsManager

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SubmitWasteScreen(navController: NavController) {

    var wasteType by remember { mutableStateOf("") }
    var quantityInput by remember { mutableStateOf("") }
    var address by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Submit Waste") }
            )
        }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .padding(paddingValues)
                .padding(16.dp)
        ) {

            // Waste Type
            OutlinedTextField(
                value = wasteType,
                onValueChange = { wasteType = it },
                label = { Text("Waste Type (Plastic / Metal / Paper)") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Quantity
            OutlinedTextField(
                value = quantityInput,
                onValueChange = { quantityInput = it },
                label = { Text("Quantity (kg)") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Address
            OutlinedTextField(
                value = address,
                onValueChange = { address = it },
                label = { Text("Pickup Address") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = {

                    val quantityValue = quantityInput.toDoubleOrNull() ?: 0.0

                    if (wasteType.isNotBlank() &&
                        quantityValue > 0 &&
                        address.isNotBlank()
                    ) {

                        // Add waste request
                        WasteManager.addRequest(
                            type = wasteType,
                            quantity = quantityValue,
                            address = address
                        )

                        // Reward citizen
                        PointsManager.addPoints(10)

                        // Add CO2 impact
                        ImpactManager.addImpact(2.5)

                        // Add recycler earnings
                        RecyclerEarningsManager.addEarnings(50.0)

                        // Go back
                        navController.popBackStack()
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Submit Waste")
            }
        }
    }
}