package com.example.mvvm.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mvvm.ui.screens.ConfirmacionScreen
import com.example.mvvm.ui.screens.InscripcionFormScreen
import com.example.mvvm.viewmodel.InscripcionViewModel

// "Navegación" por estado: según uiState.inscrito se muestra una pantalla u otra.
// Las dos pantallas son stateless; aquí se conectan con el ViewModel.
@Composable
fun InscripcionNavigation(
    modifier: Modifier = Modifier,
    viewModel: InscripcionViewModel = viewModel(factory = InscripcionViewModel.Factory)
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val inscripcion = uiState.inscripcion

    if (inscripcion != null) {
        ConfirmacionScreen(
            inscripcion = inscripcion,
            onNueva = viewModel::onNuevaInscripcion,
            modifier = modifier
        )
    } else {
        InscripcionFormScreen(
            uiState = uiState,
            onNombreChange = viewModel::onNombreChange,
            onCorreoChange = viewModel::onCorreoChange,
            onEdadChange = viewModel::onEdadChange,
            onTallerChange = viewModel::onTallerChange,
            onAvisoChange = viewModel::onAvisoChange,
            onInscribirme = viewModel::onInscribirme,
            modifier = modifier
        )
    }
}
