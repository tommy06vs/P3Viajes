package com.example.p3viajes.ui.screens

import android.widget.Toast
import androidx.benchmark.traceprocessor.Row
import androidx.compose.foundation.Image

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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import coil3.compose.AsyncImage
import coil3.compose.rememberAsyncImagePainter
import com.example.p3viajes.R
import com.example.p3viajes.remote.modelo.Lugar
import com.example.p3viajes.remote.retrofit.SessionManager
import com.example.p3viajes.ui.viewmodels.PlaceViewModel
import kotlinx.coroutines.delay
import kotlin.let



@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailPlaceScreen(
    navController: NavController,
    placeId: Int,
    vm: PlaceViewModel = viewModel()
) {
    val context = LocalContext.current
    var isEditMode by remember { mutableStateOf(false) }
    val lugar by vm.selectPlace.collectAsState()
    var deleteSuccess by remember { mutableStateOf(false) }

    LaunchedEffect(placeId) {
        vm.fetchPlaceById(placeId)
    }

    if (deleteSuccess) {
        LaunchedEffect(Unit) {
            delay(400)
            navController.previousBackStackEntry
                ?.savedStateHandle
                ?.set("delete_success", true)
            navController.popBackStack()
        }
    }

    lugar?.let { place ->
        var name by remember { mutableStateOf(place.name) }
        var city by remember { mutableStateOf(place.city) }
        var description by remember { mutableStateOf(place.description ?: "") }
        var imageUrl by remember { mutableStateOf(place.imageUrl ?: "") }
        var directions by remember { mutableStateOf(place.directions ?: "") }
        var timeToSpend by remember { mutableStateOf(place.timeToSpend ?: "") }
        var price by remember { mutableStateOf(place.price ?: "") }

        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text(if (isEditMode) "Editar lugar" else place.name) },
                    navigationIcon = {
                        IconButton(onClick = { navController.popBackStack() }) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver")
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
                // 🖼 Imagen
                AsyncImage(
                    model = imageUrl.ifEmpty { place.imageUrl },
                    error = painterResource(R.drawable.t),
                    contentDescription = place.name,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(220.dp)
                        .clip(RoundedCornerShape(12.dp)),
                    contentScale = ContentScale.Crop
                )

                Spacer(modifier = Modifier.height(16.dp))

                if (isEditMode) {
                    // ✏ Campos editables
                    OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Nombre") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = city, onValueChange = { city = it }, label = { Text("Ciudad") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = description, onValueChange = { description = it }, label = { Text("Descripción") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = imageUrl, onValueChange = { imageUrl = it }, label = { Text("URL Imagen") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = directions, onValueChange = { directions = it }, label = { Text("Direcciones") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = timeToSpend, onValueChange = { timeToSpend = it }, label = { Text("Tiempo estimado") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = price, onValueChange = { price = it }, label = { Text("Precio estimado") }, modifier = Modifier.fillMaxWidth())

                    Spacer(modifier = Modifier.height(20.dp))

                    Row(
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Button(
                            onClick = {
                                val updated = place.copy(
                                    name = name,
                                    city = city,
                                    description = description.ifBlank { null },
                                    imageUrl = imageUrl.ifBlank { null },
                                    directions = directions.ifBlank { null },
                                    timeToSpend = timeToSpend.ifBlank { null },
                                    price = price.ifBlank { null }
                                )
                                vm.updatePlace(place.id!!, updated, place.tripId)
                                Toast.makeText(context, "Lugar actualizado", Toast.LENGTH_SHORT).show()
                                isEditMode = false
                            }
                        ) {
                            Text("Guardar cambios")
                        }

                        OutlinedButton(onClick = { isEditMode = false }) {
                            Text("Cancelar")
                        }
                    }
                } else {
                    // 👁 Vista solo lectura
                    Text("Ciudad: ${place.city}", style = MaterialTheme.typography.titleMedium)
                    Spacer(modifier = Modifier.height(8.dp))
//                    Text("País: ${place.country ?: "No hay datos"}", style = MaterialTheme.typography.bodyMedium)
//                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Descripción: ${place.description ?: "No hay datos"}")
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Direcciones: ${place.directions ?: "No hay datos"}")
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Tiempo estimado: ${place.timeToSpend ?: "No hay datos"}")
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Precio: ${place.price ?: "No hay datos"}")

                    Spacer(modifier = Modifier.height(16.dp))

                    Row(
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Button(onClick = { isEditMode = true }) {
                            Text("Editar")
                        }

                        Button(
                            colors = ButtonDefaults.buttonColors(containerColor = Color.Red),
                            onClick = {
                                vm.deletePlace(place.id!!, place.tripId)
                                Toast.makeText(context, "Lugar eliminado", Toast.LENGTH_SHORT).show()
                                deleteSuccess = true
                            }
                        ) {
                            Text("Eliminar", color = Color.White)
                        }
                    }
                }
            }
        }
    } ?: Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator()
    }
}

//@Composable
//fun Dialog(){
//    var showDeleteDialog by remember { mutableStateOf(false) }
//    // Diálogo de confirmación para eliminar
//    Scaffold {
//
//    }
//
//}

