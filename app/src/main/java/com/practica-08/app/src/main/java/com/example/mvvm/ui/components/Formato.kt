package com.example.mvvm.ui.components

import java.util.Locale

// Convierte un Double a texto con un decimal: 4.333 -> "4.3"
fun Double.aUnDecimal(): String = String.format(Locale.US, "%.1f", this)
