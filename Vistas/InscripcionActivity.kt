package com.example.inscripciones.Vistas

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.inscripciones.Contrato.ContratoInscripcionVista
import com.example.inscripciones.Presentador.PresentadorInscripcionVista
import com.example.inscripciones.R

class InscripcionActivity : AppCompatActivity(), ContratoInscripcionVista.View {

    private lateinit var tvMatricula: TextView
    private lateinit var tvNombre: TextView
    private lateinit var tvCarrera: TextView
    private lateinit var tvPromedio: TextView
    private lateinit var tvColegiatura: TextView
    private lateinit var presentador: PresentadorInscripcionVista

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_inscripcion)
        tvMatricula = findViewById(R.id.tvMatricula)
        tvNombre = findViewById(R.id.tvNombre)
        tvCarrera = findViewById(R.id.tvCarrera)
        tvPromedio = findViewById(R.id.tvPromedio)
        tvColegiatura = findViewById(R.id.tvColegiatura)

        presentador = PresentadorInscripcionVista(this)

        val matricula = intent.getStringExtra("matricula") ?: "No disponible"
        val nombre = intent.getStringExtra("nombre") ?: "No disponible"
        val carrera = intent.getStringExtra("carrera") ?: "No disponible"
        val promedio = intent.getDoubleExtra("promedio", 0.0)

        presentador.procesarResumen(matricula, nombre, carrera, promedio)
    }

    override fun mostrarDatos(
        matricula: String,
        nombre: String,
        carrera: String,
        promedio: Double,
        colegiaturaFinal: Double
    ) {
        tvMatricula.text = "Matrícula: $matricula"
        tvNombre.text = "Nombre: $nombre"
        tvCarrera.text = "Carrera: $carrera"
        tvPromedio.text = "Promedio: ${String.format("%.2f", promedio)}"
        tvColegiatura.text = "Colegiatura final: $${String.format("%.2f", colegiaturaFinal)}"
    }
}

