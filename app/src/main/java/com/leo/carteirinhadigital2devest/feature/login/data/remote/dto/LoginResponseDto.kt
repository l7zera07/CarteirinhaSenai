package com.leo.carteirinhadigital2devest.feature.login.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class LoginResponseDto(
    val id: String,
    val nome: String,
    val matricula: String = "",
    val curso: String = "",
    val turma: String = "",
    val token: String,
    // O perfil pode chegar com qualquer um destes nomes; professores costumam
    // não ter turma/curso/matrícula, por isso esses campos são opcionais.
    val perfil: String? = null,
    val tipo: String? = null,
    val role: String? = null
) {
    val perfilBruto: String?
        get() = perfil ?: tipo ?: role
}
