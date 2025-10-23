package com.example.inscripciones.Presentador

import com.example.inscripciones.Modelo.ModeloInscripcion
import com.example.inscripciones.Contrato.ContratoInscripcion

class PresentadorInscripcion(private val vista: ContratoInscripcion.View) : ContratoInscripcion.Presenter {

    override fun procesarDatos(nombre: String, carrera: String, promedio: Double) {
        val modelo = ModeloInscripcion(nombre, carrera, promedio)
        val colegiaturaFinal = modelo.calcularColegiaturaFinal()

        vista.mostrarResumen(
            modelo.obtenerNombre(),
            modelo.obtenerCarrera(),
            modelo.obtenerPromedio(),
            colegiaturaFinal
        )
    }
}
