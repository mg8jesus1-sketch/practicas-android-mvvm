package com.example.mvvm.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mvvm.ui.theme.AmarilloEstrella
import com.example.mvvm.ui.theme.MvvmTheme

// Barra de 5 estrellas COMPLETAMENTE reutilizable y STATELESS.
// No guarda la calificación: la recibe (rating) y avisa qué estrella tocaron.
// rating 0 = sin calificar. Se usa tres veces en la pantalla (comida, servicio, ambiente).
// Se comunica con: CalificacionFila.
@Composable
fun RatingBar(
    rating: Int,
    onRatingChange: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(modifier = modifier) {
        repeat(5) { indice ->
            val estrella = indice + 1
            Text(
                text = "★",
                fontSize = 36.sp,
                color = if (estrella <= rating) {
                    AmarilloEstrella
                } else {
                    MaterialTheme.colorScheme.outlineVariant
                },
                modifier = Modifier
                    .clickable { onRatingChange(estrella) }
                    .padding(horizontal = 4.dp)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun RatingBarPreview() {
    MvvmTheme {
        RatingBar(rating = 3, onRatingChange = {})
    }
}
