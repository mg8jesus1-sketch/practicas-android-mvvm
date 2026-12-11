package com.example.mvvm.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.mvvm.MvvmApp
import com.example.mvvm.model.Categoria
import com.example.mvvm.repository.PresupuestoRepository
import com.example.mvvm.uistate.PresupuestoUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

// El ViewModel es la única fuente de verdad de la pantalla.
// La UI solo lee uiState y le avisa de los eventos (onIngresoChange, onAgregarGasto, ...).
// Se comunica con: PresupuestoRepository (ingreso inicial y crear gastos) y PresupuestoScreen (la UI).
class PresupuestoViewModel(
    private val repository: PresupuestoRepository
) : ViewModel() {

    // Estado privado que solo el ViewModel puede modificar
    private val _uiState = MutableStateFlow(
        PresupuestoUiState(ingresoTexto = repository.obtenerIngresoInicial().toLong().toString())
    )

    // Estado público de solo lectura para la UI
    val uiState: StateFlow<PresupuestoUiState> = _uiState.asStateFlow()

    fun onIngresoChange(texto: String) {
        _uiState.update { it.copy(ingresoTexto = texto) }
    }

    // FormularioGasto solo entrega el gasto ya terminado (no cada tecla)
    fun onAgregarGasto(concepto: String, monto: Double, categoria: Categoria) {
        if (concepto.isBlank() || monto <= 0) return
        val gasto = repository.crearGasto(concepto.trim(), monto, categoria)
        _uiState.update { it.copy(gastos = it.gastos + gasto) }
    }

    fun onEliminarGasto(id: Int) {
        _uiState.update { estado ->
            estado.copy(gastos = estado.gastos.filter { it.id != id })
        }
    }

    companion object {
        // Fábrica para crear el ViewModel con su repositorio (sacado del AppContainer)
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val app = this[APPLICATION_KEY] as MvvmApp
                PresupuestoViewModel(app.container.presupuestoRepository)
            }
        }
    }
}
