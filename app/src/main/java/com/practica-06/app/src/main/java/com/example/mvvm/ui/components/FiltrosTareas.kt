package com.example.mvvm.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.mvvm.model.Filtro
import com.example.mvvm.ui.theme.MvvmTheme

// Chips de filtro: Todas, Pendientes y Hechas. STATELESS.
// Se comunica con: TareasContent.
@Composable
fun FiltrosTareas(
    filtro: Filtro,
    onFiltroChange: (Filtro) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(modifier = modifier, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Filtro.entries.forEach { opcion ->
            FilterChip(
                selected = filtro == opcion,
                onClick = { onFiltroChange(opcion) },
                label = { Text(opcion.etiqueta) }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun FiltrosTareasPreview() {
    MvvmTheme {
        FiltrosTareas(filtro = Filtro.PENDIENTES, onFiltroChange = {})
    }
}
