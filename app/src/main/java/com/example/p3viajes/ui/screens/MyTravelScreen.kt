package com.example.p3viajes.ui.screens

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.wear.compose.navigation.currentBackStackEntryAsState
import com.example.p3viajes.remote.retrofit.SessionManager
import com.example.p3viajes.ui.viewmodels.TravelViewModel
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyTravelScreen(
    navController: NavController,
    user: String,
    vm: TravelViewModel = viewModel()
) {
    val context = LocalContext.current
    val viajes by vm.travelList.collectAsState()
    val user = SessionManager.getUser(context) ?: ""
    var showDeleteDialog by remember { mutableStateOf(false) }
    val navBackStackEntry by navController.currentBackStackEntryAsState()

    LaunchedEffect(navBackStackEntry) {
        vm.fetchUserTravels(user)
        delay(1000)
        println("✅ Viajes de $user cargados: ${vm.travelList.value.size}")
        Toast.makeText(context, "Viajes de $user cargados: ${vm.travelList.value.size}", Toast.LENGTH_SHORT).show()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Box(
                        modifier = Modifier.fillMaxWidth(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Viajes de $user",
                            textAlign = TextAlign.Center,
                            style = MaterialTheme.typography.titleLarge
                        )
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp)
        ) {
            if (viajes.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    Text("No tienes viajes registrados.", color = Color.Gray)
                }
            } else {
                LazyColumn(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                ) {
                    items(viajes) { viaje ->
                        Column(
//                            horizontalArrangement = Arrangement.SpaceBetween,
//                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 8.dp, horizontal = 1.dp)
                                .background(
                                    color = Color.Gray.copy(alpha = 0.2f), // gris cálido translúcido
                                    shape = RoundedCornerShape(8.dp)
                                )
                                .padding(12.dp)
                                .clickable {
                                    navController.navigate("${NavScreens.PLACE.name}/${viaje.id}/${viaje.name}")
                                }
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {

                                Text(
                                    text = viaje.username,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White.copy(alpha = 0.5f),
                                    modifier = Modifier.weight(1f)
                                )

                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {

                                    Text(
                                        text = "X",
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color.Red.copy(alpha = 0.8f),
                                        modifier = Modifier.clickable {
                                            Toast.makeText(context, "Eliminar", Toast.LENGTH_SHORT).show()
                                            showDeleteDialog = true
                                        }
                                    )

                                    Text(
                                        text = "+",
                                        fontSize = 17.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color.Green.copy(alpha = 0.8f),
                                        modifier = Modifier.clickable {
                                            Toast.makeText(context, "Editar", Toast.LENGTH_SHORT).show()
                                        }
                                    )
                                }
                                
                            }
                            if (showDeleteDialog) {
                                AlertDialog(
                                    onDismissRequest = { showDeleteDialog = false },
                                    title = { Text("Confirmar eliminación") },
                                    text = {
                                        Text("¿Estás seguro de borrar el viaje \"${viaje.name}\"?")
                                    },
                                    confirmButton = {
                                        Text(
                                            "Aceptar",
                                            modifier = Modifier
                                                .padding(8.dp)
                                                .clickable {
                                                    vm.deleteViaje(viaje.id!!)
                                                    showDeleteDialog = false
                                                    Toast.makeText(context, "Viaje eliminado", Toast.LENGTH_SHORT).show()
                                                }
                                        )
                                    },
                                    dismissButton = {
                                        Text(
                                            "Cancelar",
                                            modifier = Modifier
                                                .padding(8.dp)
                                                .clickable {
                                                    showDeleteDialog = false
                                                }
                                        )
                                    }
                                )
                            }
                            
                            Spacer(modifier = Modifier.height(0.dp))
                            Text(
                                text = viaje.name,
                                fontSize = 25.sp,
                                fontWeight = FontWeight.Bold,
//                                color = Color.Black.copy(alpha = 0.5f) // 60% opaco, 40% transparente
                            )

                            // Espacio entre el título y el país
                            Spacer(modifier = Modifier.height(4.dp))

                            // País alineado al final (abajo)
                            Text(
                                text = viaje.country,
                                style = MaterialTheme.typography.bodyMedium,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .wrapContentWidth(Alignment.End),
                                textAlign = TextAlign.End
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = {
                    Toast.makeText(context, "Crear viaje", Toast.LENGTH_SHORT).show()
                    navController.navigate(NavScreens.CREAR_VIAJE.name)
                },
                modifier = Modifier.align(Alignment.End)
            ) {
                Text("Crear viaje")
            }
        }
    }
}
