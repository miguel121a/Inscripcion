package com.example.inscripcion.Presentador

import com.example.inscripcion.Contrato.ContratoAlumno
import com.example.inscripcion.Modelo.ModeloAlumno

class AlumnoPresenter (private val vista: ContratoAlumno.Vista) : ContratoAlumno.Presenter {

    private val modelo = ModeloAlumno()

    override fun procesarInscripcion(
        matricula: String,
        nombre: String,
        carrera: String,
        promedio: String
    ) {
        if (matricula.isEmpty() || nombre.isEmpty() || carrera.isEmpty() || promedio.isEmpty()) {
            vista.mostrarError("Completa todos los campos.")
            return
        }

        val promedioNum = promedio.toDoubleOrNull()
        if (promedioNum == null || promedioNum < 0 || promedioNum > 10) {
            vista.mostrarError("Promedio inválido. Debe estar entre 0 y 10.")
            return
        }

        val monto = modelo.calcularMonto(promedioNum)
        vista.mostrarResultado(matricula, nombre, carrera, promedioNum, monto)
    }
}