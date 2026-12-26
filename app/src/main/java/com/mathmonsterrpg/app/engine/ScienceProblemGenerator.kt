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
        // ===== 1학년 (기초 자연 관찰 8문제) =====
        ScienceQuestionTemplate(1, 1, MathTopic.SCIENCE_LIFE, "식물이 쑥쑥 자라기 위해 꼭 필요한 것은?", "햇빛과 물", listOf("장난감", "얼음만", "어두운 상자"), "화분에 물을 주고 햇빛이 잘 드는 창가에 두는 이유를 떠올려 보세요!"),
        ScienceQuestionTemplate(1, 1, MathTopic.SCIENCE_EARTH, "낮에 하늘을 환하게 비춰 주는 것은?", "태양", listOf("달", "화성", "혜성"), "아침에 동쪽에서 떠올라 우리를 따뜻하게 해주는 것이에요!"),
        ScienceQuestionTemplate(1, 1, MathTopic.SCIENCE_LIFE, "다음 중 알을 낳는 동물은?", "병아리(닭)", listOf("강아지", "고양이", "토끼"), "달걀에서 태어나는 귀여운 동물을 생각해 보세요!"),
        ScienceQuestionTemplate(1, 1, MathTopic.SCIENCE_EARTH, "나뭇잎이 알록달록 단풍이 드는 계절은?", "가을", listOf("봄", "여름", "겨울"), "시원한 바람이 불고 은행잎이 노랗게 물드는 계절이에요!"),
        ScienceQuestionTemplate(1, 1, MathTopic.SCIENCE_MATTER, "물을 냉동실에 넣어 꽁꽁 얼리면 무엇이 될까요?", "얼음", listOf("수증기", "모래", "소금"), "여름에 음료수에 넣어 시원하게 마시는 딱딱한 것이에요!"),
        ScienceQuestionTemplate(1, 1, MathTopic.SCIENCE_LIFE, "땅속에서 물을 빨아들이는 식물의 부분은?", "뿌리", listOf("꽃잎", "열매", "씨앗"), "흙 속에 숨어서 식물을 튼튼하게 받쳐 주는 부분이에요!"),
        ScienceQuestionTemplate(1, 1, MathTopic.SCIENCE_EARTH, "비가 그친 뒤 햇빛이 비칠 때 하늘에 뜨는 일곱 빛깔은?", "무지개", listOf("번개", "안개", "서리"), "빨주노초파남보 7가지 색으로 아치 모양을 그려요!"),
        ScienceQuestionTemplate(1, 1, MathTopic.SCIENCE_LIFE, "겨울에 잎이 떨어지지 않고 초록색을 유지하는 나무는?", "소나무", listOf("단풍나무", "은행나무", "벚나무"), "바늘처럼 뾰족한 잎을 가진 늘푸른나무예요!"),

        // ===== 2학년 (생활 과학 & 동식물 성장 8문제) =====
        ScienceQuestionTemplate(2, 2, MathTopic.SCIENCE_ENERGY, "자석에 찰싹 잘 붙는 물건은?", "철 클립", listOf("지우개", "나무젓가락", "종이컵"), "자석은 철로 만든 물건을 끌어당기는 성질이 있어요!"),
        ScienceQuestionTemplate(2, 2, MathTopic.SCIENCE_LIFE, "개구리의 어린 시절 이름은 무엇일까요?", "올챙이", listOf("애벌레", "송사리", "강아지"), "물속에서 꼬리를 살랑살랑 흔들며 헤엄치다가 뒷다리가 쏙 나와요!"),
        ScienceQuestionTemplate(2, 2, MathTopic.SCIENCE_EARTH, "비 오는 날 하늘에서 떨어지는 빗방울은 어디서 올까요?", "구름", listOf("바위", "나무", "땅속"), "하늘에 둥실둥실 떠 있는 작은 물방울들이 모여서 만들어져요!"),
        ScienceQuestionTemplate(2, 2, MathTopic.SCIENCE_LIFE, "꽃가루를 옮겨 주며 꿀을 모으는 곤충은?", "꿀벌", listOf("거미", "지렁이", "달팽이"), "노랑·검정 줄무늬가 있고 윙윙 날아다니는 곤충이에요!"),
        ScienceQuestionTemplate(2, 2, MathTopic.SCIENCE_EARTH, "밤하늘에서 모양이 초승달·보름달로 바뀌어 보이는 것은?", "달", listOf("태양", "무지개", "구름"), "밤에 둥글거나 뾰족하게 빛나는 지구의 위성이에요!"),
        ScienceQuestionTemplate(2, 2, MathTopic.SCIENCE_ENERGY, "손전등 빛을 물체에 비추면 물체 뒤쪽에 생기는 어두운 부분은?", "그림자", listOf("거울", "무지개", "수증기"), "빛이 통과하지 못해 까맣게 생기는 모양이에요!"),
        ScienceQuestionTemplate(2, 2, MathTopic.SCIENCE_MATTER, "물과 기름을 한 컵에 넣으면 어떻게 될까요?", "기름이 물 위에 뜬다", listOf("완전히 섞인다", "기름이 가라앉는다", "얼음으로 변한다"), "기름은 물과 섞이지 않고 더 가벼워서 위로 올라와요!"),
        ScienceQuestionTemplate(2, 2, MathTopic.SCIENCE_LIFE, "곤충의 몸은 머리, 가슴, 그리고 무엇으로 나누어질까요?", "배", listOf("꼬리", "날개", "지느러미"), "곤충은 다리가 6개이고 몸이 3부분(머리·가슴·배)이에요!"),

        // ===== 3학년 (난이도 상향: 물질·자석·한살이·소리·지표 12문제) =====
        ScienceQuestionTemplate(3, 3, MathTopic.SCIENCE_MATTER, "모양과 부피가 일정한 물질의 상태는?", "고체", listOf("액체", "기체", "플라스마"), "책상, 연필, 돌처럼 모양이 변하지 않고 딱딱한 상태예요!"),
        ScienceQuestionTemplate(3, 3, MathTopic.SCIENCE_MATTER, "담는 그릇에 따라 모양은 변하지만 부피는 일정한 상태는?", "액체", listOf("고체", "기체", "금속"), "물이나 주스를 컵에서 병으로 옮겨도 양(부피)은 그대로예요!"),
        ScienceQuestionTemplate(3, 3, MathTopic.SCIENCE_MATTER, "눈에 보이지 않지만 무게가 있고 담긴 그릇을 가득 채우는 상태는?", "기체", listOf("고체", "액체", "모래"), "풍선 속에 공기를 불어 넣으면 조금 더 무거워져요!"),
        ScienceQuestionTemplate(3, 3, MathTopic.SCIENCE_ENERGY, "자석의 같은 극(N극과 N극)을 가까이 대면 어떻게 될까요?", "서로 밀어낸다", listOf("서로 끌어당긴다", "아무 일도 없다", "녹아내린다"), "다른 극끼리는 당기고, 같은 극끼리는 반대로 밀어내요!"),
        ScienceQuestionTemplate(3, 3, MathTopic.SCIENCE_ENERGY, "막대자석에서 철 클립이 가장 많이 달라붙는 부분은?", "양쪽 끝(극)", listOf("정가운데", "윗면 전체", "어디나 똑같다"), "자석의 힘은 N극과 S극이 있는 양 끝에서 가장 세요!"),
        ScienceQuestionTemplate(3, 3, MathTopic.SCIENCE_ENERGY, "나침반 바늘의 빨간 쪽(N극)은 항상 어느 방향을 가리킬까요?", "북쪽", listOf("남쪽", "동쪽", "서쪽"), "영어 North(북쪽)의 첫 글자 N을 기억해 보세요!"),
        ScienceQuestionTemplate(3, 3, MathTopic.SCIENCE_LIFE, "배추흰나비처럼 번데기 과정을 거치는 탈바꿈은?", "완전 탈바꿈", listOf("불완전 탈바꿈", "반쪽 탈바꿈", "무탈바꿈"), "알→애벌레→번데기→어른벌레 4단계를 모두 거쳐요!"),
        ScienceQuestionTemplate(3, 3, MathTopic.SCIENCE_LIFE, "메뚜기나 사마귀처럼 번데기 과정이 없는 탈바꿈은?", "불완전 탈바꿈", listOf("완전 탈바꿈", "광합성", "포자 번식"), "알에서 나온 애벌레가 번데기 없이 바로 어른벌레로 자라요!"),
        ScienceQuestionTemplate(3, 3, MathTopic.SCIENCE_ENERGY, "실로폰의 짧은 막대와 긴 막대 중 더 높은 소리가 나는 것은?", "짧은 막대", listOf("긴 막대", "둘 다 같다", "소리가 안 난다"), "물체가 짧고 가늘수록 빠르게 진동해 높은 소리가 나요!"),
        ScienceQuestionTemplate(3, 3, MathTopic.SCIENCE_ENERGY, "소리가 가장 빠르게 전달되는 물질의 상태는?", "고체", listOf("액체", "기체", "진공"), "입자들이 빽빽하게 모여 있는 고체에서 진동이 가장 빨리 퍼져요!"),
        ScienceQuestionTemplate(3, 3, MathTopic.SCIENCE_EARTH, "강물의 상류보다 하류에 있는 돌들의 특징으로 알맞은 것은?", "크기가 작고 둥글다", listOf("크고 뾰족하다", "모두 화산암이다", "물에 뜬다"), "강물에 오래 굴러 내려오며 모서리가 깎여 둥글고 작아져요!"),
        ScienceQuestionTemplate(3, 3, MathTopic.SCIENCE_EARTH, "강물이 흐르며 흙과 돌을 깎아내는 작용은?", "침식 작용", listOf("퇴적 작용", "증발 작용", "응결 작용"), "깎아내는 것은 '침식', 운반해 쌓는 것은 '퇴적'이에요!"),

        // ===== 4학년 (난이도 상향: 물의 변화·지층과 화석·화산·혼합물·거울 12문제) =====
        ScienceQuestionTemplate(4, 4, MathTopic.SCIENCE_MATTER, "젖은 빨래가 마르듯 액체 물이 기체 수증기로 변하는 현상은?", "증발", listOf("응결", "응고", "융해"), "물이 공기 중으로 날아가 수증기가 되는 현상이에요!"),
        ScienceQuestionTemplate(4, 4, MathTopic.SCIENCE_MATTER, "차가운 컵 표면에 공기 중 수증기가 물방울로 맺히는 현상은?", "응결", listOf("증발", "용해", "연소"), "기체(수증기)가 식어서 액체(물)로 변하는 현상이에요!"),
        ScienceQuestionTemplate(4, 4, MathTopic.SCIENCE_MATTER, "물이 얼어 얼음이 될 때 부피와 무게는 어떻게 변할까요?", "부피는 늘고 무게는 같다", listOf("부피와 무게 모두 준다", "부피는 줄고 무게는 늘어난다", "둘 다 변하지 않는다"), "페트병에 물을 가득 채워 얼리면 부피가 커져 병이 불룩해져요!"),
        ScienceQuestionTemplate(4, 4, MathTopic.SCIENCE_MATTER, "소금과 모래가 섞인 혼합물을 분리하는 가장 좋은 순서는?", "물에 녹이기→거름→증발", listOf("자석→체→냉각", "증발→자석→거름", "바로 가열하기"), "소금은 물에 녹고 모래는 안 녹는 성질을 이용해요!"),
        ScienceQuestionTemplate(4, 4, MathTopic.SCIENCE_EARTH, "지층이 쌓일 때 특별한 지각 변동이 없다면 가장 오래된 지층은?", "맨 아래 지층", listOf("맨 위 지층", "가운데 지층", "모두 같은 시기"), "책을 쌓을 때 가장 먼저 놓은 책이 맨 아래에 있는 것과 같아요!"),
        ScienceQuestionTemplate(4, 4, MathTopic.SCIENCE_EARTH, "산 높은 곳에서 조개 화석이 발견되었다면 그곳의 옛 환경은?", "바다나 갯벌", listOf("사막", "높은 설산", "용암 지대"), "조개가 살던 바다가 오랜 세월 동안 솟아올라 산이 된 거예요!"),
        ScienceQuestionTemplate(4, 4, MathTopic.SCIENCE_EARTH, "마그마가 지표 밖으로 분출해 식어서 굳어진 암석은?", "화성암(현무암 등)", listOf("퇴적암", "석회암", "이암"), "제주도의 구멍 뚫린 현무암이 대표적인 화산 활동 암석이에요!"),
        ScienceQuestionTemplate(4, 4, MathTopic.SCIENCE_EARTH, "지진의 세기를 숫자로 나타낸 것으로, 에너지 크기를 뜻하는 말은?", "규모", listOf("기압", "습도", "속력"), "지진 자체의 에너지 크기는 '규모', 사람이 느끼는 흔들림은 '진도'예요!"),
        ScienceQuestionTemplate(4, 4, MathTopic.SCIENCE_ENERGY, "빛이 거울에 부딪혀 꺾여 나아가는 성질은?", "반사", listOf("굴절", "분산", "흡수"), "입사각과 반사각이 같게 튕겨 나오는 성질이에요!"),
        ScienceQuestionTemplate(4, 4, MathTopic.SCIENCE_ENERGY, "손전등과 물체 사이의 거리를 더 가깝게 하면 그림자 크기는?", "더 커진다", listOf("더 작아진다", "변하지 않는다", "사라진다"), "빛에 가까워질수록 빛을 더 넓게 가려서 그림자가 커져요!"),
        ScienceQuestionTemplate(4, 4, MathTopic.SCIENCE_ENERGY, "용수철에 추를 2배 무겁게 매달면 용수철이 늘어난 길이는?", "2배로 늘어난다", listOf("절반으로 준다", "변하지 않는다", "4배로 늘어난다"), "탄성 한계 안에서 용수철의 늘어난 길이는 무게에 비례해요!"),
        ScienceQuestionTemplate(4, 4, MathTopic.SCIENCE_LIFE, "식물의 씨앗이 싹트기 위해 반드시 필요한 조건은?", "물과 알맞은 온도", listOf("어둠과 얼음", "소금과 모래", "기름과 비료"), "촉촉한 물과 따뜻한 온도가 있어야 씨앗이 싹을 틔워요!"),

        // ===== 5학년 (난이도 상향: 태양계·열·용해·산과 염기·속력·생태계 12문제) =====
        ScienceQuestionTemplate(5, 5, MathTopic.SCIENCE_EARTH, "태양계 행성 중 태양에서 가장 가깝고 대기가 거의 없는 행성은?", "수성", listOf("금성", "지구", "화성"), "'수·금·지·화·목·토·천·해' 첫 번째 행성이에요!"),
        ScienceQuestionTemplate(5, 5, MathTopic.SCIENCE_EARTH, "태양계 행성 중 가장 크고 붉은 대적점이 있는 가스 행성은?", "목성", listOf("토성", "지구", "해왕성"), "수·금·지·화 다음 5번째에 있는 가장 거대한 행성이에요!"),
        ScienceQuestionTemplate(5, 5, MathTopic.SCIENCE_EARTH, "북쪽 밤하늘에서 거의 움직이지 않아 방향을 찾는 기준이 되는 별은?", "북극성", listOf("시리우스", "금성", "베텔게우스"), "작은곰자리 꼬리 끝에 있으며 북쪽을 알려주는 별이에요!"),
        ScienceQuestionTemplate(5, 5, MathTopic.SCIENCE_ENERGY, "금속 숟가락의 한쪽 끝을 데울 때 고체를 따라 열이 이동하는 현상은?", "전도", listOf("대류", "복사", "반사"), "고체에서 입자들이 서로 부딪히며 열을 전달하는 현상이에요!"),
        ScienceQuestionTemplate(5, 5, MathTopic.SCIENCE_ENERGY, "주전자 바닥의 따뜻한 물이 위로 올라가고 차가운 물이 내려오는 현상은?", "대류", listOf("전도", "굴절", "응고"), "액체나 기체가 직접 순환하며 열을 전달하는 현상이에요!"),
        ScienceQuestionTemplate(5, 5, MathTopic.SCIENCE_MATTER, "설탕이나 소금이 물에 골고루 녹아 섞이는 현상은?", "용해", listOf("연소", "광합성", "응결"), "녹는 물질은 용질, 녹이는 액체는 용매, 섞인 것은 용액이에요!"),
        ScienceQuestionTemplate(5, 5, MathTopic.SCIENCE_MATTER, "물의 온도가 높아질수록 백반이나 설탕이 물에 녹는 양은?", "더 많아진다", listOf("더 줄어든다", "항상 똑같다", "녹지 않는다"), "차가운 물보다 따뜻한 물에서 고체 용질이 훨씬 잘 녹아요!"),
        ScienceQuestionTemplate(5, 5, MathTopic.SCIENCE_MATTER, "페놀프탈레인 용액을 떨어뜨렸을 때 붉은색으로 변하는 용액은?", "염기성(비눗물 등)", listOf("산성(식초 등)", "중성(증류수)", "설탕물"), "페놀프탈레인 용액은 염기성에서만 선명한 붉은색으로 변해요!"),
        ScienceQuestionTemplate(5, 5, MathTopic.SCIENCE_MATTER, "푸른 리트머스 종이를 붉게 바꾸고 달걀 껍데기를 녹이는 성질은?", "산성", listOf("염기성", "중성", "자성"), "식초·레몬즙·탄산수처럼 신맛이 나는 용액의 성질이에요!"),
        ScienceQuestionTemplate(5, 5, MathTopic.SCIENCE_ENERGY, "240m를 30초 만에 달린 물체의 속력은 초속 몇 m일까요?", "8 m/s", listOf("6 m/s", "12 m/s", "15 m/s"), "속력 = 이동 거리 ÷ 걸린 시간 (240 ÷ 30)으로 계산해요!"),
        ScienceQuestionTemplate(5, 5, MathTopic.SCIENCE_LIFE, "생태계에서 죽은 생물이나 배설물을 분해해 자연으로 돌려보내는 생물은?", "분해자(곰팡이·세균)", listOf("생산자(식물)", "1차 소비자(토끼)", "최종 소비자(호랑이)"), "버섯·곰팡이·세균이 자연의 청소부 역할을 해요!"),
        ScienceQuestionTemplate(5, 5, MathTopic.SCIENCE_EARTH, "낮에 바닷가에서 바다 쪽에서 육지 쪽으로 불어오는 바람은?", "해풍", listOf("육풍", "태풍", "편서풍"), "낮에는 육지가 더 빨리 데워져 공기가 상승하고, 바다에서 바람이 불어와요!"),

        // ===== 6학년 (난이도 상향: 자전·공전·기체·광합성·렌즈·전기·연소·인체 12문제) =====
        ScienceQuestionTemplate(6, 6, MathTopic.SCIENCE_EARTH, "지구가 서쪽에서 동쪽으로 하루에 한 바퀴씩 도는 운동은?", "자전", listOf("공전", "대류", "일식"), "지구 자전 때문에 태양과 별이 동쪽에서 떠서 서쪽으로 지는 것처럼 보여요!"),
        ScienceQuestionTemplate(6, 6, MathTopic.SCIENCE_EARTH, "우리나라에서 태양의 남중 고도가 가장 높고 낮이 가장 긴 절기는?", "하지(여름)", listOf("동지(겨울)", "춘분(봄)", "추분(가을)"), "여름철 하지에 태양이 하늘 가장 높이 올라와 그림자가 가장 짧아요!"),
        ScienceQuestionTemplate(6, 6, MathTopic.SCIENCE_MATTER, "다른 물질이 잘 타도록 돕고, 과산화수소수 분해로 얻을 수 있는 기체는?", "산소", listOf("이산화탄소", "질소", "헬륨"), "꺼져 가는 향불을 넣으면 다시 활활 타오르는 기체예요!"),
        ScienceQuestionTemplate(6, 6, MathTopic.SCIENCE_MATTER, "석회수를 뿌옇게 흐리게 만들고 불을 끄는 소화기에 쓰이는 기체는?", "이산화탄소", listOf("산소", "수소", "아르곤"), "공기보다 무겁고 타지 않아 불을 덮어 끄는 데 쓰여요!"),
        ScienceQuestionTemplate(6, 6, MathTopic.SCIENCE_LIFE, "식물의 잎이 햇빛·물·이산화탄소로 스스로 양분(녹말)을 만드는 작용은?", "광합성", listOf("증산 작용", "세포 호흡", "삼투 현상"), "잎의 엽록체에서 빛에너지를 이용해 양분과 산소를 만들어요!"),
        ScienceQuestionTemplate(6, 6, MathTopic.SCIENCE_LIFE, "식물 뿌리에서 흡수한 물이 잎의 기공을 통해 수증기로 나가는 작용은?", "증산 작용", listOf("광합성", "소화 작용", "발효"), "이 작용 덕분에 뿌리에서 잎 끝까지 물이 계속 끌어올려져요!"),
        ScienceQuestionTemplate(6, 6, MathTopic.SCIENCE_ENERGY, "빛이 공기에서 물이나 유리로 비스듬히 들어갈 때 꺾이는 현상은?", "굴절", listOf("반사", "회절", "전도"), "물컵에 꽂은 빨대가 꺾여 보이는 이유와 볼록렌즈의 원리예요!"),
        ScienceQuestionTemplate(6, 6, MathTopic.SCIENCE_ENERGY, "전구 2개를 전지에 연결할 때, 하나가 꺼져도 나머지가 켜져 있는 연결은?", "병렬연결", listOf("직렬연결", "단선연결", "역전연결"), "우리 집의 조명과 콘센트도 모두 이 방식으로 연결되어 있어요!"),
        ScienceQuestionTemplate(6, 6, MathTopic.SCIENCE_ENERGY, "전자석의 세기를 더 강하게 만드는 방법으로 알맞은 것은?", "코일을 더 많이 감는다", listOf("전지 개수를 줄인다", "철심을 뺀다", "전선을 끊는다"), "전지를 직렬로 더 연결하거나 에나멜선을 더 촘촘히 많이 감으면 세져요!"),
        ScienceQuestionTemplate(6, 6, MathTopic.SCIENCE_MATTER, "물질이 타기 위해(연소) 꼭 필요한 3가지 조건에 해당하지 않는 것은?", "이산화탄소", listOf("탈 물질", "산소", "발화점 이상의 온도"), "연소 조건 3가지는 '탈 물질, 산소, 발화점 이상의 온도'예요!"),
        ScienceQuestionTemplate(6, 6, MathTopic.SCIENCE_LIFE, "우리 몸에서 혈액 속 노폐물을 걸러 오줌을 만드는 배설 기관은?", "콩팥(신장)", listOf("심장", "폐", "작은창자"), "허리 뒤쪽 양옆에 강낭콩 모양으로 2개 있는 기관이에요!"),
        ScienceQuestionTemplate(6, 6, MathTopic.SCIENCE_LIFE, "숨을 들이마실 때 산소를 받아들이고 이산화탄소를 내보내는 호흡 기관은?", "폐(허파)", listOf("위", "간", "쓸개"), "갈비뼈 안쪽에 있으며 수많은 폐포로 이루어져 있어요!")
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
