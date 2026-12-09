package com.example.autodiag.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Build
import androidx.compose.material.icons.outlined.DirectionsCar
import androidx.compose.material.icons.outlined.Home
import androidx.compose.ui.graphics.vector.ImageVector

/**
 * Pantallas de la app y sus rutas. Las tres primeras aparecen en la barra inferior;
 * "Resultado" es una pantalla de detalle a la que se llega desde Diagnóstico.
 */
sealed class Destino(
    val ruta: String,
    val titulo: String,
    val icono: ImageVector? = null
) {
    data object Inicio : Destino("inicio", "Inicio", Icons.Outlined.Home)

    data object MiVehiculo : Destino("mi_vehiculo", "Mi vehículo", Icons.Outlined.DirectionsCar)

    data object Diagnostico : Destino("diagnostico", "Diagnóstico", Icons.Outlined.Build)

    // La ruta lleva el id del diagnóstico: resultado/d1
    data object Resultado : Destino("resultado/{diagnosticoId}", "Resultado") {
        fun crearRuta(diagnosticoId: String) = "resultado/$diagnosticoId"
    }

    companion object {
        const val ARG_DIAGNOSTICO = "diagnosticoId"

        /** Destinos que se muestran en la barra de navegación inferior. */
        val barraInferior = listOf(Inicio, MiVehiculo, Diagnostico)
    }
}
