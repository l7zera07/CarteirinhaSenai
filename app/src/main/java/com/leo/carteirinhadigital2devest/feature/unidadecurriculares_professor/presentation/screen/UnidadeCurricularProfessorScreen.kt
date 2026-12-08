package com.leo.carteirinhadigital2devest.feature.unidadecurriculares_professor.presentation.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.leo.carteirinhadigital2devest.core.designsystem.component.RotuloChip
import com.leo.carteirinhadigital2devest.core.designsystem.component.TelaCarregando
import com.leo.carteirinhadigital2devest.core.designsystem.component.TelaErro
import com.leo.carteirinhadigital2devest.core.designsystem.component.TelaVazia
import com.leo.carteirinhadigital2devest.feature.unidadecurriculares_professor.presentation.UnidadeCurricularProfessorViewModel
import com.leo.carteirinhadigital2devest.feature.unidadecurriculares_professor.presentation.component.UnidadeCurricularProfessorCard

@Composable
fun UnidadeCurricularProfessorScreen(
    viewModel: UnidadeCurricularProfessorViewModel,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val errorMessage = uiState.errorMessage

    LaunchedEffect(Unit) {
        viewModel.carregar()
    }

    when {
        uiState.isLoading -> TelaCarregando(modifier)

        errorMessage != null -> TelaErro(
            mensagem = errorMessage,
            onTentarNovamente = viewModel::carregar,
            modifier = modifier
        )

        uiState.unidades.isEmpty() -> TelaVazia(
            mensagem = "Nenhuma unidade curricular encontrada para o seu usuário.",
            modifier = modifier
        )

        else -> {
            // Agrupa por turma para deixar claro onde cada UC é ministrada
            val porTurma = uiState.unidades.groupBy { it.turma }

            LazyColumn(
                modifier = modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp),
                contentPadding = PaddingValues(vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                porTurma.forEach { (turma, unidades) ->
                    item(key = "turma-$turma") {
                        RotuloChip(text = turma)
                    }
                    items(items = unidades, key = { "uc-${it.id}-${it.turmaId}" }) { unidade ->
                        UnidadeCurricularProfessorCard(unidade = unidade)
                    }
                }
            }
        }
    }
}
