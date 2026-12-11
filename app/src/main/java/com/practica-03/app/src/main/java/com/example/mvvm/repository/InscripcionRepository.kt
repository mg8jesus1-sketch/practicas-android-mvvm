package com.example.mvvm.repository

import com.example.mvvm.data.TalleresLocalDataSource
import com.example.mvvm.model.Inscripcion
import com.example.mvvm.model.Taller

// Contrato del repositorio: el ViewModel solo conoce esta interfaz.
interface InscripcionRepository {
    fun obtenerTalleres(): List<Taller>
    fun inscribir(nombre: String, correo: String, edad: Int, tallerId: Int): Inscripcion
}

class InscripcionRepositoryImpl(
    private val dataSource: TalleresLocalDataSource
) : InscripcionRepository {

    override fun obtenerTalleres(): List<Taller> = dataSource.obtenerTalleres()

    override fun inscribir(nombre: String, correo: String, edad: Int, tallerId: Int): Inscripcion =
        dataSource.guardarInscripcion(nombre.trim(), correo.trim(), edad, tallerId)
}
