package com.example.p3viajes.remote.api

import com.example.p3viajes.remote.modelo.Lugar
import com.example.p3viajes.remote.modelo.Viaje
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface JSONPlaceHolderApi {

    @GET("api/trips")
    suspend fun getViaje(): List<Viaje>

    @GET("api/trips/{id}")
    suspend fun getTripsById(@Path("id") id: Int): Viaje

    @POST("api/trips")
    suspend fun createViaje(@Body viaje: Viaje): Viaje

    @PUT("api/trips/{id}")
    suspend fun updateViaje(@Path("id") id: Int, @Body viaje: Viaje): Viaje

    @DELETE("api/trips/{id}")
    suspend fun deleteViaje(@Path("id") id: Int)

    // PLACE******************************************************
    @GET("api/trips/{tripId}/places")
    suspend fun getPlacesByTrip(@Path("tripId") tripId: Int): List<Lugar>

    @POST("api/places")
    suspend fun createPlace(@Body place: Lugar): Lugar

    @DELETE("api/places/{id}")
    suspend fun deletePlace(@Path("id") id: Int): Response<Unit>

    @PUT("api/places/{id}")
    suspend fun updatePlace(@Path("id") id: Int, @Body place: Lugar): Lugar

    @GET("api/places/{id}")
    suspend fun getPlaceById(@Path("id") id: Int): Lugar
}