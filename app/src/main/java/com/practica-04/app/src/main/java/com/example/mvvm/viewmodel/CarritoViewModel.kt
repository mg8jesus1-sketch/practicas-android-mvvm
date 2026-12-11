package com.example.mvvm.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.mvvm.MvvmApp
import com.example.mvvm.repository.TiendaRepository
import com.example.mvvm.uistate.CANTIDAD_MAX
import com.example.mvvm.uistate.CarritoUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

// Única fuente de verdad del carrito.
class CarritoViewModel(
    private val repository: TiendaRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(carritoVacio())
    val uiState: StateFlow<CarritoUiState> = _uiState.asStateFlow()

    private fun carritoVacio(): CarritoUiState {
        val catalogo = repository.obtenerCatalogo()
        return CarritoUiState(catalogo = catalogo, cantidades = List(catalogo.size) { 0 })
    }

    // Cambia la cantidad de UN producto (por su posición en la lista).
    // La lista es inmutable: se copia, se cambia la posición y se reemplaza completa.
    fun onCantidadChange(indice: Int, nuevaCantidad: Int) {
        _uiState.update { estado ->
            val nuevas = estado.cantidades.toMutableList()
            nuevas[indice] = nuevaCantidad.coerceIn(0, CANTIDAD_MAX)
            estado.copy(cantidades = nuevas)
        }
    }

    fun onVaciar() {
        _uiState.update { it.copy(cantidades = List(it.catalogo.size) { 0 }) }
    }

    // Reto extra: el padre solo guarda SI el cupón está aplicado.
    // Lo que se va escribiendo en el campo vive dentro de CuponField.
    fun onAplicarCupon(codigo: String) {
        if (repository.esCuponValido(codigo)) {
            _uiState.update { it.copy(cuponAplicado = true, errorCupon = null) }
        } else {
            _uiState.update { it.copy(cuponAplicado = false, errorCupon = "Cupón no válido") }
        }
    }

    fun onQuitarCupon() {
        _uiState.update { it.copy(cuponAplicado = false, errorCupon = null) }
    }

    fun onConfirmarPedido() {
        val estado = _uiState.value
        if (estado.carritoVacio) return
        val pedido = repository.confirmarPedido(estado.articulos, estado.total)
        _uiState.update { it.copy(pedidoConfirmado = pedido) }
    }

    // Al cerrar el diálogo, el carrito queda vacío para un nuevo pedido
    fun onCerrarConfirmacion() {
        _uiState.value = carritoVacio()
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val app = this[APPLICATION_KEY] as MvvmApp
                CarritoViewModel(app.container.tiendaRepository)
            }
        }
    }
}
