package com.example.footballlc.domain.entity

data class LineupPlayer(
    val name: String,
    val number: String?,
    val position: String?,
    val badgeUrl: String?
)
data class MatchLineups(
    val homePlayers: List<LineupPlayer>,
    val awayPlayers: List<LineupPlayer>
)
