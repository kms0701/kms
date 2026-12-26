package com.mathmonsterrpg.app.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.mathmonsterrpg.app.audio.SoundEffectManager
import com.mathmonsterrpg.app.data.GameRepository
import com.mathmonsterrpg.app.engine.AnimalProblemGenerator
import com.mathmonsterrpg.app.engine.CapitalProblemGenerator
import com.mathmonsterrpg.app.engine.EnglishProblemGenerator
import com.mathmonsterrpg.app.engine.HanjaProblemGenerator
import com.mathmonsterrpg.app.engine.MathProblemGenerator
import com.mathmonsterrpg.app.engine.ScienceProblemGenerator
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
    SHOP,
    DEX,
    RANKING,
    PARENT
}

class GameViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = GameRepository(application)
    private val problemGenerator = MathProblemGenerator()
    private val scienceGenerator = ScienceProblemGenerator()
    private val englishGenerator = EnglishProblemGenerator()
    private val hanjaGenerator = HanjaProblemGenerator()
    private val animalGenerator = AnimalProblemGenerator()
    private val capitalGenerator = CapitalProblemGenerator()
    private val soundManager = SoundEffectManager()

    private val _currentScreen = MutableStateFlow(AppScreen.HOME)
    val currentScreen: StateFlow<AppScreen> = _currentScreen.asStateFlow()

    private val _progress = MutableStateFlow(syncDateFields(repository.loadProgress()))
    val progress: StateFlow<PlayerProgress> = _progress.asStateFlow()

    private val _battle = MutableStateFlow(BattleState())
    val battle: StateFlow<BattleState> = _battle.asStateFlow()

    private val _memoryGame = MutableStateFlow(MemoryGameState())
    val memoryGame: StateFlow<MemoryGameState> = _memoryGame.asStateFlow()

    init {
        soundManager.enabled = _progress.value.soundEnabled
        repository.saveProgress(_progress.value)
        startPlayTimeTracker()
    }

    private fun startPlayTimeTracker() {
        viewModelScope.launch {
            while (true) {
                delay(5000L)
                val today = LocalDate.now().toString()
                _progress.update { current ->
                    val synced = if (current.lastPlayDate != today) {
                        current.copy(
                            lastPlayDate = today,
                            todayPlaySeconds = 5,
                            dailySolvedDate = today,
                            dailySolvedCount = 0,
                            dailyCompletedToday = false
                        )
                    } else {
                        current.copy(todayPlaySeconds = current.todayPlaySeconds + 5)
                    }
                    repository.saveProgress(synced)
                    synced
                }
            }
        }
    }

    private fun syncDateFields(p: PlayerProgress): PlayerProgress {
        val today = LocalDate.now().toString()
        var updated = p
        if (updated.lastPlayDate != today) {
            updated = updated.copy(lastPlayDate = today, todayPlaySeconds = 0)
        }
        if (updated.dailySolvedDate != today) {
            val yesterday = LocalDate.now().minusDays(1).toString()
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

    fun updateHeroName(name: String) {
        val trimmed = name.trim().take(10)
        _progress.update {
            val updated = it.copy(heroName = trimmed)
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

    private fun generateProblemFor(subject: LearningSubject, grade: Int, isBoss: Boolean): MathProblem =
        when (subject) {
            LearningSubject.MATH -> problemGenerator.generate(grade = grade, isBoss = isBoss)
            LearningSubject.SCIENCE -> scienceGenerator.generate(grade = grade)
            LearningSubject.ENGLISH -> englishGenerator.generate(grade = grade)
            LearningSubject.HANJA -> hanjaGenerator.generate(grade = grade)
            LearningSubject.ANIMAL -> animalGenerator.generate(grade = grade)
            LearningSubject.CAPITAL -> capitalGenerator.generate(grade = grade)
        }

    fun selectGrade(grade: Int) {
        val clamped = grade.coerceIn(1, 6)
        _progress.update {
            val updated = it.copy(selectedGrade = clamped)
            repository.saveProgress(updated)
            updated
        }
    }

    fun selectHero(hero: HeroCharacter) {
        soundManager.playCardFlip()
        _progress.update {
            val updated = it.copy(selectedHero = hero)
            repository.saveProgress(updated)
            updated
        }
    }

    fun selectCapeColor(capeColor: HeroCapeColor) {
        soundManager.playCardFlip()
        _progress.update {
            val updated = it.copy(equippedCapeColor = capeColor)
            repository.saveProgress(updated)
            updated
        }
    }

    fun buyOrEquipHat(hat: HeroHat): String {
        val p = _progress.value
        if (hat.id in p.ownedHatIds) {
            soundManager.playCardFlip()
            val updated = p.copy(equippedHat = hat)
            _progress.value = updated
            repository.saveProgress(updated)
            return "${hat.displayName}을(를) 착용했어요!"
        }
        if (p.gold < hat.cost) {
            soundManager.playWrong()
            return "골드가 ${hat.cost - p.gold}G 부족해요!"
        }
        soundManager.playPurchase()
        val updated = p.copy(
            gold = p.gold - hat.cost,
            ownedHatIds = p.ownedHatIds + hat.id,
            equippedHat = hat
        )
        _progress.value = updated
        repository.saveProgress(updated)
        return "${hat.displayName}을(를) 구매하고 착용했어요!"
    }

    fun buyOrEquipFaceAccessory(accessory: HeroFaceAccessory): String {
        val p = _progress.value
        if (accessory.id in p.ownedFaceAccessoryIds) {
            soundManager.playCardFlip()
            val updated = p.copy(equippedFaceAccessory = accessory)
            _progress.value = updated
            repository.saveProgress(updated)
            return "${accessory.displayName}을(를) 착용했어요!"
        }
        if (p.gold < accessory.cost) {
            soundManager.playWrong()
            return "골드가 ${accessory.cost - p.gold}G 부족해요!"
        }
        soundManager.playPurchase()
        val updated = p.copy(
            gold = p.gold - accessory.cost,
            ownedFaceAccessoryIds = p.ownedFaceAccessoryIds + accessory.id,
            equippedFaceAccessory = accessory
        )
        _progress.value = updated
        repository.saveProgress(updated)
        return "${accessory.displayName}을(를) 구매하고 착용했어요!"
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

        val pairs = mutableListOf<Pair<String, String>>()
        val usedAnswers = mutableSetOf<String>()
        var attempts = 0
        while (pairs.size < 6 && attempts < 100) {
            attempts++
            val problem = problemGenerator.generate(grade = currentProgress.selectedGrade, isBoss = false)
            val shortQuestion = problem.question
                .replace(" = ?", "")
                .replace(" 일 때, □는?", "")
                .replace("는?", "")
                .trim()
            // Keep cards readable and answers unique so any matching pair is unambiguous
            if (shortQuestion.length <= 13 && problem.correctAnswer !in usedAnswers) {
                usedAnswers.add(problem.correctAnswer)
                pairs.add(shortQuestion to problem.correctAnswer)
            }
        }
        // Fallback simple pairs if needed
        var fallbackIdx = 1
        while (pairs.size < 6) {
            val a = fallbackIdx + 2
            val b = fallbackIdx + 3
            val ans = (a + b).toString()
            if (ans !in usedAnswers) {
                usedAnswers.add(ans)
                pairs.add("$a + $b" to ans)
            }
            fallbackIdx++
        }

        val rawCards = mutableListOf<MemoryCard>()
        pairs.forEachIndexed { pairIdx, (qText, aText) ->
            rawCards.add(MemoryCard(id = pairIdx * 2, pairId = pairIdx, label = qText, isQuestion = true))
            rawCards.add(MemoryCard(id = pairIdx * 2 + 1, pairId = pairIdx, label = aText, isQuestion = false))
        }
        val shuffled = rawCards.shuffled()

        _memoryGame.value = MemoryGameState(
            cards = shuffled,
            totalPairs = pairs.size
        )
        _currentScreen.value = AppScreen.MEMORY_GAME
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
            viewModelScope.launch {
                delay(750L)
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

        val problem = generateProblemFor(
            subject = subject,
            grade = currentProgress.selectedGrade,
            isBoss = monster.isBoss || mode == GameMode.BOSS_RUSH
        )

        _battle.value = BattleState(
            mode = mode,
            stageNumber = stage,
            monster = monster,
            monsterMaxHp = maxHp,
            monsterCurrentHp = maxHp,
            playerMaxHearts = 3,
            playerCurrentHearts = 3,
            combo = 0,
            currentProblem = problem,
            showHint = false,
            lastFeedback = if (monster.isBoss) "보스 ${monster.name}이(가) 나타났어요!" else "${monster.name}이(가) 나타났어요!",
            battleResult = BattleResult.ONGOING,
            dailyProgressCount = currentProgress.dailySolvedCount.coerceAtMost(10),
            dailyTargetCount = 10
        )
        _currentScreen.value = AppScreen.BATTLE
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
            val newHearts = (b.playerCurrentHearts - 1).coerceAtLeast(0)
            val defeated = newHearts == 0

            val updatedProgress = p.copy(
                totalSolved = p.totalSolved + 1,
                topicStats = updatedTopicStats
            )
            _progress.value = updatedProgress
            repository.saveProgress(updatedProgress)

            _battle.value = b.copy(
                playerCurrentHearts = newHearts,
                combo = 0,
                selectedChoice = selectedChoice,
                isAwaitingNextConfirm = false,
                wrongShakeTrigger = b.wrongShakeTrigger + 1,
                showHint = true,
                lastFeedback = if (defeated) "아쉬워요! 힌트를 보고 다시 도전해 볼까요?" else "틀렸어요! 흔들흔들~ 아래 힌트를 보고 다시 풀어보세요!",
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
        val nextProblem = generateProblemFor(
            subject = p.selectedSubject,
            grade = p.selectedGrade,
            isBoss = b.monster.isBoss || b.mode == GameMode.BOSS_RUSH
        )
        _battle.value = b.copy(
            currentProblem = nextProblem,
            selectedChoice = null,
            isAwaitingNextConfirm = false,
            showHint = false,
            lastFeedback = "다음 문제에 도전하세요!"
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
        return progress.copy(
            level = level,
            exp = exp,
            gold = progress.gold + addGold
        ) to leveledUp
    }

    fun buyOrEquipWeapon(weapon: Weapon): String {
        val p = _progress.value
        if (weapon.id in p.ownedWeaponIds) {
            soundManager.playCardFlip()
            val updated = p.copy(equippedWeaponId = weapon.id)
            _progress.value = updated
            repository.saveProgress(updated)
            return "${weapon.name}을(를) 장착했어요!"
        }
        if (p.gold < weapon.cost) {
            soundManager.playWrong()
            return "골드가 ${weapon.cost - p.gold}G 부족해요!"
        }
        soundManager.playPurchase()
        val updated = p.copy(
            gold = p.gold - weapon.cost,
            ownedWeaponIds = p.ownedWeaponIds + weapon.id,
            equippedWeaponId = weapon.id
        )
        _progress.value = updated
        repository.saveProgress(updated)
        return "${weapon.name}을(를) 구매하고 장착했어요!"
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
        val fresh = syncDateFields(PlayerProgress())
        soundManager.enabled = fresh.soundEnabled
        _progress.value = fresh
        repository.saveProgress(fresh)
    }
}
