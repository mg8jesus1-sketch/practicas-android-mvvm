package com.example.mvvm.ui.screens

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mvvm.model.LoginEstado
import com.example.mvvm.ui.components.LoginForm
import com.example.mvvm.ui.theme.MvvmTheme
import com.example.mvvm.uistate.LoginUiState
import com.example.mvvm.viewmodel.LoginViewModel

// 1) Composable "con estado": se conecta al ViewModel.
//    Lee el uiState y pasa los eventos hacia abajo como lambdas.
@Composable
fun LoginScreen(
    modifier: Modifier = Modifier,
    viewModel: LoginViewModel = viewModel(factory = LoginViewModel.Factory)
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LoginContent(
        uiState = uiState,
        onEmailChange = viewModel::onEmailChange,
        onPasswordChange = viewModel::onPasswordChange,
        onRecordarmeChange = viewModel::onRecordarmeChange,
        onLogin = viewModel::onLogin,
        onLogout = viewModel::onLogout,
        modifier = modifier
    )
}

// 2) Composable STATELESS: según el estado muestra el login o la bienvenida.
@Composable
fun LoginContent(
    uiState: LoginUiState,
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onRecordarmeChange: (Boolean) -> Unit,
    onLogin: () -> Unit,
    onLogout: () -> Unit,
    modifier: Modifier = Modifier
) {
    when (uiState.estado) {
        LoginEstado.EXITO -> HomeScreen(
            email = uiState.email,
            onLogout = onLogout,
            modifier = modifier
        )
        else -> LoginForm(
            email = uiState.email,
            onEmailChange = onEmailChange,
            password = uiState.password,
            onPasswordChange = onPasswordChange,
            recordarme = uiState.recordarme,
            onRecordarmeChange = onRecordarmeChange,
            mensajeError = uiState.mensajeError,
            bloqueado = uiState.bloqueado,
            onLogin = onLogin,
            modifier = modifier
                .fillMaxSize()
                .imePadding()
                .verticalScroll(rememberScrollState())
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun LoginContentPreview() {
    MvvmTheme {
        LoginContent(
            uiState = LoginUiState(
                email = "paciente@vida.mx",
                intentosFallidos = 2,
                estado = LoginEstado.ERROR
            ),
            onEmailChange = {},
            onPasswordChange = {},
            onRecordarmeChange = {},
            onLogin = {},
            onLogout = {}
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun LoginContentExitoPreview() {
    MvvmTheme {
        LoginContent(
            uiState = LoginUiState(email = "paciente@vida.mx", estado = LoginEstado.EXITO),
            onEmailChange = {},
            onPasswordChange = {},
            onRecordarmeChange = {},
            onLogin = {},
            onLogout = {}
        )
    }
}
