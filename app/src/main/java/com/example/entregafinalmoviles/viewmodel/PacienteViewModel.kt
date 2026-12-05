package com.example.entregafinalmoviles.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.entregafinalmoviles.data.local.AppDatabase
import com.example.entregafinalmoviles.model.Paciente
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class PacienteViewModel(application: Application) : AndroidViewModel(application) {
    private val dao = AppDatabase.getDatabase(application).pacienteDao()

    val pacientes: StateFlow<List<Paciente>> = dao.obtenerTodos()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun agregarPaciente(
        nombre: String,
        edad: Int,
        sexo: String,
        documento: String,
        telefono: String,
        estado: String
    ) {
        if (nombre.isBlank() || documento.isBlank()) return
        viewModelScope.launch {
            dao.insertar(
                Paciente(
                    nombre = nombre.trim(),
                    edad = edad,
                    sexo = sexo.trim(),
                    documento = documento.trim(),
                    telefono = telefono.trim(),
                    estado = estado.trim()
                )
            )
        }
    }

    fun eliminarPaciente(paciente: Paciente) {
        viewModelScope.launch {
            dao.eliminar(paciente)
        }
    }
}