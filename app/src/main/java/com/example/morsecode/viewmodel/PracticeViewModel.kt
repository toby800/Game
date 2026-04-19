package com.example.morsecode.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.morsecode.audio.MorseAudioPlayer
import com.example.morsecode.data.MorseCode
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

enum class PracticeResult { NONE, CORRECT, WRONG }

data class PracticeState(
    val currentChar: Char = 'A',
    val currentMorse: String = ".-",
    val userInput: String = "",
    val result: PracticeResult = PracticeResult.NONE,
    val score: Int = 0,
    val attempts: Int = 0
)

class PracticeViewModel : ViewModel() {
    private val audioPlayer = MorseAudioPlayer()
    private var playJob: Job? = null
    private val entries = MorseCode.allEntries.shuffled()
    private var currentIndex = 0

    private val _state = MutableStateFlow(PracticeState())
    val state: StateFlow<PracticeState> = _state.asStateFlow()

    init {
        loadCurrentChar()
    }

    private fun loadCurrentChar() {
        val entry = entries[currentIndex % entries.size]
        _state.value = _state.value.copy(
            currentChar = entry.key,
            currentMorse = entry.value,
            userInput = "",
            result = PracticeResult.NONE
        )
    }

    fun appendDot() {
        if (_state.value.result != PracticeResult.NONE) return
        _state.value = _state.value.copy(userInput = _state.value.userInput + ".")
        playJob?.cancel()
        playJob = viewModelScope.launch { audioPlayer.playMorse(".") }
    }

    fun appendDash() {
        if (_state.value.result != PracticeResult.NONE) return
        _state.value = _state.value.copy(userInput = _state.value.userInput + "-")
        playJob?.cancel()
        playJob = viewModelScope.launch { audioPlayer.playMorse("-") }
    }

    fun deleteLast() {
        if (_state.value.result != PracticeResult.NONE) return
        val input = _state.value.userInput
        if (input.isNotEmpty()) {
            _state.value = _state.value.copy(userInput = input.dropLast(1))
        }
    }

    fun checkAnswer() {
        val state = _state.value
        if (state.userInput.isEmpty() || state.result != PracticeResult.NONE) return
        val correct = state.userInput == state.currentMorse
        _state.value = state.copy(
            result = if (correct) PracticeResult.CORRECT else PracticeResult.WRONG,
            score = if (correct) state.score + 1 else state.score,
            attempts = state.attempts + 1
        )
    }

    fun nextChar() {
        currentIndex++
        loadCurrentChar()
    }

    fun playCurrentMorse() {
        playJob?.cancel()
        playJob = viewModelScope.launch { audioPlayer.playMorse(_state.value.currentMorse) }
    }

    override fun onCleared() {
        super.onCleared()
        playJob?.cancel()
    }
}
