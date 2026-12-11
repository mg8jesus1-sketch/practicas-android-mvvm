package com.example.mvvm.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mvvm.ui.theme.MvvmTheme
import com.example.mvvm.ui.theme.VerdeAhorro

// Resumen del pedido. STATELESS: solo recibe números ya calculados.
@Composable
fun ResumenCarrito(
    articulos: Int,
    subtotal: Double,
    descuento: Double,
    descuentoCupon: Double,
    envio: Double,
    envioGratis: Boolean,
    total: Double,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            FilaResumen("Artículos", "$articulos")
            FilaResumen("Subtotal", subtotal.aPesos())
            FilaResumen(
                "Descuento 10 %",
                if (descuento > 0) "−${descuento.aPesos()}" else "—",
                if (descuento > 0) VerdeAhorro else null
            )
            if (descuentoCupon > 0) {
                FilaResumen("Cupón DONPEPE", "−${descuentoCupon.aPesos()}", VerdeAhorro)
            }
            FilaResumen(
                "Envío",
                when {
                    envioGratis -> "GRATIS"
                    articulos == 0 -> "—"
                    else -> envio.aPesos()
                },
                if (envioGratis) VerdeAhorro else null
            )

            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "TOTAL",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f)
                )
                Text(
                    total.aPesos(),
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}

@Composable
private fun FilaResumen(etiqueta: String, valor: String, colorValor: Color? = null) {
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
            color = colorValor ?: MaterialTheme.colorScheme.onSurface
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun ResumenCarritoPreview() {
    MvvmTheme {
        ResumenCarrito(
            articulos = 6, subtotal = 231.5, descuento = 23.15, descuentoCupon = 0.0,
            envio = 0.0, envioGratis = true, total = 208.35
        )
    }
}
