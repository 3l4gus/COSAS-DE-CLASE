package com.example.proyectoejemplokotiln

data class PokemonRespuesta (
    val count: Int,
    val results: List<Pokemon>
)

data class Pokemon(
    val name: String,
    val url: String
)

