package com.example.inscripciones.Contrato

interface ContratoInscripcion {
    interface View {
        fun mostrarResumen(
            nombre: String,
            carrera: String,
            promedio: Double,
            colegiaturaFinal: Double
        )
    }

    interface Presenter {
        fun procesarDatos(
            nombre: String,
            carrera: String,
            promedio: Double
        )
    }


}