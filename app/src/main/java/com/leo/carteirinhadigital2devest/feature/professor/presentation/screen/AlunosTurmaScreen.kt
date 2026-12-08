package com.leo.carteirinhadigital2devest.feature.professor.presentation.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.leo.carteirinhadigital2devest.core.designsystem.component.RotuloChip
import com.leo.carteirinhadigital2devest.feature.professor.domain.model.AlunoTurma
import com.leo.carteirinhadigital2devest.feature.professor.presentation.ProfessorViewModel

@Composable
fun AlunosTurmaScreen(
    viewModel: ProfessorViewModel,
    onAlunoClick: (AlunoTurma) -> Unit,
    onSemTurma: () -> Unit,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val turma = uiState.turmaSelecionada

    // Se o app foi recriado e a escolha da turma se perdeu, volta para a lista de turmas.
    LaunchedEffect(turma) {
        if (turma == null) onSemTurma()
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        RotuloChip(text = "Turma selecionada: ${turma.orEmpty()}")
        RotuloChip(text = "Selecione o aluno:")

        when {
            uiState.carregandoAlunos -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            }

            uiState.alunos.isEmpty() -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text(
                        text = uiState.erro ?: "Nenhum aluno nesta turma.",
                        color = if (uiState.erro != null) {
                            MaterialTheme.colorScheme.error
                        } else {
                            MaterialTheme.colorScheme.onSurface
                        }
                    )
                }
            }

            else -> {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    items(items = uiState.alunos, key = { it.id }) { aluno ->
                        CartaoSelecao(
                            texto = aluno.nome,
                            onClick = { onAlunoClick(aluno) },
                            centralizado = false
                        )
                    }
                }
            }
        }
    }
}
