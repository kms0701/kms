package com.mathmonsterrpg.app.engine

import com.mathmonsterrpg.app.model.MathProblem
import com.mathmonsterrpg.app.model.MathTopic
import kotlin.random.Random

private data class EnglishQuestionTemplate(
    val minGrade: Int,
    val maxGrade: Int,
    val topic: MathTopic,
    val question: String,
    val correct: String,
    val distractors: List<String>,
    val hint: String
)

class EnglishProblemGenerator(
    private val random: Random = Random.Default
) {
    private val questionBank: List<EnglishQuestionTemplate> = listOf(
        // ===== 1학년 (초기 파닉스·동물·색깔·인사) =====
        EnglishQuestionTemplate(1, 1, MathTopic.ENGLISH_VOCAB, "'Apple'은 무슨 뜻일까요?", "사과", listOf("바나나", "포도", "딸기"), "빨갛고 아삭아삭 맛있는 과일이에요!"),
        EnglishQuestionTemplate(1, 1, MathTopic.ENGLISH_VOCAB, "'고양이'를 영어로 하면?", "Cat", listOf("Dog", "Pig", "Bird"), "야옹~ 하고 우는 귀여운 동물이에요! (C로 시작)"),
        EnglishQuestionTemplate(1, 1, MathTopic.ENGLISH_VOCAB, "'강아지'를 영어로 하면?", "Dog", listOf("Cat", "Fox", "Cow"), "멍멍! 꼬리를 흔드는 친구예요! (D로 시작)"),
        EnglishQuestionTemplate(1, 1, MathTopic.ENGLISH_VOCAB, "'Blue'는 무슨 색일까요?", "파란색", listOf("빨간색", "노란색", "초록색"), "맑은 하늘과 바다의 색깔이에요!"),
        EnglishQuestionTemplate(1, 1, MathTopic.ENGLISH_EXPR, "'Hello'는 언제 쓰는 인사일까요?", "안녕!", listOf("고마워", "미안해", "잘 자"), "친구를 만났을 때 반갑게 건네는 인사예요!"),

        // ===== 2학년 (일상 단어 & 기본 표현) =====
        EnglishQuestionTemplate(2, 2, MathTopic.ENGLISH_VOCAB, "'Book'은 무슨 뜻일까요?", "책", listOf("연필", "가방", "지우개"), "도서관에 아주 많이 꽂혀 있는 것이에요!"),
        EnglishQuestionTemplate(2, 2, MathTopic.ENGLISH_VOCAB, "'Rabbit'은 어떤 동물일까요?", "토끼", listOf("사자", "곰", "원숭이"), "귀가 길고 깡총깡총 뛰어다니는 동물이에요!"),
        EnglishQuestionTemplate(2, 2, MathTopic.ENGLISH_EXPR, "'Thank you'의 뜻은?", "고마워요", listOf("배고파요", "안녕히 가세요", "축하해요"), "친구가 도와주었을 때 하는 말이에요!"),
        EnglishQuestionTemplate(2, 2, MathTopic.ENGLISH_VOCAB, "'Happy'는 어떤 기분일까요?", "행복한", listOf("슬픈", "화난", "졸린"), "생일 선물을 받았을 때처럼 기분 좋을 때 써요!"),
        EnglishQuestionTemplate(2, 2, MathTopic.ENGLISH_EXPR, "'Good morning'은 언제 하는 인사일까요?", "아침 인사", listOf("밤 인사", "사과할 때", "축하할 때"), "해가 뜨는 아침에 만났을 때 하는 인사예요!"),

        // ===== 3학년 (정규 초등 영어 시작: 학교·학용품·기본 회화) =====
        EnglishQuestionTemplate(3, 3, MathTopic.ENGLISH_VOCAB, "'School'은 무슨 뜻일까요?", "학교", listOf("병원", "공원", "시장"), "매일 아침 친구들과 공부하러 가는 곳이에요!"),
        EnglishQuestionTemplate(3, 3, MathTopic.ENGLISH_EXPR, "'How are you?'에 알맞은 대답은?", "I'm fine, thank you.", listOf("It's a pencil.", "Yes, I can.", "It's 3 o'clock."), "기분이 어떤지 물어보는 인사예요!"),
        EnglishQuestionTemplate(3, 3, MathTopic.ENGLISH_VOCAB, "'Teacher'는 누구를 뜻할까요?", "선생님", listOf("의사", "요리사", "소방관"), "학교에서 우리를 가르쳐 주시는 분이에요!"),
        EnglishQuestionTemplate(3, 3, MathTopic.ENGLISH_EXPR, "'What's this?'는 무엇을 묻는 말일까요?", "이것은 무엇인가요?", listOf("몇 살인가요?", "어디 가나요?", "누구인가요?"), "가까이 있는 물건이 무엇인지 물어볼 때 써요!"),
        EnglishQuestionTemplate(3, 3, MathTopic.ENGLISH_VOCAB, "'Pencil'은 무슨 뜻일까요?", "연필", listOf("책상", "의자", "공책"), "글씨를 쓰고 그림을 그리는 학용품이에요!"),

        // ===== 4학년 (요일·시간·장소·계절·형용사) =====
        EnglishQuestionTemplate(4, 4, MathTopic.ENGLISH_VOCAB, "'수요일'을 영어로 하면?", "Wednesday", listOf("Monday", "Friday", "Sunday"), "월(Mon)-화(Tue) 다음 세 번째 요일이에요!"),
        EnglishQuestionTemplate(4, 4, MathTopic.ENGLISH_VOCAB, "'Library'는 어떤 장소일까요?", "도서관", listOf("식당", "우체국", "은행"), "조용히 책을 읽고 빌릴 수 있는 곳이에요!"),
        EnglishQuestionTemplate(4, 4, MathTopic.ENGLISH_VOCAB, "'Delicious'의 뜻은?", "맛있는", listOf("시끄러운", "무거운", "차가운"), "음식이 정말 꿀맛일 때 쓰는 단어예요!"),
        EnglishQuestionTemplate(4, 4, MathTopic.ENGLISH_EXPR, "'What time is it?'은 무엇을 묻는 말일까요?", "지금 몇 시예요?", listOf("이름이 뭐예요?", "어디에 살아요?", "날씨가 어때요?"), "시계를 보고 시간을 물어볼 때 써요!"),
        EnglishQuestionTemplate(4, 4, MathTopic.ENGLISH_VOCAB, "'Winter'는 어느 계절일까요?", "겨울", listOf("봄", "여름", "가을"), "하얀 눈이 내리고 추운 계절이에요!"),

        // ===== 5학년 (3인칭 단수·위치 묻기·필수 어휘) =====
        EnglishQuestionTemplate(5, 5, MathTopic.ENGLISH_EXPR, "빈칸에 알맞은 말: 'She ___ to school every day.'", "goes", listOf("go", "going", "went"), "주어가 She(3인칭 단수)이고 매일 반복되는 일이에요!"),
        EnglishQuestionTemplate(5, 5, MathTopic.ENGLISH_EXPR, "'Where is the museum?'의 뜻은?", "박물관은 어디에 있나요?", listOf("박물관은 언제 열어요?", "박물관이 재미있나요?", "박물관에 누가 있나요?"), "Where는 '어디에' 장소를 물을 때 써요!"),
        EnglishQuestionTemplate(5, 5, MathTopic.ENGLISH_VOCAB, "'Important'의 뜻은?", "중요한", listOf("위험한", "심심한", "어려운"), "꼭 기억해야 할 만큼 가치 있다는 뜻이에요!"),
        EnglishQuestionTemplate(5, 5, MathTopic.ENGLISH_VOCAB, "'Different'의 반대말은?", "Same", listOf("Fast", "Tall", "Easy"), "Different는 '다른', 반대말은 '같은'이에요!"),
        EnglishQuestionTemplate(5, 5, MathTopic.ENGLISH_EXPR, "'Excuse me'는 언제 사용할까요?", "실례합니다", listOf("천만에요", "잘 먹겠습니다", "생일 축하해"), "길을 묻거나 양해를 구할 때 정중하게 써요!"),

        // ===== 6학년 (과거·비교급·미래·환경 어휘) =====
        EnglishQuestionTemplate(6, 6, MathTopic.ENGLISH_EXPR, "빈칸에 알맞은 말: 'I ___ soccer yesterday.'", "played", listOf("play", "plays", "playing"), "yesterday(어제)는 과거를 나타내는 말이에요!"),
        EnglishQuestionTemplate(6, 6, MathTopic.ENGLISH_EXPR, "빈칸에 알맞은 말: 'Tom is ___ than Minho.'", "taller", listOf("tall", "tallest", "talls"), "than(~보다)이 있으면 비교급(-er)을 써요!"),
        EnglishQuestionTemplate(6, 6, MathTopic.ENGLISH_VOCAB, "'Environment'의 뜻은?", "환경", listOf("발명", "축제", "운동"), "지구를 지키기 위해 보호해야 하는 자연과 주변이에요!"),
        EnglishQuestionTemplate(6, 6, MathTopic.ENGLISH_VOCAB, "'Future'는 무슨 뜻일까요?", "미래", listOf("과거", "비밀", "약속"), "앞으로 다가올 시간이나 장래 희망을 말할 때 써요!"),
        EnglishQuestionTemplate(6, 6, MathTopic.ENGLISH_EXPR, "빈칸에 알맞은 말: 'We ___ visit Busan tomorrow.'", "will", listOf("did", "was", "were"), "tomorrow(내일)는 미래를 나타내므로 조동사 will을 써요!")
    )

    fun generate(grade: Int): MathProblem {
        val safeGrade = grade.coerceIn(1, 6)
        val exact = questionBank.filter { safeGrade in it.minGrade..it.maxGrade }
        val pool = if (exact.isNotEmpty()) exact else questionBank
        val picked = pool[random.nextInt(pool.size)]
        val choices = (picked.distractors + picked.correct).shuffled(random)
        return MathProblem(
            grade = safeGrade,
            topic = picked.topic,
            question = picked.question,
            choices = choices,
            correctAnswer = picked.correct,
            hint = picked.hint
        )
    }
}
