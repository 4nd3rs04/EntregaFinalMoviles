package com.example.entregafinalmoviles.view

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.entregafinalmoviles.viewmodel.SensorViewModel

@Composable
fun SensoresScreen(
    viewModel: SensorViewModel = remember { SensorViewModel() }
) {
    val context = LocalContext.current
    val datos by viewModel.datosSensor.collectAsState()
    var sensorDisponible by remember { mutableStateOf(true) }

    DisposableEffect(context) {
        val sensorManager = context.getSystemService(Context.SENSOR_SERVICE) as SensorManager
        val acelerometro = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)

        if (acelerometro == null) {
            sensorDisponible = false
            onDispose { }
        } else {
            val listener = object : SensorEventListener {
                override fun onSensorChanged(event: SensorEvent?) {
                    event?.let {
                        viewModel.actualizarLectura(it.values[0], it.values[1], it.values[2])
                    }
                }

                override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}
            }

            sensorManager.registerListener(listener, acelerometro, SensorManager.SENSOR_DELAY_UI)

            onDispose {
                sensorManager.unregisterListener(listener)
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Monitor de Acelerómetro",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )

        if (!sensorDisponible) {
            Text(
                text = "Este dispositivo no cuenta con acelerómetro.",
                color = MaterialTheme.colorScheme.error
            )
        } else {
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "Estado: ${datos.estado}",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                    HorizontalDivider()
                    Text(text = "Eje X: ${"%.2f".format(datos.x)} m/s²")
                    Text(text = "Eje Y: ${"%.2f".format(datos.y)} m/s²")
                    Text(text = "Eje Z: ${"%.2f".format(datos.z)} m/s²")
                    Text(
                        text = "Magnitud total: ${"%.2f".format(datos.magnitud)} m/s²",
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }
    }
}