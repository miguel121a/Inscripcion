package com.example.inscripcion.Vistas

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.inscripcion.Contrato.ContratoAlumno
import com.example.inscripcion.Presentador.AlumnoPresenter
import com.example.inscripcion.R
import com.example.inscripcion.Vista.Resultado

class Alumno : AppCompatActivity(), ContratoAlumno.Vista {

    private lateinit var presentador: ContratoAlumno.Presenter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val edtMatricula: EditText = findViewById(R.id.edtMatricula)
        val edtNombre: EditText = findViewById(R.id.edtNombre)
        val edtPromedio: EditText = findViewById(R.id.edtPromedio)
        val spinnerCarrera: Spinner = findViewById(R.id.spnCarrera)
        val btnInscribir: Button = findViewById(R.id.btnInscribir)


        val carreras = listOf("Ingeniería en Agrobiotecnologia", "Licenciatura en Grstión de Negocios y Proyecto",
            "Iingenieria en Procesos Alimentarios", "Ingenieria en Desarrollo y Gestión de Software", "Ingenieria en Mecatrónica",
            "Licenciatura en Innovación de Negocios y Mercadotecnia", "Licenciatura en Gastronomía", "Ingeniería en Metal Mecánica","Ingniería Civil",
            "Licenciatyra en Contaduría")
        spinnerCarrera.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, carreras)


        presentador = AlumnoPresenter(this)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        btnInscribir.setOnClickListener {
            val matricula = edtMatricula.text.toString()
            val nombre = edtNombre.text.toString()
            val promedio = edtPromedio.text.toString()
            val carrera = spinnerCarrera.selectedItem.toString()


            presentador.procesarInscripcion(matricula, nombre, carrera, promedio)
        }
    }

    override fun mostrarError(mensaje: String) {
        Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show()
    }

    override fun mostrarResultado(
        matricula: String,
        nombre: String,
        carrera: String,
        promedio: Double,
        monto: Double
    ) {
        val intent = Intent(this, Resultado::class.java)
        intent.putExtra("matricula", matricula)
        intent.putExtra("nombre", nombre)
        intent.putExtra("carrera", carrera)
        intent.putExtra("promedio", promedio)
        intent.putExtra("monto", monto)
        startActivity(intent)
    }
}
