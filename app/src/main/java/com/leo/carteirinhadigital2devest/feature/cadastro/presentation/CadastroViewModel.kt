package com.leo.carteirinhadigital2devest.feature.cadastro.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.leo.carteirinhadigital2devest.feature.cadastro.domain.model.NovoUsuario
import com.leo.carteirinhadigital2devest.feature.cadastro.domain.repository.CadastroRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class CadastroViewModel(
    private val repository: CadastroRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(CadastroUiState())
    val uiState: StateFlow<CadastroUiState> = _uiState.asStateFlow()

    fun onNomeChange(valor: String) = _uiState.update { it.copy(nome = valor, errorMessage = null) }
    fun onEmailChange(valor: String) = _uiState.update { it.copy(email = valor, errorMessage = null) }
    fun onSenhaChange(valor: String) = _uiState.update { it.copy(senha = valor, errorMessage = null) }
    fun onRepetirSenhaChange(valor: String) =
        _uiState.update { it.copy(repetirSenha = valor, errorMessage = null) }

    fun onDataNascimentoChange(valor: String) =
        _uiState.update { it.copy(dataNascimento = valor, errorMessage = null) }

    fun consumirConclusao() = _uiState.update { it.copy(cadastroConcluido = false) }

    fun cadastrar() {
        val estado = _uiState.value
        val erro = validar(estado)
        if (erro != null) {
            _uiState.update { it.copy(errorMessage = erro) }
            return
        }

        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            repository.cadastrar(
                NovoUsuario(
                    nome = estado.nome.trim(),
                    email = estado.email.trim(),
                    senha = estado.senha,
                    dataNascimento = estado.dataNascimento
                )
            )
                .onSuccess {
                    _uiState.value = CadastroUiState(cadastroConcluido = true)
                }
                .onFailure { throwable ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = throwable.message ?: "Erro ao criar conta."
                        )
                    }
                }
        }
    }

    private fun validar(estado: CadastroUiState): String? = when {
        estado.nome.isBlank() ||
            estado.email.isBlank() ||
            estado.senha.isBlank() ||
            estado.repetirSenha.isBlank() ||
            estado.dataNascimento.isBlank() -> "Preencha todos os campos"

        !EMAIL_REGEX.matches(estado.email.trim()) -> "Informe um e-mail válido"
        estado.senha.length < 6 -> "A senha deve ter pelo menos 6 caracteres"
        estado.senha != estado.repetirSenha -> "As senhas não conferem"
        else -> null
    }

    private companion object {
        val EMAIL_REGEX = Regex("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")
    }
}
