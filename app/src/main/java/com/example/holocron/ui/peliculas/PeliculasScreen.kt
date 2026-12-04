package com.example.holocron.ui.peliculas

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.holocron.HolocronApp
import com.example.holocron.ui.components.ErrorView
import com.example.holocron.ui.components.LoadingView

@Composable
fun PeliculasScreen(app: HolocronApp, onBack: () -> Unit) {
    val vm: PeliculasViewModel = viewModel(factory = PeliculasViewModel.Factory(app))
    val state by vm.uiState.collectAsStateWithLifecycle()
    Column(Modifier.fillMaxSize().padding(16.dp)) {
        TextButton(onClick = onBack) { Text("← Volver") }
        Text("Películas", style = MaterialTheme.typography.headlineMedium)
        when (val s = state) {
            PeliculasUiState.Loading -> LoadingView()
            is PeliculasUiState.Error -> ErrorView(s.mensaje, vm::reintentar)
            is PeliculasUiState.Success -> LazyColumn(
                contentPadding = PaddingValues(top = 12.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(s.peliculas, key = { it.id }) { pelicula ->
                    ElevatedCard(Modifier.fillMaxWidth()) {
                        Column(Modifier.padding(16.dp)) {
                            Text("Episodio ${pelicula.episodio} — ${pelicula.titulo}",
                                style = MaterialTheme.typography.titleMedium)
                            Text("Director: ${pelicula.director}")
                            Text("Estreno: ${pelicula.fechaEstreno}")
                        }
                    }
                }
            }
        }
    }
}
