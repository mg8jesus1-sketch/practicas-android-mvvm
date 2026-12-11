package com.example.mvvm.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.mvvm.model.Categoria
import com.example.mvvm.model.NivelAlerta
import com.example.mvvm.ui.theme.AlertaAmarillaBarra
import com.example.mvvm.ui.theme.MvvmTheme

// Resumen del presupuesto. STATELESS: solo recibe números ya calculados.
// Se comunica con: PresupuestoContent.
@Composable
fun ResumenPresupuesto(
    totalGastado: Double,
    saldo: Double,
    porcentaje: Int,
    progreso: Float,
    nivel: NivelAlerta,
    categoriaTop: Categoria?,
    montoCategoriaTop: Double,
    modifier: Modifier = Modifier
) {
    val colorBarra = when (nivel) {
        NivelAlerta.NINGUNA -> MaterialTheme.colorScheme.primary
        NivelAlerta.AMARILLA -> AlertaAmarillaBarra
        NivelAlerta.ROJA -> MaterialTheme.colorScheme.error
    }

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            FilaResumen("Total gastado", totalGastado.aPesos())
            FilaResumen(
                "Saldo disponible",
                saldo.aPesos(),
                if (saldo < 0) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurface
            )

            LinearProgressIndicator(
                progress = { progreso },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(12.dp)
                    .clip(RoundedCornerShape(6.dp)),
                color = colorBarra
            )
            Text(
                "$porcentaje % del presupuesto usado",
                style = MaterialTheme.typography.bodyMedium
            )

            if (categoriaTop != null) {
                FilaResumen("Mayor gasto", "${categoriaTop.etiqueta} (${montoCategoriaTop.aPesos()})")
            }
        }
    }
}

@Composable
private fun FilaResumen(
    etiqueta: String,
    valor: String,
    colorValor: androidx.compose.ui.graphics.Color = MaterialTheme.colorScheme.onSurface
) {
    Row(modifier = Modifier.fillMaxWidth()) {
        Text(
            etiqueta,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.weight(1f)
        )
        Text(
            valor,
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.Bold,
            color = colorValor
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun ResumenPresupuestoPreview() {
    MvvmTheme {
        ResumenPresupuesto(
            totalGastado = 3800.0,
            saldo = 700.0,
            porcentaje = 84,
            progreso = 0.84f,
            nivel = NivelAlerta.AMARILLA,
            categoriaTop = Categoria.RENTA,
            montoCategoriaTop = 1800.0
        )
    }
}
