package com.example.entregafinalmoviles.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.entregafinalmoviles.data.remote.RetrofitClient
import com.example.entregafinalmoviles.model.Reporte
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface ReportesUiState {
    data object Cargando : ReportesUiState
    data class Exito(val reportes: List<Reporte>) : ReportesUiState
    data class Error(val mensaje: String) : ReportesUiState
}

class ReporteViewModel : ViewModel() {

    private val _uiState = MutableStateFlow<ReportesUiState>(ReportesUiState.Cargando)
    val uiState: StateFlow<ReportesUiState> = _uiState.asStateFlow()

    init {
        cargarReportes()
    }

    fun cargarReportes() {
        viewModelScope.launch {
            _uiState.value = ReportesUiState.Cargando
            try {
                val lista = RetrofitClient.apiService.obtenerReportes().take(15)
                _uiState.value = ReportesUiState.Exito(lista)
            } catch (e: Exception) {
                _uiState.value = ReportesUiState.Error(
                    e.localizedMessage ?: "Error al conectar con el servidor"
                )
            }
        }
    }
}