package com.mathmonsterrpg.app.model

enum class HeroCharacter(
    val id: String,
    val displayName: String,
    val subtitle: String,
    val primaryColorHex: Long,
    val accentColorHex: Long
) {
    CAT(
        id = "cat",
        displayName = "고양이 용사",
        subtitle = "날렵하고 똑똑한 고양이",
        primaryColorHex = 0xFFFFB74D,
        accentColorHex = 0xFFF48FB1
    ),
    RABBIT(
        id = "rabbit",
        displayName = "토끼 용사",
        subtitle = "깡총깡총 용감한 토끼",
        primaryColorHex = 0xFFFFFFFF,
        accentColorHex = 0xFFF8BBD0
    );

    companion object {
        fun fromId(id: String): HeroCharacter =
            entries.find { it.id == id } ?: CAT
    }
}

enum class GameMode(val title: String) {
    ADVENTURE("모험 모드"),
    DAILY_CHALLENGE("일일 도전"),
    BOSS_RUSH("보스전")
}

enum class MonsterType {
    SLIME,
    MUSHROOM,
    GOBLIN,
    BAT,
    BABY_DRAGON,
    ICE_GOLEM,
    GHOST_KNIGHT,
    STAR_OWL,
    LAVA_TURTLE,
    BOSS_KING_SLIME,
    BOSS_MATH_LORD,
    BOSS_COSMIC_DRAGON
}

data class MonsterTemplate(
    val id: String,
    val name: String,
    val type: MonsterType,
    val description: String,
    val baseHp: Int,
    val expReward: Int,
    val goldReward: Int,
    val isBoss: Boolean = false,
    val primaryColorHex: Long,
    val accentColorHex: Long
)

data class Weapon(
    val id: String,
    val name: String,
    val bonusAttack: Int,
    val cost: Int,
    val description: String,
    val iconEmoji: String
)

data class TopicStats(
    val attempted: Int = 0,
    val correct: Int = 0
) {
    val accuracyPercent: Int
        get() = if (attempted == 0) 0 else (correct * 100) / attempted
}

enum class HeroHat(
    val id: String,
    val displayName: String,
    val emoji: String,
    val cost: Int
) {
    NONE("none", "기본(없음)", "🐾", 0),
    RIBBON("ribbon", "핑크 리본", "🎀", 30),
    FLOWER("flower", "봄꽃 핀", "🌸", 45),
    STAR_BAND("star_band", "별빛 머리띠", "⭐", 70),
    WIZARD_HAT("wizard_hat", "마법사 모자", "🎩", 110),
    CROWN("crown", "황금 왕관", "👑", 160);

    companion object {
        fun fromId(id: String): HeroHat = entries.find { it.id == id } ?: NONE
    }
}

enum class HeroCapeColor(
    val id: String,
    val displayName: String,
    val colorHex: Long
) {
    INDIGO("indigo", "용사의 파랑", 0xFF6366F1),
    PINK("pink", "딸기 핑크", 0xFFEC4899),
    EMERALD("emerald", "숲속 초록", 0xFF10B981),
    AMBER("amber", "햇살 골드", 0xFFF59E0B),
    SKY("sky", "하늘 블루", 0xFF0EA5E9);

    companion object {
        fun fromId(id: String): HeroCapeColor = entries.find { it.id == id } ?: INDIGO
    }
}

data class MemoryCard(
    val id: Int,
    val pairId: Int,
    val label: String,
    val isQuestion: Boolean,
    val isFlipped: Boolean = false,
    val isMatched: Boolean = false
)

data class MemoryGameState(
    val cards: List<MemoryCard> = emptyList(),
    val flippedCardIds: List<Int> = emptyList(),
    val moves: Int = 0,
    val matchedPairs: Int = 0,
    val totalPairs: Int = 6,
    val isLocked: Boolean = false,
    val isCompleted: Boolean = false,
    val earnedGold: Int = 0,
    val earnedExp: Int = 0,
    val feedback: String = "수식 카드와 정답 카드를 짝지어 보세요!"
)

data class PlayerProgress(
    val selectedHero: HeroCharacter = HeroCharacter.CAT,
    val equippedHat: HeroHat = HeroHat.NONE,
    val ownedHatIds: Set<String> = setOf(HeroHat.NONE.id),
    val equippedCapeColor: HeroCapeColor = HeroCapeColor.INDIGO,
    val soundEnabled: Boolean = true,
    val selectedGrade: Int = 1,
    val level: Int = 1,
    val exp: Int = 0,
    val gold: Int = 0,
    val currentStage: Int = 1,
    val maxStageReached: Int = 1,
    val equippedWeaponId: String = "wood_sword",
    val ownedWeaponIds: Set<String> = setOf("wood_sword"),
    val defeatedMonsterCounts: Map<String, Int> = emptyMap(),
    val totalSolved: Int = 0,
    val totalCorrect: Int = 0,
    val bestCombo: Int = 0,
    val topicStats: Map<MathTopic, TopicStats> = emptyMap(),
    val dailySolvedDate: String = "",
    val dailySolvedCount: Int = 0,
    val dailyCompletedToday: Boolean = false,
    val dailyStreak: Int = 0,
    val dailyTimeLimitMinutes: Int = 30, // 0 = 무제한
    val todayPlaySeconds: Int = 0,
    val lastPlayDate: String = ""
) {
    val expToNextLevel: Int
        get() = level * 50

    val baseAttack: Int
        get() = 10 + (level - 1) * 3

    val equippedWeapon: Weapon
        get() = GameData.weapons.find { it.id == equippedWeaponId } ?: GameData.weapons.first()

    val totalAttack: Int
        get() = baseAttack + equippedWeapon.bonusAttack

    val overallAccuracyPercent: Int
        get() = if (totalSolved == 0) 0 else (totalCorrect * 100) / totalSolved

    val isTimeLimitReached: Boolean
        get() = dailyTimeLimitMinutes > 0 && todayPlaySeconds >= dailyTimeLimitMinutes * 60
}

enum class BattleResult {
    ONGOING,
    VICTORY,
    DEFEAT,
    DAILY_COMPLETED
}

data class BattleState(
    val mode: GameMode = GameMode.ADVENTURE,
    val stageNumber: Int = 1,
    val monster: MonsterTemplate = GameData.normalMonsters.first(),
    val monsterMaxHp: Int = 30,
    val monsterCurrentHp: Int = 30,
    val playerMaxHearts: Int = 3,
    val playerCurrentHearts: Int = 3,
    val combo: Int = 0,
    val currentProblem: MathProblem? = null,
    val showHint: Boolean = false,
    val lastFeedback: String = "",
    val lastDamageDealt: Int = 0,
    val isCriticalHit: Boolean = false,
    val isMonsterHitAnim: Boolean = false,
    val isPlayerHitAnim: Boolean = false,
    val battleResult: BattleResult = BattleResult.ONGOING,
    val earnedExp: Int = 0,
    val earnedGold: Int = 0,
    val leveledUp: Boolean = false,
    val dailyProgressCount: Int = 0,
    val dailyTargetCount: Int = 10
)
