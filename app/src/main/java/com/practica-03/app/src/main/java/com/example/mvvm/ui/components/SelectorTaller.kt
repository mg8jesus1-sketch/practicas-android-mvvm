package com.example.mvvm.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.mvvm.model.Taller
import com.example.mvvm.ui.theme.MvvmTheme

// Menú desplegable para elegir el taller.
// El taller elegido viene de afuera (hoisteado), pero "menuAbierto" se queda aquí:
// solo afecta cómo se dibuja este componente y a nadie más le interesa.
@Composable
fun SelectorTaller(
    talleres: List<Taller>,
    seleccionado: Taller?,
    onSeleccionar: (Int) -> Unit,
    error: String?,
    modifier: Modifier = Modifier
) {
    var menuAbierto by remember { mutableStateOf(false) }

    Box(modifier = modifier.fillMaxWidth()) {
        OutlinedTextField(
            value = seleccionado?.nombre ?: "",
            onValueChange = {},
            readOnly = true,
            label = { Text("Taller") },
            trailingIcon = { Text(if (menuAbierto) "▲" else "▼") },
            isError = error != null,
            supportingText = if (error != null) {
                { Text(error) }
            } else null,
            modifier = Modifier.fillMaxWidth()
        )
        // Capa transparente encima del campo para abrir el menú al tocarlo
        Box(
            modifier = Modifier
                .matchParentSize()
                .clickable { menuAbierto = true }
        )
        DropdownMenu(
            expanded = menuAbierto,
            onDismissRequest = { menuAbierto = false }
        ) {
            talleres.forEach { taller ->
                DropdownMenuItem(
                    text = { Text("${taller.nombre}  (${taller.lugaresDisponibles} lugares)") },
                    onClick = {
                        onSeleccionar(taller.id)
                        menuAbierto = false
                    }
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun SelectorTallerPreview() {
    val talleres = listOf(Taller(1, "Pintura", 10), Taller(2, "Fotografía", 6))
    MvvmTheme {
        SelectorTaller(talleres, talleres[1], {}, error = null)
    }
}
