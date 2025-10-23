package com.example.inscripciones

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.inscripciones.Contrato.ContratoInscripcion


class MainActivity : AppCompatActivity() {

    private lateinit var etMatricula: EditText
    private lateinit var etNombre: EditText
    private lateinit var etPromedio: EditText
    private lateinit var spCarrera: Spinner
    private lateinit var btnEnviar: Button
    private lateinit var tvMontoBase: TextView
    private val carreras = arrayOf(
        "Ingeniería en Desarrollo De Software",
        "Ingenieria en Agrobiotecnologia",
        "Ingenieria En Procesos Alimenticios",
        "Ingenieria En Mecatronica",
        "Ingenieria En Metal Mecanica",
        "Ingenieria Civil",
        "Lic. En Gestion De Negocios y Proyectos",
        "Lic. Innovacion De Negocios Y mercadotecnia",
        "Lic. En Gastronomia",
        "Licenciatura En Contaduria",
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        etMatricula = findViewById(R.id.etMatricula)
        etNombre = findViewById(R.id.etNombre)
        etPromedio = findViewById(R.id.etPromedio)
        spCarrera = findViewById(R.id.spCarrera)
        btnEnviar = findViewById(R.id.btnEnviar)
        tvMontoBase = findViewById(R.id.tvMontoBase)
        // Mostrar monto base
        tvMontoBase.text = "Monto base de colegiatura: $1500.00"


        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, carreras)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spCarrera.adapter = adapter


        btnEnviar.setOnClickListener {
            val nombre = etNombre.text.toString()
            val carrera = spCarrera.selectedItem.toString()
            val promedio = etPromedio.text.toString().toDoubleOrNull()

            if (etMatricula.text.isBlank() || nombre.isBlank() || promedio == null) {
                Toast.makeText(this, "Completa todos los campos correctamente", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val intent = Intent(this, com.example.inscripciones.Vistas.InscripcionActivity::class.java)
            intent.putExtra("matricula", etMatricula.text.toString())
            intent.putExtra("nombre", nombre)
            intent.putExtra("carrera", carrera)
            intent.putExtra("promedio", promedio)
            startActivity(intent)
        }
    }
}



