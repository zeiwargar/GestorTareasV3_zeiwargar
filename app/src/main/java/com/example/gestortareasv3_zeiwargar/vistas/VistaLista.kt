package com.example.gestortareasv3_zeiwargar.vistas

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.gestortareasv3_zeiwargar.R
import com.example.gestortareasv3_zeiwargar.datos.Tarea
import org.jetbrains.annotations.Async

@Composable
fun VistaLista(
    listaTareas: List<Tarea>
){
    TopBarVistaLista()

    LazyColumn(
        modifier = Modifier.fillMaxSize()
    ) {
        items(listaTareas, key = { it.id }) { tarea ->
            cardTarea(tarea)
    }
}
}

@Composable
fun cardTarea(
    tarea: Tarea
){
    ElevatedCard(
        modifier = Modifier.fillMaxWidth().clickable(onClick = {})
    ){
        Row(
        ) {
            AsyncImage(
                model = tarea.imagen,
                contentDescription = tarea.nombre,
                placeholder = painterResource(R.drawable.baseline_image_24),
                error = painterResource(R.drawable.baseline_broken_image_24),
                modifier = Modifier.fillMaxWidth(0.25f).aspectRatio(0.7f),
                contentScale = ContentScale.Crop
            )
            Spacer(modifier = Modifier.width(6.dp))
            Column() {
                Text(text = tarea.nombre)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBarVistaLista(

) {
    TopAppBar(
        title = {
            Text(
                text = "Lista de Tareas",
                color = Color.Black)
        },
        actions = {
            IconButton(
                onClick = {}
            ) {
                Icon(
                    painter = painterResource(R.drawable.baseline_arrow_back_24),
                    contentDescription = "Ir al menú anterior"
                )
            }
        }
    )
}
