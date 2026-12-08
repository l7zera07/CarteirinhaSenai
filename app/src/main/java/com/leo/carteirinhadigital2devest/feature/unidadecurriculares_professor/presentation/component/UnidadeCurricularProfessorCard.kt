package com.leo.carteirinhadigital2devest.feature.unidadecurriculares_professor.presentation.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.leo.carteirinhadigital2devest.core.designsystem.component.InfoLinha
import com.leo.carteirinhadigital2devest.core.designsystem.theme.CarteirinhaDigital2DEVESTTheme
import com.leo.carteirinhadigital2devest.core.format.formatarDiasSemana
import com.leo.carteirinhadigital2devest.core.format.formatarHorario
import com.leo.carteirinhadigital2devest.feature.unidadecurriculares_professor.domain.model.UnidadeCurricularProfessor

@Composable
fun UnidadeCurricularProfessorCard(
    unidade: UnidadeCurricularProfessor,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(24.dp),
        color = MaterialTheme.colorScheme.secondaryContainer,
        contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
        modifier = modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 24.dp, vertical = 20.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text = unidade.nome,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            // Identifica a turma em que a UC é ministrada
            Surface(
                shape = RoundedCornerShape(50),
                color = MaterialTheme.colorScheme.tertiary,
                contentColor = MaterialTheme.colorScheme.onTertiary
            ) {
                Text(
                    text = "Turma ${unidade.turma}",
                    style = MaterialTheme.typography.labelLarge,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                )
            }

            InfoLinha(
                rotulo = "Carga horária",
                valor = "${unidade.cargaHoraria} h",
                modifier = Modifier.padding(top = 6.dp)
            )
            InfoLinha(
                rotulo = "Dias",
                valor = unidade.diasSemana.formatarDiasSemana()
            )
            InfoLinha(
                rotulo = "Horário",
                valor = formatarHorario(unidade.horarioInicio, unidade.horarioFim)
            )

            Text(
                text = "Aulas: ${unidade.aulasRealizadas} de ${unidade.quantidadeAulas} " +
                    "(${(unidade.progresso * 100).toInt()}%)",
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(top = 8.dp)
            )
            LinearProgressIndicator(
                progress = { unidade.progresso },
                color = MaterialTheme.colorScheme.primary,
                trackColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.6f),
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun UnidadeCurricularProfessorCardPreview() {
    CarteirinhaDigital2DEVESTTheme {
        UnidadeCurricularProfessorCard(
            unidade = UnidadeCurricularProfessor(
                id = 10,
                nome = "Programação para Dispositivos Móveis",
                turmaId = 1,
                turma = "2DEVEST-A",
                cargaHoraria = 75,
                quantidadeAulas = 100,
                aulasRealizadas = 40,
                diasSemana = listOf("SEGUNDA", "QUARTA"),
                horarioInicio = "19:00",
                horarioFim = "22:30"
            )
        )
    }
}
