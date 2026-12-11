package com.example.mvvm.data

import com.example.mvvm.model.AjustesLectura

// Fuente de datos local (en memoria). Más adelante podría ser DataStore.
class AjustesLocalDataSource {

    // Párrafo de ejemplo para la vista previa
    val textoEjemplo: String =
        "Era una noche tranquila en el pueblo cuando las campanas comenzaron a sonar, " +
            "y nadie supo por qué."

    // Ajustes guardados actualmente (empiezan con los valores por defecto)
    private var ajustesGuardados = AjustesLectura()

    fun leer(): AjustesLectura = ajustesGuardados

    fun guardar(ajustes: AjustesLectura) {
        ajustesGuardados = ajustes
    }
}
