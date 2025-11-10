package com.example.p3viajes.remote.modelo

import com.google.gson.annotations.SerializedName

data class Lugar(
    val id: Int? = null,
    val name: String,
    val city: String,
    val description: String?,
    @SerializedName("trip_id")
    val tripId: Int,
    @SerializedName("image_url")
    val imageUrl: String?,
    val directions: String?,
    @SerializedName("time_to_spend")
    val timeToSpend: String?,
    val price: String?,
    @SerializedName("updated_at")
    val updatedAt: String?,
    @SerializedName("created_at")
    val createdAt: String?
)
