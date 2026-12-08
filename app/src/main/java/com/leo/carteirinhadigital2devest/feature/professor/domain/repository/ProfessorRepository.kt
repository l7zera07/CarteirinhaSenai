package com.leo.carteirinhadigital2devest.feature.professor.domain.repository

import com.leo.carteirinhadigital2devest.feature.professor.domain.model.AlunoTurma
import com.leo.carteirinhadigital2devest.feature.professor.domain.model.CriterioAvaliacao
import com.leo.carteirinhadigital2devest.feature.professor.domain.model.NotaCriterio

/**
 * Alunos da turma e lançamento de notas.
 * A API ainda não define endpoints para isso, então só existe a implementação de exemplo.
 * (Turmas e UCs do professor NÃO passam por aqui: vêm da API real em feature/turmas.)
 */
interface ProfessorRepository {
    suspend fun listarAlunos(turma: String): Result<List<AlunoTurma>>

    suspend fun salvarNotas(
        turma: String,
        alunoId: String,
        notas: Map<CriterioAvaliacao, NotaCriterio>
    ): Result<Unit>
}
