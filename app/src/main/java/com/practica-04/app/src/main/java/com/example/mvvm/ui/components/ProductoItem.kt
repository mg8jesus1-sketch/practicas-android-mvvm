package com.example.mvvm.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.mvvm.model.Producto
import com.example.mvvm.ui.theme.MvvmTheme
import com.example.mvvm.uistate.CANTIDAD_MAX

// Fila de un producto. STATELESS: se reutiliza una vez por cada producto del catálogo.
// Si guardara su propia cantidad, el resumen no podría enterarse: por eso se hoistea.
@Composable
fun ProductoItem(
    producto: Producto,
    cantidad: Int,
    onCantidadChange: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                producto.nombre,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                "${producto.precio.aPesos()} c/u",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        CantidadStepper(
            cantidad = cantidad,
            onCantidadChange = onCantidadChange,
            maximo = CANTIDAD_MAX
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun ProductoItemPreview() {
    MvvmTheme {
        ProductoItem(Producto(1, "Tortillas 1 kg", 24.0), cantidad = 2, onCantidadChange = {})
    }
}
