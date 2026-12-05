package com.example.entregafinalmoviles.viewmodel

import androidx.lifecycle.ViewModel
import com.example.entregafinalmoviles.model.DatosSensor
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlin.math.sqrt

class SensorViewModel : ViewModel() {

    private val _datosSensor = MutableStateFlow(DatosSensor())
    val datosSensor: StateFlow<DatosSensor> = _datosSensor.asStateFlow()

    fun actualizarLectura(x: Float, y: Float, z: Float) {
        val magnitud = sqrt(x * x + y * y + z * z)
        val estado = when {
            magnitud > 15f -> "Movimiento brusco"
            magnitud > 11.5f -> "En movimiento"
            else -> "Estable"
        }

        _datosSensor.value = DatosSensor(
            x = x,
            y = y,
            z = z,
            magnitud = magnitud,
            estado = estado
        )
    }
}