package com.example.mvvm.ui.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.mvvm.model.Prioridad
import com.example.mvvm.model.Tarea
import com.example.mvvm.ui.theme.MvvmTheme

// Fila de una tarea. STATELESS: se reutiliza una vez por cada tarea de la lista.
// Se comunica con: TareasContent (que le pasa la tarea y los eventos).
@Composable
fun TareaItem(
    tarea: Tarea,
    onCheckedChange: (Boolean) -> Unit,
    onDelete: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(checked = tarea.hecha, onCheckedChange = onCheckedChange)

        Text(
            text = tarea.titulo,
            style = MaterialTheme.typography.bodyLarge,
            // Tachado si ya está hecha
            textDecoration = if (tarea.hecha) TextDecoration.LineThrough else TextDecoration.None,
            color = if (tarea.hecha) {
                MaterialTheme.colorScheme.onSurfaceVariant
            } else {
                MaterialTheme.colorScheme.onSurface
            },
            modifier = Modifier
                .weight(1f)
                .padding(end = 8.dp)
        )

        PrioridadEtiqueta(prioridad = tarea.prioridad)

        IconButton(onClick = onDelete) {
            Icon(Icons.Default.Delete, contentDescription = "Eliminar tarea")
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun TareaItemPreview() {
    MvvmTheme {
        TareaItem(
            tarea = Tarea(1, "Entregar práctica de Cálculo", Prioridad.ALTA),
            onCheckedChange = {},
            onDelete = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun TareaItemHechaPreview() {
    MvvmTheme {
        TareaItem(
            tarea = Tarea(2, "Leer capítulo 3", Prioridad.BAJA, hecha = true),
            onCheckedChange = {},
            onDelete = {}
        )
    }
}
