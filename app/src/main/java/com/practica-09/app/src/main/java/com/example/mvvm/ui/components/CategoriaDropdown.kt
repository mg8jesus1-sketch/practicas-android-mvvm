package com.example.mvvm.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.mvvm.model.Categoria
import com.example.mvvm.ui.theme.MvvmTheme

// Menú desplegable de categorías. STATELESS: ni siquiera guarda si está abierto;
// quien lo usa decide dónde vive "expandido".
// Se comunica con: FormularioGasto y FormularioGastoHoisted.
@Composable
fun CategoriaDropdown(
    categoria: Categoria,
    expandido: Boolean,
    onExpandidoChange: (Boolean) -> Unit,
    onCategoriaChange: (Categoria) -> Unit,
    modifier: Modifier = Modifier
) {
    Box(modifier = modifier.fillMaxWidth()) {
        OutlinedButton(
            onClick = { onExpandidoChange(true) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Categoría: ${categoria.etiqueta}")
        }

        DropdownMenu(
            expanded = expandido,
            onDismissRequest = { onExpandidoChange(false) }
        ) {
            Categoria.entries.forEach { opcion ->
                DropdownMenuItem(
                    text = { Text(opcion.etiqueta) },
                    onClick = {
                        onCategoriaChange(opcion)
                        onExpandidoChange(false)
                    }
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun CategoriaDropdownPreview() {
    MvvmTheme {
        CategoriaDropdown(
            categoria = Categoria.COMIDA,
            expandido = false,
            onExpandidoChange = {},
            onCategoriaChange = {}
        )
    }
}
