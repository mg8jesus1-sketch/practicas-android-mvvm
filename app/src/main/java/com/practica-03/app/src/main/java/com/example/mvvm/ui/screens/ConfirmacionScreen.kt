package com.example.mvvm.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mvvm.model.Inscripcion
import com.example.mvvm.ui.theme.MvvmTheme
import com.example.mvvm.ui.theme.VerdeExito
import com.example.mvvm.ui.theme.VerdeExitoFondo

// Pantalla de confirmación con el resumen. STATELESS.
@Composable
fun ConfirmacionScreen(
    inscripcion: Inscripcion,
    onNueva: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Spacer(modifier = Modifier.height(24.dp))
        Text("✓", fontSize = 64.sp, color = VerdeExito, fontWeight = FontWeight.Bold)
        Text(
            "¡Inscripción completa!",
            style = MaterialTheme.typography.headlineMedium,
            textAlign = TextAlign.Center
        )
        Text(
            "Te esperamos en la Casa del Lago",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = VerdeExitoFondo)
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                FilaResumen("Folio", "#${inscripcion.folio}")
                HorizontalDivider()
                FilaResumen("Nombre", inscripcion.nombre)
                FilaResumen("Correo", inscripcion.correo)
                FilaResumen("Edad", "${inscripcion.edad} años")
                FilaResumen("Taller", inscripcion.taller)
            }
        }

        Button(
            onClick = onNueva,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
        ) {
            Text("Nueva inscripción", style = MaterialTheme.typography.titleMedium)
        }
    }
}

// Fila "Etiqueta ...... Valor" del resumen
@Composable
private fun FilaResumen(etiqueta: String, valor: String) {
    Row(modifier = Modifier.fillMaxWidth()) {
        Text(
            etiqueta,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.weight(1f)
        )
        Text(
            valor,
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun ConfirmacionScreenPreview() {
    MvvmTheme {
        ConfirmacionScreen(
            inscripcion = Inscripcion(1, "Ana López", "ana.lopez@mail.com", 25, "Fotografía"),
            onNueva = {}
        )
    }
}
