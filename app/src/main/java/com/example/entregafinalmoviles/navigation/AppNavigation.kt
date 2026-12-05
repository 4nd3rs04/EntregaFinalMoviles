package com.example.entregafinalmoviles.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Cloud
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Sensors
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.entregafinalmoviles.view.SensoresScreen
import com.example.entregafinalmoviles.view.PacientesScreen
import com.example.entregafinalmoviles.view.ReportesScreen

sealed class Destino(val ruta: String, val titulo: String, val icono: ImageVector) {
    data object Sensores : Destino("sensores", "Sensores", Icons.Default.Sensors)
    data object Pacientes : Destino("pacientes", "Pacientes", Icons.Default.Person)
    data object Reportes : Destino("reportes", "Red", Icons.Default.Cloud)
}

val destinosBottomBar = listOf(Destino.Sensores, Destino.Pacientes, Destino.Reportes)

@Composable
fun AppNavigation(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Destino.Sensores.ruta,
        modifier = modifier
    ) {
        composable(Destino.Sensores.ruta) { SensoresScreen() }
        composable(Destino.Pacientes.ruta) {PacientesScreen() }
        composable(Destino.Reportes.ruta) { ReportesScreen() }
    }
}

@Composable
private fun PantallaTemporal(texto: String) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text(text = texto)
    }
}