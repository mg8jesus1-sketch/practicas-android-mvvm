package com.example.mvvm.repository

import com.example.mvvm.data.TareasLocalDataSource
import com.example.mvvm.model.Prioridad
import com.example.mvvm.model.Tarea

// Contrato del repositorio: el ViewModel solo conoce esta interfaz.
interface TareasRepository {
    fun crearTarea(titulo: String, prioridad: Prioridad): Tarea
}

// Implementación que usa la fuente de datos local.
class TareasRepositoryImpl(
    private val dataSource: TareasLocalDataSource
) : TareasRepository {

    override fun crearTarea(titulo: String, prioridad: Prioridad): Tarea =
        dataSource.crearTarea(titulo, prioridad)
}
