package com.leo.carteirinhadigital2devest.feature.carteirinha.presetantion.screen

import androidx.compose.material3.Text
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.graphics.Color
import com.leo.carteirinhadigital2devest.app.ui.avatarRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.leo.carteirinhadigital2devest.R
import com.leo.carteirinhadigital2devest.feature.carteirinha.presetantion.component.PerfilAluno
import com.leo.carteirinhadigital2devest.feature.login.domain.model.UsuarioLogado
import com.leo.carteirinhadigital2devest.feature.carteirinha.presetantion.component.QrCode

@Composable
fun CarteirinhaScreen(
    usuarioLogado: UsuarioLogado,
    modifier: Modifier = Modifier
) {

    Box(
        modifier = modifier.fillMaxSize()
    ) {

        Image(
            painter = painterResource(id = R.drawable.fundo),
            contentDescription = "Fundo",
            modifier = Modifier
                .fillMaxSize()
                .alpha(0.35f),
            contentScale = ContentScale.Crop
        )

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceEvenly,
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp)
        ) {

            Image(
                painter = painterResource(id = R.drawable.logo),
                contentDescription = "Logo Senai",
                modifier = Modifier
                    .fillMaxWidth(0.72f)
            )

            PerfilAluno(
                nome = usuarioLogado.nome,
                matricula = usuarioLogado.matricula,
                curso = usuarioLogado.curso,
                idFoto = usuarioLogado.avatarRes()
            )

            QrCode(
                conteudo = usuarioLogado.matricula
            )
            Text(
                text = if (usuarioLogado.ehProfessor) "Boas aulas!" else "Bons estudos!",
                style = MaterialTheme.typography.titleMedium,
                color = Color.Black
            )
        }
    }
}