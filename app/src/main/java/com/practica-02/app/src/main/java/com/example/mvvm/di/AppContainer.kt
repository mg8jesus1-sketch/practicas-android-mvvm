package com.example.mvvm.di

import com.example.mvvm.data.AjustesLocalDataSource
import com.example.mvvm.repository.AjustesRepository
import com.example.mvvm.repository.AjustesRepositoryImpl

// Contenedor de dependencias manual (inyección de dependencias sin librerías).
interface AppContainer {
    val ajustesRepository: AjustesRepository
}

class DefaultAppContainer : AppContainer {

    private val ajustesLocalDataSource = AjustesLocalDataSource()

    override val ajustesRepository: AjustesRepository by lazy {
        AjustesRepositoryImpl(ajustesLocalDataSource)
    }
}
