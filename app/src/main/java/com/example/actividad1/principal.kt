package com.example.actividad1

fun main(){

    var analizador = AnalizadorCalificaciones();

    analizador.agregarCalificacion();

    println("El promedio de las calificaciones es: ${analizador.calcularPromedio()}");
    println("Las materias aprobadas son: ${analizador.contarAprobadas()}");
    println("Las materias reprobadas son: ${analizador.contarReprobadas()}");
    println("La calificacion maxima es: ${analizador.obtenerCalificacionMaxima()}");
    println("La calificacion minima es: ${analizador.obtenerCalificacionMinima()}");

}