package com.example.scrap2shape

data class WasteRequest(
    val id: String = "",
    val type: String = "",
    val quantity: Int = 0,
    val address: String = "",
    val wasCollected: Boolean = false
)