package com.leo.carteirinhadigital2devest.feature.turmas.presentation.factory

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.leo.carteirinhadigital2devest.feature.turmas.domain.repository.TurmaRepository
import com.leo.carteirinhadigital2devest.feature.turmas.presentation.TurmasViewModel

class TurmasViewModelFactory(
    private val repository: TurmaRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(TurmasViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return TurmasViewModel(repository = repository) as T
        }
        throw IllegalArgumentException("ViewModel desconhecido: ${modelClass.name}")
    }
}
