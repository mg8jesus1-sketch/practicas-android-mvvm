package com.example.mvvm.di

import com.example.mvvm.data.QuizLocalDataSource
import com.example.mvvm.repository.QuizRepository
import com.example.mvvm.repository.QuizRepositoryImpl

// Contenedor de dependencias manual (inyección de dependencias sin librerías).
interface AppContainer {
    val quizRepository: QuizRepository
}

class DefaultAppContainer : AppContainer {

    private val quizLocalDataSource = QuizLocalDataSource()

    // "by lazy" crea el repositorio solo la primera vez que se usa
    override val quizRepository: QuizRepository by lazy {
        QuizRepositoryImpl(quizLocalDataSource)
    }
}
