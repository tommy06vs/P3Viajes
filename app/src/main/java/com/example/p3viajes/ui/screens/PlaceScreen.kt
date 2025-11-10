package com.example.p3viajes.ui.screens

import android.graphics.drawable.Icon
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButtonDefaults.Icon
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import coil3.compose.AsyncImage
import coil3.compose.rememberAsyncImagePainter
import com.example.p3viajes.R
import com.example.p3viajes.ui.viewmodels.PlaceViewModel
import kotlinx.coroutines.delay
import kotlin.text.ifEmpty

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlaceScreen(
    navController: NavController,
    tripId: Int,
    tripName: String,
    vm: PlaceViewModel = viewModel()
) {
    val context = LocalContext.current
    val places by vm.places.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }
    val savedStateHandle = navController.currentBackStackEntry?.savedStateHandle

    // 🔁 Cargar lugares al entrar
    LaunchedEffect(tripId) {
        vm.fetchPlaces(tripId)
        delay(1000)
        Toast.makeText(context, "Cargando lugares...", Toast.LENGTH_SHORT).show()
        delay(1000)
        println("✅ Lugares cargados: ${vm.places.value.size}")
        Toast.makeText(context, "Viajes cargados: ${vm.places.value.size}", Toast.LENGTH_SHORT).show()
    }

//    val savedStateHandle = navController.currentBackStackEntry?.savedStateHandle

    LaunchedEffect(savedStateHandle) {
        savedStateHandle?.getLiveData<Boolean>("delete_success")?.observeForever { success ->
            if (success == true) {
                vm.fetchPlaces(tripId)
                Toast.makeText(context, "Lugar eliminado con éxito", Toast.LENGTH_SHORT).show()
                println("✅ Lugares cargados: ${vm.places.value.size}")
                Toast.makeText(context, "Lugar eliminado, con éxito restan: ${vm.places.value.size - 1}", Toast.LENGTH_SHORT).show()
                savedStateHandle["delete_success"] = false
            }
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = tripName,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Volver"
                        )
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(horizontal = 12.dp)
        ) {
            if (places.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    Text("No tienes lugares registrados.", color = Color.Gray)
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize()
                ) {
                    items(places) { lugar ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 6.dp)
                                .border(1.dp, Color.Gray)
                                .padding(8.dp)
                                .clickable {
                                    navController.navigate("${NavScreens.LUGAR_DETAIL.name}/${lugar.id}")
                                },
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            AsyncImage(
                                model = lugar.imageUrl ?: "", // ✅ usa el string directamente
                                contentDescription = lugar.name,
                                contentScale = ContentScale.Crop,
                                error = painterResource(R.drawable.t),
//                                placeholder = painterResource(R.drawable.t), // opcional
                                modifier = Modifier
                                    .size(50.dp)
                                    .padding(end = 8.dp)
                                    .clip(RoundedCornerShape(8.dp))
                            )

                            Column(modifier = Modifier.weight(1f)) {
                                Text(lugar.name, fontWeight = FontWeight.Bold)
                            }

                            Text(
                                lugar.city,
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.DarkGray
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = {
                    Toast.makeText(context, "Agregar Lugar (por implementar)", Toast.LENGTH_SHORT).show()
                    navController.navigate("${NavScreens.CREAR_LUGAR.name}/$tripId/$tripName")
                },
                modifier = Modifier.align(Alignment.End)
            ) {
                Text("Agregar Lugar")
            }

        }
    }
}
