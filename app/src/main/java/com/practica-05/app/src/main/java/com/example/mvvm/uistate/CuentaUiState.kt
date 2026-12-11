package com.example.mvvm.uistate

import com.example.mvvm.model.ConfiguracionCuenta
import kotlin.math.ceil

// Todo lo que la pantalla necesita para dibujarse.
// ESTADO: lo que escribe o elige la persona (montoTexto, propinaPct, usaOtro, personas, redondear).
// DERIVADOS: propina, total, porPersona, sobrante (se calculan, no se guardan).
// Lo crea y modifica: CuentaViewModel. Lo lee: CuentaScreen y sus componentes.
data class CuentaUiState(
    val config: ConfiguracionCuenta = ConfiguracionCuenta(),
    val montoTexto: String = "",
    val propinaPct: Int = 10,
    val usaOtro: Boolean = false,
    val personas: Int = 2,
    val redondear: Boolean = false
) {
    // Convierte el texto a número. Si está vacío, tiene letras o varios puntos, da null.
    private val montoLeido: Double?
        get() = montoTexto.trim().toDoubleOrNull()
            ?.takeIf { it.isFinite() && it in 0.0..config.montoMaximo }

    // Si no es válido se trata como 0
    val monto: Double
        get() = montoLeido ?: 0.0

    // Aviso discreto debajo del campo
    val avisoMonto: String?
        get() = when {
            montoTexto.isBlank() -> "Escribe el monto de la cuenta (se toma como \$0.00)"
            montoLeido == null -> "Monto no válido (se toma como \$0.00)"
            else -> null
        }

    val montoEsError: Boolean
        get() = montoTexto.isNotBlank() && montoLeido == null

    // ---------- Derivados ----------

    val propina: Double
        get() = monto * propinaPct / 100

    val total: Double
        get() = monto + propina

    // Si redondea, cada quien paga el siguiente peso entero
    // (el 0.000001 evita errores de decimales de Double)
    val porPersona: Double
        get() = if (redondear) ceil(total / personas - 0.000001) else total / personas

    // Lo que sobra por el redondeo (solo existe si redondea)
    val sobrante: Double?
        get() = if (redondear) (porPersona * personas - total).coerceAtLeast(0.0) else null
}
