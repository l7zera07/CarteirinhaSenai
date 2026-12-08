package com.leo.carteirinhadigital2devest.feature.unidadecurriculares.presentation.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.leo.carteirinhadigital2devest.core.designsystem.component.RotuloChip
import com.leo.carteirinhadigital2devest.feature.unidadecurriculares.domain.model.UnidadeCurricular
import com.leo.carteirinhadigital2devest.feature.unidadecurriculares.presentation.UnidadeCurricularViewModel
import com.leo.carteirinhadigital2devest.feature.unidadecurriculares.presentation.component.UnidadeCurricularCard
import java.util.Locale

@Composable
fun UnidadeCurricularScreen(
    modifier: Modifier = Modifier,
    viewModel: UnidadeCurricularViewModel
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val errorMessage = uiState.errorMessage

    LaunchedEffect(Unit) {
        viewModel.carregar()
    }

    when {
        uiState.isLoading -> {
            Box(
                modifier = modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }

        errorMessage != null -> {
            Column(
                modifier = modifier
                    .fillMaxSize()
                    .padding(24.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = errorMessage,
                    color = MaterialTheme.colorScheme.error
                )
                Button(
                    modifier = Modifier.padding(top = 16.dp),
                    onClick = { viewModel.carregar() }
                ) {
                    Text("Tentar novamente")
                }
            }
        }

        uiState.unidades.isEmpty() -> {
            Box(
                modifier = modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text("Nenhuma unidade curricular encontrada.")
            }
        }

        else -> {
            // A API pode ou não informar o semestre; sem ele, tudo fica em um bloco só.
            val porSemestre = uiState.unidades
                .groupBy { it.semestre }
                .entries
                .sortedBy { it.key ?: Int.MAX_VALUE }

            LazyColumn(
                modifier = modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                porSemestre.forEach { (semestre, unidades) ->
                    item(key = "semestre-$semestre") {
                        RotuloChip(
                            text = if (semestre != null) {
                                "${semestre}º semestre"
                            } else {
                                "Unidades curriculares"
                            }
                        )
                    }
                    items(
                        items = unidades,
                        key = { "uc-${it.semestre}-${it.id}" }
                    ) { unidadeCurricular ->
                        UnidadeCurricularCard(unidadeCurricular = unidadeCurricular)
                    }
                }

                item(key = "resultado-final") {
                    RotuloChip(text = "Resultado Final")
                }
                item(key = "resultado-final-card") {
                    ResultadoFinalCard(unidades = uiState.unidades)
                }
            }
        }
    }
}

@Composable
private fun ResultadoFinalCard(unidades: List<UnidadeCurricular>) {
    val mediaGeral = unidades.map { it.media }.average()
    val totalFaltas = unidades.sumOf { it.faltas }

    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer,
            contentColor = MaterialTheme.colorScheme.onSecondaryContainer
        ),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text = "Média geral: ${String.format(Locale("pt", "BR"), "%.2f", mediaGeral)}",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Total de faltas: $totalFaltas",
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}
