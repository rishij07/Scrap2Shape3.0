package com.example.scrap2shape.dashboard

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

import com.example.scrap2shape.utils.RecyclerEarningsManager

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecyclerDashboard(navController: NavController) {

    val earnings = RecyclerEarningsManager.totalEarnings.value
    val lastWithdrawal = RecyclerEarningsManager.lastWithdrawal.value

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Recycler Dashboard") }
            )
        }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .padding(paddingValues)
                .padding(16.dp)
        ) {

            Text("Total Earnings: ₹$earnings")
            Spacer(modifier = Modifier.height(8.dp))

            Text("Last Withdrawal: ₹$lastWithdrawal")
            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    RecyclerEarningsManager.withdrawAll()
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Withdraw All Earnings")
            }
        }
    }
}