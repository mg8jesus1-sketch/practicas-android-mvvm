package com.example.mvvm.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.mvvm.MvvmApp
import com.example.mvvm.model.Filtro
import com.example.mvvm.model.Prioridad
import com.example.mvvm.repository.TareasRepository
import com.example.mvvm.uistate.TareasUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

// El ViewModel es la única fuente de verdad de la pantalla.
// La UI solo lee uiState y le avisa de los eventos (onAgregar, onHechaChange, ...).
// Se comunica con: TareasRepository (crea las tareas) y TareasScreen (la UI).
class TareasViewModel(
    private val repository: TareasRepository
) : ViewModel() {

    // Estado privado que solo el ViewModel puede modificar
    private val _uiState = MutableStateFlow(TareasUiState())

    // Estado público de solo lectura para la UI
    val uiState: StateFlow<TareasUiState> = _uiState.asStateFlow()

    fun onTextoChange(texto: String) {
        _uiState.update { it.copy(textoNueva = texto) }
    }

    fun onPrioridadChange(prioridad: Prioridad) {
        _uiState.update { it.copy(prioridadNueva = prioridad) }
    }

    // Agrega la tarea nueva y limpia el campo. Si el título está vacío no hace nada.
    fun onAgregar() {
        val estado = _uiState.value
        if (!estado.puedeAgregar) return
        val tarea = repository.crearTarea(estado.textoNueva.trim(), estado.prioridadNueva)
        _uiState.update { it.copy(tareas = it.tareas + tarea, textoNueva = "") }
    }

    // La tarea es inmutable: se reemplaza por una copia con hecha cambiada
    fun onHechaChange(id: Int, hecha: Boolean) {
        _uiState.update { estado ->
            estado.copy(
                tareas = estado.tareas.map { tarea ->
                    if (tarea.id == id) tarea.copy(hecha = hecha) else tarea
                }
            )
        }
    }

    fun onEliminar(id: Int) {
        _uiState.update { estado ->
            estado.copy(tareas = estado.tareas.filter { it.id != id })
        }
    }

    fun onFiltroChange(filtro: Filtro) {
        _uiState.update { it.copy(filtro = filtro) }
    }

    // "Borrar completadas" solo abre el diálogo
    fun onPedirBorrarCompletadas() {
        _uiState.update { it.copy(mostrarDialogo = true) }
    }

    fun onCancelarBorrado() {
        _uiState.update { it.copy(mostrarDialogo = false) }
    }

    // Solo al confirmar se eliminan las tareas hechas
    fun onConfirmarBorrado() {
        _uiState.update { estado ->
            estado.copy(
                tareas = estado.tareas.filter { !it.hecha },
                mostrarDialogo = false
            )
        }
    }

    companion object {
        // Fábrica para crear el ViewModel con su repositorio (sacado del AppContainer)
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val app = this[APPLICATION_KEY] as MvvmApp
                TareasViewModel(app.container.tareasRepository)
            }
        }
    }
}
