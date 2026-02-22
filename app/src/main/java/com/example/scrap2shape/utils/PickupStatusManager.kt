package com.example.scrap2shape.utils

import androidx.compose.runtime.mutableStateOf

object PickupStatusManager {

    val status = mutableStateOf("Requested")

    fun updateStatus(newStatus: String) {
        status.value = newStatus
    }
}