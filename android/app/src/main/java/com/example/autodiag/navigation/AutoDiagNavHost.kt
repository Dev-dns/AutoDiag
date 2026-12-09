package com.example.autodiag.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.autodiag.ui.diagnostico.PantallaDiagnostico
import com.example.autodiag.ui.inicio.PantallaInicio
import com.example.autodiag.ui.resultado.PantallaResultado
import com.example.autodiag.ui.vehiculo.PantallaMiVehiculo

@Composable
fun AutoDiagNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Destino.Inicio.ruta,
        modifier = modifier
    ) {
        composable(Destino.Inicio.ruta) {
            PantallaInicio(
                onRealizarDiagnostico = { navController.navigate(Destino.Diagnostico.ruta) },
                onVerGaraje = { navController.navigate(Destino.MiVehiculo.ruta) }
            )
        }

        composable(Destino.MiVehiculo.ruta) {
            PantallaMiVehiculo(
                onAtras = { navController.popBackStack() },
                onRealizarDiagnostico = { navController.navigate(Destino.Diagnostico.ruta) }
            )
        }

        composable(Destino.Diagnostico.ruta) {
            PantallaDiagnostico(
                onAtras = { navController.popBackStack() },
                onDiagnosticoGenerado = { diagnosticoId ->
                    navController.navigate(Destino.Resultado.crearRuta(diagnosticoId))
                }
            )
        }

        composable(
            route = Destino.Resultado.ruta,
            arguments = listOf(
                navArgument(Destino.ARG_DIAGNOSTICO) { type = NavType.StringType }
            )
        ) {
            PantallaResultado(
                onAtras = { navController.popBackStack() },
                onVolverInicio = {
                    navController.navigate(Destino.Inicio.ruta) {
                        popUpTo(Destino.Inicio.ruta) { inclusive = true }
                        launchSingleTop = true
                    }
                }
            )
        }
    }
}
