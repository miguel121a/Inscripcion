package com.example.inscripcion.Vista

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.inscripcion.R

class Resultado : AppCompatActivity(){

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_resultado)

        val txtResultado: TextView = findViewById(R.id.txtResultado)

        val matricula = intent.getStringExtra("matricula")
        val nombre = intent.getStringExtra("nombre")
        val carrera = intent.getStringExtra("carrera")
        val promedio = intent.getDoubleExtra("promedio", 0.0)
        val monto = intent.getDoubleExtra("monto", 0.0)

        txtResultado.text = """
            Matrícula: $matricula
            Nombre: $nombre
            Carrera: $carrera
            Promedio: $promedio
            Monto a pagar: $${"%.2f".format(monto)}
        """.trimIndent()
    }
    }