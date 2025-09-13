package com.example.actividad1

class AnalizadorCalificaciones {

    private var almacenarCal = mutableListOf<Float>();

    fun agregarCalificacion() {
        for (i in 1..7) {
            println("Ingresa la calificacion $i ");
            val cal = readln().toFloat();
            almacenarCal.add(cal);
        }
    }

    fun calcularPromedio(): Float {
        var promedio: Float = 0f;
        if(almacenarCal.isNotEmpty()){
            promedio = almacenarCal.average().toFloat();
        }
        return promedio;
    }

    fun contarAprobadas(): Int{
        return almacenarCal.count{it >= 7}
    }

    fun contarReprobadas(): Int{
        return almacenarCal.count{it < 7}
    }

    fun obtenerCalificacionMaxima(): Float{
        return almacenarCal.maxOrNull() ?: 0f;
    }

    fun obtenerCalificacionMinima(): Float{
        return almacenarCal.minOrNull() ?: 0f;
    }
}

