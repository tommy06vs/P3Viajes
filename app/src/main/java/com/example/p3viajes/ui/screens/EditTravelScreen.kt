package com.example.p3viajes.ui.screens

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.room.util.copy
import com.example.p3viajes.ui.viewmodels.TravelViewModel
import kotlinx.coroutines.delay


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditTravelScreen(
    navController: NavController,
    travelId: Int,
    vm: TravelViewModel = viewModel()
) {
    /*val context = LocalContext.current
    val travel by vm.selectedTravel.collectAsState()
    var isLoading by remember { mutableStateOf(true) }

    // Estados editables
    var name by remember { mutableStateOf("") }
    var country by remember { mutableStateOf("") }
    var username by remember { mutableStateOf("") }

    // 🔁 Cargar datos del viaje
    LaunchedEffect(travelId) {
        vm.fetchTravelById(travelId)
        delay(500) // pequeño delay para que la API responda
    }

    // 🧩 Cuando se recibe el viaje, actualizar los campos
    LaunchedEffect(travel) {
        travel?.let {
            name = it.name
            country = it.country
            username = it.username
            isLoading = false
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Editar viaje") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver")
                    }
                }
            )
        }
    ) { padding ->
        if (isLoading) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        } else {
            Column(
                modifier = Modifier
                    .padding(padding)
                    .padding(16.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Nombre del viaje") },
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = country,
                    onValueChange = { country = it },
                    label = { Text("País") },
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = username,
                    onValueChange = { username = it },
                    label = { Text("Usuario (solo lectura)") },
                    enabled = false, // 🔒 No editable
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(20.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Button(
                        onClick = {
                            if (name.isNotBlank() && country.isNotBlank()) {
                                val updated = travel!!.copy(
                                    name = name,
                                    country = country
                                )
                                vm.updateTravel(travelId, updated)
                                package com.example.p3viajes.ui.screens

                                // 🕓 Esperar antes de volver
                                LaunchedEffect(Unit) {
                                    delay(400)
                                    navController.previousBackStackEntry
                                        ?.savedStateHandle
                                        ?.set("update_success", true)
                                    navController.popBackStack()
                                }
                            } else {
                                Toast.makeText(context, "Completa los campos requeridos", Toast.LENGTH_SHORT).show()
                            }
                        }
                    ) {
                        Text("Guardar cambios")
                    }

                    OutlinedButton(
                        onClick = { navController.popBackStack() }
                    ) {
                        Text("Cancelar")
                    }
                }
            }
        }
    }*/
}



