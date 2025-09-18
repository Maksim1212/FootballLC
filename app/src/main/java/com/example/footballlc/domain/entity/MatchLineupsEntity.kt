package com.example.footballlc.domain.entity

data class MatchLineupsEntity(
    val homeTeamName: String,
    val homeTeamBadge: String?,
    val awayTeamName: String,
    val awayTeamBadge: String?,
    val homePlayers: List<LineupPlayer>,
    val awayPlayers: List<LineupPlayer>
)
