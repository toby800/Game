package com.example.morsecode.viewmodel

import androidx.lifecycle.ViewModel
import com.example.morsecode.data.MorseCode
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class QuizState(
    val morseCode: String = "",
    val correctAnswer: Char = 'A',
    val options: List<Char> = emptyList(),
    val selectedAnswer: Char? = null,
    val score: Int = 0,
    val total: Int = 0,
    val streak: Int = 0
)

class QuizViewModel : ViewModel() {
    private val allEntries = MorseCode.allEntries
    private val _state = MutableStateFlow(QuizState())
    val state: StateFlow<QuizState> = _state.asStateFlow()

    init {
        nextQuestion()
    }

    fun nextQuestion() {
        val correct = allEntries.random()
        val wrong = allEntries
            .filter { it.key != correct.key }
            .shuffled()
            .take(3)
            .map { it.key }
        val options = (wrong + correct.key).shuffled()

        _state.value = QuizState(
            morseCode = correct.value,
            correctAnswer = correct.key,
            options = options,
            selectedAnswer = null,
            score = _state.value.score,
            total = _state.value.total,
            streak = _state.value.streak
        )
    }

    fun selectAnswer(answer: Char) {
        if (_state.value.selectedAnswer != null) return
        val correct = answer == _state.value.correctAnswer
        _state.value = _state.value.copy(
            selectedAnswer = answer,
            score = if (correct) _state.value.score + 1 else _state.value.score,
            total = _state.value.total + 1,
            streak = if (correct) _state.value.streak + 1 else 0
        )
    }
}
