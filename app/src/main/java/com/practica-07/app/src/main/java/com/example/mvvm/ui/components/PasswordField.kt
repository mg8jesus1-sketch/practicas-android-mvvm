package com.example.mvvm.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import com.example.mvvm.ui.theme.MvvmTheme

// Campo de contraseña con botón Mostrar / Ocultar.
// DECISIÓN: "mostrarPassword" NO se hoistea (vive AQUÍ, dentro del campo).
// Solo cambia cómo se dibuja este campo: ni el ViewModel ni otra pantalla
// necesitan saberlo. En cambio "password" sí sube al ViewModel porque la
// validación del login lo necesita.
// Se comunica con: LoginForm.
@Composable
fun PasswordField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var mostrarPassword by rememberSaveable { mutableStateOf(false) }

    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text("Contraseña") },
        singleLine = true,
        visualTransformation = if (mostrarPassword) {
            VisualTransformation.None
        } else {
            PasswordVisualTransformation()
        },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
        trailingIcon = {
            TextButton(onClick = { mostrarPassword = !mostrarPassword }) {
                Text(if (mostrarPassword) "Ocultar" else "Mostrar")
            }
        },
        modifier = modifier.fillMaxWidth()
    )
}

@Preview(showBackground = true)
@Composable
private fun PasswordFieldPreview() {
    MvvmTheme {
        PasswordField(value = "Vida2025", onValueChange = {})
    }
}
