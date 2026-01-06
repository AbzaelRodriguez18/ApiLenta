package com.example.apilenta

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            var resultado by remember { mutableStateOf("") }
            val scope = rememberCoroutineScope()

            Column(
                modifier = Modifier.fillMaxSize().padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(text = resultado)
                Button(onClick = {
                    scope.launch {
                        resultado = "Cargando datos..."
                        resultado = llamarApiSimulada()
                    }
                }) {
                    Text("Simular API")
                }
            }
        }
    }
}

suspend fun llamarApiSimulada(): String {
    delay(5000)
    return "Koenigsegg Agera RS: el vehículo más rápido de producción en 2017 con 447 km/h de velocidad máxima."
}
