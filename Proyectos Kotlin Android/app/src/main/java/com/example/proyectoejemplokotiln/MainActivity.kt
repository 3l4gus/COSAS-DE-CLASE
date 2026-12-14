package com.example.proyectoejemplokotiln

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.proyectoejemplokotiln.ui.theme.ProyectoEjemploKotilnTheme
import retrofit2.Call
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.Callable

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val cliente: PokemonListaService = Retrofit.Builder()
            .baseUrl("https://pokeapi.co/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(PokemonListaService::class.java)

        cliente.obtenerPokemons().enqueue(object: Callback<PokemonRespuesta> {
            override fun onResponse(
                call: Call<PokemonRespuesta?>,
                response: Response<PokemonRespuesta?>
            ) {
                println("HA IDO BIEN")
            }

            override fun onFailure(call: Call<PokemonRespuesta?>, t: Throwable){
                println("HA IDO MAL")
            }
        })
    }
}