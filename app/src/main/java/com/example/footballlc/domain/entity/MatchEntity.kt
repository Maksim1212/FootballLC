package com.example.footballlc.domain.entity

data class MatchEntity(
    val homeTeam: String,
    val awayTeam: String,
    val date: String,
    val time: String,
    val homeScore: String? = null,
    val awayScore: String? = null
)
