package com.example.inscripcion.Contrato

interface ContratoAlumno {

    interface Modelo {
        fun calcularMonto (promedio: Double): Double
    }
    interface Vista{
        fun mostrarResultado(matricula: String, nombre: String, carrera: String, promedio: Double, monto: Double)
        fun mostrarError(mensaje: String)
    }
    interface Presenter {
        fun procesarInscripcion(matricula: String, nombre: String, carrera: String, promedio: String)
    }
}