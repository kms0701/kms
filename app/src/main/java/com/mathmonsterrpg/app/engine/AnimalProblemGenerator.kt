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
        // ===== 1학년 (친숙한 동물 생김새) =====
        AnimalQuestionTemplate(1, 1, "목이 아주 길어서 높은 나무의 잎을 먹는 동물은?", "기린", listOf("하마", "코끼리", "펭귄"), "노란 바탕에 갈색 무늬가 있고 키가 가장 커요!"),
        AnimalQuestionTemplate(1, 1, "대나무를 가장 좋아하고 흑백 무늬가 있는 곰은?", "판다", listOf("북극곰", "코알라", "너구리"), "눈 주위가 까맣고 중국에 사는 귀여운 곰이에요!"),
        AnimalQuestionTemplate(1, 1, "긴 코로 물을 뿜고 커다란 귀를 가진 육지 최대 동물은?", "코끼리", listOf("사슴", "호랑이", "다람쥐"), "코가 손처럼 길어서 먹이를 집어 먹을 수 있어요!"),
        AnimalQuestionTemplate(1, 1, "등에 단단한 껍질이 있고 느릿느릿 걷는 동물은?", "거북이", listOf("토끼", "치타", "돌고래"), "위험할 때 머리와 다리를 등껍질 속으로 쏙 숨겨요!"),

        // ===== 2학년 (동물 특징과 생활) =====
        AnimalQuestionTemplate(2, 2, "배에 아기 주머니가 있어서 아기를 넣고 다니는 동물은?", "캥거루", listOf("얼룩말", "사자", "여우"), "호주에 살며 두 뒷다리로 펄쩍펄쩍 뛰어요!"),
        AnimalQuestionTemplate(2, 2, "날개는 있지만 날지 못하고 남극에서 수영을 잘하는 새는?", "펭귄", listOf("독수리", "참새", "비둘기"), "얼음 위를 뒤뚱뒤뚱 걸어 다니는 귀여운 새예요!"),
        AnimalQuestionTemplate(2, 2, "겨울이 오면 굴속에 들어가 봄까지 쿨쿨 겨울잠을 자는 동물은?", "곰", listOf("기린", "얼룩말", "낙타"), "가을에 도토리와 연어를 많이 먹고 겨울잠을 자요!"),
        AnimalQuestionTemplate(2, 2, "밤에 잘 보고 고개를 빙글빙글 잘 돌리는 새는?", "부엉이", listOf("병아리", "오리", "타조"), "큰 눈으로 밤하늘을 보며 '부엉부엉' 울어요!"),

        // ===== 3학년 (서식지와 이동 능력) =====
        AnimalQuestionTemplate(3, 3, "지구에서 가장 빨리 달리는 육지 동물은?", "치타", listOf("호랑이", "말", "사자"), "시속 100km 넘게 달릴 수 있는 점박이 고양이과 동물이에요!"),
        AnimalQuestionTemplate(3, 3, "사막에서 물 없이도 오래 버틸 수 있고 등에 혹이 있는 동물은?", "낙타", listOf("라마", "야크", "당나귀"), "등의 혹 속에 지방을 저장해 두어 사막 여행에 강해요!"),
        AnimalQuestionTemplate(3, 3, "유칼립투스 나뭇잎을 먹고 하루 대부분을 잠으로 보내는 동물은?", "코알라", listOf("판다", "수달", "미어캣"), "호주의 나무 위에서 매달려 지내는 회색 유대류예요!"),
        AnimalQuestionTemplate(3, 3, "봄에 우리나라로 날아와 처마 밑에 둥지를 짓는 여름 철새는?", "제비", listOf("펭귄", "타조", "공작"), "흥부와 놀부 이야기에도 나오는 날렵한 새예요!"),

        // ===== 4학년 (동물 생태와 적응) =====
        AnimalQuestionTemplate(4, 4, "주변 환경에 따라 몸의 색깔을 자유롭게 바꾸는 파충류는?", "카멜레온", listOf("악어", "이구아나", "거북이"), "위장술의 달인으로, 눈을 따로따로 움직일 수도 있어요!"),
        AnimalQuestionTemplate(4, 4, "바다에 살지만 물고기가 아니라 폐로 숨 쉬는 포유류는?", "고래", listOf("상어", "참치", "고등어"), "숨을 쉬기 위해 가끔 수면 위로 올라와 물을 뿜어요!"),
        AnimalQuestionTemplate(4, 4, "밤에 활동하며 초음파로 장애물을 피하는 날아다니는 포유류는?", "박쥐", listOf("부엉이", "올빼미", "까마귀"), "동굴 천장에 거꾸로 매달려 잠을 자요!"),
        AnimalQuestionTemplate(4, 4, "무리 지어 살며 보초를 설 때 뒷다리로 꼿꼿이 서는 사막 동물은?", "미어캣", listOf("사막여우", "하이에나", "몽구스"), "눈 주위가 까맣고 햇볕을 쬐는 모습이 아주 귀여워요!"),

        // ===== 5학년 (동물 분류와 특수 생리) =====
        AnimalQuestionTemplate(5, 5, "지구 역사상 가장 몸집이 큰 현존하는 동물은?", "대왕고래", listOf("아프리카코끼리", "백상아리", "향유고래"), "길이가 30m에 달하는 바다의 거대한 포유류예요!"),
        AnimalQuestionTemplate(5, 5, "심장이 3개이고 파란 피를 가진 똑똑한 해양 무척추동물은?", "문어", listOf("불가사리", "해파리", "가재"), "다리가 8개이고 먹물을 뿜어 적을 따돌려요!"),
        AnimalQuestionTemplate(5, 5, "새 중에서 유일하게 제자리 비행과 뒤로 날기가 모두 가능한 새는?", "벌새", listOf("제비", "매", "갈매기"), "날개를 1초에 수십 번 파닥이며 꽃의 꿀을 빨아 먹어요!"),
        AnimalQuestionTemplate(5, 5, "물속에서는 아가미로, 육지에서는 폐와 피부로 숨 쉬는 양서류는?", "개구리", listOf("도마뱀", "뱀", "악어"), "올챙이 시절엔 물속에 살다가 어른이 되면 땅에서도 살아요!"),

        // ===== 6학년 (희귀 동물·진화·천연기념물) =====
        AnimalQuestionTemplate(6, 6, "포유류이면서도 알을 낳아 번식하는 호주의 신기한 동물은?", "오리너구리", listOf("수달", "비버", "코알라"), "오리 같은 부리와 비버 같은 꼬리를 함께 가지고 있어요!"),
        AnimalQuestionTemplate(6, 6, "우리나라의 천연기념물로, 가슴에 하얀 V자 무늬가 있는 곰은?", "반달가슴곰", listOf("북극곰", "그리즐리베어", "안경곰"), "지리산에서 복원 사업을 통해 보호하고 있는 우리나라 곰이에요!"),
        AnimalQuestionTemplate(6, 6, "아기 때는 물속에 살지만 어른이 되어도 깃털과 날개가 없는 뉴질랜드 새는?", "키위새", listOf("펭귄", "홍학", "앵무새"), "과일 이름과 똑같은 이름을 가진 뉴질랜드의 국조예요!"),
        AnimalQuestionTemplate(6, 6, "바다의 '우유'라 불릴 만큼 생태계에 중요하며, 뼈가 연골로만 이루어진 어류는?", "상어", listOf("고등어", "연어", "참치"), "단단한 뼈 대신 부드러운 연골로 되어 있는 바다의 포식자예요!")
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
