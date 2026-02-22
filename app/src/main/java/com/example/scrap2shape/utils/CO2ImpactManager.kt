package com.example.scrap2shape.utils

import androidx.compose.runtime.mutableStateOf

object CO2ImpactManager {

    // Total CO2 saved in kg
    var totalCO2Saved = mutableStateOf(0.0)

    fun addImpact(wasteType: String, quantityKg: Double) {

        val co2PerKg = when (wasteType.lowercase()) {
            "plastic" -> 6.0
            "paper" -> 3.0
            "metal" -> 9.0
            "glass" -> 2.0
            else -> 1.5
        }

        val impact = quantityKg * co2PerKg
        totalCO2Saved.value += impact
    }
}