package com.leo.carteirinhadigital2devest.feature.unidadecurriculares_professor.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.leo.carteirinhadigital2devest.feature.unidadecurriculares_professor.domain.repository.UnidadeCurricularProfessorRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class UnidadeCurricularProfessorViewModel(
    private val repository: UnidadeCurricularProfessorRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(UnidadeCurricularProfessorUiState())
    val uiState: StateFlow<UnidadeCurricularProfessorUiState> = _uiState.asStateFlow()

    fun carregar() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }

            repository.listar()
                .onSuccess { unidades ->
                    _uiState.update {
                        it.copy(isLoading = false, unidades = unidades)
                    }
                }
                .onFailure { throwable ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            unidades = emptyList(),
                            errorMessage = throwable.message
                                ?: "Erro ao carregar as unidades curriculares."
                        )
                    }
                }
        }
    }
}
