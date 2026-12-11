package com.example.mvvm.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.mvvm.MvvmApp
import com.example.mvvm.repository.AforoRepository
import com.example.mvvm.uistate.AforoUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

// Tamaño del grupo para el botón "+5 (grupo)" (reto extra)
private const val TAMANO_GRUPO = 5

// El ViewModel es la única fuente de verdad de la pantalla.
// La UI solo lee uiState y le avisa de los eventos (onEntra, onSale, ...).
class AforoViewModel(
    private val repository: AforoRepository
) : ViewModel() {

    // Estado privado que solo el ViewModel puede modificar
    private val _uiState = MutableStateFlow(AforoUiState(maximo = repository.aforoMaximo))

    // Estado público de solo lectura para la UI
    val uiState: StateFlow<AforoUiState> = _uiState.asStateFlow()

    // Entra una persona: suma a las actuales y a las visitas del día
    fun onEntra() {
        _uiState.update { estado ->
            if (!estado.puedeEntrar) estado
            else estado.copy(
                actuales = estado.actuales + 1,
                visitasDelDia = estado.visitasDelDia + 1
            )
        }
    }

    // Reto extra: entra un grupo de hasta 5 sin pasar del máximo
    fun onEntraGrupo() {
        _uiState.update { estado ->
            val nuevasActuales = (estado.actuales + TAMANO_GRUPO).coerceAtMost(estado.maximo)
            val entraron = nuevasActuales - estado.actuales
            estado.copy(
                actuales = nuevasActuales,
                visitasDelDia = estado.visitasDelDia + entraron
            )
        }
    }

    // Sale una persona: solo resta a las actuales (las visitas nunca bajan)
    fun onSale() {
        _uiState.update { estado ->
            if (!estado.puedeSalir) estado
            else estado.copy(actuales = estado.actuales - 1)
        }
    }

    // Cierra el día: guarda las visitas en el repositorio y reinicia ambos contadores
    fun onCerrarDia() {
        val cierre = repository.guardarCierre(_uiState.value.visitasDelDia)
        _uiState.update { estado ->
            estado.copy(
                actuales = 0,
                visitasDelDia = 0,
                ultimoCierre = cierre.visitas
            )
        }
    }

    companion object {
        // Fábrica para crear el ViewModel con su repositorio (sacado del AppContainer)
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val app = this[APPLICATION_KEY] as MvvmApp
                AforoViewModel(app.container.aforoRepository)
            }
        }
    }
}
