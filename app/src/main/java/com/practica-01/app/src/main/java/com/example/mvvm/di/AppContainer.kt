package com.example.mvvm.di

import com.example.mvvm.data.AforoLocalDataSource
import com.example.mvvm.repository.AforoRepository
import com.example.mvvm.repository.AforoRepositoryImpl

// Contenedor de dependencias manual (inyección de dependencias sin librerías).
interface AppContainer {
    val aforoRepository: AforoRepository
}

class DefaultAppContainer : AppContainer {

    private val aforoLocalDataSource = AforoLocalDataSource()

    // "by lazy" crea el repositorio solo la primera vez que se usa
    override val aforoRepository: AforoRepository by lazy {
        AforoRepositoryImpl(aforoLocalDataSource)
    }
}
