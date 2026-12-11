package com.example.mvvm.data

import com.example.mvvm.model.ConfiguracionCuenta

// Fuente de datos local (en memoria). Aquí podría ir Room o una API más adelante.
class CuentaLocalDataSource {

    val configuracion: ConfiguracionCuenta = ConfiguracionCuenta()
}
