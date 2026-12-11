package com.example.mvvm.uistate

import com.example.mvvm.model.Aspecto
import com.example.mvvm.model.Resena

// Reglas del comentario
const val COMENTARIO_MIN = 20     // mínimo para poder publicar
const val COMENTARIO_MAX = 200    // no se permite escribir más
const val COMENTARIO_AVISO = 180  // desde aquí el contador se pone en rojo

// Todo lo que la pantalla necesita para dibujarse.
// ESTADO: comida, servicio, ambiente (0 = sin calificar), comentario, etiquetas, resenaPublicada.
// DERIVADOS: general, puedePublicar, publicada (se calculan, no se guardan).
// Lo crea y modifica: ResenaViewModel. Lo lee: ResenaScreen y sus componentes.
data class ResenaUiState(
    val etiquetasDisponibles: List<String> = emptyList(),
    val comida: Int = 0,
    val servicio: Int = 0,
    val ambiente: Int = 0,
    val comentario: String = "",
    val etiquetas: Set<String> = emptySet(), // se reemplaza completo, nunca se modifica
    val resenaPublicada: Resena? = null      // si no es null se muestra la tarjeta de resumen
) {
    fun calificacionDe(aspecto: Aspecto): Int = when (aspecto) {
        Aspecto.COMIDA -> comida
        Aspecto.SERVICIO -> servicio
        Aspecto.AMBIENTE -> ambiente
    }

    // Promedio de las tres. Solo existe si las tres tienen calificación.
    val general: Double?
        get() = if (comida > 0 && servicio > 0 && ambiente > 0) {
            (comida + servicio + ambiente) / 3.0
        } else null

    // Publicar: las tres calificaciones + comentario de al menos 20 caracteres
    val puedePublicar: Boolean
        get() = general != null && comentario.trim().length >= COMENTARIO_MIN

    val publicada: Boolean
        get() = resenaPublicada != null
}
