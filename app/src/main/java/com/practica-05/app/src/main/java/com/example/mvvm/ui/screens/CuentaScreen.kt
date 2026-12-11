package com.example.mvvm.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mvvm.ui.components.CampoMonto
import com.example.mvvm.ui.components.ResultadoCuenta
import com.example.mvvm.ui.components.SelectorPropina
import com.example.mvvm.ui.components.StepperPersonas
import com.example.mvvm.ui.theme.MvvmTheme
import com.example.mvvm.uistate.CuentaUiState
import com.example.mvvm.viewmodel.CuentaViewModel

// 1) Composable "con estado": se conecta al ViewModel.
//    Lee el uiState y pasa los eventos hacia abajo como lambdas.
@Composable
fun CuentaScreen(
    modifier: Modifier = Modifier,
    viewModel: CuentaViewModel = viewModel(factory = CuentaViewModel.Factory)
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    CuentaContent(
        uiState = uiState,
        onMontoChange = viewModel::onMontoChange,
        onPropinaChange = viewModel::onPropinaChange,
        onOtroChange = viewModel::onOtroChange,
        onPersonasChange = viewModel::onPersonasChange,
        onRedondearChange = viewModel::onRedondearChange,
        modifier = modifier
    )
}

// 2) Composable STATELESS: solo dibuja lo que recibe (fácil de previsualizar).
//    No tiene lógica de negocio: solo acomoda los componentes.
@Composable
fun CuentaContent(
    uiState: CuentaUiState,
    onMontoChange: (String) -> Unit,
    onPropinaChange: (Int) -> Unit,
    onOtroChange: (Boolean) -> Unit,
    onPersonasChange: (Int) -> Unit,
    onRedondearChange: (Boolean) -> Unit,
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
        Text("Cuenta dividida", style = MaterialTheme.typography.headlineMedium)

        CampoMonto(
            texto = uiState.montoTexto,
            onTextoChange = onMontoChange,
            aviso = uiState.avisoMonto,
            esError = uiState.montoEsError
        )

        SelectorPropina(
            porcentaje = uiState.propinaPct,
            usaOtro = uiState.usaOtro,
            opciones = uiState.config.opcionesPropina,
            propinaMaxima = uiState.config.propinaMaxima,
            onPorcentajeChange = onPropinaChange,
            onOtroChange = onOtroChange
        )

        StepperPersonas(
            personas = uiState.personas,
            onChange = onPersonasChange,
            minimo = uiState.config.personasMinimo,
            maximo = uiState.config.personasMaximo
        )

        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                "Redondear hacia arriba por persona",
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.weight(1f)
            )
            Switch(
                checked = uiState.redondear,
                onCheckedChange = onRedondearChange
            )
        }

        ResultadoCuenta(
            propina = uiState.propina,
            total = uiState.total,
            porPersona = uiState.porPersona,
            sobrante = uiState.sobrante
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun CuentaContentPreview() {
    MvvmTheme {
        CuentaContent(
            uiState = CuentaUiState(
                montoTexto = "850.50",
                propinaPct = 10,
                personas = 3,
                redondear = true
            ),
            onMontoChange = {},
            onPropinaChange = {},
            onOtroChange = {},
            onPersonasChange = {},
            onRedondearChange = {}
        )
    }
}
