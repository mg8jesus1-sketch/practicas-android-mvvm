package com.example.mvvm.repository

import com.example.mvvm.data.TiendaLocalDataSource
import com.example.mvvm.model.Pedido
import com.example.mvvm.model.Producto

// Contrato del repositorio: el ViewModel solo conoce esta interfaz.
interface TiendaRepository {
    fun obtenerCatalogo(): List<Producto>
    fun esCuponValido(codigo: String): Boolean
    fun confirmarPedido(articulos: Int, total: Double): Pedido
}

class TiendaRepositoryImpl(
    private val dataSource: TiendaLocalDataSource
) : TiendaRepository {

    override fun obtenerCatalogo(): List<Producto> = dataSource.catalogo

    // Ignora mayúsculas/minúsculas y espacios: "donpepe " también vale
    override fun esCuponValido(codigo: String): Boolean =
        codigo.trim().equals(dataSource.codigoCupon, ignoreCase = true)

    override fun confirmarPedido(articulos: Int, total: Double): Pedido =
        dataSource.guardarPedido(articulos, total)
}
