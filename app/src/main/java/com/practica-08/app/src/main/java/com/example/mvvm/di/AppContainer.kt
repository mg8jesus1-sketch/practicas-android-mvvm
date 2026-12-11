package com.example.mvvm.di

import com.example.mvvm.data.ResenasLocalDataSource
import com.example.mvvm.repository.ResenasRepository
import com.example.mvvm.repository.ResenasRepositoryImpl

// Contenedor de dependencias manual (inyección de dependencias sin librerías).
interface AppContainer {
    val resenasRepository: ResenasRepository
}

class DefaultAppContainer : AppContainer {

    private val resenasLocalDataSource = ResenasLocalDataSource()

    // "by lazy" crea el repositorio solo la primera vez que se usa
    override val resenasRepository: ResenasRepository by lazy {
        ResenasRepositoryImpl(resenasLocalDataSource)
    }
}
