package com.example.autodiag.ui.diagnostico

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.autodiag.data.ServiceLocator
import com.example.autodiag.domain.model.Sintoma
import com.example.autodiag.domain.model.Testigo
import com.example.autodiag.domain.model.Vehiculo
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class DiagnosticoUiState(
    val cargando: Boolean = true,
    val analizando: Boolean = false,
    val vehiculo: Vehiculo? = null,
    val sintomas: List<Sintoma> = emptyList(),
    val testigos: List<Testigo> = emptyList(),
    val sintomasSeleccionados: Set<String> = emptySet(),
    val testigosSeleccionados: Set<String> = emptySet(),
    val nota: String = "",
    val error: String? = null,
    /** Id del diagnóstico recién generado; la pantalla navega al verlo. */
    val diagnosticoGeneradoId: String? = null
) {
    val puedeGenerar: Boolean
        get() = !analizando && (sintomasSeleccionados.isNotEmpty() || testigosSeleccionados.isNotEmpty())
}

class DiagnosticoViewModel : ViewModel() {

    private val repositorio = ServiceLocator.repositorio

    private val _uiState = MutableStateFlow(DiagnosticoUiState())
    val uiState: StateFlow<DiagnosticoUiState> = _uiState.asStateFlow()

    init {
        cargar()
    }

    fun alternarSintoma(id: String) = _uiState.update { estado ->
        estado.copy(
            sintomasSeleccionados = estado.sintomasSeleccionados.alternar(id)
        )
    }

    fun alternarTestigo(id: String) = _uiState.update { estado ->
        estado.copy(
            testigosSeleccionados = estado.testigosSeleccionados.alternar(id)
        )
    }

    fun actualizarNota(texto: String) = _uiState.update { it.copy(nota = texto) }

    fun generarDiagnostico() {
        val estado = _uiState.value
        val vehiculo = estado.vehiculo ?: return
        viewModelScope.launch {
            _uiState.update { it.copy(analizando = true, error = null) }
            try {
                val diagnostico = repositorio.generarDiagnostico(
                    vehiculoId = vehiculo.id,
                    sintomasIds = estado.sintomasSeleccionados.toList(),
                    testigosIds = estado.testigosSeleccionados.toList(),
                    nota = estado.nota
                )
                _uiState.update {
                    it.copy(analizando = false, diagnosticoGeneradoId = diagnostico.id)
                }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        analizando = false,
                        error = "No se ha podido generar el diagnóstico. Inténtalo de nuevo."
                    )
                }
            }
        }
    }

    /** Se llama después de navegar, para no repetir la navegación al rotar. */
    fun navegacionConsumida() = _uiState.update { it.copy(diagnosticoGeneradoId = null) }

    private fun cargar() {
        viewModelScope.launch {
            _uiState.update { it.copy(cargando = true) }
            try {
                _uiState.update {
                    it.copy(
                        cargando = false,
                        vehiculo = repositorio.obtenerVehiculoSeleccionado(),
                        sintomas = repositorio.obtenerSintomas(),
                        testigos = repositorio.obtenerTestigos()
                    )
                }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(cargando = false, error = "No se han podido cargar los síntomas.")
                }
            }
        }
    }

    private fun Set<String>.alternar(id: String): Set<String> =
        if (contains(id)) this - id else this + id
}
