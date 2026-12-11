package com.example.mvvm.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.mvvm.model.NivelOcupacion
import com.example.mvvm.ui.theme.AmarilloBarra
import com.example.mvvm.ui.theme.AmarilloFondo
import com.example.mvvm.ui.theme.AmarilloTexto
import com.example.mvvm.ui.theme.MvvmTheme
import com.example.mvvm.ui.theme.RojoBarra
import com.example.mvvm.ui.theme.RojoFondo
import com.example.mvvm.ui.theme.RojoTexto
import com.example.mvvm.ui.theme.VerdeBarra
import com.example.mvvm.ui.theme.VerdeFondo
import com.example.mvvm.ui.theme.VerdeTexto

// Agrupa los 3 colores de cada nivel
private data class ColoresNivel(val fondo: Color, val texto: Color, val barra: Color)

private fun coloresDe(nivel: NivelOcupacion): ColoresNivel = when (nivel) {
    NivelOcupacion.VERDE -> ColoresNivel(VerdeFondo, VerdeTexto, VerdeBarra)
    NivelOcupacion.AMARILLO -> ColoresNivel(AmarilloFondo, AmarilloTexto, AmarilloBarra)
    NivelOcupacion.ROJO -> ColoresNivel(RojoFondo, RojoTexto, RojoBarra)
}

// Composable STATELESS: solo recibe datos y los dibuja.
@Composable
fun AforoIndicator(
    actuales: Int,
    maximo: Int,
    porcentaje: Int,
    progreso: Float,
    nivel: NivelOcupacion,
    modifier: Modifier = Modifier
) {
    val colores = coloresDe(nivel)

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(containerColor = colores.fondo)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = "$actuales / $maximo",
                style = MaterialTheme.typography.displayLarge,
                color = colores.texto
            )
            Text(
                text = "personas en la sala",
                style = MaterialTheme.typography.bodyLarge,
                color = Color.DarkGray
            )

            Spacer(modifier = Modifier.height(16.dp))

            LinearProgressIndicator(
                progress = { progreso },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(12.dp)
                    .clip(RoundedCornerShape(6.dp)),
                color = colores.barra,
                trackColor = Color(0xFFE6E0E9)
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "$porcentaje % de ocupación",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = colores.texto
            )
            Text(
                text = nivel.mensaje,
                style = MaterialTheme.typography.bodyMedium,
                color = Color.DarkGray
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun AforoIndicatorVerdePreview() {
    MvvmTheme {
        AforoIndicator(actuales = 32, maximo = 50, porcentaje = 64, progreso = 0.64f, nivel = NivelOcupacion.VERDE)
    }
}

@Preview(showBackground = true)
@Composable
private fun AforoIndicatorRojoPreview() {
    MvvmTheme {
        AforoIndicator(actuales = 50, maximo = 50, porcentaje = 100, progreso = 1f, nivel = NivelOcupacion.ROJO)
    }
}
