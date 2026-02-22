package com.example.scrap2shape.utils

import androidx.compose.runtime.mutableStateOf

object RecyclerEarningsManager {

    var totalEarnings = mutableStateOf(0.0)
    var lastWithdrawal = mutableStateOf(0.0)

    fun addEarnings(amount: Double) {
        totalEarnings.value += amount
    }

    fun withdrawAll() {
        lastWithdrawal.value = totalEarnings.value
        totalEarnings.value = 0.0
    }

    fun resetEarnings() {
        totalEarnings.value = 0.0
        lastWithdrawal.value = 0.0
    }
}