package com.example.mvvm.model

// Una pregunta del quiz. "correcta" es la posición (0, 1, 2...) de la opción correcta.
data class Pregunta(
    val texto: String,
    val opciones: List<String>,
    val correcta: Int
)
