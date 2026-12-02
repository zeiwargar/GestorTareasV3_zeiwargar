package com.example.gestortareasv3_zeiwargar.datos

import kotlinx.serialization.Serializable
//import java.time.LocalDate  // Este import de LocalDate no es soportado al serializar sin un parseo intermedio
import kotlinx.datetime.LocalDate //este import de LocalDate permite trabajar con BBDD sin parsear el tipo de dato


@Serializable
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