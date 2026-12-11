package com.example.mvvm.ui.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedIconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mvvm.ui.theme.MvvmTheme

// Stepper – / cantidad / + reutilizable y STATELESS.
// No guarda la cantidad: la recibe y avisa el nuevo valor con onCantidadChange.
@Composable
fun CantidadStepper(
    cantidad: Int,
    onCantidadChange: (Int) -> Unit,
    modifier: Modifier = Modifier,
    minimo: Int = 0,
    maximo: Int = 10
) {
    Row(modifier = modifier, verticalAlignment = Alignment.CenterVertically) {
        OutlinedIconButton(
            onClick = { onCantidadChange(cantidad - 1) },
            enabled = cantidad > minimo,
            modifier = Modifier.size(40.dp)
        ) {
            Text("−", fontSize = 20.sp)
        }
        Text(
            text = "$cantidad",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            modifier = Modifier.width(40.dp)
        )
        OutlinedIconButton(
            onClick = { onCantidadChange(cantidad + 1) },
            enabled = cantidad < maximo,
            modifier = Modifier.size(40.dp)
        ) {
            Text("+", fontSize = 20.sp)
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun CantidadStepperPreview() {
    MvvmTheme {
        CantidadStepper(cantidad = 2, onCantidadChange = {})
    }
}
