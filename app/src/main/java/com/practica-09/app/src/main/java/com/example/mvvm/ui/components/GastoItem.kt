package com.example.mvvm.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import com.example.mvvm.model.Categoria
import com.example.mvvm.model.Gasto
import com.example.mvvm.ui.theme.MvvmTheme

// Fila de un gasto: concepto, categoría, monto e ícono para eliminar. STATELESS.
// Se comunica con: ListaGastos.
@Composable
fun GastoItem(
    gasto: Gasto,
    onEliminar: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                gasto.concepto,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                gasto.categoria.etiqueta,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Text(gasto.monto.aPesos(), style = MaterialTheme.typography.titleMedium)
        IconButton(onClick = onEliminar) {
            Icon(Icons.Default.Delete, contentDescription = "Eliminar gasto")
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun GastoItemPreview() {
    MvvmTheme {
        GastoItem(
            gasto = Gasto(1, "Tacos", 85.0, Categoria.COMIDA),
            onEliminar = {}
        )
    }
}
