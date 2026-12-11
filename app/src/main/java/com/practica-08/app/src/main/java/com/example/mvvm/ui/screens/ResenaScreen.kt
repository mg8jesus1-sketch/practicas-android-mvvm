package com.example.mvvm.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mvvm.model.Aspecto
import com.example.mvvm.model.Resena
import com.example.mvvm.ui.components.CalificacionFila
import com.example.mvvm.ui.components.ComentarioField
import com.example.mvvm.ui.components.EtiquetasSelector
import com.example.mvvm.ui.components.ResumenResena
import com.example.mvvm.ui.components.aUnDecimal
import com.example.mvvm.ui.theme.MvvmTheme
import com.example.mvvm.uistate.COMENTARIO_AVISO
import com.example.mvvm.uistate.COMENTARIO_MAX
import com.example.mvvm.uistate.COMENTARIO_MIN
import com.example.mvvm.uistate.ResenaUiState
import com.example.mvvm.viewmodel.ResenaViewModel

// 1) Composable "con estado": se conecta al ViewModel.
//    Lee el uiState y pasa los eventos hacia abajo como lambdas.
@Composable
fun ResenaScreen(
    modifier: Modifier = Modifier,
    viewModel: ResenaViewModel = viewModel(factory = ResenaViewModel.Factory)
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    ResenaContent(
        uiState = uiState,
        onCalificacionChange = viewModel::onCalificacionChange,
        onComentarioChange = viewModel::onComentarioChange,
        onEtiquetaToggle = viewModel::onEtiquetaToggle,
        onPublicar = viewModel::onPublicar,
        onNuevaResena = viewModel::onNuevaResena,
        modifier = modifier
    )
}

// 2) Composable STATELESS: solo dibuja lo que recibe (fácil de previsualizar).
//    No tiene lógica de negocio: solo acomoda los componentes.
@Composable
fun ResenaContent(
    uiState: ResenaUiState,
    onCalificacionChange: (Aspecto, Int) -> Unit,
    onComentarioChange: (String) -> Unit,
    onEtiquetaToggle: (String) -> Unit,
    onPublicar: () -> Unit,
    onNuevaResena: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .imePadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        Text("Escribe tu reseña", style = MaterialTheme.typography.headlineMedium)

        val resena = uiState.resenaPublicada
        if (resena != null) {
            // Ya se publicó: tarjeta de resumen + botón para escribir otra
            ResumenResena(
                general = resena.general,
                comentario = resena.comentario,
                etiquetas = resena.etiquetas
            )
            OutlinedButton(
                onClick = onNuevaResena,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
            ) {
                Text("Escribir otra reseña", fontWeight = FontWeight.Bold)
            }
        } else {
            // El mismo composable RatingBar (dentro de CalificacionFila) se usa 3 veces
            Aspecto.entries.forEach { aspecto ->
                CalificacionFila(
                    etiqueta = aspecto.etiqueta,
                    rating = uiState.calificacionDe(aspecto),
                    onRatingChange = { estrellas -> onCalificacionChange(aspecto, estrellas) }
                )
            }

            // La calificación general solo se muestra si las tres tienen valor
            uiState.general?.let { general ->
                Text(
                    "Calificación general: ${general.aUnDecimal()}",
                    style = MaterialTheme.typography.titleMedium
                )
            }

            ComentarioField(
                texto = uiState.comentario,
                onChange = onComentarioChange,
                minimo = COMENTARIO_MIN,
                maximo = COMENTARIO_MAX,
                avisoDesde = COMENTARIO_AVISO
            )

            EtiquetasSelector(
                opciones = uiState.etiquetasDisponibles,
                seleccionadas = uiState.etiquetas,
                onToggle = onEtiquetaToggle
            )

            Button(
                onClick = onPublicar,
                enabled = uiState.puedePublicar,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
            ) {
                Text("Publicar", fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun ResenaContentPreview() {
    MvvmTheme {
        ResenaContent(
            uiState = ResenaUiState(
                etiquetasDisponibles = listOf("Familiar", "Romántico", "Económico", "Vegetariano", "Rápido"),
                comida = 5,
                servicio = 4,
                ambiente = 4,
                comentario = "Muy buena atención y la comida llegó rápido.",
                etiquetas = setOf("Familiar")
            ),
            onCalificacionChange = { _, _ -> },
            onComentarioChange = {},
            onEtiquetaToggle = {},
            onPublicar = {},
            onNuevaResena = {}
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun ResenaContentPublicadaPreview() {
    MvvmTheme {
        ResenaContent(
            uiState = ResenaUiState(
                resenaPublicada = Resena(
                    numero = 1,
                    general = 4.3,
                    comentario = "Muy buena atención y la comida llegó rápido.",
                    etiquetas = setOf("Familiar", "Rápido")
                )
            ),
            onCalificacionChange = { _, _ -> },
            onComentarioChange = {},
            onEtiquetaToggle = {},
            onPublicar = {},
            onNuevaResena = {}
        )
    }
}
