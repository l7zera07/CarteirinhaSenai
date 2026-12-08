package com.leo.carteirinhadigital2devest.feature.professor.presentation.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.leo.carteirinhadigital2devest.core.designsystem.component.RotuloChip
import com.leo.carteirinhadigital2devest.feature.professor.domain.model.CriterioAvaliacao
import com.leo.carteirinhadigital2devest.feature.professor.presentation.ProfessorViewModel

@Composable
fun NotasScreen(
    viewModel: ProfessorViewModel,
    onSemSelecao: () -> Unit,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val turma = uiState.turmaSelecionada
    val aluno = uiState.alunoSelecionado

    // Se a seleção se perdeu (ex.: app recriado), volta para o começo do fluxo.
    LaunchedEffect(turma, aluno) {
        if (turma == null || aluno == null) onSemSelecao()
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        RotuloChip(text = "Turma selecionada: ${turma.orEmpty()}")
        RotuloChip(text = "Aluno selecionado: ${aluno?.nomeCurto.orEmpty()}")

        // Cabeçalho das colunas de nota
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.End,
            verticalAlignment = Alignment.CenterVertically
        ) {
            ColunaTitulo("NOTA MÍNIMA")
            Spacer(modifier = Modifier.width(8.dp))
            ColunaTitulo("NOTA ALUNO")
        }

        CriterioAvaliacao.entries.forEach { criterio ->
            LinhaCriterio(
                rotulo = criterio.rotulo,
                notaMinima = uiState.notasMinimas[criterio].orEmpty(),
                notaAluno = uiState.notasAluno[criterio].orEmpty(),
                onNotaMinimaChange = { viewModel.onNotaMinimaChange(criterio, it) },
                onNotaAlunoChange = { viewModel.onNotaAlunoChange(criterio, it) }
            )
        }

        uiState.erro?.let { erro ->
            Text(
                text = erro,
                color = MaterialTheme.colorScheme.error,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        }
        uiState.mensagem?.let { mensagem ->
            Text(
                text = mensagem,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.SemiBold,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = viewModel::salvarEEnviar,
            enabled = !uiState.salvando,
            shape = RoundedCornerShape(24.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.secondaryContainer,
                contentColor = MaterialTheme.colorScheme.onSecondaryContainer
            ),
            modifier = Modifier
                .fillMaxWidth(0.8f)
                .height(56.dp)
                .align(Alignment.CenterHorizontally)
        ) {
            if (uiState.salvando) {
                LinearProgressIndicator(
                    modifier = Modifier
                        .fillMaxWidth(0.45f)
                        .height(4.dp),
                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                    trackColor = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.35f)
                )
            } else {
                Text(text = "SALVAR E ENVIAR", fontWeight = FontWeight.SemiBold)
            }
        }
    }
}

@Composable
private fun ColunaTitulo(texto: String) {
    Text(
        text = texto,
        fontSize = 11.sp,
        lineHeight = 13.sp,
        textAlign = TextAlign.Center,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = Modifier.width(72.dp)
    )
}

@Composable
private fun LinhaCriterio(
    rotulo: String,
    notaMinima: String,
    notaAluno: String,
    onNotaMinimaChange: (String) -> Unit,
    onNotaAlunoChange: (String) -> Unit
) {
    Surface(
        shape = RoundedCornerShape(24.dp),
        color = MaterialTheme.colorScheme.secondaryContainer,
        contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)
        ) {
            Text(
                text = rotulo,
                style = MaterialTheme.typography.titleSmall,
                modifier = Modifier.weight(1f)
            )
            CampoNota(valor = notaMinima, onValueChange = onNotaMinimaChange)
            Spacer(modifier = Modifier.width(8.dp))
            CampoNota(valor = notaAluno, onValueChange = onNotaAlunoChange)
        }
    }
}

@Composable
private fun CampoNota(
    valor: String,
    onValueChange: (String) -> Unit
) {
    OutlinedTextField(
        value = valor,
        onValueChange = onValueChange,
        singleLine = true,
        shape = RoundedCornerShape(12.dp),
        textStyle = MaterialTheme.typography.bodyLarge.copy(textAlign = TextAlign.Center),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
        modifier = Modifier.width(72.dp)
    )
}
