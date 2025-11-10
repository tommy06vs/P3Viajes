package com.example.p3viajes.remote.api

import com.example.p3viajes.remote.modelo.Viaje

interface ITravelRepository {
    suspend fun getAllViajes(): Result<List<Viaje>>
    suspend fun createViaje(viaje: Viaje): Result<Viaje>
    suspend fun deleteViaje(id: Int): Result<Unit>
}