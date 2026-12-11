package com.example.mvvm.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.mvvm.ui.theme.MvvmTheme

// Chips de etiquetas con selección múltiple. STATELESS.
// "seleccionadas" es un Set que se reemplaza completo (no se modifica por dentro).
// Se comunica con: ResenaContent.
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun EtiquetasSelector(
    opciones: List<String>,
    seleccionadas: Set<String>,
    onToggle: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Etiquetas", style = MaterialTheme.typography.titleMedium)

        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            opciones.forEach { opcion ->
                FilterChip(
                    selected = opcion in seleccionadas,
                    onClick = { onToggle(opcion) },
                    label = { Text(opcion) }
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun EtiquetasSelectorPreview() {
    MvvmTheme {
        EtiquetasSelector(
            opciones = listOf("Familiar", "Romántico", "Económico", "Vegetariano", "Rápido"),
            seleccionadas = setOf("Familiar", "Rápido"),
            onToggle = {}
        )
    }
}
