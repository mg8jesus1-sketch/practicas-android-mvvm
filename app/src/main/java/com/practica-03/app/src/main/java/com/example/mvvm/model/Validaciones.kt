package com.example.mvvm.model

// Validaciones como FUNCIONES PURAS: reciben un valor y regresan el mensaje de error
// o null si el valor es válido. No dependen de Compose, así que son fáciles de probar.

fun validarNombre(nombre: String): String? =
    if (nombre.trim().length >= 3) null
    else "Escribe al menos 3 caracteres"

fun validarCorreo(correo: String): String? {
    val c = correo.trim()
    val posArroba = c.indexOf('@')
    // Debe tener @ y un punto DESPUÉS del @ (con algo en medio y algo al final)
    val posPunto = c.lastIndexOf('.')
    val valido = posArroba > 0 && posPunto > posArroba + 1 && posPunto < c.length - 1
    return if (valido) null else "Ingresa un correo válido"
}

fun validarEdad(edad: String): String? {
    val numero = edad.toIntOrNull() ?: return "Ingresa tu edad"
    return if (numero in 12..99) null else "La edad debe estar entre 12 y 99"
}

fun validarTaller(taller: Taller?): String? = when {
    taller == null -> "Elige un taller"
    taller.lugaresDisponibles <= 0 -> "Este taller ya no tiene lugares"
    else -> null
}

fun validarAviso(acepta: Boolean): String? =
    if (acepta) null else "Debes aceptar el aviso de privacidad"
