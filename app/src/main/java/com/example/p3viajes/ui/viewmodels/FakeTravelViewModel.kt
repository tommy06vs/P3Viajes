package com.example.p3viajes.ui.viewmodels

import com.example.p3viajes.remote.modelo.Viaje

class FakeTravelViewModel: TravelViewModel() {
    init {
        _travelList.value = listOf(
            Viaje(1,"Ida a Disney", "Pepito", "Estados Unidos", "2025-10-15T01:02:40.000000Z", "2025-10-15T01:02:40.000000Z"),
            Viaje(2,"Las Vegas", "Pepito", "Estados Unidos", "2025-10-15T01:02:40.000000Z", "2025-10-15T01:02:40.000000Z"),
            Viaje(3,"Viaje Test", "Pepito", "Bolivia", "2025-10-15T01:02:40.000000Z", "2025-10-15T01:02:40.000000Z"),
            Viaje(4,"Juente Cataluña", "Pepito", "España", "2025-10-15T01:02:40.000000Z", "2025-10-15T01:02:40.000000Z"),
            Viaje(5,"Barcelona", "Pepito", "España", "2025-10-15T01:02:40.000000Z", "2025-10-15T01:02:40.000000Z"),
            Viaje(6,"La plaza24", "Pepito", "Bolivia", "2025-10-15T01:02:40.000000Z", "2025-10-15T01:02:40.000000Z")
        )
    }
}