package com.mathmonsterrpg.app.model

enum class HeroSpecies(val displayName: String, val emoji: String) {
    CAT("고양이", "🐱"),
    DOG("강아지", "🐶"),
    RABBIT("토끼", "🐰"),
    SPECIAL("동물 친구", "🐼"),
    FOOD_MIX("음식 믹스", "🍔"),
    MYTHICAL("상상속 동물", "🦄")
}

enum class HeroCharacter(
    val id: String,
    val species: HeroSpecies,
    val displayName: String,
    val subtitle: String,
    val primaryColorHex: Long,
    val accentColorHex: Long,
    val secondaryColorHex: Long = 0xFFFFFFFF,
    val isMythical: Boolean = false,
    val mythicalBonusAttack: Int = 0
) {
    // 고양이 6종
    CAT_CHEESE(
        id = "cat",
        species = HeroSpecies.CAT,
        displayName = "치즈 고양이",
        subtitle = "줄무늬가 귀여운 치즈 태비",
        primaryColorHex = 0xFFFFB74D,
        accentColorHex = 0xFFF48FB1,
        secondaryColorHex = 0xFFE65100
    ),
    CAT_CALICO(
        id = "cat_calico",
        species = HeroSpecies.CAT,
        displayName = "삼색 고양이",
        subtitle = "하양·주황·검정 알록달록 삼색이",
        primaryColorHex = 0xFFFFFBF5,
        accentColorHex = 0xFFF48FB1,
        secondaryColorHex = 0xFFFB923C
    ),
    CAT_RUSSIAN(
        id = "cat_russian",
        species = HeroSpecies.CAT,
        displayName = "러시안 블루",
        subtitle = "은빛 털이 멋진 똑똑한 고양이",
        primaryColorHex = 0xFF94A3B8,
        accentColorHex = 0xFFCBD5E1,
        secondaryColorHex = 0xFF475569
    ),
    CAT_TUXEDO(
        id = "cat_tuxedo",
        species = HeroSpecies.CAT,
        displayName = "턱시도 고양이",
        subtitle = "멋진 까만 정장을 입은 고양이",
        primaryColorHex = 0xFF334155,
        accentColorHex = 0xFFF48FB1,
        secondaryColorHex = 0xFFFFFFFF
    ),
    CAT_SIAMESE(
        id = "cat_siamese",
        species = HeroSpecies.CAT,
        displayName = "샴 고양이",
        subtitle = "푸른 눈과 초코 귀가 멋진 우아한 샴",
        primaryColorHex = 0xFFF5EFE6,
        accentColorHex = 0xFF38BDF8,
        secondaryColorHex = 0xFF5D4037
    ),
    CAT_WHITE(
        id = "cat_white",
        species = HeroSpecies.CAT,
        displayName = "하얀 페르시안",
        subtitle = "눈송이처럼 복슬복슬한 하얀 고양이",
        primaryColorHex = 0xFFFFFFFF,
        accentColorHex = 0xFFF8BBD0,
        secondaryColorHex = 0xFFE2E8F0
    ),

    // 강아지 12종
    DOG_SHIBA(
        id = "dog_shiba",
        species = HeroSpecies.DOG,
        displayName = "시바견",
        subtitle = "통통한 볼이 매력적인 용감한 시바",
        primaryColorHex = 0xFFE69F52,
        accentColorHex = 0xFFFFF3E0,
        secondaryColorHex = 0xFF8D5524
    ),
    DOG_POODLE(
        id = "dog_poodle",
        species = HeroSpecies.DOG,
        displayName = "갈색 푸들",
        subtitle = "복슬복슬 곱슬 귀가 귀여운 푸들",
        primaryColorHex = 0xFFC68642,
        accentColorHex = 0xFF8D5524,
        secondaryColorHex = 0xFFFDE68A
    ),
    DOG_CORGI(
        id = "dog_corgi",
        species = HeroSpecies.DOG,
        displayName = "웰시코기",
        subtitle = "커다란 귀로 쫑긋! 활발한 코기",
        primaryColorHex = 0xFFF59E0B,
        accentColorHex = 0xFFFFFBEB,
        secondaryColorHex = 0xFFD97706
    ),
    DOG_MALTESE(
        id = "dog_maltese",
        species = HeroSpecies.DOG,
        displayName = "말티즈",
        subtitle = "하얗고 뽀송뽀송한 천사 강아지",
        primaryColorHex = 0xFFFFFFFF,
        accentColorHex = 0xFFF8BBD0,
        secondaryColorHex = 0xFFE2E8F0
    ),
    DOG_BICHON(
        id = "dog_bichon",
        species = HeroSpecies.DOG,
        displayName = "비숑 프리제",
        subtitle = "구름처럼 동글동글 솜사탕 강아지",
        primaryColorHex = 0xFFFFFFFF,
        accentColorHex = 0xFFF1F5F9,
        secondaryColorHex = 0xFFCBD5E1
    ),
    DOG_POMERANIAN(
        id = "dog_pomeranian",
        species = HeroSpecies.DOG,
        displayName = "포메라니안",
        subtitle = "폭신폭신 털 갈기가 멋진 포메",
        primaryColorHex = 0xFFFFB74D,
        accentColorHex = 0xFFFFF3E0,
        secondaryColorHex = 0xFFF57C00
    ),
    DOG_GOLDEN(
        id = "dog_golden",
        species = HeroSpecies.DOG,
        displayName = "골든 리트리버",
        subtitle = "다정하고 든든한 황금빛 친구",
        primaryColorHex = 0xFFF4C46A,
        accentColorHex = 0xFFD99B38,
        secondaryColorHex = 0xFFFFF8E1
    ),
    DOG_HUSKY(
        id = "dog_husky",
        species = HeroSpecies.DOG,
        displayName = "허스키",
        subtitle = "멋진 회색 무늬와 푸른 눈의 허스키",
        primaryColorHex = 0xFF64748B,
        accentColorHex = 0xFFFFFFFF,
        secondaryColorHex = 0xFF38BDF8
    ),
    DOG_BEAGLE(
        id = "dog_beagle",
        species = HeroSpecies.DOG,
        displayName = "비글",
        subtitle = "긴 귀를 팔랑이며 뛰는 장난꾸러기",
        primaryColorHex = 0xFFFFFBF5,
        accentColorHex = 0xFF8D5524,
        secondaryColorHex = 0xFF334155
    ),
    DOG_DALMATIAN(
        id = "dog_dalmatian",
        species = HeroSpecies.DOG,
        displayName = "달마시안",
        subtitle = "까만 점박이 무늬가 멋진 달마시안",
        primaryColorHex = 0xFFFFFFFF,
        accentColorHex = 0xFF1E293B,
        secondaryColorHex = 0xFFCBD5E1
    ),
    DOG_DACHSHUND(
        id = "dog_dachshund",
        species = HeroSpecies.DOG,
        displayName = "닥스훈트",
        subtitle = "초코색 털에 긴 귀가 매력적인 친구",
        primaryColorHex = 0xFF6D4C41,
        accentColorHex = 0xFF4E342E,
        secondaryColorHex = 0xFFE69F52
    ),
    DOG_SAMOYED(
        id = "dog_samoyed",
        species = HeroSpecies.DOG,
        displayName = "사모예드",
        subtitle = "눈처럼 하얗고 환하게 웃는 미소 천사",
        primaryColorHex = 0xFFFFFFFF,
        accentColorHex = 0xFFE2E8F0,
        secondaryColorHex = 0xFFF8BBD0
    ),

    // 토끼 4종
    RABBIT_WHITE(
        id = "rabbit",
        species = HeroSpecies.RABBIT,
        displayName = "하얀 토끼",
        subtitle = "깡총깡총 용감한 하얀 토끼",
        primaryColorHex = 0xFFFFFFFF,
        accentColorHex = 0xFFF8BBD0,
        secondaryColorHex = 0xFFCBD5E1
    ),
    RABBIT_BROWN(
        id = "rabbit_brown",
        species = HeroSpecies.RABBIT,
        displayName = "초코 토끼",
        subtitle = "달콤한 코코아 색 귀여운 토끼",
        primaryColorHex = 0xFFD7A882,
        accentColorHex = 0xFFFDE8D7,
        secondaryColorHex = 0xFF8D6E63
    ),
    RABBIT_LOP(
        id = "rabbit_lop",
        species = HeroSpecies.RABBIT,
        displayName = "롭이어 토끼",
        subtitle = "말랑말랑 귀가 축 처진 사랑둥이",
        primaryColorHex = 0xFFFDE68A,
        accentColorHex = 0xFFFCA5A5,
        secondaryColorHex = 0xFFD97706
    ),
    RABBIT_GRAY(
        id = "rabbit_gray",
        species = HeroSpecies.RABBIT,
        displayName = "은빛 토끼",
        subtitle = "달빛처럼 반짝이는 똑똑한 회색 토끼",
        primaryColorHex = 0xFFCBD5E1,
        accentColorHex = 0xFFF8BBD0,
        secondaryColorHex = 0xFF64748B
    ),

    // 동물 친구 14종 (기존 4종 + 10종 대폭 확장!)
    SPEC_PANDA(
        id = "spec_panda",
        species = HeroSpecies.SPECIAL,
        displayName = "아기 판다",
        subtitle = "대나무를 좋아하는 동글동글 흑백 판다",
        primaryColorHex = 0xFFFFFFFF,
        accentColorHex = 0xFF1E293B,
        secondaryColorHex = 0xFF22C55E
    ),
    SPEC_FOX(
        id = "spec_fox",
        species = HeroSpecies.SPECIAL,
        displayName = "사막 여우",
        subtitle = "커다란 귀로 지혜를 듣는 영리한 사막여우",
        primaryColorHex = 0xFFFDBA74,
        accentColorHex = 0xFFFFF7ED,
        secondaryColorHex = 0xFFEA580C
    ),
    SPEC_HAMSTER(
        id = "spec_hamster",
        species = HeroSpecies.SPECIAL,
        displayName = "골든 햄스터",
        subtitle = "볼주머니가 빵빵한 귀염둥이 햄찌",
        primaryColorHex = 0xFFFDE047,
        accentColorHex = 0xFFFFFBEB,
        secondaryColorHex = 0xFFF472B6
    ),
    SPEC_BEAR(
        id = "spec_bear",
        species = HeroSpecies.SPECIAL,
        displayName = "꿀단지 아기곰",
        subtitle = "든든하고 포근한 숲속의 아기곰",
        primaryColorHex = 0xFFA16207,
        accentColorHex = 0xFFFEF3C7,
        secondaryColorHex = 0xFF713F12
    ),
    SPEC_PENGUIN(
        id = "spec_penguin",
        species = HeroSpecies.SPECIAL,
        displayName = "아기 펭귄",
        subtitle = "남극 얼음 위를 뒤뚱뒤뚱 씩씩한 펭귄",
        primaryColorHex = 0xFF1E293B,
        accentColorHex = 0xFFFFFFFF,
        secondaryColorHex = 0xFFF59E0B
    ),
    SPEC_KOALA(
        id = "spec_koala",
        species = HeroSpecies.SPECIAL,
        displayName = "잠꾸러기 코알라",
        subtitle = "유칼립투스 잎을 꼭 안은 포근한 코알라",
        primaryColorHex = 0xFF94A3B8,
        accentColorHex = 0xFFF1F5F9,
        secondaryColorHex = 0xFF334155
    ),
    SPEC_OTTER(
        id = "spec_otter",
        species = HeroSpecies.SPECIAL,
        displayName = "장난꾸러기 수달",
        subtitle = "조개를 꼭 쥐고 헤엄치는 귀여운 수달",
        primaryColorHex = 0xFF8D6E63,
        accentColorHex = 0xFFFFF3E0,
        secondaryColorHex = 0xFF4E342E
    ),
    SPEC_LION(
        id = "spec_lion",
        species = HeroSpecies.SPECIAL,
        displayName = "아기 사자",
        subtitle = "복슬복슬 갈기가 멋진 용감한 꼬마 사자",
        primaryColorHex = 0xFFFBBF24,
        accentColorHex = 0xFFB45309,
        secondaryColorHex = 0xFFFEF3C7
    ),
    SPEC_TIGER(
        id = "spec_tiger",
        species = HeroSpecies.SPECIAL,
        displayName = "아기 호랑이",
        subtitle = "주황 줄무늬가 씩씩한 숲속 꼬마 호랑이",
        primaryColorHex = 0xFFFB923C,
        accentColorHex = 0xFF1E293B,
        secondaryColorHex = 0xFFFFF7ED
    ),
    SPEC_RED_PANDA(
        id = "spec_red_panda",
        species = HeroSpecies.SPECIAL,
        displayName = "레서판다",
        subtitle = "두 팔을 번쩍 들어 깜짝 놀래키는 레서판다",
        primaryColorHex = 0xFFDC2626,
        accentColorHex = 0xFFFFFBEB,
        secondaryColorHex = 0xFF451A03
    ),
    SPEC_SQUIRREL(
        id = "spec_squirrel",
        species = HeroSpecies.SPECIAL,
        displayName = "도토리 다람쥐",
        subtitle = "볼주머니에 도토리를 가득 모은 날쌘 다람쥐",
        primaryColorHex = 0xFFC2410C,
        accentColorHex = 0xFFFFEDD5,
        secondaryColorHex = 0xFF7C2D12
    ),
    SPEC_HEDGEHOG(
        id = "spec_hedgehog",
        species = HeroSpecies.SPECIAL,
        displayName = "별빛 고슴도치",
        subtitle = "동글동글 귀여운 가시를 세운 고슴도치",
        primaryColorHex = 0xFF78350F,
        accentColorHex = 0xFFFEF3C7,
        secondaryColorHex = 0xFFD97706
    ),
    SPEC_DEER(
        id = "spec_deer",
        species = HeroSpecies.SPECIAL,
        displayName = "꽃사슴 밤비",
        subtitle = "하얀 별 무늬가 반짝이는 다정한 꽃사슴",
        primaryColorHex = 0xFFD97706,
        accentColorHex = 0xFFFFFBEB,
        secondaryColorHex = 0xFF78350F
    ),
    SPEC_CAPYBARA(
        id = "spec_capybara",
        species = HeroSpecies.SPECIAL,
        displayName = "온천 카피바라",
        subtitle = "머리에 귤을 올리고 느긋하게 웃는 카피바라",
        primaryColorHex = 0xFFA16207,
        accentColorHex = 0xFFF97316,
        secondaryColorHex = 0xFF22C55E
    ),
    SPEC_FLYING_SQUIRREL(
        id = "spec_flying_squirrel",
        species = HeroSpecies.SPECIAL,
        displayName = "하늘 날다람쥐",
        subtitle = "빵빵한 볼과 풍성한 꼬리로 하늘을 나는 날다람쥐",
        primaryColorHex = 0xFFD97706,
        accentColorHex = 0xFFFFFBEB,
        secondaryColorHex = 0xFF78350F
    ),

    // 상상속 동물 6종 (캐릭터 합치기 업그레이드 전용!)
    MYTH_UNICORN(
        id = "myth_unicorn",
        species = HeroSpecies.MYTHICAL,
        displayName = "별빛 유니콘",
        subtitle = "무지개 뿔로 지혜의 빛을 쏘는 전설의 유니콘",
        primaryColorHex = 0xFFFFFFFF,
        accentColorHex = 0xFFF472B6,
        secondaryColorHex = 0xFFFACC15,
        isMythical = true,
        mythicalBonusAttack = 15
    ),
    MYTH_PEGASUS(
        id = "myth_pegasus",
        species = HeroSpecies.MYTHICAL,
        displayName = "하늘 페가수스",
        subtitle = "순백의 천사 날개로 구름 위를 나는 페가수스",
        primaryColorHex = 0xFFE0F2FE,
        accentColorHex = 0xFF38BDF8,
        secondaryColorHex = 0xFFFFFFFF,
        isMythical = true,
        mythicalBonusAttack = 20
    ),
    MYTH_PHOENIX(
        id = "myth_phoenix",
        species = HeroSpecies.MYTHICAL,
        displayName = "불꽃 피닉스",
        subtitle = "황금 불꽃 날개로 다시 타오르는 불사조",
        primaryColorHex = 0xFFEF4444,
        accentColorHex = 0xFFFACC15,
        secondaryColorHex = 0xFFF97316,
        isMythical = true,
        mythicalBonusAttack = 28
    ),
    MYTH_DRAGON(
        id = "myth_dragon",
        species = HeroSpecies.MYTHICAL,
        displayName = "청룡 드래곤",
        subtitle = "비취빛 비늘과 번개를 다루는 신비한 청룡",
        primaryColorHex = 0xFF10B981,
        accentColorHex = 0xFFFDE047,
        secondaryColorHex = 0xFF047857,
        isMythical = true,
        mythicalBonusAttack = 36
    ),
    MYTH_GRIFFIN(
        id = "myth_griffin",
        species = HeroSpecies.MYTHICAL,
        displayName = "황금 그리핀",
        subtitle = "사자의 용기와 독수리의 날개를 품은 수호자",
        primaryColorHex = 0xFFF59E0B,
        accentColorHex = 0xFFFEF08A,
        secondaryColorHex = 0xFF92400E,
        isMythical = true,
        mythicalBonusAttack = 45
    ),
    MYTH_NINETAILS(
        id = "myth_ninetails",
        species = HeroSpecies.MYTHICAL,
        displayName = "신비 구미호",
        subtitle = "아홉 개의 별빛 꼬리를 펼치는 전설의 구미호",
        primaryColorHex = 0xFFF5F3FF,
        accentColorHex = 0xFFA855F7,
        secondaryColorHex = 0xFFEC4899,
        isMythical = true,
        mythicalBonusAttack = 55
    ),

    // 음식 믹스 캐릭터 12종!
    FOOD_PIZZA_CAT(
        id = "food_pizza_cat",
        species = HeroSpecies.FOOD_MIX,
        displayName = "피자 고양이",
        subtitle = "치즈가 쭉 늘어나는 고소한 피자 고양이",
        primaryColorHex = 0xFFFDE047,
        accentColorHex = 0xFFEF4444,
        secondaryColorHex = 0xFFD97706
    ),
    FOOD_STRAWBERRY_RABBIT(
        id = "food_strawberry_rabbit",
        species = HeroSpecies.FOOD_MIX,
        displayName = "딸기 케이크 토끼",
        subtitle = "생크림과 새콤달콤 딸기가 올라간 케이크 토끼",
        primaryColorHex = 0xFFFFFBEB,
        accentColorHex = 0xFFEF4444,
        secondaryColorHex = 0xFFF9A8D4
    ),
    FOOD_BURGER_DOG(
        id = "food_burger_dog",
        species = HeroSpecies.FOOD_MIX,
        displayName = "햄버거 강아지",
        subtitle = "참깨 빵과 패티가 층층이 쌓인 버거 멍멍이",
        primaryColorHex = 0xFFF59E0B,
        accentColorHex = 0xFF22C55E,
        secondaryColorHex = 0xFF78350F
    ),
    FOOD_SUSHI_CAT(
        id = "food_sushi_cat",
        species = HeroSpecies.FOOD_MIX,
        displayName = "연어 초밥 고양이",
        subtitle = "신선한 연어와 김 띠를 두른 냠냠 초밥 고양이",
        primaryColorHex = 0xFFFFFFFF,
        accentColorHex = 0xFFFB7185,
        secondaryColorHex = 0xFF1E293B
    ),
    FOOD_ICE_CREAM_BEAR(
        id = "food_ice_cream_bear",
        species = HeroSpecies.FOOD_MIX,
        displayName = "민트초코 곰",
        subtitle = "시원한 민트초코와 와플 콘의 달콤한 아기곰",
        primaryColorHex = 0xFF6EE7B7,
        accentColorHex = 0xFF78350F,
        secondaryColorHex = 0xFFD97706
    ),
    FOOD_DONUT_HAMSTER(
        id = "food_donut_hamster",
        species = HeroSpecies.FOOD_MIX,
        displayName = "도넛 햄스터",
        subtitle = "알록달록 스프링클이 뿌려진 달콤 도넛 햄찌",
        primaryColorHex = 0xFFFDBA74,
        accentColorHex = 0xFFEC4899,
        secondaryColorHex = 0xFF38BDF8
    ),
    FOOD_TACO_FOX(
        id = "food_taco_fox",
        species = HeroSpecies.FOOD_MIX,
        displayName = "타코 여우",
        subtitle = "바삭한 타코 껍질 속에 쏙 들어간 사막여우",
        primaryColorHex = 0xFFFACC15,
        accentColorHex = 0xFF22C55E,
        secondaryColorHex = 0xFFEF4444
    ),
    FOOD_RAMEN_PANDA(
        id = "food_ramen_panda",
        species = HeroSpecies.FOOD_MIX,
        displayName = "라멘 판다",
        subtitle = "따끈한 어묵과 면발이 어우러진 라멘 판다",
        primaryColorHex = 0xFFFEF3C7,
        accentColorHex = 0xFFEF4444,
        secondaryColorHex = 0xFF1E293B
    ),
    FOOD_WATERMELON_FROG(
        id = "food_watermelon_frog",
        species = HeroSpecies.FOOD_MIX,
        displayName = "수박 개구리",
        subtitle = "시원한 수박 줄무늬와 까만 씨앗이 콕콕 수박 개구리",
        primaryColorHex = 0xFF22C55E,
        accentColorHex = 0xFFEF4444,
        secondaryColorHex = 0xFF14532D
    ),
    FOOD_MACARON_BUNNY(
        id = "food_macaron_bunny",
        species = HeroSpecies.FOOD_MIX,
        displayName = "마카롱 토끼",
        subtitle = "파스텔 보라·핑크 꼬끄가 폭신한 마카롱 토끼",
        primaryColorHex = 0xFFD8B4FE,
        accentColorHex = 0xFFF472B6,
        secondaryColorHex = 0xFFFFFBEB
    ),
    FOOD_ONIGIRI_PENGUIN(
        id = "food_onigiri_penguin",
        species = HeroSpecies.FOOD_MIX,
        displayName = "삼각김밥 펭귄",
        subtitle = "바삭한 김옷을 입은 든든한 삼각김밥 펭귄",
        primaryColorHex = 0xFFFFFFFF,
        accentColorHex = 0xFF1E293B,
        secondaryColorHex = 0xFFF97316
    ),
    FOOD_PUDDING_CORGI(
        id = "food_pudding_corgi",
        species = HeroSpecies.FOOD_MIX,
        displayName = "카라멜 푸딩 코기",
        subtitle = "탱글탱글 카라멜 시럽이 흐르는 달콤 푸딩 코기",
        primaryColorHex = 0xFFFEF08A,
        accentColorHex = 0xFF92400E,
        secondaryColorHex = 0xFFF59E0B
    ),
    FOOD_MANDU(
        id = "food_mandu",
        species = HeroSpecies.FOOD_MIX,
        displayName = "통통 왕만두",
        subtitle = "모락모락 찜통에서 갓 나온 쫀득한 왕만두 친구",
        primaryColorHex = 0xFFFFFBF5,
        accentColorHex = 0xFFE2E8F0,
        secondaryColorHex = 0xFFCBD5E1
    ),
    FOOD_MANDU_SQUIRREL(
        id = "food_mandu_squirrel",
        species = HeroSpecies.FOOD_MIX,
        displayName = "만두 다람쥐",
        subtitle = "만두처럼 볼이 통통하고 주름 찐만두를 닮은 다람쥐",
        primaryColorHex = 0xFFFFF8EE,
        accentColorHex = 0xFFD97706,
        secondaryColorHex = 0xFF92400E
    );

    companion object {
        private val byId: Map<String, HeroCharacter> = entries.associateBy { it.id }
        private val bySpeciesMap: Map<HeroSpecies, List<HeroCharacter>> = entries.groupBy { it.species }

        fun fromId(id: String): HeroCharacter =
            byId[id] ?: CAT_CHEESE

        fun bySpecies(species: HeroSpecies): List<HeroCharacter> =
            bySpeciesMap[species].orEmpty()
    }
}

data class HeroFusionRecipe(
    val result: HeroCharacter,
    val parentA: HeroCharacter,
    val parentB: HeroCharacter,
    val costGold: Int,
    val description: String
)

enum class LearningSubject(val id: String, val displayName: String, val emoji: String) {
    MATH("math", "수학", "📐"),
    SCIENCE("science", "과학", "🔬"),
    ENGLISH("english", "영어", "🔤"),
    HANJA("hanja", "한자", "🏮"),
    ANIMAL("animal", "동물", "🦁"),
    CAPITAL("capital", "수도", "🌍"),
    HISTORY("history", "역사·인물", "🏛️"),
    KOREAN("korean", "국어", "📖"),
    IDIOM_PROVERB("idiom_proverb", "사자성어·속담", "📜"),
    SOCIAL("social", "사회·경제", "🗺️"),
    ARTS("arts", "음악·미술", "🎨"),
    ETHICS_TECH("ethics_tech", "도덕·실과·코딩", "🤖");

    companion object {
        fun fromId(id: String): LearningSubject =
            entries.find { it.id == id } ?: MATH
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
    MATH_CUBE_GOLEM,
    BOSS_KING_SLIME,
    BOSS_MATH_LORD,
    BOSS_COSMIC_DRAGON,
    // 과학 몬스터 9종
    SCI_ATOM_SPARK,
    SCI_FLASK_SLIME,
    SCI_LEAF_SPIRIT,
    SCI_PLANET_GOLEM,
    SCI_MAGNET_CRAB,
    SCI_CLOUD_PUFF,
    SCI_DNA_SPIRIT,
    BOSS_CYBER_BOT,
    BOSS_GALAXY_NOVA,
    // 영어 몬스터 9종
    ENG_ABC_CUBE,
    ENG_WORD_OWL,
    ENG_SPELLING_BEE,
    ENG_BOOK_WORM,
    ENG_PENCIL_KNIGHT,
    ENG_STAR_PARROT,
    ENG_CROWN_DRAGON,
    BOSS_GRAMMAR_KING,
    BOSS_SHAKESPEARE_CAT,
    // 한자 몬스터 9종
    HANJA_BRUSH_GHOST,
    HANJA_SCROLL_FOX,
    HANJA_LANTERN,
    HANJA_INK_SLIME,
    HANJA_BAMBOO_TURTLE,
    HANJA_CLOUD_CRANE,
    HANJA_TIGER_SAGE,
    BOSS_HANJA_DRAGON,
    BOSS_PHOENIX_SAGE,
    // 동물 몬스터 8종
    ANI_PANDA_CUB,
    ANI_TIGER_ROAR,
    ANI_PENGUIN_ICE,
    ANI_KOALA_NAP,
    ANI_DOLPHIN_SPLASH,
    ANI_PHOENIX_BIRD,
    BOSS_LION_KING,
    BOSS_WHALE_TITAN,
    // 수도 몬스터 8종
    CAP_GLOBE_BOT,
    CAP_COMPASS_FOX,
    CAP_PASSPORT_OWL,
    CAP_AIRPLANE_JET,
    CAP_PYRAMID_SPHINX,
    CAP_AURORA_WOLF,
    BOSS_ATLAS_TITAN,
    BOSS_EIFFEL_KNIGHT,
    // 역사·인물 몬스터 7종
    HIST_TURTLE_SHIP,
    HIST_CROWN_SPIRIT,
    HIST_BELL_GOLEM,
    HIST_CELADON_CAT,
    HIST_SUNDIAL_BOT,
    BOSS_KING_SEJONG_GUARD,
    BOSS_TIME_CHRONICLE,
    // 국어 몬스터 7종
    KOR_HANGUL_SLIME,
    KOR_BOOK_FAIRY,
    KOR_PROVERB_OWL,
    KOR_PENCIL_FOX,
    KOR_INK_RABBIT,
    BOSS_STORY_DRAGON,
    BOSS_HANGUL_PHOENIX,
    // 사자성어·속담 몬스터 7종
    IDIOM_SCROLL_TURTLE,
    IDIOM_MAGPIE_MESSENGER,
    IDIOM_FAN_CRANE,
    IDIOM_BRUSH_SQUIRREL,
    IDIOM_JADE_FOX,
    BOSS_PROVERB_TIGER,
    BOSS_IDIOM_KIRIN,
    // 사회·경제 몬스터 6종
    SOC_COMPASS_SLIME,
    SOC_MAP_FOX,
    SOC_COIN_GOLEM,
    SOC_SCALE_OWL,
    BOSS_GLOBE_GOVERNOR,
    BOSS_ECONOMY_DRAGON,
    // 음악·미술 몬스터 6종
    ART_PALETTE_SLIME,
    ART_NOTE_SPRITE,
    ART_BRUSH_CAT,
    ART_JANGGU_BEAR,
    BOSS_SYMPHONY_OWL,
    BOSS_MASTERPIECE_PHOENIX,
    // 도덕·실과·코딩 몬스터 6종
    TECH_CODE_BOT,
    TECH_HEART_FAIRY,
    TECH_TRAFFIC_TURTLE,
    TECH_SPROUT_BUNNY,
    BOSS_AI_TITAN,
    BOSS_CITIZEN_DRAGON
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
    val iconEmoji: String,
    val requiredLevel: Int = 1,
    val tierLabel: String = "입문",
    val maxEnhanceLevel: Int = 3,
    val attackPerEnhance: Int = 2,
    val baseEnhanceCost: Int = 20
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
    val cost: Int,
    val requiredLevel: Int = 1,
    val bonusAttack: Int = 0
) {
    NONE("none", "기본(없음)", "🐾", 0, 1, 0),
    RIBBON("ribbon", "핑크 리본", "🎀", 30, 1, 1),
    FLOWER("flower", "봄꽃 핀", "🌸", 45, 1, 1),
    CAT_BEANIE("cat_beanie", "무지개 비니", "🧶", 50, 2, 2),
    BASEBALL_CAP("baseball_cap", "빨간 야구모자", "🧢", 60, 2, 2),
    BERET("beret", "화가 베레모", "🎨", 65, 2, 2),
    STAR_BAND("star_band", "별빛 머리띠", "⭐", 70, 3, 3),
    PARTY_HAT("party_hat", "생일 파티 모자", "🎉", 75, 3, 3),
    HEADPHONES("headphones", "리듬 헤드폰", "🎧", 85, 3, 3),
    EXPLORER_HELMET("explorer_helmet", "탐험가 헬멧", "⛑️", 90, 4, 4),
    CHEF_HAT("chef_hat", "꼬마 셰프 모자", "👨‍🍳", 100, 4, 4),
    WIZARD_HAT("wizard_hat", "마법사 모자", "🎩", 110, 5, 5),
    VIKING_HELMET("viking_helmet", "바이킹 투구", "🛡️", 115, 5, 5),
    GRADUATION_CAP("graduation_cap", "박사 학사모", "🎓", 125, 6, 6),
    FLOWER_CROWN("flower_crown", "요정 꽃화관", "💐", 130, 6, 6),
    ANGEL_HALO("angel_halo", "천사 링", "😇", 140, 7, 7),
    DEVIL_HORNS("devil_horns", "장난꾸러기 뿔", "😈", 150, 8, 8),
    CROWN("crown", "황금 왕관", "👑", 160, 9, 10),
    ASTRONAUT_HELMET("astronaut_helmet", "우주비행사 헬멧", "👩‍🚀", 200, 10, 12),
    GALAXY_TIARA("galaxy_tiara", "은하수 티아라", "🌌", 220, 11, 14);

    companion object {
        private val byId: Map<String, HeroHat> = entries.associateBy { it.id }
        fun fromId(id: String): HeroHat = byId[id] ?: NONE
    }
}

enum class HeroFaceAccessory(
    val id: String,
    val displayName: String,
    val emoji: String,
    val cost: Int,
    val requiredLevel: Int = 1,
    val bonusAttack: Int = 0
) {
    NONE("none", "기본(없음)", "😊", 0, 1, 0),
    ROUND_GLASSES("round_glasses", "동그리 안경", "👓", 35, 1, 1),
    BLUSH_SPARKLE("blush_sparkle", "복숭아 홍조", "🍑", 40, 1, 1),
    HEART_CHEEK("heart_cheek", "하트 볼터치", "💖", 50, 2, 2),
    SUNGLASSES("sunglasses", "멋쟁이 선글라스", "🕶️", 55, 2, 2),
    CAT_WHISKERS("cat_whiskers", "반짝 수염 페인트", "🐱", 60, 2, 2),
    RAINBOW_PAINT("rainbow_paint", "무지개 페이스 페인트", "🌈", 65, 3, 3),
    BAND_AID("band_aid", "개구쟁이 반창고", "🩹", 70, 3, 3),
    MONOCLE("monocle", "탐정 외알안경", "🧐", 75, 4, 4),
    STAR_STICKER("star_sticker", "반짝 별 스티커", "✨", 85, 5, 5),
    STAR_GLASSES("star_glasses", "별모양 선글라스", "🌟", 95, 5, 5),
    CYBER_VISOR("cyber_visor", "AI 사이버 바이저", "🤖", 110, 6, 6),
    BUTTERFLY_MASK("butterfly_mask", "나비 가면", "🦋", 125, 7, 7),
    ROYAL_GEM("royal_gem", "빛나는 이마 보석", "💎", 145, 8, 8),
    AURORA_AURA("aurora_aura", "오로라 눈빛 오라", "🎇", 170, 9, 10);

    companion object {
        private val byId: Map<String, HeroFaceAccessory> = entries.associateBy { it.id }
        fun fromId(id: String): HeroFaceAccessory = byId[id] ?: NONE
    }
}

enum class HeroCapeColor(
    val id: String,
    val displayName: String,
    val colorHex: Long,
    val cost: Int = 30,
    val requiredLevel: Int = 1,
    val bonusAttack: Int = 1,
    val isRainbow: Boolean = false
) {
    GRAY("gray", "기본 회색", 0xFF94A3B8, 0, 1, 0),
    INDIGO("indigo", "용사의 파랑", 0xFF6366F1, 25, 1, 1),
    PINK("pink", "딸기 핑크", 0xFFEC4899, 25, 1, 1),
    EMERALD("emerald", "숲속 초록", 0xFF10B981, 30, 1, 1),
    SKY("sky", "하늘 블루", 0xFF0EA5E9, 35, 1, 2),
    AMBER("amber", "햇살 골드", 0xFFF59E0B, 40, 2, 2),
    RED("red", "히어로 레드", 0xFFEF4444, 45, 2, 2),
    TEAL("teal", "바다 민트", 0xFF14B8A6, 50, 2, 3),
    CORAL("coral", "노을 코랄", 0xFFF97316, 55, 3, 3),
    PURPLE("purple", "보라 매직", 0xFF8B5CF6, 60, 3, 3),
    LEMON("lemon", "상큼 레몬", 0xFFEAB308, 65, 3, 4),
    LAVENDER("lavender", "연보라 라벤더", 0xFFA78BFA, 70, 4, 4),
    CHERRY("cherry", "체리 블라썸", 0xFFF43F5E, 75, 4, 4),
    LIME("lime", "네온 라임", 0xFF84CC16, 80, 5, 5),
    CRIMSON("crimson", "드래곤 크림슨", 0xFFBE123C, 95, 6, 6),
    MIDNIGHT("midnight", "우주 미드나잇", 0xFF1E1B4B, 110, 7, 7),
    GOLD_ROYAL("gold_royal", "황제 퓨어골드", 0xFFFACC15, 135, 8, 8),
    RAINBOW("rainbow", "무지개 프리즘", 0xFFE879F9, 160, 9, 10, isRainbow = true);

    companion object {
        private val byId: Map<String, HeroCapeColor> = entries.associateBy { it.id }
        fun fromId(id: String): HeroCapeColor = byId[id] ?: GRAY
    }
}

enum class EquipmentDyeColor(
    val id: String,
    val displayName: String,
    val colorHex: Long,
    val cost: Int = 35,
    val requiredLevel: Int = 1,
    val bonusAttack: Int = 2,
    val isRainbow: Boolean = false
) {
    GRAY("gray", "기본 회색", 0xFF94A3B8, 0, 1, 0),
    CRIMSON("crimson", "불꽃 레드", 0xFFEF4444, 35, 1, 2),
    OCEAN("ocean", "아쿠아 블루", 0xFF0EA5E9, 35, 1, 2),
    EMERALD("emerald", "포레스트 그린", 0xFF10B981, 40, 2, 2),
    GOLD("gold", "황금 골드", 0xFFFACC15, 55, 2, 4),
    AMETHYST("amethyst", "매직 퍼플", 0xFFA855F7, 60, 3, 4),
    ROSE("rose", "체리 핑크", 0xFFEC4899, 60, 3, 4),
    CYAN_NEON("cyan_neon", "사이버 네온", 0xFF22D3EE, 75, 4, 5),
    OBSIDIAN("obsidian", "다크 옵시디언", 0xFF1E293B, 90, 5, 6),
    RAINBOW("rainbow", "무지개 프리즘", 0xFFE879F9, 140, 7, 9, isRainbow = true);

    companion object {
        private val byId: Map<String, EquipmentDyeColor> = entries.associateBy { it.id }
        fun fromId(id: String): EquipmentDyeColor = byId[id] ?: GRAY
    }
}

data class RankingEntry(
    val name: String,
    val hero: HeroCharacter,
    val hat: HeroHat = HeroHat.NONE,
    val faceAccessory: HeroFaceAccessory = HeroFaceAccessory.NONE,
    val capeColor: HeroCapeColor = HeroCapeColor.GRAY,
    val grade: Int,
    val level: Int,
    val score: Int,
    val accuracyPercent: Int,
    val isCurrentPlayer: Boolean = false,
    val isNpc: Boolean = false
)

data class MemoryCard(
    val id: Int,
    val pairId: Int,
    val label: String,
    val isQuestion: Boolean,
    val isFlipped: Boolean = false,
    val isMatched: Boolean = false
)

data class MemoryGameState(
    val subject: LearningSubject = LearningSubject.MATH,
    val cards: List<MemoryCard> = emptyList(),
    val flippedCardIds: List<Int> = emptyList(),
    val moves: Int = 0,
    val matchedPairs: Int = 0,
    val totalPairs: Int = 6,
    val isLocked: Boolean = false,
    val isCompleted: Boolean = false,
    val earnedGold: Int = 0,
    val earnedExp: Int = 0,
    val feedback: String = "짝이 맞는 두 카드를 찾아보세요!"
)

data class CharacterProfile(
    val customName: String = "",
    val level: Int = 1,
    val exp: Int = 0,
    val enhanceLevel: Int = 0,
    val equippedWeaponId: String = "wood_sword",
    val equippedHat: HeroHat = HeroHat.NONE,
    val equippedFaceAccessory: HeroFaceAccessory = HeroFaceAccessory.NONE,
    val equippedCapeColor: HeroCapeColor = HeroCapeColor.GRAY,
    val capeEnhanceLevel: Int = 0,
    val weaponDyeColor: EquipmentDyeColor = EquipmentDyeColor.GRAY,
    val shieldDyeColor: EquipmentDyeColor = EquipmentDyeColor.GRAY,
    val necklaceDyeColor: EquipmentDyeColor = EquipmentDyeColor.GRAY,
    val hatDyeColor: EquipmentDyeColor = EquipmentDyeColor.GRAY
)

data class PlayerProgress(
    val heroName: String = "",
    val schoolName: String = "",
    val heroBio: String = "",
    val selectedHero: HeroCharacter = HeroCharacter.CAT_CHEESE,
    val equippedHat: HeroHat = HeroHat.NONE,
    val ownedHatIds: Set<String> = setOf(HeroHat.NONE.id),
    val equippedFaceAccessory: HeroFaceAccessory = HeroFaceAccessory.NONE,
    val ownedFaceAccessoryIds: Set<String> = setOf(HeroFaceAccessory.NONE.id),
    val equippedCapeColor: HeroCapeColor = HeroCapeColor.GRAY,
    val ownedCapeColorIds: Set<String> = setOf(HeroCapeColor.GRAY.id),
    val capeEnhanceLevel: Int = 0,
    val weaponDyeColor: EquipmentDyeColor = EquipmentDyeColor.GRAY,
    val ownedWeaponDyeIds: Set<String> = setOf(EquipmentDyeColor.GRAY.id),
    val shieldDyeColor: EquipmentDyeColor = EquipmentDyeColor.GRAY,
    val ownedShieldDyeIds: Set<String> = setOf(EquipmentDyeColor.GRAY.id),
    val necklaceDyeColor: EquipmentDyeColor = EquipmentDyeColor.GRAY,
    val ownedNecklaceDyeIds: Set<String> = setOf(EquipmentDyeColor.GRAY.id),
    val hatDyeColor: EquipmentDyeColor = EquipmentDyeColor.GRAY,
    val ownedHatDyeIds: Set<String> = setOf(EquipmentDyeColor.GRAY.id),
    val soundEnabled: Boolean = true,
    val bgmEnabled: Boolean = true,
    val selectedSubject: LearningSubject = LearningSubject.MATH,
    val selectedGrade: Int = 1,
    val level: Int = 1,
    val exp: Int = 0,
    val heroEnhanceLevel: Int = 0,
    val gold: Int = 0,
    val potionCount: Int = 2,
    val currentStage: Int = 1,
    val maxStageReached: Int = 1,
    val equippedWeaponId: String = "wood_sword",
    val ownedWeaponIds: Set<String> = setOf("wood_sword"),
    val weaponEnhancements: Map<String, Int> = emptyMap(),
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
    val lastPlayDate: String = "",
    val savedRankings: List<RankingEntry> = emptyList(),
    val characterProfiles: Map<String, CharacterProfile> = emptyMap(),
    val unlockedMythicalHeroIds: Set<String> = emptySet(),
    val coloringDrafts: Map<String, Map<Int, Long>> = emptyMap(),
    val savedColoringWorks: List<SavedColoringWork> = emptyList(),
    val completedColoringTemplateIds: Set<String> = emptySet(),
    val recentAnswerResults: List<Boolean> = emptyList(),
    val adaptiveDifficultyEnabled: Boolean = true,
    val wrongNotes: List<WrongAnswerEntry> = emptyList(),
    val masteredWrongNoteCount: Int = 0,
    val subjectStats: Map<String, TopicStats> = emptyMap(),
    val dailyAccuracyHistory: Map<String, TopicStats> = emptyMap(),
    val reviewReminderEnabled: Boolean = false
) {
    val displayHeroName: String
        get() = heroName.trim().ifEmpty { selectedHero.displayName }

    val recentAccuracyPercent: Int
        get() = if (recentAnswerResults.isEmpty()) 0 else (recentAnswerResults.count { it } * 100) / recentAnswerResults.size

    val recommendedWeakSubject: LearningSubject?
        get() {
            val attempted = LearningSubject.entries.mapNotNull { subj ->
                val st = subjectStats[subj.id]
                if (st != null && st.attempted >= 2) subj to st.accuracyPercent else null
            }
            if (attempted.isNotEmpty()) {
                return attempted.minByOrNull { it.second }?.first
            }
            // If no subject has >= 2 attempts, recommend one not yet practiced
            return LearningSubject.entries.firstOrNull { (subjectStats[it.id]?.attempted ?: 0) == 0 }
        }

    fun isHeroUnlocked(hero: HeroCharacter): Boolean =
        !hero.isMythical || hero.id in unlockedMythicalHeroIds

    val expToNextLevel: Int
        get() = level * 50

    val baseAttack: Int
        get() = 10 + (level - 1) * 3

    val maxHeroEnhanceLevel: Int
        get() = 10

    val heroEnhanceAttackBonus: Int
        get() = heroEnhanceLevel.coerceIn(0, maxHeroEnhanceLevel) * 4

    val heroMaxHearts: Int
        get() = 5

    val nextHeroEnhanceCost: Int
        get() = 30 * (heroEnhanceLevel + 1)

    val heroEnhanceTitle: String
        get() = when {
            heroEnhanceLevel >= 10 -> "신화 용사"
            heroEnhanceLevel >= 8 -> "황금 마스터"
            heroEnhanceLevel >= 5 -> "별빛 영웅"
            heroEnhanceLevel >= 3 -> "빛나는 용사"
            heroEnhanceLevel >= 1 -> "수련 용사"
            else -> "견습 용사"
        }

    val equippedWeapon: Weapon
        get() = GameData.weaponById(equippedWeaponId)

    fun weaponEnhanceLevel(weaponId: String): Int =
        (weaponEnhancements[weaponId] ?: 0).coerceAtLeast(0)

    fun effectiveWeaponAttack(weapon: Weapon): Int =
        weapon.bonusAttack + weaponEnhanceLevel(weapon.id) * weapon.attackPerEnhance

    fun nextEnhanceCost(weapon: Weapon): Int =
        weapon.baseEnhanceCost * (weaponEnhanceLevel(weapon.id) + 1)

    val maxCapeEnhanceLevel: Int
        get() = 5

    val nextCapeEnhanceCost: Int
        get() = 25 * (capeEnhanceLevel + 1)

    val totalAttack: Int
        get() = baseAttack +
            heroEnhanceAttackBonus +
            selectedHero.mythicalBonusAttack +
            effectiveWeaponAttack(equippedWeapon) +
            equippedHat.bonusAttack +
            equippedFaceAccessory.bonusAttack +
            equippedCapeColor.bonusAttack +
            capeEnhanceLevel.coerceIn(0, maxCapeEnhanceLevel) * 2 +
            weaponDyeColor.bonusAttack +
            shieldDyeColor.bonusAttack +
            necklaceDyeColor.bonusAttack +
            hatDyeColor.bonusAttack

    val overallAccuracyPercent: Int
        get() = if (totalSolved == 0) 0 else (totalCorrect * 100) / totalSolved

    val rankingScore: Int
        get() = level * 100 + totalCorrect * 15 + bestCombo * 25 + defeatedMonsterCounts.size * 30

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
    val playerMaxHalfHearts: Int = 10,
    val playerCurrentHalfHearts: Int = 10,
    val combo: Int = 0,
    val currentProblem: MathProblem? = null,
    val selectedChoice: String? = null,
    val isAwaitingNextConfirm: Boolean = false,
    val wrongShakeTrigger: Int = 0,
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
) {
    val playerMaxHearts: Int
        get() = playerMaxHalfHearts / 2

    val playerCurrentHeartsText: String
        get() = if (playerCurrentHalfHearts % 2 == 0) {
            "${playerCurrentHalfHearts / 2}/$playerMaxHearts"
        } else {
            "${playerCurrentHalfHearts / 2}.5/$playerMaxHearts"
        }
}

enum class FeedbackCategory(val id: String, val displayName: String, val emoji: String) {
    FEATURE("feature", "기능 제안", "💡"),
    BUG("bug", "오류 제보", "🐛"),
    CURRICULUM("curriculum", "문제·과목 문의", "📚"),
    OTHER("other", "기타 의견", "💬");

    companion object {
        fun fromId(id: String): FeedbackCategory =
            entries.find { it.id == id } ?: OTHER
    }
}

data class FeedbackPost(
    val id: String,
    val category: FeedbackCategory,
    val author: String,
    val title: String,
    val content: String,
    val createdDate: String,
    val isResolved: Boolean = false
)

enum class MiniGameType(
    val id: String,
    val displayName: String,
    val emoji: String,
    val shortDesc: String
) {
    MEMORY_CARD("memory_card", "기억력 카드", "🃏", "짝이 맞는 학습 카드 찾기"),
    SLIDING_PUZZLE("sliding_puzzle", "3×3 숫자 퍼즐", "🧩", "1~8 타일을 순서대로 맞추기"),
    COLOR_SEQUENCE("color_sequence", "색깔 순서 기억", "🎨", "반짝이는 색 순서를 따라 누르기"),
    WHACK_MONSTER("whack_monster", "몬스터 잡기", "⚡", "튀어나오는 몬스터 빠르게 터치"),
    SPEED_NUMBERS("speed_numbers", "순서 터치", "🔢", "1~16 또는 1~25 빠르게 순서 터치"),
    INSECT_QUIZ("insect_quiz", "곤충 맞히기", "🐞", "36종 곤충 특징과 그림 맞히기"),
    BRAIN_OX("brain_ox", "상식 OX 스피드", "⭕", "전 교과 상식을 O/X로 빠르게 판별"),
    COLORING_BOOK("coloring_book", "색칠놀이", "🖍️", "캐릭터·자연환경 색칠 완성 시 움직이고 울어요!")
}

data class SavedColoringWork(
    val id: String,
    val templateId: String,
    val partColorHexes: Map<Int, Long>,
    val completedDate: String
)

data class WrongAnswerEntry(
    val id: String,
    val subjectId: String,
    val grade: Int,
    val question: String,
    val choices: List<String>,
    val correctAnswer: String,
    val userWrongAnswer: String,
    val hint: String,
    val wrongDate: String,
    val reviewCount: Int = 0,
    val nextReviewDate: String = wrongDate
)

data class ColoringQuiz(
    val question: String,
    val choices: List<String>,
    val correctIndex: Int
)

enum class ColoringCategory(val displayName: String, val emoji: String) {
    CHARACTER("캐릭터 색칠", "🐾"),
    NATURE("자연환경 색칠", "🌿")
}

enum class ColoringTemplate(
    val id: String,
    val category: ColoringCategory,
    val displayName: String,
    val emoji: String,
    val cryId: String,
    val crySpeech: String,
    val eduFact: String,
    val bonusQuiz: ColoringQuiz,
    val partNames: List<String>
) {
    CAT(
        id = "color_cat",
        category = ColoringCategory.CHARACTER,
        displayName = "치즈 고양이",
        emoji = "🐱",
        cryId = "cat",
        crySpeech = "야옹~ 냐옹! 예쁘게 색칠해 줘서 고마워요!",
        eduFact = "🐱 안녕! 나는 고양이야. 수염으로 좁은 길의 너비를 재고, 어두운 곳에서도 아주 잘 볼 수 있어!",
        bonusQuiz = ColoringQuiz("고양이의 다리는 모두 몇 개일까요?", listOf("2개", "4개", "6개"), 1),
        partNames = listOf("귀", "얼굴", "몸통", "꼬리", "망토", "왕관")
    ),
    DOG(
        id = "color_dog",
        category = ColoringCategory.CHARACTER,
        displayName = "시바 강아지",
        emoji = "🐶",
        cryId = "dog",
        crySpeech = "멍멍! 월월! 꼬리가 살랑살랑 신나요!",
        eduFact = "🐶 안녕! 나는 강아지야. 코의 후각이 사람보다 수만 배나 뛰어나서 냄새를 아주 잘 맡아!",
        bonusQuiz = ColoringQuiz("강아지가 가장 발달한 감각은 무엇일까요?", listOf("후각(냄새)", "시각(색깔)", "비행 능력"), 0),
        partNames = listOf("귀", "얼굴", "볼·코", "몸통", "꼬리", "스카프")
    ),
    RABBIT(
        id = "color_rabbit",
        category = ColoringCategory.CHARACTER,
        displayName = "솜털 토끼",
        emoji = "🐰",
        cryId = "rabbit",
        crySpeech = "킁킁~ 깡총깡총! 멋진 색깔이 완성됐어요!",
        eduFact = "🐰 안녕! 나는 토끼야. 긴 귀로 멀리 있는 작은 소리도 듣고, 더울 때는 귀로 열을 식혀!",
        bonusQuiz = ColoringQuiz("토끼의 긴 귀가 하는 역할이 아닌 것은?", listOf("소리 듣기", "체온 조절", "날개짓하기"), 2),
        partNames = listOf("긴 귀", "얼굴", "몸통", "꼬리", "당근", "리본")
    ),
    MANDU_SQUIRREL(
        id = "color_mandu_squirrel",
        category = ColoringCategory.CHARACTER,
        displayName = "만두 다람쥐",
        emoji = "🥟",
        cryId = "squirrel",
        crySpeech = "찍찍! 냠냠~! 폭신폭신 만두 다람쥐 출동!",
        eduFact = "🐿️ 안녕! 나는 다람쥐야. 볼주머니에 도토리를 가득 담아 겨울잠 준비를 하고, 복슬꼬리로 균형을 잡아!",
        bonusQuiz = ColoringQuiz("다람쥐가 겨울을 대비해 주로 모으는 먹이는?", listOf("도토리와 견과류", "얼음 조각", "바다 조개"), 0),
        partNames = listOf("만두 귀", "얼굴", "동글 몸", "복슬 꼬리", "도토리", "앞치마")
    ),
    FLOWER_MEADOW(
        id = "color_flower_meadow",
        category = ColoringCategory.NATURE,
        displayName = "무지개 꽃동산",
        emoji = "🌻",
        cryId = "bird_meadow",
        crySpeech = "짹짹~ 팔랑팔랑! 꽃동산에 새와 나비가 날아요!",
        eduFact = "🌻 꽃동산의 식물은 햇빛·물·이산화탄소로 광합성을 해서 우리가 숨 쉬는 산소를 만들어 줘요!",
        bonusQuiz = ColoringQuiz("식물이 햇빛을 받아 양분을 만드는 과정을 무엇이라 할까요?", listOf("광합성", "겨울잠", "화산 폭발"), 0),
        partNames = listOf("하늘", "태양", "무지개", "초록 언덕", "꽃잎", "나무")
    ),
    OCEAN_REEF(
        id = "color_ocean_reef",
        category = ColoringCategory.NATURE,
        displayName = "바닷속 산호초",
        emoji = "🐬",
        cryId = "dolphin_ocean",
        crySpeech = "끼익~ 첨벙첨벙! 돌고래와 파도가 춤춰요!",
        eduFact = "🐬 안녕! 나는 돌고래야. 물속에서 초음파 소리로 친구들과 대화하고, 물 위로 올라와 숨을 쉬는 포유류야!",
        bonusQuiz = ColoringQuiz("돌고래는 물속에서 무엇으로 친구들과 대화할까요?", listOf("초음파 소리", "연기 신호", "손글씨"), 0),
        partNames = listOf("바다", "파도", "햇살", "산호초", "돌고래", "모래·조개")
    ),
    STARRY_FOREST(
        id = "color_starry_forest",
        category = ColoringCategory.NATURE,
        displayName = "별빛 숲속",
        emoji = "🦉",
        cryId = "owl_forest",
        crySpeech = "부엉~ 부엉~ 별빛 숲속 친구들이 깨어났어요!",
        eduFact = "🦉 안녕! 나는 부엉이야. 주로 밤에 활동하는 야행성 새이고, 깃털이 부드러워 소리 없이 날 수 있어!",
        bonusQuiz = ColoringQuiz("부엉이처럼 주로 밤에 활동하는 동물을 무엇이라 할까요?", listOf("야행성 동물", "파충류", "바다 생물"), 0),
        partNames = listOf("밤하늘", "초승달", "별빛", "소나무", "캠핑 텐트", "부엉이")
    ),
    SNOW_MOUNTAIN(
        id = "color_snow_mountain",
        category = ColoringCategory.NATURE,
        displayName = "눈꽃 설산",
        emoji = "❄️",
        cryId = "fox_snow",
        crySpeech = "아우~ 뽀드득! 눈꽃 설산의 아기 여우가 인사해요!",
        eduFact = "❄️ 눈송이는 육각형 결정 모양을 하고 있어요! 추운 겨울에 사는 여우는 두꺼운 털로 몸을 따뜻하게 지켜요!",
        bonusQuiz = ColoringQuiz("현미경으로 본 눈 결정은 보통 어떤 도형 모양일까요?", listOf("육각형", "삼각형", "오각형"), 0),
        partNames = listOf("오로라 하늘", "설산", "눈 봉우리", "눈사람", "전나무", "아기 여우")
    );

    companion object {
        private val byIdMap = entries.associateBy { it.id }
        fun fromId(id: String): ColoringTemplate = byIdMap[id] ?: CAT
    }
}

enum class MiniGameDifficulty(
    val label: String,
    val emoji: String,
    val goldReward: Int,
    val expReward: Int,
    val potionReward: Int
) {
    EASY("쉬움", "🌱", 25, 20, 1),
    NORMAL("보통", "⚡", 40, 35, 1),
    HARD("어려움", "🔥", 65, 55, 2)
}
