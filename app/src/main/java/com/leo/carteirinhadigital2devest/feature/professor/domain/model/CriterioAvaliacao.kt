package com.leo.carteirinhadigital2devest.feature.professor.domain.model

enum class CriterioAvaliacao(val rotulo: String) {
    PRESENCA("PRESENÇA"),
    AVALIACAO("AVALIAÇÃO"),
    TRABALHOS("TRABALHOS"),
    TRABALHO_EM_EQUIPE("TRABALHO EM EQUIPE")
}

data class NotaCriterio(
    val notaMinima: Double,
    val notaAluno: Double
)
