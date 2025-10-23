package com.example.inscripciones.Presentador

import com.example.inscripciones.Contrato.ContratoInscripcionVista
import com.example.inscripciones.Modelo.ModeloInscripcion

class PresentadorInscripcionVista(private val vista: ContratoInscripcionVista.View) : ContratoInscripcionVista.Presenter {

    override fun procesarResumen(
        matricula: String,
        nombre: String,
        carrera: String,
        promedio: Double
    ) {
        val modelo = ModeloInscripcion(nombre, carrera, promedio)
        val colegiaturaFinal = modelo.calcularColegiaturaFinal()

        vista.mostrarDatos(matricula, nombre, carrera, promedio, colegiaturaFinal)
    }
}
