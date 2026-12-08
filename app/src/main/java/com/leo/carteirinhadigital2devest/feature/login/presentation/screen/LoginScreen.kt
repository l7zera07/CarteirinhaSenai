package com.leo.carteirinhadigital2devest.feature.login.presentation.screen

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.leo.carteirinhadigital2devest.feature.login.domain.model.UsuarioLogado
import com.leo.carteirinhadigital2devest.feature.login.presentation.LoginEvent
import com.leo.carteirinhadigital2devest.feature.login.presentation.LoginViewModel

@Composable
fun LoginScreen(
    modifier: Modifier = Modifier,
    onLoginSucesso: (UsuarioLogado) -> Unit,
    onCriarContaClick: () -> Unit,
    viewModel: LoginViewModel
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    var mostrarAvisoSenha by remember { mutableStateOf(false) }

    LaunchedEffect(uiState.usuarioLogado) {
        uiState.usuarioLogado?.let { usuario ->
            viewModel.onEvent(LoginEvent.OnNavegacaoRealizada)
            onLoginSucesso(usuario)
        }
    }

    LoginContent(
        uiState = uiState,
        onEvent = viewModel::onEvent,
        onEsqueceuSenhaClick = { mostrarAvisoSenha = true },
        onCriarContaClick = onCriarContaClick,
        modifier = modifier.fillMaxSize()
    )

    if (mostrarAvisoSenha) {
        AlertDialog(
            onDismissRequest = { mostrarAvisoSenha = false },
            title = { Text("Esqueceu a senha?") },
            text = { Text("Procure a secretaria da escola para redefinir a sua senha.") },
            confirmButton = {
                TextButton(onClick = { mostrarAvisoSenha = false }) {
                    Text("OK")
                }
            }
        )
    }
}
