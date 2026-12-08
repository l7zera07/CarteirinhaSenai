package com.leo.carteirinhadigital2devest.core.designsystem.component

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

/** Linha "rótulo: valor" usada nos cards de turmas e unidades curriculares. */
@Composable
fun InfoLinha(
    rotulo: String,
    valor: String,
    modifier: Modifier = Modifier
) {
    Row(modifier = modifier) {
        Text(
            text = rotulo,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.width(112.dp)
        )
        Text(
            text = valor,
            style = MaterialTheme.typography.bodyMedium
        )
    }
}
