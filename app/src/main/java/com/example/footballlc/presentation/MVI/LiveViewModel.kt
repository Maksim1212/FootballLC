package com.example.footballlc.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.footballlc.domain.entity.MatchInformationEntity
import com.example.footballlc.domain.usecase.CombineMatchesAndTeamsUseCase
import com.example.footballlc.domain.usecase.GetMatchesUseCase
import com.example.footballlc.domain.usecase.GetTeamsUseCase
import com.example.footballlc.presentation.MVI.HomeMatch
import com.example.footballlc.presentation.MVI.LiveUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.launch

class LiveViewModel(
    private val getMatchesUseCase: GetMatchesUseCase,
    private val getTeamsUseCase: GetTeamsUseCase,
    private val combineUseCase: CombineMatchesAndTeamsUseCase
) : ViewModel() {

    private val _state = MutableStateFlow<LiveUiState>(LiveUiState.Loading)
    val state: StateFlow<LiveUiState> = _state.asStateFlow()

    private val leagueMap = mapOf(
        "ЛЧ" to 2,
        "БЛ" to 4,
        "АПЛ" to 152
    )

    private var currentLeagueId: Int = leagueMap["АПЛ"] ?: 152

    init {
        loadMatches(currentLeagueId)
    }

    fun loadMatches(leagueId: Int) {
        viewModelScope.launch {
            combine(
                getMatchesUseCase(leagueId),
                getTeamsUseCase(leagueId)
            ) { matches, teams -> combineUseCase(matches, teams) }
                .onStart { _state.value = LiveUiState.Loading }
                .catch { e -> _state.value = LiveUiState.Error(e.message ?: "Ошибка") }
                .collect { combinedMatches -> _state.value = LiveUiState.Success(combinedMatches) }
        }
    }

    fun onLeagueSelected(leagueName: String) {
        leagueMap[leagueName]?.let {
            currentLeagueId = it
            loadMatches(it)
        }
    }
}

fun MatchInformationEntity.toHomeMatch(): HomeMatch {
    return HomeMatch(
        id = "$team1 vs $team2 - $date $time",
        team1 = team1,
        badgeUrl1 = image1,
        team2 = team2,
        badgeUrl2 = image2,
        date = date,
        time = time
    )
}
