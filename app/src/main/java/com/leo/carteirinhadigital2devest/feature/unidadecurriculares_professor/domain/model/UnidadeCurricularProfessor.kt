package com.leo.carteirinhadigital2devest.feature.unidadecurriculares_professor.domain.model

data class UnidadeCurricularProfessor(
    val id: Long,
    val nome: String,
    val turmaId: Long,
    val turma: String,
    val cargaHoraria: Int,
    val quantidadeAulas: Int,
    val aulasRealizadas: Int,
    val diasSemana: List<String>,
    val horarioInicio: String,
    val horarioFim: String
) {
    /** Andamento da UC: aulas realizadas / aulas previstas, sempre entre 0 e 1. */
    val progresso: Float
        get() = if (quantidadeAulas > 0) {
            (aulasRealizadas.toFloat() / quantidadeAulas).coerceIn(0f, 1f)
        } else {
            0f
        }
}
