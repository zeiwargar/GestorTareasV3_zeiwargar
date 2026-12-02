package com.example.gestortareasv3_zeiwargar

import android.net.http.HttpResponseCache.install
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.gestortareasv3_zeiwargar.datos.Tarea
import com.example.gestortareasv3_zeiwargar.logica.TareaViewModel
import com.example.gestortareasv3_zeiwargar.ui.theme.GestorTareasV3_zeiwargarTheme
import com.example.gestortareasv3_zeiwargar.vistas.DualPane
import com.example.gestortareasv3_zeiwargar.vistas.VistaConfiguracion
import com.example.gestortareasv3_zeiwargar.vistas.VistaDetalle
import com.example.gestortareasv3_zeiwargar.vistas.VistaLista
import com.example.gestortareasv3_zeiwargar.vistas.VistaMenuPrincipal
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.postgrest.from
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


val supabase = createSupabaseClient(
    supabaseUrl = "https://bpdndonhjiysxlpjbtcc.supabase.co",
    supabaseKey = "sb_publishable_9msJK9NlSLa_Cm8NgV6b-w_ZDlutFXZ"
) {
    install(Postgrest)
}

class MainActivity : ComponentActivity() {
    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GestorTareasV3_zeiwargarTheme {
//                InstrumentsList() //testeo supabase
                GestorTareasApp()
            }
        }
    }
}

//para testeo supabase
@Composable
fun InstrumentsList() {
    var instruments by remember { mutableStateOf<List<Tarea>>(listOf()) }
    var error by remember { mutableStateOf<String?>(null) }
    LaunchedEffect(Unit) {
        withContext(Dispatchers.IO) {
            try {
                instruments = supabase.from("lista_tareas_v3")
                    .select().decodeList<Tarea>()
            } catch (e: Exception) {
                error = e.message
            }
        }
    }
    if (error != null) {
        Text(
            "Error loading instruments: $error",
            modifier = Modifier.padding(8.dp),
        )
        return
    }
    LazyColumn {
        items(
            instruments,
            key = { instrument -> instrument.id },
        ) { instrument ->
            Text(
                instrument.nombre,
                modifier = Modifier.padding(8.dp),
            )
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun GestorTareasApp() {

    val viewModel: TareaViewModel = viewModel()

    val isPantallaAncha = LocalConfiguration.current.screenWidthDp >= 600

    viewModel.pantallaAncha = isPantallaAncha

    val temaOscuro = when (viewModel.tema) {
        "CLAR" -> false
        "FOSC" -> true
        else -> isSystemInDarkTheme()
    }
    val gamaColores = if (temaOscuro) darkColorScheme() else lightColorScheme()

    if (!viewModel.cargando) {
//    LaunchedEffect(viewModel) {
        viewModel.iniciar()
//    }
    }

    MaterialTheme(colorScheme = gamaColores) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            when (viewModel.pantallaSeleccionada) {

                "" -> VistaMenuPrincipal(viewModel)

                "Lista" ->
                    if (viewModel.pantallaAncha) {
                        DualPane(viewModel)
                    }else if (viewModel.tareaSeleccionada != null) {
                        VistaDetalle(viewModel)
                    }else {
                        VistaLista(viewModel)
                    }

                "Configuración" -> VistaConfiguracion(viewModel)
            }
        }
    }
}

