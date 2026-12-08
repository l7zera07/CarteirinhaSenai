package com.leo.carteirinhadigital2devest.feature.turmas.domain.model

data class Turma(
    val id: Long,
    val codigo: String,
    val curso: String,
    val semestre: String,
    val quantidadeAlunos: Int,
    val diasSemana: List<String>,
    val horarioInicio: String,
    val horarioFim: String
)
