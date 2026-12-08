package com.leo.carteirinhadigital2devest.feature.cadastro.presentation.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.leo.carteirinhadigital2devest.core.designsystem.component.CampoRotulado
import com.leo.carteirinhadigital2devest.core.designsystem.component.CampoSelecao
import com.leo.carteirinhadigital2devest.core.designsystem.component.SenaiBanner
import com.leo.carteirinhadigital2devest.feature.cadastro.presentation.CadastroViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CadastroScreen(
    viewModel: CadastroViewModel,
    onVoltarParaLogin: () -> Unit,
    onCadastroConcluido: () -> Unit,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    var mostrarCalendario by remember { mutableStateOf(false) }

    LaunchedEffect(uiState.cadastroConcluido) {
        if (uiState.cadastroConcluido) {
            viewModel.consumirConclusao()
            onCadastroConcluido()
        }
    }

    Column(modifier = modifier.fillMaxSize()) {
        SenaiBanner()

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier
                .fillMaxSize()
                .navigationBarsPadding()
                .imePadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 32.dp, vertical = 16.dp)
        ) {
            Text(
                text = "Criar conta",
                fontSize = 36.sp,
                fontWeight = FontWeight.Bold
            )
            TextButton(onClick = onVoltarParaLogin) {
                Text(text = "Já tem conta? Entrar")
            }

            CampoRotulado(
                label = "Nome",
                value = uiState.nome,
                onValueChange = viewModel::onNomeChange
            )
            CampoRotulado(
                label = "Email",
                value = uiState.email,
                onValueChange = viewModel::onEmailChange,
                keyboardType = KeyboardType.Email
            )
            CampoRotulado(
                label = "Senha",
                value = uiState.senha,
                onValueChange = viewModel::onSenhaChange,
                senha = true
            )
            CampoRotulado(
                label = "Repetir senha",
                value = uiState.repetirSenha,
                onValueChange = viewModel::onRepetirSenhaChange,
                senha = true
            )
            CampoSelecao(
                label = "Data de nascimento",
                valor = uiState.dataNascimento,
                placeholder = "Select",
                onClick = { mostrarCalendario = true }
            )

            uiState.errorMessage?.let { erro ->
                Text(
                    text = erro,
                    textAlign = TextAlign.Center,
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = viewModel::cadastrar,
                enabled = !uiState.isLoading,
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.tertiary,
                    contentColor = MaterialTheme.colorScheme.onTertiary
                ),
                modifier = Modifier
                    .fillMaxWidth(0.9f)
                    .height(52.dp)
            ) {
                if (uiState.isLoading) {
                    LinearProgressIndicator(
                        modifier = Modifier
                            .fillMaxWidth(0.45f)
                            .height(4.dp),
                        color = MaterialTheme.colorScheme.onTertiary,
                        trackColor = MaterialTheme.colorScheme.onTertiary.copy(alpha = 0.35f)
                    )
                } else {
                    Text(
                        text = "Criar conta",
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }

    if (mostrarCalendario) {
        val estadoCalendario = rememberDatePickerState()
        DatePickerDialog(
            onDismissRequest = { mostrarCalendario = false },
            confirmButton = {
                TextButton(
                    onClick = {
                        estadoCalendario.selectedDateMillis?.let { millis ->
                            viewModel.onDataNascimentoChange(formatarData(millis))
                        }
                        mostrarCalendario = false
                    }
                ) {
                    Text("OK")
                }
            },
            dismissButton = {
                TextButton(onClick = { mostrarCalendario = false }) {
                    Text("Cancelar")
                }
            }
        ) {
            DatePicker(state = estadoCalendario)
        }
    }
}

/** O DatePicker devolve a data em milissegundos UTC; formatamos em UTC para não "voltar um dia". */
private fun formatarData(millis: Long): String {
    val formato = SimpleDateFormat("dd/MM/yyyy", Locale("pt", "BR"))
    formato.timeZone = TimeZone.getTimeZone("UTC")
    return formato.format(Date(millis))
}
