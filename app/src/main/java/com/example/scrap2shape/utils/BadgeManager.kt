package com.example.scrap2shape.utils

object BadgeManager {

    fun getBadges(points: Int): List<String> {
        val badges = mutableListOf<String>()

        if (points >= 50) badges.add("🌱 Eco Starter")
        if (points >= 100) badges.add("🌍 Green Warrior")
        if (points >= 200) badges.add("🏆 Eco Champion")
        if (points >= 500) badges.add("🔥 Sustainability Hero")

        return badges
    }
}