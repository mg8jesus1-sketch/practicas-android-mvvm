package com.example.mvvm.uistate

import com.example.mvvm.model.AjustesLectura
import kotlin.math.roundToInt

// Estado de la pantalla de ajustes de lectura.
data class LecturaUiState(
    val ajustes: AjustesLectura = AjustesLectura(),
    val textoEjemplo: String = ""
) {
    // Derivado: texto que se muestra junto al slider ("22 sp")
    val tamanoTexto: String
        get() = "${ajustes.tamano.roundToInt()} sp"

    // Derivado: el botón Restablecer solo tiene sentido si algo cambió
    val hayCambios: Boolean
        get() = ajustes != AjustesLectura()
}
