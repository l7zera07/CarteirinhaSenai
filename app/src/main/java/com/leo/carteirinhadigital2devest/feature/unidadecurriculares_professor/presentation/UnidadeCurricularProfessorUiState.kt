package com.leo.carteirinhadigital2devest.feature.unidadecurriculares_professor.presentation

import com.leo.carteirinhadigital2devest.feature.unidadecurriculares_professor.domain.model.UnidadeCurricularProfessor

data class UnidadeCurricularProfessorUiState(
    val isLoading: Boolean = false,
    val unidades: List<UnidadeCurricularProfessor> = emptyList(),
    val errorMessage: String? = null
)
