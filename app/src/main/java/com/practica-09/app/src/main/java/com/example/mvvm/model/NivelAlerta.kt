package com.example.mvvm.model

// Nivel de alerta según cuánto se ha gastado del presupuesto.
enum class NivelAlerta {
    NINGUNA,   // menos del 80 %
    AMARILLA,  // 80 % o más
    ROJA       // se pasó del presupuesto
}
