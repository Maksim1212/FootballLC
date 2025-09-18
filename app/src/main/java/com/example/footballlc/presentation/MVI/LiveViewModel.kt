package com.example.footballlc.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.footballlc.domain.entity.MatchInformationEntity
import com.example.footballlc.domain.usecase.GetMatchInformationUseCase
import com.example.footballlc.presentation.MVI.HomeMatch
import com.example.footballlc.presentation.MVI.LiveUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class LiveViewModel(
    private val getMatchInformationUseCase: GetMatchInformationUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(LiveUiState())
    val state: StateFlow<LiveUiState> = _state

    private val leagueMap = mapOf(
        "ЛЧ" to 2,
        "БЛ" to 4,
        "АПЛ" to 152
    )

    init {
        loadMatches(leagueMap["АПЛ"] ?: 152)
    }

    fun loadMatches(leagueId: Int) {
        viewModelScope.launch {
            getMatchInformationUseCase(leagueId)
                .onStart {
                    _state.update { currentState ->
                        currentState.copy(
                            isLoading = true,
                            errorMessage = null,
                            matches = emptyList()
                        )
                    }
                }
                .catch { e ->
                    _state.update { currentState ->
                        currentState.copy(
                            isLoading = false,
                            errorMessage = e.message ?: "Неизвестная ошибка",
                            matches = emptyList()
                        )
                    }
                }
                .collect { matchEntities ->
                    val homeMatches = matchEntities.map { it.toHomeMatch() }
                    _state.update { currentState ->
                        currentState.copy(
                            isLoading = false,
                            matches = homeMatches,
                            errorMessage = null
                        )
                    }
                }
        }
    }

    fun onLeagueSelected(leagueName: String) {
        leagueMap[leagueName]?.let {
            loadMatches(it)
        }
    }
}

fun MatchInformationEntity.toHomeMatch(): HomeMatch {
    return HomeMatch(
        team1 = this.team1,
        image1 = this.image1.orEmpty(),
        team2 = this.team2,
        image2 = this.image2.orEmpty(),
        date = this.date,
        time = this.time
    )
}
