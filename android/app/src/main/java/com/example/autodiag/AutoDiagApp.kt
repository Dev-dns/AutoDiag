package com.example.autodiag

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.autodiag.navigation.AutoDiagNavHost
import com.example.autodiag.navigation.BarraNavegacionInferior
import com.example.autodiag.navigation.Destino


@Composable
fun AutoDiagApp(
    navController: NavHostController = rememberNavController()
) {
    val entradaActual by navController.currentBackStackEntryAsState()
    val rutaActual = entradaActual?.destination?.route
    val mostrarBarra = Destino.barraInferior.any { it.ruta == rutaActual }

    Scaffold(
        bottomBar = {
            if (mostrarBarra) {
                BarraNavegacionInferior(
                    navController = navController,
                    rutaActual = rutaActual
                )
            }
        }
    ) { relleno ->
        AutoDiagNavHost(
            navController = navController,
            modifier = Modifier.padding(relleno)
        )
    }
}
