package com.example.mvvm.uistate

import com.example.mvvm.model.Pedido
import com.example.mvvm.model.Producto

// Reglas de negocio de la tienda
const val CANTIDAD_MAX = 10
const val MINIMO_DESCUENTO = 200.0      // 10 % si el subtotal es de $200 o más
const val PORCENTAJE_DESCUENTO = 0.10
const val MINIMO_ENVIO_GRATIS = 150.0   // envío gratis desde $150 (ya con descuento)
const val COSTO_ENVIO = 25.0
const val DESCUENTO_CUPON = 20.0        // reto extra: cupón DONPEPE

// Estado del carrito. Las cantidades viven AQUÍ (en el padre) y no en cada producto:
// así el resumen puede leerlas todas para calcular el total.
data class CarritoUiState(
    val catalogo: List<Producto> = emptyList(),
    val cantidades: List<Int> = emptyList(), // una posición por producto
    val cuponAplicado: Boolean = false,
    val errorCupon: String? = null,
    val pedidoConfirmado: Pedido? = null     // si no es null se muestra el diálogo
) {
    // ---------- Derivados (se calculan con sumOf / if, no se guardan) ----------

    val articulos: Int
        get() = cantidades.sum()

    val carritoVacio: Boolean
        get() = articulos == 0

    val subtotal: Double
        get() = catalogo.indices.sumOf { i -> catalogo[i].precio * cantidades.getOrElse(i) { 0 } }

    val descuento: Double
        get() = if (subtotal >= MINIMO_DESCUENTO) subtotal * PORCENTAJE_DESCUENTO else 0.0

    // El cupón nunca puede dejar el monto en negativo
    val descuentoCupon: Double
        get() = if (cuponAplicado && !carritoVacio) minOf(DESCUENTO_CUPON, subtotal - descuento) else 0.0

    private val subtotalConDescuento: Double
        get() = subtotal - descuento - descuentoCupon

    val envio: Double
        get() = when {
            carritoVacio -> 0.0
            subtotalConDescuento >= MINIMO_ENVIO_GRATIS -> 0.0
            else -> COSTO_ENVIO
        }

    val envioGratis: Boolean
        get() = !carritoVacio && envio == 0.0

    val total: Double
        get() = subtotalConDescuento + envio
}
