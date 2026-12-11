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
import com.example.mvvm.ui.theme.AciertoFondo
import com.example.mvvm.ui.theme.AciertoTexto
import com.example.mvvm.ui.theme.FalloFondo
import com.example.mvvm.ui.theme.FalloTexto
import com.example.mvvm.ui.theme.MvvmTheme

// Mensaje que aparece después de confirmar: verde si acertó, rojo si falló
// (y en ese caso muestra cuál era la correcta). STATELESS.
// Se comunica con: PreguntaScreen.
@Composable
fun RetroalimentacionCard(
    esCorrecta: Boolean,
    respuestaCorrecta: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (esCorrecta) AciertoFondo else FalloFondo
        )
    ) {
        Text(
            text = if (esCorrecta) {
                "¡Correcto!"
            } else {
                "Incorrecto. La respuesta correcta es: $respuestaCorrecta"
            },
            color = if (esCorrecta) AciertoTexto else FalloTexto,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun RetroalimentacionCorrectaPreview() {
    MvvmTheme {
        RetroalimentacionCard(esCorrecta = true, respuestaCorrecta = "while")
    }
}

@Preview(showBackground = true)
@Composable
private fun RetroalimentacionIncorrectaPreview() {
    MvvmTheme {
        RetroalimentacionCard(esCorrecta = false, respuestaCorrecta = "while")
    }
}
