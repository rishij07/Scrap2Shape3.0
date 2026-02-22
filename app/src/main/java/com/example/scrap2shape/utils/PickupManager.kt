package com.example.scrap2shape.utils

data class UserWaste(
    val name: String,
    var totalWaste: Double
)

object PickupManager {

    private val wasteList = mutableListOf<UserWaste>()

    fun addWaste(name: String, weight: Double) {
        val user = wasteList.find { it.name == name }
        if (user != null) {
            user.totalWaste += weight
        } else {
            wasteList.add(UserWaste(name, weight))
        }
    }

    fun getTotalWaste(): Double {
        return wasteList.sumOf { it.totalWaste }
    }

    fun getTotalWaste(name: String): Double {
        return wasteList.find { it.name == name }?.totalWaste ?: 0.0
    }

    fun getLeaderboard(): List<UserWaste> {
        return wasteList.sortedByDescending { it.totalWaste }
    }
}