package com.example.p3viajes.ui.screens

import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.p3viajes.remote.modelo.Lugar
import com.example.p3viajes.ui.viewmodels.PlaceViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FormPlaceScreen(
    navController: NavController,
    tripId: Int,
    tripName: String,
    vm: PlaceViewModel = viewModel()
) {
    val context = LocalContext.current

    var name by remember { mutableStateOf("") }
    var city by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var imageUrl by remember { mutableStateOf("") }
    var directions by remember { mutableStateOf("") }
    var timeToSpend by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Nuevo lugar en $tripName") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Volver")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Nombre") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = city, onValueChange = { city = it }, label = { Text("Ciudad") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = description, onValueChange = { description = it }, label = { Text("Descripción") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = imageUrl, onValueChange = { imageUrl = it }, label = { Text("URL Imagen") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = directions, onValueChange = { directions = it }, label = { Text("Direcciones (cómo llegar)") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = timeToSpend, onValueChange = { timeToSpend = it }, label = { Text("Tiempo a pasar (ej: 4 horas)") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = price, onValueChange = { price = it }, label = { Text("Precio aproximado") }, modifier = Modifier.fillMaxWidth())

            Spacer(Modifier.height(20.dp))

            Button(
                onClick = {
                    if (name.isNotBlank() && city.isNotBlank()) {
                        val newPlace = Lugar(
                            name = name,
                            city = city,
                            description = description.ifBlank { null },
                            imageUrl = imageUrl.ifBlank { null },
                            directions = directions.ifBlank { null },
                            timeToSpend = timeToSpend.ifBlank { null },
                            price = price.ifBlank { null },
                            tripId = tripId,
                            createdAt = null,
                            updatedAt = null
                        )

                        vm.createPlace(newPlace, tripId)
                        Toast.makeText(context, "Lugar creado correctamente", Toast.LENGTH_SHORT).show()
                        navController.popBackStack()
                    } else {
                        Toast.makeText(context, "Completa al menos Nombre y Ciudad", Toast.LENGTH_SHORT).show()
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Guardar Lugar")
            }
        }
    }
}

