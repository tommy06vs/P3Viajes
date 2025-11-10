package com.example.p3viajes.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.p3viajes.remote.modelo.Viaje
import com.example.p3viajes.remote.retrofit.ViajeRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch


open class TravelViewModel : ViewModel(){
    private val repository = ViajeRepository

    val _travelList = MutableStateFlow<List<Viaje>>(emptyList())
    val travelList = _travelList.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error = _error.asStateFlow()

    fun fetchTravels() = viewModelScope.launch {
        val res = repository.getAllViajes()
        res.fold(
            onSuccess = { list ->
                _travelList.value = list
            },
            onFailure = { e ->
                _error.value = e.message
            }
        )
    }

    fun fetchUserTravels(user: String) = viewModelScope.launch {
        val res = repository.getAllViajes()
        res.fold(
            onSuccess = { list ->
                _travelList.value = list.filter { it.username.equals(user, ignoreCase = true) }
            },
            onFailure = { e ->
                _error.value = e.message
            }
        )
    }

    fun addTravel(newTravel: Viaje) {
        val currentList = _travelList.value.toMutableList()
        currentList.add(newTravel)
        _travelList.value = currentList
    }

    fun createViaje(v: Viaje) = viewModelScope.launch {
        try {
            repository.createViaje(v)//response.isSuccessful
                fetchTravels()

        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun deleteViaje(id: Int) = viewModelScope.launch {
        val res = repository.deleteViaje(id)
        fetchTravels()
    }
}