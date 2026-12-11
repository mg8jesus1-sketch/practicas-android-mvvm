package com.example.mvvm.ui.screens

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mvvm.model.Pantalla
import com.example.mvvm.uistate.QuizUiState
import com.example.mvvm.viewmodel.QuizViewModel

// 1) Composable "con estado": se conecta al ViewModel.
//    Lee el uiState y pasa los eventos hacia abajo como lambdas.
@Composable
fun QuizScreen(
    modifier: Modifier = Modifier,
    viewModel: QuizViewModel = viewModel(factory = QuizViewModel.Factory)
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    QuizContent(
        uiState = uiState,
        onNombreChange = viewModel::onNombreChange,
        onComenzar = viewModel::onComenzar,
        onSeleccionar = viewModel::onSeleccionar,
        onConfirmar = viewModel::onConfirmar,
        onSiguiente = viewModel::onSiguiente,
        onReiniciar = viewModel::onReiniciar,
        modifier = modifier
    )
}

// 2) Composable STATELESS: "navegación simulada". Según la pantalla del estado,
//    dibuja Inicio, Pregunta o Resultado. No hay NavController.
@Composable
fun QuizContent(
    uiState: QuizUiState,
    onNombreChange: (String) -> Unit,
    onComenzar: () -> Unit,
    onSeleccionar: (Int) -> Unit,
    onConfirmar: () -> Unit,
    onSiguiente: () -> Unit,
    onReiniciar: () -> Unit,
    modifier: Modifier = Modifier
) {
    when (uiState.pantalla) {
        Pantalla.INICIO -> InicioScreen(
            nombre = uiState.nombre,
            onNombreChange = onNombreChange,
            puedeComenzar = uiState.puedeComenzar,
            totalPreguntas = uiState.total,
            onComenzar = onComenzar,
            modifier = modifier
        )

        Pantalla.QUIZ -> uiState.preguntaActual?.let { pregunta ->
            PreguntaScreen(
                pregunta = pregunta,
                numero = uiState.numeroPregunta,
                total = uiState.total,
                estadoDeOpcion = uiState::estadoDeOpcion,
                respondida = uiState.respondida,
                respuestaFueCorrecta = uiState.respuestaFueCorrecta,
                puedeConfirmar = uiState.puedeConfirmar,
                esUltima = uiState.esUltima,
                onSeleccionar = onSeleccionar,
                onConfirmar = onConfirmar,
                onSiguiente = onSiguiente,
                modifier = modifier
            )
        }

        Pantalla.RESULTADO -> ResultadoScreen(
            nombre = uiState.nombre,
            puntaje = uiState.puntaje,
            total = uiState.total,
            mensaje = uiState.mensajeResultado,
            onReiniciar = onReiniciar,
            modifier = modifier
        )
    }
}
