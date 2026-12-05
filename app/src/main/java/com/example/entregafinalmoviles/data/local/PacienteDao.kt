package com.example.entregafinalmoviles.data.local

import androidx.room.*
import com.example.entregafinalmoviles.model.Paciente
import kotlinx.coroutines.flow.Flow

@Dao
interface PacienteDao {
    @Query("SELECT * FROM pacientes ORDER BY id DESC")
    fun obtenerTodos(): Flow<List<Paciente>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertar(paciente: Paciente)

    @Delete
    suspend fun eliminar(paciente: Paciente)
}