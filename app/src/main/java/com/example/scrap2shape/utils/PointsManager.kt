package com.example.scrap2shape.utils

import androidx.compose.runtime.mutableStateOf

object PointsManager {

    var totalPoints = mutableStateOf(0)

    fun addPoints(value: Int) {
        totalPoints.value += value
    }
}