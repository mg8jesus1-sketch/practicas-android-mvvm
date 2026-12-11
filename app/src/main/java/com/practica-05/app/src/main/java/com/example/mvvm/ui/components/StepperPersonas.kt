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

// Stepper de personas. STATELESS: recibe el valor y avisa el nuevo.
// Se comunica con: CuentaContent.
@Composable
fun StepperPersonas(
    personas: Int,
    onChange: (Int) -> Unit,
    modifier: Modifier = Modifier,
    minimo: Int = 1,
    maximo: Int = 20
) {
    Row(modifier = modifier, verticalAlignment = Alignment.CenterVertically) {
        Text(
            "Personas",
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.weight(1f)
        )
        OutlinedIconButton(
            onClick = { onChange(personas - 1) },
            enabled = personas > minimo,
            modifier = Modifier.size(40.dp)
        ) {
            Text("−", fontSize = 20.sp)
        }
        Text(
            "$personas",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            modifier = Modifier.width(48.dp)
        )
        OutlinedIconButton(
            onClick = { onChange(personas + 1) },
            enabled = personas < maximo,
            modifier = Modifier.size(40.dp)
        ) {
            Text("+", fontSize = 20.sp)
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun StepperPersonasPreview() {
    MvvmTheme {
        StepperPersonas(personas = 4, onChange = {})
    }
}
