package com.example.p3viajes.remote.retrofit

import com.example.p3viajes.remote.modelo.Lugar

object LugarRepository {
    suspend fun getPlacesByTrip(tripId: Int): Result<List<Lugar>> {
        return try {
            val res = RetrofitRepository.api.getPlacesByTrip(tripId)
            Result.success(res)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getPlaceById(id: Int): Lugar {
        return RetrofitRepository.api.getPlaceById(id)
    }

    suspend fun createPlace(place: Lugar): Result<Lugar> {
        return try {
            val res = RetrofitRepository.api.createPlace(place)
            Result.success(res)
        } catch (e: Exception) {
            Result.failure(e)
        }

    }

    suspend fun deletePlace(id: Int): Result<Unit> {
        return try {
            RetrofitRepository.api.deletePlace(id)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun updatePlace(id: Int, place: Lugar): Result<Lugar>{
        return try {
            Result.success(RetrofitRepository.api.updatePlace(id, place))
        }catch (e: Exception) {
            Result.failure(e)
        }
    }
}