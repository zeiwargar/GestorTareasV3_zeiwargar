package com.example.gestortareasv3_zeiwargar.vistas

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.gestortareasv3_zeiwargar.logica.TareaViewModel

@Composable
fun VistaMenuPrincipal(
    viewModel: TareaViewModel
) {
    Scaffold(
        topBar = { },
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally

        ) {
            CardMenu("Lista", viewModel)
            CardMenu("Configuración", viewModel)
        }
    }
}

@Composable
fun CardMenu(
    opcionMenu: String,
    viewModel: TareaViewModel
){
    ElevatedCard(
        modifier = Modifier
            .padding(12.dp)
            .fillMaxWidth()
            .clickable(onClick = {
                viewModel.pantallaSeleccionada = opcionMenu
            })
    ) {
        Text(
            text = opcionMenu,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp)
        )
    }
}