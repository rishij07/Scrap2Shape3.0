package com.example.scrap2shape.utils

import androidx.compose.runtime.mutableStateOf

object ImpactManager {

    var totalImpact = mutableStateOf(0.0)

    fun addImpact(value: Double) {
        totalImpact.value += value
    }
}