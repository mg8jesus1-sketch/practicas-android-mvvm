package com.example.mvvm.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.mvvm.model.EstadoOpcion
import com.example.mvvm.ui.theme.AciertoFondo
import com.example.mvvm.ui.theme.AciertoTexto
import com.example.mvvm.ui.theme.FalloFondo
import com.example.mvvm.ui.theme.FalloTexto
import com.example.mvvm.ui.theme.MvvmTheme

// Una opción de respuesta (A, B, C, D). STATELESS: solo se dibuja según su "estado"
// y avisa cuando la tocan. Quien decide si el toque cuenta es el ViewModel.
// Se comunica con: PreguntaScreen (la usa una vez por cada opción).
@Composable
fun OpcionRespuesta(
    letra: Char,
    texto: String,
    estado: EstadoOpcion,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val fondo = when (estado) {
        EstadoOpcion.CORRECTA -> AciertoFondo
        EstadoOpcion.INCORRECTA -> FalloFondo
        EstadoOpcion.SELECCIONADA -> MaterialTheme.colorScheme.secondaryContainer
        EstadoOpcion.NORMAL -> MaterialTheme.colorScheme.surfaceVariant
    }
    val colorTexto = when (estado) {
        EstadoOpcion.CORRECTA -> AciertoTexto
        EstadoOpcion.INCORRECTA -> FalloTexto
        else -> MaterialTheme.colorScheme.onSurface
    }
    val borde = when (estado) {
        EstadoOpcion.CORRECTA -> BorderStroke(2.dp, AciertoTexto)
        EstadoOpcion.INCORRECTA -> BorderStroke(2.dp, FalloTexto)
        EstadoOpcion.SELECCIONADA -> BorderStroke(2.dp, MaterialTheme.colorScheme.primary)
        EstadoOpcion.NORMAL -> null
    }

    Card(
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = fondo),
        border = borde
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                "$letra)",
                fontWeight = FontWeight.Bold,
                color = colorTexto,
                modifier = Modifier.padding(end = 12.dp)
            )
            Text(
                texto,
                style = MaterialTheme.typography.bodyLarge,
                color = colorTexto,
                modifier = Modifier.weight(1f)
            )
            // Marca al final cuando ya se confirmó la respuesta
            if (estado == EstadoOpcion.CORRECTA) Text("✓", fontWeight = FontWeight.Bold, color = AciertoTexto)
            if (estado == EstadoOpcion.INCORRECTA) Text("✗", fontWeight = FontWeight.Bold, color = FalloTexto)
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun OpcionRespuestaPreview() {
    MvvmTheme {
        OpcionRespuesta(letra = 'A', texto = "Un espacio de memoria con nombre", estado = EstadoOpcion.SELECCIONADA, onClick = {})
    }
}

@Preview(showBackground = true)
@Composable
private fun OpcionCorrectaPreview() {
    MvvmTheme {
        OpcionRespuesta(letra = 'B', texto = "while", estado = EstadoOpcion.CORRECTA, onClick = {})
    }
}

@Preview(showBackground = true)
@Composable
private fun OpcionIncorrectaPreview() {
    MvvmTheme {
        OpcionRespuesta(letra = 'C', texto = "return", estado = EstadoOpcion.INCORRECTA, onClick = {})
    }
}
