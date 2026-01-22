package com.example.weatherapp.ui.weather

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.material3.ExperimentalMaterial3Api

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WeatherScreen(
    viewModel: WeatherViewModel = viewModel()
) {

    var city by remember { mutableStateOf("") }

    val weather by viewModel.weatherState.collectAsState()
    val forecast by viewModel.forecastState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Ứng dụng Thời tiết") }
            )
        }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            OutlinedTextField(
                value = city,
                onValueChange = { city = it },
                label = { Text("Nhập tên thành phố") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = {
                    viewModel.fetchWeather(city)
                    viewModel.fetchForecast(city)
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Xem thời tiết")
            }

            Spacer(modifier = Modifier.height(24.dp))

            // ===== Thời tiết hiện tại =====
            weather?.let {

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    elevation = CardDefaults.cardElevation(6.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = it.name,
                            style = MaterialTheme.typography.headlineSmall
                        )

                        Divider()

                        Text("🌡 Nhiệt độ: ${it.main.temp} °C")
                        Text("💧 Độ ẩm: ${it.main.humidity}%")
                        Text("☁ Thời tiết: ${it.weather[0].description}")
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                // ===== Dự báo theo giờ =====
                if (forecast.isNotEmpty()) {

                    Text(
                        text = "Dự báo trong 24 giờ",
                        style = MaterialTheme.typography.titleMedium
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(forecast) { item ->
                            ForecastHourItem(item)
                        }
                    }
                }
            }
        }
    }
}
