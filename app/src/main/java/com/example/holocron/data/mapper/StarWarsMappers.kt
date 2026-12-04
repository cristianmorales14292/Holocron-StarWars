package com.example.holocron.data.mapper

import com.example.holocron.data.model.*
import com.example.holocron.data.remote.dto.*

fun String.idDesdeUrl(): Int = trimEnd('/').substringAfterLast('/').toInt()
fun String.aDoubleONull(): Double? = replace(",", "").toDoubleOrNull()
fun String.aIntONull(): Int? = replace(",", "").toIntOrNull()

fun PersonajeDto.toPersonaje() = Personaje(
    id = url.idDesdeUrl(),
    nombre = name,
    genero = gender
)

fun PageDto<PersonajeDto>.toPaginaPersonajes() =
    PaginaPersonajes(results.map { it.toPersonaje() }, next != null)

fun PersonajeDto.toDetalle(planeta: String, peliculas: List<String>) = DetallePersonaje(
    id = url.idDesdeUrl(),
    nombre = name,
    alturaCm = height.aIntONull(),
    masaKg = mass.aDoubleONull(),
    anioNacimiento = birthYear,
    genero = gender,
    planetaNatal = planeta,
    peliculas = peliculas
)

fun PeliculaDto.toPelicula() = Pelicula(
    id = url.idDesdeUrl(),
    episodio = episodeId,
    titulo = title,
    director = director,
    fechaEstreno = releaseDate
)
