package com.example.footballlc.domain.usecase

import com.example.footballlc.domain.entity.MatchEntity
import com.example.footballlc.domain.entity.MatchInformationEntity
import com.example.footballlc.domain.entity.TeamEntity

class CombineMatchesAndTeamsUseCase {
    operator fun invoke(
        matches: List<MatchEntity>,
        teams: List<TeamEntity>
    ): List<MatchInformationEntity> {
        val badgeMap = teams.associateBy(
            keySelector = { it.name.trim().lowercase() },
            valueTransform = { it.badgeUrl }
        )

        return matches.map { match ->
            val homeName = match.homeTeam
            val awayName = match.awayTeam

            MatchInformationEntity(
                matchId = "$homeName vs $awayName - ${match.date} ${match.time}",
                team1 = homeName,
                image1 = badgeMap[homeName.trim().lowercase()],
                team2 = awayName,
                image2 = badgeMap[awayName.trim().lowercase()],
                date = match.date,
                time = match.time,
                homeScore = match.homeScore,
                awayScore = match.awayScore
            )
        }
    }
}
