package com.leo.carteirinhadigital2devest.feature.turmas.presentation.screen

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
import com.leo.carteirinhadigital2devest.core.designsystem.component.TelaCarregando
import com.leo.carteirinhadigital2devest.core.designsystem.component.TelaErro
import com.leo.carteirinhadigital2devest.core.designsystem.component.TelaVazia
import com.leo.carteirinhadigital2devest.feature.turmas.domain.model.Turma
import com.leo.carteirinhadigital2devest.feature.turmas.presentation.TurmasViewModel
import com.leo.carteirinhadigital2devest.feature.turmas.presentation.component.TurmaCard

@Composable
fun TurmasScreen(
    viewModel: TurmasViewModel,
    onTurmaClick: (Turma) -> Unit,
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

        uiState.turmas.isEmpty() -> TelaVazia(
            mensagem = "Nenhuma turma vinculada ao seu usuário.",
            modifier = modifier
        )

        else -> LazyColumn(
            modifier = modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            contentPadding = PaddingValues(vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            items(items = uiState.turmas, key = { it.id }) { turma ->
                TurmaCard(
                    turma = turma,
                    onClick = { onTurmaClick(turma) }
                )
            }
        }
    }
}
