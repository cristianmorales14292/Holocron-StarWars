package com.example.holocron.ui.home

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun HomeScreen(onPersonajes: () -> Unit, onPeliculas: () -> Unit) {
    Column(
        Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("HOLOCRÓN GALÁCTICO", style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Black, color = MaterialTheme.colorScheme.tertiary)
        Spacer(Modifier.height(12.dp))
        Text("Explora los archivos de una galaxia muy, muy lejana.")
        Spacer(Modifier.height(32.dp))
        Button(onClick = onPersonajes, modifier = Modifier.fillMaxWidth()) {
            Text("Personajes")
        }
        Spacer(Modifier.height(12.dp))
        OutlinedButton(onClick = onPeliculas, modifier = Modifier.fillMaxWidth()) {
            Text("Películas")
        }
    }
}
