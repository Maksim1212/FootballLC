package com.example.footballlc.domain.usecase

import com.example.footballlc.data.repository.FootballRepository
import com.example.footballlc.domain.entity.MatchEntity
import com.example.footballlc.toFormattedDate
import com.example.footballlc.toFormattedTime
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class GetMatchesUseCase(private val repository: FootballRepository) {
    operator fun invoke(leagueId: Int): Flow<List<MatchEntity>> =
        repository.getInformationOfMatch(leagueId)
            .map { list ->
                list.map { dto ->
                    MatchEntity(
                        homeTeam = dto.homeTeam.orEmpty(),
                        awayTeam = dto.awayTeam.orEmpty(),
                        date = dto.matchDate.orEmpty().toFormattedDate(),
                        time = dto.time.orEmpty().toFormattedTime(),
                        homeScore = dto.homeScore,
                        awayScore = dto.awayScore
                    )
                }
            }
}
