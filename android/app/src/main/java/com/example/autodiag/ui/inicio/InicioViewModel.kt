package com.example.autodiag.ui.inicio

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.autodiag.data.ServiceLocator
import com.example.autodiag.domain.model.Vehiculo
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class InicioUiState(
    val cargando: Boolean = true,
    val nombreUsuario: String = "",
    val vehiculo: Vehiculo? = null,
    val error: String? = null
)

class InicioViewModel : ViewModel() {

    private val repositorio = ServiceLocator.repositorio

    private val _uiState = MutableStateFlow(InicioUiState())
    val uiState: StateFlow<InicioUiState> = _uiState.asStateFlow()

    init {
        cargar()
    }

    private fun cargar() {
        viewModelScope.launch {
            _uiState.update { it.copy(cargando = true, error = null) }
            try {
                val vehiculo = repositorio.obtenerVehiculoSeleccionado()
                _uiState.update {
                    it.copy(
                        cargando = false,
                        // TODO (SCRUM-38): coger el nombre real del usuario autenticado.
                        nombreUsuario = "Lucía",
                        vehiculo = vehiculo
                    )
                }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(cargando = false, error = "No se han podido cargar tus datos.")
                }
            }
        }
    }
}
