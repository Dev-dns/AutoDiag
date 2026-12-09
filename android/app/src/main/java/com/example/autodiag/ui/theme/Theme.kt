package com.example.autodiag.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

private val EsquemaClaro = lightColorScheme(
    primary = VerdeAutoDiag,
    onPrimary = Color.White,
    primaryContainer = VerdeContenedor,
    onPrimaryContainer = SobreVerdeContenedor,
    secondary = VerdeAutoDiagOscuro,
    onSecondary = Color.White,
    secondaryContainer = VerdeContenedor,
    onSecondaryContainer = SobreVerdeContenedor,
    background = GrisFondo,
    onBackground = TextoPrincipal,
    surface = BlancoTarjeta,
    onSurface = TextoPrincipal,
    surfaceVariant = GrisSuperficie,
    onSurfaceVariant = TextoSecundario,
    outline = Borde,
    outlineVariant = Borde,
    inverseSurface = NegroVerdoso,
    inverseOnSurface = Color.White,
    error = RojoGrave,
    onError = Color.White,
    errorContainer = RojoGraveContenedor,
    onErrorContainer = SobreRojoGraveContenedor
)

private val EsquemaOscuro = darkColorScheme(
    primary = VerdeClaro,
    onPrimary = Color(0xFF003824),
    primaryContainer = VerdeContenedorOscuro,
    onPrimaryContainer = SobreVerdeContenedorOscuro,
    secondary = VerdeClaro,
    onSecondary = Color(0xFF003824),
    secondaryContainer = VerdeContenedorOscuro,
    onSecondaryContainer = SobreVerdeContenedorOscuro,
    background = FondoOscuro,
    onBackground = TextoPrincipalOscuro,
    surface = SuperficieOscura,
    onSurface = TextoPrincipalOscuro,
    surfaceVariant = SuperficieVarianteOscura,
    onSurfaceVariant = TextoSecundarioOscuro,
    outline = BordeOscuro,
    outlineVariant = BordeOscuro,
    inverseSurface = Color(0xFFE6EDEA),
    inverseOnSurface = NegroVerdoso,
    error = Color(0xFFFF8A94),
    onError = Color(0xFF4A0410),
    errorContainer = Color(0xFF6E0C18),
    onErrorContainer = RojoGraveContenedor
)

/**
 * Colores de gravedad. Material 3 solo trae error/primary, así que los
 * niveles leve / moderada / grave se añaden con un CompositionLocal propio.
 */
data class ColoresGravedad(
    val leve: Color,
    val leveContenedor: Color,
    val sobreLeveContenedor: Color,
    val moderada: Color,
    val moderadaContenedor: Color,
    val sobreModeradaContenedor: Color,
    val grave: Color,
    val graveContenedor: Color,
    val sobreGraveContenedor: Color
)

private val ColoresGravedadClaro = ColoresGravedad(
    leve = VerdeLeve,
    leveContenedor = VerdeLeveContenedor,
    sobreLeveContenedor = SobreVerdeLeveContenedor,
    moderada = AmbarModerada,
    moderadaContenedor = AmbarModeradaContenedor,
    sobreModeradaContenedor = SobreAmbarModeradaContenedor,
    grave = RojoGrave,
    graveContenedor = RojoGraveContenedor,
    sobreGraveContenedor = SobreRojoGraveContenedor
)

private val ColoresGravedadOscuro = ColoresGravedad(
    leve = Color(0xFF59D7A5),
    leveContenedor = Color(0xFF0A3B2A),
    sobreLeveContenedor = Color(0xFFBFF3DE),
    moderada = Color(0xFFFFC46B),
    moderadaContenedor = Color(0xFF4A3100),
    sobreModeradaContenedor = Color(0xFFFFE2B0),
    grave = Color(0xFFFF8A94),
    graveContenedor = Color(0xFF5A0A14),
    sobreGraveContenedor = Color(0xFFFFD9DC)
)

val LocalColoresGravedad = staticCompositionLocalOf { ColoresGravedadClaro }

object AutoDiagTheme {
    val gravedad: ColoresGravedad
        @Composable @ReadOnlyComposable get() = LocalColoresGravedad.current
}

@Composable
fun AutoDiagTheme(
    temaOscuro: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    // Sin colores dinámicos a propósito: la paleta de marca debe mantenerse
    // igual en todos los dispositivos (criterio de contraste de la ficha).
    val esquema = if (temaOscuro) EsquemaOscuro else EsquemaClaro
    val gravedad = if (temaOscuro) ColoresGravedadOscuro else ColoresGravedadClaro

    CompositionLocalProvider(LocalColoresGravedad provides gravedad) {
        MaterialTheme(
            colorScheme = esquema,
            typography = AutoDiagTypography,
            content = content
        )
    }
}
