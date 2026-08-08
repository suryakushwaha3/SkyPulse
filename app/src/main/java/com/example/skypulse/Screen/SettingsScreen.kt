package com.example.skypulse.Screen

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.skypulse.WeatherViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    viewModel: WeatherViewModel,
    onBackClick: () -> Unit = {}
) {
    var isCelsius by remember { mutableStateOf(true) }
    var notificationsEnabled by remember { mutableStateOf(true) }

    // Dynamic Theme Colors
    val isDark = viewModel.isDarkMode
    val backgroundGradient = if (isDark) {
        Brush.verticalGradient(listOf(Color(0xFF040609), Color(0xFF0B131A), Color(0xFF142430)))
    } else {
        Brush.verticalGradient(listOf(Color(0xFFF0F4F8), Color(0xFFE2E8F0), Color(0xFFCBD5E1)))
    }
    val textColor = if (isDark) Color.White else Color(0xFF1E293B)
    val cardBackground = if (isDark) Color.White.copy(alpha = 0.04f) else Color.White.copy(alpha = 0.7f)
    val cardBorder = BorderStroke(1.dp, if (isDark) Color.White.copy(alpha = 0.08f) else Color.Black.copy(alpha = 0.08f))

    Scaffold(
        containerColor = Color.Transparent,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Settings",
                        color = textColor,
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back",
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
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Preferences Section
                SettingsGroupCard(
                    title = "PREFERENCES",
                    textColor = textColor,
                    cardBackground = cardBackground,
                    cardBorder = cardBorder
                ) {
                    SettingSwitchRow(
                        title = "Temperature Unit",
                        subtitle = if (isCelsius) "Celsius (°C)" else "Fahrenheit (°F)",
                        checked = isCelsius,
                        onCheckedChange = { isCelsius = it },
                        textColor = textColor
                    )
                    Divider(color = textColor.copy(alpha = 0.08f))
                    SettingSwitchRow(
                        title = "Push Notifications",
                        subtitle = "Get severe weather alerts",
                        checked = notificationsEnabled,
                        onCheckedChange = { notificationsEnabled = it },
                        textColor = textColor
                    )
                }

                // Appearance Section
                SettingsGroupCard(
                    title = "APPEARANCE",
                    textColor = textColor,
                    cardBackground = cardBackground,
                    cardBorder = cardBorder
                ) {
                    SettingSwitchRow(
                        title = "Dark Theme",
                        subtitle = if (viewModel.isDarkMode) "Always active" else "Light mode active",
                        checked = viewModel.isDarkMode,
                        onCheckedChange = { viewModel.toggleDarkMode(it) },
                        textColor = textColor
                    )
                }
            }
        }
    }
}

@Composable
fun SettingsGroupCard(
    title: String,
    textColor: Color,
    cardBackground: Color,
    cardBorder: BorderStroke,
    content: @Composable ColumnScope.() -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(
            text = title,
            color = Color(0xFF00E5FF),
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 1.sp
        )
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            color = cardBackground,
            border = cardBorder
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                content = content
            )
        }
    }
}

@Composable
fun SettingSwitchRow(
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    textColor: Color
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(text = title, color = textColor, fontSize = 16.sp, fontWeight = FontWeight.Medium)
            Text(text = subtitle, color = textColor.copy(alpha = 0.5f), fontSize = 12.sp)
        }
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(
                checkedThumbColor = Color.Black,
                checkedTrackColor = Color(0xFF00E5FF),
                uncheckedThumbColor = Color.White,
                uncheckedTrackColor = Color.White.copy(alpha = 0.2f)
            )
        )
    }
}