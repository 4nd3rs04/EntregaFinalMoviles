package com.example.entregafinalmoviles.model

data class DatosSensor(
    val x: Float = 0f,
    val y: Float = 0f,
    val z: Float = 0f,
    val magnitud: Float = 0f,
    val estado: String = "Estable"
)