package com.example.gestortareasv3_zeiwargar.datos

import kotlinx.serialization.Serializable
//import java.time.LocalDate  // Este import de LocalDate no es soportado al serializar sin un parseo intermedio
import kotlinx.datetime.LocalDate //este import de LocalDate permite trabajar con BBDD sin parsear el tipo de dato
import kotlinx.serialization.SerialName


@Serializable
data class Tarea(
    val id: Int,
    val nombre: String,
    val tipo: String,
    val descripcion: String,
    @SerialName("date_ultima_vez") //su puta madre, 2 horas con esta mierda
    val dateUltimaVez: LocalDate,
    @SerialName("dias_reactivacion")
    val diasReactivacion: Int,
    @SerialName("date_proxima_vez")
    val dateProximaVez: LocalDate,
    @SerialName("estado_tarea")
    val estadoTarea: String,
    val imagen: String
)