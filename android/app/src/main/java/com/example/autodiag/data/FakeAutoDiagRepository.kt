package com.example.autodiag.data

import com.example.autodiag.domain.model.Diagnostico
import com.example.autodiag.domain.model.Gravedad
import com.example.autodiag.domain.model.PiezaAfectada
import com.example.autodiag.domain.model.Sintoma
import com.example.autodiag.domain.model.Testigo
import com.example.autodiag.domain.model.Vehiculo
import kotlinx.coroutines.delay

/**
 * Datos de ejemplo para poder navegar por la app sin backend.
 * TODO (SCRUM-41 / SCRUM-51): sustituir por la implementación real contra la API.
 */
class FakeAutoDiagRepository : AutoDiagRepository {

    private val vehiculos = listOf(
        Vehiculo(
            id = "v1",
            marca = "SEAT",
            modelo = "Ibiza 1.0 TSI",
            anio = 2018,
            matricula = "1234 KLM",
            combustible = "Gasolina",
            kilometraje = 86_500
        )
    )

    private val sintomas = listOf(
        Sintoma("s1", "Da tirones"),
        Sintoma("s2", "Pierde potencia"),
        Sintoma("s3", "Ruido extraño"),
        Sintoma("s4", "Cuesta arrancar")
    )

    private val testigos = listOf(
        Testigo("t1", "Motor", "Luz fija"),
        Testigo("t2", "Motor", "Parpadea"),
        Testigo("t3", "Aceite", "Aceitera"),
        Testigo("t4", "Temperatura", "Termómetro"),
        Testigo("t5", "Ninguna luz", ""),
        Testigo("t6", "No lo sé", "")
    )

    private val diagnosticos = mutableMapOf<String, Diagnostico>()

    override suspend fun obtenerVehiculos(): List<Vehiculo> {
        delay(300)
        return vehiculos
    }

    override suspend fun obtenerVehiculoSeleccionado(): Vehiculo? {
        delay(300)
        return vehiculos.firstOrNull()
    }

    override suspend fun obtenerSintomas(): List<Sintoma> {
        delay(200)
        return sintomas
    }

    override suspend fun obtenerTestigos(): List<Testigo> {
        delay(200)
        return testigos
    }

    override suspend fun generarDiagnostico(
        vehiculoId: String,
        sintomasIds: List<String>,
        testigosIds: List<String>,
        nota: String
    ): Diagnostico {
        delay(1_200) // simula la llamada al backend
        val diagnostico = Diagnostico(
            id = "d${diagnosticos.size + 1}",
            vehiculoId = vehiculoId,
            titulo = "Posible fallo de encendido",
            descripcion = "Tirones y pérdida de potencia en el SEAT Ibiza.",
            gravedad = Gravedad.MODERADA,
            piezas = listOf(
                PiezaAfectada(
                    nombre = "Bobinas de encendido y bujías",
                    explicacion = "La chispa podría llegar de forma irregular."
                )
            ),
            sintomasSeleccionados = sintomas.filter { it.id in sintomasIds }.map { it.nombre }
        )
        diagnosticos[diagnostico.id] = diagnostico
        return diagnostico
    }

    override suspend fun obtenerDiagnostico(id: String): Diagnostico? {
        delay(200)
        return diagnosticos[id]
    }
}
