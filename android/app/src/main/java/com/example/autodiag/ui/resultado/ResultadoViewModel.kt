package com.example.autodiag.ui.resultado

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.autodiag.data.ServiceLocator
import com.example.autodiag.domain.model.Diagnostico
import com.example.autodiag.navigation.Destino
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class ResultadoUiState(
    val cargando: Boolean = true,
    val diagnostico: Diagnostico? = null,
    val error: String? = null
)

/**
 * Recibe el id del diagnóstico por la ruta de navegación
 * (resultado/{diagnosticoId}) a través del SavedStateHandle.
 */
class ResultadoViewModel(savedStateHandle: SavedStateHandle) : ViewModel() {

    private val repositorio = ServiceLocator.repositorio
    private val diagnosticoId: String =
        savedStateHandle.get<String>(Destino.ARG_DIAGNOSTICO).orEmpty()

    private val _uiState = MutableStateFlow(ResultadoUiState())
    val uiState: StateFlow<ResultadoUiState> = _uiState.asStateFlow()

    init {
        cargar()
    }

    private fun cargar() {
        viewModelScope.launch {
            _uiState.update { it.copy(cargando = true, error = null) }
            try {
                val diagnostico = repositorio.obtenerDiagnostico(diagnosticoId)
                _uiState.update {
                    it.copy(
                        cargando = false,
                        diagnostico = diagnostico,
                        error = if (diagnostico == null) "No hemos encontrado este diagnóstico." else null
                    )
                }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(cargando = false, error = "No se ha podido cargar el resultado.")
                }
            }
        }
    }
}
