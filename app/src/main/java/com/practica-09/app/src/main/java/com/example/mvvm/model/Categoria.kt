package com.example.mvvm.model

// Categorías en las que se puede clasificar un gasto.
enum class Categoria(val etiqueta: String) {
    COMIDA("Comida"),
    TRANSPORTE("Transporte"),
    RENTA("Renta"),
    OCIO("Ocio"),
    OTROS("Otros")
}
