package com.example.mvvm.repository

import com.example.mvvm.data.QuizLocalDataSource
import com.example.mvvm.model.Pregunta

// Contrato del repositorio: el ViewModel solo conoce esta interfaz.
interface QuizRepository {
    fun obtenerPreguntas(): List<Pregunta>
}

// Implementación que usa la fuente de datos local.
class QuizRepositoryImpl(
    private val dataSource: QuizLocalDataSource
) : QuizRepository {

    override fun obtenerPreguntas(): List<Pregunta> = dataSource.preguntas
}
