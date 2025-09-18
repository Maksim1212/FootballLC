package com.example.footballlc.data.model

import com.google.gson.annotations.SerializedName

data class LineupPlayerDto(
    @SerializedName("lineup_player")
    val playerName: String?,
    @SerializedName("lineup_number")
    val playerNumber: String?,
    @SerializedName("lineup_position")
    val playerPosition: String?,
    @SerializedName("player_photo")
    val playerPhoto: String?
)

data class SideLineupDto(
    @SerializedName("starting_lineups")
    val startingLineups: List<LineupPlayerDto>
)

data class LineupHomeAwayDto(
    @SerializedName("home")
    val home: SideLineupDto,
    @SerializedName("away")
    val away: SideLineupDto
)

data class LineupWrapperDto(
    @SerializedName("lineup")
    val lineup: LineupHomeAwayDto
)
