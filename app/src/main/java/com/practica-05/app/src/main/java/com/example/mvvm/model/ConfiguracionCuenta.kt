package com.example.mvvm.model

// Reglas de la app: qué propinas hay y los límites de personas, propina y monto.
data class ConfiguracionCuenta(
    val opcionesPropina: List<Int> = listOf(10, 15, 20),
    val personasMinimo: Int = 1,
    val personasMaximo: Int = 20,
    val propinaMaxima: Int = 30,
    val montoMaximo: Double = 1_000_000.0
)
