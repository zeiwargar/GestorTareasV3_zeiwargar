package com.example.gestortareasv3_zeiwargar.vistas

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import com.example.gestortareasv3_zeiwargar.R
import com.example.gestortareasv3_zeiwargar.logica.TareaViewModel

@Composable
fun DualPane(
    viewModel: TareaViewModel
) {
    viewModel.tareaSeleccionada = viewModel.listaTareas.first()

    Scaffold(
        topBar = { TopBarDualPane(viewModel) },
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        Column(
            modifier = Modifier.padding(innerPadding)
        ) {
            Row(
                modifier = Modifier.fillMaxSize()
            ) {
                Column(
                    modifier = Modifier.weight(2f)
                ) {
                    VistaLista(viewModel)
                }
                VerticalDivider()
                Column(
                    modifier = Modifier.weight(3f)
                ) {
                    VistaDetalle(viewModel)
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBarDualPane(
    viewModel: TareaViewModel
){
    TopAppBar(
        title = {
            Text(
                text = "Gestion de Tareas Doble",
                color = Color.Black)
        },
        actions = {
            IconButton(
                onClick = {
                    viewModel.pantallaSeleccionada = ""
                }
            ) {
                Icon(
                    painter = painterResource(R.drawable.baseline_arrow_back_24),
                    contentDescription = "Ir al menú anterior"
                )
            }
        }
    )
}