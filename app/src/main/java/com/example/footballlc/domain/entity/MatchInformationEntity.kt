package com.example.footballlc.domain.entity

data class MatchInformationEntity(
    val matchId: String,
    val team1: String,
    val image1: String?,
    val team2: String,
    val image2: String?,
    val date: String,
    val time: String,
    val homeScore: String?,
    val awayScore: String?
)
