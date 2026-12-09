package com.example.autodiag.navigation

import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavGraph.Companion.findStartDestination

@Composable
fun BarraNavegacionInferior(
    navController: NavHostController,
    rutaActual: String?
) {
    NavigationBar {
        Destino.barraInferior.forEach { destino ->
            val seleccionado = rutaActual == destino.ruta
            NavigationBarItem(
                selected = seleccionado,
                onClick = {
                    if (!seleccionado) {
                        navController.navigate(destino.ruta) {
                            // Evita apilar copias de la misma pantalla al pulsar varias veces.
                            popUpTo(navController.graph.findStartDestination().id) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                },
                icon = {
                    destino.icono?.let {
                        // contentDescription = null porque la etiqueta de texto ya describe el botón.
                        Icon(imageVector = it, contentDescription = null)
                    }
                },
                label = { Text(destino.titulo) },
                alwaysShowLabel = true
            )
        }
    }
}
