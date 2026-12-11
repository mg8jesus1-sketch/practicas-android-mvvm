package com.example.mvvm.model

// Estados posibles de la pantalla de inicio de sesión.
enum class LoginEstado {
    INACTIVO,   // todavía no ha intentado entrar
    ERROR,      // credenciales incorrectas (aún le quedan intentos)
    BLOQUEADO,  // 3 intentos fallidos
    EXITO       // credenciales correctas
}
