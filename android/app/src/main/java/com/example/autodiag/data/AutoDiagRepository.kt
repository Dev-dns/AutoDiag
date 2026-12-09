package com.example.autodiag.data

import com.example.autodiag.domain.model.Diagnostico
import com.example.autodiag.domain.model.Sintoma
import com.example.autodiag.domain.model.Testigo
import com.example.autodiag.domain.model.Vehiculo


interface AutoDiagRepository {
    suspend fun obtenerVehiculos(): List<Vehiculo>
    suspend fun obtenerVehiculoSeleccionado(): Vehiculo?
    suspend fun obtenerSintomas(): List<Sintoma>
    suspend fun obtenerTestigos(): List<Testigo>
    suspend fun generarDiagnostico(
        vehiculoId: String,
        sintomasIds: List<String>,
        testigosIds: List<String>,
        nota: String
    ): Diagnostico
    suspend fun obtenerDiagnostico(id: String): Diagnostico?
}
