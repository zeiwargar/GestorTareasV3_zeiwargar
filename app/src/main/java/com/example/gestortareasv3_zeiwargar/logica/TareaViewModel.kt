package com.example.gestortareasv3_zeiwargar.logica

import android.app.Application
import android.content.Context
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.dp
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gestortareasv3_zeiwargar.datos.Tarea
import com.example.gestortareasv3_zeiwargar.datos.cargarListaTareasEjemplo
import com.example.gestortareasv3_zeiwargar.supabase
import io.github.jan.supabase.postgrest.from
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.withContext


private val Context.configuracionDataStore by preferencesDataStore(name = "configuracion")
private val CLAVE_TEMA = stringPreferencesKey("tema")

class TareaViewModel(application: Application) : AndroidViewModel(application) {
    var cargando by mutableStateOf(false)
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

    fun iniciar() {
        viewModelScope.launch {
            cargarListaTareas()
            cargarTema()
            cargando = false
        }
    }

    private fun cargarTema() {
        viewModelScope.launch {
            val preferencies = getApplication<Application>().configuracionDataStore.data.first()
            tema = preferencies[CLAVE_TEMA] ?: "SISTEMA"
        }
    }

    fun cambiarTema(nuevoTema: String) {
        tema = nuevoTema
        viewModelScope.launch {
            getApplication<Application>().configuracionDataStore.edit { preferencies ->
                preferencies[CLAVE_TEMA] = nuevoTema
            }
        }
    }

    fun cambiarFiltro() {
        if (filtro == "") {
            filtro = "COMPLETADAS"
        } else if (filtro == "COMPLETADAS") {
            filtro = "PENDIENTES"
        } else {
            filtro = ""
        }
    }

    fun filtrar(filtro: String) {


            var listaFiltrada: List<Tarea>

            cargarListaTareas()
            this.filtro = filtro

            if (filtro.equals("COMPLETADAS")) {
                listaFiltrada = listaTareas.filter { it.estadoTarea == "Completada" }
            } else if (filtro == "PENDIENTES") {
                listaFiltrada = listaTareas.filter { it.estadoTarea == "Pendiente" }
            } else {
                listaFiltrada = listaTareas
            }

            listaTareas = listaFiltrada

    }

    fun cargarListaTareas() {

        cargando = true

        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                try {
                    listaTareas = supabase.from("lista_tareas_v3")
                        .select().decodeList<Tarea>()
                } catch (e: Exception) {
                    mensajeError = e.message
                }
            }
        }

        cargando = false

    }

}