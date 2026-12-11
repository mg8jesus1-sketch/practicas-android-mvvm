package com.example.mvvm.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.mvvm.ui.theme.MvvmTheme

// Pantalla de inicio: pide el nombre y comienza el quiz. 100 % STATELESS.
// Se comunica con: QuizContent.
@Composable
fun InicioScreen(
    nombre: String,
    onNombreChange: (String) -> Unit,
    puedeComenzar: Boolean,
    totalPreguntas: Int,
    onComenzar: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically)
    ) {
        Text("Quiz de programación", style = MaterialTheme.typography.headlineMedium)
        Text(
            "$totalPreguntas preguntas de fundamentos para practicar antes del examen.",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        OutlinedTextField(
            value = nombre,
            onValueChange = onNombreChange,
            label = { Text("Tu nombre") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = onComenzar,
            enabled = puedeComenzar,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
        ) {
            Text("Comenzar", fontWeight = FontWeight.Bold)
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun InicioScreenPreview() {
    MvvmTheme {
        InicioScreen(
            nombre = "Miguel",
            onNombreChange = {},
            puedeComenzar = true,
            totalPreguntas = 5,
            onComenzar = {}
        )
    }
}
