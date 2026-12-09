package com.example.autodiag.ui.vehiculo

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.autodiag.data.ServiceLocator
import com.example.autodiag.domain.model.Vehiculo
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class MiVehiculoUiState(
    val cargando: Boolean = true,
    val vehiculos: List<Vehiculo> = emptyList(),
    val vehiculoSeleccionadoId: String? = null,
    val error: String? = null
) {
    val vehiculoSeleccionado: Vehiculo?
        get() = vehiculos.firstOrNull { it.id == vehiculoSeleccionadoId }
}

class MiVehiculoViewModel : ViewModel() {

    private val repositorio = ServiceLocator.repositorio

    private val _uiState = MutableStateFlow(MiVehiculoUiState())
    val uiState: StateFlow<MiVehiculoUiState> = _uiState.asStateFlow()

    init {
        cargar()
    }

    fun seleccionarVehiculo(id: String) {
        _uiState.update { it.copy(vehiculoSeleccionadoId = id) }
    }

    private fun cargar() {
        viewModelScope.launch {
            _uiState.update { it.copy(cargando = true, error = null) }
            try {
                val vehiculos = repositorio.obtenerVehiculos()
                _uiState.update {
                    it.copy(
                        cargando = false,
                        vehiculos = vehiculos,
                        vehiculoSeleccionadoId = vehiculos.firstOrNull()?.id
                    )
                }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(cargando = false, error = "No se han podido cargar tus vehículos.")
                }
            }
        }
    }
}
