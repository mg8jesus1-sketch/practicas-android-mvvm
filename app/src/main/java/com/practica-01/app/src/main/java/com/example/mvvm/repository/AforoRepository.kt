package com.example.mvvm.repository

import com.example.mvvm.data.AforoLocalDataSource
import com.example.mvvm.model.CierreDia

// Contrato del repositorio: el ViewModel solo conoce esta interfaz.
interface AforoRepository {
    val aforoMaximo: Int
    fun guardarCierre(visitas: Int): CierreDia
    fun obtenerCierres(): List<CierreDia>
}

// Implementación que usa la fuente de datos local.
class AforoRepositoryImpl(
    private val dataSource: AforoLocalDataSource
) : AforoRepository {

    override val aforoMaximo: Int
        get() = dataSource.aforoMaximo

    override fun guardarCierre(visitas: Int): CierreDia = dataSource.guardarCierre(visitas)

    override fun obtenerCierres(): List<CierreDia> = dataSource.obtenerCierres()
}
