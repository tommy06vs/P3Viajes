package com.example.p3viajes.ui.activities

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.p3viajes.ui.screens.DetailPlaceScreen
import com.example.p3viajes.ui.screens.FormPlaceScreen
import com.example.p3viajes.ui.screens.FormTravelScreen
import com.example.p3viajes.ui.screens.LoginScreen
import com.example.p3viajes.ui.screens.MyTravelScreen
import com.example.p3viajes.ui.screens.NavScreens
import com.example.p3viajes.ui.screens.PlaceScreen
import com.example.p3viajes.ui.screens.SplashScreen
import com.example.p3viajes.ui.screens.TravelScreen
import com.example.p3viajes.ui.theme.P3ViajesTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            P3ViajesTheme {
                NavigationApp()
            }
        }
    }
}

@Composable
fun NavigationApp() {
    val navController = rememberNavController()
    val context = LocalContext.current

    NavHost(
        navController = navController,
        startDestination = NavScreens.SPLASH.name
    ) {

        composable(NavScreens.LOGIN.name) {
            LoginScreen(navController = navController)
        }


        composable(NavScreens.VIAJES.name) {
            TravelScreen(navController = navController)
        }


        composable(NavScreens.CREAR_VIAJE.name) {
            FormTravelScreen(navController = navController)
        }


        composable(
            "${NavScreens.MIS_VIAJES.name}/{user}",
            arguments = listOf(navArgument("user") { type = NavType.StringType })
        ) { backStackEntry ->
            val user = backStackEntry.arguments?.getString("user") ?: ""
            MyTravelScreen(navController = navController, user = user)
        }


        composable(
            "${NavScreens.PLACE.name}/{tripId}/{tripName}",
            arguments = listOf(
                navArgument("tripId") { type = NavType.IntType },
                navArgument("tripName") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val tripId = backStackEntry.arguments?.getInt("tripId") ?: 0
            val tripName = backStackEntry.arguments?.getString("tripName") ?: ""
            PlaceScreen(navController = navController, tripId = tripId, tripName = tripName)
        }

        composable(
            "${NavScreens.CREAR_LUGAR.name}/{tripId}/{tripName}",
            arguments = listOf(
                navArgument("tripId") { type = NavType.IntType },
                navArgument("tripName") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val tripId = backStackEntry.arguments?.getInt("tripId") ?: 0
            val tripName = backStackEntry.arguments?.getString("tripName") ?: ""
            FormPlaceScreen(navController, tripId, tripName)
        }

        composable(
            "${NavScreens.LUGAR_DETAIL.name}/{placeId}",
            arguments = listOf(navArgument("placeId") { type = NavType.IntType })
        ) { backStackEntry ->
            val placeId = backStackEntry.arguments?.getInt("placeId") ?: 0
            DetailPlaceScreen(navController, placeId)
        }

        composable(NavScreens.SPLASH.name) {
            SplashScreen(navController)
        }
    }
}

//@Preview(showBackground = true)
//@Composable
//fun GreetingPreview() {
//    P3ViajesTheme {
//        Greeting("Android")
//    }
//}