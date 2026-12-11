package com.example.mvvm.uistate

import com.example.mvvm.model.LoginEstado

// Regla de la clínica: después de 3 intentos fallidos se bloquea el botón
const val MAX_INTENTOS = 3

// Todo lo que la pantalla necesita para dibujarse.
// ESTADO: email, password, recordarme, intentosFallidos, estado.
// DERIVADOS: bloqueado y mensajeError (se calculan, no se guardan).
// "mostrarPassword" NO está aquí: vive dentro de PasswordField (ver ese archivo).
// Lo crea y modifica: LoginViewModel. Lo lee: LoginScreen y sus componentes.
data class LoginUiState(
    val email: String = "",
    val password: String = "",
    val recordarme: Boolean = false, // solo guarda el estado, sin persistencia real
    val intentosFallidos: Int = 0,
    val estado: LoginEstado = LoginEstado.INACTIVO
) {
    val bloqueado: Boolean
        get() = estado == LoginEstado.BLOQUEADO

    // Mensaje que se muestra debajo de los campos (null = no hay mensaje)
    val mensajeError: String?
        get() = when (estado) {
            LoginEstado.ERROR ->
                "Correo o contraseña incorrectos (intento $intentosFallidos de $MAX_INTENTOS)"
            LoginEstado.BLOQUEADO ->
                "Demasiados intentos fallidos. Intenta de nuevo más tarde."
            else -> null
        }
}
