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

    /** 24 distinct musical jingles & dynamic SFX when the player taps their hero! */
    fun playHeroReaction(index: Int) {
        val safeIdx = ((index % 24) + 24) % 24
        val notes: List<Pair<Double, Int>> = when (safeIdx) {
            0 -> listOf(392.0 to 45, 659.25 to 55, 987.77 to 95) // 깜짝 놀람
            1 -> listOf(523.25 to 45, 659.25 to 45, 783.99 to 45, 1046.50 to 55, 1318.51 to 110) // 360° 공중제비
            2 -> listOf(523.25 to 60, 659.25 to 60, 783.99 to 60, 880.0 to 60, 783.99 to 100) // 흥겨운 댄스
            3 -> listOf(293.66 to 45, 440.0 to 45, 587.33 to 45, 880.0 to 55, 1174.66 to 120) // 로켓 발사 점프
            4 -> listOf(523.25 to 80, 523.25 to 45, 783.99 to 150) // 슈퍼 히어로 팡파레
            5 -> listOf(880.0 to 65, 783.99 to 65, 880.0 to 65, 1046.50 to 120) // 하트 뿅뿅 애교
            6 -> listOf(523.25 to 40, 587.33 to 40, 659.25 to 40, 783.99 to 40, 880.0 to 40, 1046.50 to 100) // 별빛 마법 하프
            7 -> listOf(659.25 to 75, 587.33 to 75, 659.25 to 110) // 부끄부끄 쑥스러움
            8 -> listOf(329.63 to 80, 392.0 to 80, 493.88 to 80, 587.33 to 120) // 기지개 쭉쭉
            9 -> listOf(1174.66 to 35, 880.0 to 35, 1318.51 to 35, 1567.98 to 90) // 번개 대시 질주
            10 -> listOf(587.33 to 100, 493.88 to 100, 392.0 to 140) // 졸림 하품
            11 -> listOf(196.0 to 70, 246.94 to 70, 293.66 to 110) // 웅장한 용사의 포효
            12 -> listOf(1046.50 to 45, 1318.51 to 95) // 윙크 찡긋
            13 -> listOf(587.33 to 35, 698.46 to 35, 587.33 to 35, 698.46 to 35, 880.0 to 90) // 720° 팽이 회전
            14 -> listOf(659.25 to 45, 783.99 to 45, 1046.50 to 45, 783.99 to 45, 1318.51 to 120) // 폭죽 팡팡 축제
            15 -> listOf(523.25 to 35, 587.33 to 35, 659.25 to 35, 698.46 to 35, 783.99 to 35, 880.0 to 35, 987.77 to 35, 1046.50 to 95) // 무지개 도레미파솔라시도!
            16 -> listOf(880.0 to 30, 440.0 to 30, 1174.66 to 80) // 닌자 분신술
            17 -> listOf(523.25 to 100, 659.25 to 100, 493.88 to 130) // 달빛 세레나데
            18 -> listOf(349.23 to 45, 440.0 to 45, 523.25 to 45, 698.46 to 55, 880.0 to 110) // 파워업 충전
            19 -> listOf(783.99 to 50, 987.77 to 50, 783.99 to 50, 1046.50 to 90) // 재잘재잘 노래
            20 -> listOf(587.33 to 70, 783.99 to 70, 987.77 to 70, 1174.66 to 140) // 황금 왕관 행진
            21 -> listOf(440.0 to 60, 554.37 to 60, 659.25 to 60, 554.37 to 60, 880.0 to 110) // 우주 무중력 둥실
            22 -> listOf(261.63 to 45, 523.25 to 45, 392.0 to 45, 659.25 to 45, 783.99 to 95) // 리듬 비트박스
            else -> listOf(783.99 to 55, 1046.50 to 130) // 천재 번뜩임 유레카!
        }
        playCached("hero_react_$safeIdx", notes)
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
