package com.farming.agribuddy

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.lifecycle.lifecycleScope
import androidx.navigation.compose.rememberNavController
import com.farming.agribuddy.core.utils.LocationManager
import com.farming.agribuddy.core.data.repository.UserRepository
import com.farming.agribuddy.feature.chat.ui.ChatScreen
import com.farming.agribuddy.ui.theme.AgriBuddyTheme
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject lateinit var locationManager: LocationManager
    @Inject lateinit var userRepository: UserRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AgriBuddyTheme {
                val navController = rememberNavController()
                MainNavHost(navController)
            }
        }
    }

    override fun onStart() {
        super.onStart()
        locationManager.startLocationUpdates { lat, long ->
            lifecycleScope.launch {
                userRepository.updateLocation(lat, long)
            }
        }
    }
}

