package com.example.p3viajes.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.p3viajes.remote.modelo.Lugar
import com.example.p3viajes.remote.retrofit.LugarRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class PlaceViewModel : ViewModel() {
    private val repository = LugarRepository

    private val _places = MutableStateFlow<List<Lugar>>(emptyList())
    val places = _places.asStateFlow()

    private val _selectPlace = MutableStateFlow<Lugar?>(null)
    val selectPlace = _selectPlace.asStateFlow()
    private val _error = MutableStateFlow<String?>(null)
    val error = _error.asStateFlow()

    fun fetchPlaces(tripId: Int) = viewModelScope.launch {
        val res = repository.getPlacesByTrip(tripId)
        res.fold(
            onSuccess = { list -> _places.value = list },
            onFailure = { e -> _error.value = e.message }
        )
    }

    fun fetchPlaceById(id: Int) = viewModelScope.launch {
        try {
            val response = LugarRepository.getPlaceById(id)
            _selectPlace.value = response
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun createPlace(p: Lugar, tripId: Int) = viewModelScope.launch {
        LugarRepository.createPlace(p)
        fetchPlaces(tripId)
    }

    fun deletePlace(id: Int, tripId: Int) = viewModelScope.launch {
        LugarRepository.deletePlace(id)
        fetchPlaces(tripId)
    }

    fun updatePlace(id: Int, p: Lugar, tripId: Int) = viewModelScope.launch {
        LugarRepository.updatePlace(id, p)
        fetchPlaces(tripId)
    }
}