package com.example.mvvm.uistate

import com.example.mvvm.model.Categoria
import com.example.mvvm.model.Gasto
import com.example.mvvm.model.NivelAlerta
import com.example.mvvm.model.aMontoOrNull

// Desde este porcentaje se muestra la alerta amarilla
const val ALERTA_PORCENTAJE = 80

// Todo lo que la pantalla necesita para dibujarse.
// ESTADO: ingresoTexto y gastos.
// DERIVADOS: ingreso, totalGastado, saldo, porcentaje, categoriaTop, nivelAlerta... (se calculan).
// El estado de EDICIÓN del formulario (concepto, monto, categoría) NO está aquí:
// vive dentro de FormularioGasto porque al resto de la pantalla no le importa.
// Lo crea y modifica: PresupuestoViewModel. Lo lee: PresupuestoScreen y sus componentes.
data class PresupuestoUiState(
    val ingresoTexto: String = "",
    val gastos: List<Gasto> = emptyList()
) {
    // Si el texto no es válido, el ingreso se toma como 0
    val ingreso: Double
        get() = ingresoTexto.aMontoOrNull() ?: 0.0

    val ingresoEsError: Boolean
        get() = ingresoTexto.isNotBlank() && ingresoTexto.aMontoOrNull() == null

    val totalGastado: Double
        get() = gastos.sumOf { it.monto }

    val saldo: Double
        get() = ingreso - totalGastado

    // Porcentaje exacto del presupuesto que ya se gastó (para decidir la alerta)
    private val porcentajeExacto: Double
        get() = if (ingreso > 0) totalGastado * 100 / ingreso else 0.0

    // Porcentaje para mostrar (sin decimales)
    val porcentaje: Int
        get() = porcentajeExacto.toInt()

    // Progreso de la barra (0f a 1f)
    val progreso: Float
        get() = if (nivelAlerta == NivelAlerta.ROJA) 1f else (porcentajeExacto / 100).toFloat()

    // Cuánto se gastó en cada categoría
    val gastoPorCategoria: Map<Categoria, Double>
        get() = gastos.groupBy { it.categoria }
            .mapValues { (_, lista) -> lista.sumOf { it.monto } }

    // Categoría donde más se gasta (null si no hay gastos)
    val categoriaTop: Categoria?
        get() = gastoPorCategoria.maxByOrNull { it.value }?.key

    val montoCategoriaTop: Double
        get() = gastoPorCategoria.values.maxOrNull() ?: 0.0

    val nivelAlerta: NivelAlerta
        get() = when {
            totalGastado > ingreso -> NivelAlerta.ROJA
            porcentajeExacto >= ALERTA_PORCENTAJE -> NivelAlerta.AMARILLA
            else -> NivelAlerta.NINGUNA
        }

    // Cuánto se pasó del presupuesto (0 si no se pasó)
    val excedido: Double
        get() = (totalGastado - ingreso).coerceAtLeast(0.0)
}
