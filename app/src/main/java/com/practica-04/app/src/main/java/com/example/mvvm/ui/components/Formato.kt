package com.example.mvvm.ui.components

import java.util.Locale

// Convierte un Double a texto de pesos: 231.5 -> "$231.50"
fun Double.aPesos(): String = String.format(Locale.US, "$%,.2f", this)
