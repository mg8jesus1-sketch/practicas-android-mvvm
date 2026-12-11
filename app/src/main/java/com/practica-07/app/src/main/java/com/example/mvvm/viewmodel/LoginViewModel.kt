package com.example.mvvm.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.mvvm.MvvmApp
import com.example.mvvm.model.LoginEstado
import com.example.mvvm.repository.LoginRepository
import com.example.mvvm.uistate.LoginUiState
import com.example.mvvm.uistate.MAX_INTENTOS
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

// El ViewModel es la única fuente de verdad de la pantalla.
// La UI solo lee uiState y le avisa de los eventos (onLogin, onLogout, ...).
// Se comunica con: LoginRepository (valida las credenciales) y LoginScreen (la UI).
class LoginViewModel(
    private val repository: LoginRepository
) : ViewModel() {

    // Estado privado que solo el ViewModel puede modificar
    private val _uiState = MutableStateFlow(LoginUiState())

    // Estado público de solo lectura para la UI
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    fun onEmailChange(email: String) {
        _uiState.update { it.copy(email = email) }
    }

    fun onPasswordChange(password: String) {
        _uiState.update { it.copy(password = password) }
    }

    fun onRecordarmeChange(recordarme: Boolean) {
        _uiState.update { it.copy(recordarme = recordarme) }
    }

    // Intenta entrar: si es correcto -> EXITO; si no, suma un intento fallido
    // y al llegar a 3 se bloquea.
    fun onLogin() {
        val estado = _uiState.value
        if (estado.bloqueado) return

        if (repository.iniciarSesion(estado.email, estado.password)) {
            _uiState.update { it.copy(estado = LoginEstado.EXITO, intentosFallidos = 0) }
        } else {
            val intentos = estado.intentosFallidos + 1
            _uiState.update {
                it.copy(
                    intentosFallidos = intentos,
                    estado = if (intentos >= MAX_INTENTOS) LoginEstado.BLOQUEADO else LoginEstado.ERROR
                )
            }
        }
    }

    // Cerrar sesión: regresa al login con todo limpio
    fun onLogout() {
        _uiState.value = LoginUiState()
    }

    companion object {
        // Fábrica para crear el ViewModel con su repositorio (sacado del AppContainer)
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val app = this[APPLICATION_KEY] as MvvmApp
                LoginViewModel(app.container.loginRepository)
            }
        }
    }
}
