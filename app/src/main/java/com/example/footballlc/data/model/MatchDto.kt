package com.example.footballlc.data.model

import com.google.gson.annotations.SerializedName

data class MatchDto(
    @SerializedName("match_id")
    val matchId: String,
    @SerializedName("country_id")
    val countryId: String?,
    @SerializedName("country_name")
    val countryName: String?,
    @SerializedName("league_id")
    val leagueId: String?,
    @SerializedName("league_name")
    val leagueName: String?,
    @SerializedName("match_date")
    val matchDate: String?,
    @SerializedName("match_status")
    val status: String?,
    @SerializedName("match_time")
    val time: String?,

    @SerializedName("match_hometeam_name")
    val homeTeam: String?,
    @SerializedName("match_awayteam_name")
    val awayTeam: String?,

    @SerializedName("match_hometeam_score")
    val homeScore: String?,
    @SerializedName("match_awayteam_score")
    val awayScore: String?,

    @SerializedName("team_home_badge")
    val homeBadge: String?,
    @SerializedName("team_away_badge")
    val awayBadge: String?
)
