package com.leo.carteirinhadigital2devest.feature.unidadecurriculares_professor.data.remote.dto

import com.leo.carteirinhadigital2devest.feature.unidadecurriculares_professor.domain.model.UnidadeCurricularProfessor
import kotlinx.serialization.Serializable

/** Item de GET /professores/me/unidades-curriculares */
@Serializable
data class UnidadeCurricularProfessorDto(
    val id: Long,
    val nome: String,
    val turmaId: Long,
    val turma: String,
    val cargaHoraria: Int = 0,
    val quantidadeAulas: Int = 0,
    val aulasRealizadas: Int = 0,
    val diasSemana: List<String> = emptyList(),
    val horarioInicio: String = "",
    val horarioFim: String = ""
) {
    fun toDomain(): UnidadeCurricularProfessor = UnidadeCurricularProfessor(
        id = id,
        nome = nome,
        turmaId = turmaId,
        turma = turma,
        cargaHoraria = cargaHoraria,
        quantidadeAulas = quantidadeAulas,
        aulasRealizadas = aulasRealizadas,
        diasSemana = diasSemana,
        horarioInicio = horarioInicio,
        horarioFim = horarioFim
    )
}
