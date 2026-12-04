package com.example.holocron.data.repository

import android.util.Log
import com.example.holocron.data.mapper.*
import com.example.holocron.data.model.*
import com.example.holocron.data.remote.StarWarsApiService
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope

class StarWarsRepository(private val api: StarWarsApiService) {
    private suspend fun <T> safeCall(block: suspend () -> T): Result<T> = try {
        Result.success(block())
    } catch (e: CancellationException) {
        throw e
    } catch (e: Exception) {
        Log.e("Holocron", "Fallo de red: ${e::class.simpleName}", e)
        Result.failure(e)
    }

    suspend fun obtenerPersonajes(pagina: Int): Result<PaginaPersonajes> = safeCall {
        api.getPersonajes(pagina).toPaginaPersonajes()
    }

    suspend fun buscarPersonajes(texto: String): Result<List<Personaje>> = safeCall {
        api.buscarPersonajes(texto).results.map { it.toPersonaje() }
    }

    suspend fun obtenerDetalle(id: Int): Result<DetallePersonaje> = safeCall {
        val dto = api.getPersonaje(id)
        coroutineScope {
            val planeta = async { api.getPlaneta(dto.homeworld.idDesdeUrl()) }
            val peliculas = dto.films.map { url ->
                async { api.getPelicula(url.idDesdeUrl()) }
            }
            dto.toDetalle(
                planeta = planeta.await().name,
                peliculas = peliculas.awaitAll().map { it.title }
            )
        }
    }

    suspend fun obtenerPeliculas(): Result<List<Pelicula>> = safeCall {
        api.getPeliculas().results.map { it.toPelicula() }.sortedBy { it.episodio }
    }
}
