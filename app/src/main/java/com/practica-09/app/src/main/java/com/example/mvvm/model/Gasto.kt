package com.example.mvvm.model

// Un gasto. Es INMUTABLE: para cambiarlo se crea una copia con copy().
data class Gasto(
    val id: Int,
    val concepto: String,
    val monto: Double,
    val categoria: Categoria
)
