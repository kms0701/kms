package com.mathmonsterrpg.app.audio

import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import android.util.LruCache
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.util.concurrent.atomic.AtomicInteger
import kotlin.math.PI
import kotlin.math.exp
import kotlin.math.sin

/**
 * 100% offline multi-timbre procedural RPG synthesizer & gentle polyphonic BGM engine.
 * Uses a bounded LRU cache for SFX and a memory-optimized 16kHz seamless BGM loop.
 */
class SoundEffectManager {
    private enum class Timbre {
        BELL_CHIME,      // 맑은 오르골·실로폰 벨
        WARM_PIANO,      // 따뜻한 일렉트릭 피아노
        MARIMBA,         // 통통 튀는 우드 마림바
        BRASS_FANFARE,   // 경쾌한 팡파레 브라스
        SYNTH_SPARKLE,   // 반짝이는 마법 신스 하프
        SOFT_BASS_BOING  // 부드러운 코믹 보잉
    }

    private data class Note(
        val freq: Double,
        val durationMs: Int,
        val timbre: Timbre = Timbre.BELL_CHIME,
        val endFreq: Double = freq,
        val volume: Double = 0.62
    )

    private val sampleRate = 22050
    private val bgmSampleRate = 16000
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
    private val pcmCache = object : LruCache<String, ShortArray>(16) {}
    private val correctCounter = AtomicInteger(0)

    private val bgmLock = Any()
    @Volatile
    private var bgmPcm: ShortArray? = null
    private var bgmTrack: AudioTrack? = null
    @Volatile
    private var isAppPaused: Boolean = false

    @Volatile
    var enabled: Boolean = true
        set(value) {
            synchronized(bgmLock) { field = value }
            refreshBgmState()
        }

    @Volatile
    var bgmEnabled: Boolean = true
        set(value) {
            synchronized(bgmLock) { field = value }
            refreshBgmState()
        }

    fun startBgm() {
        refreshBgmState()
    }

    fun setAppPaused(paused: Boolean) {
        synchronized(bgmLock) { isAppPaused = paused }
        refreshBgmState()
    }

    private fun refreshBgmState() {
        scope.launch {
            synchronized(bgmLock) {
                val shouldPlay = enabled && bgmEnabled && !isAppPaused
                if (!shouldPlay) {
                    stopBgmLocked()
                    if (!enabled || !bgmEnabled) {
                        bgmPcm = null // Reclaim BGM buffer immediately when user disables BGM/sound
                    }
                    return@launch
                }
                if (bgmTrack?.playState == AudioTrack.PLAYSTATE_PLAYING) {
                    return@launch
                }
                var track: AudioTrack? = null
                try {
                    val pcm = bgmPcm ?: synthesizeCalmBgm().also { bgmPcm = it }
                    if (pcm.isEmpty()) return@launch
                    stopBgmLocked()
                    track = AudioTrack.Builder()
                        .setAudioAttributes(
                            AudioAttributes.Builder()
                                .setUsage(AudioAttributes.USAGE_GAME)
                                .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                                .build()
                        )
                        .setAudioFormat(
                            AudioFormat.Builder()
                                .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                                .setSampleRate(bgmSampleRate)
                                .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                                .build()
                        )
                        .setBufferSizeInBytes(pcm.size * 2)
                        .setTransferMode(AudioTrack.MODE_STATIC)
                        .build()

                    if (track.state != AudioTrack.STATE_INITIALIZED) {
                        track.release()
                        return@launch
                    }
                    track.write(pcm, 0, pcm.size)
                    track.setLoopPoints(0, pcm.size, -1)
                    track.play()
                    bgmTrack = track
                } catch (_: Exception) {
                    try {
                        track?.release()
                    } catch (_: Exception) {
                    }
                    // Ignore audio errors on headless/muted devices
                }
            }
        }
    }

    private fun stopBgmLocked() {
        val track = bgmTrack ?: return
        bgmTrack = null
        try {
            if (track.playState == AudioTrack.PLAYSTATE_PLAYING) {
                track.stop()
            }
        } catch (_: Exception) {
        }
        try {
            track.release()
        } catch (_: Exception) {
        }
    }

    /** 4 rotating cheerful chime variations so repeated correct answers feel fresh & lively! */
    fun playCorrect() {
        val variant = correctCounter.getAndIncrement() % 4
        val notes = when (variant) {
            0 -> listOf(
                Note(523.25, 65, Timbre.BELL_CHIME),
                Note(659.25, 70, Timbre.BELL_CHIME),
                Note(783.99, 115, Timbre.BELL_CHIME)
            )
            1 -> listOf(
                Note(587.33, 65, Timbre.MARIMBA),
                Note(739.99, 70, Timbre.BELL_CHIME),
                Note(880.00, 115, Timbre.BELL_CHIME)
            )
            2 -> listOf(
                Note(659.25, 60, Timbre.SYNTH_SPARKLE),
                Note(783.99, 65, Timbre.SYNTH_SPARKLE),
                Note(1046.50, 120, Timbre.BELL_CHIME)
            )
            else -> listOf(
                Note(523.25, 55, Timbre.MARIMBA),
                Note(783.99, 65, Timbre.BELL_CHIME),
                Note(1046.50, 125, Timbre.SYNTH_SPARKLE)
            )
        }
        playCached("correct_$variant", notes)
    }

    fun playCritical() {
        playCached(
            "critical",
            listOf(
                Note(523.25, 55, Timbre.BRASS_FANFARE),
                Note(659.25, 55, Timbre.BRASS_FANFARE),
                Note(783.99, 65, Timbre.SYNTH_SPARKLE),
                Note(1046.50, 80, Timbre.SYNTH_SPARKLE),
                Note(1318.51, 145, Timbre.BELL_CHIME, volume = 0.70)
            )
        )
    }

    fun playWrong() {
        playCached(
            "wrong",
            listOf(
                Note(310.0, 95, Timbre.SOFT_BASS_BOING, endFreq = 250.0, volume = 0.55),
                Note(235.0, 155, Timbre.SOFT_BASS_BOING, endFreq = 175.0, volume = 0.55)
            )
        )
    }

    /** Full triumphant 14-note RPG Victory Fanfare Song when defeating a monster! */
    fun playVictory() {
        playCached(
            "victory_song",
            listOf(
                Note(523.25, 85, Timbre.BRASS_FANFARE),   // 빠
                Note(523.25, 85, Timbre.BRASS_FANFARE),   // 빠
                Note(523.25, 85, Timbre.BRASS_FANFARE),   // 빠
                Note(523.25, 220, Timbre.BRASS_FANFARE),  // 밤~
                Note(415.30, 180, Timbre.BRASS_FANFARE),  // 빠
                Note(466.16, 180, Timbre.BRASS_FANFARE),  // 밤
                Note(523.25, 130, Timbre.BRASS_FANFARE),  // 빠
                Note(466.16, 90, Timbre.BELL_CHIME),      // 바
                Note(523.25, 280, Timbre.BRASS_FANFARE, volume = 0.70), // 밤!!
                Note(659.25, 95, Timbre.BELL_CHIME),      // 띠
                Note(783.99, 95, Timbre.BELL_CHIME),      // 리
                Note(1046.50, 120, Timbre.SYNTH_SPARKLE), // 링
                Note(1318.51, 130, Timbre.SYNTH_SPARKLE), // 반짝
                Note(1046.50, 320, Timbre.SYNTH_SPARKLE, volume = 0.74) // 짜잔~!!
            )
        )
    }

    fun playPurchase() {
        playCached(
            "purchase",
            listOf(
                Note(987.77, 55, Timbre.BELL_CHIME),
                Note(1318.51, 130, Timbre.BELL_CHIME, volume = 0.68)
            )
        )
    }

    fun playEquip() {
        playCached(
            "equip",
            listOf(
                Note(523.25, 45, Timbre.SYNTH_SPARKLE),
                Note(659.25, 45, Timbre.SYNTH_SPARKLE),
                Note(783.99, 55, Timbre.SYNTH_SPARKLE),
                Note(1046.50, 65, Timbre.BELL_CHIME),
                Note(1318.51, 125, Timbre.BELL_CHIME, volume = 0.68)
            )
        )
    }

    fun playSurprise() {
        playCached(
            "surprise",
            listOf(
                Note(392.0, 45, Timbre.MARIMBA, endFreq = 523.25),
                Note(659.25, 50, Timbre.BELL_CHIME),
                Note(987.77, 95, Timbre.SYNTH_SPARKLE)
            )
        )
    }

    /** Species-specific animal & nature cry sounds for coloring completion and hero makeover! */
    fun playColoringCry(cryId: String) {
        val notes = when (cryId) {
            "cat" -> listOf( // 야옹~ 냐옹!
                Note(520.0, 130, Timbre.SYNTH_SPARKLE, endFreq = 880.0, volume = 0.68),
                Note(880.0, 180, Timbre.BELL_CHIME, endFreq = 560.0, volume = 0.64),
                Note(0.0, 50, volume = 0.0),
                Note(580.0, 110, Timbre.SYNTH_SPARKLE, endFreq = 960.0, volume = 0.66),
                Note(960.0, 160, Timbre.BELL_CHIME, endFreq = 640.0, volume = 0.62)
            )
            "dog" -> listOf( // 멍멍! 월월!
                Note(410.0, 95, Timbre.SOFT_BASS_BOING, endFreq = 210.0, volume = 0.74),
                Note(0.0, 75, volume = 0.0),
                Note(450.0, 105, Timbre.SOFT_BASS_BOING, endFreq = 225.0, volume = 0.76),
                Note(0.0, 70, volume = 0.0),
                Note(520.0, 110, Timbre.MARIMBA, endFreq = 320.0, volume = 0.68)
            )
            "rabbit" -> listOf( // 킁킁~ 깡총깡총!
                Note(880.0, 75, Timbre.MARIMBA, endFreq = 1220.0, volume = 0.64),
                Note(0.0, 45, volume = 0.0),
                Note(960.0, 75, Timbre.MARIMBA, endFreq = 1320.0, volume = 0.66),
                Note(0.0, 45, volume = 0.0),
                Note(1046.5, 110, Timbre.BELL_CHIME, endFreq = 1567.98, volume = 0.70)
            )
            "squirrel" -> listOf( // 찍찍! 냠냠~!
                Note(1180.0, 65, Timbre.SYNTH_SPARKLE, endFreq = 1620.0, volume = 0.62),
                Note(0.0, 40, volume = 0.0),
                Note(1260.0, 65, Timbre.SYNTH_SPARKLE, endFreq = 1720.0, volume = 0.64),
                Note(0.0, 45, volume = 0.0),
                Note(987.77, 90, Timbre.MARIMBA, endFreq = 1318.51, volume = 0.66),
                Note(1318.51, 130, Timbre.BELL_CHIME, volume = 0.68)
            )
            "bird_meadow" -> listOf( // 짹짹~ 봄바람 새소리
                Note(1318.51, 70, Timbre.BELL_CHIME, endFreq = 1760.0, volume = 0.62),
                Note(1567.98, 70, Timbre.BELL_CHIME, endFreq = 1975.53, volume = 0.64),
                Note(0.0, 50, volume = 0.0),
                Note(1480.0, 75, Timbre.SYNTH_SPARKLE, endFreq = 2093.0, volume = 0.66),
                Note(1760.0, 140, Timbre.BELL_CHIME, endFreq = 1567.98, volume = 0.62)
            )
            "dolphin_ocean" -> listOf( // 끼익~ 돌고래 & 파도
                Note(920.0, 120, Timbre.SYNTH_SPARKLE, endFreq = 1780.0, volume = 0.64),
                Note(1780.0, 110, Timbre.SYNTH_SPARKLE, endFreq = 1120.0, volume = 0.60),
                Note(0.0, 50, volume = 0.0),
                Note(1046.5, 95, Timbre.BELL_CHIME, endFreq = 1960.0, volume = 0.66),
                Note(523.25, 160, Timbre.WARM_PIANO, endFreq = 659.25, volume = 0.54)
            )
            "owl_forest" -> listOf( // 부엉~ 부엉~
                Note(440.0, 170, Timbre.WARM_PIANO, endFreq = 350.0, volume = 0.72),
                Note(0.0, 90, volume = 0.0),
                Note(415.0, 210, Timbre.WARM_PIANO, endFreq = 315.0, volume = 0.70),
                Note(880.0, 120, Timbre.BELL_CHIME, volume = 0.52)
            )
            "fox_snow" -> listOf( // 아우~ 눈꽃 설산 여우 & 종소리
                Note(620.0, 130, Timbre.SYNTH_SPARKLE, endFreq = 1046.5, volume = 0.66),
                Note(1046.5, 140, Timbre.BELL_CHIME, endFreq = 783.99, volume = 0.64),
                Note(1318.51, 90, Timbre.BELL_CHIME, volume = 0.58),
                Note(1567.98, 150, Timbre.BELL_CHIME, volume = 0.62)
            )
            else -> listOf( // mythical / magic sparkle cry
                Note(523.25, 85, Timbre.BRASS_FANFARE, endFreq = 783.99, volume = 0.68),
                Note(783.99, 95, Timbre.SYNTH_SPARKLE, endFreq = 1046.5, volume = 0.70),
                Note(1046.5, 170, Timbre.BELL_CHIME, endFreq = 1567.98, volume = 0.72)
            )
        }
        playCached("cry_$cryId", notes)
    }

    fun playHeroAnimalCry(hero: com.mathmonsterrpg.app.model.HeroCharacter) {
        val cryId = when (hero.species) {
            com.mathmonsterrpg.app.model.HeroSpecies.CAT -> "cat"
            com.mathmonsterrpg.app.model.HeroSpecies.DOG -> "dog"
            com.mathmonsterrpg.app.model.HeroSpecies.RABBIT -> "rabbit"
            com.mathmonsterrpg.app.model.HeroSpecies.FOOD_MIX -> "squirrel"
            com.mathmonsterrpg.app.model.HeroSpecies.MYTHICAL -> "mythical"
            com.mathmonsterrpg.app.model.HeroSpecies.SPECIAL -> when (hero.id) {
                "spec_owl", "spec_penguin", "spec_duck", "spec_chick" -> "bird_meadow"
                "spec_dolphin", "spec_whale" -> "dolphin_ocean"
                "spec_fox", "spec_wolf" -> "fox_snow"
                else -> "squirrel"
            }
        }
        playColoringCry(cryId)
    }

    /** 24 distinct multi-timbre musical jingles & dynamic SFX when the player taps their hero! */
    fun playHeroReaction(index: Int) {
        val safeIdx = ((index % 24) + 24) % 24
        val notes: List<Note> = when (safeIdx) {
            0 -> listOf(Note(392.0, 45, Timbre.MARIMBA, endFreq = 523.25), Note(659.25, 55, Timbre.BELL_CHIME), Note(987.77, 95, Timbre.BELL_CHIME)) // 깜짝 놀람
            1 -> listOf(Note(523.25, 45, Timbre.SYNTH_SPARKLE), Note(659.25, 45, Timbre.SYNTH_SPARKLE), Note(783.99, 45, Timbre.SYNTH_SPARKLE), Note(1046.50, 55, Timbre.BELL_CHIME), Note(1318.51, 115, Timbre.BELL_CHIME)) // 360° 공중제비
            2 -> listOf(Note(523.25, 60, Timbre.MARIMBA), Note(659.25, 60, Timbre.MARIMBA), Note(783.99, 60, Timbre.MARIMBA), Note(880.0, 60, Timbre.MARIMBA), Note(783.99, 105, Timbre.BELL_CHIME)) // 흥겨운 댄스
            3 -> listOf(Note(261.63, 70, Timbre.SYNTH_SPARKLE, endFreq = 523.25), Note(587.33, 60, Timbre.SYNTH_SPARKLE, endFreq = 880.0), Note(1174.66, 130, Timbre.BRASS_FANFARE)) // 로켓 발사 점프
            4 -> listOf(Note(523.25, 80, Timbre.BRASS_FANFARE), Note(523.25, 45, Timbre.BRASS_FANFARE), Note(783.99, 165, Timbre.BRASS_FANFARE)) // 슈퍼 히어로 팡파레
            5 -> listOf(Note(880.0, 65, Timbre.BELL_CHIME), Note(783.99, 65, Timbre.BELL_CHIME), Note(880.0, 65, Timbre.BELL_CHIME), Note(1046.50, 130, Timbre.WARM_PIANO)) // 하트 뿅뿅 애교
            6 -> listOf(Note(523.25, 40, Timbre.SYNTH_SPARKLE), Note(587.33, 40, Timbre.SYNTH_SPARKLE), Note(659.25, 40, Timbre.SYNTH_SPARKLE), Note(783.99, 40, Timbre.SYNTH_SPARKLE), Note(880.0, 40, Timbre.SYNTH_SPARKLE), Note(1046.50, 110, Timbre.BELL_CHIME)) // 별빛 마법 하프
            7 -> listOf(Note(659.25, 75, Timbre.WARM_PIANO), Note(587.33, 75, Timbre.WARM_PIANO), Note(659.25, 115, Timbre.BELL_CHIME)) // 부끄부끄 쑥스러움
            8 -> listOf(Note(329.63, 85, Timbre.WARM_PIANO, endFreq = 392.0), Note(493.88, 85, Timbre.WARM_PIANO, endFreq = 587.33), Note(659.25, 125, Timbre.BELL_CHIME)) // 기지개 쭉쭉
            9 -> listOf(Note(1174.66, 35, Timbre.SYNTH_SPARKLE), Note(880.0, 35, Timbre.SYNTH_SPARKLE), Note(1318.51, 35, Timbre.SYNTH_SPARKLE), Note(1567.98, 95, Timbre.BELL_CHIME)) // 번개 대시 질주
            10 -> listOf(Note(523.25, 110, Timbre.SOFT_BASS_BOING, endFreq = 440.0), Note(440.0, 110, Timbre.SOFT_BASS_BOING, endFreq = 349.23), Note(329.63, 150, Timbre.WARM_PIANO)) // 졸림 하품
            11 -> listOf(Note(196.0, 75, Timbre.BRASS_FANFARE), Note(246.94, 75, Timbre.BRASS_FANFARE), Note(293.66, 130, Timbre.BRASS_FANFARE)) // 웅장한 용사의 포효
            12 -> listOf(Note(1046.50, 45, Timbre.BELL_CHIME), Note(1318.51, 105, Timbre.BELL_CHIME)) // 윙크 찡긋
            13 -> listOf(Note(587.33, 35, Timbre.MARIMBA), Note(698.46, 35, Timbre.MARIMBA), Note(587.33, 35, Timbre.MARIMBA), Note(698.46, 35, Timbre.MARIMBA), Note(880.0, 95, Timbre.SYNTH_SPARKLE)) // 720° 팽이 회전
            14 -> listOf(Note(659.25, 45, Timbre.BELL_CHIME), Note(783.99, 45, Timbre.BELL_CHIME), Note(1046.50, 45, Timbre.SYNTH_SPARKLE), Note(783.99, 45, Timbre.BELL_CHIME), Note(1318.51, 130, Timbre.SYNTH_SPARKLE)) // 폭죽 팡팡 축제
            15 -> listOf(Note(523.25, 35, Timbre.BELL_CHIME), Note(587.33, 35, Timbre.BELL_CHIME), Note(659.25, 35, Timbre.BELL_CHIME), Note(698.46, 35, Timbre.BELL_CHIME), Note(783.99, 35, Timbre.BELL_CHIME), Note(880.0, 35, Timbre.BELL_CHIME), Note(987.77, 35, Timbre.BELL_CHIME), Note(1046.50, 105, Timbre.SYNTH_SPARKLE)) // 무지개 도레미파솔라시도!
            16 -> listOf(Note(880.0, 35, Timbre.MARIMBA, endFreq = 440.0), Note(440.0, 35, Timbre.MARIMBA), Note(1174.66, 85, Timbre.SYNTH_SPARKLE)) // 닌자 분신술
            17 -> listOf(Note(523.25, 105, Timbre.WARM_PIANO), Note(659.25, 105, Timbre.WARM_PIANO), Note(493.88, 140, Timbre.BELL_CHIME)) // 달빛 세레나데
            18 -> listOf(Note(349.23, 45, Timbre.SYNTH_SPARKLE), Note(440.0, 45, Timbre.SYNTH_SPARKLE), Note(523.25, 45, Timbre.SYNTH_SPARKLE), Note(698.46, 55, Timbre.BRASS_FANFARE), Note(880.0, 120, Timbre.BRASS_FANFARE)) // 파워업 충전
            19 -> listOf(Note(783.99, 50, Timbre.MARIMBA), Note(987.77, 50, Timbre.MARIMBA), Note(783.99, 50, Timbre.MARIMBA), Note(1046.50, 95, Timbre.BELL_CHIME)) // 재잘재잘 노래
            20 -> listOf(Note(587.33, 70, Timbre.BRASS_FANFARE), Note(783.99, 70, Timbre.BRASS_FANFARE), Note(987.77, 70, Timbre.BRASS_FANFARE), Note(1174.66, 150, Timbre.BRASS_FANFARE)) // 황금 왕관 행진
            21 -> listOf(Note(440.0, 65, Timbre.SYNTH_SPARKLE), Note(554.37, 65, Timbre.SYNTH_SPARKLE), Note(659.25, 65, Timbre.SYNTH_SPARKLE), Note(554.37, 65, Timbre.WARM_PIANO), Note(880.0, 120, Timbre.BELL_CHIME)) // 우주 무중력 둥실
            22 -> listOf(Note(261.63, 45, Timbre.SOFT_BASS_BOING), Note(523.25, 45, Timbre.MARIMBA), Note(392.0, 45, Timbre.SOFT_BASS_BOING), Note(659.25, 45, Timbre.MARIMBA), Note(783.99, 100, Timbre.BELL_CHIME)) // 리듬 비트박스
            else -> listOf(Note(783.99, 55, Timbre.BELL_CHIME), Note(1046.50, 140, Timbre.SYNTH_SPARKLE)) // 천재 번뜩임 유레카!
        }
        playCached("hero_react_$safeIdx", notes)
    }

    fun playCardFlip() {
        playCached("card_flip", listOf(Note(520.0, 42, Timbre.MARIMBA, endFreq = 640.0, volume = 0.50)))
    }

    fun playCardMatch() {
        playCached(
            "card_match",
            listOf(
                Note(659.25, 65, Timbre.BELL_CHIME),
                Note(987.77, 115, Timbre.BELL_CHIME)
            )
        )
    }

    /** 8 playful monster reaction SFX when tapping the monster in battle stage! */
    fun playMonsterAction(index: Int) {
        val safe = ((index % 8) + 8) % 8
        val notes = when (safe) {
            0 -> listOf(Note(185.0, 75, Timbre.BRASS_FANFARE), Note(220.0, 95, Timbre.BRASS_FANFARE)) // 어흥 포효
            1 -> listOf(Note(392.0, 45, Timbre.MARIMBA), Note(493.88, 45, Timbre.MARIMBA), Note(392.0, 45, Timbre.MARIMBA), Note(587.33, 80, Timbre.MARIMBA)) // 360° 빙글
            2 -> listOf(Note(523.25, 45, Timbre.SOFT_BASS_BOING, endFreq = 659.25), Note(659.25, 45, Timbre.SOFT_BASS_BOING, endFreq = 523.25)) // 약올리기 회피
            3 -> listOf(Note(220.0, 120, Timbre.SOFT_BASS_BOING, endFreq = 440.0)) // 몸 부풀리기
            4 -> listOf(Note(330.0, 60, Timbre.SOFT_BASS_BOING, endFreq = 260.0), Note(280.0, 75, Timbre.SOFT_BASS_BOING, endFreq = 350.0)) // 젤리 찌그러짐
            5 -> listOf(Note(146.83, 100, Timbre.BRASS_FANFARE, endFreq = 110.0), Note(130.81, 120, Timbre.SOFT_BASS_BOING)) // 쿵쿵 스톰프
            6 -> listOf(Note(440.0, 70, Timbre.SYNTH_SPARKLE, endFreq = 370.0), Note(370.0, 95, Timbre.SYNTH_SPARKLE, endFreq = 311.0)) // 으스스 흔들기
            else -> listOf(Note(349.23, 55, Timbre.MARIMBA), Note(440.0, 55, Timbre.MARIMBA), Note(523.25, 85, Timbre.MARIMBA)) // 2단 점프
        }
        playCached("monster_act_$safe", notes)
    }

    /** Cute sad sobbing descending music-box melody on stage failure! */
    fun playCrySad() {
        playCached(
            "cry_sad",
            listOf(
                Note(523.25, 130, Timbre.WARM_PIANO, endFreq = 493.88, volume = 0.58),
                Note(466.16, 130, Timbre.WARM_PIANO, endFreq = 440.00, volume = 0.56),
                Note(415.30, 150, Timbre.WARM_PIANO, endFreq = 392.00, volume = 0.54),
                Note(349.23, 240, Timbre.SOFT_BASS_BOING, endFreq = 293.66, volume = 0.52)
            )
        )
    }

    fun release() {
        synchronized(bgmLock) {
            stopBgmLocked()
        }
        scope.cancel()
        pcmCache.evictAll()
        lastPlayedAtMs.clear()
        bgmPcm = null
    }

    /**
     * Synthesizes a peaceful, gentle 16-second music-box & warm electric piano BGM loop at 16kHz.
     * Uses FloatArray instead of DoubleArray to cut peak synthesis heap by ~68%.
     */
    private fun synthesizeCalmBgm(): ShortArray {
        val sr = bgmSampleRate
        val stepMs = 500
        val totalSteps = 32
        val stepSamples = (sr * stepMs) / 1000
        val totalSamples = totalSteps * stepSamples
        val mix = FloatArray(totalSamples)

        val melody = doubleArrayOf(
            523.25, 659.25, 783.99, 659.25,
            587.33, 523.25, 440.00, 523.25,
            698.46, 659.25, 587.33, 523.25,
            587.33, 0.0,    659.25, 587.33,
            523.25, 659.25, 783.99, 1046.50,
            987.77, 783.99, 659.25, 783.99,
            880.00, 783.99, 698.46, 659.25,
            587.33, 659.25, 587.33, 0.0
        )

        val bassRoots = doubleArrayOf(
            130.81, 110.00, 174.61, 196.00,
            130.81, 164.81, 174.61, 196.00
        )
        val chordMids = doubleArrayOf(
            261.63, 220.00, 261.63, 293.66,
            261.63, 246.94, 261.63, 293.66
        )

        val barSamples = stepSamples * 4
        for (bar in 0 until 8) {
            val baseIdx = bar * barSamples
            val root = bassRoots[bar]
            val mid = chordMids[bar]
            val fifth = root * 1.5
            for (i in 0 until barSamples) {
                val t = i.toDouble() / sr
                val attack = (i / 1300.0).coerceAtMost(1.0)
                val release = ((barSamples - i) / 1800.0).coerceIn(0.0, 1.0)
                val decay = exp(-t * 0.65)
                val env = attack * release * decay
                val pad = sin(2.0 * PI * root * t) * 0.24 +
                    sin(2.0 * PI * fifth * t) * 0.14 +
                    sin(2.0 * PI * mid * t) * 0.12
                mix[baseIdx + i] += (pad * env * 0.34).toFloat()
            }
        }

        val noteTailSamples = (sr * 0.85).toInt()
        for (step in 0 until totalSteps) {
            val freq = melody[step]
            if (freq <= 0.0) continue
            val start = step * stepSamples
            for (i in 0 until noteTailSamples) {
                val idx = (start + i) % totalSamples
                val t = i.toDouble() / sr
                val attack = (i / 120.0).coerceAtMost(1.0)
                val decay = exp(-t * 4.2)
                val bell = sin(2.0 * PI * freq * t) * 0.42 +
                    sin(2.0 * PI * freq * 2.0 * t) * 0.12 * exp(-t * 6.0) +
                    sin(2.0 * PI * freq * 3.0 * t) * 0.04 * exp(-t * 9.0)
                mix[idx] += (bell * attack * decay * 0.26).toFloat()
            }
        }

        val pcm = ShortArray(totalSamples)
        for (i in 0 until totalSamples) {
            val sample = (mix[i] * Short.MAX_VALUE * 0.52f).toInt()
                .coerceIn(Short.MIN_VALUE.toInt(), Short.MAX_VALUE.toInt())
            pcm[i] = sample.toShort()
        }
        return pcm
    }

    private fun synthesize(notes: List<Note>): ShortArray {
        val totalSamples = notes.sumOf { (sampleRate * it.durationMs) / 1000 }
        if (totalSamples <= 0) return ShortArray(0)
        val pcm = ShortArray(totalSamples)
        var offset = 0
        for (note in notes) {
            val count = (sampleRate * note.durationMs) / 1000
            if (count <= 0) continue
            var phase = 0.0
            var phase2 = 0.0
            for (i in 0 until count) {
                val frac = i.toDouble() / count
                val t = i.toDouble() / sampleRate
                val freq = note.freq + (note.endFreq - note.freq) * frac
                phase += 2.0 * PI * freq / sampleRate
                phase2 += 2.0 * PI * (freq * 1.006) / sampleRate

                val attack = (i / 75.0).coerceAtMost(1.0)
                val release = ((count - i).coerceAtLeast(0) / 140.0).coerceAtMost(1.0)

                val wave = when (note.timbre) {
                    Timbre.BELL_CHIME -> {
                        val decay = exp(-t * 7.5)
                        (sin(phase) * 0.55 + sin(phase * 2.0) * 0.25 + sin(phase * 3.0) * 0.10) * decay
                    }
                    Timbre.WARM_PIANO -> {
                        val decay = exp(-t * 3.5)
                        (sin(phase) * 0.62 + sin(phase * 2.0) * 0.20 + sin(phase * 0.5) * 0.12) * decay
                    }
                    Timbre.MARIMBA -> {
                        val decay = exp(-t * 14.0)
                        (sin(phase) * 0.72 + sin(phase * 4.0) * 0.18) * decay
                    }
                    Timbre.BRASS_FANFARE -> {
                        val sustain = 0.75 + 0.25 * exp(-t * 4.0)
                        (sin(phase) * 0.50 + sin(phase * 2.0) * 0.28 + sin(phase * 3.0) * 0.14 + sin(phase * 4.0) * 0.06) * sustain
                    }
                    Timbre.SYNTH_SPARKLE -> {
                        val decay = exp(-t * 5.0)
                        (sin(phase) * 0.42 + sin(phase2) * 0.35 + sin(phase * 2.0) * 0.18) * decay
                    }
                    Timbre.SOFT_BASS_BOING -> {
                        val decay = exp(-t * 4.5)
                        (sin(phase) * 0.68 + sin(phase * 2.0) * 0.16) * decay
                    }
                }

                pcm[offset + i] = (wave * attack * release * Short.MAX_VALUE * note.volume).toInt()
                    .coerceIn(Short.MIN_VALUE.toInt(), Short.MAX_VALUE.toInt()).toShort()
            }
            offset += count
        }
        return pcm
    }

    private val lastPlayedAtMs = java.util.concurrent.ConcurrentHashMap<String, Long>()

    private fun playCached(key: String, notes: List<Note>) {
        if (!enabled) return
        val now = System.currentTimeMillis()
        val cooldownMs = if (key.startsWith("cry_")) 320L else 120L
        val prev = lastPlayedAtMs[key] ?: 0L
        if (now - prev < cooldownMs) return
        lastPlayedAtMs[key] = now
        scope.launch {
            var track: AudioTrack? = null
            try {
                val pcm = pcmCache.get(key) ?: synthesize(notes).also {
                    if (it.isNotEmpty()) pcmCache.put(key, it)
                }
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

                if (track.state != AudioTrack.STATE_INITIALIZED) return@launch
                track.write(pcm, 0, pcm.size)
                track.play()
                val totalMs = notes.sumOf { it.durationMs }.toLong()
                delay(totalMs + 60L)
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
