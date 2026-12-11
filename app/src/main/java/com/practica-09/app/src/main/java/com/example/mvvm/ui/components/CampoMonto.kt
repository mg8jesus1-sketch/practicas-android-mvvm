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

// Campo para escribir un monto (teclado decimal). STATELESS.
// Se reutiliza para el ingreso mensual y para el monto de cada gasto.
// Se comunica con: PresupuestoContent, FormularioGasto y FormularioGastoHoisted.
@Composable
fun CampoMonto(
    etiqueta: String,
    texto: String,
    onTextoChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    esError: Boolean = false
) {
    OutlinedTextField(
        value = texto,
        onValueChange = onTextoChange,
        label = { Text(etiqueta) },
        prefix = { Text("$") },
        singleLine = true,
        isError = esError,
        supportingText = if (esError) {
            { Text("Monto no válido") }
        } else null,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
        modifier = modifier.fillMaxWidth()
    )
}

@Preview(showBackground = true)
@Composable
private fun CampoMontoPreview() {
    MvvmTheme {
        CampoMonto(etiqueta = "Ingreso mensual", texto = "4500", onTextoChange = {})
    }
}
