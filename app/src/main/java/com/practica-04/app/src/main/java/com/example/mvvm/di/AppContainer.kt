package com.example.mvvm.di

import com.example.mvvm.data.TiendaLocalDataSource
import com.example.mvvm.repository.TiendaRepository
import com.example.mvvm.repository.TiendaRepositoryImpl

// Contenedor de dependencias manual (inyección de dependencias sin librerías).
interface AppContainer {
    val tiendaRepository: TiendaRepository
}

class DefaultAppContainer : AppContainer {

    private val tiendaLocalDataSource = TiendaLocalDataSource()

    override val tiendaRepository: TiendaRepository by lazy {
        TiendaRepositoryImpl(tiendaLocalDataSource)
    }
}
