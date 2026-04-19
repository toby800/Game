package com.example.morsecode.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Composable
fun MorseSymbol(
    morse: String,
    color: Color,
    dotSize: Dp = 10.dp,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        for (symbol in morse) {
            when (symbol) {
                '.' -> Box(
                    modifier = Modifier
                        .size(dotSize)
                        .background(color, CircleShape)
                )
                '-' -> Box(
                    modifier = Modifier
                        .height(dotSize)
                        .width(dotSize * 2.8f)
                        .background(color, RoundedCornerShape(dotSize / 2))
                )
            }
        }
    }
}
