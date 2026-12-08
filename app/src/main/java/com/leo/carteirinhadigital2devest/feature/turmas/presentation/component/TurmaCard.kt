package com.leo.carteirinhadigital2devest.feature.turmas.presentation.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.leo.carteirinhadigital2devest.core.designsystem.component.InfoLinha
import com.leo.carteirinhadigital2devest.core.designsystem.theme.CarteirinhaDigital2DEVESTTheme
import com.leo.carteirinhadigital2devest.core.format.formatarDiasSemana
import com.leo.carteirinhadigital2devest.core.format.formatarHorario
import com.leo.carteirinhadigital2devest.feature.turmas.domain.model.Turma

@Composable
fun TurmaCard(
    turma: Turma,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(24.dp),
        color = MaterialTheme.colorScheme.secondaryContainer,
        contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
        modifier = modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 24.dp, vertical = 20.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = turma.codigo,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Semestre ${turma.semestre}",
                    style = MaterialTheme.typography.labelLarge
                )
            }
            Text(
                text = turma.curso,
                style = MaterialTheme.typography.bodyLarge
            )
            InfoLinha(
                rotulo = "Alunos",
                valor = turma.quantidadeAlunos.toString(),
                modifier = Modifier.padding(top = 6.dp)
            )
            InfoLinha(
                rotulo = "Dias",
                valor = turma.diasSemana.formatarDiasSemana()
            )
            InfoLinha(
                rotulo = "Horário",
                valor = formatarHorario(turma.horarioInicio, turma.horarioFim)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun TurmaCardPreview() {
    CarteirinhaDigital2DEVESTTheme {
        TurmaCard(
            turma = Turma(
                id = 1,
                codigo = "2DEVEST-A",
                curso = "Desenvolvimento de Sistemas",
                semestre = "2026.2",
                quantidadeAlunos = 28,
                diasSemana = listOf("SEGUNDA", "QUARTA"),
                horarioInicio = "19:00",
                horarioFim = "22:30"
            ),
            onClick = {}
        )
    }
}
