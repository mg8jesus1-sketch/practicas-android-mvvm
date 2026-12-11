package com.example.mvvm.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.mvvm.model.Prioridad
import com.example.mvvm.ui.theme.AltaFondo
import com.example.mvvm.ui.theme.AltaTexto
import com.example.mvvm.ui.theme.BajaFondo
import com.example.mvvm.ui.theme.BajaTexto
import com.example.mvvm.ui.theme.MediaFondo
import com.example.mvvm.ui.theme.MediaTexto
import com.example.mvvm.ui.theme.MvvmTheme

// Etiqueta de color con la prioridad (Alta, Media o Baja). STATELESS.
// Se comunica con: TareaItem.
@Composable
fun PrioridadEtiqueta(
    prioridad: Prioridad,
    modifier: Modifier = Modifier
) {
    val fondo = when (prioridad) {
        Prioridad.ALTA -> AltaFondo
        Prioridad.MEDIA -> MediaFondo
        Prioridad.BAJA -> BajaFondo
    }
    val texto = when (prioridad) {
        Prioridad.ALTA -> AltaTexto
        Prioridad.MEDIA -> MediaTexto
        Prioridad.BAJA -> BajaTexto
    }

    Text(
        text = prioridad.etiqueta,
        color = texto,
        fontWeight = FontWeight.Bold,
        style = MaterialTheme.typography.labelMedium,
        modifier = modifier
            .background(fondo, RoundedCornerShape(50))
            .padding(horizontal = 10.dp, vertical = 4.dp)
    )
}

@Preview(showBackground = true)
@Composable
private fun PrioridadEtiquetaPreview() {
    MvvmTheme {
        PrioridadEtiqueta(prioridad = Prioridad.ALTA)
    }
}
