package com.example.mvvm.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.mvvm.ui.theme.AmarilloBarra
import com.example.mvvm.ui.theme.MvvmTheme
import com.example.mvvm.ui.theme.RojoBarra
import com.example.mvvm.ui.theme.VerdeBarra

// Leyenda fija de colores (no tiene estado).
@Composable
fun LeyendaColores(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // weight(1f) reparte el ancho para que no se salga en pantallas chicas
        ItemLeyenda(color = VerdeBarra, texto = "Verde < 70 %", modifier = Modifier.weight(1f))
        ItemLeyenda(color = AmarilloBarra, texto = "Amarillo 70–99 %", modifier = Modifier.weight(1.3f))
        ItemLeyenda(color = RojoBarra, texto = "Rojo 100 %", modifier = Modifier.weight(1f))
    }
}

@Composable
private fun ItemLeyenda(color: Color, texto: String, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Box(
            modifier = Modifier
                .size(12.dp)
                .background(color, CircleShape)
        )
        Text(text = texto, style = MaterialTheme.typography.bodySmall)
    }
}

@Preview(showBackground = true)
@Composable
private fun LeyendaColoresPreview() {
    MvvmTheme {
        LeyendaColores()
    }
}
