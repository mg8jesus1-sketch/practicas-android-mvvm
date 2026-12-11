package com.example.mvvm.repository

import com.example.mvvm.data.PresupuestoLocalDataSource
import com.example.mvvm.model.Categoria
import com.example.mvvm.model.Gasto

// Contrato del repositorio: el ViewModel solo conoce esta interfaz.
interface PresupuestoRepository {
    fun obtenerIngresoInicial(): Double
    fun crearGasto(concepto: String, monto: Double, categoria: Categoria): Gasto
}

// Implementación que usa la fuente de datos local.
class PresupuestoRepositoryImpl(
    private val dataSource: PresupuestoLocalDataSource
) : PresupuestoRepository {

    override fun obtenerIngresoInicial(): Double = dataSource.ingresoInicial

    override fun crearGasto(concepto: String, monto: Double, categoria: Categoria): Gasto =
        dataSource.crearGasto(concepto, monto, categoria)
}
