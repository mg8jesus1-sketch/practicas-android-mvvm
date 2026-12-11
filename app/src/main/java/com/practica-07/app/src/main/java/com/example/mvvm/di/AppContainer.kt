package com.example.mvvm.di

import com.example.mvvm.data.LoginLocalDataSource
import com.example.mvvm.repository.LoginRepository
import com.example.mvvm.repository.LoginRepositoryImpl

// Contenedor de dependencias manual (inyección de dependencias sin librerías).
interface AppContainer {
    val loginRepository: LoginRepository
}

class DefaultAppContainer : AppContainer {

    private val loginLocalDataSource = LoginLocalDataSource()

    // "by lazy" crea el repositorio solo la primera vez que se usa
    override val loginRepository: LoginRepository by lazy {
        LoginRepositoryImpl(loginLocalDataSource)
    }
}
