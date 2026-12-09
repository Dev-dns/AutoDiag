package com.example.autodiag.domain.model

data class PiezaAfectada(
    val nombre: String,
    val explicacion: String
)

data class Diagnostico(
    val id: String,
    val vehiculoId: String,
    val titulo: String,
    val descripcion: String,
    val gravedad: Gravedad,
    val piezas: List<PiezaAfectada>,
    val sintomasSeleccionados: List<String>
)
