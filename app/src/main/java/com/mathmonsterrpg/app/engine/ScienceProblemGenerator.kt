package com.mathmonsterrpg.app.engine

import com.mathmonsterrpg.app.model.MathProblem
import com.mathmonsterrpg.app.model.MathTopic
import kotlin.random.Random

private data class ScienceQuestionTemplate(
    val minGrade: Int,
    val maxGrade: Int,
    val topic: MathTopic,
    val question: String,
    val correct: String,
    val distractors: List<String>,
    val hint: String
)

class ScienceProblemGenerator(
    private val random: Random = Random.Default
) {
    private val questionBank: List<ScienceQuestionTemplate> = listOf(
        // ===== 1~2학년 (자연 관찰, 계절, 동물·식물, 기초 과학) =====
        ScienceQuestionTemplate(
            1, 2, MathTopic.SCIENCE_LIFE,
            "식물이 쑥쑥 자라기 위해 꼭 필요한 것은?",
            "햇빛과 물",
            listOf("장난감", "얼음만", "어두운 상자"),
            "화분에 물을 주고 햇빛이 잘 드는 창가에 두는 이유를 떠올려 보세요!"
        ),
        ScienceQuestionTemplate(
            1, 2, MathTopic.SCIENCE_EARTH,
            "낮에 하늘을 환하게 비춰 주는 별은?",
            "태양",
            listOf("달", "화성", "혜성"),
            "아침에 동쪽에서 떠올라 우리를 따뜻하게 해주는 것이에요!"
        ),
        ScienceQuestionTemplate(
            1, 2, MathTopic.SCIENCE_LIFE,
            "다음 중 알을 낳아 번식하는 동물은?",
            "병아리(닭)",
            listOf("강아지", "고양이", "토끼"),
            "달걀에서 태어나는 귀여운 동물을 생각해 보세요!"
        ),
        ScienceQuestionTemplate(
            1, 2, MathTopic.SCIENCE_EARTH,
            "나뭇잎이 알록달록 단풍이 드는 계절은?",
            "가을",
            listOf("봄", "여름", "겨울"),
            "시원한 바람이 불고 은행잎이 노랗게 물드는 계절이에요!"
        ),
        ScienceQuestionTemplate(
            1, 2, MathTopic.SCIENCE_MATTER,
            "물을 냉동실에 넣어 아주 차갑게 얼리면 무엇이 될까요?",
            "얼음",
            listOf("수증기", "모래", "소금"),
            "여름에 음료수에 넣어 시원하게 마시는 딱딱한 것이에요!"
        ),
        ScienceQuestionTemplate(
            1, 2, MathTopic.SCIENCE_ENERGY,
            "자석에 찰싹 잘 붙는 물건은?",
            "철 클립",
            listOf("지우개", "나무젓가락", "종이컵"),
            "자석은 철로 만든 물건을 끌어당기는 성질이 있어요!"
        ),
        ScienceQuestionTemplate(
            1, 2, MathTopic.SCIENCE_LIFE,
            "개구리의 어린 시절 이름은 무엇일까요?",
            "올챙이",
            listOf("애벌레", "송사리", "강아지"),
            "물속에서 꼬리를 살랑살랑 흔들며 헤엄치다가 뒷다리가 쏙 나와요!"
        ),
        ScienceQuestionTemplate(
            1, 2, MathTopic.SCIENCE_EARTH,
            "비 오는 날 하늘에서 떨어지는 빗방울은 어디서 올까요?",
            "구름",
            listOf("바위", "나무", "땅속"),
            "하늘에 둥실둥실 떠 있는 작은 물방울들이 모여서 만들어져요!"
        ),

        // ===== 3학년 (물질의 상태, 자석, 동물의 한살이, 지표 변화) =====
        ScienceQuestionTemplate(
            3, 4, MathTopic.SCIENCE_MATTER,
            "모양과 부피가 일정한 물질의 상태는?",
            "고체",
            listOf("액체", "기체", "플라스마"),
            "책상, 연필, 돌처럼 모양이 변하지 않고 딱딱한 상태예요!"
        ),
        ScienceQuestionTemplate(
            3, 4, MathTopic.SCIENCE_ENERGY,
            "자석의 같은 극(N극과 N극)을 가까이 대면 어떻게 될까요?",
            "서로 밀어낸다",
            listOf("서로 끌어당긴다", "아무 일도 없다", "녹아내린다"),
            "다른 극끼리는 당기고, 같은 극끼리는 반대로 움직여요!"
        ),
        ScienceQuestionTemplate(
            3, 4, MathTopic.SCIENCE_LIFE,
            "배추흰나비의 한살이 순서로 알맞은 것은?",
            "알→애벌레→번데기→어른벌레",
            listOf("알→번데기→애벌레→어른벌레", "애벌레→알→번데기→어른벌레", "알→어른벌레→번데기→애벌레"),
            "알에서 나온 애벌레가 잎을 많이 먹은 뒤 번데기가 되어 나비로 변해요!"
        ),
        ScienceQuestionTemplate(
            3, 4, MathTopic.SCIENCE_MATTER,
            "공기처럼 눈에 보이지 않고 담긴 그릇을 가득 채우는 상태는?",
            "기체",
            listOf("고체", "액체", "금속"),
            "풍선 속에 불어 넣는 공기가 바로 이 상태예요!"
        ),
        ScienceQuestionTemplate(
            3, 4, MathTopic.SCIENCE_ENERGY,
            "나침반 바늘의 빨간 쪽(N극)은 항상 어느 방향을 가리킬까요?",
            "북쪽",
            listOf("남쪽", "동쪽", "서쪽"),
            "영어 North(북쪽)의 첫 글자 N을 기억해 보세요!"
        ),
        ScienceQuestionTemplate(
            3, 4, MathTopic.SCIENCE_EARTH,
            "강물이 흐르며 흙과 돌을 깎아내는 작용을 무엇이라고 할까요?",
            "침식 작용",
            listOf("퇴적 작용", "증발 작용", "광합성"),
            "물이 땅을 깎아내는 것은 '침식', 쌓아두는 것은 '퇴적'이에요!"
        ),

        // ===== 4학년 (물의 상태 변화, 그림자와 거울, 지층과 화석, 화산/지진) =====
        ScienceQuestionTemplate(
            4, 5, MathTopic.SCIENCE_MATTER,
            "젖은 빨래가 햇볕에 마르는 것처럼 물이 수증기로 변하는 현상은?",
            "증발",
            listOf("응결", "응고", "융해"),
            "물이 기체(수증기)가 되어 공기 중으로 날아가는 현상이에요!"
        ),
        ScienceQuestionTemplate(
            4, 5, MathTopic.SCIENCE_MATTER,
            "차가운 컵 표면에 물방울이 송골송골 맺히는 현상은?",
            "응결",
            listOf("증발", "용해", "연소"),
            "공기 중의 수증기가 차가운 컵을 만나 다시 물로 변하는 거예요!"
        ),
        ScienceQuestionTemplate(
            4, 5, MathTopic.SCIENCE_EARTH,
            "옛날 살았던 생물의 흔적이 암석 속에 남아 있는 것은?",
            "화석",
            listOf("광물", "마그마", "구름"),
            "공룡 뼈나 삼엽충, 고사리 잎이 돌에 찍혀 남아 있는 것을 떠올려 보세요!"
        ),
        ScienceQuestionTemplate(
            4, 5, MathTopic.SCIENCE_ENERGY,
            "빛이 거울에 부딪혀 꺾여 나아가는 성질은?",
            "반사",
            listOf("굴절", "흡수", "증발"),
            "거울에 내 얼굴이 비쳐 보이는 원리예요!"
        ),
        ScienceQuestionTemplate(
            4, 5, MathTopic.SCIENCE_EARTH,
            "땅속 깊은 곳의 암석이 녹아 있는 뜨거운 물질은?",
            "마그마",
            listOf("퇴적암", "빙하", "석회암"),
            "화산이 폭발하기 전에 땅속에 모여 있는 뜨거운 액체 암석이에요!"
        ),
        ScienceQuestionTemplate(
            4, 5, MathTopic.SCIENCE_ENERGY,
            "소리가 만들어질 때 물체에서 일어나는 현상은?",
            "떨림(진동)",
            listOf("얼어붙음", "증발", "자석화"),
            "북을 치거나 기타 줄을 튕길 때 손으로 만져보면 부르르 느껴져요!"
        ),

        // ===== 5학년 (태양계, 온도와 열, 용해와 용액, 물체의 운동) =====
        ScienceQuestionTemplate(
            5, 6, MathTopic.SCIENCE_EARTH,
            "태양계 행성 중 태양에서 가장 가까운 행성은?",
            "수성",
            listOf("금성", "지구", "화성"),
            "'수·금·지·화·목·토·천·해' 순서를 떠올려 보세요!"
        ),
        ScienceQuestionTemplate(
            5, 6, MathTopic.SCIENCE_EARTH,
            "태양계 행성 중 가장 크기가 큰 행성은?",
            "목성",
            listOf("토성", "지구", "해왕성"),
            "수·금·지·화 다음 5번째에 있는 거대한 가스 행성이에요!"
        ),
        ScienceQuestionTemplate(
            5, 6, MathTopic.SCIENCE_ENERGY,
            "금속 숟가락의 한쪽 끝을 데우면 열이 따라 이동하는 현상은?",
            "전도",
            listOf("대류", "반사", "증산"),
            "고체 물체를 따라 열이 차례대로 전해지는 현상이에요!"
        ),
        ScienceQuestionTemplate(
            5, 6, MathTopic.SCIENCE_MATTER,
            "설탕이 물에 녹아 골고루 섞이는 현상을 무엇이라고 할까요?",
            "용해",
            listOf("연소", "광합성", "응고"),
            "소금이나 설탕처럼 물질이 액체에 녹아 섞이는 현상이에요!"
        ),
        ScienceQuestionTemplate(
            5, 6, MathTopic.SCIENCE_ENERGY,
            "100m를 20초 만에 달린 물체의 속력은 초속 몇 m일까요?",
            "5 m/s",
            listOf("2 m/s", "10 m/s", "20 m/s"),
            "속력 = 이동 거리 ÷ 걸린 시간 (100 ÷ 20) 으로 계산해 보세요!"
        ),
        ScienceQuestionTemplate(
            5, 6, MathTopic.SCIENCE_MATTER,
            "리트머스 종이에서 산성 용액(식초 등)이 푸른색 종이를 바꾸는 색은?",
            "붉은색",
            listOf("초록색", "노란색", "검은색"),
            "산성은 '푸른색 → 붉은색'으로 변해요!"
        ),

        // ===== 6학년 (지구와 달, 기체, 광합성, 전기, 연소, 인체) =====
        ScienceQuestionTemplate(
            6, 6, MathTopic.SCIENCE_EARTH,
            "지구가 스스로 하루에 한 바퀴씩 도는 운동은?",
            "자전",
            listOf("공전", "대류", "일식"),
            "이 운동 때문에 낮과 밤이 매일 번갈아 생겨요!"
        ),
        ScienceQuestionTemplate(
            6, 6, MathTopic.SCIENCE_MATTER,
            "초가 탈 때 꼭 필요하며, 다른 물질이 잘 타도록 돕는 기체는?",
            "산소",
            listOf("이산화탄소", "질소", "헬륨"),
            "우리가 숨 쉴 때도 꼭 필요한 기체예요!"
        ),
        ScienceQuestionTemplate(
            6, 6, MathTopic.SCIENCE_LIFE,
            "식물의 잎이 햇빛을 받아 스스로 양분을 만드는 작용은?",
            "광합성",
            listOf("증산 작용", "호흡", "소화"),
            "빛(광)을 이용해 양분을 합성한다는 뜻이에요!"
        ),
        ScienceQuestionTemplate(
            6, 6, MathTopic.SCIENCE_MATTER,
            "석회수를 뿌옇게 흐리게 만드는 기체는?",
            "이산화탄소",
            listOf("산소", "수소", "질소"),
            "탄산음료 속 톡 쏘는 기포나 우리가 내쉬는 숨에 많이 들어 있어요!"
        ),
        ScienceQuestionTemplate(
            6, 6, MathTopic.SCIENCE_ENERGY,
            "볼록렌즈에 햇빛을 통과시키면 빛은 어떻게 될까요?",
            "한 점에 모인다",
            listOf("사방으로 퍼진다", "그대로 멈춘다", "사라진다"),
            "돋보기로 햇빛을 모으면 종이가 뜨거워지는 원리예요!"
        ),
        ScienceQuestionTemplate(
            6, 6, MathTopic.SCIENCE_LIFE,
            "우리 몸에서 혈액을 온몸으로 보내는 펌프 역할을 하는 기관은?",
            "심장",
            listOf("위", "폐", "콩팥"),
            "가슴 왼쪽에서 두근두근 쉬지 않고 뛰고 있는 기관이에요!"
        ),
        ScienceQuestionTemplate(
            6, 6, MathTopic.SCIENCE_EARTH,
            "지구가 태양 주위를 1년에 한 바퀴 도는 운동은?",
            "공전",
            listOf("자전", "진동", "굴절"),
            "지구의 자전축이 기울어진 채 이 운동을 해서 사계절이 생겨요!"
        )
    )

    fun generate(grade: Int): MathProblem {
        val safeGrade = grade.coerceIn(1, 6)
        val exactMatches = questionBank.filter { safeGrade in it.minGrade..it.maxGrade }
        val pool = if (exactMatches.isNotEmpty()) exactMatches else questionBank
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
