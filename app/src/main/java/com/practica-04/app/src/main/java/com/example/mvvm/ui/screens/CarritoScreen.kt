package com.example.mvvm.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mvvm.model.Pedido
import com.example.mvvm.model.Producto
import com.example.mvvm.ui.components.CuponField
import com.example.mvvm.ui.components.ProductoItem
import com.example.mvvm.ui.components.ResumenCarrito
import com.example.mvvm.ui.components.aPesos
import com.example.mvvm.ui.theme.MvvmTheme
import com.example.mvvm.uistate.CarritoUiState
import com.example.mvvm.viewmodel.CarritoViewModel

// 1) Composable "con estado": se conecta al ViewModel.
@Composable
fun CarritoScreen(
    modifier: Modifier = Modifier,
    viewModel: CarritoViewModel = viewModel(factory = CarritoViewModel.Factory)
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    CarritoContent(
        uiState = uiState,
        onCantidadChange = viewModel::onCantidadChange,
        onAplicarCupon = viewModel::onAplicarCupon,
        onQuitarCupon = viewModel::onQuitarCupon,
        onVaciar = viewModel::onVaciar,
        onConfirmar = viewModel::onConfirmarPedido,
        onCerrarConfirmacion = viewModel::onCerrarConfirmacion,
        modifier = modifier
    )
}

// 2) Composable STATELESS de la pantalla completa.
@Composable
fun CarritoContent(
    uiState: CarritoUiState,
    onCantidadChange: (indice: Int, cantidad: Int) -> Unit,
    onAplicarCupon: (String) -> Unit,
    onQuitarCupon: () -> Unit,
    onVaciar: () -> Unit,
    onConfirmar: () -> Unit,
    onCerrarConfirmacion: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp, vertical = 16.dp)
    ) {
        // Encabezado con el número de artículos
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                "Tienda Don Pepe",
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.weight(1f)
            )
            InsigniaArticulos(articulos = uiState.articulos)
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(top = 8.dp),
            verticalArrangement = Arrangement.spacedBy(0.dp)
        ) {
            // Un ProductoItem por producto: mismo composable, distinto estado
            uiState.catalogo.forEachIndexed { indice, producto ->
                ProductoItem(
                    producto = producto,
                    cantidad = uiState.cantidades.getOrElse(indice) { 0 },
                    onCantidadChange = { nueva -> onCantidadChange(indice, nueva) }
                )
                HorizontalDivider()
            }

            Spacer(modifier = Modifier.height(16.dp))

            CuponField(
                cuponAplicado = uiState.cuponAplicado,
                error = uiState.errorCupon,
                onAplicar = onAplicarCupon,
                onQuitar = onQuitarCupon
            )

            Spacer(modifier = Modifier.height(12.dp))

            ResumenCarrito(
                articulos = uiState.articulos,
                subtotal = uiState.subtotal,
                descuento = uiState.descuento,
                descuentoCupon = uiState.descuentoCupon,
                envio = uiState.envio,
                envioGratis = uiState.envioGratis,
                total = uiState.total
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            OutlinedButton(
                onClick = onVaciar,
                enabled = !uiState.carritoVacio,
                modifier = Modifier
                    .weight(0.8f)
                    .height(56.dp)
            ) {
                Text("Vaciar", fontWeight = FontWeight.Bold)
            }
            Button(
                onClick = onConfirmar,
                enabled = !uiState.carritoVacio, // deshabilitado si el carrito está vacío
                modifier = Modifier
                    .weight(1.4f)
                    .height(56.dp)
            ) {
                Text("Confirmar pedido", fontWeight = FontWeight.Bold)
            }
        }
    }

    // El diálogo también es estado: aparece si hay un pedido confirmado
    uiState.pedidoConfirmado?.let { pedido ->
        PedidoConfirmadoDialog(pedido = pedido, onCerrar = onCerrarConfirmacion)
    }
}

// Círculo morado con el número de artículos
@Composable
private fun InsigniaArticulos(articulos: Int) {
    Box(
        modifier = Modifier
            .size(36.dp)
            .background(MaterialTheme.colorScheme.primary, CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Text(
            "$articulos",
            color = MaterialTheme.colorScheme.onPrimary,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
private fun PedidoConfirmadoDialog(pedido: Pedido, onCerrar: () -> Unit) {
    AlertDialog(
        onDismissRequest = onCerrar,
        confirmButton = { TextButton(onClick = onCerrar) { Text("Aceptar") } },
        title = { Text("¡Pedido confirmado!") },
        text = {
            Text(
                "Folio #${pedido.folio}\n" +
                    "${pedido.articulos} artículos · Total ${pedido.total.aPesos()}\n\n" +
                    "Don Pepe ya está preparando tu pedido."
            )
        }
    )
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun CarritoContentPreview() {
    MvvmTheme {
        CarritoContent(
            uiState = CarritoUiState(
                catalogo = listOf(
                    Producto(1, "Tortillas 1 kg", 24.00),
                    Producto(2, "Leche 1 L", 27.50),
                    Producto(3, "Huevo 12 pz", 52.00),
                    Producto(4, "Frijol 1 kg", 38.00)
                ),
                cantidades = listOf(2, 1, 3, 0)
            ),
            onCantidadChange = { _, _ -> },
            onAplicarCupon = {},
            onQuitarCupon = {},
            onVaciar = {},
            onConfirmar = {},
            onCerrarConfirmacion = {}
        )
    }
}
