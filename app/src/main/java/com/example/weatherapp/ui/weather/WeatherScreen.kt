package com.example.weatherapp.ui.weather

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WeatherScreen(
    viewModel: WeatherViewModel = viewModel()
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    // Drawer state
    val drawerState = rememberDrawerState(DrawerValue.Closed)

    // ===== Permission launcher =====
    val locationPermissionLauncher =
        rememberLauncherForActivityResult(
            contract = ActivityResultContracts.RequestPermission()
        ) { isGranted ->
            if (isGranted) {
                viewModel.fetchWeatherByLocation(context)
            }
        }

    // ===== Check permission khi mở app =====
    LaunchedEffect(Unit) {
        val permission = Manifest.permission.ACCESS_FINE_LOCATION
        if (
            ContextCompat.checkSelfPermission(
                context,
                permission
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            locationPermissionLauncher.launch(permission)
        } else {
            viewModel.fetchWeatherByLocation(context)
        }
    }

    // ===== State =====
    var city by remember { mutableStateOf("") }
    val weather by viewModel.weatherState.collectAsState()
    val forecast by viewModel.forecastState.collectAsState()
    val cities by viewModel.cityWeatherList.collectAsState()

    // ===== UI =====
    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            CityDrawer(
                cities = cities,
                onCityClick = { selectedCity ->
                    viewModel.fetchWeather(selectedCity)
                    scope.launch { drawerState.close() }
                }
            )
        }
    ) {

        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Ứng dụng Thời tiết") },
                    navigationIcon = {
                        IconButton(
                            onClick = {
                                scope.launch { drawerState.open() }
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Default.Menu,
                                contentDescription = "Menu"
                            )
                        }
                    }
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

                // ===== Search =====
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
                        if (city.isNotBlank()) {
                            viewModel.fetchWeather(city)
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Xem thời tiết")
                }

                Spacer(modifier = Modifier.height(24.dp))

                // ===== Current Weather =====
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

                            Text("🌡 ${it.main.temp} °C")
                            Text("💧 Độ ẩm: ${it.main.humidity}%")
                            Text("☁ ${it.weather[0].description}")
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    // ===== Forecast 24h (HOME ONLY) =====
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
}
