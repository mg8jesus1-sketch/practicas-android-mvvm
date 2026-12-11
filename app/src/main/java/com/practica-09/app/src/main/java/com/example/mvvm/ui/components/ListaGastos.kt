package com.example.mvvm.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.mvvm.model.Categoria
import com.example.mvvm.model.Gasto
import com.example.mvvm.ui.theme.MvvmTheme

// Lista de gastos. STATELESS. Si no hay gastos muestra un mensaje.
// Se comunica con: PresupuestoContent.
@Composable
fun ListaGastos(
    gastos: List<Gasto>,
    onEliminar: (Gasto) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        if (gastos.isEmpty()) {
            Text(
                "Aún no has registrado gastos",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        } else {
            gastos.forEach { gasto ->
                GastoItem(gasto = gasto, onEliminar = { onEliminar(gasto) })
                HorizontalDivider()
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun ListaGastosPreview() {
    MvvmTheme {
        ListaGastos(
            gastos = listOf(
                Gasto(1, "Renta del cuarto", 1800.0, Categoria.RENTA),
                Gasto(2, "Tacos", 85.0, Categoria.COMIDA)
            ),
            onEliminar = {}
        )
    }
}
