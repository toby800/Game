package com.example.morsecode.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.morsecode.audio.MorseAudioPlayer
import com.example.morsecode.data.MorseCode
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch

class LearnViewModel : ViewModel() {
    private val audioPlayer = MorseAudioPlayer()
    private var playJob: Job? = null

    val entries = MorseCode.allEntries

    fun playMorse(morse: String) {
        playJob?.cancel()
        playJob = viewModelScope.launch {
            audioPlayer.playMorse(morse)
        }
    }

    override fun onCleared() {
        super.onCleared()
        playJob?.cancel()
    }
}
