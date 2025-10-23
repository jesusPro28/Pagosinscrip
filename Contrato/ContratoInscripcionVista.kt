package com.example.inscripciones.Contrato
    interface ContratoInscripcionVista {
        interface View {
            fun mostrarDatos(
                matricula: String,
                nombre: String,
                carrera: String,
                promedio: Double,
                colegiaturaFinal: Double
            )
        }

        interface Presenter {
            fun procesarResumen(
                matricula: String,
                nombre: String,
                carrera: String,
                promedio: Double
            )
        }

    }