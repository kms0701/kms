package com.mathmonsterrpg.app.engine

import com.mathmonsterrpg.app.model.MathProblem
import com.mathmonsterrpg.app.model.MathTopic
import kotlin.random.Random

private data class HanjaQuestionTemplate(
    val minGrade: Int,
    val maxGrade: Int,
    val topic: MathTopic,
    val question: String,
    val correct: String,
    val distractors: List<String>,
    val hint: String
)

class HanjaProblemGenerator(
    private val random: Random = Random.Default
) {
    private val questionBank: List<HanjaQuestionTemplate> = listOf(
        // ===== 1~2학년 (8급 기초 한자: 숫자, 자연, 요일) =====
        HanjaQuestionTemplate(1, 2, MathTopic.HANJA_READING, "한자 '山'의 훈(뜻)과 음(소리)은?", "뫼 산", listOf("물 수", "불 화", "나무 목"), "산봉우리 세 개가 우뚝 솟아 있는 모양을 본뜬 글자예요!"),
        HanjaQuestionTemplate(1, 2, MathTopic.HANJA_READING, "한자 '水'의 훈과 음은?", "물 수", listOf("불 화", "흙 토", "달 월"), "시냇물이 졸졸 흘러가는 모습을 본뜬 글자예요!"),
        HanjaQuestionTemplate(1, 2, MathTopic.HANJA_READING, "한자 '火'의 훈과 음은?", "불 화", listOf("물 수", "날 일", "나무 목"), "활활 타오르는 모닥불 모양을 닮았어요!"),
        HanjaQuestionTemplate(1, 2, MathTopic.HANJA_READING, "한자 '木'의 훈과 음은?", "나무 목", listOf("쇠 금", "흙 토", "사람 인"), "나무의 기둥과 가지, 뿌리 모양을 본뜬 글자예요!"),
        HanjaQuestionTemplate(1, 2, MathTopic.HANJA_READING, "한자 '日'의 훈과 음은?", "날 일", listOf("달 월", "별 성", "하늘 천"), "동그란 태양을 네모나게 그려 만든 글자예요!"),
        HanjaQuestionTemplate(1, 2, MathTopic.HANJA_READING, "한자 '月'의 훈과 음은?", "달 월", listOf("날 일", "불 화", "물 수"), "밤하늘에 뜬 초승달 모양을 본뜬 글자예요!"),
        HanjaQuestionTemplate(1, 2, MathTopic.HANJA_READING, "한자 '大'의 훈과 음은?", "큰 대", listOf("작을 소", "가운데 중", "사람 인"), "사람이 두 팔과 다리를 크게 벌리고 서 있는 모습이에요!"),
        HanjaQuestionTemplate(1, 2, MathTopic.HANJA_READING, "한자 '人'의 훈과 음은?", "사람 인", listOf("클 대", "들 입", "아이 아"), "두 다리로 서서 걷는 사람의 옆모습을 본뜬 글자예요!"),

        // ===== 3~4학년 (7~6급 한자: 학교, 방위, 가족, 자연) =====
        HanjaQuestionTemplate(3, 4, MathTopic.HANJA_READING, "한자 '學'의 훈과 음은?", "배울 학", listOf("가르칠 교", "글 문", "책 책"), "학교(學校)의 첫 글자로, 공부하고 배운다는 뜻이에요!"),
        HanjaQuestionTemplate(3, 4, MathTopic.HANJA_READING, "한자 '春'의 훈과 음은?", "봄 춘", listOf("여름 하", "가을 추", "겨울 동"), "따뜻한 햇살 아래 새싹이 돋아나는 계절이에요!"),
        HanjaQuestionTemplate(3, 4, MathTopic.HANJA_READING, "한자 '東'의 훈과 음은?", "동녘 동", listOf("서녘 서", "남녘 남", "북녘 북"), "나무(木) 사이로 해(日)가 떠오르는 방향이에요!"),
        HanjaQuestionTemplate(3, 4, MathTopic.HANJA_READING, "한자 '心'의 훈과 음은?", "마음 심", listOf("몸 신", "손 수", "눈 목"), "두근두근 뛰는 심장과 마음을 뜻하는 글자예요!"),
        HanjaQuestionTemplate(3, 4, MathTopic.HANJA_READING, "한자 '花'의 훈과 음은?", "꽃 화", listOf("풀 초", "숲 림", "잎 엽"), "윗부분에 풀(艹)이 있고 예쁘게 피어나는 것이에요!"),
        HanjaQuestionTemplate(3, 4, MathTopic.HANJA_IDIOM, "'일석이조(一石二鳥)'의 뜻은?", "한 가지 일로 두 가지 이익을 얻음", listOf("매우 빠르게 달림", "친구를 도와줌", "매일 아침 일찍 일어남"), "돌(石) 하나로 새(鳥) 두 마리를 잡는다는 뜻이에요!"),

        // ===== 5~6학년 (5~4급 한자 & 사자성어) =====
        HanjaQuestionTemplate(5, 6, MathTopic.HANJA_READING, "한자 '力'의 훈과 음은?", "힘 력", listOf("칼 도", "마음 심", "빛 광"), "노력(努力), 체력(體力)에 쓰이는 글자예요!"),
        HanjaQuestionTemplate(5, 6, MathTopic.HANJA_READING, "한자 '明'의 훈과 음은?", "밝을 명", listOf("어두울 암", "맑을 청", "높을 고"), "해(日)와 달(月)이 함께 모여 아주 밝다는 뜻이에요!"),
        HanjaQuestionTemplate(5, 6, MathTopic.HANJA_READING, "한자 '友'의 훈과 음은?", "벗 우", listOf("스승 사", "임금 왕", "어머니 모"), "우정(友情)에 쓰이며, 두 손을 맞잡은 친구를 뜻해요!"),
        HanjaQuestionTemplate(5, 6, MathTopic.HANJA_IDIOM, "'유비무환(有備無患)'의 뜻은?", "미리 준비하면 근심이 없다", listOf("정직하게 행동한다", "서로 힘을 합친다", "끝까지 포기하지 않는다"), "준비(備)가 있으면(有) 걱정(患)이 없다(無)는 뜻이에요!"),
        HanjaQuestionTemplate(5, 6, MathTopic.HANJA_IDIOM, "'백발백중(百發百中)'의 뜻은?", "백 번 쏘아 백 번 다 맞힘", listOf("아주 오래된 이야기", "백 명의 친구가 모임", "어려운 문제를 피함"), "무슨 일이든 정확하게 척척 맞힌다는 뜻이에요!"),
        HanjaQuestionTemplate(5, 6, MathTopic.HANJA_IDIOM, "'역지사지(易地思之)'의 뜻은?", "처지를 바꾸어 생각해 봄", listOf("먼 곳으로 여행을 떠남", "책을 백 번 읽음", "시간을 아껴 씀"), "상대방과 자리(地)를 바꾸어(易) 생각(思)한다는 뜻이에요!"),
        HanjaQuestionTemplate(5, 6, MathTopic.HANJA_READING, "한자 '孝'의 훈과 음은?", "효도 효", listOf("사랑 애", "믿을 신", "예절 례"), "어른(老)을 아들(子)이 정성껏 업고 모시는 모습이에요!")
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
