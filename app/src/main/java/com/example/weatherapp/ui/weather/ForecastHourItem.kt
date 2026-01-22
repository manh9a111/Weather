package com.example.weatherapp.ui.weather

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.weatherapp.data.model.ForecastItem

@Composable
fun ForecastHourItem(item: ForecastItem) {
    Card(
        modifier = Modifier.width(90.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(
            modifier = Modifier.padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = item.dt_txt.substring(11, 16))
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = "${item.main.temp}°C")
        }
    }
}
