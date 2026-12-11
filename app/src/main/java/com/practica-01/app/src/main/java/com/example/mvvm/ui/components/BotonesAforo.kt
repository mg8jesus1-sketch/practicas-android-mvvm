package com.example.mvvm.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.mvvm.ui.theme.MvvmTheme

// Botones Sale / Entra / +5. STATELESS: recibe si están habilitados y qué hacer al pulsarlos.
@Composable
fun BotonesAforo(
    puedeSalir: Boolean,
    puedeEntrar: Boolean,
    onSale: () -> Unit,
    onEntra: () -> Unit,
    onEntraGrupo: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            OutlinedButton(
                onClick = onSale,
                enabled = puedeSalir, // se deshabilita en 0
                modifier = Modifier
                    .weight(1f)
                    .height(64.dp)
            ) {
                Text("−  Sale", style = MaterialTheme.typography.titleMedium)
            }
            Button(
                onClick = onEntra,
                enabled = puedeEntrar, // se deshabilita al llegar a 50
                modifier = Modifier
                    .weight(1f)
                    .height(64.dp)
            ) {
                Text("+  Entra", style = MaterialTheme.typography.titleMedium)
            }
        }

        // Reto extra: grupo de hasta 5 personas
        FilledTonalButton(
            onClick = onEntraGrupo,
            enabled = puedeEntrar,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("+5 (grupo)")
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun BotonesAforoPreview() {
    MvvmTheme {
        BotonesAforo(puedeSalir = true, puedeEntrar = true, onSale = {}, onEntra = {}, onEntraGrupo = {})
    }
}
