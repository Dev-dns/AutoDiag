package com.example.autodiag.domain.model

data class Vehiculo(
    val id: String,
    val marca: String,
    val modelo: String,
    val anio: Int,
    val matricula: String,
    val combustible: String,
    val kilometraje: Int
) {
    val nombreCompleto: String get() = "$marca $modelo"
    val resumen: String get() = "$modelo · $anio · $combustible"
    val kilometrajeFormateado: String get() = "%,d km".format(kilometraje).replace(',', '.')
}
