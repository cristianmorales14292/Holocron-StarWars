package com.example.holocron.ui.peliculas

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.holocron.HolocronApp
import com.example.holocron.data.repository.StarWarsRepository
import com.example.holocron.ui.components.aMensajeUsuario
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class PeliculasViewModel(private val repository: StarWarsRepository) : ViewModel() {
    private val _uiState = MutableStateFlow<PeliculasUiState>(PeliculasUiState.Loading)
    val uiState: StateFlow<PeliculasUiState> = _uiState.asStateFlow()

    init { cargar() }

    private fun cargar() {
        viewModelScope.launch {
            _uiState.value = PeliculasUiState.Loading
            repository.obtenerPeliculas().fold(
                onSuccess = { _uiState.value = PeliculasUiState.Success(it) },
                onFailure = { _uiState.value = PeliculasUiState.Error(it.aMensajeUsuario()) }
            )
        }
    }

    fun reintentar() = cargar()

    class Factory(private val app: HolocronApp) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T =
            PeliculasViewModel(app.container.repository) as T
    }
}
