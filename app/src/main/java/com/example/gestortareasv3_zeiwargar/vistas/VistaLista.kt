package com.example.gestortareasv3_zeiwargar.vistas

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.snapping.SnapPosition
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.gestortareasv3_zeiwargar.GestorTareasApp
import com.example.gestortareasv3_zeiwargar.R
import com.example.gestortareasv3_zeiwargar.datos.Tarea
import com.example.gestortareasv3_zeiwargar.logica.TareaViewModel
import org.jetbrains.annotations.Async

@Composable
fun VistaLista(
    viewModel: TareaViewModel
) {
    Scaffold(
        topBar = { TopBarVistaLista(viewModel) },
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->

        if (viewModel.cargando){
            Box(
                modifier = Modifier
                    .fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text("Cargando")
            }
        }else {

            Column(
                modifier = Modifier.padding(innerPadding)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(6.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Filtrar",
                        maxLines = 1
                    )
                    IconButton(
                        onClick = {
                            viewModel.cambiarFiltro()
                            viewModel.filtrar(viewModel.filtro)
                        }
                    ) {
                        Icon(
                            modifier = Modifier.fillMaxSize(),
                            painter = painterResource(
                                if (viewModel.filtro == "PENDIENTES") {
                                    R.drawable.baseline_check_box_outline_blank_24
                                } else if (viewModel.filtro == "COMPLETADAS") {
                                    R.drawable.baseline_check_box_24
                                } else {
                                    R.drawable.baseline_indeterminate_check_box_24
                                }
                            ),
                            contentDescription = "Check estado de tarea"
                        )
                    }

                }
                LazyColumn(
                    modifier = Modifier.fillMaxSize()
                ) {
                    items(viewModel.listaTareas, key = { it.id }) { tarea ->
                        CardTarea(tarea, viewModel)
                    }
                }
            }
        }
    }
}

@Composable
fun CardTarea(
    tarea: Tarea,
    viewModel: TareaViewModel
){
    ElevatedCard(
        modifier = Modifier
            .padding(5.dp)
            .fillMaxWidth()
            .clickable(onClick = {
                viewModel.tareaSeleccionada = tarea
            })
    ){
        Row(
        ) {
            AsyncImage(
                model = tarea.imagen,
                contentDescription = tarea.nombre,
                placeholder = painterResource(R.drawable.baseline_image_24),
                error = painterResource(R.drawable.baseline_broken_image_24),
                modifier = Modifier.fillMaxWidth(0.1f).aspectRatio(0.9f),
                contentScale = ContentScale.Crop
            )
            Spacer(modifier = Modifier.width(10.dp))
            Column(
                modifier = Modifier.fillMaxSize(),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.weight(4f),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        Text(
                            text = tarea.nombre,
                            maxLines = 1
                        )
                    }

                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        Icon(
                            modifier = Modifier.fillMaxSize(),
                            painter = painterResource(
                                if (tarea.estadoTarea == "Pendiente") {
                                    R.drawable.baseline_check_box_outline_blank_24
                                }else if(tarea.estadoTarea == "Completada"){
                                    R.drawable.baseline_check_box_24
                                }else {
                                    R.drawable.baseline_indeterminate_check_box_24
                                }
                            ),
                            contentDescription = "Check estado de tarea"
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBarVistaLista(
    viewModel: TareaViewModel
){
    TopAppBar(
        title = {
            Text(
                text = "Lista de Tareas",
                color = Color.Black)
        },
        actions = {
            IconButton(
                enabled = !viewModel.cargando,
                onClick = {
                    viewModel.cargarListaTareas()
                }
            ) {
                Icon(
                    painter = painterResource(R.drawable.baseline_refresh_24),
                    contentDescription = "Recargar lista"
                )
            }


            if(!viewModel.pantallaAncha) {
                IconButton(
                    enabled = !viewModel.pantallaAncha,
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
        }
    )
}
