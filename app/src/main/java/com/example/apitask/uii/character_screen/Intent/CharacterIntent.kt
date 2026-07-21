package com.example.apitask.intent

sealed class CharacterIntent {

    object LoadCharacters : CharacterIntent()

    object RefreshCharacters : CharacterIntent()
}