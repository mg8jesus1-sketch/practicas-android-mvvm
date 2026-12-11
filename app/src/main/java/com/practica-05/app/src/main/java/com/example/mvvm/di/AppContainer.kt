package com.example.mvvm.di

import com.example.mvvm.data.CuentaLocalDataSource
import com.example.mvvm.repository.CuentaRepository
import com.example.mvvm.repository.CuentaRepositoryImpl

// Contenedor de dependencias manual (inyección de dependencias sin librerías).
interface AppContainer {
    val cuentaRepository: CuentaRepository
}

class DefaultAppContainer : AppContainer {

    private val cuentaLocalDataSource = CuentaLocalDataSource()

    // "by lazy" crea el repositorio solo la primera vez que se usa
    override val cuentaRepository: CuentaRepository by lazy {
        CuentaRepositoryImpl(cuentaLocalDataSource)
    }
}
