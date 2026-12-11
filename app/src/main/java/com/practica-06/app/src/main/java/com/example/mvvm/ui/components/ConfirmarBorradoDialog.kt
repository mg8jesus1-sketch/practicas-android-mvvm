package com.example.mvvm.ui.components

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.mvvm.ui.theme.MvvmTheme

// Cuadro de diálogo para confirmar el borrado. STATELESS:
// solo avisa si la persona confirma o cancela.
// Se comunica con: TareasContent.
@Composable
fun ConfirmarBorradoDialog(
    cantidad: Int,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Borrar completadas") },
        text = {
            Text(
                if (cantidad == 1) "Se va a borrar 1 tarea hecha. ¿Continuar?"
                else "Se van a borrar $cantidad tareas hechas. ¿Continuar?"
            )
        },
        confirmButton = { TextButton(onClick = onConfirm) { Text("Borrar") } },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancelar") } }
    )
}

@Preview(showBackground = true)
@Composable
private fun ConfirmarBorradoDialogPreview() {
    MvvmTheme {
        ConfirmarBorradoDialog(cantidad = 3, onConfirm = {}, onDismiss = {})
    }
}
