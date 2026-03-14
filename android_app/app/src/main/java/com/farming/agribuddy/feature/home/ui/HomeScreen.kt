package com.farming.agribuddy.feature.home.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.farming.agribuddy.feature.home.domain.HomeViewModel
import com.farming.agribuddy.feature.weather.ui.WeatherViewModel
import com.farming.agribuddy.feature.weather.ui.WeatherCard

@Composable
fun HomeScreen(
    homeViewModel: HomeViewModel,
    weatherViewModel: WeatherViewModel,
    onChatClick: () -> Unit,
    onCropDiseaseClick: () -> Unit,
    onCropDetailsClick: () -> Unit,
    onSoilDetectionClick: () -> Unit
) {
    val weatherUi by weatherViewModel.uiState.collectAsState()

    Column {
        WeatherCard(weatherUi)   // from weather module

        Spacer(modifier = Modifier.height(20.dp))

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            item {
                FeatureBox(title = "Chat", onClick = onChatClick)
            }

            item {
                FeatureBox(title = "Soil Detection", onClick = onSoilDetectionClick)
            }

            item {
                FeatureBox(title = "Disease Detection", onClick = onCropDiseaseClick)
            }

            item {
                FeatureBox(title = "Crop Details", onClick = onCropDetailsClick)
            }
        }
    }
}

@Composable
fun FeatureBox(
    title: String,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(120.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(Color(0xFFe8f5e9))
            .clickable { onClick() }
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = title,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF2e7d32)
        )
    }

}
