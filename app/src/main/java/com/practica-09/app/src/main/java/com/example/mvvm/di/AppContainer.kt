package com.example.mvvm.di

import com.example.mvvm.data.PresupuestoLocalDataSource
import com.example.mvvm.repository.PresupuestoRepository
import com.example.mvvm.repository.PresupuestoRepositoryImpl

// Contenedor de dependencias manual (inyección de dependencias sin librerías).
interface AppContainer {
    val presupuestoRepository: PresupuestoRepository
}

class DefaultAppContainer : AppContainer {

    private val presupuestoLocalDataSource = PresupuestoLocalDataSource()

    // "by lazy" crea el repositorio solo la primera vez que se usa
    override val presupuestoRepository: PresupuestoRepository by lazy {
        PresupuestoRepositoryImpl(presupuestoLocalDataSource)
    }
}
