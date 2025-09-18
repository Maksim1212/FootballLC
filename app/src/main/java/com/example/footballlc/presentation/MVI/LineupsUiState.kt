package com.example.footballlc.presentation.MVI

import com.example.footballlc.domain.entity.MatchLineupsEntity

sealed class LineupsUiState {
    object Loading : LineupsUiState()
    data class Success(val data: MatchLineupsEntity) : LineupsUiState()
    data class Error(val message: String) : LineupsUiState()
}
