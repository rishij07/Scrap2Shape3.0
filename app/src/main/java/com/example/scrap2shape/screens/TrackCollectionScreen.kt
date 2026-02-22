package com.example.scrap2shape.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import kotlinx.coroutines.delay

@Composable
fun TrackCollectionScreen(
    navController: NavHostController
) {

    var status by remember { mutableStateOf("Request Received") }

    LaunchedEffect(Unit) {
        delay(2000)
        status = "Recycler Assigned 🚚"
        delay(2000)
        status = "Out for Pickup 📦"
        delay(2000)
        status = "Collected Successfully ✅"
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {

        Text(
            text = "Recycler Dashboard 🚛",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(32.dp))

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Current Status:")
                Spacer(modifier = Modifier.height(8.dp))
                Text(status)
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        OutlinedButton(
            onClick = {
                navController.navigate("login") {
                    popUpTo("home") { inclusive = true }
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Logout")
        }
    }
}