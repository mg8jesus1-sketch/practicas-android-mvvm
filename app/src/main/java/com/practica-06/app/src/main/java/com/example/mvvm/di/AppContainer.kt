package com.example.mvvm.di

import com.example.mvvm.data.TareasLocalDataSource
import com.example.mvvm.repository.TareasRepository
import com.example.mvvm.repository.TareasRepositoryImpl

// Contenedor de dependencias manual (inyección de dependencias sin librerías).
interface AppContainer {
    val tareasRepository: TareasRepository
}

class DefaultAppContainer : AppContainer {

    private val tareasLocalDataSource = TareasLocalDataSource()

    // "by lazy" crea el repositorio solo la primera vez que se usa
    override val tareasRepository: TareasRepository by lazy {
        TareasRepositoryImpl(tareasLocalDataSource)
    }
}
