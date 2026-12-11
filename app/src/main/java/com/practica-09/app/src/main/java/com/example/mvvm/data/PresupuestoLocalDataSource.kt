package com.example.mvvm.data

import com.example.mvvm.model.Categoria
import com.example.mvvm.model.Gasto

// Fuente de datos local (en memoria). Aquí podría ir Room o una API más adelante.
class PresupuestoLocalDataSource {

    // Beca mensual por defecto
    val ingresoInicial: Double = 4500.0

    // Siguiente número de gasto (cada gasto tiene un id distinto)
    private var siguienteId = 1

    fun crearGasto(concepto: String, monto: Double, categoria: Categoria): Gasto {
        val gasto = Gasto(id = siguienteId, concepto = concepto, monto = monto, categoria = categoria)
        siguienteId++
        return gasto
    }
}
