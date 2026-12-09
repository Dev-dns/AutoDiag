package com.example.autodiag.domain.model

/** Algo que el conductor nota: tirones, ruido extraño, pérdida de potencia... */
data class Sintoma(
    val id: String,
    val nombre: String
)

/** Luz del cuadro de mandos (testigo). */
data class Testigo(
    val id: String,
    val nombre: String,
    val detalle: String
)
