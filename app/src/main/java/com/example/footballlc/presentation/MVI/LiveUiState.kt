package com.example.footballlc.presentation.MVI

import androidx.compose.runtime.Stable

@Stable
data class LiveUiState(
    val isLoading: Boolean = false,
    val matches: List<HomeMatch> = emptyList(),
    val errorMessage: String? = null
)

@Stable
data class HomeMatch(
    val team1: String = "",
    val team2: String = "",
    val image1: String = "",
    val image2: String = "",
    val date: String = "",
    val time: String = ""
)
