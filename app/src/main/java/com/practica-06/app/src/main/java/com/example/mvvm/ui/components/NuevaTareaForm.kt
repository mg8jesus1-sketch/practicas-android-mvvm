package com.example.mvvm.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.mvvm.model.Prioridad
import com.example.mvvm.ui.theme.MvvmTheme

// Barra para agregar una tarea: título + chips de prioridad + botón Agregar.
// STATELESS: no guarda nada, solo recibe los valores y avisa los cambios.
// Se comunica con: TareasContent.
@Composable
fun NuevaTareaForm(
    texto: String,
    onTextoChange: (String) -> Unit,
    prioridad: Prioridad,
    onPrioridadChange: (Prioridad) -> Unit,
    puedeAgregar: Boolean,
    onAgregar: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedTextField(
                value = texto,
                onValueChange = onTextoChange,
                label = { Text("Nueva tarea") },
                singleLine = true,
                modifier = Modifier.weight(1f)
            )
            Button(onClick = onAgregar, enabled = puedeAgregar) {
                Text("Agregar")
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Prioridad.entries.forEach { opcion ->
                FilterChip(
                    selected = prioridad == opcion,
                    onClick = { onPrioridadChange(opcion) },
                    label = { Text(opcion.etiqueta) }
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun NuevaTareaFormPreview() {
    MvvmTheme {
        NuevaTareaForm(
            texto = "Estudiar para el examen",
            onTextoChange = {},
            prioridad = Prioridad.ALTA,
            onPrioridadChange = {},
            puedeAgregar = true,
            onAgregar = {}
        )
    }
}
