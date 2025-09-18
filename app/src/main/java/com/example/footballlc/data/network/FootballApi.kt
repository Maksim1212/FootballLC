package com.example.footballlc.data.network

import com.example.footballlc.BuildConfig
import com.example.footballlc.data.model.LineupWrapperDto
import com.example.footballlc.data.model.MatchDto
import com.example.footballlc.data.model.TeamDto
import retrofit2.http.GET
import retrofit2.http.Query

interface FootballApi {
    @GET("/")
    suspend fun getEvents(
        @Query("action") action: String = "get_events",
        @Query("from") from: String,
        @Query("to") to: String,
        @Query("league_id") leagueId: Int? = null,
        @Query("country_id") countryId: Int? = null,
        @Query("team_id") teamId: Int? = null,
        @Query("timezone") timezone: String? = null,
        @Query("APIkey") apiKey: String = BuildConfig.API_KEY
    ): List<MatchDto>

    @GET("/")
    suspend fun getTeams(
        @Query("action") action: String = "get_teams",
        @Query("league_id") leagueId: Int,
        @Query("APIkey") apiKey: String = BuildConfig.API_KEY
    ): List<TeamDto>

    @GET("/")
    suspend fun getLineups(
        @Query("action") action: String = "get_lineups",
        @Query("match_id") matchId: String,
        @Query("APIkey") apiKey: String = BuildConfig.API_KEY
    ): Map<String, LineupWrapperDto>
}
