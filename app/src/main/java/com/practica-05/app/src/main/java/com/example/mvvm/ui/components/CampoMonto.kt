package com.example.mvvm.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import com.example.mvvm.ui.theme.MvvmTheme

// Campo para escribir el monto. STATELESS: recibe el texto y avisa cada cambio.
// Se comunica con: CuentaContent (que le pasa los datos del UiState).
@Composable
fun CampoMonto(
    texto: String,
    onTextoChange: (String) -> Unit,
    aviso: String?,
    esError: Boolean,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = texto,
        onValueChange = onTextoChange,
        label = { Text("Monto de la cuenta") },
        prefix = { Text("$") },
        singleLine = true,
        isError = esError,
        supportingText = if (aviso != null) {
            { Text(aviso) }
        } else null,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
        modifier = modifier.fillMaxWidth()
    )
}

@Preview(showBackground = true)
@Composable
private fun CampoMontoPreview() {
    MvvmTheme {
        CampoMonto(texto = "850.50", onTextoChange = {}, aviso = null, esError = false)
    }
}

@Preview(showBackground = true)
@Composable
private fun CampoMontoErrorPreview() {
    MvvmTheme {
        CampoMonto(
            texto = "12.3.4",
            onTextoChange = {},
            aviso = "Monto no válido (se toma como \$0.00)",
            esError = true
        )
    }
}
