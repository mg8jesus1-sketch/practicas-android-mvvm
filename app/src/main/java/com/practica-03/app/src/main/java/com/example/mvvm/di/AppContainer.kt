package com.example.mvvm.di

import com.example.mvvm.data.TalleresLocalDataSource
import com.example.mvvm.repository.InscripcionRepository
import com.example.mvvm.repository.InscripcionRepositoryImpl

// Contenedor de dependencias manual (inyección de dependencias sin librerías).
interface AppContainer {
    val inscripcionRepository: InscripcionRepository
}

class DefaultAppContainer : AppContainer {

    private val talleresLocalDataSource = TalleresLocalDataSource()

    override val inscripcionRepository: InscripcionRepository by lazy {
        InscripcionRepositoryImpl(talleresLocalDataSource)
    }
}
