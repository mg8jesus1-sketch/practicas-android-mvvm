package com.example.mvvm.data

import com.example.mvvm.model.Pedido
import com.example.mvvm.model.Producto

// Fuente de datos local (en memoria): catálogo y pedidos de la tienda Don Pepe.
class TiendaLocalDataSource {

    val catalogo: List<Producto> = listOf(
        Producto(id = 1, nombre = "Tortillas 1 kg", precio = 24.00),
        Producto(id = 2, nombre = "Leche 1 L", precio = 27.50),
        Producto(id = 3, nombre = "Huevo 12 pz", precio = 52.00),
        Producto(id = 4, nombre = "Frijol 1 kg", precio = 38.00)
    )

    // Código del cupón vigente
    val codigoCupon: String = "DONPEPE"

    private val pedidos = mutableListOf<Pedido>()

    fun guardarPedido(articulos: Int, total: Double): Pedido {
        val pedido = Pedido(folio = pedidos.size + 1, articulos = articulos, total = total)
        pedidos.add(pedido)
        return pedido
    }
}
