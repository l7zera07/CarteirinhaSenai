package com.leo.carteirinhadigital2devest.feature.login.domain.model

enum class Perfil {
    ALUNO,
    PROFESSOR;

    companion object {
        fun fromApi(valor: String?): Perfil =
            if (valor?.contains("PROF", ignoreCase = true) == true) PROFESSOR else ALUNO
    }
}

data class UsuarioLogado(
    val id: String,
    val nome: String,
    val matricula: String,
    val curso: String,
    val turma: String,
    val token: String,
    val perfil: Perfil = Perfil.ALUNO
) {
    val ehProfessor: Boolean
        get() = perfil == Perfil.PROFESSOR
}
