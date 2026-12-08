package com.leo.carteirinhadigital2devest.core.designsystem.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import com.leo.carteirinhadigital2devest.R

private val SenaiRed = Color(0xFFFF0000)

/**
 * Faixa vermelha com a marca SENAI exibida no topo de todas as telas.
 * O fundo vermelho passa por trás da barra de status (edge-to-edge).
 */
@Composable
fun SenaiBanner(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(SenaiRed)
    ) {
        Image(
            painter = painterResource(id = R.drawable.senai_banner),
            contentDescription = "SENAI",
            contentScale = ContentScale.FillWidth,
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
        )
    }
}
