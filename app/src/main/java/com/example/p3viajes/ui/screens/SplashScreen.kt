package com.example.p3viajes.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.p3viajes.R
import com.example.p3viajes.ui.screens.NavScreens
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(
    navController: NavController = rememberNavController()
) {
    Image(
        painter = painterResource(id = R.drawable.splash),
        contentDescription = "Splash Screen",
        modifier = Modifier.fillMaxSize()
    )
    LaunchedEffect(Unit) {
        delay(1000)  // the delay of 5 seconds
        navController.navigate(NavScreens.LOGIN.name) {
            popUpTo(NavScreens.SPLASH.name) { inclusive = true }
        }
    }

}