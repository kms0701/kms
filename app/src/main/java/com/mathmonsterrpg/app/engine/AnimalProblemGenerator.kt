package com.mathmonsterrpg.app.engine

import com.mathmonsterrpg.app.model.MathProblem
import com.mathmonsterrpg.app.model.MathTopic
import kotlin.random.Random

private data class AnimalQuestionTemplate(
    val minGrade: Int,
    val maxGrade: Int,
    val question: String,
    val correct: String,
    val distractors: List<String>,
    val hint: String
)

class AnimalProblemGenerator(
    private val random: Random = Random.Default
) {
    private val questionBank: List<AnimalQuestionTemplate> = listOf(
        // ===== 1학년 (8문제: 친숙한 동물 생김새) =====
        AnimalQuestionTemplate(1, 1, "목이 아주 길어서 높은 나무의 잎을 먹는 동물은?", "기린", listOf("하마", "코끼리", "펭귄"), "노란 바탕에 갈색 무늬가 있고 키가 가장 커요!"),
        AnimalQuestionTemplate(1, 1, "대나무를 가장 좋아하고 흑백 무늬가 있는 곰은?", "판다", listOf("북극곰", "코알라", "너구리"), "눈 주위가 까맣고 중국에 사는 귀여운 곰이에요!"),
        AnimalQuestionTemplate(1, 1, "긴 코로 물을 뿜고 커다란 귀를 가진 육지 최대 동물은?", "코끼리", listOf("사슴", "호랑이", "다람쥐"), "코가 손처럼 길어서 먹이를 집어 먹을 수 있어요!"),
        AnimalQuestionTemplate(1, 1, "등에 단단한 껍질이 있고 느릿느릿 걷는 동물은?", "거북이", listOf("토끼", "치타", "돌고래"), "위험할 때 머리와 다리를 등껍질 속으로 쏙 숨겨요!"),
        AnimalQuestionTemplate(1, 1, "검정과 하양 줄무늬가 온몸에 있는 아프리카 초원 동물은?", "얼룩말", listOf("사자", "하마", "캥거루"), "횡단보도처럼 멋진 줄무늬를 가진 말 친구예요!"),
        AnimalQuestionTemplate(1, 1, "긴 귀를 쫑긋 세우고 당근과 풀을 좋아하는 동물은?", "토끼", listOf("곰", "돼지", "악어"), "깡총깡총 뛰어다니는 귀여운 초식동물이에요!"),
        AnimalQuestionTemplate(1, 1, "나무를 잘 타고 바나나를 좋아하는 영리한 동물은?", "원숭이", listOf("사슴", "코뿔소", "펭귄"), "긴 꼬리와 손발로 나뭇가지를 자유롭게 잡아요!"),
        AnimalQuestionTemplate(1, 1, "수컷 머리에 풍성한 갈기가 있어 '백수의 왕'이라 불리는 동물은?", "사자", listOf("호랑이", "표범", "늑대"), "아프리카 초원에서 무리 지어 사는 멋진 고양이과 동물이에요!"),

        // ===== 2학년 (8문제: 동물 특징과 생활) =====
        AnimalQuestionTemplate(2, 2, "배에 아기 주머니가 있어서 아기를 넣고 다니는 동물은?", "캥거루", listOf("얼룩말", "사자", "여우"), "호주에 살며 두 뒷다리로 펄쩍펄쩍 뛰어요!"),
        AnimalQuestionTemplate(2, 2, "날개는 있지만 날지 못하고 남극에서 수영을 잘하는 새는?", "펭귄", listOf("독수리", "참새", "비둘기"), "얼음 위를 뒤뚱뒤뚱 걸어 다니는 귀여운 새예요!"),
        AnimalQuestionTemplate(2, 2, "겨울이 오면 굴속에 들어가 봄까지 쿨쿨 겨울잠을 자는 동물은?", "곰", listOf("기린", "얼룩말", "낙타"), "가을에 도토리와 연어를 많이 먹고 겨울잠을 자요!"),
        AnimalQuestionTemplate(2, 2, "밤에 잘 보고 고개를 빙글빙글 잘 돌리는 새는?", "부엉이", listOf("병아리", "오리", "타조"), "큰 눈으로 밤하늘을 보며 '부엉부엉' 울어요!"),
        AnimalQuestionTemplate(2, 2, "위험할 때 몸을 둥글게 말고 뾰족한 가시를 세우는 동물은?", "고슴도치", listOf("다람쥐", "햄스터", "수달"), "등에 밤송이처럼 뾰족한 가시가 가득해요!"),
        AnimalQuestionTemplate(2, 2, "입이 아주 크고 강물 속에서 땀 대신 붉은 액체를 내는 동물은?", "하마", listOf("코뿔소", "악어", "물개"), "물속에서 보내는 시간이 많은 뚱뚱한 아프리카 동물이에요!"),
        AnimalQuestionTemplate(2, 2, "가을에 볼주머니에 도토리를 가득 담아 숨겨 두는 동물은?", "다람쥐", listOf("두더지", "오소리", "너구리"), "등에 갈색 줄무늬가 있고 나무를 아주 잘 타요!"),
        AnimalQuestionTemplate(2, 2, "꼬리에 화려한 눈 모양 깃털을 활짝 펼치는 새는?", "공작", listOf("까치", "갈매기", "제비"), "수컷이 깃털을 부채처럼 펼쳐 멋지게 뽐내요!"),

        // ===== 3학년 (11문제, 난이도 상향: 서식지·식성·이동 능력) =====
        AnimalQuestionTemplate(3, 3, "지구에서 가장 빨리 달리는 육지 동물은?", "치타", listOf("호랑이", "말", "사자"), "시속 100km 넘게 달릴 수 있는 점박이 고양이과 동물이에요!"),
        AnimalQuestionTemplate(3, 3, "사막에서 물 없이도 오래 버틸 수 있고 등에 혹이 있는 동물은?", "낙타", listOf("라마", "야크", "당나귀"), "등의 혹 속에 지방을 저장해 두어 사막 여행에 강해요!"),
        AnimalQuestionTemplate(3, 3, "유칼립투스 나뭇잎을 먹고 하루 대부분을 잠으로 보내는 동물은?", "코알라", listOf("판다", "수달", "미어캣"), "호주의 나무 위에서 매달려 지내는 회색 유대류예요!"),
        AnimalQuestionTemplate(3, 3, "봄에 우리나라로 날아와 처마 밑에 둥지를 짓는 여름 철새는?", "제비", listOf("펭귄", "타조", "공작"), "흥부와 놀부 이야기에도 나오는 날렵한 새예요!"),
        AnimalQuestionTemplate(3, 3, "풀과 고기를 모두 먹는 '잡식성' 동물에 해당하는 것은?", "곰·멧돼지", listOf("사자·치타", "기린·얼룩말", "코알라·판다"), "열매·풀뿐만 아니라 물고기나 작은 동물도 함께 먹어요!"),
        AnimalQuestionTemplate(3, 3, "날지는 못하지만 지구에서 가장 큰 알을 낳고 빨리 뛰는 새는?", "타조", listOf("독수리", "황새", "펠리컨"), "아프리카 초원에서 시속 70km로 달릴 수 있는 거대한 새예요!"),
        AnimalQuestionTemplate(3, 3, "앞니로 나무를 갉아 강에 튼튼한 댐을 짓는 동물은?", "비버", listOf("수달", "오소리", "두더지"), "넓적한 꼬리로 물을 치며 신호를 보내는 건축가 동물이에요!"),
        AnimalQuestionTemplate(3, 3, "북극에 살며 추위를 견디기 위해 투명한 털과 두꺼운 지방을 가진 동물은?", "북극곰", listOf("황제펭귄", "반달가슴곰", "사막여우"), "남극에는 펭귄, 북극에는 이 하얀 곰이 살아요!"),
        AnimalQuestionTemplate(3, 3, "사막의 뜨거운 열기를 식히기 위해 몸집에 비해 귀가 아주 큰 여우는?", "사막여우(페넥여우)", listOf("북극여우", "붉은여우", "코요테"), "큰 귀로 열을 밖으로 내보내고 모래 속 먹이 소리도 잘 들어요!"),
        AnimalQuestionTemplate(3, 3, "겨울에 우리나라로 날아와 논이나 강가에서 지내는 겨울 철새는?", "청둥오리·두루미", listOf("제비", "뻐꾸기", "꾀꼬리"), "추운 북쪽에서 먹이를 찾아 우리나라로 내려오는 새들이에요!"),
        AnimalQuestionTemplate(3, 3, "바다 위에서 배를 하늘로 향하고 누워 돌로 조개를 깨 먹는 동물은?", "해달", listOf("물범", "바다코끼리", "펭귄"), "도구(돌)를 사용해 먹이를 먹는 아주 영리한 바다 족제비과예요!"),

        // ===== 4학년 (11문제, 난이도 상향: 생태·적응·보호색·공생) =====
        AnimalQuestionTemplate(4, 4, "주변 환경에 따라 몸의 색깔을 자유롭게 바꾸는 파충류는?", "카멜레온", listOf("악어", "이구아나", "거북이"), "위장술의 달인으로, 눈을 따로따로 움직일 수도 있어요!"),
        AnimalQuestionTemplate(4, 4, "바다에 살지만 물고기가 아니라 폐로 숨 쉬는 포유류는?", "고래", listOf("상어", "참치", "고등어"), "숨을 쉬기 위해 가끔 수면 위로 올라와 물을 뿜어요!"),
        AnimalQuestionTemplate(4, 4, "밤에 활동하며 초음파로 장애물을 피하는 날아다니는 포유류는?", "박쥐", listOf("부엉이", "올빼미", "까마귀"), "동굴 천장에 거꾸로 매달려 잠을 자요!"),
        AnimalQuestionTemplate(4, 4, "무리 지어 살며 보초를 설 때 뒷다리로 꼿꼿이 서는 사막 동물은?", "미어캣", listOf("사막여우", "하이에나", "몽구스"), "눈 주위가 까맣고 햇볕을 쬐는 모습이 아주 귀여워요!"),
        AnimalQuestionTemplate(4, 4, "말미잘의 독 촉수 사이에서 서로 도우며 공생하는 물고기는?", "흰동가리(니모)", listOf("상어", "복어", "고등어"), "말미잘은 집을 제공하고 흰동가리는 먹이를 유인해 줘요!"),
        AnimalQuestionTemplate(4, 4, "악어의 입속에 들어가 이빨 사이 찌꺼기를 먹어주는 공생 새는?", "악어새", listOf("독수리", "갈매기", "까마귀"), "악어는 이빨이 깨끗해지고 새는 먹이를 얻는 상리 공생이에요!"),
        AnimalQuestionTemplate(4, 4, "나뭇가지나 나뭇잎과 똑같이 생겨 천적을 속이는 곤충의 생존 전략은?", "의태(보호색)", listOf("동면", "회귀", "발효"), "대벌레나 나뭇잎벌레가 주변 물체를 흉내 내는 전략이에요!"),
        AnimalQuestionTemplate(4, 4, "연어처럼 바다에서 자라다가 알을 낳을 때 태어난 강으로 돌아오는 성질은?", "회귀 본능", listOf("겨울잠", "탈바꿈", "반향정위"), "냄새를 기억해 수천 km를 헤엄쳐 고향 강으로 돌아와요!"),
        AnimalQuestionTemplate(4, 4, "위험을 느끼면 꼬리를 스스로 끊고 도망친 뒤 다시 자라게 하는 동물은?", "도마뱀", listOf("개구리", "두꺼비", "고슴도치"), "끊어진 꼬리가 꿈틀거리는 동안 재빨리 몸을 숨겨요!"),
        AnimalQuestionTemplate(4, 4, "주변 온도에 따라 체온이 변하는 '변온동물'에 해당하는 것은?", "뱀·개구리", listOf("강아지·고양이", "참새·독수리", "고래·돌고래"), "포유류와 조류는 체온이 일정하고, 파충류·양서류·어류는 변온동물이에요!"),
        AnimalQuestionTemplate(4, 4, "아프리카 초원에서 사자가 먹고 남긴 사체까지 치우는 청소부 동물은?", "하이에나·독수리", listOf("기린", "얼룩말", "코끼리"), "생태계에서 동물의 사체를 정리해 병이 퍼지지 않게 해요!"),

        // ===== 5학년 (11문제, 난이도 상향: 척추동물 분류·특수 생리) =====
        AnimalQuestionTemplate(5, 5, "지구 역사상 가장 몸집이 큰 현존하는 동물은?", "대왕고래", listOf("아프리카코끼리", "백상아리", "향유고래"), "길이가 30m에 달하는 바다의 거대한 포유류예요!"),
        AnimalQuestionTemplate(5, 5, "심장이 3개이고 파란 피를 가진 똑똑한 해양 무척추동물은?", "문어", listOf("불가사리", "해파리", "가재"), "다리가 8개이고 먹물을 뿜어 적을 따돌려요!"),
        AnimalQuestionTemplate(5, 5, "새 중에서 유일하게 제자리 비행과 뒤로 날기가 모두 가능한 새는?", "벌새", listOf("제비", "매", "갈매기"), "날개를 1초에 수십 번 파닥이며 꽃의 꿀을 빨아 먹어요!"),
        AnimalQuestionTemplate(5, 5, "물속에서는 아가미로, 육지에서는 폐와 피부로 숨 쉬는 양서류는?", "개구리", listOf("도마뱀", "뱀", "악어"), "올챙이 시절엔 물속에 살다가 어른이 되면 땅에서도 살아요!"),
        AnimalQuestionTemplate(5, 5, "등뼈가 없는 '무척추동물'로만 짝지어진 것은?", "오징어·나비·지렁이", listOf("개구리·뱀·참새", "상어·고래·거북이", "박쥐·두더지·수달"), "곤충·연체동물·갑각류는 몸속에 등뼈(척추)가 없어요!"),
        AnimalQuestionTemplate(5, 5, "돌고래와 박쥐가 소리를 쏘고 되돌아오는 메아리로 물체를 파악하는 능력은?", "반향정위(에코로케이션)", listOf("광합성", "증산 작용", "삼투압"), "어두운 밤이나 깊은 바다에서도 정확히 먹이를 찾을 수 있어요!"),
        AnimalQuestionTemplate(5, 5, "거미가 곤충이 아닌 가장 결정적인 신체적 차이는?", "다리가 8개이고 몸이 2부분", listOf("날개가 있어서", "알을 낳지 않아서", "물속에서만 살아서"), "곤충은 다리 6개(머리·가슴·배), 거미는 다리 8개(머리가슴·배)예요!"),
        AnimalQuestionTemplate(5, 5, "세계에서 가장 멀리(북극~남극 왕복 7만 km) 이동하는 철새는?", "북극제비갈매기", listOf("참새", "황제펭귄", "까마귀"), "평생 달까지 왕복할 거리를 날아다니는 비행 챔피언이에요!"),
        AnimalQuestionTemplate(5, 5, "수컷이 배의 육아낭에 알을 품어 새끼를 낳아 기르는 신기한 물고기는?", "해마", listOf("복어", "갈치", "참치"), "말 머리를 닮은 작은 바다 물고기로 수컷이 출산해요!"),
        AnimalQuestionTemplate(5, 5, "심장이 2심방 2심실로 나뉘어 체온을 일정하게 유지하는 동물 무리는?", "포유류와 조류", listOf("어류와 양서류", "곤충과 거미", "갑각류와 연체동물"), "항온동물인 포유류와 새는 산소를 효율적으로 운반해요!"),
        AnimalQuestionTemplate(5, 5, "피부에 독샘이 없고 단단한 비늘로 덮여 건조한 땅에서도 잘 사는 분류는?", "파충류", listOf("양서류", "어류", "극피동물"), "뱀·도마뱀·악어·거북이가 여기에 속해요!"),

        // ===== 6학년 (11문제, 난이도 상향: 희귀 동물·진화·생물다양성·천연기념물) =====
        AnimalQuestionTemplate(6, 6, "포유류이면서도 알을 낳아 번식하는 호주의 신기한 단공류 동물은?", "오리너구리", listOf("수달", "비버", "코알라"), "오리 같은 부리와 비버 같은 꼬리를 함께 가지고 있어요!"),
        AnimalQuestionTemplate(6, 6, "우리나라 천연기념물로 가슴에 하얀 V자 무늬가 있는 멸종위기 곰은?", "반달가슴곰", listOf("북극곰", "그리즐리베어", "안경곰"), "지리산에서 복원 사업을 통해 보호하고 있는 우리나라 곰이에요!"),
        AnimalQuestionTemplate(6, 6, "날개가 퇴화해 날지 못하지만 후각이 매우 발달한 뉴질랜드의 국조는?", "키위새", listOf("펭귄", "홍학", "앵무새"), "부리 끝에 콧구멍이 있어 땅속 벌레 냄새를 잘 맡아요!"),
        AnimalQuestionTemplate(6, 6, "단단한 경골 대신 부드러운 연골로 뼈대가 이루어진 어류는?", "상어·가오리", listOf("고등어·참치", "연어·송어", "잉어·붕어"), "부레가 없어 가라앉지 않으려고 계속 헤엄쳐야 하는 종이 많아요!"),
        AnimalQuestionTemplate(6, 6, "우리나라 갯벌과 하천에 살며 멸종위기 1급으로 보호받는 족제비과 동물은?", "수달", listOf("너구리", "고라니", "청설모"), "하천 생태계가 건강한지 알려주는 '지표종' 천연기념물이에요!"),
        AnimalQuestionTemplate(6, 6, "갈라파고스 제도의 핀치새 부리 모양이 섬마다 다른 이유를 설명하는 개념은?", "자연선택(적응 진화)", listOf("인위적 교배", "겨울잠", "반사 작용"), "먹이(씨앗·곤충 등) 환경에 유리한 부리를 가진 개체가 살아남았어요!"),
        AnimalQuestionTemplate(6, 6, "햇빛이 닿지 않는 심해에서 먹이를 유인하기 위해 스스로 빛을 내는 현상은?", "생물 발광", listOf("광합성", "전도 현상", "응결 현상"), "초롱아귀나 심해 해파리가 몸에서 푸른빛을 내는 원리예요!"),
        AnimalQuestionTemplate(6, 6, "아프리카 대륙에 살며 포유류 중 가장 높은 혈압을 가진 동물은?", "기린", listOf("코끼리", "하마", "사자"), "심장에서 2m 이상 위에 있는 머리까지 혈액을 끌어올려야 해서예요!"),
        AnimalQuestionTemplate(6, 6, "나무늘보가 천적의 눈을 피하고 에너지를 아끼기 위해 택한 생존 전략은?", "극도로 느린 움직임과 낮은 대사량", listOf("독침 발사", "초고속 달리기", "땅굴 파기"), "털에 초록 이끼가 자라 나뭇잎과 섞여 보이는 효과도 있어요!"),
        AnimalQuestionTemplate(6, 6, "기후 변화로 빙하가 녹으면서 가장 직접적인 서식지 위협을 받는 동물은?", "북극곰·바다표범", listOf("낙타·전갈", "사자·얼룩말", "코알라·캥거루"), "바다 얼음 위에서 사냥하고 쉬어야 하는데 빙하가 줄어들고 있어요!"),
        AnimalQuestionTemplate(6, 6, "독특한 비늘 갑옷을 가져 위험할 때 공처럼 말며, 밀렵으로 멸종위기에 놓인 포유류는?", "천산갑", listOf("아르마딜로", "고슴도치", "두더지"), "유일하게 단단한 케라틴 비늘로 덮인 포유류로 보호가 시급해요!")
    )

    fun generate(grade: Int): MathProblem {
        val safeGrade = grade.coerceIn(1, 6)
        val exact = questionBank.filter { safeGrade in it.minGrade..it.maxGrade }
        val pool = if (exact.isNotEmpty()) exact else questionBank
        val picked = pool[random.nextInt(pool.size)]
        val choices = (picked.distractors + picked.correct).shuffled(random)
        return MathProblem(
            grade = safeGrade,
            topic = MathTopic.ANIMAL_QUIZ,
            question = picked.question,
            choices = choices,
            correctAnswer = picked.correct,
            hint = picked.hint
        )
    }
}
