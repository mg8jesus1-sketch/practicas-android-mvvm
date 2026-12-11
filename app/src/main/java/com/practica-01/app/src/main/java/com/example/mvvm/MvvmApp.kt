package com.example.mvvm

import android.app.Application
import com.example.mvvm.di.AppContainer
import com.example.mvvm.di.DefaultAppContainer

// Clase Application: crea el contenedor una sola vez para toda la app.
class MvvmApp : Application() {

    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = DefaultAppContainer()
    }
}
