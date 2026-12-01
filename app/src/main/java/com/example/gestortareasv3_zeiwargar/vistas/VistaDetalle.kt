package com.example.gestortareasv3_zeiwargar.vistas

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.gestortareasv3_zeiwargar.R
import com.example.gestortareasv3_zeiwargar.datos.Tarea
import com.example.gestortareasv3_zeiwargar.logica.TareaViewModel

@Composable
fun VistaDetalle(
    viewModel : TareaViewModel
) {
    val tarea = viewModel.tareaSeleccionada!!

    Scaffold(
        topBar = { TopBarVistaDetalle(viewModel) },
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        Column(
            modifier = Modifier.padding(innerPadding)
        ) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp)
            ) {
                Column(
                    modifier = Modifier.padding(6.dp)
                ) {
                    Text(text = "Id: ${tarea.id}")
                    Text(text = tarea.nombre)
                    Text(text = tarea.tipo)
                    Text(text = tarea.descripcion)
                    Text(text = "Última revisión: ${tarea.dateUltimaVez}")
                    Text(text = "Días de reactivación: ${tarea.diasReactivacion}")
                    Text(text = "Próxima revisión: ${tarea.dateProximaVez}")
                    Text(text = tarea.estadoTarea)
                }
            }
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp)
                ) {
                    IconButton(
                        onClick = { },
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.baseline_check_box_24),
                            contentDescription = "Completada"
                        )
                    }
                    IconButton(
                        onClick = { },
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.outline_edit_note_24),
                            contentDescription = "Editar"
                        )
                    }
                    IconButton(
                        onClick = { },
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.outline_delete_24),
                            contentDescription = "Borrar"
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBarVistaDetalle(
    viewModel: TareaViewModel
) {
    TopAppBar(
        title = {
            Text(
                text = "Detalle de la Tarea",
                color = Color.Black
            )
        },
        actions = {
            if(!viewModel.pantallaAncha) {
                IconButton(
                    enabled = !viewModel.pantallaAncha,
                    onClick = {
                        viewModel.tareaSeleccionada = null
                    }
                ) {
                    Icon(
                        painter = painterResource(R.drawable.baseline_arrow_back_24),
                        contentDescription = "Ir al menú anterior"
                    )
                }
            }
        }
    )
}
