package com.leo.carteirinhadigital2devest.feature.professor.presentation.screen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

/** Botão largo e arredondado (cor "rosada") usado nas listas de turmas e alunos. */
@Composable
fun CartaoSelecao(
    texto: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    centralizado: Boolean = true
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(24.dp),
        color = MaterialTheme.colorScheme.secondaryContainer,
        contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
        modifier = modifier.fillMaxWidth()
    ) {
        Box(
            contentAlignment = if (centralizado) Alignment.Center else Alignment.CenterStart,
            modifier = Modifier.padding(horizontal = 24.dp, vertical = 22.dp)
        ) {
            Text(
                text = texto,
                style = MaterialTheme.typography.titleMedium,
                textAlign = if (centralizado) TextAlign.Center else TextAlign.Start
            )
        }
    }
}
