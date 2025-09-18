package com.example.footballlc.presentation.MVI

import androidx.compose.runtime.Stable
import com.example.footballlc.domain.entity.MatchInformationEntity

sealed interface LiveUiState {

    data class Success(
        val list: List<MatchInformationEntity>
    ) : LiveUiState

    data object Loading : LiveUiState
    data class Error(val message: String) : LiveUiState
}

@Stable
data class HomeMatch(
    val id: String,
    val team1: String,
    val badgeUrl1: String?,
    val team2: String,
    val badgeUrl2: String?,
    val date: String,
    val time: String
)
