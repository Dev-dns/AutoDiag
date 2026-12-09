package com.example.autodiag.ui.inicio

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.DirectionsCar
import androidx.compose.material.icons.outlined.History
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.autodiag.ui.components.AvisoOrientativo
import com.example.autodiag.ui.components.TarjetaDestacada
import com.example.autodiag.ui.components.TarjetaVehiculo

/**
 * Wireframe 01 — INICIO.
 * Panel principal con el vehículo seleccionado y los accesos a la app.
 */
@Composable
fun PantallaInicio(
    onRealizarDiagnostico: () -> Unit,
    onVerGaraje: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: InicioViewModel = viewModel()
) {
    val estado by viewModel.uiState.collectAsStateWithLifecycle()

    if (estado.cargando) {
        Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
        return
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        Text(
            text = "AutoDiag",
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.primary
        )
        Spacer(Modifier.height(16.dp))

        Text(
            text = "Hola, ${estado.nombreUsuario}",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = "Tu coche, bajo control.",
            style = MaterialTheme.typography.headlineMedium
        )
        Spacer(Modifier.height(16.dp))

        estado.vehiculo?.let { vehiculo ->
            TarjetaVehiculo(vehiculo = vehiculo, seleccionado = true)
            Spacer(Modifier.height(16.dp))
        }

        TarjetaDestacada(
            titulo = "¿Notas algo diferente?",
            descripcion = "Selecciona lo que notas y entiende qué hacer a continuación."
        ) {
            Button(
                onClick = onRealizarDiagnostico,
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 48.dp)
            ) {
                Text("Realizar diagnóstico")
            }
        }
        Spacer(Modifier.height(16.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            AccesoRapido(
                titulo = "Mi garaje",
                subtitulo = "Ver mi vehículo",
                icono = Icons.Outlined.DirectionsCar,
                onClick = onVerGaraje,
                modifier = Modifier.weight(1f)
            )
            AccesoRapido(
                titulo = "Historial",
                subtitulo = "Mis consultas",
                icono = Icons.Outlined.History,
                // TODO (SCRUM-60): pantalla de historial de diagnósticos.
                onClick = {},
                modifier = Modifier.weight(1f)
            )
        }
        Spacer(Modifier.height(16.dp))

        AvisoOrientativo(
            "Orientación para el próximo paso. No sustituye una revisión mecánica profesional."
        )
    }
}

@Composable
private fun AccesoRapido(
    titulo: String,
    subtitulo: String,
    icono: androidx.compose.ui.graphics.vector.ImageVector,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .heightIn(min = 88.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Icon(
                imageVector = icono,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(20.dp)
            )
            Spacer(Modifier.height(8.dp))
            Text(titulo, style = MaterialTheme.typography.titleMedium)
            Text(
                subtitulo,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
