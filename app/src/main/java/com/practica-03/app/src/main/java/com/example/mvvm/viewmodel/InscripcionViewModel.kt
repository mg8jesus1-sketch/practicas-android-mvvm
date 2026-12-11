package com.example.mvvm.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.mvvm.MvvmApp
import com.example.mvvm.repository.InscripcionRepository
import com.example.mvvm.uistate.InscripcionUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

// Única fuente de verdad del formulario y de la confirmación.
// Nota: el ViewModel sobrevive a la rotación, así que lo escrito no se pierde
// (es lo mismo que pide el reto extra con rememberSaveable).
class InscripcionViewModel(
    private val repository: InscripcionRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(nuevoFormulario())
    val uiState: StateFlow<InscripcionUiState> = _uiState.asStateFlow()

    // Formulario vacío con la lista de talleres actualizada (primer taller seleccionado)
    private fun nuevoFormulario(): InscripcionUiState {
        val talleres = repository.obtenerTalleres()
        return InscripcionUiState(talleres = talleres, tallerId = talleres.firstOrNull()?.id)
    }

    fun onNombreChange(valor: String) = _uiState.update { it.copy(nombre = valor) }

    fun onCorreoChange(valor: String) = _uiState.update { it.copy(correo = valor) }

    // Edad: solo números y máximo 2 dígitos
    fun onEdadChange(valor: String) =
        _uiState.update { it.copy(edad = valor.filter { c -> c.isDigit() }.take(2)) }

    fun onTallerChange(tallerId: Int) = _uiState.update { it.copy(tallerId = tallerId) }

    fun onAvisoChange(acepta: Boolean) = _uiState.update { it.copy(aceptaAviso = acepta) }

    // Botón "Inscribirme"
    fun onInscribirme() {
        // 1) A partir de aquí se muestran los errores
        _uiState.update { it.copy(intentoEnviar = true) }

        val estado = _uiState.value
        val tallerId = estado.tallerId
        if (!estado.formularioValido || tallerId == null) return

        // 2) Todo válido: se guarda en el repositorio y se cambia de pantalla
        val inscripcion = repository.inscribir(
            nombre = estado.nombre,
            correo = estado.correo,
            edad = estado.edad.toInt(),
            tallerId = tallerId
        )
        _uiState.update {
            it.copy(inscripcion = inscripcion, talleres = repository.obtenerTalleres())
        }
    }

    // Botón "Nueva inscripción": limpia todo y regresa al formulario
    fun onNuevaInscripcion() {
        _uiState.value = nuevoFormulario()
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val app = this[APPLICATION_KEY] as MvvmApp
                InscripcionViewModel(app.container.inscripcionRepository)
            }
        }
    }
}
