package com.example.p3viajes.remote.retrofit

import android.content.Context
import com.example.p3viajes.remote.api.ITravelRepository
import com.example.p3viajes.remote.modelo.Viaje


object ViajeRepository: ITravelRepository {
    override suspend fun getAllViajes(): Result<List<Viaje>> {
        return try {
            val res = RetrofitRepository.api.getViaje()
            Result.success(res)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun createViaje(viaje: Viaje): Result<Viaje> {
        return try {
            val res = RetrofitRepository.api.createViaje(viaje)
            Result.success(res)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun deleteViaje(id: Int): Result<Unit> {
        return try {
            RetrofitRepository.api.deleteViaje(id)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}