package com.example.holocron.ui.detalle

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

class DetalleViewModel(private val repository: StarWarsRepository) : ViewModel() {
    private val _uiState = MutableStateFlow<DetalleUiState>(DetalleUiState.Loading)
    val uiState: StateFlow<DetalleUiState> = _uiState.asStateFlow()
    private var ultimoId: Int? = null
    private var cargando = false

    fun cargar(id: Int) {
        if (ultimoId == id && (cargando || _uiState.value is DetalleUiState.Success)) return
        ultimoId = id
        cargarInterno(id)
    }

    private fun cargarInterno(id: Int) {
        cargando = true
        viewModelScope.launch {
            _uiState.value = DetalleUiState.Loading
            repository.obtenerDetalle(id).fold(
                onSuccess = { _uiState.value = DetalleUiState.Success(it) },
                onFailure = { _uiState.value = DetalleUiState.Error(it.aMensajeUsuario()) }
            )
            cargando = false
        }
    }

    fun reintentar() {
        val id = ultimoId ?: return
        cargarInterno(id)
    }

    class Factory(private val app: HolocronApp) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T =
            DetalleViewModel(app.container.repository) as T
    }
}
