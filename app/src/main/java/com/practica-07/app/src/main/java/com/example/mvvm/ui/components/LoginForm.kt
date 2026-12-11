package com.example.mvvm.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.mvvm.ui.theme.MvvmTheme

// Formulario de inicio de sesión. STATELESS: recibe los valores y avisa los cambios.
// Se comunica con: LoginContent (que le pasa los datos del UiState).
@Composable
fun LoginForm(
    email: String,
    onEmailChange: (String) -> Unit,
    password: String,
    onPasswordChange: (String) -> Unit,
    recordarme: Boolean,
    onRecordarmeChange: (Boolean) -> Unit,
    mensajeError: String?,
    bloqueado: Boolean,
    onLogin: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Clínica Vida", style = MaterialTheme.typography.headlineMedium)
        Text(
            "Inicia sesión para consultar tus citas",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        OutlinedTextField(
            value = email,
            onValueChange = onEmailChange,
            label = { Text("Correo") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            modifier = Modifier.fillMaxWidth()
        )

        PasswordField(value = password, onValueChange = onPasswordChange)

        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = recordarme, onCheckedChange = onRecordarmeChange)
            Text("Recordarme", style = MaterialTheme.typography.bodyLarge)
        }

        // Mensaje de error o de bloqueo (solo aparece si hay)
        if (mensajeError != null) {
            Text(
                mensajeError,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodyMedium
            )
        }

        Button(
            onClick = onLogin,
            enabled = !bloqueado, // se deshabilita al tercer intento fallido
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
        ) {
            Text("Entrar", fontWeight = FontWeight.Bold)
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun LoginFormPreview() {
    MvvmTheme {
        LoginForm(
            email = "paciente@vida.mx",
            onEmailChange = {},
            password = "",
            onPasswordChange = {},
            recordarme = true,
            onRecordarmeChange = {},
            mensajeError = "Correo o contraseña incorrectos (intento 2 de 3)",
            bloqueado = false,
            onLogin = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun LoginFormBloqueadoPreview() {
    MvvmTheme {
        LoginForm(
            email = "paciente@vida.mx",
            onEmailChange = {},
            password = "",
            onPasswordChange = {},
            recordarme = false,
            onRecordarmeChange = {},
            mensajeError = "Demasiados intentos fallidos. Intenta de nuevo más tarde.",
            bloqueado = true,
            onLogin = {}
        )
    }
}
