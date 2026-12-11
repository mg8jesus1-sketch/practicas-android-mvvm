package com.example.mvvm.model

// Datos de una inscripción ya aceptada (se muestran en la confirmación).
data class Inscripcion(
    val folio: Int,
    val nombre: String,
    val correo: String,
    val edad: Int,
    val taller: String
)
