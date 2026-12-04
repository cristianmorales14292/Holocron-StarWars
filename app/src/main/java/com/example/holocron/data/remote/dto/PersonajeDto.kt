package com.example.holocron.data.remote.dto

data class PersonajeDto(
    val name: String,
    val height: String,
    val mass: String,
    @com.google.gson.annotations.SerializedName("birth_year") val birthYear: String,
    val gender: String,
    val homeworld: String,
    val films: List<String>,
    val url: String
)
