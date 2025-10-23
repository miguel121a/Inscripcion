package com.example.inscripcion.Modelo

import com.example.inscripcion.Contrato.ContratoAlumno

class ModeloAlumno : ContratoAlumno.Modelo {

    var pagoBase = 1500.0

    override fun calcularMonto(promedio: Double): Double {
        val descuento = when{
            promedio>= 9.5 -> 0.40
            promedio>= 8.5 -> 0.20
            else -> 0.0
        }
        return pagoBase - (pagoBase*descuento)
    }

}