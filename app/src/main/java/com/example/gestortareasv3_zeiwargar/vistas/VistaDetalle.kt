package com.example.gestortareasv3_zeiwargar.vistas

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import com.example.gestortareasv3_zeiwargar.R
import com.example.gestortareasv3_zeiwargar.datos.Tarea

@Composable
fun vistaDetalle(
    tarea: Tarea
){
    TopBarVistaDetalle()

    Column(
        modifier = Modifier.fillMaxSize()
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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBarVistaDetalle(
){
    TopAppBar(
        title = {
            Text(
                text = "Detalle de la Tarea",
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