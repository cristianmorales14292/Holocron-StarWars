package com.example.holocron.ui.detalle

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.holocron.HolocronApp
import com.example.holocron.ui.components.ErrorView
import com.example.holocron.ui.components.LoadingView

@Composable
fun DetalleScreen(id: Int, app: HolocronApp, onBack: () -> Unit) {
    val vm: DetalleViewModel = viewModel(key = "detalle-$id", factory = DetalleViewModel.Factory(app))
    val state by vm.uiState.collectAsStateWithLifecycle()
    LaunchedEffect(id) { vm.cargar(id) }

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        TextButton(onClick = onBack) { Text("← Volver") }
        when (val s = state) {
            DetalleUiState.Loading -> LoadingView()
            is DetalleUiState.Error -> ErrorView(s.mensaje, vm::reintentar)
            is DetalleUiState.Success -> {
                val d = s.detalle
                Column(Modifier.verticalScroll(rememberScrollState())) {
                    Text(d.nombre, style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.tertiary)
                    Spacer(Modifier.height(16.dp))
                    DetailLine("Altura", d.alturaCm?.let { "$it cm" } ?: "Desconocido")
                    DetailLine("Peso", d.masaKg?.let { "${it.toInt()} kg" } ?: "Desconocido")
                    DetailLine("Año de nacimiento", d.anioNacimiento.ifBlank { "Desconocido" })
                    DetailLine("Género", d.genero)
                    DetailLine("Planeta natal", d.planetaNatal)
                    Spacer(Modifier.height(12.dp))
                    Text("Películas", style = MaterialTheme.typography.titleLarge)
                    d.peliculas.forEach { Text("• $it", modifier = Modifier.padding(vertical = 4.dp)) }
                }
            }
        }
    }
}

@Composable
private fun DetailLine(label: String, value: String) {
    Column(Modifier.fillMaxWidth().padding(vertical = 7.dp)) {
        Text(label, style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.tertiary)
        Text(value, style = MaterialTheme.typography.bodyLarge)
    }
}
