package com.example.mvvm.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mvvm.model.AjustesLectura
import com.example.mvvm.model.Interlineado
import com.example.mvvm.ui.components.ControlesLectura
import com.example.mvvm.ui.components.VistaPrevia
import com.example.mvvm.ui.theme.MvvmTheme
import com.example.mvvm.uistate.LecturaUiState
import com.example.mvvm.viewmodel.LecturaViewModel

// 1) Composable "con estado": se conecta al ViewModel y pasa valores + eventos.
@Composable
fun LecturaScreen(
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: LecturaViewModel = viewModel(factory = LecturaViewModel.Factory)
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LecturaContent(
        uiState = uiState,
        onBack = onBack,
        onTamanoChange = viewModel::onTamanoChange,
        onInterlineadoChange = viewModel::onInterlineadoChange,
        onModoOscuroChange = viewModel::onModoOscuroChange,
        onUsaSerifChange = viewModel::onUsaSerifChange,
        onRestablecer = viewModel::onRestablecer,
        modifier = modifier
    )
}

// 2) Composable STATELESS de la pantalla completa (fácil de previsualizar).
@Composable
fun LecturaContent(
    uiState: LecturaUiState,
    onBack: () -> Unit,
    onTamanoChange: (Float) -> Unit,
    onInterlineadoChange: (Interlineado) -> Unit,
    onModoOscuroChange: (Boolean) -> Unit,
    onUsaSerifChange: (Boolean) -> Unit,
    onRestablecer: () -> Unit,
    modifier: Modifier = Modifier
) {
    val ajustes = uiState.ajustes

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp, vertical = 8.dp)
    ) {
        // Barra superior sencilla con flecha de regreso
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBack) {
                Text("←", fontSize = 26.sp)
            }
            Text(
                "Ajustes de lectura",
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(start = 8.dp)
            )
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(top = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Hermano 1: controles
            ControlesLectura(
                tamano = ajustes.tamano, onTamanoChange = onTamanoChange,
                interlineado = ajustes.interlineado, onInterlineadoChange = onInterlineadoChange,
                modoOscuro = ajustes.modoOscuro, onModoOscuroChange = onModoOscuroChange,
                usaSerif = ajustes.usaSerif, onUsaSerifChange = onUsaSerifChange
            )

            HorizontalDivider()

            Text(
                "VISTA PREVIA",
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            // Hermano 2: vista previa (lee los mismos valores)
            VistaPrevia(
                texto = uiState.textoEjemplo,
                tamano = ajustes.tamano,
                interlineado = ajustes.interlineado,
                modoOscuro = ajustes.modoOscuro,
                usaSerif = ajustes.usaSerif
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedButton(
            onClick = onRestablecer,
            enabled = uiState.hayCambios,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
        ) {
            Text("Restablecer", fontWeight = FontWeight.Bold)
        }
        Spacer(modifier = Modifier.height(8.dp))
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun LecturaContentPreview() {
    MvvmTheme {
        LecturaContent(
            uiState = LecturaUiState(
                ajustes = AjustesLectura(tamano = 22f, modoOscuro = true, usaSerif = true),
                textoEjemplo = "Era una noche tranquila en el pueblo cuando las campanas " +
                    "comenzaron a sonar, y nadie supo por qué."
            ),
            onBack = {},
            onTamanoChange = {},
            onInterlineadoChange = {},
            onModoOscuroChange = {},
            onUsaSerifChange = {},
            onRestablecer = {}
        )
    }
}
