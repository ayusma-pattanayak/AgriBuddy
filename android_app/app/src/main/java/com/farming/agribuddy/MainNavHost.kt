package com.farming.agribuddy

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.farming.agribuddy.feature.chat.ui.ChatScreen
import com.farming.agribuddy.feature.home.domain.HomeViewModel
import com.farming.agribuddy.feature.home.ui.HomeScreen
import com.farming.agribuddy.feature.soildetection.ui.SoilDetectionScreen
import com.farming.agribuddy.feature.weather.ui.WeatherViewModel

@Composable
fun MainNavHost(navController: NavHostController) {

    NavHost(
        navController = navController,
        startDestination = "home"
    ) {
        composable("home") {
            val homeViewModel: HomeViewModel = hiltViewModel()
            val weatherViewModel: WeatherViewModel = hiltViewModel()
            HomeScreen(
                homeViewModel = homeViewModel,
                weatherViewModel = weatherViewModel,
                onChatClick = { navController.navigate("chat") },
                onCropDiseaseClick = { navController.navigate("cropDisease") },
                onCropDetailsClick = { navController.navigate("cropDetails") },
                onSoilDetectionClick = { navController.navigate("soilDetection") }
            )
        }

        // Other screens
        composable("chat") { ChatScreen() }
        composable("cropDisease") { //CropDiseaseScreen()
             }
        composable("cropDetails") {
            //CropDetailsScreen()
        }
        composable("soilDetection") {
            SoilDetectionScreen( onBackClick = { navController.popBackStack() })
        }
    }
}