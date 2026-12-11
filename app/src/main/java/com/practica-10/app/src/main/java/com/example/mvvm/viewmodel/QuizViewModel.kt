package com.example.mvvm.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.mvvm.MvvmApp
import com.example.mvvm.model.Pantalla
import com.example.mvvm.repository.QuizRepository
import com.example.mvvm.uistate.QuizUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

// El ViewModel es la única fuente de verdad y guarda toda la lógica del quiz
// (confirmar, siguiente, reiniciar). Las pantallas solo dibujan y avisan eventos.
// Se comunica con: QuizRepository (pide las preguntas) y QuizScreen (la UI).
class QuizViewModel(
    private val repository: QuizRepository
) : ViewModel() {

    // Estado privado que solo el ViewModel puede modificar
    private val _uiState = MutableStateFlow(QuizUiState(preguntas = repository.obtenerPreguntas()))

    // Estado público de solo lectura para la UI
    val uiState: StateFlow<QuizUiState> = _uiState.asStateFlow()

    fun onNombreChange(nombre: String) {
        _uiState.update { it.copy(nombre = nombre) }
    }

    // Inicio -> Quiz (empieza desde la primera pregunta con todo en cero)
    fun onComenzar() {
        _uiState.update { estado ->
            if (!estado.puedeComenzar) {
                estado
            } else {
                estado.copy(
                    pantalla = Pantalla.QUIZ,
                    indicePregunta = 0,
                    seleccionada = null,
                    respondida = false,
                    puntaje = 0
                )
            }
        }
    }

    // Elegir una opción. Después de confirmar ya NO se puede cambiar la respuesta.
    fun onSeleccionar(opcion: Int) {
        _uiState.update { estado ->
            if (estado.respondida) estado else estado.copy(seleccionada = opcion)
        }
    }

    // Confirmar: bloquea la respuesta y suma un punto si fue correcta
    fun onConfirmar() {
        _uiState.update { estado ->
            if (!estado.puedeConfirmar) {
                estado
            } else {
                val acierto = estado.seleccionada == estado.preguntaActual?.correcta
                estado.copy(
                    respondida = true,
                    puntaje = if (acierto) estado.puntaje + 1 else estado.puntaje
                )
            }
        }
    }

    // Siguiente: solo funciona si ya confirmó. En la última pregunta pasa al resultado.
    fun onSiguiente() {
        _uiState.update { estado ->
            when {
                !estado.respondida -> estado
                estado.esUltima -> estado.copy(pantalla = Pantalla.RESULTADO)
                else -> estado.copy(
                    indicePregunta = estado.indicePregunta + 1,
                    seleccionada = null,
                    respondida = false
                )
            }
        }
    }

    // Reiniciar: todo en cero y de regreso a la pantalla de inicio
    fun onReiniciar() {
        _uiState.update { QuizUiState(preguntas = it.preguntas) }
    }

    companion object {
        // Fábrica para crear el ViewModel con su repositorio (sacado del AppContainer)
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val app = this[APPLICATION_KEY] as MvvmApp
                QuizViewModel(app.container.quizRepository)
            }
        }
    }
}
