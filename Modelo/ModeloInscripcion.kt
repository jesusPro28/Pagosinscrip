package com.example.inscripciones.Modelo

class ModeloInscripcion(
    private val nombre: String,
    private val carrera: String,
    private val promedio: Double
) {
    companion object {
        const val MONTO_BASE = 1500.0
    }

    fun obtenerNombre(): String = nombre

    fun obtenerCarrera(): String = carrera

    fun obtenerPromedio(): Double = promedio

    fun obtenerDescuento(): Double {
        return when {
            promedio >= 9.5 -> 0.40
            promedio >= 8.5 -> 0.20
            else -> 0.0
        }
    }

    fun calcularColegiaturaFinal(): Double {
        val descuento = obtenerDescuento()
        return MONTO_BASE * (1 - descuento)
    }
}
