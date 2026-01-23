package com.example.weatherapp.ui.weather

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.weatherapp.data.model.CityWeatherItem

@Composable
fun CityDrawer(
    cities: List<CityWeatherItem>,
    onCityClick: (String) -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        // Tiêu đề drawer
        item {
            Text(
                text = "📍 Các thành phố",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(12.dp))
        }

        // Danh sách thành phố (CUỘN ĐƯỢC)
        items(cities) { item ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp),
                onClick = { onCityClick(item.city) }
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text(item.city, style = MaterialTheme.typography.titleMedium)
                    Text("🌡 ${item.temp} °C")
                    Text("☁ ${item.description}")
                }
            }
        }
    }
}
