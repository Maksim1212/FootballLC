package com.example.footballlc.domain.usecase

import com.example.footballlc.data.repository.FootballRepository
import com.example.footballlc.domain.entity.MatchInformationEntity
import com.example.footballlc.toFormattedDate
import com.example.footballlc.toFormattedTime
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class GetMatchInformationUseCase(
    private val footballRepository: FootballRepository
) {
    operator fun invoke(leagueId: Int): Flow<List<MatchInformationEntity>> {
        return footballRepository.getInformationOfMatch(leagueId = leagueId).map { matchList ->
            matchList.map { result ->
                MatchInformationEntity(
                    team1 = result.homeTeam.orEmpty(),
                    image1 = result.homeBadge,
                    team2 = result.awayTeam.orEmpty(),
                    image2 = result.awayBadge,
                    date = result.matchDate.orEmpty().toFormattedDate(),
                    time = result.time.orEmpty().toFormattedTime()
                )
            }
        }
    }
}
