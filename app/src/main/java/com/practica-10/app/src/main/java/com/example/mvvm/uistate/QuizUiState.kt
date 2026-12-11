package com.example.mvvm.uistate

import com.example.mvvm.model.EstadoOpcion
import com.example.mvvm.model.Pantalla
import com.example.mvvm.model.Pregunta

// Todo lo que el quiz necesita para dibujarse (única fuente de verdad).
// ESTADO: pantalla, nombre, indicePregunta, seleccionada, respondida, puntaje.
// DERIVADOS: preguntaActual, total, numeroPregunta, esUltima, puedeConfirmar, ... (se calculan).
// Lo crea y modifica: QuizViewModel. Lo lee: QuizScreen y las tres pantallas.
data class QuizUiState(
    val preguntas: List<Pregunta> = emptyList(),
    val pantalla: Pantalla = Pantalla.INICIO,
    val nombre: String = "",
    val indicePregunta: Int = 0,
    val seleccionada: Int? = null, // null = todavía no elige
    val respondida: Boolean = false,
    val puntaje: Int = 0
) {
    val total: Int
        get() = preguntas.size

    val preguntaActual: Pregunta?
        get() = preguntas.getOrNull(indicePregunta)

    // Número que se muestra al alumno (1 a 5)
    val numeroPregunta: Int
        get() = indicePregunta + 1

    val esUltima: Boolean
        get() = indicePregunta == total - 1

    val puedeComenzar: Boolean
        get() = nombre.isNotBlank()

    // Solo se confirma si eligió una opción y todavía no confirmó
    val puedeConfirmar: Boolean
        get() = seleccionada != null && !respondida

    val respuestaFueCorrecta: Boolean
        get() = respondida && seleccionada == preguntaActual?.correcta

    val textoRespuestaCorrecta: String
        get() = preguntaActual?.let { it.opciones[it.correcta] } ?: ""

    // Cómo se dibuja cada opción según el momento del quiz
    fun estadoDeOpcion(indice: Int): EstadoOpcion = when {
        respondida && indice == preguntaActual?.correcta -> EstadoOpcion.CORRECTA
        respondida && indice == seleccionada -> EstadoOpcion.INCORRECTA
        !respondida && indice == seleccionada -> EstadoOpcion.SELECCIONADA
        else -> EstadoOpcion.NORMAL
    }

    // Mensaje de la pantalla final según el porcentaje de aciertos
    val mensajeResultado: String
        get() {
            val porcentaje = if (total > 0) puntaje * 100 / total else 0
            return when {
                porcentaje >= 80 -> "¡Excelente! Dominas los fundamentos."
                porcentaje >= 60 -> "¡Bien! Repasa un poco más y quedas listo."
                else -> "Necesitas practicar más. ¡Tú puedes!"
            }
        }
}
