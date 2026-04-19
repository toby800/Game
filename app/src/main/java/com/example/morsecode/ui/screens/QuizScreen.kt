package com.example.morsecode.ui.screens

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.morsecode.ui.components.MorseSymbol
import com.example.morsecode.ui.theme.MorseDark
import com.example.morsecode.ui.theme.MorseDarkCard
import com.example.morsecode.ui.theme.MorseGreen
import com.example.morsecode.ui.theme.MorseRed
import com.example.morsecode.viewmodel.QuizViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuizScreen(navController: NavController, viewModel: QuizViewModel = viewModel()) {
    val state by viewModel.state.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("QUIZ", style = MaterialTheme.typography.titleLarge) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    Column(
                        horizontalAlignment = Alignment.End,
                        modifier = Modifier.padding(end = 16.dp)
                    ) {
                        Text(
                            text = "${state.score}/${state.total}",
                            color = MaterialTheme.colorScheme.primary,
                            style = MaterialTheme.typography.titleLarge
                        )
                        if (state.streak >= 3) {
                            Text(
                                text = "🔥 ${state.streak}",
                                fontSize = 11.sp,
                                color = MaterialTheme.colorScheme.secondary
                            )
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MorseDark,
                    titleContentColor = MaterialTheme.colorScheme.primary,
                    navigationIconContentColor = MaterialTheme.colorScheme.primary
                )
            )
        },
        containerColor = MorseDark
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "Which letter is this?",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
            )

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .background(MorseDarkCard)
                    .padding(40.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    MorseSymbol(
                        morse = state.morseCode,
                        color = MaterialTheme.colorScheme.primary,
                        dotSize = 16.dp
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = state.morseCode,
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f),
                        letterSpacing = 4.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            val cols = state.options.chunked(2)
            cols.forEach { row ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    row.forEach { option ->
                        val buttonColor = when {
                            state.selectedAnswer == null -> MorseDarkCard
                            option == state.correctAnswer -> MorseGreen.copy(alpha = 0.3f)
                            option == state.selectedAnswer -> MorseRed.copy(alpha = 0.3f)
                            else -> MorseDarkCard
                        }
                        val textColor = when {
                            state.selectedAnswer == null -> MaterialTheme.colorScheme.primary
                            option == state.correctAnswer -> MorseGreen
                            option == state.selectedAnswer -> MorseRed
                            else -> MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f)
                        }

                        Button(
                            onClick = { viewModel.selectAnswer(option) },
                            enabled = state.selectedAnswer == null,
                            modifier = Modifier
                                .weight(1f)
                                .height(80.dp),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = buttonColor,
                                contentColor = textColor,
                                disabledContainerColor = buttonColor,
                                disabledContentColor = textColor
                            )
                        ) {
                            Text(
                                text = option.toString(),
                                fontSize = 36.sp,
                                fontFamily = MaterialTheme.typography.headlineLarge.fontFamily
                            )
                        }
                    }
                }
            }

            if (state.selectedAnswer != null) {
                Spacer(modifier = Modifier.height(8.dp))
                val resultText = if (state.selectedAnswer == state.correctAnswer) "CORRECT!" else "WRONG — It's  ${state.correctAnswer}"
                val resultColor = if (state.selectedAnswer == state.correctAnswer) MorseGreen else MorseRed
                Text(
                    text = resultText,
                    style = MaterialTheme.typography.titleLarge,
                    color = resultColor,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(8.dp))
                Button(
                    onClick = { viewModel.nextQuestion() },
                    modifier = Modifier.fillMaxWidth().height(52.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                        contentColor = MorseDark
                    )
                ) {
                    Text("NEXT QUESTION →", style = MaterialTheme.typography.titleLarge)
                }
            }
        }
    }
}
