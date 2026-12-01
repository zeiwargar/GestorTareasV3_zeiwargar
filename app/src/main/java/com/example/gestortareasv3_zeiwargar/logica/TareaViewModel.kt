package com.example.gestortareasv3_zeiwargar.logica

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.gestortareasv3_zeiwargar.datos.Tarea
import com.example.gestortareasv3_zeiwargar.datos.cargarListaTareasEjemplo

class TareaViewModel : ViewModel(){
    var cargando by mutableStateOf(true)
        private set
    var mensajeError by mutableStateOf<String?>(null)
        private set
    var listaTareas by mutableStateOf(emptyList<Tarea>())
        private set
    var tareaSeleccionada by mutableStateOf<Tarea?>(null)

    var pantallaSeleccionada by mutableStateOf("")

    var tema by mutableStateOf("SISTEMA")
        private set

    @RequiresApi(Build.VERSION_CODES.O)
    fun iniciar(){
        cargarListaTareas()
        cargando = false
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun cargarListaTareas(){
        cargando = true
        listaTareas = cargarListaTareasEjemplo()
    }

    fun canviarTema(nouTema: String) {
        tema = nouTema
    }
}