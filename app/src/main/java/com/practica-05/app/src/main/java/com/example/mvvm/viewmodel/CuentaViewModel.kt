package com.example.mvvm.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.mvvm.MvvmApp
import com.example.mvvm.repository.CuentaRepository
import com.example.mvvm.uistate.CuentaUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

// El ViewModel es la única fuente de verdad de la pantalla.
// La UI solo lee uiState y le avisa de los eventos (onMontoChange, onPersonasChange, ...).
// Se comunica con: CuentaRepository (pide la configuración) y CuentaScreen (la UI).
class CuentaViewModel(
    repository: CuentaRepository
) : ViewModel() {

    // Estado privado que solo el ViewModel puede modificar
    private val _uiState = MutableStateFlow(CuentaUiState(config = repository.obtenerConfiguracion()))

    // Estado público de solo lectura para la UI
    val uiState: StateFlow<CuentaUiState> = _uiState.asStateFlow()

    fun onMontoChange(texto: String) {
        _uiState.update { it.copy(montoTexto = texto) }
    }

    fun onPropinaChange(porcentaje: Int) {
        _uiState.update { it.copy(propinaPct = porcentaje.coerceIn(0, it.config.propinaMaxima)) }
    }

    fun onOtroChange(usaOtro: Boolean) {
        _uiState.update { it.copy(usaOtro = usaOtro) }
    }

    fun onPersonasChange(personas: Int) {
        _uiState.update {
            it.copy(personas = personas.coerceIn(it.config.personasMinimo, it.config.personasMaximo))
        }
    }

    fun onRedondearChange(redondear: Boolean) {
        _uiState.update { it.copy(redondear = redondear) }
    }

    companion object {
        // Fábrica para crear el ViewModel con su repositorio (sacado del AppContainer)
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val app = this[APPLICATION_KEY] as MvvmApp
                CuentaViewModel(app.container.cuentaRepository)
            }
        }
    }
}
