package com.mathmonsterrpg.app.model

object GameData {
    val weapons: List<Weapon> = listOf(
        Weapon(
            id = "wood_sword",
            name = "나무 검",
            bonusAttack = 0,
            cost = 0,
            description = "모험을 시작하는 기본 검이에요.",
            iconEmoji = "🗡️"
        ),
        Weapon(
            id = "copper_dagger",
            name = "구리 단검",
            bonusAttack = 5,
            cost = 40,
            description = "가볍고 날렵하게 몬스터를 공격해요.",
            iconEmoji = "⚔️"
        ),
        Weapon(
            id = "iron_sword",
            name = "기사 철검",
            bonusAttack = 12,
            cost = 120,
            description = "튼튼한 철로 만든 용사의 검이에요.",
            iconEmoji = "🛡️"
        ),
        Weapon(
            id = "star_wand",
            name = "별빛 지팡이",
            bonusAttack = 22,
            cost = 250,
            description = "반짝이는 수학 마법을 쏘아요!",
            iconEmoji = "🪄"
        ),
        Weapon(
            id = "golden_axe",
            name = "황금 도끼",
            bonusAttack = 35,
            cost = 450,
            description = "강력한 일격으로 보스도 거뜬해요.",
            iconEmoji = "🪓"
        ),
        Weapon(
            id = "legend_math_blade",
            name = "전설의 수학검",
            bonusAttack = 55,
            cost = 800,
            description = "수학 마스터만 다룰 수 있는 전설의 검!",
            iconEmoji = "✨"
        )
    )

    val normalMonsters: List<MonsterTemplate> = listOf(
        MonsterTemplate(
            id = "slime",
            name = "초록 슬라임",
            type = MonsterType.SLIME,
            description = "말랑말랑하지만 덧셈을 좋아해요.",
            baseHp = 30,
            expReward = 15,
            goldReward = 10,
            primaryColorHex = 0xFF34D399,
            accentColorHex = 0xFF059669
        ),
        MonsterTemplate(
            id = "mushroom",
            name = "동글 버섯돌이",
            type = MonsterType.MUSHROOM,
            description = "숲속에서 깡총깡총 뛰어다녀요.",
            baseHp = 38,
            expReward = 20,
            goldReward = 14,
            primaryColorHex = 0xFFF87171,
            accentColorHex = 0xFFFEF3C7
        ),
        MonsterTemplate(
            id = "goblin",
            name = "장난꾸러기 고블린",
            type = MonsterType.GOBLIN,
            description = "숫자 퍼즐을 숨겨두는 장난꾸러기!",
            baseHp = 45,
            expReward = 24,
            goldReward = 18,
            primaryColorHex = 0xFF84CC16,
            accentColorHex = 0xFF4D7C0F
        ),
        MonsterTemplate(
            id = "bat",
            name = "보라 박쥐",
            type = MonsterType.BAT,
            description = "어두운 동굴에서 빠르게 날아다녀요.",
            baseHp = 52,
            expReward = 28,
            goldReward = 22,
            primaryColorHex = 0xFFA78BFA,
            accentColorHex = 0xFF6D28D9
        ),
        MonsterTemplate(
            id = "baby_dragon",
            name = "아기 드래곤",
            type = MonsterType.BABY_DRAGON,
            description = "작은 불꽃을 뿜는 귀여운 드래곤이에요.",
            baseHp = 65,
            expReward = 35,
            goldReward = 28,
            primaryColorHex = 0xFFFB923C,
            accentColorHex = 0xFFEA580C
        ),
        MonsterTemplate(
            id = "ice_golem",
            name = "얼음 골렘",
            type = MonsterType.ICE_GOLEM,
            description = "차가운 얼음 갑옷을 입고 있어요.",
            baseHp = 78,
            expReward = 42,
            goldReward = 34,
            primaryColorHex = 0xFF38BDF8,
            accentColorHex = 0xFF0284C7
        ),
        MonsterTemplate(
            id = "ghost_knight",
            name = "유령 기사",
            type = MonsterType.GHOST_KNIGHT,
            description = "투명한 갑옷으로 무장한 신비한 기사!",
            baseHp = 90,
            expReward = 50,
            goldReward = 40,
            primaryColorHex = 0xFF818CF8,
            accentColorHex = 0xFF4338CA
        ),
        MonsterTemplate(
            id = "star_owl",
            name = "별빛 부엉이",
            type = MonsterType.STAR_OWL,
            description = "밤하늘의 별 개수를 세는 똑똑한 부엉이.",
            baseHp = 105,
            expReward = 58,
            goldReward = 46,
            primaryColorHex = 0xFFFBBF24,
            accentColorHex = 0xFFD97706
        ),
        MonsterTemplate(
            id = "lava_turtle",
            name = "용암 거북",
            type = MonsterType.LAVA_TURTLE,
            description = "단단한 용암 등껍질을 가진 거북이에요.",
            baseHp = 120,
            expReward = 68,
            goldReward = 55,
            primaryColorHex = 0xFFEF4444,
            accentColorHex = 0xFF991B1B
        )
    )

    val bossMonsters: List<MonsterTemplate> = listOf(
        MonsterTemplate(
            id = "boss_king_slime",
            name = "킹 슬라임",
            type = MonsterType.BOSS_KING_SLIME,
            description = "황금 왕관을 쓴 거대 슬라임 보스!",
            baseHp = 90,
            expReward = 70,
            goldReward = 65,
            isBoss = true,
            primaryColorHex = 0xFF10B981,
            accentColorHex = 0xFFFACC15
        ),
        MonsterTemplate(
            id = "boss_math_lord",
            name = "암흑 수학마왕",
            type = MonsterType.BOSS_MATH_LORD,
            description = "어려운 수학 문제로 용사를 시험하는 마왕!",
            baseHp = 160,
            expReward = 120,
            goldReward = 110,
            isBoss = true,
            primaryColorHex = 0xFF7C3AED,
            accentColorHex = 0xFFF43F5E
        ),
        MonsterTemplate(
            id = "boss_cosmic_dragon",
            name = "우주 황금드래곤",
            type = MonsterType.BOSS_COSMIC_DRAGON,
            description = "은하수를 지키는 전설의 최종 보스!",
            baseHp = 240,
            expReward = 200,
            goldReward = 180,
            isBoss = true,
            primaryColorHex = 0xFFF59E0B,
            accentColorHex = 0xFF6366F1
        )
    )

    val allMonsters: List<MonsterTemplate> = normalMonsters + bossMonsters

    fun monsterForStage(stage: Int): MonsterTemplate {
        if (stage % 5 == 0) {
            val bossIndex = ((stage / 5) - 1) % bossMonsters.size
            return bossMonsters[bossIndex]
        }
        val normalIndex = (stage - 1) % normalMonsters.size
        return normalMonsters[normalIndex]
    }

    fun scaledHpForStage(monster: MonsterTemplate, stage: Int, playerLevel: Int): Int {
        val scale = 1.0 + (stage - 1) * 0.12 + (playerLevel - 1) * 0.08
        return (monster.baseHp * scale).toInt().coerceAtLeast(monster.baseHp)
    }

    val npcRankings: List<RankingEntry> = listOf(
        RankingEntry(
            name = "수학왕 아리",
            hero = HeroCharacter.CAT_RUSSIAN,
            hat = HeroHat.CROWN,
            faceAccessory = HeroFaceAccessory.ROUND_GLASSES,
            capeColor = HeroCapeColor.PURPLE,
            grade = 6,
            level = 9,
            score = 2650,
            accuracyPercent = 96,
            isNpc = true
        ),
        RankingEntry(
            name = "번개 시바 레오",
            hero = HeroCharacter.DOG_SHIBA,
            hat = HeroHat.BASEBALL_CAP,
            faceAccessory = HeroFaceAccessory.SUNGLASSES,
            capeColor = HeroCapeColor.RED,
            grade = 4,
            level = 7,
            score = 1850,
            accuracyPercent = 92,
            isNpc = true
        ),
        RankingEntry(
            name = "별빛 토끼 루나",
            hero = HeroCharacter.RABBIT_WHITE,
            hat = HeroHat.STAR_BAND,
            faceAccessory = HeroFaceAccessory.HEART_CHEEK,
            capeColor = HeroCapeColor.PINK,
            grade = 3,
            level = 5,
            score = 1220,
            accuracyPercent = 89,
            isNpc = true
        ),
        RankingEntry(
            name = "구구단 코기 보리",
            hero = HeroCharacter.DOG_CORGI,
            hat = HeroHat.EXPLORER_HELMET,
            faceAccessory = HeroFaceAccessory.STAR_STICKER,
            capeColor = HeroCapeColor.EMERALD,
            grade = 2,
            level = 3,
            score = 680,
            accuracyPercent = 85,
            isNpc = true
        ),
        RankingEntry(
            name = "새싹 치즈 몽이",
            hero = HeroCharacter.CAT_CHEESE,
            hat = HeroHat.FLOWER,
            faceAccessory = HeroFaceAccessory.NONE,
            capeColor = HeroCapeColor.AMBER,
            grade = 1,
            level = 2,
            score = 320,
            accuracyPercent = 82,
            isNpc = true
        )
    )
}
