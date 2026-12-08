package com.leo.carteirinhadigital2devest.feature.turmas.data.remote.dto

import com.leo.carteirinhadigital2devest.feature.turmas.domain.model.Turma
import kotlinx.serialization.Serializable

/** Item de GET /professores/me/turmas */
@Serializable
data class TurmaDto(
    val id: Long,
    val codigo: String,
    val curso: String = "",
    val semestre: String = "",
    val quantidadeAlunos: Int = 0,
    val diasSemana: List<String> = emptyList(),
    val horarioInicio: String = "",
    val horarioFim: String = ""
) {
    fun toDomain(): Turma = Turma(
        id = id,
        codigo = codigo,
        curso = curso,
        semestre = semestre,
        quantidadeAlunos = quantidadeAlunos,
        diasSemana = diasSemana,
        horarioInicio = horarioInicio,
        horarioFim = horarioFim
    )
}
