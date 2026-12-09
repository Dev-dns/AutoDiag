package com.example.autodiag.ui.vehiculo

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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.autodiag.domain.model.Vehiculo
import com.example.autodiag.ui.components.TarjetaVehiculo

/**
 * Wireframe 02 — MI VEHÍCULO.
 * Lista del garaje + ficha del vehículo seleccionado.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaMiVehiculo(
    onAtras: () -> Unit,
    onRealizarDiagnostico: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: MiVehiculoViewModel = viewModel()
) {
    val estado by viewModel.uiState.collectAsStateWithLifecycle()

    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = { Text("Mi vehículo") },
                navigationIcon = {
                    IconButton(onClick = onAtras) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Outlined.ArrowBack,
                            contentDescription = "Volver"
                        )
                    }
                }
            )
        }
    ) { relleno ->
        if (estado.cargando) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(relleno),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
            return@Scaffold
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(relleno)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            Text(
                text = "Mi garaje · ${estado.vehiculos.size} vehículo(s)",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(Modifier.height(8.dp))

            estado.vehiculos.forEach { vehiculo ->
                TarjetaVehiculo(
                    vehiculo = vehiculo,
                    seleccionado = vehiculo.id == estado.vehiculoSeleccionadoId,
                    modifier = Modifier
                        .padding(bottom = 12.dp)
                        .clickable { viewModel.seleccionarVehiculo(vehiculo.id) }
                )
            }

            estado.vehiculoSeleccionado?.let { vehiculo ->
                FichaVehiculo(vehiculo)
                Spacer(Modifier.height(8.dp))
                Text(
                    text = "Datos de ejemplo · Matrícula ficticia.",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Spacer(Modifier.height(16.dp))
            OutlinedButton(
                // TODO (SCRUM-40): formulario de alta de vehículo.
                onClick = {},
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 48.dp)
            ) {
                Text("+ Añadir vehículo")
            }
            Spacer(Modifier.height(8.dp))
            Button(
                onClick = onRealizarDiagnostico,
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 48.dp)
            ) {
                Text("Realizar diagnóstico")
            }
            Spacer(Modifier.height(16.dp))
        }
    }
}

@Composable
private fun FichaVehiculo(vehiculo: Vehiculo) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Datos del vehículo", style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(12.dp))
            FilaDato("Marca y modelo", vehiculo.nombreCompleto)
            FilaDato("Año", vehiculo.anio.toString())
            FilaDato("Matrícula", vehiculo.matricula)
            FilaDato("Combustible", vehiculo.combustible)
            FilaDato("Kilometraje", vehiculo.kilometrajeFormateado)
            Spacer(Modifier.height(12.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 48.dp)
                    // TODO (SCRUM-43): pantalla de edición de datos.
                    .clickable { },
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Outlined.Edit,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    "  Editar datos",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}

@Composable
private fun FilaDato(etiqueta: String, valor: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = etiqueta,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(text = valor, style = MaterialTheme.typography.bodyMedium)
    }
}
