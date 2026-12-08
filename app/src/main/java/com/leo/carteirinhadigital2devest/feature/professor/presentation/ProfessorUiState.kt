package com.leo.carteirinhadigital2devest.feature.professor.presentation

import com.leo.carteirinhadigital2devest.feature.professor.domain.model.AlunoTurma
import com.leo.carteirinhadigital2devest.feature.professor.domain.model.CriterioAvaliacao

data class ProfessorUiState(
    val turmaSelecionada: String? = null,
    val alunos: List<AlunoTurma> = emptyList(),
    val carregandoAlunos: Boolean = false,
    val alunoSelecionado: AlunoTurma? = null,
    val notasMinimas: Map<CriterioAvaliacao, String> = emptyMap(),
    val notasAluno: Map<CriterioAvaliacao, String> = emptyMap(),
    val salvando: Boolean = false,
    val mensagem: String? = null,
    val erro: String? = null
)
