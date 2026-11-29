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
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.gestortareasv3_zeiwargar.datos.Tarea
import com.example.gestortareasv3_zeiwargar.datos.cargarListaTareas
import com.example.gestortareasv3_zeiwargar.ui.theme.GestorTareasV3_zeiwargarTheme
import com.example.gestortareasv3_zeiwargar.vistas.VistaLista

class MainActivity : ComponentActivity() {
    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GestorTareasV3_zeiwargarTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    GestorTareasApp(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun GestorTareasApp(
    modifier: Modifier = Modifier
) {
    val listaTareas : List<Tarea> = cargarListaTareas()

    VistaLista(listaTareas)
}