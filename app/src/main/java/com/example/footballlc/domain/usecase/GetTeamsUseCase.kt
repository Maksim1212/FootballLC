package com.example.footballlc.domain.usecase

import com.example.footballlc.data.repository.FootballRepository
import com.example.footballlc.domain.entity.TeamEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class GetTeamsUseCase(private val repository: FootballRepository) {
    operator fun invoke(leagueId: Int): Flow<List<TeamEntity>> =
        repository.getTeamsFlow(leagueId)
            .map { list ->
                list.map { dto ->
                    TeamEntity(
                        name = dto.teamName,
                        badgeUrl = dto.teamBadge
                    )
                }
            }
}
