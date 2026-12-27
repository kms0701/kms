package com.mathmonsterrpg.app.audio

import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch
import java.util.concurrent.ConcurrentHashMap
import kotlin.math.PI
import kotlin.math.sin

/**
 * 100% offline procedural retro RPG sound effects synthesizer (no external audio assets required).
 * Synthesized PCM buffers are cached in memory for zero-CPU replay.
 */
class SoundEffectManager {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
    private val pcmCache = ConcurrentHashMap<String, ShortArray>()

    @Volatile
    var enabled: Boolean = true

    fun playCorrect() {
        playCached("correct", listOf(523.25 to 70, 659.25 to 90))
    }

    fun playCritical() {
        playCached("critical", listOf(523.25 to 60, 659.25 to 60, 783.99 to 70, 1046.50 to 120))
    }

    fun playWrong() {
        playCached("wrong", listOf(240.0 to 110, 185.0 to 150))
    }

    fun playVictory() {
        playCached("victory", listOf(523.25 to 80, 659.25 to 80, 783.99 to 80, 1046.50 to 200))
    }

    fun playPurchase() {
        playCached("purchase", listOf(659.25 to 60, 880.0 to 110))
    }

    fun playEquip() {
        playCached("equip", listOf(587.33 to 55, 783.99 to 65, 1174.66 to 110))
    }

    fun playSurprise() {
        playCached("surprise", listOf(392.0 to 40, 659.25 to 50, 987.77 to 90))
    }

    fun playCardFlip() {
        playCached("card_flip", listOf(440.0 to 45))
    }

    fun playCardMatch() {
        playCached("card_match", listOf(587.33 to 65, 880.0 to 100))
    }

    fun release() {
        scope.cancel()
        pcmCache.clear()
    }

    private fun synthesize(notes: List<Pair<Double, Int>>): ShortArray {
        val sampleRate = 22050
        val totalSamples = notes.sumOf { (sampleRate * it.second) / 1000 }
        if (totalSamples <= 0) return ShortArray(0)
        val pcm = ShortArray(totalSamples)
        var offset = 0
        for ((freq, durationMs) in notes) {
            val count = (sampleRate * durationMs) / 1000
            for (i in 0 until count) {
                val t = i.toDouble() / sampleRate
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
        return pcm
    }

    private fun playCached(key: String, notes: List<Pair<Double, Int>>) {
        if (!enabled) return
        scope.launch {
            var track: AudioTrack? = null
            try {
                val sampleRate = 22050
                val pcm = pcmCache.getOrPut(key) { synthesize(notes) }
                if (pcm.isEmpty()) return@launch

                track = AudioTrack.Builder()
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
            } catch (_: Exception) {
                // Ignore audio errors on headless/muted devices
            } finally {
                try {
                    track?.release()
                } catch (_: Exception) {
                }
            }
        }
    }
}
