package com.example.apitask.uii.character_screen.state

import com.example.apitask.data.Character

data class CharacterState(

    val isLoading: Boolean = false,

    val characters: List<Character> = emptyList(),

    val error: String? = null
)