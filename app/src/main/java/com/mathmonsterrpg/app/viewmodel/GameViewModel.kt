package com.mathmonsterrpg.app.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.mathmonsterrpg.app.audio.SoundEffectManager
import com.mathmonsterrpg.app.data.GameRepository
import com.mathmonsterrpg.app.engine.AnimalProblemGenerator
import com.mathmonsterrpg.app.engine.ArtsProblemGenerator
import com.mathmonsterrpg.app.engine.CapitalProblemGenerator
import com.mathmonsterrpg.app.engine.EnglishProblemGenerator
import com.mathmonsterrpg.app.engine.EthicsTechProblemGenerator
import com.mathmonsterrpg.app.engine.HanjaProblemGenerator
import com.mathmonsterrpg.app.engine.HistoryProblemGenerator
import com.mathmonsterrpg.app.engine.IdiomProverbProblemGenerator
import com.mathmonsterrpg.app.engine.KoreanProblemGenerator
import com.mathmonsterrpg.app.engine.MathProblemGenerator
import com.mathmonsterrpg.app.engine.ScienceProblemGenerator
import com.mathmonsterrpg.app.engine.SocialProblemGenerator
import com.mathmonsterrpg.app.model.BattleResult
import com.mathmonsterrpg.app.model.BattleState
import com.mathmonsterrpg.app.model.GameData
import com.mathmonsterrpg.app.model.GameMode
import com.mathmonsterrpg.app.model.HeroCapeColor
import com.mathmonsterrpg.app.model.HeroCharacter
import com.mathmonsterrpg.app.model.HeroFaceAccessory
import com.mathmonsterrpg.app.model.HeroHat
import com.mathmonsterrpg.app.model.LearningSubject
import com.mathmonsterrpg.app.model.MathProblem
import com.mathmonsterrpg.app.model.MemoryCard
import com.mathmonsterrpg.app.model.MemoryGameState
import com.mathmonsterrpg.app.model.PlayerProgress
import com.mathmonsterrpg.app.model.RankingEntry
import com.mathmonsterrpg.app.model.TopicStats
import com.mathmonsterrpg.app.model.Weapon
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.LocalDate

enum class AppScreen {
    HOME,
    BATTLE,
    MEMORY_GAME,
    MINI_GAME,
    SHOP,
    DEX,
    RANKING,
    PARENT,
    SETTINGS,
    WRONG_NOTES
}

class GameViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = GameRepository(application)
    private val problemGenerator by lazy { MathProblemGenerator() }
    private val scienceGenerator by lazy { ScienceProblemGenerator() }
    private val englishGenerator by lazy { EnglishProblemGenerator() }
    private val hanjaGenerator by lazy { HanjaProblemGenerator() }
    private val animalGenerator by lazy { AnimalProblemGenerator() }
    private val capitalGenerator by lazy { CapitalProblemGenerator() }
    private val historyGenerator by lazy { HistoryProblemGenerator() }
    private val koreanGenerator by lazy { KoreanProblemGenerator() }
    private val idiomProverbGenerator by lazy { IdiomProverbProblemGenerator() }
    private val socialGenerator by lazy { SocialProblemGenerator() }
    private val artsGenerator by lazy { ArtsProblemGenerator() }
    private val ethicsTechGenerator by lazy { EthicsTechProblemGenerator() }
    private val soundManager = SoundEffectManager()

    private val _currentScreen = MutableStateFlow(AppScreen.HOME)
    val currentScreen: StateFlow<AppScreen> = _currentScreen.asStateFlow()

    private val _progress = MutableStateFlow(syncDateFields(repository.loadProgress()))
    val progress: StateFlow<PlayerProgress> = _progress.asStateFlow()

    private val _battle = MutableStateFlow(BattleState())
    val battle: StateFlow<BattleState> = _battle.asStateFlow()

    private val _memoryGame = MutableStateFlow(MemoryGameState())
    val memoryGame: StateFlow<MemoryGameState> = _memoryGame.asStateFlow()

    private val _activeMiniGame = MutableStateFlow(com.mathmonsterrpg.app.model.MiniGameType.SLIDING_PUZZLE)
    val activeMiniGame: StateFlow<com.mathmonsterrpg.app.model.MiniGameType> = _activeMiniGame.asStateFlow()

    private val _feedbackPosts = MutableStateFlow(repository.loadFeedbackPosts())
    val feedbackPosts: StateFlow<List<com.mathmonsterrpg.app.model.FeedbackPost>> = _feedbackPosts.asStateFlow()

    init {
        soundManager.enabled = _progress.value.soundEnabled
        soundManager.bgmEnabled = _progress.value.bgmEnabled
        soundManager.startBgm()
        repository.saveProgress(_progress.value)
        startPlayTimeTracker()
    }

    private var memoryMismatchJob: kotlinx.coroutines.Job? = null
    private var memoryGameSessionId: Int = 0
    private val feedbackSeq = java.util.concurrent.atomic.AtomicInteger(0)

    private fun startPlayTimeTracker() {
        viewModelScope.launch {
            var tickCount = 0
            while (true) {
                delay(15_000L)
                tickCount++
                var latest: PlayerProgress? = null
                _progress.update { current ->
                    val synced = syncDateFields(current).let {
                        it.copy(todayPlaySeconds = it.todayPlaySeconds + 15)
                    }
                    latest = synced
                    synced
                }
                if (tickCount % 2 == 0) {
                    latest?.let { repository.saveProgress(it) }
                }
            }
        }
    }

    private fun syncDateFields(p: PlayerProgress): PlayerProgress {
        val now = LocalDate.now()
        return syncDateFieldsForDate(p, now.toString(), now.minusDays(1).toString())
    }

    fun navigateTo(screen: AppScreen) {
        _currentScreen.value = screen
    }

    fun toggleSound() {
        _progress.update {
            val next = !it.soundEnabled
            soundManager.enabled = next
            if (next) soundManager.playCorrect()
            val updated = it.copy(soundEnabled = next)
            repository.saveProgress(updated)
            updated
        }
    }

    fun toggleBgm() {
        _progress.update {
            val next = !it.bgmEnabled
            soundManager.bgmEnabled = next
            val updated = it.copy(bgmEnabled = next)
            repository.saveProgress(updated)
            updated
        }
    }

    fun setAppPaused(paused: Boolean) {
        soundManager.setAppPaused(paused)
    }

    fun playHeroSurpriseSound() {
        soundManager.playSurprise()
    }

    fun playHeroReactionSound(reactionIndex: Int) {
        soundManager.playHeroReaction(reactionIndex)
    }

    fun playMonsterActionSound(actionIndex: Int) {
        soundManager.playMonsterAction(actionIndex)
    }

    fun playCrySadSound() {
        soundManager.playCrySad()
    }

    fun playColoringCrySound(cryId: String) {
        soundManager.playColoringCry(cryId)
    }

    fun playHeroAnimalCrySound(hero: HeroCharacter) {
        soundManager.playHeroAnimalCry(hero)
    }

    fun updateHeroName(name: String) {
        val trimmed = name.trim().take(10)
        _progress.update {
            val updated = syncActiveProfile(it.copy(heroName = trimmed))
            repository.saveProgress(updated)
            updated
        }
    }

    fun updatePlayerProfile(heroName: String, schoolName: String, heroBio: String) {
        val trimmedName = heroName.trim().take(10)
        val trimmedSchool = schoolName.trim().take(20)
        val trimmedBio = heroBio.trim().take(40)
        _progress.update {
            val updated = syncActiveProfile(
                it.copy(
                    heroName = trimmedName,
                    schoolName = trimmedSchool,
                    heroBio = trimmedBio
                )
            )
            repository.saveProgress(updated)
            updated
        }
    }

    fun selectSubject(subject: LearningSubject) {
        soundManager.playCardFlip()
        _progress.update {
            val updated = it.copy(selectedSubject = subject)
            repository.saveProgress(updated)
            updated
        }
    }

    private val recentQuestions = ArrayDeque<String>()

    private fun generateProblemFor(subject: LearningSubject, grade: Int, isBoss: Boolean): MathProblem {
        var picked = rawGenerate(subject, grade, isBoss)
        // Avoid repeating recently asked questions
        var tries = 0
        while (picked.question in recentQuestions && tries < 15) {
            picked = rawGenerate(subject, grade, isBoss)
            tries++
        }
        recentQuestions.addLast(picked.question)
        if (recentQuestions.size > 20) {
            recentQuestions.removeFirst()
        }
        return picked
    }

    private fun rawGenerate(subject: LearningSubject, grade: Int, isBoss: Boolean): MathProblem =
        when (subject) {
            LearningSubject.MATH -> problemGenerator.generate(grade = grade, isBoss = isBoss)
            LearningSubject.SCIENCE -> scienceGenerator.generate(grade = grade)
            LearningSubject.ENGLISH -> englishGenerator.generate(grade = grade)
            LearningSubject.HANJA -> hanjaGenerator.generate(grade = grade)
            LearningSubject.ANIMAL -> animalGenerator.generate(grade = grade)
            LearningSubject.CAPITAL -> capitalGenerator.generate(grade = grade)
            LearningSubject.HISTORY -> historyGenerator.generate(grade = grade)
            LearningSubject.KOREAN -> koreanGenerator.generate(grade = grade)
            LearningSubject.IDIOM_PROVERB -> idiomProverbGenerator.generate(grade = grade)
            LearningSubject.SOCIAL -> socialGenerator.generate(grade = grade)
            LearningSubject.ARTS -> artsGenerator.generate(grade = grade)
            LearningSubject.ETHICS_TECH -> ethicsTechGenerator.generate(grade = grade)
        }

    fun selectGrade(grade: Int) {
        val clamped = grade.coerceIn(1, 6)
        _progress.update {
            val updated = it.copy(selectedGrade = clamped)
            repository.saveProgress(updated)
            updated
        }
    }

    private fun syncActiveProfile(p: PlayerProgress): PlayerProgress {
        val currentProfile = com.mathmonsterrpg.app.model.CharacterProfile(
            customName = p.heroName,
            level = p.level,
            exp = p.exp,
            enhanceLevel = p.heroEnhanceLevel,
            equippedWeaponId = p.equippedWeaponId,
            equippedHat = p.equippedHat,
            equippedFaceAccessory = p.equippedFaceAccessory,
            equippedCapeColor = p.equippedCapeColor,
            capeEnhanceLevel = p.capeEnhanceLevel,
            weaponDyeColor = p.weaponDyeColor,
            shieldDyeColor = p.shieldDyeColor,
            necklaceDyeColor = p.necklaceDyeColor,
            hatDyeColor = p.hatDyeColor
        )
        return p.copy(characterProfiles = p.characterProfiles + (p.selectedHero.id to currentProfile))
    }

    fun selectHero(hero: HeroCharacter) {
        if (!_progress.value.isHeroUnlocked(hero)) {
            soundManager.playWrong()
            return
        }
        soundManager.playEquip()
        _progress.update { current ->
            if (current.selectedHero == hero) return@update syncActiveProfile(current)
            val savedCurrent = syncActiveProfile(current)
            val targetProfile = savedCurrent.characterProfiles[hero.id]
                ?: com.mathmonsterrpg.app.model.CharacterProfile()
            val switched = savedCurrent.copy(
                selectedHero = hero,
                heroName = targetProfile.customName,
                level = targetProfile.level,
                exp = targetProfile.exp,
                heroEnhanceLevel = targetProfile.enhanceLevel,
                equippedWeaponId = if (targetProfile.equippedWeaponId in savedCurrent.ownedWeaponIds) targetProfile.equippedWeaponId else "wood_sword",
                equippedHat = if (targetProfile.equippedHat.id in savedCurrent.ownedHatIds) targetProfile.equippedHat else HeroHat.NONE,
                equippedFaceAccessory = if (targetProfile.equippedFaceAccessory.id in savedCurrent.ownedFaceAccessoryIds) targetProfile.equippedFaceAccessory else HeroFaceAccessory.NONE,
                equippedCapeColor = if (targetProfile.equippedCapeColor.id in savedCurrent.ownedCapeColorIds) targetProfile.equippedCapeColor else HeroCapeColor.GRAY,
                capeEnhanceLevel = targetProfile.capeEnhanceLevel,
                weaponDyeColor = if (targetProfile.weaponDyeColor.id in savedCurrent.ownedWeaponDyeIds) targetProfile.weaponDyeColor else com.mathmonsterrpg.app.model.EquipmentDyeColor.GRAY,
                shieldDyeColor = if (targetProfile.shieldDyeColor.id in savedCurrent.ownedShieldDyeIds) targetProfile.shieldDyeColor else com.mathmonsterrpg.app.model.EquipmentDyeColor.GRAY,
                necklaceDyeColor = if (targetProfile.necklaceDyeColor.id in savedCurrent.ownedNecklaceDyeIds) targetProfile.necklaceDyeColor else com.mathmonsterrpg.app.model.EquipmentDyeColor.GRAY,
                hatDyeColor = if (targetProfile.hatDyeColor.id in savedCurrent.ownedHatDyeIds) targetProfile.hatDyeColor else com.mathmonsterrpg.app.model.EquipmentDyeColor.GRAY
            )
            val synced = syncActiveProfile(switched)
            repository.saveProgress(synced)
            synced
        }
    }

    fun fuseToMythicalHero(recipe: com.mathmonsterrpg.app.model.HeroFusionRecipe): String {
        val p = _progress.value
        if (recipe.result.id in p.unlockedMythicalHeroIds) {
            selectHero(recipe.result)
            return "🦄 ${recipe.result.displayName}으로 교대했어요! (상상속 동물 보너스 공격력 +${recipe.result.mythicalBonusAttack})"
        }
        if (p.gold < recipe.costGold) {
            soundManager.playWrong()
            return "합성 골드가 ${recipe.costGold - p.gold}G 부족해요! (필요: ${recipe.costGold}G)"
        }
        soundManager.playVictory()
        val savedCurrent = syncActiveProfile(p)
        val levelA = savedCurrent.characterProfiles[recipe.parentA.id]?.level ?: 1
        val levelB = savedCurrent.characterProfiles[recipe.parentB.id]?.level ?: 1
        val inheritedLevel = maxOf(savedCurrent.level, levelA, levelB)
        val upgraded = savedCurrent.copy(
            gold = savedCurrent.gold - recipe.costGold,
            unlockedMythicalHeroIds = savedCurrent.unlockedMythicalHeroIds + recipe.result.id,
            selectedHero = recipe.result,
            heroName = "",
            level = inheritedLevel,
            exp = 0,
            heroEnhanceLevel = savedCurrent.heroEnhanceLevel
        )
        val synced = syncActiveProfile(upgraded)
        _progress.value = synced
        repository.saveProgress(synced)
        return "✨ 합성 대성공! ${recipe.parentA.displayName} + ${recipe.parentB.displayName} → 🦄 ${recipe.result.displayName} 탄생! (공격력 +${recipe.result.mythicalBonusAttack})"
    }

    fun enhanceActiveHero(): String {
        val p = _progress.value
        if (p.heroEnhanceLevel >= p.maxHeroEnhanceLevel) {
            soundManager.playWrong()
            return "✨ ${p.displayHeroName}은(는) 이미 최고 강화(+${p.maxHeroEnhanceLevel}) 신화 용사예요!"
        }
        val cost = p.nextHeroEnhanceCost
        if (p.gold < cost) {
            soundManager.playWrong()
            return "캐릭터 강화 골드가 ${cost - p.gold}G 부족해요! (필요: ${cost}G)"
        }
        soundManager.playVictory()
        val nextEnh = p.heroEnhanceLevel + 1
        val updated = syncActiveProfile(
            p.copy(
                gold = p.gold - cost,
                heroEnhanceLevel = nextEnh
            )
        )
        _progress.value = updated
        repository.saveProgress(updated)
        val milestoneMsg = when (nextEnh) {
            5 -> " ✨ 영웅 각성(+5) 달성!"
            10 -> " 👑 신화 용사(+10 MAX) 달성!"
            else -> ""
        }
        return "⚡ ${updated.displayHeroName} +${nextEnh}강 성공! (공격력 +4 → 총 ${updated.totalAttack})$milestoneMsg"
    }

    fun buyOrEquipCapeColor(capeColor: HeroCapeColor): String {
        val p = _progress.value
        if (p.level < capeColor.requiredLevel) {
            soundManager.playWrong()
            return "🔒 Lv.${capeColor.requiredLevel} 이상부터 착용할 수 있어요! (현재 Lv.${p.level})"
        }
        if (capeColor.id in p.ownedCapeColorIds) {
            soundManager.playEquip()
            val updated = syncActiveProfile(p.copy(equippedCapeColor = capeColor))
            _progress.value = updated
            repository.saveProgress(updated)
            return "🎨 ${capeColor.displayName} 망토로 변신했어요! (공격력 +${capeColor.bonusAttack})"
        }
        if (p.gold < capeColor.cost) {
            soundManager.playWrong()
            return "골드가 ${capeColor.cost - p.gold}G 부족해요!"
        }
        soundManager.playEquip()
        val updated = syncActiveProfile(
            p.copy(
                gold = p.gold - capeColor.cost,
                ownedCapeColorIds = p.ownedCapeColorIds + capeColor.id,
                equippedCapeColor = capeColor
            )
        )
        _progress.value = updated
        repository.saveProgress(updated)
        return "✨ ${capeColor.displayName} 색상을 구매하고 착용했어요! (공격력 +${capeColor.bonusAttack})"
    }

    fun enhanceCape(): String {
        val p = _progress.value
        if (p.capeEnhanceLevel >= p.maxCapeEnhanceLevel) {
            soundManager.playWrong()
            return "✨ 망토 광택이 이미 최고 강화(+${p.maxCapeEnhanceLevel} MAX)예요!"
        }
        val cost = p.nextCapeEnhanceCost
        if (p.gold < cost) {
            soundManager.playWrong()
            return "망토 강화 골드가 ${cost - p.gold}G 부족해요! (필요: ${cost}G)"
        }
        soundManager.playVictory()
        val nextLv = p.capeEnhanceLevel + 1
        val updated = syncActiveProfile(p.copy(gold = p.gold - cost, capeEnhanceLevel = nextLv))
        _progress.value = updated
        repository.saveProgress(updated)
        return "🧣 망토 광택 +${nextLv}강 성공! 황금빛 오라가 생기고 공격력 +2 증가!"
    }

    fun buyOrEquipWeaponDye(dye: com.mathmonsterrpg.app.model.EquipmentDyeColor): String {
        val p = _progress.value
        if (p.level < dye.requiredLevel) {
            soundManager.playWrong()
            return "🔒 Lv.${dye.requiredLevel} 이상부터 검 염색이 가능해요! (현재 Lv.${p.level})"
        }
        if (dye.id in p.ownedWeaponDyeIds) {
            soundManager.playEquip()
            val updated = syncActiveProfile(p.copy(weaponDyeColor = dye))
            _progress.value = updated
            repository.saveProgress(updated)
            return "⚔️ 검을 ${dye.displayName} 색상으로 염색했어요! (공격력 +${dye.bonusAttack})"
        }
        if (p.gold < dye.cost) {
            soundManager.playWrong()
            return "검 염색 골드가 ${dye.cost - p.gold}G 부족해요!"
        }
        soundManager.playEquip()
        val updated = syncActiveProfile(
            p.copy(
                gold = p.gold - dye.cost,
                ownedWeaponDyeIds = p.ownedWeaponDyeIds + dye.id,
                weaponDyeColor = dye
            )
        )
        _progress.value = updated
        repository.saveProgress(updated)
        return "⚔️ ${dye.displayName} 검 염색 강화 완료! (공격력 +${dye.bonusAttack})"
    }

    fun buyOrEquipShieldDye(dye: com.mathmonsterrpg.app.model.EquipmentDyeColor): String {
        val p = _progress.value
        if (p.level < dye.requiredLevel) {
            soundManager.playWrong()
            return "🔒 Lv.${dye.requiredLevel} 이상부터 방패 염색이 가능해요! (현재 Lv.${p.level})"
        }
        if (dye.id in p.ownedShieldDyeIds) {
            soundManager.playEquip()
            val updated = syncActiveProfile(p.copy(shieldDyeColor = dye))
            _progress.value = updated
            repository.saveProgress(updated)
            return "🛡️ 방패를 ${dye.displayName} 색상으로 염색했어요! (공격력 +${dye.bonusAttack})"
        }
        if (p.gold < dye.cost) {
            soundManager.playWrong()
            return "방패 염색 골드가 ${dye.cost - p.gold}G 부족해요!"
        }
        soundManager.playEquip()
        val updated = syncActiveProfile(
            p.copy(
                gold = p.gold - dye.cost,
                ownedShieldDyeIds = p.ownedShieldDyeIds + dye.id,
                shieldDyeColor = dye
            )
        )
        _progress.value = updated
        repository.saveProgress(updated)
        return "🛡️ ${dye.displayName} 방패 염색 강화 완료! (공격력 +${dye.bonusAttack})"
    }

    fun buyOrEquipNecklaceDye(dye: com.mathmonsterrpg.app.model.EquipmentDyeColor): String {
        val p = _progress.value
        if (p.level < dye.requiredLevel) {
            soundManager.playWrong()
            return "🔒 Lv.${dye.requiredLevel} 이상부터 목걸이 염색이 가능해요! (현재 Lv.${p.level})"
        }
        if (dye.id in p.ownedNecklaceDyeIds) {
            soundManager.playEquip()
            val updated = syncActiveProfile(p.copy(necklaceDyeColor = dye))
            _progress.value = updated
            repository.saveProgress(updated)
            return "📿 보석 목걸이를 ${dye.displayName} 색상으로 착용했어요! (공격력 +${dye.bonusAttack})"
        }
        if (p.gold < dye.cost) {
            soundManager.playWrong()
            return "목걸이 염색 골드가 ${dye.cost - p.gold}G 부족해요!"
        }
        soundManager.playEquip()
        val updated = syncActiveProfile(
            p.copy(
                gold = p.gold - dye.cost,
                ownedNecklaceDyeIds = p.ownedNecklaceDyeIds + dye.id,
                necklaceDyeColor = dye
            )
        )
        _progress.value = updated
        repository.saveProgress(updated)
        return "📿 ${dye.displayName} 보석 목걸이 염색 강화 완료! (공격력 +${dye.bonusAttack})"
    }

    fun buyOrEquipHatDye(dye: com.mathmonsterrpg.app.model.EquipmentDyeColor): String {
        val p = _progress.value
        if (p.level < dye.requiredLevel) {
            soundManager.playWrong()
            return "🔒 Lv.${dye.requiredLevel} 이상부터 모자 염색이 가능해요! (현재 Lv.${p.level})"
        }
        if (dye.id in p.ownedHatDyeIds) {
            soundManager.playEquip()
            val updated = syncActiveProfile(p.copy(hatDyeColor = dye))
            _progress.value = updated
            repository.saveProgress(updated)
            return "👑 모자에 ${dye.displayName} 색상 광채를 입혔어요! (공격력 +${dye.bonusAttack})"
        }
        if (p.gold < dye.cost) {
            soundManager.playWrong()
            return "모자 염색 골드가 ${dye.cost - p.gold}G 부족해요!"
        }
        soundManager.playEquip()
        val updated = syncActiveProfile(
            p.copy(
                gold = p.gold - dye.cost,
                ownedHatDyeIds = p.ownedHatDyeIds + dye.id,
                hatDyeColor = dye
            )
        )
        _progress.value = updated
        repository.saveProgress(updated)
        return "👑 ${dye.displayName} 모자 염색 강화 완료! (공격력 +${dye.bonusAttack})"
    }

    fun buyHeartPotion(): String {
        val p = _progress.value
        val cost = 20
        if (p.gold < cost) {
            soundManager.playWrong()
            return "골드가 ${cost - p.gold}G 부족해요!"
        }
        soundManager.playPurchase()
        val updated = p.copy(
            gold = p.gold - cost,
            potionCount = p.potionCount + 1
        )
        _progress.value = updated
        repository.saveProgress(updated)
        return "🧪 회복 포션을 구매했어요! (보유: ${updated.potionCount}개)"
    }

    fun useHeartPotion() {
        val p = _progress.value
        val b = _battle.value
        if (b.battleResult != BattleResult.ONGOING || p.potionCount <= 0) return
        if (b.playerCurrentHalfHearts >= b.playerMaxHalfHearts) {
            _battle.update { it.copy(lastFeedback = "❤️ 하트가 이미 가득 차 있어요!") }
            return
        }
        soundManager.playEquip()
        val updatedProgress = p.copy(potionCount = p.potionCount - 1)
        _progress.value = updatedProgress
        repository.saveProgress(updatedProgress)
        _battle.update {
            it.copy(
                playerCurrentHalfHearts = (it.playerCurrentHalfHearts + 2).coerceAtMost(it.playerMaxHalfHearts),
                lastFeedback = "🧪 회복 포션 사용! 하트 +1 회복했어요!"
            )
        }
    }

    fun revealHint() {
        val b = _battle.value
        if (b.battleResult != BattleResult.ONGOING || b.isAwaitingNextConfirm || b.showHint) return
        soundManager.playCardFlip()
        val newHalfHearts = (b.playerCurrentHalfHearts - 1).coerceAtLeast(0)
        val defeated = newHalfHearts == 0
        _battle.update {
            it.copy(
                playerCurrentHalfHearts = newHalfHearts,
                showHint = true,
                battleResult = if (defeated) BattleResult.DEFEAT else BattleResult.ONGOING,
                lastFeedback = if (defeated) {
                    "💔 힌트 사용으로 하트가 절반 사라져 5개를 모두 잃었어요!"
                } else {
                    "💡 힌트를 확인했어요! 하트가 절반(0.5개) 사라졌어요."
                }
            )
        }
    }

    fun buyOrEquipHat(hat: HeroHat): String {
        val p = _progress.value
        if (p.level < hat.requiredLevel) {
            soundManager.playWrong()
            return "🔒 Lv.${hat.requiredLevel} 이상부터 착용할 수 있어요! (현재 Lv.${p.level})"
        }
        if (hat.id in p.ownedHatIds) {
            soundManager.playEquip()
            val updated = syncActiveProfile(p.copy(equippedHat = hat))
            _progress.value = updated
            repository.saveProgress(updated)
            return "${hat.displayName}을(를) 착용했어요! (공격력 +${hat.bonusAttack})"
        }
        if (p.gold < hat.cost) {
            soundManager.playWrong()
            return "골드가 ${hat.cost - p.gold}G 부족해요!"
        }
        soundManager.playEquip()
        val updated = syncActiveProfile(
            p.copy(
                gold = p.gold - hat.cost,
                ownedHatIds = p.ownedHatIds + hat.id,
                equippedHat = hat
            )
        )
        _progress.value = updated
        repository.saveProgress(updated)
        return "${hat.displayName}을(를) 구매하고 착용했어요! (공격력 +${hat.bonusAttack})"
    }

    fun buyOrEquipFaceAccessory(accessory: HeroFaceAccessory): String {
        val p = _progress.value
        if (p.level < accessory.requiredLevel) {
            soundManager.playWrong()
            return "🔒 Lv.${accessory.requiredLevel} 이상부터 착용할 수 있어요! (현재 Lv.${p.level})"
        }
        if (accessory.id in p.ownedFaceAccessoryIds) {
            soundManager.playEquip()
            val updated = syncActiveProfile(p.copy(equippedFaceAccessory = accessory))
            _progress.value = updated
            repository.saveProgress(updated)
            return "${accessory.displayName}을(를) 착용했어요! (공격력 +${accessory.bonusAttack})"
        }
        if (p.gold < accessory.cost) {
            soundManager.playWrong()
            return "골드가 ${accessory.cost - p.gold}G 부족해요!"
        }
        soundManager.playEquip()
        val updated = syncActiveProfile(
            p.copy(
                gold = p.gold - accessory.cost,
                ownedFaceAccessoryIds = p.ownedFaceAccessoryIds + accessory.id,
                equippedFaceAccessory = accessory
            )
        )
        _progress.value = updated
        repository.saveProgress(updated)
        return "${accessory.displayName}을(를) 구매하고 착용했어요! (공격력 +${accessory.bonusAttack})"
    }

    fun saveCurrentRanking(): String {
        val p = _progress.value
        val snapshot = RankingEntry(
            name = "${p.displayHeroName} (기록)",
            hero = p.selectedHero,
            hat = p.equippedHat,
            faceAccessory = p.equippedFaceAccessory,
            capeColor = p.equippedCapeColor,
            grade = p.selectedGrade,
            level = p.level,
            score = p.rankingScore,
            accuracyPercent = p.overallAccuracyPercent
        )
        soundManager.playPurchase()
        val updatedList = (p.savedRankings + snapshot)
            .sortedByDescending { it.score }
            .take(10)
        val updated = p.copy(savedRankings = updatedList)
        _progress.value = updated
        repository.saveProgress(updated)
        return "🏆 ${p.displayHeroName}의 점수(${p.rankingScore}점)를 명예의 전당에 저장했어요!"
    }

    fun startMemoryGame() {
        val currentProgress = _progress.value
        if (currentProgress.isTimeLimitReached) return
        memoryGameSessionId++
        memoryMismatchJob?.cancel()
        memoryMismatchJob = null

        val subject = currentProgress.selectedSubject
        val pairs = buildMemoryPairs(subject, currentProgress.selectedGrade)

        val rawCards = mutableListOf<MemoryCard>()
        pairs.forEachIndexed { pairIdx, (qText, aText) ->
            rawCards.add(MemoryCard(id = pairIdx * 2, pairId = pairIdx, label = qText, isQuestion = true))
            rawCards.add(MemoryCard(id = pairIdx * 2 + 1, pairId = pairIdx, label = aText, isQuestion = false))
        }
        val shuffled = rawCards.shuffled()

        _memoryGame.value = MemoryGameState(
            subject = subject,
            cards = shuffled,
            totalPairs = pairs.size,
            feedback = "${subject.emoji} ${subject.displayName} 짝이 맞는 두 카드를 찾아보세요!"
        )
        _currentScreen.value = AppScreen.MEMORY_GAME
    }

    private fun buildMemoryPairs(subject: LearningSubject, grade: Int): List<Pair<String, String>> {
        val pairs = mutableListOf<Pair<String, String>>()
        val usedRight = mutableSetOf<String>()
        val usedLeft = mutableSetOf<String>()

        when (subject) {
            LearningSubject.MATH -> {
                var attempts = 0
                while (pairs.size < 6 && attempts < 100) {
                    attempts++
                    val problem = problemGenerator.generate(grade = grade, isBoss = false)
                    val shortQ = problem.question
                        .replace(" = ?", "")
                        .replace(" 일 때, □는?", "")
                        .replace("는?", "")
                        .trim()
                    if (shortQ.length <= 13 && shortQ !in usedLeft && problem.correctAnswer !in usedRight) {
                        usedLeft.add(shortQ)
                        usedRight.add(problem.correctAnswer)
                        pairs.add(shortQ to problem.correctAnswer)
                    }
                }
            }

            LearningSubject.CAPITAL -> {
                var attempts = 0
                while (pairs.size < 6 && attempts < 120) {
                    attempts++
                    val problem = capitalGenerator.generate(grade = grade)
                    val flagOnly = problem.question.substringBefore("\n").trim()
                    if (flagOnly.isNotEmpty() && flagOnly !in usedLeft && problem.correctAnswer !in usedRight) {
                        usedLeft.add(flagOnly)
                        usedRight.add(problem.correctAnswer)
                        pairs.add(flagOnly to problem.correctAnswer)
                    }
                }
            }

            LearningSubject.ENGLISH -> {
                val pool = listOf(
                    "Apple" to "사과", "Cat" to "고양이", "Dog" to "강아지",
                    "Rabbit" to "토끼", "Book" to "책", "School" to "학교",
                    "Library" to "도서관", "Winter" to "겨울", "Future" to "미래",
                    "Blue" to "파란색", "Hello" to "안녕", "Same" to "같은"
                ).shuffled()
                pairs.addAll(pool.take(6))
            }

            LearningSubject.HANJA -> {
                val pool = listOf(
                    "山" to "뫼 산", "水" to "물 수", "火" to "불 화",
                    "木" to "나무 목", "日" to "날 일", "月" to "달 월",
                    "大" to "큰 대", "人" to "사람 인", "學" to "배울 학",
                    "春" to "봄 춘", "心" to "마음 심", "花" to "꽃 화"
                ).shuffled()
                pairs.addAll(pool.take(6))
            }

            LearningSubject.SCIENCE -> {
                val pool = listOf(
                    "고체" to "모양 일정", "기체" to "공기·수증기", "증발" to "물→수증기",
                    "응결" to "수증기→물", "광합성" to "잎의 양분", "자전" to "낮과 밤",
                    "공전" to "사계절 변화", "수성" to "태양 가장 가까움", "목성" to "가장 큰 행성"
                ).shuffled()
                pairs.addAll(pool.take(6))
            }

            LearningSubject.ANIMAL -> {
                val pool = listOf(
                    "🐼 판다" to "대나무", "🦒 기린" to "긴 목", "🦘 캥거루" to "아기 주머니",
                    "🐧 펭귄" to "남극 수영", "🐆 치타" to "가장 빠름", "🐨 코알라" to "유칼립투스",
                    "🐪 낙타" to "사막의 혹", "🐙 문어" to "심장 3개"
                ).shuffled()
                pairs.addAll(pool.take(6))
            }

            LearningSubject.HISTORY -> {
                val pool = listOf(
                    "세종대왕" to "훈민정음", "이순신" to "거북선", "장영실" to "앙부일구",
                    "허준" to "동의보감", "김정호" to "대동여지도", "정약용" to "거중기",
                    "강감찬" to "귀주 대첩", "을지문덕" to "살수 대첩", "유관순" to "3·1 운동",
                    "에디슨" to "전구 발명", "뉴턴" to "만유인력", "다빈치" to "모나리자"
                ).shuffled()
                pairs.addAll(pool.take(6))
            }

            LearningSubject.KOREAN -> {
                val pool = listOf(
                    "티끌 모아" to "태산", "가는 말이 고와야" to "오는 말이 곱다", "시작이" to "반이다",
                    "등잔 밑이" to "어둡다", "천 리 길도" to "한 걸음부터", "발이 넓다" to "아는 사람 많음",
                    "입이 무겁다" to "비밀 잘 지킴", "직유법" to "~처럼 비유", "의인법" to "사람처럼 표현"
                ).shuffled()
                pairs.addAll(pool.take(6))
            }

            LearningSubject.IDIOM_PROVERB -> {
                val pool = listOf(
                    "일석이조" to "한 일 두 이익", "작심삼일" to "결심 사흘", "유비무환" to "미리 준비",
                    "역지사지" to "처지 바꿔 생각", "청출어람" to "제자가 뛰어남", "고진감래" to "고생 끝 낙",
                    "티끌 모아" to "태산", "소 잃고" to "외양간 고침", "등잔 밑이" to "어둡다",
                    "결초보은" to "은혜 갚음", "화룡점정" to "핵심 마무리", "어부지리" to "제3자 이익"
                ).shuffled()
                pairs.addAll(pool.take(6))
            }

            LearningSubject.SOCIAL -> {
                val pool = listOf(
                    "국회" to "법률 제정", "정부" to "정책 집행", "법원" to "재판 수행",
                    "독도" to "우리 최동단", "등고선" to "땅의 높낮이", "축척" to "지도 축소 비율",
                    "희소성" to "자원 부족", "한국은행" to "화폐 발행", "삼권분립" to "권력 견제"
                ).shuffled()
                pairs.addAll(pool.take(6))
            }

            LearningSubject.ARTS -> {
                val pool = listOf(
                    "빨강+노랑" to "주황색", "파랑+노랑" to "초록색", "빨강+파랑" to "보라색",
                    "가야금" to "12줄 현악기", "장구" to "국악 장단", "베토벤" to "운명 교향곡",
                    "다 빈치" to "모나리자", "반 고흐" to "별이 빛나는 밤", "김홍도" to "씨름·풍속화"
                ).shuffled()
                pairs.addAll(pool.take(6))
            }

            LearningSubject.ETHICS_TECH -> {
                val pool = listOf(
                    "화재 신고" to "119", "경찰 신고" to "112", "알고리즘" to "해결 절차",
                    "디버깅" to "오류 고치기", "이진수" to "0과 1", "탄소중립" to "순배출 0",
                    "저작권" to "창작물 보호", "단백질" to "근육·성장", "네티켓" to "디지털 예절"
                ).shuffled()
                pairs.addAll(pool.take(6))
            }
        }

        // Safe fallback if fewer than 6
        var fallbackIdx = 1
        while (pairs.size < 6) {
            val a = fallbackIdx + 2
            val b = fallbackIdx + 3
            val ans = (a + b).toString()
            if (ans !in usedRight) {
                usedRight.add(ans)
                pairs.add("$a + $b" to ans)
            }
            fallbackIdx++
        }
        return pairs
    }

    fun flipMemoryCard(cardId: Int) {
        val state = _memoryGame.value
        if (state.isLocked || state.isCompleted) return
        val target = state.cards.find { it.id == cardId } ?: return
        if (target.isFlipped || target.isMatched) return

        soundManager.playCardFlip()

        val updatedCards = state.cards.map {
            if (it.id == cardId) it.copy(isFlipped = true) else it
        }
        val flippedIds = state.flippedCardIds + cardId

        if (flippedIds.size < 2) {
            _memoryGame.value = state.copy(
                cards = updatedCards,
                flippedCardIds = flippedIds
            )
            return
        }

        // Compare two flipped cards
        val first = updatedCards.first { it.id == flippedIds[0] }
        val second = updatedCards.first { it.id == flippedIds[1] }
        val nextMoves = state.moves + 1

        if (first.pairId == second.pairId) {
            soundManager.playCardMatch()
            val matchedCards = updatedCards.map {
                if (it.pairId == first.pairId) it.copy(isMatched = true) else it
            }
            val newMatchedPairs = state.matchedPairs + 1
            val completed = newMatchedPairs >= state.totalPairs

            var rewardGold = 0
            var rewardExp = 0
            if (completed) {
                soundManager.playVictory()
                rewardGold = (35 - (nextMoves - state.totalPairs).coerceAtLeast(0)).coerceAtLeast(15)
                rewardExp = 25
                val (afterReward, _) = applyRewards(_progress.value, rewardExp, rewardGold)
                _progress.value = afterReward
                repository.saveProgress(afterReward)
            }

            _memoryGame.value = state.copy(
                cards = matchedCards,
                flippedCardIds = emptyList(),
                moves = nextMoves,
                matchedPairs = newMatchedPairs,
                isCompleted = completed,
                earnedGold = rewardGold,
                earnedExp = rewardExp,
                feedback = if (completed) "🎉 모든 카드를 맞췄어요!" else "✨ 짝을 찾았어요! 잘했어요!"
            )
        } else {
            // Briefly show mismatch then flip back
            _memoryGame.value = state.copy(
                cards = updatedCards,
                flippedCardIds = flippedIds,
                moves = nextMoves,
                isLocked = true,
                feedback = "아깝다! 위치를 기억해 두세요!"
            )
            val sessionId = memoryGameSessionId
            memoryMismatchJob?.cancel()
            memoryMismatchJob = viewModelScope.launch {
                delay(750L)
                if (!isActive || sessionId != memoryGameSessionId) return@launch
                _memoryGame.update { curr ->
                    curr.copy(
                        cards = curr.cards.map {
                            if (it.id in flippedIds && !it.isMatched) it.copy(isFlipped = false) else it
                        },
                        flippedCardIds = emptyList(),
                        isLocked = false
                    )
                }
            }
        }
    }

    private var sessionAdaptiveGrade: Int? = null

    fun startBattle(mode: GameMode, customStage: Int? = null) {
        val currentProgress = _progress.value
        if (currentProgress.isTimeLimitReached) return

        val stage = when (mode) {
            GameMode.ADVENTURE -> customStage ?: currentProgress.currentStage
            GameMode.DAILY_CHALLENGE -> currentProgress.currentStage
            GameMode.BOSS_RUSH -> {
                val bossStage = ((currentProgress.maxStageReached - 1) / 5 + 1) * 5
                bossStage.coerceAtLeast(5)
            }
        }

        val subject = currentProgress.selectedSubject
        val subjectNormals = GameData.normalMonstersFor(subject)
        val subjectBosses = GameData.bossMonstersFor(subject)

        val monster = when (mode) {
            GameMode.BOSS_RUSH -> {
                val idx = ((stage / 5) - 1) % subjectBosses.size
                subjectBosses[idx]
            }
            GameMode.DAILY_CHALLENGE -> subjectNormals[(currentProgress.dailySolvedCount) % subjectNormals.size]
            GameMode.ADVENTURE -> GameData.monsterForStage(stage, subject)
        }

        val maxHp = if (mode == GameMode.DAILY_CHALLENGE) {
            currentProgress.totalAttack * 10
        } else {
            GameData.scaledHpForStage(monster, stage, currentProgress.level)
        }

        // Lock adaptive grade once per battle session (prevents mid-battle difficulty oscillation!)
        val effectiveGrade = computeAdaptiveGrade(
            baseGrade = currentProgress.selectedGrade,
            recentResults = currentProgress.recentAnswerResults,
            enabled = currentProgress.adaptiveDifficultyEnabled
        )
        sessionAdaptiveGrade = effectiveGrade

        val problem = generateProblemFor(
            subject = subject,
            grade = effectiveGrade,
            isBoss = monster.isBoss || mode == GameMode.BOSS_RUSH
        )

        val maxHalfHearts = currentProgress.heroMaxHearts * 2
        val adaptiveTag = if (currentProgress.adaptiveDifficultyEnabled && effectiveGrade != currentProgress.selectedGrade) {
            " (${adaptiveLevelLabel(currentProgress.selectedGrade, effectiveGrade)})"
        } else {
            ""
        }
        _battle.value = BattleState(
            mode = mode,
            stageNumber = stage,
            monster = monster,
            monsterMaxHp = maxHp,
            monsterCurrentHp = maxHp,
            playerMaxHalfHearts = maxHalfHearts,
            playerCurrentHalfHearts = maxHalfHearts,
            combo = 0,
            currentProblem = problem,
            showHint = false,
            lastFeedback = if (monster.isBoss) "보스 ${monster.name}이(가) 나타났어요!$adaptiveTag" else "${monster.name}이(가) 나타났어요!$adaptiveTag",
            battleResult = BattleResult.ONGOING,
            dailyProgressCount = currentProgress.dailySolvedCount.coerceAtMost(10),
            dailyTargetCount = 10
        )
        _currentScreen.value = AppScreen.BATTLE
    }

    fun toggleAdaptiveDifficulty() {
        _progress.update { current ->
            val updated = current.copy(adaptiveDifficultyEnabled = !current.adaptiveDifficultyEnabled)
            repository.saveProgress(updated)
            updated
        }
    }

    fun toggleReviewReminder(enabled: Boolean) {
        _progress.update { current ->
            val updated = current.copy(reviewReminderEnabled = enabled)
            repository.saveProgress(updated)
            updated
        }
        com.mathmonsterrpg.app.notification.ReviewReminderScheduler.syncSchedule(getApplication(), enabled)
    }

    fun submitWrongNoteReview(entryId: String, selectedChoice: String): Pair<Boolean, String> {
        val current = _progress.value
        val entry = current.wrongNotes.find { it.id == entryId } ?: return false to "이미 복습한 문제예요!"
        val today = LocalDate.now()
        return if (selectedChoice == entry.correctAnswer) {
            soundManager.playCorrect()
            val nextCount = entry.reviewCount + 1
            val mastered = nextCount >= 3
            val rewardGold = if (mastered) 15 else 10
            val rewardExp = if (mastered) 15 else 10
            val (afterReward, _) = applyRewards(current, rewardExp, rewardGold)
            val updatedNotes = if (mastered) {
                afterReward.wrongNotes.filterNot { it.id == entryId }
            } else {
                val days = nextReviewDaysForCount(nextCount)
                val nextDate = today.plusDays(days).toString()
                afterReward.wrongNotes.map {
                    if (it.id == entryId) it.copy(reviewCount = nextCount, nextReviewDate = nextDate) else it
                }
            }
            val updated = afterReward.copy(
                wrongNotes = updatedNotes,
                masteredWrongNoteCount = if (mastered) afterReward.masteredWrongNoteCount + 1 else afterReward.masteredWrongNoteCount
            )
            _progress.value = updated
            repository.saveProgress(updated)
            if (mastered) {
                true to "🎉 3회 복습 완전 정복! (누적 정복 ${updated.masteredWrongNoteCount}문제) +${rewardGold}G · +${rewardExp} EXP"
            } else {
                val days = nextReviewDaysForCount(nextCount)
                true to "✨ 복습 성공! (${nextCount}/3회 · ${days}일 뒤 다시 복습) +${rewardGold}G · +${rewardExp} EXP"
            }
        } else {
            soundManager.playWrong()
            val updatedNotes = current.wrongNotes.map {
                if (it.id == entryId) it.copy(nextReviewDate = today.toString()) else it
            }
            val updated = current.copy(wrongNotes = updatedNotes)
            _progress.value = updated
            repository.saveProgress(updated)
            false to "아쉬워요! 힌트와 해설을 다시 읽고 도전해 보세요!"
        }
    }

    fun deleteWrongNote(entryId: String) {
        _progress.update { current ->
            val updated = current.copy(wrongNotes = current.wrongNotes.filterNot { it.id == entryId })
            repository.saveProgress(updated)
            updated
        }
    }

    fun switchSubjectAndStartBattle(newSubject: LearningSubject) {
        selectSubject(newSubject)
        startBattle(GameMode.ADVENTURE)
    }

    fun startMiniGame(type: com.mathmonsterrpg.app.model.MiniGameType) {
        if (_progress.value.isTimeLimitReached) return
        soundManager.playCardFlip()
        if (type == com.mathmonsterrpg.app.model.MiniGameType.MEMORY_CARD) {
            startMemoryGame()
        } else {
            _activeMiniGame.value = type
            _currentScreen.value = AppScreen.MINI_GAME
        }
    }

    private val claimedColoringSessions = mutableSetOf<String>()
    private val claimedColoringQuizSessions = mutableSetOf<String>()
    private val coloringWorkSeq = java.util.concurrent.atomic.AtomicInteger(0)

    fun saveColoringDraft(templateId: String, partColorHexes: Map<Int, Long>) {
        _progress.update { current ->
            val updatedDrafts = if (partColorHexes.isEmpty()) {
                current.coloringDrafts - templateId
            } else {
                current.coloringDrafts + (templateId to partColorHexes)
            }
            val updated = current.copy(coloringDrafts = updatedDrafts)
            repository.saveProgress(updated)
            updated
        }
    }

    fun claimColoringReward(
        template: com.mathmonsterrpg.app.model.ColoringTemplate,
        partColorHexes: Map<Int, Long>,
        difficulty: com.mathmonsterrpg.app.model.MiniGameDifficulty,
        sessionNonce: Int
    ): Pair<Boolean, String> {
        val sessionKey = "${template.id}_$sessionNonce"
        if (sessionKey in claimedColoringSessions) {
            return false to "이미 이번 작품의 보상을 받았어요!"
        }
        val minRequired = minPartsForCompletion(template.partNames.size)
        if (partColorHexes.size < minRequired) {
            return false to "조금만 더 색칠하면 완성할 수 있어요! (${partColorHexes.size}/${template.partNames.size})"
        }
        claimedColoringSessions.add(sessionKey)
        soundManager.playVictory()

        val current = _progress.value
        val isFirstTime = template.id !in current.completedColoringTemplateIds
        val (goldReward, expReward, potionReward) = calculateColoringReward(
            isFirstTime = isFirstTime,
            difficulty = difficulty
        )
        val (afterReward, _) = applyRewards(current, expReward, goldReward)
        val newWork = com.mathmonsterrpg.app.model.SavedColoringWork(
            id = "cw_${System.currentTimeMillis()}_${coloringWorkSeq.incrementAndGet()}",
            templateId = template.id,
            partColorHexes = partColorHexes,
            completedDate = LocalDate.now().toString()
        )
        val updatedWorks = (listOf(newWork) + afterReward.savedColoringWorks).take(24)
        val updatedCompleted = afterReward.completedColoringTemplateIds + template.id
        val updated = afterReward.copy(
            potionCount = afterReward.potionCount + potionReward,
            savedColoringWorks = updatedWorks,
            completedColoringTemplateIds = updatedCompleted
        )
        _progress.value = updated
        repository.saveProgress(updated)

        val msg = if (isFirstTime) {
            "🎉 새 도안 완성! +${goldReward}G · +${expReward} EXP · 🧪+${potionReward} (갤러리 저장 완료!)"
        } else {
            "🎨 다시 완성 보상! +${goldReward}G · +${expReward} EXP (갤러리에 새 작품이 저장됐어요!)"
        }
        return true to msg
    }

    fun claimColoringQuizBonus(templateId: String, sessionNonce: Int): Pair<Boolean, String> {
        val quizKey = "quiz_${templateId}_$sessionNonce"
        if (quizKey in claimedColoringQuizSessions) {
            return false to "이미 이번 보너스 퀴즈 보상을 받았어요!"
        }
        claimedColoringQuizSessions.add(quizKey)
        soundManager.playCorrect()
        val (afterReward, _) = applyRewards(_progress.value, addExp = 10, addGold = 15)
        _progress.value = afterReward
        repository.saveProgress(afterReward)
        return true to "🌟 정답! 자연학습 보너스 +15G · +10 EXP를 받았어요!"
    }

    fun completeMiniGame(goldReward: Int = 25, expReward: Int = 20, potionReward: Int = 1) {
        soundManager.playVictory()
        val (afterReward, _) = applyRewards(_progress.value, expReward, goldReward)
        val updated = afterReward.copy(potionCount = afterReward.potionCount + potionReward)
        _progress.value = updated
        repository.saveProgress(updated)
    }

    fun playMiniGameTap() {
        soundManager.playCardFlip()
    }

    fun playMiniGameCorrect() {
        soundManager.playCardMatch()
    }

    fun playMiniGameWrong() {
        soundManager.playWrong()
    }

    fun submitAnswer(selectedChoice: String) {
        val b = _battle.value
        val problem = b.currentProblem ?: return
        if (b.battleResult != BattleResult.ONGOING || b.isAwaitingNextConfirm) return

        val isCorrect = selectedChoice == problem.correctAnswer
        val p = _progress.value

        val prevTopicStats = p.topicStats[problem.topic] ?: TopicStats()
        val updatedTopicStats = p.topicStats.toMutableMap().apply {
            put(
                problem.topic,
                TopicStats(
                    attempted = prevTopicStats.attempted + 1,
                    correct = prevTopicStats.correct + if (isCorrect) 1 else 0
                )
            )
        }
        val subjKey = p.selectedSubject.id
        val prevSubjStats = p.subjectStats[subjKey] ?: TopicStats()
        val updatedSubjectStats = p.subjectStats.toMutableMap().apply {
            put(
                subjKey,
                TopicStats(
                    attempted = prevSubjStats.attempted + 1,
                    correct = prevSubjStats.correct + if (isCorrect) 1 else 0
                )
            )
        }
        val updatedRecentResults = (p.recentAnswerResults + isCorrect).takeLast(10)
        val todayStr = LocalDate.now().toString()
        val updatedDailyHistory = recordDailyAccuracy(p.dailyAccuracyHistory, todayStr, isCorrect)

        if (isCorrect) {
            val newCombo = b.combo + 1
            val critMultiplier = when {
                newCombo >= 5 -> 2.0
                newCombo >= 3 -> 1.5
                else -> 1.0
            }
            val damage = (p.totalAttack * critMultiplier).toInt()
            val newMonsterHp = (b.monsterCurrentHp - damage).coerceAtLeast(0)
            val isCrit = critMultiplier > 1.0

            val newDailyCount = if (b.mode == GameMode.DAILY_CHALLENGE) {
                (b.dailyProgressCount + 1).coerceAtMost(b.dailyTargetCount)
            } else {
                p.dailySolvedCount
            }

            val monsterDefeated = newMonsterHp == 0
            val dailyJustCompleted = b.mode == GameMode.DAILY_CHALLENGE && newDailyCount >= b.dailyTargetCount

            when {
                dailyJustCompleted || monsterDefeated -> soundManager.playVictory()
                isCrit -> soundManager.playCritical()
                else -> soundManager.playCorrect()
            }

            var updatedProgress = p.copy(
                totalSolved = p.totalSolved + 1,
                totalCorrect = p.totalCorrect + 1,
                bestCombo = maxOf(p.bestCombo, newCombo),
                topicStats = updatedTopicStats,
                subjectStats = updatedSubjectStats,
                dailyAccuracyHistory = updatedDailyHistory,
                recentAnswerResults = updatedRecentResults,
                dailySolvedCount = if (b.mode == GameMode.DAILY_CHALLENGE) newDailyCount else p.dailySolvedCount
            )

            var earnedExp = 0
            var earnedGold = 0
            var leveledUp = false

            if (dailyJustCompleted) {
                val bonusGold = if (!p.dailyCompletedToday) 50 else 15
                val bonusExp = if (!p.dailyCompletedToday) 40 else 15
                earnedExp = bonusExp
                earnedGold = bonusGold
                val (afterLevel, didLevelUp) = applyRewards(updatedProgress, bonusExp, bonusGold)
                leveledUp = didLevelUp
                updatedProgress = afterLevel.copy(
                    dailyCompletedToday = true,
                    dailyStreak = if (!p.dailyCompletedToday) p.dailyStreak + 1 else p.dailyStreak
                )
            } else if (monsterDefeated) {
                earnedExp = b.monster.expReward + b.stageNumber * 2
                earnedGold = b.monster.goldReward + b.stageNumber
                val (afterLevel, didLevelUp) = applyRewards(updatedProgress, earnedExp, earnedGold)
                leveledUp = didLevelUp
                val updatedCounts = afterLevel.defeatedMonsterCounts.toMutableMap().apply {
                    put(b.monster.id, (get(b.monster.id) ?: 0) + 1)
                }
                val nextStage = if (b.mode == GameMode.ADVENTURE) b.stageNumber + 1 else afterLevel.currentStage
                updatedProgress = afterLevel.copy(
                    defeatedMonsterCounts = updatedCounts,
                    currentStage = nextStage,
                    maxStageReached = maxOf(afterLevel.maxStageReached, nextStage)
                )
            }

            _progress.value = updatedProgress
            repository.saveProgress(updatedProgress)

            val feedbackText = when {
                dailyJustCompleted -> "🎉 정답 (${problem.correctAnswer})! 오늘의 10문제 완료! (+$earnedGold G)"
                monsterDefeated -> "🏆 정답 (${problem.correctAnswer})! ${b.monster.name} 처치! (+$earnedExp EXP, +$earnedGold G)"
                newCombo >= 5 -> "⚡ 정답 (${problem.correctAnswer})! 슈퍼 크리티컬 $damage 데미지! (${newCombo}콤보)"
                isCrit -> "🔥 정답 (${problem.correctAnswer})! 크리티컬 $damage 데미지! (${newCombo}콤보)"
                else -> "✨ 정답 (${problem.correctAnswer})! $damage 데미지! 확인 후 다음으로 넘어가세요."
            }

            val result = when {
                dailyJustCompleted -> BattleResult.DAILY_COMPLETED
                monsterDefeated -> BattleResult.VICTORY
                else -> BattleResult.ONGOING
            }

            // Keep currentProblem visible so the student can verify the correct answer before advancing
            _battle.value = b.copy(
                monsterCurrentHp = newMonsterHp,
                combo = newCombo,
                selectedChoice = selectedChoice,
                isAwaitingNextConfirm = result == BattleResult.ONGOING,
                showHint = false,
                lastFeedback = feedbackText,
                lastDamageDealt = damage,
                isCriticalHit = isCrit,
                isMonsterHitAnim = true,
                isPlayerHitAnim = false,
                battleResult = result,
                earnedExp = earnedExp,
                earnedGold = earnedGold,
                leveledUp = leveledUp,
                dailyProgressCount = newDailyCount
            )

            viewModelScope.launch {
                delay(320L)
                _battle.update { it.copy(isMonsterHitAnim = false) }
            }
        } else {
            soundManager.playWrong()
            val newHalfHearts = (b.playerCurrentHalfHearts - 2).coerceAtLeast(0)
            val defeated = newHalfHearts == 0

            val newWrongEntry = com.mathmonsterrpg.app.model.WrongAnswerEntry(
                id = "wn_${System.currentTimeMillis()}_${feedbackSeq.incrementAndGet()}",
                subjectId = subjKey,
                grade = problem.grade,
                question = problem.question,
                choices = problem.choices,
                correctAnswer = problem.correctAnswer,
                userWrongAnswer = selectedChoice,
                hint = problem.hint,
                wrongDate = todayStr,
                reviewCount = 0,
                nextReviewDate = todayStr
            )
            val dedupedWrongNotes = pruneWrongNotes(
                listOf(newWrongEntry) + p.wrongNotes.filterNot { it.question == problem.question },
                maxSize = 50
            )

            val updatedProgress = p.copy(
                totalSolved = p.totalSolved + 1,
                topicStats = updatedTopicStats,
                subjectStats = updatedSubjectStats,
                dailyAccuracyHistory = updatedDailyHistory,
                recentAnswerResults = updatedRecentResults,
                wrongNotes = dedupedWrongNotes
            )
            _progress.value = updatedProgress
            repository.saveProgress(updatedProgress)

            _battle.value = b.copy(
                playerCurrentHalfHearts = newHalfHearts,
                combo = 0,
                selectedChoice = selectedChoice,
                isAwaitingNextConfirm = false,
                wrongShakeTrigger = b.wrongShakeTrigger + 1,
                showHint = true,
                lastFeedback = if (defeated) "💔 하트 5개를 모두 잃었어요! 오답 노트에 저장되었어요." else "틀렸어요! 오답 노트에 저장되었어요 — 아래 힌트·해설을 보고 다시 풀어보세요!",
                lastDamageDealt = 0,
                isCriticalHit = false,
                isMonsterHitAnim = false,
                isPlayerHitAnim = true,
                battleResult = if (defeated) BattleResult.DEFEAT else BattleResult.ONGOING
            )

            viewModelScope.launch {
                delay(380L)
                _battle.update { it.copy(isPlayerHitAnim = false) }
            }
        }
    }

    fun proceedToNextProblem() {
        val b = _battle.value
        if (!b.isAwaitingNextConfirm || b.battleResult != BattleResult.ONGOING) return
        soundManager.playCardFlip()
        val p = _progress.value
        // Reuse the battle-session locked adaptive grade so difficulty never oscillates mid-battle
        val effectiveGrade = if (p.adaptiveDifficultyEnabled) {
            sessionAdaptiveGrade ?: p.selectedGrade
        } else {
            p.selectedGrade
        }
        val nextProblem = generateProblemFor(
            subject = p.selectedSubject,
            grade = effectiveGrade,
            isBoss = b.monster.isBoss || b.mode == GameMode.BOSS_RUSH
        )
        val adaptiveTag = if (p.adaptiveDifficultyEnabled && effectiveGrade != p.selectedGrade) {
            " (${adaptiveLevelLabel(p.selectedGrade, effectiveGrade)})"
        } else {
            ""
        }
        _battle.value = b.copy(
            currentProblem = nextProblem,
            selectedChoice = null,
            isAwaitingNextConfirm = false,
            showHint = false,
            lastFeedback = "다음 문제에 도전하세요!$adaptiveTag"
        )
    }

    private fun applyRewards(progress: PlayerProgress, addExp: Int, addGold: Int): Pair<PlayerProgress, Boolean> {
        var level = progress.level
        var exp = progress.exp + addExp
        var leveledUp = false
        while (exp >= level * 50) {
            exp -= level * 50
            level++
            leveledUp = true
        }
        val updated = syncActiveProfile(
            progress.copy(
                level = level,
                exp = exp,
                gold = progress.gold + addGold
            )
        )
        return updated to leveledUp
    }

    fun buyOrEquipWeapon(weapon: Weapon): String {
        val p = _progress.value
        if (p.level < weapon.requiredLevel) {
            soundManager.playWrong()
            return "🔒 Lv.${weapon.requiredLevel} 이상부터 장착할 수 있어요! (현재 Lv.${p.level})"
        }
        if (weapon.id in p.ownedWeaponIds) {
            soundManager.playEquip()
            val updated = syncActiveProfile(p.copy(equippedWeaponId = weapon.id))
            _progress.value = updated
            repository.saveProgress(updated)
            val enh = updated.weaponEnhanceLevel(weapon.id)
            val enhLabel = if (enh > 0) " +$enh" else ""
            return "${weapon.name}$enhLabel 을(를) 장착했어요! (공격력 +${updated.effectiveWeaponAttack(weapon)})"
        }
        if (p.gold < weapon.cost) {
            soundManager.playWrong()
            return "골드가 ${weapon.cost - p.gold}G 부족해요!"
        }
        soundManager.playEquip()
        val updated = syncActiveProfile(
            p.copy(
                gold = p.gold - weapon.cost,
                ownedWeaponIds = p.ownedWeaponIds + weapon.id,
                equippedWeaponId = weapon.id
            )
        )
        _progress.value = updated
        repository.saveProgress(updated)
        return "${weapon.name}을(를) 구매하고 장착했어요! (공격력 +${updated.effectiveWeaponAttack(weapon)})"
    }

    fun enhanceWeapon(weapon: Weapon): String {
        val p = _progress.value
        if (weapon.id !in p.ownedWeaponIds) {
            soundManager.playWrong()
            return "먼저 ${weapon.name}을(를) 구매해야 강화할 수 있어요!"
        }
        if (p.level < weapon.requiredLevel) {
            soundManager.playWrong()
            return "🔒 Lv.${weapon.requiredLevel} 이상 용사만 강화할 수 있어요!"
        }
        val currentEnh = p.weaponEnhanceLevel(weapon.id)
        if (currentEnh >= weapon.maxEnhanceLevel) {
            soundManager.playWrong()
            return "✨ ${weapon.name}은(는) 이미 최고 강화(+${weapon.maxEnhanceLevel}) 상태예요!"
        }
        val cost = p.nextEnhanceCost(weapon)
        if (p.gold < cost) {
            soundManager.playWrong()
            return "강화 골드가 ${cost - p.gold}G 부족해요! (필요: ${cost}G)"
        }
        soundManager.playCritical()
        val nextEnh = currentEnh + 1
        val updated = syncActiveProfile(
            p.copy(
                gold = p.gold - cost,
                weaponEnhancements = p.weaponEnhancements + (weapon.id to nextEnh)
            )
        )
        _progress.value = updated
        repository.saveProgress(updated)
        return "🔨 ${weapon.name} +$nextEnh 강화 성공! 공격력 +${weapon.attackPerEnhance} 상승 (총 +${updated.effectiveWeaponAttack(weapon)})"
    }

    fun updateTimeLimitMinutes(minutes: Int) {
        _progress.update {
            val updated = it.copy(dailyTimeLimitMinutes = minutes.coerceAtLeast(0))
            repository.saveProgress(updated)
            updated
        }
    }

    fun resetAllProgress() {
        repository.resetProgress()
        claimedColoringSessions.clear()
        claimedColoringQuizSessions.clear()
        val fresh = syncDateFields(PlayerProgress())
        soundManager.enabled = fresh.soundEnabled
        soundManager.bgmEnabled = fresh.bgmEnabled
        _progress.value = fresh
        repository.saveProgress(fresh)
    }

    fun addFeedbackPost(
        category: com.mathmonsterrpg.app.model.FeedbackCategory,
        author: String,
        title: String,
        content: String
    ): String {
        val cleanTitle = title.trim()
        val cleanContent = content.trim()
        if (cleanTitle.isEmpty()) return "제목을 입력해 주세요!"
        if (cleanContent.isEmpty()) return "문의 또는 피드백 내용을 입력해 주세요!"
        val cleanAuthor = author.trim().ifEmpty { _progress.value.displayHeroName }
        val newPost = com.mathmonsterrpg.app.model.FeedbackPost(
            id = "fb_${System.currentTimeMillis()}_${feedbackSeq.incrementAndGet()}",
            category = category,
            author = cleanAuthor,
            title = cleanTitle,
            content = cleanContent,
            createdDate = LocalDate.now().toString(),
            isResolved = false
        )
        soundManager.playCorrect()
        val updated = listOf(newPost) + _feedbackPosts.value
        _feedbackPosts.value = updated
        repository.saveFeedbackPosts(updated)
        return "📮 게시판에 등록되었어요! 소중한 의견 감사합니다."
    }

    fun toggleFeedbackResolved(postId: String) {
        val updated = _feedbackPosts.value.map { post ->
            if (post.id == postId) post.copy(isResolved = !post.isResolved) else post
        }
        _feedbackPosts.value = updated
        repository.saveFeedbackPosts(updated)
    }

    fun deleteFeedbackPost(postId: String) {
        val updated = _feedbackPosts.value.filterNot { it.id == postId }
        _feedbackPosts.value = updated
        repository.saveFeedbackPosts(updated)
    }

    override fun onCleared() {
        super.onCleared()
        repository.saveProgress(_progress.value)
        soundManager.release()
    }

    companion object {
        internal fun computeAdaptiveGrade(
            baseGrade: Int,
            recentResults: List<Boolean>,
            enabled: Boolean
        ): Int {
            val clampedBase = baseGrade.coerceIn(1, 6)
            if (!enabled || recentResults.size < 4) return clampedBase
            val accuracy = (recentResults.count { it } * 100) / recentResults.size
            return when {
                accuracy >= 85 -> (clampedBase + 1).coerceAtMost(6)
                accuracy <= 45 -> (clampedBase - 1).coerceAtLeast(1)
                else -> clampedBase
            }
        }

        internal fun adaptiveLevelLabel(baseGrade: Int, effectiveGrade: Int): String = when {
            effectiveGrade > baseGrade -> "🔥 도전 단계 (${effectiveGrade}학년 수준)"
            effectiveGrade < baseGrade -> "🌱 기초 다지기 (${effectiveGrade}학년 수준)"
            else -> "✨ 맞춤 난이도 (${baseGrade}학년)"
        }

        internal fun nextReviewDaysForCount(newReviewCount: Int): Long = when (newReviewCount) {
            1 -> 1L
            2 -> 3L
            else -> 7L
        }

        /**
         * When wrong notes exceed [maxSize], always keep the newest item (index 0) and
         * preserve entries closer to mastery (reviewCount 2 > 1 > 0) ahead of brand-new FIFO eviction.
         */
        internal fun pruneWrongNotes(
            notes: List<com.mathmonsterrpg.app.model.WrongAnswerEntry>,
            maxSize: Int = 50
        ): List<com.mathmonsterrpg.app.model.WrongAnswerEntry> {
            if (notes.size <= maxSize || maxSize <= 0) return notes
            val newest = notes.first()
            val rest = notes.drop(1)
            val keptRest = rest
                .mapIndexed { idx, entry -> idx to entry }
                .sortedWith(
                    compareByDescending<Pair<Int, com.mathmonsterrpg.app.model.WrongAnswerEntry>> { it.second.reviewCount }
                        .thenBy { it.first } // preserve recency within same reviewCount
                )
                .take(maxSize - 1)
                .sortedBy { it.first } // restore original recency display order
                .map { it.second }
            return listOf(newest) + keptRest
        }

        /** Record today's attempt/correct into a rolling 7-day map for ParentScreen weekly trend chart. */
        internal fun recordDailyAccuracy(
            history: Map<String, TopicStats>,
            dateKey: String,
            isCorrect: Boolean,
            maxDays: Int = 7
        ): Map<String, TopicStats> {
            val prev = history[dateKey] ?: TopicStats()
            val updated = history + (
                dateKey to TopicStats(
                    attempted = prev.attempted + 1,
                    correct = prev.correct + if (isCorrect) 1 else 0
                )
            )
            return updated.entries
                .sortedBy { it.key }
                .takeLast(maxDays)
                .associate { it.key to it.value }
        }

        internal fun minPartsForCompletion(totalParts: Int): Int =
            kotlin.math.ceil(totalParts * 0.83).toInt().coerceIn(1, totalParts)

        internal fun calculateColoringReward(
            isFirstTime: Boolean,
            difficulty: com.mathmonsterrpg.app.model.MiniGameDifficulty
        ): Triple<Int, Int, Int> {
            return if (isFirstTime) {
                Triple(difficulty.goldReward, difficulty.expReward, difficulty.potionReward)
            } else {
                Triple(15, 10, 0)
            }
        }

        internal fun syncDateFieldsForDate(
            p: PlayerProgress,
            today: String,
            yesterday: String
        ): PlayerProgress {
            var updated = p
            if (updated.lastPlayDate != today) {
                updated = updated.copy(lastPlayDate = today, todayPlaySeconds = 0)
            }
            if (updated.dailySolvedDate != today) {
                val keepStreak = updated.dailySolvedDate == yesterday && updated.dailyCompletedToday
                updated = updated.copy(
                    dailySolvedDate = today,
                    dailySolvedCount = 0,
                    dailyCompletedToday = false,
                    dailyStreak = if (keepStreak) updated.dailyStreak else 0
                )
            }
            return updated
        }
    }
}
