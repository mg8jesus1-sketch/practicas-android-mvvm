package com.example.mvvm.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.mvvm.ui.theme.MvvmTheme
import kotlin.math.roundToInt

// Chips de propina (10, 15, 20 y Otro). Si elige "Otro" aparece un Slider de 0 a 30 %.
// STATELESS: no guarda nada, solo avisa qué eligió la persona.
// Se comunica con: CuentaContent.
@Composable
fun SelectorPropina(
    porcentaje: Int,
    usaOtro: Boolean,
    opciones: List<Int>,
    propinaMaxima: Int,
    onPorcentajeChange: (Int) -> Unit,
    onOtroChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Propina", style = MaterialTheme.typography.titleMedium)

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            opciones.forEach { opcion ->
                FilterChip(
                    selected = !usaOtro && porcentaje == opcion,
                    onClick = {
                        onOtroChange(false)
                        onPorcentajeChange(opcion)
                    },
                    label = { Text("$opcion %") }
                )
            }
            FilterChip(
                selected = usaOtro,
                onClick = { onOtroChange(true) },
                label = { Text("Otro") }
            )
        }

        if (usaOtro) {
            Text("$porcentaje %", style = MaterialTheme.typography.bodyLarge)
            Slider(
                value = porcentaje.toFloat(),
                onValueChange = { onPorcentajeChange(it.roundToInt()) },
                valueRange = 0f..propinaMaxima.toFloat(),
                steps = propinaMaxima - 1
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun SelectorPropinaPreview() {
    MvvmTheme {
        SelectorPropina(
            porcentaje = 15,
            usaOtro = false,
            opciones = listOf(10, 15, 20),
            propinaMaxima = 30,
            onPorcentajeChange = {},
            onOtroChange = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun SelectorPropinaOtroPreview() {
    MvvmTheme {
        SelectorPropina(
            porcentaje = 12,
            usaOtro = true,
            opciones = listOf(10, 15, 20),
            propinaMaxima = 30,
            onPorcentajeChange = {},
            onOtroChange = {}
        )
    }
}
