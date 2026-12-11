package com.example.mvvm.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.mvvm.MvvmApp
import com.example.mvvm.model.Aspecto
import com.example.mvvm.repository.ResenasRepository
import com.example.mvvm.uistate.COMENTARIO_MAX
import com.example.mvvm.uistate.ResenaUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

// El ViewModel es la única fuente de verdad de la pantalla.
// La UI solo lee uiState y le avisa de los eventos (onCalificacionChange, onPublicar, ...).
// Se comunica con: ResenasRepository (etiquetas y publicar) y ResenaScreen (la UI).
class ResenaViewModel(
    private val repository: ResenasRepository
) : ViewModel() {

    // Estado privado que solo el ViewModel puede modificar
    private val _uiState = MutableStateFlow(
        ResenaUiState(etiquetasDisponibles = repository.obtenerEtiquetas())
    )

    // Estado público de solo lectura para la UI
    val uiState: StateFlow<ResenaUiState> = _uiState.asStateFlow()

    // Reto extra: si toca la misma estrella otra vez, se quita la calificación (0).
    // DECISIÓN: esa lógica vive AQUÍ (en el ViewModel) y no en RatingBar,
    // para que RatingBar siga "tonta": solo avisa qué estrella tocaron.
    fun onCalificacionChange(aspecto: Aspecto, estrellas: Int) {
        _uiState.update { estado ->
            val nueva = if (estado.calificacionDe(aspecto) == estrellas) 0 else estrellas
            when (aspecto) {
                Aspecto.COMIDA -> estado.copy(comida = nueva)
                Aspecto.SERVICIO -> estado.copy(servicio = nueva)
                Aspecto.AMBIENTE -> estado.copy(ambiente = nueva)
            }
        }
    }

    // No se permite escribir más de 200 caracteres
    fun onComentarioChange(texto: String) {
        _uiState.update { it.copy(comentario = texto.take(COMENTARIO_MAX)) }
    }

    // El Set no se modifica: se reemplaza por uno nuevo (con o sin la etiqueta)
    fun onEtiquetaToggle(etiqueta: String) {
        _uiState.update { estado ->
            val nuevas = if (etiqueta in estado.etiquetas) {
                estado.etiquetas - etiqueta
            } else {
                estado.etiquetas + etiqueta
            }
            estado.copy(etiquetas = nuevas)
        }
    }

    fun onPublicar() {
        val estado = _uiState.value
        val general = estado.general
        if (!estado.puedePublicar || general == null) return

        val resena = repository.publicarResena(general, estado.comentario.trim(), estado.etiquetas)
        _uiState.update { it.copy(resenaPublicada = resena) }
    }

    // Vuelve al formulario vacío para escribir otra reseña
    fun onNuevaResena() {
        _uiState.update { ResenaUiState(etiquetasDisponibles = it.etiquetasDisponibles) }
    }

    companion object {
        // Fábrica para crear el ViewModel con su repositorio (sacado del AppContainer)
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val app = this[APPLICATION_KEY] as MvvmApp
                ResenaViewModel(app.container.resenasRepository)
            }
        }
    }
}
