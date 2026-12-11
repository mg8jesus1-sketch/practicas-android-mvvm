package com.example.mvvm.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.mvvm.model.Taller
import com.example.mvvm.ui.components.CampoTexto
import com.example.mvvm.ui.components.CasillaAviso
import com.example.mvvm.ui.components.SelectorTaller
import com.example.mvvm.ui.theme.MvvmTheme
import com.example.mvvm.uistate.InscripcionUiState

// Pantalla del formulario. STATELESS: recibe el uiState y avisa cada evento.
@Composable
fun InscripcionFormScreen(
    uiState: InscripcionUiState,
    onNombreChange: (String) -> Unit,
    onCorreoChange: (String) -> Unit,
    onEdadChange: (String) -> Unit,
    onTallerChange: (Int) -> Unit,
    onAvisoChange: (Boolean) -> Unit,
    onInscribirme: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text("Inscripción a talleres", style = MaterialTheme.typography.headlineMedium)
        Text(
            "Casa del Lago · cupo limitado",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(top = 8.dp, bottom = 8.dp)
        )

        CampoTexto(
            label = "Nombre completo",
            value = uiState.nombre,
            onValueChange = onNombreChange,
            error = uiState.errorNombre
        )
        CampoTexto(
            label = "Correo",
            value = uiState.correo,
            onValueChange = onCorreoChange,
            error = uiState.errorCorreo,
            keyboardType = KeyboardType.Email
        )
        CampoTexto(
            label = "Edad",
            value = uiState.edad,
            onValueChange = onEdadChange,
            error = uiState.errorEdad,
            keyboardType = KeyboardType.Number // teclado solo de números
        )
        SelectorTaller(
            talleres = uiState.talleres,
            seleccionado = uiState.tallerSeleccionado,
            onSeleccionar = onTallerChange,
            error = uiState.errorTaller
        )
        CasillaAviso(
            acepta = uiState.aceptaAviso,
            onAceptaChange = onAvisoChange,
            error = uiState.errorAviso
        )

        Button(
            onClick = onInscribirme,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp)
                .height(56.dp)
        ) {
            Text("Inscribirme", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        }

        uiState.textoCupo?.let { texto ->
            Text(
                text = texto,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
                textAlign = TextAlign.Center
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun InscripcionFormConErroresPreview() {
    MvvmTheme {
        InscripcionFormScreen(
            uiState = InscripcionUiState(
                nombre = "Ana López",
                correo = "ana.lopez@",
                edad = "25",
                tallerId = 2,
                aceptaAviso = true,
                talleres = listOf(Taller(1, "Pintura", 10), Taller(2, "Fotografía", 6)),
                intentoEnviar = true
            ),
            onNombreChange = {}, onCorreoChange = {}, onEdadChange = {},
            onTallerChange = {}, onAvisoChange = {}, onInscribirme = {}
        )
    }
}
