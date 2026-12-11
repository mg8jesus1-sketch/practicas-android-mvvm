package com.example.mvvm.repository

import com.example.mvvm.data.LoginLocalDataSource

// Contrato del repositorio: el ViewModel solo conoce esta interfaz.
interface LoginRepository {
    fun iniciarSesion(correo: String, password: String): Boolean
}

// Implementación que usa la fuente de datos local.
class LoginRepositoryImpl(
    private val dataSource: LoginLocalDataSource
) : LoginRepository {

    override fun iniciarSesion(correo: String, password: String): Boolean =
        dataSource.credencialesCorrectas(correo, password)
}
