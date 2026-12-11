package com.example.mvvm.model

// Una tarea. Es INMUTABLE: para cambiarla se crea una copia con copy().
data class Tarea(
    val id: Int,
    val titulo: String,
    val prioridad: Prioridad,
    val hecha: Boolean = false
)
