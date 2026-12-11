package com.example.mvvm.model

// Cómo se dibuja cada opción de respuesta.
enum class EstadoOpcion {
    NORMAL,        // sin elegir
    SELECCIONADA,  // elegida, pero todavía sin confirmar
    CORRECTA,      // ya confirmada: es la respuesta correcta (verde)
    INCORRECTA     // ya confirmada: la eligió y estaba mal (rojo)
}
