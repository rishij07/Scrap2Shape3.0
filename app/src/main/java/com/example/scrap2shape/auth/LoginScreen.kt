package com.example.scrap2shape.auth

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginScreen(navController: NavController) {

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var selectedRole by remember { mutableStateOf("Citizen") }
    var errorMessage by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Scrap2Shape Login") }
            )
        }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(24.dp)
        ) {

            Spacer(modifier = Modifier.height(32.dp))

            // Email
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Email") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Password
            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("Password") },
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text("Login As")

            Spacer(modifier = Modifier.height(8.dp))

            // Role Selection
            Row {
                RadioButton(
                    selected = selectedRole == "Citizen",
                    onClick = { selectedRole = "Citizen" }
                )
                Text("Citizen", modifier = Modifier.padding(top = 12.dp))

                Spacer(modifier = Modifier.width(16.dp))

                RadioButton(
                    selected = selectedRole == "Recycler",
                    onClick = { selectedRole = "Recycler" }
                )
                Text("Recycler", modifier = Modifier.padding(top = 12.dp))

                Spacer(modifier = Modifier.width(16.dp))

                RadioButton(
                    selected = selectedRole == "Municipality",
                    onClick = { selectedRole = "Municipality" }
                )
                Text("Municipality", modifier = Modifier.padding(top = 12.dp))
            }

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = {

                    if (email.isBlank() || password.isBlank()) {
                        errorMessage = "Please enter email and password"
                    } else {

                        when (selectedRole) {
                            "Citizen" -> navController.navigate("citizen")
                            "Recycler" -> navController.navigate("recycler")
                            "Municipality" -> navController.navigate("municipality")
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Login")
            }

            Spacer(modifier = Modifier.height(16.dp))

            if (errorMessage.isNotEmpty()) {
                Text(
                    text = errorMessage,
                    color = MaterialTheme.colorScheme.error
                )
            }
        }
    }
}