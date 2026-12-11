package com.example.mvvm.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.mvvm.ui.theme.MvvmTheme
import com.example.mvvm.ui.theme.VerdeAhorro

// Reto extra: campo de cupón.
// DECISIÓN: el texto que se va escribiendo vive AQUÍ (estado local de edición),
// porque al resto de la pantalla no le importa cada tecla. Al padre (ViewModel)
// solo le importa el resultado: si el cupón quedó aplicado o no.
@Composable
fun CuponField(
    cuponAplicado: Boolean,
    error: String?,
    onAplicar: (String) -> Unit,
    onQuitar: () -> Unit,
    modifier: Modifier = Modifier
) {
    var texto by rememberSaveable { mutableStateOf("") }

    if (cuponAplicado) {
        Row(
            modifier = modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                "Cupón DONPEPE aplicado (−$20.00)",
                color = VerdeAhorro,
                fontWeight = FontWeight.SemiBold,
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.weight(1f)
            )
            TextButton(onClick = {
                texto = ""
                onQuitar()
            }) { Text("Quitar") }
        }
    } else {
        Row(
            modifier = modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedTextField(
                value = texto,
                onValueChange = { texto = it },
                label = { Text("Cupón") },
                singleLine = true,
                isError = error != null,
                supportingText = if (error != null) {
                    { Text(error) }
                } else null,
                keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Characters),
                modifier = Modifier.weight(1f)
            )
            FilledTonalButton(
                onClick = { onAplicar(texto) },
                enabled = texto.isNotBlank()
            ) {
                Text("Aplicar")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun CuponFieldPreview() {
    MvvmTheme {
        CuponField(cuponAplicado = false, error = null, onAplicar = {}, onQuitar = {})
    }
}

@Preview(showBackground = true)
@Composable
private fun CuponFieldAplicadoPreview() {
    MvvmTheme {
        CuponField(cuponAplicado = true, error = null, onAplicar = {}, onQuitar = {})
    }
}
