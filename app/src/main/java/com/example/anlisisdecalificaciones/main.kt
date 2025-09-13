package com.example.anlisisdecalificaciones

fun main() {
    val analizador = AnalizadorCalificaciones()

    println("=== Ingreso de Calificaciones ===")
    for (i in 1..7) {
        print("Ingresa la calificación #$i: ")
        val calificacion = readln().toFloat()
        analizador.agregarCalificacion(calificacion)
    }

    println("\n=== Resultados del Análisis ===")
    println("Promedio final: ${analizador.calcularPromedio()}")
    println("Materias aprobadas: ${analizador.contarAprobadas()}")
    println("Materias reprobadas: ${analizador.contarReprobadas()}")
    println("Calificación más alta: ${analizador.obtenerCalificacionMaxima()}")
    println("Calificación más baja: ${analizador.obtenerCalificacionMinima()}")
}
