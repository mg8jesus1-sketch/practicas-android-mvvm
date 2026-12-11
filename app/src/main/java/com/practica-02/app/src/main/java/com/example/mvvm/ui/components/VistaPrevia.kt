package com.example.mvvm.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mvvm.model.Interlineado
import com.example.mvvm.ui.theme.MvvmTheme
import com.example.mvvm.ui.theme.PreviaBorde
import com.example.mvvm.ui.theme.PreviaFondoClaro
import com.example.mvvm.ui.theme.PreviaFondoOscuro
import com.example.mvvm.ui.theme.PreviaTextoClaro
import com.example.mvvm.ui.theme.PreviaTextoOscuro

// Vista previa del párrafo. STATELESS: solo dibuja con los valores que recibe.
// Es "hermana" de ControlesLectura: ambas leen el mismo estado que vive en el ViewModel.
@Composable
fun VistaPrevia(
    texto: String,
    tamano: Float,
    interlineado: Interlineado,
    modoOscuro: Boolean,
    usaSerif: Boolean,
    modifier: Modifier = Modifier
) {
    val fondo = if (modoOscuro) PreviaFondoOscuro else PreviaFondoClaro
    val colorTexto = if (modoOscuro) PreviaTextoOscuro else PreviaTextoClaro
    val fuente = if (usaSerif) FontFamily.Serif else FontFamily.SansSerif

    Card(
        modifier = modifier
            .fillMaxWidth()
            .defaultMinSize(minHeight = 200.dp),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = fondo),
        border = if (modoOscuro) null else BorderStroke(1.dp, PreviaBorde)
    ) {
        Text(
            text = texto,
            modifier = Modifier.padding(20.dp),
            color = colorTexto,
            fontSize = tamano.sp,
            lineHeight = (tamano * interlineado.factor).sp, // tamaño × factor
            fontFamily = fuente
        )
    }
}

private const val TEXTO_PREVIEW =
    "Era una noche tranquila en el pueblo cuando las campanas comenzaron a sonar, y nadie supo por qué."

@Preview(showBackground = true)
@Composable
private fun VistaPreviaOscuraPreview() {
    MvvmTheme {
        VistaPrevia(TEXTO_PREVIEW, 22f, Interlineado.NORMAL, modoOscuro = true, usaSerif = true)
    }
}

@Preview(showBackground = true)
@Composable
private fun VistaPreviaClaraPreview() {
    MvvmTheme {
        VistaPrevia(TEXTO_PREVIEW, 18f, Interlineado.AMPLIO, modoOscuro = false, usaSerif = false)
    }
}
