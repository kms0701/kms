package com.mathmonsterrpg.app.engine

import com.mathmonsterrpg.app.model.MathProblem
import com.mathmonsterrpg.app.model.MathTopic
import kotlin.random.Random

private data class CapitalQuestionTemplate(
    val minGrade: Int,
    val maxGrade: Int,
    val flag: String,
    val country: String,
    val capital: String,
    val distractors: List<String>,
    val hint: String
)

class CapitalProblemGenerator(
    private val random: Random = Random.Default
) {
    // 전체 난이도 중급 이상 + 국기만 표시(오답 시 나라 이름 힌트)
    // 5학년(고급): 동남아시아·중남미 / 6학년(최고급): 아프리카·중남미 심화
    private val questionBank: List<CapitalQuestionTemplate> = listOf(
        // ===== 1~2학년 (중급 입문: 대도시와 헷갈리는 유명국 수도) =====
        CapitalQuestionTemplate(1, 2, "🇨🇦", "캐나다", "오타와", listOf("토론토", "밴쿠버", "몬트리올"), "토론토나 밴쿠버가 아니라 온타리오주에 있는 도시예요!"),
        CapitalQuestionTemplate(1, 2, "🇦🇺", "호주", "캔버라", listOf("시드니", "멜버른", "브리즈번"), "시드니와 멜버른 사이에 계획도시로 만든 수도예요!"),
        CapitalQuestionTemplate(1, 2, "🇪🇸", "스페인", "마드리드", listOf("바르셀로나", "세비야", "발렌시아"), "스페인 정중앙에 있는 수도예요! (바르셀로나가 아니에요!)"),
        CapitalQuestionTemplate(1, 2, "🇧🇷", "브라질", "브라질리아", listOf("리우데자네이루", "상파울루", "살바도르"), "비행기 모양으로 설계된 남미 최대 나라의 계획 수도예요!"),
        CapitalQuestionTemplate(1, 2, "🇻🇳", "베트남", "하노이", listOf("호찌민", "다낭", "나트랑"), "쌀국수가 유명하며 베트남 북쪽에 있는 수도예요!"),
        CapitalQuestionTemplate(1, 2, "🇨🇭", "스위스", "베른", listOf("취리히", "제네바", "루체른"), "취리히나 제네바가 아니라 '곰'을 뜻하는 이름의 연방 수도예요!"),
        CapitalQuestionTemplate(1, 2, "🇹🇷", "튀르키예", "앙카라", listOf("이스탄불", "이즈미르", "안탈리아"), "이스탄불보다 내륙 중앙에 위치한 튀르키예의 수도예요!"),
        CapitalQuestionTemplate(1, 2, "🇪🇬", "이집트", "카이로", listOf("알렉산드리아", "룩소르", "아스완"), "나일강 하류에 있고 기자의 피라미드가 가까운 도시예요!"),

        // ===== 3학년 (중급: 서유럽·중유럽·오세아니아 핵심 수도) =====
        CapitalQuestionTemplate(3, 3, "🇳🇿", "뉴질랜드", "웰링턴", listOf("오클랜드", "크라이스트처치", "퀸스타운"), "오클랜드가 아니라 북섬 남쪽 끝에 있는 바람의 도시예요!"),
        CapitalQuestionTemplate(3, 3, "🇳🇱", "네덜란드", "암스테르담", listOf("로테르담", "헤이그", "위트레흐트"), "운하와 자전거, 반 고흐 미술관으로 유명한 도시예요!"),
        CapitalQuestionTemplate(3, 3, "🇦🇹", "오스트리아", "빈", listOf("잘츠부르크", "인스브루크", "그라츠"), "모차르트와 베토벤이 활동한 '음악의 도시'예요!"),
        CapitalQuestionTemplate(3, 3, "🇨🇿", "체코", "프라하", listOf("브르노", "체스키크룸로프", "플젠"), "카를교와 동화 같은 붉은 지붕으로 유명한 중부 유럽 수도예요!"),
        CapitalQuestionTemplate(3, 3, "🇵🇱", "폴란드", "바르샤바", listOf("크라쿠프", "그단스크", "브로츠와프"), "피아노의 시인 쇼팽의 고향으로 유명한 폴란드의 수도예요!"),
        CapitalQuestionTemplate(3, 3, "🇵🇹", "포르투갈", "리스본", listOf("포르투", "파루", "코임브라"), "노란 트램과 에그타르트로 유명한 대서양 연안 수도예요!"),

        // ===== 4학년 (중상급: 북유럽·동유럽·지중해 수도) =====
        CapitalQuestionTemplate(4, 4, "🇳🇴", "노르웨이", "오슬로", listOf("베르겐", "트롬쇠", "스타방에르"), "노벨 평화상 시상식이 열리는 북유럽의 수도예요!"),
        CapitalQuestionTemplate(4, 4, "🇸🇪", "스웨덴", "스톡홀름", listOf("예테보리", "말뫼", "웁살라"), "14개의 섬이 다리로 이어진 '북유럽의 베네치아'예요!"),
        CapitalQuestionTemplate(4, 4, "🇫🇮", "핀란드", "헬싱키", listOf("탐페레", "투르쿠", "로바니에미"), "산타 마을로 유명한 북유럽 나라 핀란드의 수도예요!"),
        CapitalQuestionTemplate(4, 4, "🇩🇰", "덴마크", "코펜하겐", listOf("오르후스", "오덴세", "올보르"), "인어공주 동상과 안데르센으로 유명한 북유럽 수도예요!"),
        CapitalQuestionTemplate(4, 4, "🇭🇺", "헝가리", "부다페스트", listOf("데브레첸", "세게드", "페치"), "다뉴브강 야경과 국회의사당이 아름다운 도시예요!"),
        CapitalQuestionTemplate(4, 4, "🇬🇷", "그리스", "아테네", listOf("산토리니", "테살로니키", "로도스"), "파르테논 신전과 고대 올림픽의 역사가 깃든 수도예요!"),

        // ===== 5학년 (고급: 동남아시아 & 남미 핵심 수도) =====
        CapitalQuestionTemplate(5, 5, "🇲🇲", "미얀마", "네피도", listOf("양곤", "만달레이", "바간"), "옛 수도 양곤에서 북쪽으로 새로 옮긴 미얀마의 계획 수도예요!"),
        CapitalQuestionTemplate(5, 5, "🇰🇭", "캄보디아", "프놈펜", listOf("시엠레아프", "시아누크빌", "바탐방"), "앙코르와트가 있는 시엠레아프가 아니라 메콩강 유역의 수도예요!"),
        CapitalQuestionTemplate(5, 5, "🇱🇦", "라오스", "비엔티안", listOf("루앙프라방", "방비엥", "팍세"), "방비엥과 루앙프라방 남쪽 메콩강 변에 있는 라오스의 수도예요!"),
        CapitalQuestionTemplate(5, 5, "🇵🇭", "필리핀", "마닐라", listOf("세부", "다바오", "보라카이"), "세부나 보라카이가 아니라 루손섬 서쪽에 있는 수도예요!"),
        CapitalQuestionTemplate(5, 5, "🇮🇩", "인도네시아", "자카르타", listOf("발리", "수라바야", "반둥"), "자바섬 북서쪽에 있는 인도네시아의 거대 도시예요!"),
        CapitalQuestionTemplate(5, 5, "🇲🇾", "말레이시아", "쿠알라룸푸르", listOf("페낭", "코타키나발루", "조호르바루"), "페트로나스 트윈 타워로 유명한 동남아의 수도예요!"),
        CapitalQuestionTemplate(5, 5, "🇵🇪", "페루", "리마", listOf("쿠스코", "아레키파", "이키토스"), "마추픽추가 있는 쿠스코가 아니라 태평양 연안의 도시예요!"),
        CapitalQuestionTemplate(5, 5, "🇨🇱", "칠레", "산티아고", listOf("발파라이소", "콘셉시온", "푼타아레나스"), "안데스 산맥이 보이는 남미에서 가장 길쭉한 나라의 수도예요!"),
        CapitalQuestionTemplate(5, 5, "🇦🇷", "아르헨티나", "부에노스아이레스", listOf("코르도바", "로사리오", "멘도사"), "탱고와 축구의 나라 아르헨티나의 수도예요!"),
        CapitalQuestionTemplate(5, 5, "🇨🇴", "콜롬비아", "보고타", listOf("메데인", "칼리", "카르타헤나"), "안데스 산맥의 높은 고원에 자리 잡은 콜롬비아의 수도예요!"),

        // ===== 6학년 (최고급: 아프리카 & 중남미 심화 수도) =====
        CapitalQuestionTemplate(6, 6, "🇲🇦", "모로코", "라바트", listOf("카사블랑카", "마라케시", "페스"), "카사블랑카나 마라케시가 아니라 대서양 연안의 행정 수도예요!"),
        CapitalQuestionTemplate(6, 6, "🇰🇪", "케냐", "나이로비", listOf("몸바사", "키수무", "나쿠루"), "도심 가까이 사파리 국립공원이 있는 동아프리카의 중심 도시예요!"),
        CapitalQuestionTemplate(6, 6, "🇳🇬", "나이지리아", "아부자", listOf("라고스", "카노", "이바단"), "대도시 라고스에서 내륙 중앙으로 옮긴 계획 수도예요!"),
        CapitalQuestionTemplate(6, 6, "🇿🇦", "남아공(행정수도)", "프리토리아", listOf("요하네스버그", "더반", "포트엘리자베스"), "요하네스버그 북쪽에 있으며 보라색 자카란다 꽃으로 유명해요!"),
        CapitalQuestionTemplate(6, 6, "🇪🇹", "에티오피아", "아디스아바바", listOf("곤다르", "디레다와", "메켈레"), "'새로운 꽃'이라는 뜻을 가진 아프리카 고원 도시예요!"),
        CapitalQuestionTemplate(6, 6, "🇹🇿", "탄자니아", "도도마", listOf("다르에스살람", "아루샤", "잔지바르"), "항구 도시 다르에스살람이 아니라 내륙에 있는 수도예요!"),
        CapitalQuestionTemplate(6, 6, "🇬🇭", "가나", "아크라", listOf("쿠마시", "타말레", "타코라디"), "카카오로 유명한 서아프리카 가나의 해안 수도예요!"),
        CapitalQuestionTemplate(6, 6, "🇪🇨", "에콰도르", "키토", listOf("과야킬", "쿠엥카", "만타"), "적도 바로 가까이에 있는 세계에서 가장 높은 수도 중 하나예요!"),
        CapitalQuestionTemplate(6, 6, "🇨🇷", "코스타리카", "산호세", listOf("리몬", "알라후엘라", "푼타레나스"), "생태 관광으로 유명한 중미 코스타리카의 중앙 계곡 수도예요!"),
        CapitalQuestionTemplate(6, 6, "🇨🇺", "쿠바", "아바나", listOf("바라데로", "산티아고데쿠바", "카마궤이"), "클래식 자동차와 카리브해 풍경으로 유명한 쿠바의 수도예요!")
    )

    fun generate(grade: Int): MathProblem {
        val safeGrade = grade.coerceIn(1, 6)
        val exact = questionBank.filter { safeGrade in it.minGrade..it.maxGrade }
        val pool = if (exact.isNotEmpty()) exact else questionBank
        val picked = pool[random.nextInt(pool.size)]
        val choices = (picked.distractors + picked.capital).shuffled(random)
        return MathProblem(
            grade = safeGrade,
            topic = MathTopic.CAPITAL_QUIZ,
            question = "${picked.flag}\n이 나라의 수도는 어디일까요?",
            choices = choices,
            correctAnswer = picked.capital,
            hint = "이 국기는 '${picked.country}'이에요! ${picked.hint}"
        )
    }
}
