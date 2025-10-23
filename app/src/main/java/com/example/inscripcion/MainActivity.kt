package com.example.inscripcion

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.inscripcion.Contrato.ContratoAlumno

class MainActivity : AppCompatActivity(), ContratoAlumno.Vista {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    override fun mostrarResultado(
        matricula: String,
        nombre: String,
        carrera: String,
        promedio: Double,
        monto: Double
    ) {
        TODO("Not yet implemented")
    }

    override fun mostrarError(mensaje: String) {
        TODO("Not yet implemented")
    }
}