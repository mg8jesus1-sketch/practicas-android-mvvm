package com.example.mvvm.uistate

import com.example.mvvm.model.Filtro
import com.example.mvvm.model.Prioridad
import com.example.mvvm.model.Tarea

// Todo lo que la pantalla necesita para dibujarse.
// ESTADO: tareas, textoNueva, prioridadNueva, filtro, mostrarDialogo.
// DERIVADOS: pendientes, tareasVisibles, resumen, ... (se calculan, no se guardan).
// Lo crea y modifica: TareasViewModel. Lo lee: TareasScreen y sus componentes.
data class TareasUiState(
    val tareas: List<Tarea> = emptyList(),
    val textoNueva: String = "",
    val prioridadNueva: Prioridad = Prioridad.MEDIA,
    val filtro: Filtro = Filtro.TODAS,
    val mostrarDialogo: Boolean = false // el diálogo también es estado
) {
    val pendientes: Int
        get() = tareas.count { !it.hecha }

    val completadas: Int
        get() = tareas.count { it.hecha }

    // No se permiten títulos vacíos
    val puedeAgregar: Boolean
        get() = textoNueva.isNotBlank()

    val hayCompletadas: Boolean
        get() = completadas > 0

    // Lista según el filtro, con las de prioridad Alta primero (reto extra).
    // sortedBy crea una lista nueva: la lista original "tareas" no cambia de orden.
    val tareasVisibles: List<Tarea>
        get() {
            val filtradas = when (filtro) {
                Filtro.TODAS -> tareas
                Filtro.PENDIENTES -> tareas.filter { !it.hecha }
                Filtro.HECHAS -> tareas.filter { it.hecha }
            }
            return filtradas.sortedBy { it.prioridad.ordinal }
        }

    val resumen: String
        get() = if (pendientes == 1) {
            "1 pendiente de ${tareas.size}"
        } else {
            "$pendientes pendientes de ${tareas.size}"
        }
}
