package com.example.p3viajes.remote.modelo

import com.google.gson.annotations.SerializedName
import java.io.Serializable


data class Viaje(
    val id: Int? = null,
    val name: String,
    val username: String,
    val country: String,
    @SerializedName("created_at")
    val createdAt: String? = null,
    @SerializedName("updated_at")
    val updatedAt: String? = null,
): Serializable
