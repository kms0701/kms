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
        // ===== 1학년 (8급 입문: 기초 자연·숫자) =====
        HanjaQuestionTemplate(1, 1, MathTopic.HANJA_READING, "한자 '山'의 훈(뜻)과 음(소리)은?", "뫼 산", listOf("물 수", "불 화", "나무 목"), "산봉우리 세 개가 우뚝 솟아 있는 모양을 본뜬 글자예요!"),
        HanjaQuestionTemplate(1, 1, MathTopic.HANJA_READING, "한자 '水'의 훈과 음은?", "물 수", listOf("불 화", "흙 토", "달 월"), "시냇물이 졸졸 흘러가는 모습을 본뜬 글자예요!"),
        HanjaQuestionTemplate(1, 1, MathTopic.HANJA_READING, "한자 '火'의 훈과 음은?", "불 화", listOf("물 수", "날 일", "나무 목"), "활활 타오르는 모닥불 모양을 닮았어요!"),
        HanjaQuestionTemplate(1, 1, MathTopic.HANJA_READING, "한자 '木'의 훈과 음은?", "나무 목", listOf("쇠 금", "흙 토", "사람 인"), "나무의 기둥과 가지, 뿌리 모양을 본뜬 글자예요!"),
        HanjaQuestionTemplate(1, 1, MathTopic.HANJA_READING, "한자 '日'의 훈과 음은?", "날 일", listOf("달 월", "별 성", "하늘 천"), "동그란 태양을 네모나게 그려 만든 글자예요!"),
        HanjaQuestionTemplate(1, 1, MathTopic.HANJA_READING, "한자 '月'의 훈과 음은?", "달 월", listOf("날 일", "불 화", "물 수"), "밤하늘에 뜬 초승달 모양을 본뜬 글자예요!"),

        // ===== 2학년 (8급 완성: 사람·크기·요일·가족) =====
        HanjaQuestionTemplate(2, 2, MathTopic.HANJA_READING, "한자 '大'의 훈과 음은?", "큰 대", listOf("작을 소", "가운데 중", "사람 인"), "사람이 두 팔과 다리를 크게 벌리고 서 있는 모습이에요!"),
        HanjaQuestionTemplate(2, 2, MathTopic.HANJA_READING, "한자 '小'의 훈과 음은?", "작을 소", listOf("큰 대", "많을 다", "길 장"), "작은 알갱이 세 개가 모여 있는 모습을 본뜬 글자예요!"),
        HanjaQuestionTemplate(2, 2, MathTopic.HANJA_READING, "한자 '人'의 훈과 음은?", "사람 인", listOf("큰 대", "들 입", "아이 아"), "두 다리로 서서 걷는 사람의 옆모습을 본뜬 글자예요!"),
        HanjaQuestionTemplate(2, 2, MathTopic.HANJA_READING, "한자 '王'의 훈과 음은?", "임금 왕", listOf("옥 옥", "주인 주", "흙 토"), "하늘·사람·땅을 하나로 잇는 왕을 뜻하는 글자예요!"),
        HanjaQuestionTemplate(2, 2, MathTopic.HANJA_READING, "한자 '土'의 훈과 음은?", "흙 토", listOf("쇠 금", "돌 석", "나무 목"), "토요일(土曜日)에 쓰이며 땅 위에 흙이 쌓인 모습이에요!"),
        HanjaQuestionTemplate(2, 2, MathTopic.HANJA_READING, "한자 '金'의 훈과 음은?", "쇠 금", listOf("흙 토", "물 수", "불 화"), "금요일(金曜日)에 쓰이며 황금과 쇠를 뜻해요!"),

        // ===== 3학년 (7급: 학교·계절·방위) =====
        HanjaQuestionTemplate(3, 3, MathTopic.HANJA_READING, "한자 '學'의 훈과 음은?", "배울 학", listOf("가르칠 교", "글 문", "책 책"), "학교(學校)의 첫 글자로, 공부하고 배운다는 뜻이에요!"),
        HanjaQuestionTemplate(3, 3, MathTopic.HANJA_READING, "한자 '春'의 훈과 음은?", "봄 춘", listOf("여름 하", "가을 추", "겨울 동"), "따뜻한 햇살 아래 새싹이 돋아나는 계절이에요!"),
        HanjaQuestionTemplate(3, 3, MathTopic.HANJA_READING, "한자 '秋'의 훈과 음은?", "가을 추", listOf("봄 춘", "여름 하", "겨울 동"), "벼(禾)가 불(火)처럼 노랗게 익어가는 계절이에요!"),
        HanjaQuestionTemplate(3, 3, MathTopic.HANJA_READING, "한자 '東'의 훈과 음은?", "동녘 동", listOf("서녘 서", "남녘 남", "북녘 북"), "나무(木) 사이로 해(日)가 떠오르는 방향이에요!"),
        HanjaQuestionTemplate(3, 3, MathTopic.HANJA_READING, "한자 '北'의 훈과 음은?", "북녘 북", listOf("동녘 동", "서녘 서", "남녘 남"), "두 사람이 등을 맞대고 서 있는 모습에서 나온 방위예요!"),

        // ===== 4학년 (6급: 자연·마음 + 기초 사자성어) =====
        HanjaQuestionTemplate(4, 4, MathTopic.HANJA_READING, "한자 '心'의 훈과 음은?", "마음 심", listOf("몸 신", "손 수", "눈 목"), "두근두근 뛰는 심장과 마음을 뜻하는 글자예요!"),
        HanjaQuestionTemplate(4, 4, MathTopic.HANJA_READING, "한자 '花'의 훈과 음은?", "꽃 화", listOf("풀 초", "숲 림", "잎 엽"), "윗부분에 풀(艹)이 있고 예쁘게 피어나는 것이에요!"),
        HanjaQuestionTemplate(4, 4, MathTopic.HANJA_READING, "한자 '森'의 훈과 음은?", "나무 빽빽할 삼", listOf("수풀 림", "나무 목", "풀 초"), "나무(木)가 세 그루나 모여 울창한 숲을 이룬 글자예요!"),
        HanjaQuestionTemplate(4, 4, MathTopic.HANJA_IDIOM, "'일석이조(一石二鳥)'의 뜻은?", "한 가지 일로 두 가지 이익을 얻음", listOf("매우 빠르게 달림", "친구를 도와줌", "매일 아침 일찍 일어남"), "돌(石) 하나로 새(鳥) 두 마리를 잡는다는 뜻이에요!"),
        HanjaQuestionTemplate(4, 4, MathTopic.HANJA_IDIOM, "'작심삼일(作心三日)'의 뜻은?", "결심이 사흘을 넘기지 못함", listOf("삼 일 동안 여행함", "마음이 매우 넓음", "세 사람이 힘을 합침"), "마음(心)을 먹은 것이 3일(三日) 만에 흐지부지된다는 뜻이에요!"),

        // ===== 5학년 (5급: 덕목·생활 한자 + 사자성어) =====
        HanjaQuestionTemplate(5, 5, MathTopic.HANJA_READING, "한자 '力'의 훈과 음은?", "힘 력", listOf("칼 도", "마음 심", "빛 광"), "노력(努力), 체력(體力)에 쓰이는 글자예요!"),
        HanjaQuestionTemplate(5, 5, MathTopic.HANJA_READING, "한자 '明'의 훈과 음은?", "밝을 명", listOf("어두울 암", "맑을 청", "높을 고"), "해(日)와 달(月)이 함께 모여 아주 밝다는 뜻이에요!"),
        HanjaQuestionTemplate(5, 5, MathTopic.HANJA_READING, "한자 '友'의 훈과 음은?", "벗 우", listOf("스승 사", "임금 왕", "어머니 모"), "우정(友情)에 쓰이며, 두 손을 맞잡은 친구를 뜻해요!"),
        HanjaQuestionTemplate(5, 5, MathTopic.HANJA_READING, "한자 '孝'의 훈과 음은?", "효도 효", listOf("사랑 애", "믿을 신", "예절 례"), "어른(老)을 아들(子)이 정성껏 업고 모시는 모습이에요!"),
        HanjaQuestionTemplate(5, 5, MathTopic.HANJA_IDIOM, "'유비무환(有備無患)'의 뜻은?", "미리 준비하면 근심이 없다", listOf("정직하게 행동한다", "서로 힘을 합친다", "끝까지 포기하지 않는다"), "준비(備)가 있으면(有) 걱정(患)이 없다(無)는 뜻이에요!"),
        HanjaQuestionTemplate(5, 5, MathTopic.HANJA_IDIOM, "'백발백중(百發百中)'의 뜻은?", "백 번 쏘아 백 번 다 맞힘", listOf("아주 오래된 이야기", "백 명의 친구가 모임", "어려운 문제를 피함"), "무슨 일이든 정확하게 척척 맞힌다는 뜻이에요!"),

        // ===== 6학년 (4급: 심화 한자 + 사자성어) =====
        HanjaQuestionTemplate(6, 6, MathTopic.HANJA_READING, "한자 '信'의 훈과 음은?", "믿을 신", listOf("말씀 언", "뜻 의", "생각 사"), "사람(亻)이 한 말(言)은 믿을 수 있어야 한다는 뜻이에요!"),
        HanjaQuestionTemplate(6, 6, MathTopic.HANJA_READING, "한자 '智'의 훈과 음은?", "지혜 지", listOf("알 지", "힘 력", "용기 용"), "지혜(智慧)에 쓰이며 사리를 밝게 아는 슬기를 뜻해요!"),
        HanjaQuestionTemplate(6, 6, MathTopic.HANJA_IDIOM, "'역지사지(易地思之)'의 뜻은?", "처지를 바꾸어 생각해 봄", listOf("먼 곳으로 여행을 떠남", "책을 백 번 읽음", "시간을 아껴 씀"), "상대방과 자리(地)를 바꾸어(易) 생각(思)한다는 뜻이에요!"),
        HanjaQuestionTemplate(6, 6, MathTopic.HANJA_IDIOM, "'청출어람(靑出於藍)'의 뜻은?", "제자가 스승보다 더 뛰어남", listOf("푸른 바다로 항해함", "가을 하늘이 매우 맑음", "오랜 친구를 다시 만남"), "쪽빛에서 나온 푸른색이 원래 쪽빛보다 더 푸르다는 뜻이에요!"),
        HanjaQuestionTemplate(6, 6, MathTopic.HANJA_IDIOM, "'대기만성(大器晩成)'의 뜻은?", "큰 그릇은 늦게 이루어짐", listOf("큰 잔치를 열어 축하함", "매일 일찍 일어나 공부함", "어려운 일을 쉽게 끝냄"), "크게 될 사람은 오랜 노력 끝에 늦게 성공한다는 뜻이에요!")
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
