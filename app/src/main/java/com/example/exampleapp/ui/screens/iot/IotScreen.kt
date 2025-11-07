package com.example.exampleapp.ui.screens.iot

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Thermostat
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material.icons.filled.PowerSettingsNew
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.ui.graphics.Color

@Composable
fun IotScreen(vm: IotViewModel = viewModel()) {
    val data by vm.data.collectAsState()

    Surface(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            Text(
                text = "📡 Monitoreo del sótano",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )

            // 🔹 Tarjeta de Humedad
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFFD9EFFF)
                ),
                elevation = CardDefaults.cardElevation(6.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Icon(
                        Icons.Default.WaterDrop,
                        contentDescription = "Humedad",
                        tint = Color(0xFF0077B6)
                    )
                    Column(horizontalAlignment = Alignment.End) {
                        Text("Humedad", style = MaterialTheme.typography.titleMedium)
                        Text(
                            text = "${"%.1f".format(data.humidity)} %",
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            // 🔸 Tarjeta de Temperatura
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFFFFE0B2)
                ),
                elevation = CardDefaults.cardElevation(6.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Icon(
                        Icons.Default.Thermostat,
                        contentDescription = "Temperatura",
                        tint = Color(0xFFFF6D00)
                    )
                    Column(horizontalAlignment = Alignment.End) {
                        Text("Temperatura", style = MaterialTheme.typography.titleMedium)
                        Text(
                            text = "${"%.1f".format(data.temperature)} °C",
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            // 🟢 Tarjeta de Estado del sistema
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = if (data.active) Color(0xFFC8E6C9) else Color(0xFFFFCDD2)
                ),
                elevation = CardDefaults.cardElevation(6.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Icon(
                        Icons.Default.PowerSettingsNew,
                        contentDescription = "Estado",
                        tint = if (data.active) Color(0xFF2E7D32) else Color(0xFFC62828)
                    )
                    Column(horizontalAlignment = Alignment.End) {
                        Text("Sistema", style = MaterialTheme.typography.titleMedium)
                        Text(
                            text = if (data.active) "Actuadores ACTIVADOS ✅" else "Actuadores DESACTIVADOS ❌",
                            style = MaterialTheme.typography.bodyLarge.copy(
                                color = if (data.active) Color(0xFF1B5E20) else Color(0xFFB71C1C),
                                fontWeight = FontWeight.Bold
                            )
                        )
                    }
                }
            }
        }
    }
}
//