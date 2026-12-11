package com.example.mvvm.data

import com.example.mvvm.model.CierreDia

// Fuente de datos local (en memoria). Aquí podría ir Room o una API más adelante.
class AforoLocalDataSource {

    // Capacidad máxima de la sala de estudio
    val aforoMaximo: Int = 50

    // Historial de días cerrados
    private val cierres = mutableListOf<CierreDia>()

    fun guardarCierre(visitas: Int): CierreDia {
        val cierre = CierreDia(numeroDia = cierres.size + 1, visitas = visitas)
        cierres.add(cierre)
        return cierre
    }

    fun obtenerCierres(): List<CierreDia> = cierres.toList()
}
