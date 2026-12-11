package com.example.mvvm.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.foundation.BorderStroke
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mvvm.ui.components.AforoIndicator
import com.example.mvvm.ui.components.BotonesAforo
import com.example.mvvm.ui.components.LeyendaColores
import com.example.mvvm.ui.components.VisitasCard
import com.example.mvvm.ui.theme.MvvmTheme
import com.example.mvvm.ui.theme.RojoBarra
import com.example.mvvm.uistate.AforoUiState
import com.example.mvvm.viewmodel.AforoViewModel

// 1) Composable "con estado": se conecta al ViewModel.
//    Lee el uiState y pasa los eventos hacia abajo como lambdas.
@Composable
fun AforoScreen(
    modifier: Modifier = Modifier,
    viewModel: AforoViewModel = viewModel(factory = AforoViewModel.Factory)
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    AforoContent(
        uiState = uiState,
        onEntra = viewModel::onEntra,
        onSale = viewModel::onSale,
        onEntraGrupo = viewModel::onEntraGrupo,
        onCerrarDia = viewModel::onCerrarDia,
        modifier = modifier
    )
}

// 2) Composable STATELESS: solo dibuja lo que recibe (fácil de previsualizar).
@Composable
fun AforoContent(
    uiState: AforoUiState,
    onEntra: () -> Unit,
    onSale: () -> Unit,
    onEntraGrupo: () -> Unit,
    onCerrarDia: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp, vertical = 16.dp)
    ) {
        // Parte desplazable (por si la pantalla es pequeña o se rota)
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            Text(
                text = "Biblioteca Central",
                style = MaterialTheme.typography.headlineMedium
            )
            Text(
                text = "Sala de estudio · capacidad ${uiState.maximo}",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            AforoIndicator(
                actuales = uiState.actuales,
                maximo = uiState.maximo,
                porcentaje = uiState.porcentaje,
                progreso = uiState.progreso,
                nivel = uiState.nivel
            )

            BotonesAforo(
                puedeSalir = uiState.puedeSalir,
                puedeEntrar = uiState.puedeEntrar,
                onSale = onSale,
                onEntra = onEntra,
                onEntraGrupo = onEntraGrupo
            )

            VisitasCard(
                visitas = uiState.visitasDelDia,
                ultimoCierre = uiState.ultimoCierre
            )

            LeyendaColores()
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Botón Cerrar día (reinicia ambos contadores)
        OutlinedButton(
            onClick = onCerrarDia,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            border = BorderStroke(1.dp, RojoBarra),
            colors = ButtonDefaults.outlinedButtonColors(contentColor = RojoBarra)
        ) {
            Text("Cerrar día", fontWeight = FontWeight.Bold)
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun AforoContentPreview() {
    MvvmTheme {
        AforoContent(
            uiState = AforoUiState(actuales = 32, visitasDelDia = 118),
            onEntra = {},
            onSale = {},
            onEntraGrupo = {},
            onCerrarDia = {}
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun AforoContentLlenaPreview() {
    MvvmTheme {
        AforoContent(
            uiState = AforoUiState(actuales = 50, visitasDelDia = 140, ultimoCierre = 95),
            onEntra = {},
            onSale = {},
            onEntraGrupo = {},
            onCerrarDia = {}
        )
    }
}
