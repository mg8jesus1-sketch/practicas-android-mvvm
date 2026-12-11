package com.example.mvvm.repository

import com.example.mvvm.data.CuentaLocalDataSource
import com.example.mvvm.model.ConfiguracionCuenta

// Contrato del repositorio: el ViewModel solo conoce esta interfaz.
interface CuentaRepository {
    fun obtenerConfiguracion(): ConfiguracionCuenta
}

// Implementación que usa la fuente de datos local.
class CuentaRepositoryImpl(
    private val dataSource: CuentaLocalDataSource
) : CuentaRepository {

    override fun obtenerConfiguracion(): ConfiguracionCuenta = dataSource.configuracion
}
