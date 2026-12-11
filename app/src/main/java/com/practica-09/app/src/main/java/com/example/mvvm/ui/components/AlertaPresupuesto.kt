package com.example.mvvm.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.mvvm.model.NivelAlerta
import com.example.mvvm.ui.theme.AlertaAmarillaFondo
import com.example.mvvm.ui.theme.AlertaAmarillaTexto
import com.example.mvvm.ui.theme.AlertaRojaFondo
import com.example.mvvm.ui.theme.AlertaRojaTexto
import com.example.mvvm.ui.theme.MvvmTheme

// Alerta amarilla (80 % o más) o roja (se pasó, con el monto excedido).
// Si el nivel es NINGUNA no dibuja nada. STATELESS.
// Se comunica con: PresupuestoContent.
@Composable
fun AlertaPresupuesto(
    nivel: NivelAlerta,
    excedido: Double,
    modifier: Modifier = Modifier
) {
    if (nivel == NivelAlerta.NINGUNA) return

    val esRoja = nivel == NivelAlerta.ROJA
    val mensaje = if (esRoja) {
        "¡Te pasaste del presupuesto por ${excedido.aPesos()}!"
    } else {
        "Cuidado: ya usaste el 80 % o más de tu presupuesto."
    }

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (esRoja) AlertaRojaFondo else AlertaAmarillaFondo
        )
    ) {
        Text(
            mensaje,
            color = if (esRoja) AlertaRojaTexto else AlertaAmarillaTexto,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun AlertaAmarillaPreview() {
    MvvmTheme {
        AlertaPresupuesto(nivel = NivelAlerta.AMARILLA, excedido = 0.0)
    }
}

@Preview(showBackground = true)
@Composable
private fun AlertaRojaPreview() {
    MvvmTheme {
        AlertaPresupuesto(nivel = NivelAlerta.ROJA, excedido = 320.5)
    }
}
