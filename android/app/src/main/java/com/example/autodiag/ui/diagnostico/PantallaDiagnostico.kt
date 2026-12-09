package com.example.autodiag.ui.diagnostico

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.outlined.DirectionsCar
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.autodiag.ui.components.AvisoOrientativo

/**
 * Wireframe 03 — DIAGNÓSTICO.
 * El conductor marca lo que nota y qué testigos ve encendidos.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaDiagnostico(
    onAtras: () -> Unit,
    onDiagnosticoGenerado: (String) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: DiagnosticoViewModel = viewModel()
) {
    val estado by viewModel.uiState.collectAsStateWithLifecycle()

    // Navega una sola vez cuando el diagnóstico está listo.
    LaunchedEffect(estado.diagnosticoGeneradoId) {
        estado.diagnosticoGeneradoId?.let { id ->
            onDiagnosticoGenerado(id)
            viewModel.navegacionConsumida()
        }
    }

    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = { Text("Diagnóstico") },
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
            estado.vehiculo?.let { vehiculo ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Outlined.DirectionsCar,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        text = "${vehiculo.nombreCompleto} · ${vehiculo.anio}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Spacer(Modifier.height(16.dp))
            }

            Text("¿Qué notas? Puedes elegir varios", style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(8.dp))
            GrupoOpciones(
                opciones = estado.sintomas.map { it.id to it.nombre },
                seleccionadas = estado.sintomasSeleccionados,
                onAlternar = viewModel::alternarSintoma
            )

            Spacer(Modifier.height(20.dp))
            Text("¿Qué luz ves en el cuadro?", style = MaterialTheme.typography.titleMedium)
            Text(
                "Míralas solo con el coche detenido.",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(Modifier.height(8.dp))
            GrupoOpciones(
                opciones = estado.testigos.map {
                    it.id to if (it.detalle.isBlank()) it.nombre else "${it.nombre} · ${it.detalle}"
                },
                seleccionadas = estado.testigosSeleccionados,
                onAlternar = viewModel::alternarTestigo
            )

            Spacer(Modifier.height(20.dp))
            Text("¿Algo más? (opcional)", style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(8.dp))
            OutlinedTextField(
                value = estado.nota,
                onValueChange = viewModel::actualizarNota,
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Ocurre al acelerar.") },
                minLines = 2
            )

            estado.error?.let { mensaje ->
                Spacer(Modifier.height(12.dp))
                Text(
                    text = mensaje,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.error
                )
            }

            Spacer(Modifier.height(20.dp))
            Button(
                onClick = viewModel::generarDiagnostico,
                enabled = estado.puedeGenerar,
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 48.dp)
            ) {
                if (estado.analizando) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(18.dp),
                        strokeWidth = 2.dp,
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                    Spacer(Modifier.width(12.dp))
                    Text("Analizando…")
                } else {
                    Text("Generar diagnóstico")
                }
            }
            Spacer(Modifier.height(12.dp))
            AvisoOrientativo()
            Spacer(Modifier.height(16.dp))
        }
    }
}

/** Rejilla de chips seleccionables (síntomas o testigos). */
@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun GrupoOpciones(
    opciones: List<Pair<String, String>>,
    seleccionadas: Set<String>,
    onAlternar: (String) -> Unit
) {
    FlowRow(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        opciones.forEach { (id, texto) ->
            val marcada = id in seleccionadas
            FilterChip(
                selected = marcada,
                onClick = { onAlternar(id) },
                label = { Text(texto) },
                modifier = Modifier
                    .heightIn(min = 48.dp)
                    .semantics {
                        stateDescription = if (marcada) "Seleccionado" else "No seleccionado"
                    },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                    selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    }
}
