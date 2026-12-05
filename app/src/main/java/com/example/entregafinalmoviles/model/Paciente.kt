package com.example.entregafinalmoviles.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "pacientes")
data class Paciente(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val nombre: String,
    val edad: Int,
    val sexo: String,
    val documento: String,
    val telefono: String,
    val estado: String
)
