package com.example.mvvm.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mvvm.model.Filtro
import com.example.mvvm.model.Prioridad
import com.example.mvvm.model.Tarea
import com.example.mvvm.ui.components.ConfirmarBorradoDialog
import com.example.mvvm.ui.components.FiltrosTareas
import com.example.mvvm.ui.components.NuevaTareaForm
import com.example.mvvm.ui.components.TareaItem
import com.example.mvvm.ui.theme.MvvmTheme
import com.example.mvvm.uistate.TareasUiState
import com.example.mvvm.viewmodel.TareasViewModel

// 1) Composable "con estado": se conecta al ViewModel.
//    Lee el uiState y pasa los eventos hacia abajo como lambdas.
@Composable
fun TareasScreen(
    modifier: Modifier = Modifier,
    viewModel: TareasViewModel = viewModel(factory = TareasViewModel.Factory)
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    TareasContent(
        uiState = uiState,
        onTextoChange = viewModel::onTextoChange,
        onPrioridadChange = viewModel::onPrioridadChange,
        onAgregar = viewModel::onAgregar,
        onFiltroChange = viewModel::onFiltroChange,
        onHechaChange = viewModel::onHechaChange,
        onEliminar = viewModel::onEliminar,
        onPedirBorrarCompletadas = viewModel::onPedirBorrarCompletadas,
        onConfirmarBorrado = viewModel::onConfirmarBorrado,
        onCancelarBorrado = viewModel::onCancelarBorrado,
        modifier = modifier
    )
}

// 2) Composable STATELESS: solo dibuja lo que recibe (fácil de previsualizar).
//    No tiene lógica de negocio: solo acomoda los componentes.
@Composable
fun TareasContent(
    uiState: TareasUiState,
    onTextoChange: (String) -> Unit,
    onPrioridadChange: (Prioridad) -> Unit,
    onAgregar: () -> Unit,
    onFiltroChange: (Filtro) -> Unit,
    onHechaChange: (id: Int, hecha: Boolean) -> Unit,
    onEliminar: (id: Int) -> Unit,
    onPedirBorrarCompletadas: () -> Unit,
    onConfirmarBorrado: () -> Unit,
    onCancelarBorrado: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .imePadding()
            .padding(horizontal = 24.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Mis pendientes", style = MaterialTheme.typography.headlineMedium)

        NuevaTareaForm(
            texto = uiState.textoNueva,
            onTextoChange = onTextoChange,
            prioridad = uiState.prioridadNueva,
            onPrioridadChange = onPrioridadChange,
            puedeAgregar = uiState.puedeAgregar,
            onAgregar = onAgregar
        )

        FiltrosTareas(filtro = uiState.filtro, onFiltroChange = onFiltroChange)

        Text(
            text = uiState.resumen,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        // Lista de tareas. "key" ayuda a Compose a saber cuál fila es cuál.
        LazyColumn(modifier = Modifier.weight(1f)) {
            items(items = uiState.tareasVisibles, key = { tarea: Tarea -> tarea.id }) { tarea ->
                TareaItem(
                    tarea = tarea,
                    onCheckedChange = { hecha -> onHechaChange(tarea.id, hecha) },
                    onDelete = { onEliminar(tarea.id) }
                )
                HorizontalDivider()
            }
        }

        OutlinedButton(
            onClick = onPedirBorrarCompletadas,
            enabled = uiState.hayCompletadas,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
        ) {
            Text("Borrar completadas", fontWeight = FontWeight.Bold)
        }
    }

    // El diálogo también es estado: aparece si mostrarDialogo es true
    if (uiState.mostrarDialogo) {
        ConfirmarBorradoDialog(
            cantidad = uiState.completadas,
            onConfirm = onConfirmarBorrado,
            onDismiss = onCancelarBorrado
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun TareasContentPreview() {
    MvvmTheme {
        TareasContent(
            uiState = TareasUiState(
                tareas = listOf(
                    Tarea(1, "Entregar práctica de Cálculo", Prioridad.ALTA),
                    Tarea(2, "Leer capítulo 3 de Física", Prioridad.BAJA, hecha = true),
                    Tarea(3, "Preparar exposición de Ética", Prioridad.MEDIA),
                    Tarea(4, "Resolver tarea de Programación", Prioridad.ALTA, hecha = true)
                )
            ),
            onTextoChange = {},
            onPrioridadChange = {},
            onAgregar = {},
            onFiltroChange = {},
            onHechaChange = { _, _ -> },
            onEliminar = {},
            onPedirBorrarCompletadas = {},
            onConfirmarBorrado = {},
            onCancelarBorrado = {}
        )
    }
}
