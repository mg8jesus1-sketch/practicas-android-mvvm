package com.example.mvvm.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.mvvm.MvvmApp
import com.example.mvvm.model.AjustesLectura
import com.example.mvvm.model.Interlineado
import com.example.mvvm.repository.AjustesRepository
import com.example.mvvm.uistate.LecturaUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

// El ViewModel es el "padre" de la pantalla: dueño del estado que comparten
// los controles y la vista previa (dos composables hermanos).
class LecturaViewModel(
    private val repository: AjustesRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(
        LecturaUiState(
            ajustes = repository.obtenerAjustes(),
            textoEjemplo = repository.textoEjemplo
        )
    )
    val uiState: StateFlow<LecturaUiState> = _uiState.asStateFlow()

    // Reto extra: un solo callback que recibe el objeto completo ya modificado con copy()
    fun onAjustesChange(nuevos: AjustesLectura) {
        _uiState.update { it.copy(ajustes = nuevos) }
        repository.guardarAjustes(nuevos)
    }

    // Eventos individuales (la versión "básica" del ejercicio). Todos usan copy().
    fun onTamanoChange(tamano: Float) =
        onAjustesChange(_uiState.value.ajustes.copy(tamano = tamano))

    fun onInterlineadoChange(interlineado: Interlineado) =
        onAjustesChange(_uiState.value.ajustes.copy(interlineado = interlineado))

    fun onModoOscuroChange(activo: Boolean) =
        onAjustesChange(_uiState.value.ajustes.copy(modoOscuro = activo))

    fun onUsaSerifChange(usaSerif: Boolean) =
        onAjustesChange(_uiState.value.ajustes.copy(usaSerif = usaSerif))

    // Restablecer: 18 sp, Normal, claro, Sans
    fun onRestablecer() = onAjustesChange(repository.ajustesPorDefecto())

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val app = this[APPLICATION_KEY] as MvvmApp
                LecturaViewModel(app.container.ajustesRepository)
            }
        }
    }
}
