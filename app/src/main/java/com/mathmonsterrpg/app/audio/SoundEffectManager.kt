package com.mathmonsterrpg.app.audio

import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import kotlin.math.PI
import kotlin.math.sin

/**
 * 100% offline procedural retro RPG sound effects synthesizer (no external audio assets required).
 */
class SoundEffectManager {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)

    @Volatile
    var enabled: Boolean = true

    fun playCorrect() {
        playSequence(listOf(523.25 to 70, 659.25 to 90))
    }

    fun playCritical() {
        playSequence(listOf(523.25 to 60, 659.25 to 60, 783.99 to 70, 1046.50 to 120))
    }

    fun playWrong() {
        playSequence(listOf(240.0 to 110, 185.0 to 150))
    }

    fun playVictory() {
        playSequence(listOf(523.25 to 80, 659.25 to 80, 783.99 to 80, 1046.50 to 200))
    }

    fun playPurchase() {
        playSequence(listOf(659.25 to 60, 880.0 to 110))
    }

    fun playEquip() {
        playSequence(listOf(587.33 to 55, 783.99 to 65, 1174.66 to 110))
    }

    fun playSurprise() {
        playSequence(listOf(392.0 to 40, 659.25 to 50, 987.77 to 90))
    }

    fun playCardFlip() {
        playSequence(listOf(440.0 to 45))
    }

    fun playCardMatch() {
        playSequence(listOf(587.33 to 65, 880.0 to 100))
    }

    private fun playSequence(notes: List<Pair<Double, Int>>) {
        if (!enabled) return
        scope.launch {
            try {
                val sampleRate = 22050
                val totalSamples = notes.sumOf { (sampleRate * it.second) / 1000 }
                if (totalSamples <= 0) return@launch

                val pcm = ShortArray(totalSamples)
                var offset = 0
                for ((freq, durationMs) in notes) {
                    val count = (sampleRate * durationMs) / 1000
                    for (i in 0 until count) {
                        val t = i.toDouble() / sampleRate
                        // Smooth fade-in/fade-out envelope to avoid clicks
                        val env = when {
                            i < 80 -> i / 80.0
                            i > count - 120 -> ((count - i).coerceAtLeast(0)) / 120.0
                            else -> 1.0
                        }
                        val wave = sin(2.0 * PI * freq * t) * 0.35 + sin(4.0 * PI * freq * t) * 0.12
                        pcm[offset + i] = (wave * env * Short.MAX_VALUE * 0.6).toInt()
                            .coerceIn(Short.MIN_VALUE.toInt(), Short.MAX_VALUE.toInt()).toShort()
                    }
                    offset += count
                }

                val track = AudioTrack.Builder()
                    .setAudioAttributes(
                        AudioAttributes.Builder()
                            .setUsage(AudioAttributes.USAGE_GAME)
                            .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                            .build()
                    )
                    .setAudioFormat(
                        AudioFormat.Builder()
                            .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                            .setSampleRate(sampleRate)
                            .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                            .build()
                    )
                    .setBufferSizeInBytes(pcm.size * 2)
                    .setTransferMode(AudioTrack.MODE_STATIC)
                    .build()

                track.write(pcm, 0, pcm.size)
                track.play()
                val totalMs = notes.sumOf { it.second }.toLong()
                kotlinx.coroutines.delay(totalMs + 60L)
                track.stop()
                track.release()
            } catch (_: Exception) {
                // Ignore audio errors on headless/muted devices
            }
        }
    }
}
