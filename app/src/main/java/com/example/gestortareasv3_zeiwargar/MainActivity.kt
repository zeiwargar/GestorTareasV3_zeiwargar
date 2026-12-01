package com.example.gestortareasv3_zeiwargar

import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.gestortareasv3_zeiwargar.datos.Tarea
import com.example.gestortareasv3_zeiwargar.datos.cargarListaTareasEjemplo
import com.example.gestortareasv3_zeiwargar.logica.TareaViewModel
import com.example.gestortareasv3_zeiwargar.ui.theme.GestorTareasV3_zeiwargarTheme
import com.example.gestortareasv3_zeiwargar.vistas.VistaDetalle
import com.example.gestortareasv3_zeiwargar.vistas.VistaLista

class MainActivity : ComponentActivity() {
    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GestorTareasV3_zeiwargarTheme {
                GestorTareasApp()
            }
        }
    }
}


@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun GestorTareasApp(
    modifier: Modifier = Modifier
) {
    val viewModel : TareaViewModel = viewModel()

    LaunchedEffect(viewModel) {
        viewModel.iniciar()
    }

    if(viewModel.tareaSeleccionada != null) {
        VistaDetalle(viewModel)
    }else {
        VistaLista(viewModel)
    }

}