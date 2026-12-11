package com.example.mvvm.model

// Pedido ya confirmado (se muestra en el diálogo de confirmación).
data class Pedido(
    val folio: Int,
    val articulos: Int,
    val total: Double
)
