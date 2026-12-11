package com.example.mvvm.data

// Fuente de datos local (en memoria). Aquí podría ir una API más adelante.
// Como todavía no hay servidor, se usan credenciales de prueba fijas.
class LoginLocalDataSource {

    private val correoPrueba = "paciente@vida.mx"
    private val passwordPrueba = "Vida2025"

    // El correo ignora mayúsculas y espacios; la contraseña debe ser exacta
    fun credencialesCorrectas(correo: String, password: String): Boolean =
        correo.trim().equals(correoPrueba, ignoreCase = true) && password == passwordPrueba
}
