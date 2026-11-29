package com.example.gestortareasv3_zeiwargar.datos

import java.time.LocalDate

data class Tarea(
    val id: Int,
    val nombre: String,
    val tipo: String,
    val descripcion: String,
    val dateUltimaVez: LocalDate,
    val diasReactivacion: Int,
    val dateProximaVez: LocalDate,
    val estadoTarea: String,
    val imagen: String
)