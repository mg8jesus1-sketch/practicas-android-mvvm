package com.example.mvvm.model

// Filtro activo de la lista de tareas.
enum class Filtro(val etiqueta: String) {
    TODAS("Todas"),
    PENDIENTES("Pendientes"),
    HECHAS("Hechas")
}
