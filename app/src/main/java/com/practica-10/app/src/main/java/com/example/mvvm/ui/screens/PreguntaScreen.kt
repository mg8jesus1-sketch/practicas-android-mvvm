package com.example.mvvm.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.mvvm.model.EstadoOpcion
import com.example.mvvm.model.Pregunta
import com.example.mvvm.ui.components.OpcionRespuesta
import com.example.mvvm.ui.components.ProgresoQuiz
import com.example.mvvm.ui.components.RetroalimentacionCard
import com.example.mvvm.ui.theme.MvvmTheme

// Pantalla de una pregunta. 100 % STATELESS: no decide nada, solo dibuja lo que recibe.
// "estadoDeOpcion" le dice cómo pintar cada opción (normal, seleccionada, correcta o incorrecta).
// Se comunica con: QuizContent.
@Composable
fun PreguntaScreen(
    pregunta: Pregunta,
    numero: Int,
    total: Int,
    estadoDeOpcion: (Int) -> EstadoOpcion,
    respondida: Boolean,
    respuestaFueCorrecta: Boolean,
    puedeConfirmar: Boolean,
    esUltima: Boolean,
    onSeleccionar: (Int) -> Unit,
    onConfirmar: () -> Unit,
    onSiguiente: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        ProgresoQuiz(numero = numero, total = total)

        Text(pregunta.texto, style = MaterialTheme.typography.titleLarge)

        pregunta.opciones.forEachIndexed { indice, texto ->
            OpcionRespuesta(
                letra = 'A' + indice,
                texto = texto,
                estado = estadoDeOpcion(indice),
                onClick = { onSeleccionar(indice) }
            )
        }

        // Retroalimentación: solo después de confirmar
        if (respondida) {
            RetroalimentacionCard(
                esCorrecta = respuestaFueCorrecta,
                respuestaCorrecta = pregunta.opciones[pregunta.correcta]
            )
        }

        Button(
            onClick = onConfirmar,
            enabled = puedeConfirmar,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
        ) {
            Text("Confirmar", fontWeight = FontWeight.Bold)
        }

        // "Siguiente" solo se habilita después de confirmar
        OutlinedButton(
            onClick = onSiguiente,
            enabled = respondida,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
        ) {
            Text(if (esUltima) "Ver resultado" else "Siguiente", fontWeight = FontWeight.Bold)
        }
    }
}

private val preguntaEjemplo = Pregunta(
    texto = "¿Qué estructura repite un bloque de código mientras se cumple una condición?",
    opciones = listOf("if", "while", "return", "import"),
    correcta = 1
)

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun PreguntaSinConfirmarPreview() {
    MvvmTheme {
        PreguntaScreen(
            pregunta = preguntaEjemplo,
            numero = 2,
            total = 5,
            estadoDeOpcion = { if (it == 0) EstadoOpcion.SELECCIONADA else EstadoOpcion.NORMAL },
            respondida = false,
            respuestaFueCorrecta = false,
            puedeConfirmar = true,
            esUltima = false,
            onSeleccionar = {},
            onConfirmar = {},
            onSiguiente = {}
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun PreguntaIncorrectaPreview() {
    MvvmTheme {
        PreguntaScreen(
            pregunta = preguntaEjemplo,
            numero = 2,
            total = 5,
            estadoDeOpcion = {
                when (it) {
                    0 -> EstadoOpcion.INCORRECTA
                    1 -> EstadoOpcion.CORRECTA
                    else -> EstadoOpcion.NORMAL
                }
            },
            respondida = true,
            respuestaFueCorrecta = false,
            puedeConfirmar = false,
            esUltima = false,
            onSeleccionar = {},
            onConfirmar = {},
            onSiguiente = {}
        )
    }
}
