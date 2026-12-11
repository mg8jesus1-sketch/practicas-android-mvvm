package com.example.mvvm.uistate

import com.example.mvvm.model.Inscripcion
import com.example.mvvm.model.Taller
import com.example.mvvm.model.validarAviso
import com.example.mvvm.model.validarCorreo
import com.example.mvvm.model.validarEdad
import com.example.mvvm.model.validarNombre
import com.example.mvvm.model.validarTaller

// Estado de las dos pantallas (formulario y confirmación).
data class InscripcionUiState(
    // Campos del formulario
    val nombre: String = "",
    val correo: String = "",
    val edad: String = "",
    val tallerId: Int? = null,
    val aceptaAviso: Boolean = false,
    // Lista de talleres que viene del repositorio
    val talleres: List<Taller> = emptyList(),
    // true después de pulsar "Inscribirme" (antes no se muestran errores)
    val intentoEnviar: Boolean = false,
    // Inscripción aceptada. Si NO es null, se muestra la pantalla de confirmación.
    val inscripcion: Inscripcion? = null
) {
    // ---------- Derivados (se calculan, no se guardan) ----------

    val tallerSeleccionado: Taller?
        get() = talleres.find { it.id == tallerId }

    // ¿Qué pantalla mostrar?
    val inscrito: Boolean
        get() = inscripcion != null

    // Los errores solo se muestran si ya se intentó enviar
    val errorNombre: String? get() = if (intentoEnviar) validarNombre(nombre) else null
    val errorCorreo: String? get() = if (intentoEnviar) validarCorreo(correo) else null
    val errorEdad: String? get() = if (intentoEnviar) validarEdad(edad) else null
    val errorTaller: String? get() = if (intentoEnviar) validarTaller(tallerSeleccionado) else null
    val errorAviso: String? get() = if (intentoEnviar) validarAviso(aceptaAviso) else null

    // El formulario es válido si NINGUNA validación regresa error
    val formularioValido: Boolean
        get() = validarNombre(nombre) == null &&
            validarCorreo(correo) == null &&
            validarEdad(edad) == null &&
            validarTaller(tallerSeleccionado) == null &&
            validarAviso(aceptaAviso) == null

    // Texto de cupo: "Quedan 6 lugares en este taller"
    val textoCupo: String?
        get() = tallerSeleccionado?.let {
            when (it.lugaresDisponibles) {
                0 -> "Ya no quedan lugares en este taller"
                1 -> "Queda 1 lugar en este taller"
                else -> "Quedan ${it.lugaresDisponibles} lugares en este taller"
            }
        }
}
