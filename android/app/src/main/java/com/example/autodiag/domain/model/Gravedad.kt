package com.example.autodiag.domain.model

/**
 * Nivel de gravedad de un diagnóstico. El texto acompaña siempre al color
 * para no depender solo del color (accesibilidad).
 */
enum class Gravedad(val etiqueta: String, val recomendacion: String) {
    LEVE(
        etiqueta = "Leve · Puedes circular",
        recomendacion = "Puedes seguir circulando con normalidad, pero conviene revisarlo sin prisa."
    ),
    MODERADA(
        etiqueta = "Precaución · Revisión necesaria",
        recomendacion = "Evita circular más de lo necesario. Solicita una revisión cuanto antes."
    ),
    GRAVE(
        etiqueta = "Grave · Detén el vehículo",
        recomendacion = "Detén el vehículo en un lugar seguro y pide asistencia. No continúes la marcha."
    )
}
