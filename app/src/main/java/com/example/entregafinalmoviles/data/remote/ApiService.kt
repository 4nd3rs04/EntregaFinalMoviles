package com.example.entregafinalmoviles.data.remote

import com.example.entregafinalmoviles.model.Reporte
import retrofit2.http.GET

interface ApiService {
    @GET("posts")
    suspend fun obtenerReportes(): List<Reporte>
}
