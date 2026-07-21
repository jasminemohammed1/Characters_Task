package com.example.apitask.uii.character_screen.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.apitask.intent.CharacterIntent
import com.example.apitask.repository.CharacterRepository
import com.example.apitask.uii.character_screen.state.CharacterState
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class CharacterViewModel : ViewModel() {

    private val repository = CharacterRepository()

    init {
        processIntent(CharacterIntent.LoadCharacters)
    }

    var state by mutableStateOf(CharacterState())
        private set

    fun processIntent(intent: CharacterIntent) {

        when (intent) {

            CharacterIntent.LoadCharacters -> {
                loadCharacters()
            }

            CharacterIntent.RefreshCharacters -> {
                loadCharacters()
            }
        }
    }

    private fun loadCharacters() {

        viewModelScope.launch(Dispatchers.IO) {

            state = state.copy(
                isLoading = true,
                error = null
            )

            try {

                val characters = repository.getCharacters()

                state = state.copy(
                    isLoading = false,
                    characters = characters
                )

            } catch (e: Exception) {
                state = state.copy(
                    isLoading = false,
                    error = e.message ?: "Failed to load characters"
                )

            }
        }
    }
}