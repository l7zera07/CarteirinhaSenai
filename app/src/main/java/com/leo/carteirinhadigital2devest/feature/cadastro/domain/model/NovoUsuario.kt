package com.leo.carteirinhadigital2devest.feature.cadastro.domain.model

data class NovoUsuario(
    val nome: String,
    val email: String,
    val senha: String,
    val dataNascimento: String
)
