package com.iessanalberto.dam2.loginv1.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.iessanalberto.dam2.loginv1.viewmodels.MenuViewModel

@Composable
fun MenuScreen(
    navController: NavController
){
    Scaffold() {
        innerpadding -> MenuBodyContent(modifier = Modifier.padding(paddingValues = innerpadding))
    }

}

@Composable
fun MenuBodyContent(modifier: Modifier) {

    val menuViewModel: MenuViewModel = viewModel()
    val menuState by menuViewModel.menuState.collectAsState()

    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        OutlinedTextField(
            value = menuState.nombre,
            onValueChange = {menuViewModel.onNombreChanged(nombre = it)},
            label = {Text(text = "Introduce nombre")}
        )
        Spacer(modifier = Modifier.height(30.dp))

        if (menuState.isLoading){
            CircularProgressIndicator(modifier = Modifier.size(200.dp))
        } else {
            Button(onClick = {menuViewModel.buscar()}) {
                Text(text = "Buscar")
            }
        }

        Spacer(modifier = Modifier.height(30.dp))
        Text(text = menuState.apellidos)
    }

}
