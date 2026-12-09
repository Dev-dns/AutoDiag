package com.example.autodiag.ui.resultado

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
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
import com.example.autodiag.ui.components.AvisoOrientativo
import com.example.autodiag.ui.components.EtiquetaGravedad
import com.example.autodiag.ui.components.TarjetaRecomendacion

/**
 * Wireframe 04 — RESULTADO.
 * Informe preliminar: gravedad, recomendación de circulación y piezas afectadas.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaResultado(
    onAtras: () -> Unit,
    onVolverInicio: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: ResultadoViewModel = viewModel()
) {
    val estado by viewModel.uiState.collectAsStateWithLifecycle()

    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = { Text("Resultado") },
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
        when {
            estado.cargando -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(relleno),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }

            estado.diagnostico == null -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(relleno)
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = estado.error ?: "Resultado no disponible.",
                        style = MaterialTheme.typography.bodyLarge
                    )
                    Spacer(Modifier.height(16.dp))
                    Button(onClick = onVolverInicio) { Text("Volver al inicio") }
                }
            }

            else -> {
                val diagnostico = estado.diagnostico ?: return@Scaffold
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(relleno)
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                ) {
                    EtiquetaGravedad(diagnostico.gravedad)
                    Spacer(Modifier.height(12.dp))

                    Text(diagnostico.titulo, style = MaterialTheme.typography.headlineMedium)
                    Text(
                        text = diagnostico.descripcion,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(Modifier.height(16.dp))

                    TarjetaRecomendacion(diagnostico.gravedad)
                    Spacer(Modifier.height(16.dp))

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surface
                        )
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                "Posibles piezas afectadas",
                                style = MaterialTheme.typography.titleMedium
                            )
                            Spacer(Modifier.height(8.dp))
                            diagnostico.piezas.forEach { pieza ->
                                Text(
                                    text = pieza.nombre,
                                    style = MaterialTheme.typography.bodyMedium
                                )
                                Text(
                                    text = pieza.explicacion,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Spacer(Modifier.height(8.dp))
                            }
                            Text(
                                text = "No están confirmadas. No cambies piezas sin una revisión profesional.",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    Spacer(Modifier.height(16.dp))
                    AvisoOrientativo(
                        "Es una orientación, no un diagnóstico mecánico definitivo. " +
                            "Solo una revisión puede confirmar la avería."
                    )

                    Spacer(Modifier.height(20.dp))
                    Button(
                        onClick = onVolverInicio,
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 48.dp)
                    ) {
                        Text("Volver al inicio")
                    }
                    Spacer(Modifier.height(16.dp))
                }
            }
        }
    }
}
