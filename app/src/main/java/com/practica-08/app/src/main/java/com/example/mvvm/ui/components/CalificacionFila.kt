package com.example.mvvm.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.mvvm.ui.theme.MvvmTheme

// Texto que se muestra debajo de las estrellas
private fun descripcionDe(estrellas: Int): String = when (estrellas) {
    1 -> "Malo"
    2 -> "Regular"
    3 -> "Bueno"
    4 -> "Muy bueno"
    5 -> "Excelente"
    else -> "Sin calificar"
}

// Una fila de calificación: etiqueta + RatingBar + texto descriptivo. STATELESS.
// Se comunica con: ResenaContent (que la usa tres veces).
@Composable
fun CalificacionFila(
    etiqueta: String,
    rating: Int,
    onRatingChange: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Text(etiqueta, style = MaterialTheme.typography.titleMedium)
        RatingBar(rating = rating, onRatingChange = onRatingChange)
        Text(
            descripcionDe(rating),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun CalificacionFilaPreview() {
    MvvmTheme {
        CalificacionFila(etiqueta = "Comida", rating = 4, onRatingChange = {})
    }
}
