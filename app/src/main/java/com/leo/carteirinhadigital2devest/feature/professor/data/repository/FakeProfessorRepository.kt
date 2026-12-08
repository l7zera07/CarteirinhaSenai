package com.leo.carteirinhadigital2devest.feature.professor.data.repository

import com.leo.carteirinhadigital2devest.feature.professor.domain.model.AlunoTurma
import com.leo.carteirinhadigital2devest.feature.professor.domain.model.CriterioAvaliacao
import com.leo.carteirinhadigital2devest.feature.professor.domain.model.NotaCriterio
import com.leo.carteirinhadigital2devest.feature.professor.domain.repository.ProfessorRepository
import kotlinx.coroutines.delay

/**
 * Dados de exemplo (iguais aos do protótipo) enquanto a API não tem
 * endpoints de alunos da turma e lançamento de notas.
 */
class FakeProfessorRepository : ProfessorRepository {

    private val alunos = listOf(
        AlunoTurma("1", "Rafael Vinícius Monteiro Azevedo"),
        AlunoTurma("2", "Camila Beatriz Nogueira Falcão"),
        AlunoTurma("3", "Thiago Enrique Barros Valença"),
        AlunoTurma("4", "Isadora Cristina Peixoto Amaral"),
        AlunoTurma("5", "Lucas Gabriel Tavares Noronha"),
        AlunoTurma("6", "Fernanda Eloá Cardoso Meireles"),
        AlunoTurma("7", "Matheus Augusto Silveira Bastos"),
        AlunoTurma("8", "Júlia Vitória Coutinho Rezende")
    )

    override suspend fun listarAlunos(turma: String): Result<List<AlunoTurma>> {
        delay(300)
        return Result.success(alunos)
    }

    override suspend fun salvarNotas(
        turma: String,
        alunoId: String,
        notas: Map<CriterioAvaliacao, NotaCriterio>
    ): Result<Unit> {
        delay(900)
        return Result.success(Unit)
    }
}
