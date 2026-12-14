package com.example.proyectoejemplokotiln

import retrofit2.Call
import retrofit2.http.GET

interface PokemonListaService {
    @GET("api/v2/pokemon")
    fun obtenerPokemons(): Call<PokemonRespuesta>
}