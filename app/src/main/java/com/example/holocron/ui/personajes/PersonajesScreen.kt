package com.example.holocron.ui.personajes

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.holocron.HolocronApp
import com.example.holocron.ui.components.*

@Composable
fun PersonajesScreen(
    app: HolocronApp,
    onBack: () -> Unit,
    onPersonajeClick: (Int) -> Unit
) {
    val vm: PersonajesViewModel = viewModel(factory = PersonajesViewModel.Factory(app))
    val state by vm.uiState.collectAsStateWithLifecycle()
    var consulta by remember { mutableStateOf("") }

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        TextButton(onClick = onBack) { Text("← Volver") }
        Text("Personajes", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(8.dp))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedTextField(
                value = consulta, onValueChange = { consulta = it },
                modifier = Modifier.weight(1f), label = { Text("Buscar personaje") },
                singleLine = true
            )
            Button(onClick = { vm.buscar(consulta) }) { Text("Buscar") }
        }
        Spacer(Modifier.height(8.dp))
        when (val s = state) {
            PersonajesUiState.Loading -> LoadingView()
            is PersonajesUiState.Error -> ErrorView(s.mensaje, vm::reintentar)
            is PersonajesUiState.Empty -> EmptyView("Ningún registro del Holocrón coincide con «${s.consulta}».")
            is PersonajesUiState.Success -> {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(s.personajes, key = { it.id }) { personaje ->
                        ElevatedCard(
                            Modifier.fillMaxWidth().clickable { onPersonajeClick(personaje.id) }
                        ) {
                            Column(Modifier.padding(14.dp)) {
                                Text(personaje.nombre, style = MaterialTheme.typography.titleMedium)
                                Text("Género: ${personaje.genero}")
                            }
                        }
                    }
                    item {
                        if (s.errorPaginacion != null) {
                            Text(s.errorPaginacion, color = MaterialTheme.colorScheme.error)
                            TextButton(onClick = vm::cargarMas) { Text("Reintentar carga") }
                        } else if (s.cargandoMas) {
                            CircularProgressIndicator(Modifier.padding(16.dp))
                        } else if (s.hayMas) {
                            Button(onClick = vm::cargarMas, modifier = Modifier.fillMaxWidth()) {
                                Text("Cargar más")
                            }
                        }
                    }
                }
            }
        }
    }
}
