package com.example.mvvm.repository

import com.example.mvvm.data.ResenasLocalDataSource
import com.example.mvvm.model.Resena

// Contrato del repositorio: el ViewModel solo conoce esta interfaz.
interface ResenasRepository {
    fun obtenerEtiquetas(): List<String>
    fun publicarResena(general: Double, comentario: String, etiquetas: Set<String>): Resena
}

// Implementación que usa la fuente de datos local.
class ResenasRepositoryImpl(
    private val dataSource: ResenasLocalDataSource
) : ResenasRepository {

    override fun obtenerEtiquetas(): List<String> = dataSource.etiquetas

    override fun publicarResena(general: Double, comentario: String, etiquetas: Set<String>): Resena =
        dataSource.guardarResena(general, comentario, etiquetas)
}
