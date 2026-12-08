package com.leo.carteirinhadigital2devest.feature.cadastro.presentation

data class CadastroUiState(
    val nome: String = "",
    val email: String = "",
    val senha: String = "",
    val repetirSenha: String = "",
    val dataNascimento: String = "",
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val cadastroConcluido: Boolean = false
)
