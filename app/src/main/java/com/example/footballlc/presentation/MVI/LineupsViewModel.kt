package com.example.footballlc.presentation.MVI

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.footballlc.domain.usecase.GetLineupsUseCase
import com.example.footballlc.domain.usecase.GetTeamsUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class LineupsViewModel(
    private val getLineupsUseCase: GetLineupsUseCase,
    private val getTeamsUseCase: GetTeamsUseCase
) : ViewModel() {

    private val _lineupsState = MutableStateFlow<LineupsUiState>(LineupsUiState.Loading)
    val lineupsState: StateFlow<LineupsUiState> = _lineupsState.asStateFlow()

    fun loadLineups(matchId: String, homeTeam: String, awayTeam: String, leagueId: Int) {
        viewModelScope.launch {
            _lineupsState.value = LineupsUiState.Loading
            try {
                val teams = getTeamsUseCase(leagueId).first()
                val lineup = getLineupsUseCase(
                    matchId = matchId,
                    homeTeamName = homeTeam,
                    awayTeamName = awayTeam,
                    teams = teams
                )
                _lineupsState.value = LineupsUiState.Success(lineup)
            } catch (e: Exception) {
                _lineupsState.value = LineupsUiState.Error(e.message ?: "Ошибка загрузки состава")
            }
        }
    }
}
