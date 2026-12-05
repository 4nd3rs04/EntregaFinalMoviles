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

    fun agregarPaciente(nombre: String, edad: Int, diagnostico: String) {
        if (nombre.isBlank() || diagnostico.isBlank()) return
        viewModelScope.launch {
            dao.insertar(Paciente(nombre = nombre.trim(), edad = edad, diagnostico = diagnostico.trim()))
        }
    }

    fun eliminarPaciente(paciente: Paciente) {
        viewModelScope.launch {
            dao.eliminar(paciente)
        }
    }
}