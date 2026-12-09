package com.example.autodiag.ui.components

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.DirectionsCar
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Warning
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.unit.dp
import com.example.autodiag.domain.model.Gravedad
import com.example.autodiag.domain.model.Vehiculo
import com.example.autodiag.ui.theme.AutoDiagTheme

/** Tarjeta con los datos básicos del vehículo (wireframes 01 y 02). */
@Composable
fun TarjetaVehiculo(
    vehiculo: Vehiculo,
    seleccionado: Boolean,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .border(
                width = 1.dp,
                color = if (seleccionado) MaterialTheme.colorScheme.primary
                else MaterialTheme.colorScheme.outline,
                shape = RoundedCornerShape(16.dp)
            ),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Outlined.DirectionsCar,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(24.dp)
                )
                Spacer(Modifier.width(12.dp))
                Column {
                    Text(vehiculo.nombreCompleto, style = MaterialTheme.typography.titleMedium)
                    Text(
                        vehiculo.resumen,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            Spacer(Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(vehiculo.kilometrajeFormateado, style = MaterialTheme.typography.titleMedium)
                if (seleccionado) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Outlined.CheckCircle,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(Modifier.width(4.dp))
                        Text(
                            "Seleccionado",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }
        }
    }
}

/**
 * Banda de gravedad: color + texto. El texto es obligatorio para no transmitir
 * la información solo con el color.
 */
@Composable
fun EtiquetaGravedad(
    gravedad: Gravedad,
    modifier: Modifier = Modifier
) {
    val colores = AutoDiagTheme.gravedad
    val (fondo, texto) = when (gravedad) {
        Gravedad.LEVE -> colores.leveContenedor to colores.sobreLeveContenedor
        Gravedad.MODERADA -> colores.moderadaContenedor to colores.sobreModeradaContenedor
        Gravedad.GRAVE -> colores.graveContenedor to colores.sobreGraveContenedor
    }
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(100.dp),
        color = fondo
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = if (gravedad == Gravedad.LEVE) Icons.Outlined.CheckCircle
                else Icons.Outlined.Warning,
                contentDescription = null,
                tint = texto,
                modifier = Modifier.size(16.dp)
            )
            Spacer(Modifier.width(6.dp))
            Text(
                text = gravedad.etiqueta,
                style = MaterialTheme.typography.labelMedium,
                color = texto
            )
        }
    }
}

/** Tarjeta de recomendación según la gravedad (wireframe 04). */
@Composable
fun TarjetaRecomendacion(
    gravedad: Gravedad,
    modifier: Modifier = Modifier
) {
    val colores = AutoDiagTheme.gravedad
    val (fondo, texto) = when (gravedad) {
        Gravedad.LEVE -> colores.leveContenedor to colores.sobreLeveContenedor
        Gravedad.MODERADA -> colores.moderadaContenedor to colores.sobreModeradaContenedor
        Gravedad.GRAVE -> colores.graveContenedor to colores.sobreGraveContenedor
    }
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = fondo)
    ) {
        Row(modifier = Modifier.padding(16.dp)) {
            Icon(
                imageVector = Icons.Outlined.Warning,
                contentDescription = null,
                tint = texto,
                modifier = Modifier.size(20.dp)
            )
            Spacer(Modifier.width(12.dp))
            Column {
                Text(
                    text = when (gravedad) {
                        Gravedad.LEVE -> "Puedes circular"
                        Gravedad.MODERADA -> "Evita circular"
                        Gravedad.GRAVE -> "Detén el vehículo"
                    },
                    style = MaterialTheme.typography.titleMedium,
                    color = texto
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = gravedad.recomendacion,
                    style = MaterialTheme.typography.bodyMedium,
                    color = texto
                )
            }
        }
    }
}

/** Aviso legal que debe aparecer en todas las pantallas de diagnóstico. */
@Composable
fun AvisoOrientativo(
    texto: String = "Orientación; requiere revisión profesional.",
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top
    ) {
        Icon(
            imageVector = Icons.Outlined.Info,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier
                .size(16.dp)
                .clearAndSetSemantics { }
        )
        Spacer(Modifier.width(8.dp))
        Text(
            text = texto,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

/** Tarjeta oscura destacada de la pantalla de inicio. */
@Composable
fun TarjetaDestacada(
    titulo: String,
    descripcion: String,
    modifier: Modifier = Modifier,
    contenido: @Composable () -> Unit
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.inverseSurface
        )
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text(
                text = titulo,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.inverseOnSurface
            )
            Spacer(Modifier.height(6.dp))
            Text(
                text = descripcion,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.inverseOnSurface.copy(alpha = 0.8f)
            )
            Spacer(Modifier.height(16.dp))
            contenido()
        }
    }
}
