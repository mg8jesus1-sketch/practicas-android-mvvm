package com.example.mvvm.data

import com.example.mvvm.model.Pregunta

// Fuente de datos local (en memoria). Aquí podría ir Room o una API más adelante.
class QuizLocalDataSource {

    val preguntas: List<Pregunta> = listOf(
        Pregunta(
            texto = "¿Qué es una variable?",
            opciones = listOf(
                "Un espacio de memoria con nombre que guarda un valor",
                "Un tipo de error del programa",
                "Un programa ya terminado",
                "Un dispositivo de entrada"
            ),
            correcta = 0
        ),
        Pregunta(
            texto = "¿Qué estructura repite un bloque de código mientras se cumple una condición?",
            opciones = listOf("if", "while", "return", "import"),
            correcta = 1
        ),
        Pregunta(
            texto = "¿Cuál es el resultado de 7 % 3 (módulo)?",
            opciones = listOf("2", "3", "1", "0"),
            correcta = 2
        ),
        Pregunta(
            texto = "¿Qué tipo de dato es el más adecuado para guardar verdadero o falso?",
            opciones = listOf("Int", "String", "Double", "Boolean"),
            correcta = 3
        ),
        Pregunta(
            texto = "¿Para qué sirve una función?",
            opciones = listOf(
                "Para guardar un valor para siempre",
                "Para agrupar instrucciones y reutilizarlas llamándola por su nombre",
                "Para cambiar el color de la pantalla",
                "Para compilar el programa"
            ),
            correcta = 1
        )
    )
}
