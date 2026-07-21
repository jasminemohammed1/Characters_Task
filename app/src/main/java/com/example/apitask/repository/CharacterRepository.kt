package com.example.apitask.repository
import com.example.apitask.data.Character
import com.example.apitask.data.RetrofitClient


class CharacterRepository {
    suspend fun getCharacters(): List<Character> {

        return RetrofitClient.api
            .getCharacters()
            .results

    }
}