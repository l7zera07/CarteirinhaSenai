package com.leo.carteirinhadigital2devest.feature.professor.domain.model

data class AlunoTurma(
    val id: String,
    val nome: String
) {
    /** Nome curto exibido na tela de notas (ex.: "Thiago Enrique"). */
    val nomeCurto: String
        get() = nome.split(" ").take(2).joinToString(" ")
}
