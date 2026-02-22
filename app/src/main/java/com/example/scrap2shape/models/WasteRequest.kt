package com.example.scrap2shape.models

data class WasteRequest(
    val id: String,
    val type: String,
    val quantity: Int,
    val address: String,
    val wasCollected: Boolean = false
)