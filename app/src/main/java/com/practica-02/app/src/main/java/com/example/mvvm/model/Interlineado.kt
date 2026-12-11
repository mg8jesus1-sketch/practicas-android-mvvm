package com.example.mvvm.model

// Opciones de interlineado. "factor" multiplica el tamaño de letra para obtener el alto de línea.
enum class Interlineado(val etiqueta: String, val factor: Float) {
    COMPACTO("Compacto", 1.0f),
    NORMAL("Normal", 1.3f),
    AMPLIO("Amplio", 1.6f)
}
