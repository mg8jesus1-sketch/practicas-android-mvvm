package com.example.mvvm.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.mvvm.model.Categoria
import com.example.mvvm.ui.theme.MvvmTheme

// VERSIÓN 2 (reto extra): concepto, monto y categoría están HOISTEADOS al padre.
// Este composable es 100 % stateless: recibe los valores y avisa cada cambio.
// NO se usa en la app (solo en su @Preview) para poder comparar con FormularioGasto.
//
// Comparación (2 líneas): prefiero la VERSIÓN 1, porque el padre solo recibe el gasto
// terminado y no tiene que guardar ni actualizar cada tecla del borrador.
// La versión 2 solo conviene si otra parte de la app necesita leer lo que se está escribiendo.
@Composable
fun FormularioGastoHoisted(
    concepto: String,
    onConceptoChange: (String) -> Unit,
    montoTexto: String,
    onMontoChange: (String) -> Unit,
    categoria: Categoria,
    onCategoriaChange: (Categoria) -> Unit,
    menuAbierto: Boolean,
    onMenuAbiertoChange: (Boolean) -> Unit,
    puedeAgregar: Boolean,
    onAgregar: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(8.dp)) {
        OutlinedTextField(
            value = concepto,
            onValueChange = onConceptoChange,
            label = { Text("Concepto") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        CampoMonto(etiqueta = "Monto", texto = montoTexto, onTextoChange = onMontoChange)

        CategoriaDropdown(
            categoria = categoria,
            expandido = menuAbierto,
            onExpandidoChange = onMenuAbiertoChange,
            onCategoriaChange = onCategoriaChange
        )

        Button(
            onClick = onAgregar,
            enabled = puedeAgregar,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Agregar gasto")
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun FormularioGastoHoistedPreview() {
    MvvmTheme {
        FormularioGastoHoisted(
            concepto = "Tacos",
            onConceptoChange = {},
            montoTexto = "85",
            onMontoChange = {},
            categoria = Categoria.COMIDA,
            onCategoriaChange = {},
            menuAbierto = false,
            onMenuAbiertoChange = {},
            puedeAgregar = true,
            onAgregar = {}
        )
    }
}
