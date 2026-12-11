package com.example.mvvm.data

import com.example.mvvm.model.Inscripcion
import com.example.mvvm.model.Taller

// Fuente de datos local (en memoria) con los talleres y las inscripciones.
class TalleresLocalDataSource {

    private val talleres = mutableListOf(
        Taller(id = 1, nombre = "Pintura", lugaresDisponibles = 10),
        Taller(id = 2, nombre = "Fotografía", lugaresDisponibles = 6),
        Taller(id = 3, nombre = "Guitarra", lugaresDisponibles = 8)
    )

    private val inscripciones = mutableListOf<Inscripcion>()

    fun obtenerTalleres(): List<Taller> = talleres.toList()

    // Guarda la inscripción y resta un lugar al taller
    fun guardarInscripcion(
        nombre: String,
        correo: String,
        edad: Int,
        tallerId: Int
    ): Inscripcion {
        val indice = talleres.indexOfFirst { it.id == tallerId }
        val taller = talleres[indice]
        talleres[indice] = taller.copy(lugaresDisponibles = taller.lugaresDisponibles - 1)

        val inscripcion = Inscripcion(
            folio = inscripciones.size + 1,
            nombre = nombre,
            correo = correo,
            edad = edad,
            taller = taller.nombre
        )
        inscripciones.add(inscripcion)
        return inscripcion
    }
}
