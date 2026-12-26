package com.mathmonsterrpg.app.model

object GameData {
    val weapons: List<Weapon> = listOf(
        Weapon(
            id = "wood_sword",
            name = "나무 검",
            bonusAttack = 0,
            cost = 0,
            description = "모험을 시작하는 기본 검이에요.",
            iconEmoji = "🗡️",
            requiredLevel = 1,
            tierLabel = "입문",
            maxEnhanceLevel = 3,
            attackPerEnhance = 2,
            baseEnhanceCost = 20
        ),
        Weapon(
            id = "copper_dagger",
            name = "구리 단검",
            bonusAttack = 5,
            cost = 40,
            description = "가볍고 날렵하게 몬스터를 공격해요.",
            iconEmoji = "⚔️",
            requiredLevel = 1,
            tierLabel = "입문",
            maxEnhanceLevel = 3,
            attackPerEnhance = 2,
            baseEnhanceCost = 25
        ),
        Weapon(
            id = "iron_sword",
            name = "기사 철검",
            bonusAttack = 12,
            cost = 120,
            description = "튼튼한 철로 만든 용사의 검이에요.",
            iconEmoji = "🛡️",
            requiredLevel = 2,
            tierLabel = "초급",
            maxEnhanceLevel = 4,
            attackPerEnhance = 3,
            baseEnhanceCost = 40
        ),
        Weapon(
            id = "star_wand",
            name = "별빛 지팡이",
            bonusAttack = 22,
            cost = 250,
            description = "반짝이는 지혜 마법을 쏘아요!",
            iconEmoji = "🪄",
            requiredLevel = 3,
            tierLabel = "중급",
            maxEnhanceLevel = 5,
            attackPerEnhance = 4,
            baseEnhanceCost = 60
        ),
        Weapon(
            id = "golden_axe",
            name = "황금 도끼",
            bonusAttack = 35,
            cost = 450,
            description = "강력한 일격으로 보스도 거뜬해요.",
            iconEmoji = "🪓",
            requiredLevel = 5,
            tierLabel = "고급",
            maxEnhanceLevel = 6,
            attackPerEnhance = 6,
            baseEnhanceCost = 90
        ),
        Weapon(
            id = "legend_math_blade",
            name = "전설의 지혜검",
            bonusAttack = 55,
            cost = 800,
            description = "높은 레벨 용사만 다룰 수 있는 전설의 검!",
            iconEmoji = "✨",
            requiredLevel = 7,
            tierLabel = "전설",
            maxEnhanceLevel = 7,
            attackPerEnhance = 8,
            baseEnhanceCost = 130
        ),
        Weapon(
            id = "mythic_galaxy_sword",
            name = "신화의 우주검",
            bonusAttack = 80,
            cost = 1300,
            description = "Lv.10 마스터 용사를 위한 궁극의 신화 무기!",
            iconEmoji = "🌌",
            requiredLevel = 10,
            tierLabel = "신화",
            maxEnhanceLevel = 10,
            attackPerEnhance = 12,
            baseEnhanceCost = 180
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

    val scienceNormalMonsters: List<MonsterTemplate> = listOf(
        MonsterTemplate(
            id = "sci_atom_spark",
            name = "전기 아톰",
            type = MonsterType.SCI_ATOM_SPARK,
            description = "찌릿찌릿 원자 궤도를 돌며 과학 문제를 내요!",
            baseHp = 34,
            expReward = 18,
            goldReward = 14,
            primaryColorHex = 0xFF06B6D4,
            accentColorHex = 0xFFFACC15
        ),
        MonsterTemplate(
            id = "sci_flask_slime",
            name = "실험실 플라스크",
            type = MonsterType.SCI_FLASK_SLIME,
            description = "보글보글 초록 용액이 끓어오르는 화학 몬스터!",
            baseHp = 44,
            expReward = 24,
            goldReward = 18,
            primaryColorHex = 0xFF22C55E,
            accentColorHex = 0xFFBAE6FD
        ),
        MonsterTemplate(
            id = "sci_leaf_spirit",
            name = "씨앗 정령",
            type = MonsterType.SCI_LEAF_SPIRIT,
            description = "햇빛과 물을 좋아하는 귀여운 자연 정령이에요.",
            baseHp = 52,
            expReward = 28,
            goldReward = 22,
            primaryColorHex = 0xFF84CC16,
            accentColorHex = 0xFF15803D
        ),
        MonsterTemplate(
            id = "sci_planet_golem",
            name = "행성 골렘",
            type = MonsterType.SCI_PLANET_GOLEM,
            description = "고리를 두르고 우주를 떠다니는 행성 몬스터!",
            baseHp = 68,
            expReward = 38,
            goldReward = 30,
            primaryColorHex = 0xFF8B5CF6,
            accentColorHex = 0xFFFDE047
        ),
        MonsterTemplate(
            id = "sci_magnet_crab",
            name = "자석 집게게",
            type = MonsterType.SCI_MAGNET_CRAB,
            description = "빨간 N극과 파란 S극 집게를 딱딱 부딪쳐요!",
            baseHp = 60,
            expReward = 34,
            goldReward = 26,
            primaryColorHex = 0xFFEF4444,
            accentColorHex = 0xFF3B82F6
        ),
        MonsterTemplate(
            id = "sci_cloud_puff",
            name = "구름 뭉게",
            type = MonsterType.SCI_CLOUD_PUFF,
            description = "하늘에 둥실 떠서 번개 과학 퀴즈를 내요!",
            baseHp = 74,
            expReward = 42,
            goldReward = 32,
            primaryColorHex = 0xFFE2E8F0,
            accentColorHex = 0xFFFACC15
        )
    )

    val scienceBossMonsters: List<MonsterTemplate> = listOf(
        MonsterTemplate(
            id = "boss_cyber_bot",
            name = "박사 로봇 X",
            type = MonsterType.BOSS_CYBER_BOT,
            description = "최첨단 실험실을 지키는 과학 로봇 보스!",
            baseHp = 110,
            expReward = 85,
            goldReward = 75,
            isBoss = true,
            primaryColorHex = 0xFF0EA5E9,
            accentColorHex = 0xFFF97316
        ),
        MonsterTemplate(
            id = "boss_galaxy_nova",
            name = "은하수 노바",
            type = MonsterType.BOSS_GALAXY_NOVA,
            description = "별과 행성을 다스리는 우주 과학 최종 보스!",
            baseHp = 190,
            expReward = 150,
            goldReward = 140,
            isBoss = true,
            primaryColorHex = 0xFF4F46E5,
            accentColorHex = 0xFFFACC15
        )
    )

    val englishNormalMonsters: List<MonsterTemplate> = listOf(
        MonsterTemplate(
            id = "eng_abc_cube",
            name = "알파벳 큐브",
            type = MonsterType.ENG_ABC_CUBE,
            description = "A, B, C 블록이 살아 움직이는 영어 몬스터!",
            baseHp = 34,
            expReward = 18,
            goldReward = 14,
            primaryColorHex = 0xFF3B82F6,
            accentColorHex = 0xFFFDE047
        ),
        MonsterTemplate(
            id = "eng_word_owl",
            name = "영어 부엉이",
            type = MonsterType.ENG_WORD_OWL,
            description = "학사모를 쓰고 영어 단어를 알려주는 부엉이!",
            baseHp = 46,
            expReward = 26,
            goldReward = 20,
            primaryColorHex = 0xFF6366F1,
            accentColorHex = 0xFFFBBF24
        ),
        MonsterTemplate(
            id = "eng_spelling_bee",
            name = "스펠링 꿀벌",
            type = MonsterType.ENG_SPELLING_BEE,
            description = "윙윙 날아다니며 영어 스펠링을 퀴즈로 내요!",
            baseHp = 56,
            expReward = 32,
            goldReward = 25,
            primaryColorHex = 0xFFFACC15,
            accentColorHex = 0xFF1E293B
        ),
        MonsterTemplate(
            id = "eng_book_worm",
            name = "책벌레 딕션",
            type = MonsterType.ENG_BOOK_WORM,
            description = "두꺼운 영어 사전을 통째로 외우는 꼬마 벌레!",
            baseHp = 64,
            expReward = 36,
            goldReward = 28,
            primaryColorHex = 0xFF10B981,
            accentColorHex = 0xFFFEF08A
        ),
        MonsterTemplate(
            id = "eng_pencil_knight",
            name = "연필 기사",
            type = MonsterType.ENG_PENCIL_KNIGHT,
            description = "뾰족한 노란 연필 투구를 쓴 씩씩한 영어 기사!",
            baseHp = 72,
            expReward = 40,
            goldReward = 32,
            primaryColorHex = 0xFFF59E0B,
            accentColorHex = 0xFFF472B6
        ),
        MonsterTemplate(
            id = "eng_star_parrot",
            name = "앵무새 토커",
            type = MonsterType.ENG_STAR_PARROT,
            description = "알록달록 깃털로 영어 문장을 따라 말해요!",
            baseHp = 82,
            expReward = 46,
            goldReward = 36,
            primaryColorHex = 0xFFEF4444,
            accentColorHex = 0xFF38BDF8
        )
    )

    val englishBossMonsters: List<MonsterTemplate> = listOf(
        MonsterTemplate(
            id = "boss_grammar_king",
            name = "알파벳 대왕",
            type = MonsterType.BOSS_GRAMMAR_KING,
            description = "영어 왕국을 다스리는 황금 왕관의 대왕 보스!",
            baseHp = 130,
            expReward = 100,
            goldReward = 90,
            isBoss = true,
            primaryColorHex = 0xFFEC4899,
            accentColorHex = 0xFFFACC15
        ),
        MonsterTemplate(
            id = "boss_shakespeare_cat",
            name = "영문학 마법사",
            type = MonsterType.BOSS_SHAKESPEARE_CAT,
            description = "마법 깃펜으로 영어 주문을 외우는 전설 보스!",
            baseHp = 185,
            expReward = 145,
            goldReward = 135,
            isBoss = true,
            primaryColorHex = 0xFF7C3AED,
            accentColorHex = 0xFFFDE047
        )
    )

    val hanjaNormalMonsters: List<MonsterTemplate> = listOf(
        MonsterTemplate(
            id = "hanja_brush_ghost",
            name = "먹물 붓도깨비",
            type = MonsterType.HANJA_BRUSH_GHOST,
            description = "커다란 붓으로 한자를 쓰는 장난꾸러기 도깨비!",
            baseHp = 36,
            expReward = 20,
            goldReward = 15,
            primaryColorHex = 0xFF334155,
            accentColorHex = 0xFFEF4444
        ),
        MonsterTemplate(
            id = "hanja_scroll_fox",
            name = "두루마리 여우",
            type = MonsterType.HANJA_SCROLL_FOX,
            description = "옛날 한자 두루마리를 지키는 영리한 여우!",
            baseHp = 48,
            expReward = 28,
            goldReward = 22,
            primaryColorHex = 0xFFF97316,
            accentColorHex = 0xFFFEF3C7
        ),
        MonsterTemplate(
            id = "hanja_lantern",
            name = "홍등 정령",
            type = MonsterType.HANJA_LANTERN,
            description = "따뜻한 붉은 빛으로 한자를 비추는 초롱 정령!",
            baseHp = 58,
            expReward = 34,
            goldReward = 26,
            primaryColorHex = 0xFFDC2626,
            accentColorHex = 0xFFFACC15
        ),
        MonsterTemplate(
            id = "hanja_ink_slime",
            name = "먹물 방울이",
            type = MonsterType.HANJA_INK_SLIME,
            description = "벼루에서 통통 튀어나온 까만 먹물 슬라임!",
            baseHp = 66,
            expReward = 38,
            goldReward = 30,
            primaryColorHex = 0xFF1E293B,
            accentColorHex = 0xFF94A3B8
        ),
        MonsterTemplate(
            id = "hanja_bamboo_turtle",
            name = "죽간 거북",
            type = MonsterType.HANJA_BAMBOO_TURTLE,
            description = "대나무 책 등껍질을 메고 다니는 지혜 거북!",
            baseHp = 76,
            expReward = 44,
            goldReward = 34,
            primaryColorHex = 0xFF15803D,
            accentColorHex = 0xFFD9F99D
        ),
        MonsterTemplate(
            id = "hanja_cloud_crane",
            name = "구름 학선인",
            type = MonsterType.HANJA_CLOUD_CRANE,
            description = "하얀 날개로 사자성어를 전하는 우아한 학!",
            baseHp = 86,
            expReward = 50,
            goldReward = 40,
            primaryColorHex = 0xFFF8FAFC,
            accentColorHex = 0xFFEF4444
        )
    )

    val hanjaBossMonsters: List<MonsterTemplate> = listOf(
        MonsterTemplate(
            id = "boss_hanja_dragon",
            name = "천자문 청룡",
            type = MonsterType.BOSS_HANJA_DRAGON,
            description = "천자문의 지혜를 품고 구름을 가르는 전설의 청룡!",
            baseHp = 145,
            expReward = 115,
            goldReward = 105,
            isBoss = true,
            primaryColorHex = 0xFF0D9488,
            accentColorHex = 0xFFFACC15
        ),
        MonsterTemplate(
            id = "boss_phoenix_sage",
            name = "주작 대선사",
            type = MonsterType.BOSS_PHOENIX_SAGE,
            description = "황금 불꽃 날개를 펼치는 전설의 한자 주작 보스!",
            baseHp = 200,
            expReward = 160,
            goldReward = 150,
            isBoss = true,
            primaryColorHex = 0xFFEA580C,
            accentColorHex = 0xFFFACC15
        )
    )

    val animalNormalMonsters: List<MonsterTemplate> = listOf(
        MonsterTemplate(
            id = "ani_panda_cub",
            name = "대나무 판다",
            type = MonsterType.ANI_PANDA_CUB,
            description = "대나무를 아삭아삭 먹으며 동물 퀴즈를 내요!",
            baseHp = 35,
            expReward = 19,
            goldReward = 15,
            primaryColorHex = 0xFFFFFFFF,
            accentColorHex = 0xFF1E293B
        ),
        MonsterTemplate(
            id = "ani_tiger_roar",
            name = "어흥 아기호랑이",
            type = MonsterType.ANI_TIGER_ROAR,
            description = "멋진 줄무늬를 뽐내는 씩씩한 아기 호랑이!",
            baseHp = 48,
            expReward = 26,
            goldReward = 21,
            primaryColorHex = 0xFFFB923C,
            accentColorHex = 0xFF1E293B
        ),
        MonsterTemplate(
            id = "ani_penguin_ice",
            name = "뒤뚱 펭귄",
            type = MonsterType.ANI_PENGUIN_ICE,
            description = "남극 얼음 위에서 미끄럼 타는 귀여운 펭귄!",
            baseHp = 58,
            expReward = 32,
            goldReward = 26,
            primaryColorHex = 0xFF1E293B,
            accentColorHex = 0xFFF97316
        ),
        MonsterTemplate(
            id = "ani_koala_nap",
            name = "졸린 코알라",
            type = MonsterType.ANI_KOALA_NAP,
            description = "유칼립투스 나무를 꼭 안고 있는 귀여운 코알라!",
            baseHp = 68,
            expReward = 38,
            goldReward = 30,
            primaryColorHex = 0xFF94A3B8,
            accentColorHex = 0xFFE2E8F0
        ),
        MonsterTemplate(
            id = "ani_dolphin_splash",
            name = "파도 돌고래",
            type = MonsterType.ANI_DOLPHIN_SPLASH,
            description = "시원한 바다를 점프하는 똑똑한 돌고래 친구!",
            baseHp = 78,
            expReward = 44,
            goldReward = 35,
            primaryColorHex = 0xFF38BDF8,
            accentColorHex = 0xFFE0F2FE
        )
    )

    val animalBossMonsters: List<MonsterTemplate> = listOf(
        MonsterTemplate(
            id = "boss_lion_king",
            name = "백수의 왕 사자",
            type = MonsterType.BOSS_LION_KING,
            description = "황금빛 갈기를 휘날리는 초원의 사자 보스!",
            baseHp = 140,
            expReward = 110,
            goldReward = 100,
            isBoss = true,
            primaryColorHex = 0xFFFBBF24,
            accentColorHex = 0xFFB45309
        ),
        MonsterTemplate(
            id = "boss_whale_titan",
            name = "대왕고래 제왕",
            type = MonsterType.BOSS_WHALE_TITAN,
            description = "거대한 물기둥을 뿜는 바다 최강의 동물 보스!",
            baseHp = 195,
            expReward = 155,
            goldReward = 145,
            isBoss = true,
            primaryColorHex = 0xFF1D4ED8,
            accentColorHex = 0xFF38BDF8
        )
    )

    val capitalNormalMonsters: List<MonsterTemplate> = listOf(
        MonsterTemplate(
            id = "cap_globe_bot",
            name = "지구본 뭉치",
            type = MonsterType.CAP_GLOBE_BOT,
            description = "빙글빙글 돌며 세계 여러 나라 수도를 물어봐요!",
            baseHp = 36,
            expReward = 20,
            goldReward = 15,
            primaryColorHex = 0xFF38BDF8,
            accentColorHex = 0xFF22C55E
        ),
        MonsterTemplate(
            id = "cap_compass_fox",
            name = "나침반 요정",
            type = MonsterType.CAP_COMPASS_FOX,
            description = "동서남북 세계 여행을 안내하는 똑똑한 나침반!",
            baseHp = 48,
            expReward = 28,
            goldReward = 22,
            primaryColorHex = 0xFFF59E0B,
            accentColorHex = 0xFFEF4444
        ),
        MonsterTemplate(
            id = "cap_passport_owl",
            name = "여행 여권봇",
            type = MonsterType.CAP_PASSPORT_OWL,
            description = "세계 각국 도장을 꾹꾹 모으는 여행 몬스터!",
            baseHp = 60,
            expReward = 35,
            goldReward = 28,
            primaryColorHex = 0xFF6366F1,
            accentColorHex = 0xFFFDE047
        ),
        MonsterTemplate(
            id = "cap_airplane_jet",
            name = "세계 비행기",
            type = MonsterType.CAP_AIRPLANE_JET,
            description = "구름을 뚫고 전 세계 수도로 날아가는 제트기!",
            baseHp = 70,
            expReward = 40,
            goldReward = 32,
            primaryColorHex = 0xFF0EA5E9,
            accentColorHex = 0xFFFFFFFF
        ),
        MonsterTemplate(
            id = "cap_pyramid_sphinx",
            name = "피라미드 스핑크스",
            type = MonsterType.CAP_PYRAMID_SPHINX,
            description = "황금 피라미드 수수께끼를 내는 고대 수호자!",
            baseHp = 82,
            expReward = 48,
            goldReward = 38,
            primaryColorHex = 0xFFEAB308,
            accentColorHex = 0xFF92400E
        )
    )

    val capitalBossMonsters: List<MonsterTemplate> = listOf(
        MonsterTemplate(
            id = "boss_atlas_titan",
            name = "세계지도 대왕",
            type = MonsterType.BOSS_ATLAS_TITAN,
            description = "전 세계 수도를 모두 알고 있는 지도 대왕 보스!",
            baseHp = 150,
            expReward = 120,
            goldReward = 110,
            isBoss = true,
            primaryColorHex = 0xFF2563EB,
            accentColorHex = 0xFFFACC15
        ),
        MonsterTemplate(
            id = "boss_eiffel_knight",
            name = "세계 유산 수호자",
            type = MonsterType.BOSS_EIFFEL_KNIGHT,
            description = "전 세계 명소와 수도를 지키는 황금 탑 보스!",
            baseHp = 210,
            expReward = 170,
            goldReward = 160,
            isBoss = true,
            primaryColorHex = 0xFFD97706,
            accentColorHex = 0xFFFDE047
        )
    )

    val historyNormalMonsters: List<MonsterTemplate> = listOf(
        MonsterTemplate(
            id = "hist_turtle_ship",
            name = "거북선 꼬마",
            type = MonsterType.HIST_TURTLE_SHIP,
            description = "이순신 장군의 거북선을 닮은 용감한 역사 몬스터!",
            baseHp = 36,
            expReward = 20,
            goldReward = 15,
            primaryColorHex = 0xFF92400E,
            accentColorHex = 0xFF10B981
        ),
        MonsterTemplate(
            id = "hist_crown_spirit",
            name = "신라 금관 요정",
            type = MonsterType.HIST_CROWN_SPIRIT,
            description = "찬란한 황금빛 신라 금관을 쓴 천년 수호 요정!",
            baseHp = 48,
            expReward = 28,
            goldReward = 22,
            primaryColorHex = 0xFFF59E0B,
            accentColorHex = 0xFF34D399
        ),
        MonsterTemplate(
            id = "hist_bell_golem",
            name = "에밀레 종 골렘",
            type = MonsterType.HIST_BELL_GOLEM,
            description = "깊고 웅장한 종소리로 옛 역사를 들려주는 청동 골렘!",
            baseHp = 60,
            expReward = 35,
            goldReward = 28,
            primaryColorHex = 0xFF64748B,
            accentColorHex = 0xFFFBBF24
        ),
        MonsterTemplate(
            id = "hist_celadon_cat",
            name = "고려청자 냥이",
            type = MonsterType.HIST_CELADON_CAT,
            description = "비취색 상감 청자 속에서 깨어난 우아한 도자기 냥이!",
            baseHp = 70,
            expReward = 40,
            goldReward = 32,
            primaryColorHex = 0xFF14B8A6,
            accentColorHex = 0xFFCCFBF1
        ),
        MonsterTemplate(
            id = "hist_sundial_bot",
            name = "앙부일구 봇",
            type = MonsterType.HIST_SUNDIAL_BOT,
            description = "장영실의 해시계처럼 해와 그림자로 시간을 읽는 로봇!",
            baseHp = 82,
            expReward = 48,
            goldReward = 38,
            primaryColorHex = 0xFF78350F,
            accentColorHex = 0xFFFDE047
        )
    )

    val historyBossMonsters: List<MonsterTemplate> = listOf(
        MonsterTemplate(
            id = "boss_king_sejong_guard",
            name = "훈민정음 수호룡",
            type = MonsterType.BOSS_KING_SEJONG_GUARD,
            description = "한글과 우리 역사의 지혜를 지키는 전설의 수호룡 보스!",
            baseHp = 155,
            expReward = 125,
            goldReward = 115,
            isBoss = true,
            primaryColorHex = 0xFFDC2626,
            accentColorHex = 0xFFFACC15
        ),
        MonsterTemplate(
            id = "boss_time_chronicle",
            name = "역사 연대기 대왕",
            type = MonsterType.BOSS_TIME_CHRONICLE,
            description = "한국사와 세계사의 위대한 인물들을 시험하는 시간 대왕 보스!",
            baseHp = 215,
            expReward = 175,
            goldReward = 165,
            isBoss = true,
            primaryColorHex = 0xFF4F46E5,
            accentColorHex = 0xFFFDE047
        )
    )

    val allMonsters: List<MonsterTemplate> =
        normalMonsters + bossMonsters +
            scienceNormalMonsters + scienceBossMonsters +
            englishNormalMonsters + englishBossMonsters +
            hanjaNormalMonsters + hanjaBossMonsters +
            animalNormalMonsters + animalBossMonsters +
            capitalNormalMonsters + capitalBossMonsters +
            historyNormalMonsters + historyBossMonsters

    fun normalMonstersFor(subject: LearningSubject): List<MonsterTemplate> = when (subject) {
        LearningSubject.MATH -> normalMonsters
        LearningSubject.SCIENCE -> scienceNormalMonsters
        LearningSubject.ENGLISH -> englishNormalMonsters
        LearningSubject.HANJA -> hanjaNormalMonsters
        LearningSubject.ANIMAL -> animalNormalMonsters
        LearningSubject.CAPITAL -> capitalNormalMonsters
        LearningSubject.HISTORY -> historyNormalMonsters
    }

    fun bossMonstersFor(subject: LearningSubject): List<MonsterTemplate> = when (subject) {
        LearningSubject.MATH -> bossMonsters
        LearningSubject.SCIENCE -> scienceBossMonsters
        LearningSubject.ENGLISH -> englishBossMonsters
        LearningSubject.HANJA -> hanjaBossMonsters
        LearningSubject.ANIMAL -> animalBossMonsters
        LearningSubject.CAPITAL -> capitalBossMonsters
        LearningSubject.HISTORY -> historyBossMonsters
    }

    fun monsterForStage(stage: Int, subject: LearningSubject = LearningSubject.MATH): MonsterTemplate {
        val normals = normalMonstersFor(subject)
        val bosses = bossMonstersFor(subject)
        if (stage % 5 == 0) {
            val bossIndex = ((stage / 5) - 1) % bosses.size
            return bosses[bossIndex]
        }
        val normalIndex = (stage - 1) % normals.size
        return normals[normalIndex]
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
