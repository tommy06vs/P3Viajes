package com.example.p3viajes.ui.screens

import android.annotation.SuppressLint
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
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButtonDefaults.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.p3viajes.remote.retrofit.SessionManager
import com.example.p3viajes.ui.theme.P3ViajesTheme
import com.example.p3viajes.ui.viewmodels.FakeTravelViewModel
import com.example.p3viajes.ui.viewmodels.TravelViewModel
import kotlinx.coroutines.delay


//import com.google.android.gms.cast.framework.SessionManager

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TravelScreen(
    navController: NavController,
    vm: TravelViewModel = viewModel()
) {
    val context = LocalContext.current
    val viajes by vm.travelList.collectAsState()
    val user = SessionManager.getUser(context) ?: ""
    val navBackStackEntry by navController.currentBackStackEntryAsState()

    // 🔁 Recargar cada vez que se vuelve a esta pantalla
    LaunchedEffect(navBackStackEntry) {
        vm.fetchTravels()
        delay(1000)
        println("✅ Viajes cargados: ${vm.travelList.value.size}")
        Toast.makeText(context, "Viajes cargados: ${vm.travelList.value.size}", Toast.LENGTH_SHORT).show()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(
                    text = ("User: $user"))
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
                    Text("No hay viajes registrados.", color = Color.Gray)
                }
            } else {
                LazyColumn(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                ) {
                    items(viajes) { viaje ->
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp, horizontal = 0.dp)
                                .background(
                                    color = Color.Gray.copy(alpha = 0.1f), // gris cálido translúcido
                                    shape = RoundedCornerShape(8.dp)
                                )
                                .padding(12.dp)
                                .clickable {
                                    Toast.makeText(
                                        context,
                                        "ver lugares del viaje",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                    // 👇 Navega a los lugares del viaje
                                    navController.navigate("${NavScreens.PLACE.name}/${viaje.id}/${viaje.name}")
                                }
                        ) {
                            Text(
                                text = viaje.username,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White.copy(alpha = 0.4f)
                            )
                            /*Row(){
                                Text(
                                    text = viaje.username,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White.copy(alpha = 0.4f)
                                )
                                IconButton(onClick = {
                                    navController.navigate("${NavScreens.EDIT_VIAJE.name}/${viaje.id}")
                                }) {
                                    Icon(
                                        Icons.Default.Edit,
                                        contentDescription = "Editar viaje",
                                        tint = MaterialTheme.colorScheme.primary
                                    )
                                }
                                IconButton(onClick = {
                                    vm.deleteTravel(viaje.id!!)
                                    Toast.makeText(context, "Viaje eliminado", Toast.LENGTH_SHORT).show()
                                }) {
                                    Icon(
                                        Icons.Default.Delete,
                                        contentDescription = "Eliminar viaje",
                                        tint = Color.Red
                                    )
                                }
                            }*/

                            Spacer(modifier = Modifier.height(0.dp))
                            // Nombre del viaje (grande y en negrilla)
                            Text(
                                text = viaje.name,
                                fontSize = 25.sp,
                                fontWeight = FontWeight.Bold,
//                                color = Color.White.copy(alpha = 0.6f) // 60% opaco, 40% transparente
                            )

                            // Espacio entre el título y el país
                            Spacer(modifier = Modifier.height(4.dp))

                            // País alineado al final (abajo)
                            Text(
                                text = viaje.country,
                                style = MaterialTheme.typography.bodyMedium,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .wrapContentWidth(Alignment.End), // alinea el texto a la derecha
                                textAlign = TextAlign.End
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Button(onClick = {
//                    val user = SessionManager.getUser(context) ?: ""
                    if (user.isNotEmpty()) {
                        navController.navigate("${NavScreens.MIS_VIAJES.name}/$user")
                    } else {
                        Toast.makeText(context, "Debes iniciar sesión primero", Toast.LENGTH_SHORT).show()
                    }
                }) {
                    Text("Mis viajes")
                }

                Button(onClick = {
                    Toast.makeText(context, "Crear viaje", Toast.LENGTH_SHORT).show()
                    navController.navigate(NavScreens.CREAR_VIAJE.name)
                }) {
                    Text("Crear viaje")
                }
            }
        }
    }
}



@SuppressLint("ViewModelConstructorInComposable")
@Preview(showBackground = true)
@Composable
fun TravelPreview() {
    P3ViajesTheme {
        val navController = rememberNavController()
        val fakeVM = FakeTravelViewModel()
        TravelScreen(navController, fakeVM)
    }
}
