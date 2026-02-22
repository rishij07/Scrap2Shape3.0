package com.example.scrap2shape.utils

import androidx.compose.runtime.mutableStateListOf

data class WasteRequest(
    val type: String,
    val quantity: Double,
    val address: String,
    var wasCollected: Boolean = false
)

object WasteManager {

    var requests = mutableStateListOf<WasteRequest>()

    fun addRequest(
        type: String,
        quantity: Double,
        address: String
    ) {
        requests.add(
            WasteRequest(
                type = type,
                quantity = quantity,
                address = address
            )
        )
    }
}