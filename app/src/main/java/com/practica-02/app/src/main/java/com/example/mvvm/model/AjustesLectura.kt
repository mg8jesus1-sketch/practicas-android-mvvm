package com.example.mvvm.model

// Reto extra: los 4 ajustes agrupados en un solo objeto inmutable.
// Para cambiar uno se usa copy(), por ejemplo: ajustes.copy(modoOscuro = true)
data class AjustesLectura(
    val tamano: Float = TAMANO_POR_DEFECTO,
    val interlineado: Interlineado = Interlineado.NORMAL,
    val modoOscuro: Boolean = false,
    val usaSerif: Boolean = false
) {
    companion object {
        const val TAMANO_MIN = 14f
        const val TAMANO_MAX = 32f
        const val TAMANO_POR_DEFECTO = 18f
    }
}
