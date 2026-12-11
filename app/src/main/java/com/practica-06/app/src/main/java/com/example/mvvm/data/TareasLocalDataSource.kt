package com.example.mvvm.data

import com.example.mvvm.model.Prioridad
import com.example.mvvm.model.Tarea

// Fuente de datos local (en memoria). Aquí podría ir Room o una API más adelante.
class TareasLocalDataSource {

    // Siguiente número de tarea (cada tarea tiene un id distinto)
    private var siguienteId = 1

    fun crearTarea(titulo: String, prioridad: Prioridad): Tarea {
        val tarea = Tarea(id = siguienteId, titulo = titulo, prioridad = prioridad)
        siguienteId++
        return tarea
    }
}
