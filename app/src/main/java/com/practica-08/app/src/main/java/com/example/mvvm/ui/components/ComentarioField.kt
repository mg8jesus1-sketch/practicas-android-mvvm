package com.example.mvvm.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.mvvm.ui.theme.MvvmTheme

// Comentario multilínea con contador (45/200). STATELESS.
// El contador se pone en rojo desde "avisoDesde" caracteres.
// Se comunica con: ResenaContent.
@Composable
fun ComentarioField(
    texto: String,
    onChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    minimo: Int = 20,
    maximo: Int = 200,
    avisoDesde: Int = 180
) {
    OutlinedTextField(
        value = texto,
        onValueChange = onChange,
        label = { Text("Comentario") },
        minLines = 3,
        maxLines = 6,
        supportingText = {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Mínimo $minimo caracteres")
                Text(
                    "${texto.length}/$maximo",
                    color = if (texto.length >= avisoDesde) {
                        MaterialTheme.colorScheme.error
                    } else {
                        MaterialTheme.colorScheme.onSurfaceVariant
                    }
                )
            }
        },
        modifier = modifier.fillMaxWidth()
    )
}

@Preview(showBackground = true)
@Composable
private fun ComentarioFieldPreview() {
    MvvmTheme {
        ComentarioField(texto = "Muy buena atención y la comida llegó rápido.", onChange = {})
    }
}

@Preview(showBackground = true)
@Composable
private fun ComentarioFieldCasiLlenoPreview() {
    MvvmTheme {
        ComentarioField(texto = "a".repeat(185), onChange = {})
    }
}
