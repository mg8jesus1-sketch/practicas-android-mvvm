package com.example.mvvm.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.mvvm.model.Categoria
import com.example.mvvm.model.aMontoOrNull
import com.example.mvvm.ui.theme.MvvmTheme

// VERSIÓN 1 del formulario (la que usa la app): el estado de EDICIÓN vive AQUÍ.
// concepto, montoTexto, categoria y menuAbierto cambian con cada tecla y al resto
// de la pantalla no le importan. Al padre solo le llega el gasto ya terminado
// con onAgregar(concepto, monto, categoria). Esto es "no hoistear de más".
// Se comunica con: PresupuestoContent.
@Composable
fun FormularioGasto(
    onAgregar: (concepto: String, monto: Double, categoria: Categoria) -> Unit,
    modifier: Modifier = Modifier
) {
    var concepto by rememberSaveable { mutableStateOf("") }
    var montoTexto by rememberSaveable { mutableStateOf("") }
    var categoria by rememberSaveable { mutableStateOf(Categoria.COMIDA) }
    var menuAbierto by remember { mutableStateOf(false) }

    val monto = montoTexto.aMontoOrNull()
    val puedeAgregar = concepto.isNotBlank() && monto != null && monto > 0

    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(8.dp)) {
        OutlinedTextField(
            value = concepto,
            onValueChange = { concepto = it },
            label = { Text("Concepto") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        CampoMonto(
            etiqueta = "Monto",
            texto = montoTexto,
            onTextoChange = { montoTexto = it },
            esError = montoTexto.isNotBlank() && monto == null
        )

        CategoriaDropdown(
            categoria = categoria,
            expandido = menuAbierto,
            onExpandidoChange = { menuAbierto = it },
            onCategoriaChange = { categoria = it }
        )

        Button(
            onClick = {
                if (monto != null) {
                    onAgregar(concepto.trim(), monto, categoria)
                    // Se limpia el formulario después de agregar
                    concepto = ""
                    montoTexto = ""
                }
            },
            enabled = puedeAgregar,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Agregar gasto")
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun FormularioGastoPreview() {
    MvvmTheme {
        FormularioGasto(onAgregar = { _, _, _ -> })
    }
}
