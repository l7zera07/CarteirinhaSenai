package com.leo.carteirinhadigital2devest.feature.professor.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.leo.carteirinhadigital2devest.feature.professor.domain.model.AlunoTurma
import com.leo.carteirinhadigital2devest.feature.professor.domain.model.CriterioAvaliacao
import com.leo.carteirinhadigital2devest.feature.professor.domain.model.NotaCriterio
import com.leo.carteirinhadigital2devest.feature.professor.domain.repository.ProfessorRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * Guarda a escolha do professor ao longo do fluxo: turma -> aluno -> notas.
 * Fica no nível do NavHost para sobreviver à navegação entre as telas.
 */
class ProfessorViewModel(
    private val repository: ProfessorRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(ProfessorUiState())
    val uiState: StateFlow<ProfessorUiState> = _uiState.asStateFlow()

    fun selecionarTurma(turma: String) {
        _uiState.update {
            it.copy(
                turmaSelecionada = turma,
                alunos = emptyList(),
                alunoSelecionado = null,
                carregandoAlunos = true,
                erro = null,
                mensagem = null
            )
        }
        viewModelScope.launch {
            repository.listarAlunos(turma)
                .onSuccess { alunos ->
                    _uiState.update { it.copy(carregandoAlunos = false, alunos = alunos) }
                }
                .onFailure { throwable ->
                    _uiState.update {
                        it.copy(
                            carregandoAlunos = false,
                            erro = throwable.message ?: "Erro ao carregar alunos."
                        )
                    }
                }
        }
    }

    fun selecionarAluno(aluno: AlunoTurma) {
        _uiState.update {
            it.copy(
                alunoSelecionado = aluno,
                notasMinimas = emptyMap(),
                notasAluno = emptyMap(),
                erro = null,
                mensagem = null
            )
        }
    }

    fun onNotaMinimaChange(criterio: CriterioAvaliacao, valor: String) {
        _uiState.update {
            it.copy(
                notasMinimas = it.notasMinimas + (criterio to filtrarNota(valor)),
                erro = null,
                mensagem = null
            )
        }
    }

    fun onNotaAlunoChange(criterio: CriterioAvaliacao, valor: String) {
        _uiState.update {
            it.copy(
                notasAluno = it.notasAluno + (criterio to filtrarNota(valor)),
                erro = null,
                mensagem = null
            )
        }
    }

    fun salvarEEnviar() {
        val estado = _uiState.value
        val turma = estado.turmaSelecionada
        val aluno = estado.alunoSelecionado
        if (turma == null || aluno == null) {
            _uiState.update { it.copy(erro = "Selecione uma turma e um aluno.") }
            return
        }

        val notas = mutableMapOf<CriterioAvaliacao, NotaCriterio>()
        for (criterio in CriterioAvaliacao.entries) {
            val minima = estado.notasMinimas[criterio].paraNota()
            val doAluno = estado.notasAluno[criterio].paraNota()
            if (minima == null || doAluno == null) {
                _uiState.update {
                    it.copy(erro = "Preencha as notas de ${criterio.rotulo.lowercase()} (de 0 a 10).")
                }
                return
            }
            notas[criterio] = NotaCriterio(notaMinima = minima, notaAluno = doAluno)
        }

        viewModelScope.launch {
            _uiState.update { it.copy(salvando = true, erro = null, mensagem = null) }
            repository.salvarNotas(turma, aluno.id, notas)
                .onSuccess {
                    _uiState.update {
                        it.copy(
                            salvando = false,
                            mensagem = "Notas de ${aluno.nomeCurto} enviadas com sucesso!"
                        )
                    }
                }
                .onFailure { throwable ->
                    _uiState.update {
                        it.copy(
                            salvando = false,
                            erro = throwable.message ?: "Erro ao enviar as notas."
                        )
                    }
                }
        }
    }

    /** Chamado no logout para o próximo usuário não herdar a seleção. */
    fun limpar() {
        _uiState.value = ProfessorUiState()
    }

    /** Aceita só números com um separador decimal e no máximo 4 caracteres (ex.: 10, 7.5). */
    private fun filtrarNota(valor: String): String {
        val normalizado = valor.replace(',', '.')
        val filtrado = StringBuilder()
        var jaTemPonto = false
        for (c in normalizado) {
            when {
                c.isDigit() -> filtrado.append(c)
                c == '.' && !jaTemPonto -> {
                    jaTemPonto = true
                    filtrado.append(c)
                }
            }
        }
        return filtrado.toString().take(4)
    }

    private fun String?.paraNota(): Double? {
        val numero = this?.toDoubleOrNull() ?: return null
        return if (numero in 0.0..10.0) numero else null
    }
}
