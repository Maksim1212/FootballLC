package com.example.footballlc.data.repository

import com.example.footballlc.data.model.LineupWrapperDto
import com.example.footballlc.data.model.MatchDto
import com.example.footballlc.data.model.TeamDto
import com.example.footballlc.data.network.FootballApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import java.time.LocalDate
import java.time.format.DateTimeFormatter

class FootballRepository(
    private val footballApi: FootballApi
) {

    fun getInformationOfMatch(
        leagueId: Int,
        countryId: Int? = null,
        teamId: Int? = null,
        timezone: String? = null
    ): Flow<List<MatchDto>> = flow {
        val today = LocalDate.now()
        val formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd")
        val from = today.format(formatter)
        val to = today.plusDays(10).format(formatter)

        val matches = footballApi.getEvents(
            from = from,
            to = to,
            leagueId = leagueId,
            countryId = countryId,
            teamId = teamId,
            timezone = timezone
        )

        emit(matches)
    }

    fun getTeamsFlow(leagueId: Int): Flow<List<TeamDto>> = flow {
        emit(footballApi.getTeams(leagueId = leagueId))
    }

    fun getLineups(matchId: String): Flow<Map<String, LineupWrapperDto>> = flow {
        emit(footballApi.getLineups(matchId = matchId))
    }
}
