package com.example.footballlc.domain.usecase

import com.example.footballlc.data.repository.FootballRepository
import com.example.footballlc.domain.entity.LineupPlayer
import com.example.footballlc.domain.entity.MatchLineupsEntity
import com.example.footballlc.domain.entity.TeamEntity
import kotlinx.coroutines.flow.first

class GetLineupsUseCase(
    private val repository: FootballRepository
) {
    suspend operator fun invoke(
        matchId: String,
        homeTeamName: String,
        awayTeamName: String,
        teams: List<TeamEntity>
    ): MatchLineupsEntity {
        val lineupMap = repository.getLineups(matchId).first()
        val lineupWrapper = lineupMap[matchId] ?: throw Exception("Lineup not found")

        val homeLineup = lineupWrapper.lineup.home.startingLineups
        val awayLineup = lineupWrapper.lineup.away.startingLineups

        val badgeMap = teams.associateBy(
            { it.name.trim().lowercase() },
            { it.badgeUrl }
        )

        return MatchLineupsEntity(
            homeTeamName = homeTeamName,
            homeTeamBadge = badgeMap[homeTeamName.trim().lowercase()],
            awayTeamName = awayTeamName,
            awayTeamBadge = badgeMap[awayTeamName.trim().lowercase()],
            homePlayers = homeLineup.map {
                LineupPlayer(
                    name = it.playerName ?: "",
                    number = it.playerNumber,
                    position = it.playerPosition,
                    badgeUrl = null
                )
            },
            awayPlayers = awayLineup.map {
                LineupPlayer(
                    name = it.playerName ?: "",
                    number = it.playerNumber,
                    position = it.playerPosition,
                    badgeUrl = null
                )
            }
        )
    }
}
