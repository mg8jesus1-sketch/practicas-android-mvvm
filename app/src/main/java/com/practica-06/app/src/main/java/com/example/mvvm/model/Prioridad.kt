package com.example.mvvm.model

// Prioridad de una tarea. El orden de aquí (Alta, Media, Baja) se usa para ordenar la lista.
enum class Prioridad(val etiqueta: String) {
    ALTA("Alta"),
    MEDIA("Media"),
    BAJA("Baja")
}
