package com.leo.carteirinhadigital2devest.feature.turmas.presentation

import com.leo.carteirinhadigital2devest.feature.turmas.domain.model.Turma

data class TurmasUiState(
    val isLoading: Boolean = false,
    val turmas: List<Turma> = emptyList(),
    val errorMessage: String? = null
)
