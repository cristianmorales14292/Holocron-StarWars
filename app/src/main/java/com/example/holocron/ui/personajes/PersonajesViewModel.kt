package com.example.holocron.ui.personajes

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

class PersonajesViewModel(private val repository: StarWarsRepository) : ViewModel() {
    private val _uiState = MutableStateFlow<PersonajesUiState>(PersonajesUiState.Loading)
    val uiState: StateFlow<PersonajesUiState> = _uiState.asStateFlow()
    private var paginaActual = 1
    private var ultimaConsulta = ""
    private var ultimaOperacionFueBusqueda = false

    init { cargarPrimeraPagina() }

    private fun cargarPrimeraPagina() {
        ultimaOperacionFueBusqueda = false
        viewModelScope.launch {
            _uiState.value = PersonajesUiState.Loading
            paginaActual = 1
            repository.obtenerPersonajes(1).fold(
                onSuccess = { _uiState.value = PersonajesUiState.Success(it.personajes, it.hayMas) },
                onFailure = { _uiState.value = PersonajesUiState.Error(it.aMensajeUsuario()) }
            )
        }
    }

    fun cargarMas() {
        val actual = _uiState.value as? PersonajesUiState.Success ?: return
        if (!actual.hayMas || actual.cargandoMas) return
        viewModelScope.launch {
            _uiState.value = actual.copy(cargandoMas = true, errorPaginacion = null)
            val resultado = repository.obtenerPersonajes(paginaActual + 1)
            resultado.fold(
                onSuccess = {
                    paginaActual++
                    _uiState.value = actual.copy(
                        personajes = actual.personajes + it.personajes,
                        hayMas = it.hayMas,
                        cargandoMas = false,
                        errorPaginacion = null
                    )
                },
                onFailure = {
                    _uiState.value = actual.copy(
                        cargandoMas = false,
                        errorPaginacion = it.aMensajeUsuario()
                    )
                }
            )
        }
    }

    fun buscar(texto: String) {
        val consulta = texto.trim()
        ultimaConsulta = consulta
        if (consulta.isBlank()) {
            cargarPrimeraPagina()
            return
        }
        ultimaOperacionFueBusqueda = true
        viewModelScope.launch {
            _uiState.value = PersonajesUiState.Loading
            repository.buscarPersonajes(consulta).fold(
                onSuccess = { lista ->
                    _uiState.value = if (lista.isEmpty()) PersonajesUiState.Empty(consulta)
                    else PersonajesUiState.Success(lista, hayMas = false)
                },
                onFailure = { _uiState.value = PersonajesUiState.Error(it.aMensajeUsuario()) }
            )
        }
    }

    fun reintentar() {
        if (ultimaOperacionFueBusqueda) buscar(ultimaConsulta) else cargarPrimeraPagina()
    }

    class Factory(private val app: HolocronApp) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T =
            PersonajesViewModel(app.container.repository) as T
    }
}
