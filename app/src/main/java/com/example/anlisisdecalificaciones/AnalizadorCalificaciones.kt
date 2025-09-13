package com.example.anlisisdecalificaciones

class AnalizadorCalificaciones {
    // Arreglo mutable para almacenar las calificaciones
    private val calificaciones = mutableListOf<Float>()

    // Función para agregar calificaciones
    fun agregarCalificacion(calificacion: Float) {
        calificaciones.add(calificacion)
    }

    // Calcula el promedio
    fun calcularPromedio(): Float {
        return if (calificaciones.isNotEmpty()) {
            calificaciones.average().toFloat()
        } else 0f
    }

    // Cuenta aprobadas (>=7)
    fun contarAprobadas(): Int {
        return calificaciones.count { it >= 7 }
    }

    // Cuenta reprobadas (<7)
    fun contarReprobadas(): Int {
        return calificaciones.count { it < 7 }
    }

    // Calificación más alta
    fun obtenerCalificacionMaxima(): Float? {
        return calificaciones.maxOrNull()
    }

    // Calificación más baja
    fun obtenerCalificacionMinima(): Float? {
        return calificaciones.minOrNull()
    }
}