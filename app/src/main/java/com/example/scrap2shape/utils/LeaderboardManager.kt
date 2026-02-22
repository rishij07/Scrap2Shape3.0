package com.example.scrap2shape.utils

data class LeaderboardUser(
    val name: String,
    val points: Int
)

object LeaderboardManager {

    private val leaderboard = mutableListOf(
        LeaderboardUser("Rishi", 120),
        LeaderboardUser("Anita", 95),
        LeaderboardUser("Karan", 80)
    )

    fun getLeaderboard(): List<LeaderboardUser> {
        return leaderboard.sortedByDescending { it.points }
    }

    fun addPoints(name: String, points: Int) {
        val user = leaderboard.find { it.name == name }
        if (user != null) {
            val updated = user.copy(points = user.points + points)
            leaderboard.remove(user)
            leaderboard.add(updated)
        } else {
            leaderboard.add(LeaderboardUser(name, points))
        }
    }
}