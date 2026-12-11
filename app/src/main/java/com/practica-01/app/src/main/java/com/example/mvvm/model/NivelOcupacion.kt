package com.example.mvvm.model

// Nivel de ocupación de la sala. Decide el color del indicador.
enum class NivelOcupacion(val mensaje: String) {
    VERDE("Aforo disponible"),
    AMARILLO("La sala se está llenando"),
    ROJO("Sala llena");

    companion object {
        // Regla: verde < 70 %, amarillo 70–99 %, rojo 100 %
        fun desdePorcentaje(porcentaje: Int): NivelOcupacion = when {
            porcentaje >= 100 -> ROJO
            porcentaje >= 70 -> AMARILLO
            else -> VERDE
        }
    }
}
