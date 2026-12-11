package com.example.mvvm.repository

import com.example.mvvm.data.AjustesLocalDataSource
import com.example.mvvm.model.AjustesLectura

// Contrato del repositorio: el ViewModel solo conoce esta interfaz.
interface AjustesRepository {
    val textoEjemplo: String
    fun obtenerAjustes(): AjustesLectura
    fun guardarAjustes(ajustes: AjustesLectura)
    fun ajustesPorDefecto(): AjustesLectura
}

class AjustesRepositoryImpl(
    private val dataSource: AjustesLocalDataSource
) : AjustesRepository {

    override val textoEjemplo: String
        get() = dataSource.textoEjemplo

    override fun obtenerAjustes(): AjustesLectura = dataSource.leer()

    override fun guardarAjustes(ajustes: AjustesLectura) = dataSource.guardar(ajustes)

    // Valores por defecto: 18 sp, Normal, claro, Sans
    override fun ajustesPorDefecto(): AjustesLectura = AjustesLectura()
}
