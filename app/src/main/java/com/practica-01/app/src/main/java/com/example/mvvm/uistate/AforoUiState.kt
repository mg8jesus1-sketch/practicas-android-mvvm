package com.example.mvvm.uistate

import com.example.mvvm.model.NivelOcupacion

// Todo lo que la pantalla necesita para dibujarse.
// Solo actuales y visitasDelDia son ESTADO; lo demás son valores DERIVADOS (se calculan).
data class AforoUiState(
    val actuales: Int = 0,
    val visitasDelDia: Int = 0,
    val maximo: Int = 50,
    val ultimoCierre: Int? = null // visitas del último día cerrado (null = aún no se cierra ninguno)
) {
    // Derivado: porcentaje de ocupación (0 a 100)
    val porcentaje: Int
        get() = if (maximo == 0) 0 else actuales * 100 / maximo

    // Derivado: progreso para la barra (0f a 1f)
    val progreso: Float
        get() = if (maximo == 0) 0f else actuales / maximo.toFloat()

    // Derivado: color del indicador
    val nivel: NivelOcupacion
        get() = NivelOcupacion.desdePorcentaje(porcentaje)

    // Derivados para habilitar/deshabilitar botones
    val puedeEntrar: Boolean
        get() = actuales < maximo

    val puedeSalir: Boolean
        get() = actuales > 0
}
