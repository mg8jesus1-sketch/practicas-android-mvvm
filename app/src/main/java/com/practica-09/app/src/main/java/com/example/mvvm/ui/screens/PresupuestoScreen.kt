package com.example.mvvm.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mvvm.model.Categoria
import com.example.mvvm.model.Gasto
import com.example.mvvm.ui.components.AlertaPresupuesto
import com.example.mvvm.ui.components.CampoMonto
import com.example.mvvm.ui.components.FormularioGasto
import com.example.mvvm.ui.components.ListaGastos
import com.example.mvvm.ui.components.ResumenPresupuesto
import com.example.mvvm.ui.theme.MvvmTheme
import com.example.mvvm.uistate.PresupuestoUiState
import com.example.mvvm.viewmodel.PresupuestoViewModel

// 1) Composable "con estado": se conecta al ViewModel.
//    Lee el uiState y pasa los eventos hacia abajo como lambdas.
@Composable
fun PresupuestoScreen(
    modifier: Modifier = Modifier,
    viewModel: PresupuestoViewModel = viewModel(factory = PresupuestoViewModel.Factory)
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    PresupuestoContent(
        uiState = uiState,
        onIngresoChange = viewModel::onIngresoChange,
        onAgregarGasto = viewModel::onAgregarGasto,
        onEliminarGasto = viewModel::onEliminarGasto,
        modifier = modifier
    )
}

// 2) Composable STATELESS: solo dibuja lo que recibe (fácil de previsualizar).
//    No tiene lógica de negocio: solo acomoda los componentes.
@Composable
fun PresupuestoContent(
    uiState: PresupuestoUiState,
    onIngresoChange: (String) -> Unit,
    onAgregarGasto: (concepto: String, monto: Double, categoria: Categoria) -> Unit,
    onEliminarGasto: (id: Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .imePadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Mi presupuesto", style = MaterialTheme.typography.headlineMedium)

        CampoMonto(
            etiqueta = "Ingreso mensual",
            texto = uiState.ingresoTexto,
            onTextoChange = onIngresoChange,
            esError = uiState.ingresoEsError
        )

        ResumenPresupuesto(
            totalGastado = uiState.totalGastado,
            saldo = uiState.saldo,
            porcentaje = uiState.porcentaje,
            progreso = uiState.progreso,
            nivel = uiState.nivelAlerta,
            categoriaTop = uiState.categoriaTop,
            montoCategoriaTop = uiState.montoCategoriaTop
        )

        AlertaPresupuesto(nivel = uiState.nivelAlerta, excedido = uiState.excedido)

        Text("Agregar gasto", style = MaterialTheme.typography.titleLarge)
        FormularioGasto(onAgregar = onAgregarGasto)

        Text("Gastos", style = MaterialTheme.typography.titleLarge)
        ListaGastos(
            gastos = uiState.gastos,
            onEliminar = { gasto -> onEliminarGasto(gasto.id) }
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun PresupuestoContentPreview() {
    MvvmTheme {
        PresupuestoContent(
            uiState = PresupuestoUiState(
                ingresoTexto = "4500",
                gastos = listOf(
                    Gasto(1, "Renta del cuarto", 1800.0, Categoria.RENTA),
                    Gasto(2, "Despensa", 1500.0, Categoria.COMIDA),
                    Gasto(3, "Camión", 600.0, Categoria.TRANSPORTE)
                )
            ),
            onIngresoChange = {},
            onAgregarGasto = { _, _, _ -> },
            onEliminarGasto = {}
        )
    }
}
