package com.example.mvvm.data

import com.example.mvvm.model.Resena

// Fuente de datos local (en memoria). Aquí podría ir Room o una API más adelante.
class ResenasLocalDataSource {

    // Etiquetas que se pueden elegir (selección múltiple)
    val etiquetas: List<String> = listOf("Familiar", "Romántico", "Económico", "Vegetariano", "Rápido")

    private val resenas = mutableListOf<Resena>()

    fun guardarResena(general: Double, comentario: String, etiquetas: Set<String>): Resena {
        val resena = Resena(
            numero = resenas.size + 1,
            general = general,
            comentario = comentario,
            etiquetas = etiquetas
        )
        resenas.add(resena)
        return resena
    }
}
