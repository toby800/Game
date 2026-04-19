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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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
import com.example.morsecode.viewmodel.PracticeResult
import com.example.morsecode.viewmodel.PracticeViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PracticeScreen(navController: NavController, viewModel: PracticeViewModel = viewModel()) {
    val state by viewModel.state.collectAsState()

    val cardColor by animateColorAsState(
        targetValue = when (state.result) {
            PracticeResult.CORRECT -> MorseGreen.copy(alpha = 0.2f)
            PracticeResult.WRONG -> MorseRed.copy(alpha = 0.2f)
            PracticeResult.NONE -> MorseDarkCard
        },
        animationSpec = tween(300),
        label = "card_color"
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("PRACTICE", style = MaterialTheme.typography.titleLarge) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    Text(
                        text = "${state.score}/${state.attempts}",
                        color = MaterialTheme.colorScheme.primary,
                        style = MaterialTheme.typography.titleLarge,
                        modifier = Modifier.padding(end = 16.dp)
                    )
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
                text = "Enter Morse code for:",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
            )

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .background(cardColor)
                    .padding(32.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = state.currentChar.toString(),
                        fontSize = 80.sp,
                        color = when (state.result) {
                            PracticeResult.CORRECT -> MorseGreen
                            PracticeResult.WRONG -> MorseRed
                            PracticeResult.NONE -> MaterialTheme.colorScheme.primary
                        },
                        fontFamily = MaterialTheme.typography.headlineLarge.fontFamily
                    )
                    if (state.result == PracticeResult.WRONG) {
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Answer: ${state.currentMorse}",
                            color = MorseRed,
                            style = MaterialTheme.typography.bodyLarge
                        )
                        MorseSymbol(
                            morse = state.currentMorse,
                            color = MorseRed,
                            dotSize = 12.dp
                        )
                    }
                    if (state.result == PracticeResult.CORRECT) {
                        Text(
                            text = "CORRECT!",
                            color = MorseGreen,
                            style = MaterialTheme.typography.titleLarge
                        )
                    }
                }
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                IconButton(onClick = { viewModel.playCurrentMorse() }) {
                    Icon(
                        Icons.Default.PlayArrow,
                        contentDescription = "Hint",
                        tint = MaterialTheme.colorScheme.secondary
                    )
                }
                Text(
                    text = "tap for audio hint",
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f),
                    fontSize = 12.sp
                )
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(72.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(MorseDarkCard),
                contentAlignment = Alignment.Center
            ) {
                if (state.userInput.isEmpty()) {
                    Text(
                        text = "tap · or − below",
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f),
                        textAlign = TextAlign.Center
                    )
                } else {
                    MorseSymbol(
                        morse = state.userInput,
                        color = MaterialTheme.colorScheme.primary,
                        dotSize = 14.dp
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                InputButton(
                    text = "·",
                    modifier = Modifier.weight(1f),
                    enabled = state.result == PracticeResult.NONE,
                    onClick = { viewModel.appendDot() }
                )
                InputButton(
                    text = "−",
                    modifier = Modifier.weight(1f),
                    enabled = state.result == PracticeResult.NONE,
                    onClick = { viewModel.appendDash() }
                )
                InputButton(
                    text = "⌫",
                    modifier = Modifier.weight(0.7f),
                    enabled = state.result == PracticeResult.NONE && state.userInput.isNotEmpty(),
                    containerColor = MorseDarkCard,
                    onClick = { viewModel.deleteLast() }
                )
            }

            if (state.result == PracticeResult.NONE) {
                Button(
                    onClick = { viewModel.checkAnswer() },
                    enabled = state.userInput.isNotEmpty(),
                    modifier = Modifier.fillMaxWidth().height(52.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                        contentColor = MorseDark
                    )
                ) {
                    Text("CHECK", style = MaterialTheme.typography.titleLarge)
                }
            } else {
                Button(
                    onClick = { viewModel.nextChar() },
                    modifier = Modifier.fillMaxWidth().height(52.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                        contentColor = MorseDark
                    )
                ) {
                    Text("NEXT →", style = MaterialTheme.typography.titleLarge)
                }
            }
        }
    }
}

@Composable
fun InputButton(
    text: String,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    containerColor: Color = MorseDarkCard,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        enabled = enabled,
        modifier = modifier.height(64.dp),
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = containerColor,
            contentColor = MaterialTheme.colorScheme.primary,
            disabledContainerColor = containerColor.copy(alpha = 0.3f),
            disabledContentColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.3f)
        )
    ) {
        Text(text, fontSize = 28.sp)
    }
}
