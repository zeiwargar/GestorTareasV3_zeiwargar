package com.example.gestortareasv3_zeiwargar.logica

import android.app.Application
import android.content.Context
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalConfiguration
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gestortareasv3_zeiwargar.datos.Tarea
import com.example.gestortareasv3_zeiwargar.datos.cargarListaTareasEjemplo
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.first


private val Context.configuracionDataStore by preferencesDataStore(name = "configuracion")
private val CLAVE_TEMA = stringPreferencesKey("tema")

class TareaViewModel(application: Application) : AndroidViewModel(application) {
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

    var pantallaAncha by mutableStateOf(false)

    var filtro by mutableStateOf("")

    @RequiresApi(Build.VERSION_CODES.O)
    fun iniciar(){
        cargarListaTareas()
        cargarTema()
        cargando = false
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun cargarListaTareas(){
        cargando = true
        listaTareas = cargarListaTareasEjemplo()
    }

    private fun cargarTema() {
        viewModelScope.launch {
            val preferencies = getApplication<Application>().configuracionDataStore.data.first()
            tema = preferencies[CLAVE_TEMA] ?: "SISTEMA"
        }
    }

    fun cambiarTema (nuevoTema: String) {
        tema = nuevoTema
        viewModelScope.launch {
            getApplication<Application>().configuracionDataStore.edit { preferencies ->
                preferencies[CLAVE_TEMA] = nuevoTema
            }
        }
    }

    fun cambiarFiltro(){
        if (filtro == ""){
            filtro = "COMPLETADAS"
        }else if (filtro == "COMPLETADAS"){
            filtro = "PENDIENTES"
        }else{
            filtro = ""
        }
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun filtrar(filtro: String){

        var listaFiltrada: List<Tarea>

        cargarListaTareas()
        this.filtro = filtro

        if (filtro.equals("COMPLETADAS")){
            listaFiltrada = listaTareas.filter { it.estadoTarea == "Completada" }
        }else if(filtro == "PENDIENTES"){
            listaFiltrada = listaTareas.filter { it.estadoTarea == "Pendiente" }
        }else{
            return
        }

        listaTareas = listaFiltrada
    }


}