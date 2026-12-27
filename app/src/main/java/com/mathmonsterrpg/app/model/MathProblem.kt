package com.mathmonsterrpg.app.model

enum class MathTopic(val displayName: String) {
    ADDITION("덧셈"),
    SUBTRACTION("뺄셈"),
    MULTIPLICATION("곱셈"),
    DIVISION("나눗셈"),
    MIXED("혼합 계산"),
    DECIMALS("소수"),
    FACTORS_MULTIPLES("약수와 배수"),
    RATIO_PERCENT("비와 백분율"),
    EQUATION("방정식"),
    SCIENCE_LIFE("과학: 생명"),
    SCIENCE_MATTER("과학: 물질"),
    SCIENCE_ENERGY("과학: 에너지"),
    SCIENCE_EARTH("과학: 지구와 우주"),
    ENGLISH_VOCAB("영어: 단어"),
    ENGLISH_EXPR("영어: 표현"),
    HANJA_READING("한자: 훈과 음"),
    HANJA_IDIOM("한자: 사자성어"),
    ANIMAL_QUIZ("동물 상식"),
    CAPITAL_QUIZ("세계의 수도"),
    HISTORY_EVENT("역사: 사건·문화"),
    HISTORY_FIGURE("역사: 위인·인물"),
    KOREAN_SPELLING("국어: 맞춤법·어휘"),
    KOREAN_PROVERB("국어: 속담·관용구"),
    WORD_PROBLEM("수학: 서술형"),
    CLOCK_TIME("수학: 시계와 시간"),
    GEOMETRY("수학: 도형"),
    IDIOM_QUIZ("사자성어"),
    PROVERB_QUIZ("우리말 속담"),
    SOCIAL_GEOGRAPHY("사회: 지리·지도"),
    SOCIAL_CIVICS("사회: 민주주의·법"),
    SOCIAL_ECONOMY("사회: 경제·생활"),
    MUSIC_QUIZ("음악: 리듬·악기·국악"),
    ART_QUIZ("미술: 색채·명화·조형"),
    ETHICS_QUIZ("도덕: 예절·인권·시민"),
    TECH_CODING("실과: 코딩·AI·생활안전")
}

data class MathProblem(
    val grade: Int,
    val topic: MathTopic,
    val question: String,
    val choices: List<String>,
    val correctAnswer: String,
    val hint: String
)
