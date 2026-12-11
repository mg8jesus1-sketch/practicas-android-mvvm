package com.example.mvvm.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mvvm.model.AjustesLectura
import com.example.mvvm.model.Interlineado
import com.example.mvvm.ui.theme.MvvmTheme
import kotlin.math.roundToInt

// Controles de lectura. STATELESS: recibe cada valor y un callback para avisar el cambio.
@Composable
fun ControlesLectura(
    tamano: Float, onTamanoChange: (Float) -> Unit,
    interlineado: Interlineado, onInterlineadoChange: (Interlineado) -> Unit,
    modoOscuro: Boolean, onModoOscuroChange: (Boolean) -> Unit,
    usaSerif: Boolean, onUsaSerifChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // ---- Tamaño de letra (Slider de 14 a 32) ----
        Column {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "Tamaño de letra",
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier.weight(1f)
                )
                Text(
                    "${tamano.roundToInt()} sp",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            Slider(
                value = tamano,
                onValueChange = { onTamanoChange(it.roundToInt().toFloat()) }, // solo valores enteros
                valueRange = AjustesLectura.TAMANO_MIN..AjustesLectura.TAMANO_MAX
            )
            Row(modifier = Modifier.fillMaxWidth()) {
                Text("A", fontSize = 12.sp, modifier = Modifier.weight(1f))
                Text("A", fontSize = 22.sp)
            }
        }

        // ---- Interlineado (3 RadioButton) ----
        Column {
            Text("Interlineado", style = MaterialTheme.typography.bodyLarge)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .selectableGroup()
            ) {
                Interlineado.entries.forEach { opcion ->
                    Row(
                        modifier = Modifier
                            .weight(1f)
                            .selectable(
                                selected = opcion == interlineado,
                                onClick = { onInterlineadoChange(opcion) },
                                role = Role.RadioButton
                            )
                            .padding(vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // onClick = null porque el clic lo maneja la fila completa
                        RadioButton(selected = opcion == interlineado, onClick = null)
                        Text(
                            opcion.etiqueta,
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.padding(start = 6.dp)
                        )
                    }
                }
            }
        }

        // ---- Modo oscuro (Switch) ----
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                "Modo oscuro",
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.weight(1f)
            )
            Switch(checked = modoOscuro, onCheckedChange = onModoOscuroChange)
        }

        // ---- Fuente (FilterChip Serif / Sans) ----
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                "Fuente",
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.weight(1f)
            )
            FilterChip(
                selected = usaSerif,
                onClick = { onUsaSerifChange(true) },
                label = { Text("Serif") },
                leadingIcon = if (usaSerif) {
                    { Text("✓") }
                } else null
            )
            FilterChip(
                selected = !usaSerif,
                onClick = { onUsaSerifChange(false) },
                label = { Text("Sans") },
                leadingIcon = if (!usaSerif) {
                    { Text("✓") }
                } else null
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun ControlesLecturaPreview() {
    MvvmTheme {
        ControlesLectura(
            tamano = 22f, onTamanoChange = {},
            interlineado = Interlineado.NORMAL, onInterlineadoChange = {},
            modoOscuro = true, onModoOscuroChange = {},
            usaSerif = true, onUsaSerifChange = {}
        )
    }
}
