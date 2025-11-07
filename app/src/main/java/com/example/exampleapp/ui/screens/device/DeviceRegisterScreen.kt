package com.example.exampleapp.ui.screens.device

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Devices
import androidx.compose.material.icons.filled.Memory
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.exampleapp.R

@Composable
fun DeviceRegisterScreen() {
    val deviceName = remember { mutableStateOf("") }
    val deviceId = remember { mutableStateOf("") }
    var saved by remember { mutableStateOf(false) }

    Surface(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // 🌟 Ícono o imagen decorativa
            Image(
                painter = painterResource(id = R.drawable.ic_launcher_foreground),
                contentDescription = "IoT Device",
                modifier = Modifier
                    .size(100.dp)
                    .padding(bottom = 16.dp)
            )

            // 🔹 Título principal
            Text(
                text = "Registrar dispositivo IoT",
                style = MaterialTheme.typography.headlineSmall.copy(
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                ),
                modifier = Modifier.padding(bottom = 8.dp)
            )

            // 🔸 Subtítulo
            Text(
                text = "Agrega tu Arduino UNO R4 WiFi para vincularlo con la app",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.Gray,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(bottom = 32.dp)
            )

            // 🖋️ Campo: nombre del dispositivo
            OutlinedTextField(
                value = deviceName.value,
                onValueChange = { deviceName.value = it },
                label = { Text("Nombre del dispositivo") },
                leadingIcon = { Icon(Icons.Default.Devices, contentDescription = null) },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            // ⚙️ Campo: ID del Arduino
            OutlinedTextField(
                value = deviceId.value,
                onValueChange = { deviceId.value = it },
                label = { Text("ID del Arduino UNO R4 WiFi") },
                leadingIcon = { Icon(Icons.Default.Memory, contentDescription = null) },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 12.dp)
            )

            // 💾 Botón guardar
            Button(
                onClick = {
                    if (deviceName.value.isNotBlank() && deviceId.value.isNotBlank()) {
                        saved = true
                    }
                },
                modifier = Modifier
                    .padding(top = 24.dp)
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(
                    text = "Guardar",
                    style = MaterialTheme.typography.bodyLarge.copy(
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                )
            }

            // 💬 Confirmación visual
            if (saved) {
                Text(
                    text = "✅ Dispositivo registrado correctamente",
                    color = MaterialTheme.colorScheme.secondary,
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(top = 16.dp)
                )
            }
        }
    }
}
//