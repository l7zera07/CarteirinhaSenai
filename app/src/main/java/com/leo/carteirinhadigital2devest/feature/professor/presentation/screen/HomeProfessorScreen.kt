package com.leo.carteirinhadigital2devest.feature.professor.presentation.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.leo.carteirinhadigital2devest.R
import com.leo.carteirinhadigital2devest.feature.home_aluno.presentation.component.BotaoNavegacao

@Composable
fun HomeProfessorScreen(
    onUnidadeCurricularClick: () -> Unit,
    onTurmasClick: () -> Unit,
    onCarteirinhaClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Seja bem-vindo Professor",
            style = MaterialTheme.typography.titleMedium
        )
        Image(
            painter = painterResource(id = R.drawable.professor),
            contentDescription = "Ilustração do professor",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(220.dp)
                .clip(CircleShape)
        )
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            BotaoNavegacao(
                text = "Unidade curricular",
                onClick = onUnidadeCurricularClick,
                modifier = Modifier.fillMaxWidth()
            )
            BotaoNavegacao(
                text = "Turmas",
                onClick = onTurmasClick,
                modifier = Modifier.fillMaxWidth()
            )
            BotaoNavegacao(
                text = "Carteirinha",
                onClick = onCarteirinhaClick,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}
