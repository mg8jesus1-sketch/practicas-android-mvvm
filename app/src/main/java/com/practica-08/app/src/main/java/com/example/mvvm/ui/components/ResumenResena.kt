package com.example.mvvm.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.mvvm.ui.theme.AmarilloEstrella
import com.example.mvvm.ui.theme.MvvmTheme

// Tarjeta de resumen que aparece al publicar. STATELESS: solo muestra lo que recibe.
// Se comunica con: ResenaContent.
@Composable
fun ResumenResena(
    general: Double,
    comentario: String,
    etiquetas: Set<String>,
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
            Text("¡Reseña publicada!", style = MaterialTheme.typography.titleLarge)
            Text(
                "★ ${general.aUnDecimal()}",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = AmarilloEstrella
            )
            Text(comentario, style = MaterialTheme.typography.bodyLarge)
            if (etiquetas.isNotEmpty()) {
                Text(
                    etiquetas.joinToString(" · "),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun ResumenResenaPreview() {
    MvvmTheme {
        ResumenResena(
            general = 4.3,
            comentario = "Muy buena atención y la comida llegó rápido.",
            etiquetas = setOf("Familiar", "Rápido")
        )
    }
}
