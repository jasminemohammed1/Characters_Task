package com.example.apitask.data

import retrofit2.http.GET

interface CharacterApi {

    @GET("api/character")
    suspend fun getCharacters(): CharacterResponse
}