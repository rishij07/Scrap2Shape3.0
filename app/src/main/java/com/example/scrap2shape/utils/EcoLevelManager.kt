package com.example.scrap2shape.utils

object EcoLevelManager {

    fun getLevel(points: Int): String {
        return when {
            points >= 200 -> "Eco Champion 🌍"
            points >= 100 -> "Green Warrior 🌱"
            points >= 50 -> "Eco Starter 🍃"
            else -> "Beginner ♻"
        }
    }

    fun getProgress(points: Int): Float {
        return when {
            points >= 200 -> 1f
            points >= 100 -> (points - 100) / 100f
            points >= 50 -> (points - 50) / 50f
            else -> points / 50f
        }
    }
}