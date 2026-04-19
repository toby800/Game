package com.example.morsecode.audio

import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.isActive
import kotlinx.coroutines.withContext
import kotlin.coroutines.coroutineContext
import kotlin.math.PI
import kotlin.math.sin

class MorseAudioPlayer {
    private val sampleRate = 44100
    private val frequency = 700.0
    private val dotMs = 80
    private val dashMs = 240
    private val gapMs = 80

    suspend fun playMorse(morse: String) = withContext(Dispatchers.IO) {
        for (symbol in morse) {
            if (!coroutineContext.isActive) break
            when (symbol) {
                '.' -> playTone(dotMs)
                '-' -> playTone(dashMs)
            }
            Thread.sleep(gapMs.toLong())
        }
    }

    private fun playTone(durationMs: Int) {
        val numSamples = sampleRate * durationMs / 1000
        val samples = ShortArray(numSamples) { i ->
            val envelope = when {
                i < 100 -> i / 100.0
                i > numSamples - 100 -> (numSamples - i) / 100.0
                else -> 1.0
            }
            (sin(2 * PI * frequency * i / sampleRate) * envelope * Short.MAX_VALUE).toInt().toShort()
        }

        val audioTrack = AudioTrack.Builder()
            .setAudioAttributes(
                AudioAttributes.Builder()
                    .setUsage(AudioAttributes.USAGE_MEDIA)
                    .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                    .build()
            )
            .setAudioFormat(
                AudioFormat.Builder()
                    .setSampleRate(sampleRate)
                    .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                    .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                    .build()
            )
            .setBufferSizeInBytes(numSamples * 2)
            .setTransferMode(AudioTrack.MODE_STATIC)
            .build()

        audioTrack.write(samples, 0, numSamples)
        audioTrack.play()
        Thread.sleep(durationMs.toLong())
        audioTrack.stop()
        audioTrack.release()
    }
}
