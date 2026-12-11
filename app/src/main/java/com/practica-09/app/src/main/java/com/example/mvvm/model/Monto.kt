package com.example.mvvm.model

const val MONTO_MAXIMO = 1_000_000_000.0

// Convierte un texto a monto. Si está vacío, tiene letras, varios puntos,
// es negativo o demasiado grande, devuelve null.
// Lo usan el UiState (ingreso) y los formularios (monto del gasto).
fun String.aMontoOrNull(): Double? =
    trim().toDoubleOrNull()?.takeIf { it.isFinite() && it in 0.0..MONTO_MAXIMO }
