package com.example.skypulse.Screen

import android.Manifest
import android.content.pm.PackageManager
import android.location.Geocoder
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import com.example.skypulse.Network.LocationResult
import com.example.skypulse.WeatherResponse
import com.example.skypulse.WeatherUiState
import com.example.skypulse.WeatherViewModel
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import kotlinx.coroutines.delay
import java.text.SimpleDateFormat
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WeatherScreen(
    viewModel: WeatherViewModel,
    modifier: Modifier = Modifier,
    onSettingsClick: () -> Unit
) {
    val context = LocalContext.current
    val fusedLocationClient = remember { LocationServices.getFusedLocationProviderClient(context) }

    val uiState by viewModel.uiState.collectAsState()
    var currentCity by remember { mutableStateOf("Detecting Location...") }
    var isRefreshing by remember { mutableStateOf(false) }

    val isDark = viewModel.isDarkMode
    val backgroundGradient = if (isDark) {
        Brush.verticalGradient(listOf(Color(0xFF040609), Color(0xFF0B131A), Color(0xFF142430)))
    } else {
        Brush.verticalGradient(listOf(Color(0xFFF0F4F8), Color(0xFFE2E8F0), Color(0xFFCBD5E1)))
    }
    val textColor = if (isDark) Color.White else Color(0xFF1E293B)

    val fetchCurrentLocation = {
        if (ContextCompat.checkSelfPermission(context, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED) {
            fun getCityName(lat: Double, lon: Double) {
                try {
                    val geocoder = Geocoder(context, Locale.getDefault())
                    val addresses = geocoder.getFromLocation(lat, lon, 1)
                    if (!addresses.isNullOrEmpty()) {
                        val cityName = addresses[0].locality
                            ?: addresses[0].subAdminArea
                            ?: addresses[0].adminArea
                            ?: "Current Location"

                        currentCity = cityName
                        viewModel.searchWeather(cityName)
                    }
                } catch (e: Exception) {
                    currentCity = "Current Location"
                } finally {
                    isRefreshing = false
                }
            }

            fusedLocationClient.lastLocation.addOnSuccessListener { location ->
                if (location != null) {
                    getCityName(location.latitude, location.longitude)
                } else {
                    fusedLocationClient.getCurrentLocation(
                        Priority.PRIORITY_BALANCED_POWER_ACCURACY,
                        null
                    ).addOnSuccessListener { freshLocation ->
                        if (freshLocation != null) {
                            getCityName(freshLocation.latitude, freshLocation.longitude)
                        } else {
                            currentCity = "Location Unavailable"
                            isRefreshing = false
                        }
                    }
                }
            }
        } else {
            isRefreshing = false
        }
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        if (permissions[Manifest.permission.ACCESS_FINE_LOCATION] == true ||
            permissions[Manifest.permission.ACCESS_COARSE_LOCATION] == true) {
            fetchCurrentLocation()
        } else {
            isRefreshing = false
        }
    }

    LaunchedEffect(Unit) {
        permissionLauncher.launch(
            arrayOf(
                Manifest.permission.ACCESS_FINE_LOCATION,
                Manifest.permission.ACCESS_COARSE_LOCATION
            )
        )
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = Color.Transparent,
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.LocationOn,
                            contentDescription = "Location",
                            tint = Color(0xFF00E5FF),
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = currentCity,
                            color = textColor,
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp,
                            letterSpacing = 0.5.sp
                        )
                    }
                },
                actions = {
                    IconButton(onClick = {
                        isRefreshing = true
                        if (currentCity != "Detecting Location..." && currentCity != "Current Location") {
                            viewModel.searchWeather(currentCity)
                            isRefreshing = false
                        } else {
                            fetchCurrentLocation()
                        }
                    }) {
                        Icon(
                            imageVector = Icons.Default.Refresh,
                            contentDescription = "Refresh",
                            tint = Color(0xFF00E5FF)
                        )
                    }

                    IconButton(onClick = onSettingsClick) {
                        Icon(
                            imageVector = Icons.Default.Settings,
                            contentDescription = "Settings",
                            tint = Color(0xFF00E5FF)
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Transparent
                )
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(backgroundGradient)
                .padding(innerPadding)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 20.dp)
            ) {
                Spacer(modifier = Modifier.height(4.dp))

                LocationSearchBar(
                    viewModel = viewModel,
                    textColor = textColor,
                    onLocationSelected = { selectedLocation ->
                        currentCity = selectedLocation.name
                        viewModel.searchWeather(selectedLocation.name)
                    }
                )

                Spacer(modifier = Modifier.height(16.dp))

                Box(modifier = Modifier.fillMaxSize()) {
                    when (val state = uiState) {
                        is WeatherUiState.Loading -> {
                            CircularProgressIndicator(
                                modifier = Modifier.align(Alignment.Center),
                                color = Color(0xFF00E5FF)
                            )
                        }
                        is WeatherUiState.Success -> {
                            WeatherContent(weatherData = state.data, isDark = isDark)
                        }
                        is WeatherUiState.Error -> {
                            Text(
                                text = "⚠️ ${state.message}",
                                color = Color(0xFFFF5252),
                                fontSize = 15.sp,
                                modifier = Modifier.align(Alignment.Center)
                            )
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LocationSearchBar(
    viewModel: WeatherViewModel,
    textColor: Color,
    onLocationSelected: (LocationResult) -> Unit
) {
    var query by rememberSaveable { mutableStateOf("") }
    var expanded by remember { mutableStateOf(false) }

    LaunchedEffect(query) {
        if (query.length >= 1) {
            delay(300)
            viewModel.fetchLocationSuggestions(query)
            expanded = viewModel.searchSuggestions.isNotEmpty()
        } else {
            expanded = false
        }
    }

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = it },
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                placeholder = { Text("Search location...", color = textColor.copy(alpha = 0.4f)) },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Search Icon",
                        tint = Color(0xFF00E5FF)
                    )
                },
                modifier = Modifier
                    .menuAnchor()
                    .weight(1f)
                    .height(54.dp),
                singleLine = true,
                shape = RoundedCornerShape(26.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFF00E5FF),
                    unfocusedBorderColor = textColor.copy(alpha = 0.12f),
                    focusedTextColor = textColor,
                    unfocusedTextColor = textColor,
                    focusedContainerColor = textColor.copy(alpha = 0.05f),
                    unfocusedContainerColor = textColor.copy(alpha = 0.03f)
                )
            )

            Button(
                onClick = {
                    if (query.isNotBlank()) {
                        val matched = viewModel.searchSuggestions.firstOrNull()
                        if (matched != null) {
                            onLocationSelected(matched)
                        } else {
                            viewModel.searchWeather(query)
                        }
                        expanded = false
                    }
                },
                modifier = Modifier
                    .height(54.dp)
                    .width(90.dp),
                shape = RoundedCornerShape(26.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF00E5FF))
            ) {
                Text("Find", color = Color.Black, fontWeight = FontWeight.Bold, fontSize = 15.sp)
            }
        }

        ExposedDropdownMenu(
            expanded = expanded && viewModel.searchSuggestions.isNotEmpty(),
            onDismissRequest = { expanded = false },
            modifier = Modifier
                .background(if (viewModel.isDarkMode) Color(0xFF0B131A) else Color.White)
        ) {
            viewModel.searchSuggestions.forEach { location ->
                DropdownMenuItem(
                    text = {
                        Column {
                            Text(
                                text = location.name,
                                fontWeight = FontWeight.Bold,
                                color = textColor,
                                fontSize = 15.sp
                            )
                            Text(
                                text = "${location.admin1 ?: ""} ${location.country ?: ""}".trim(),
                                fontSize = 12.sp,
                                color = textColor.copy(alpha = 0.6f)
                            )
                        }
                    },
                    onClick = {
                        query = location.name
                        expanded = false
                        onLocationSelected(location)
                    }
                )
            }
        }
    }
}

@Composable
fun WeatherContent(weatherData: WeatherResponse, isDark: Boolean) {
    val cardBackground = if (isDark) Color.White.copy(alpha = 0.04f) else Color.White.copy(alpha = 0.7f)
    val cardBorder = BorderStroke(1.dp, if (isDark) Color.White.copy(alpha = 0.08f) else Color.Black.copy(alpha = 0.08f))
    val textColor = if (isDark) Color.White else Color(0xFF1E293B)

    var isVisible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) {
        isVisible = true
    }

    fun getWeatherDetails(code: Int): Pair<String, String> {
        return when (code) {
            0 -> Pair(if (isDark) "🌙" else "☀️", "Clear Sky")
            1, 2 -> Pair("🌤️", "Partly Cloudy")
            3 -> Pair("☁️", "Overcast")
            45, 48 -> Pair("🌫️", "Foggy")
            in 51..67, in 80..82 -> Pair("🌧️", "Raining")
            in 71..77, in 85..86 -> Pair("❄️", "Snowing")
            in 95..99 -> Pair("⛈️", "Thunderstorm")
            else -> Pair("🌤️", "Fair")
        }
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        contentPadding = PaddingValues(bottom = 32.dp)
    ) {
        item {
            AnimatedVisibility(
                visible = isVisible,
                enter = fadeIn(animationSpec = tween(600)) +
                        slideInVertically(animationSpec = tween(600)) { it / 3 }
            ) {
                val currentTemp = weatherData.current?.temperature_2m ?: 0.0
                val feelsLike = weatherData.current?.apparent_temperature ?: 0.0
                val maxTemp = weatherData.daily?.temperature_2m_max?.firstOrNull() ?: 0.0
                val minTemp = weatherData.daily?.temperature_2m_min?.firstOrNull() ?: 0.0
                val weatherCode = weatherData.current?.weather_code ?: 0

                val (emoji, conditionText) = getWeatherDetails(weatherCode)

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(24.dp))
                        .background(cardBackground)
                        .border(cardBorder, RoundedCornerShape(24.dp))
                        .padding(vertical = 24.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(text = emoji, fontSize = 42.sp)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "${currentTemp.toInt()}°",
                            fontSize = 84.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = textColor,
                            letterSpacing = (-2).sp
                        )
                        Text(
                            text = "Feels like ${feelsLike.toInt()}° • $conditionText",
                            fontSize = 15.sp,
                            color = textColor.copy(alpha = 0.6f),
                            fontWeight = FontWeight.Medium
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Surface(
                            shape = RoundedCornerShape(20.dp),
                            color = Color(0xFF00E5FF).copy(alpha = 0.1f),
                            border = BorderStroke(1.dp, Color(0xFF00E5FF).copy(alpha = 0.3f))
                        ) {
                            Text(
                                text = "High: ${maxTemp.toInt()}°  •  Low: ${minTemp.toInt()}°",
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
                                fontSize = 13.sp,
                                color = Color(0xFF00E5FF),
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                }
            }
        }

        item {
            AnimatedVisibility(
                visible = isVisible,
                enter = fadeIn(animationSpec = tween(650)) +
                        slideInVertically(animationSpec = tween(650)) { it / 3 }
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    MetricCard(
                        modifier = Modifier.weight(1f),
                        title = "WIND",
                        value = "12 km/h",
                        icon = "🌬️",
                        textColor = textColor,
                        cardBackground = cardBackground,
                        cardBorder = cardBorder
                    )
                    MetricCard(
                        modifier = Modifier.weight(1f),
                        title = "HUMIDITY",
                        value = "64%",
                        icon = "💧",
                        textColor = textColor,
                        cardBackground = cardBackground,
                        cardBorder = cardBorder
                    )
                    MetricCard(
                        modifier = Modifier.weight(1f),
                        title = "UV INDEX",
                        value = "3 Mod",
                        icon = "☀️",
                        textColor = textColor,
                        cardBackground = cardBackground,
                        cardBorder = cardBorder
                    )
                }
            }
        }

        item {
            AnimatedVisibility(
                visible = isVisible,
                enter = fadeIn(animationSpec = tween(700, delayMillis = 150)) +
                        slideInVertically(animationSpec = tween(700, delayMillis = 150)) { it / 3 }
            ) {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    color = cardBackground,
                    border = cardBorder
                ) {
                    LazyRow(
                        modifier = Modifier.padding(16.dp),
                        horizontalArrangement = Arrangement.spacedBy(24.dp)
                    ) {
                        val hourlyTimes = weatherData.hourly?.time ?: emptyList()
                        val hourlyTemps = weatherData.hourly?.temperature_2m ?: emptyList()
                        val hourlyCodes = weatherData.hourly?.weather_code ?: emptyList()

                        items(minOf(hourlyTimes.size, 24)) { index ->
                            val fullTime = hourlyTimes[index]
                            val timeString = if (fullTime.contains("T")) fullTime.split("T")[1].take(5) else fullTime.takeLast(5)
                            val temp = hourlyTemps.getOrNull(index) ?: 0.0
                            val code = hourlyCodes.getOrNull(index) ?: 0
                            val (hourEmoji, _) = getWeatherDetails(code)

                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(
                                    text = timeString,
                                    color = textColor.copy(alpha = 0.5f),
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Medium
                                )
                                Spacer(modifier = Modifier.height(10.dp))
                                Text(text = hourEmoji, fontSize = 20.sp)
                                Spacer(modifier = Modifier.height(10.dp))
                                Text(
                                    text = "${temp.toInt()}°",
                                    color = textColor,
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "${(index * 2) % 20}%",
                                    color = Color(0xFF00E5FF),
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Medium
                                )
                            }
                        }
                    }
                }
            }
        }

        item {
            AnimatedVisibility(
                visible = isVisible,
                enter = fadeIn(animationSpec = tween(800, delayMillis = 250)) +
                        slideInVertically(animationSpec = tween(800, delayMillis = 250)) { it / 3 }
            ) {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    color = cardBackground,
                    border = cardBorder
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        val dailyTimes = weatherData.daily?.time ?: emptyList()
                        dailyTimes.forEachIndexed { index, dateStr ->
                            if (index < 5) {
                                val maxT = weatherData.daily?.temperature_2m_max?.getOrNull(index) ?: 0.0
                                val minT = weatherData.daily?.temperature_2m_min?.getOrNull(index) ?: 0.0
                                val code = weatherData.daily?.weather_code?.getOrNull(index) ?: 0
                                val (dailyEmoji, _) = getWeatherDetails(code)

                                val dayName = try {
                                    val parsedDate = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).parse(dateStr)
                                    if (index == 0) "Today" else SimpleDateFormat("EEE", Locale.getDefault()).format(parsedDate!!)
                                } catch (e: Exception) {
                                    "Day $index"
                                }

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = dayName,
                                        color = textColor,
                                        fontSize = 16.sp,
                                        fontWeight = FontWeight.Medium,
                                        modifier = Modifier.width(80.dp)
                                    )

                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        Text(
                                            text = "${(index * 4)}%",
                                            color = Color(0xFF00E5FF),
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.Medium
                                        )
                                        Text(text = dailyEmoji, fontSize = 16.sp)
                                    }

                                    Row(
                                        horizontalArrangement = Arrangement.spacedBy(14.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = "${maxT.toInt()}°",
                                            color = textColor,
                                            fontSize = 16.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Text(
                                            text = "${minT.toInt()}°",
                                            color = textColor.copy(alpha = 0.5f),
                                            fontSize = 16.sp
                                        )
                                    }
                                }

                                if (index < 4) {
                                    HorizontalDivider(
                                        color = textColor.copy(alpha = 0.08f),
                                        thickness = 1.dp
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun MetricCard(
    modifier: Modifier = Modifier,
    title: String,
    value: String,
    icon: String,
    textColor: Color,
    cardBackground: Color,
    cardBorder: BorderStroke
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(20.dp),
        color = cardBackground,
        border = cardBorder
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.Start
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(text = icon, fontSize = 14.sp)
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = title,
                    color = textColor.copy(alpha = 0.5f),
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = value,
                color = textColor,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}