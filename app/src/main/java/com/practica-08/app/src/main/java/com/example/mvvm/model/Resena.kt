package com.example.mvvm.model

// Reseña ya publicada (se muestra en la tarjeta de resumen).
data class Resena(
    val numero: Int,
    val general: Double,
    val comentario: String,
    val etiquetas: Set<String>
)
