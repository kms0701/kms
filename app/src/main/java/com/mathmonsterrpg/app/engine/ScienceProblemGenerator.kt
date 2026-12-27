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
        ScienceQuestionTemplate(6, 6, MathTopic.SCIENCE_LIFE, "숨을 들이마실 때 산소를 받아들이고 이산화탄소를 내보내는 호흡 기관은?", "폐(허파)", listOf("위", "간", "쓸개"), "갈비뼈 안쪽에 있으며 수많은 폐포로 이루어져 있어요!"),

        // ===== 추가 확충 문제 (1~6학년 +32문제 → 총 96문제) =====
        ScienceQuestionTemplate(1, 1, MathTopic.SCIENCE_LIFE, "가을에 도토리가 열리는 나무는?", "참나무(상수리나무)", listOf("소나무", "은행나무", "버드나무"), "다람쥐가 좋아하는 도토리가 달리는 나무예요!"),
        ScienceQuestionTemplate(1, 1, MathTopic.SCIENCE_EARTH, "겨울에 하늘에서 하얗게 내려 쌓이는 얼음 결정은?", "눈", listOf("이슬", "안개", "소나기"), "기온이 아주 낮을 때 구름에서 얼음 결정이 되어 내려와요!"),
        ScienceQuestionTemplate(1, 1, MathTopic.SCIENCE_MATTER, "얼음을 따뜻한 곳에 두면 녹아서 무엇이 될까요?", "물", listOf("돌", "연기", "흙"), "딱딱한 얼음이 녹으면 흐르는 액체가 돼요!"),
        ScienceQuestionTemplate(1, 1, MathTopic.SCIENCE_LIFE, "밤에 주로 활동하며 꽃의 꿀을 먹는 나비와 비슷한 곤충은?", "나방", listOf("잠자리", "메뚜기", "무당벌레"), "나비와 닮았지만 주로 밤에 불빛 주변을 날아다녀요!"),

        ScienceQuestionTemplate(2, 2, MathTopic.SCIENCE_LIFE, "식물의 씨앗이 바람에 날아가기 쉽게 하얀 솜털이 달린 꽃은?", "민들레", listOf("해바라기", "장미", "튤립"), "후~ 불면 하얀 홀씨가 멀리 날아가요!"),
        ScienceQuestionTemplate(2, 2, MathTopic.SCIENCE_ENERGY, "맑은 날 햇빛이 가장 강하고 그림자가 가장 짧아지는 시각은?", "낮 12시경(정오)", listOf("아침 7시", "오후 5시", "밤 9시"), "태양이 하늘 가장 높이 떠 있을 때 그림자가 제일 짧아요!"),
        ScienceQuestionTemplate(2, 2, MathTopic.SCIENCE_MATTER, "설탕을 물에 넣고 저으면 어떻게 될까요?", "눈에 안 보이게 녹는다", listOf("물 위에 뜬다", "돌처럼 굳는다", "연기가 된다"), "설탕 알갱이가 아주 작게 나뉘어 물속에 골고루 퍼져요!"),
        ScienceQuestionTemplate(2, 2, MathTopic.SCIENCE_EARTH, "동쪽에서 뜬 태양은 저녁이 되면 어느 쪽 하늘로 질까요?", "서쪽", listOf("동쪽", "남쪽", "북쪽"), "해는 동쪽에서 떠서 남쪽 하늘을 지나 서쪽으로 져요!"),

        ScienceQuestionTemplate(3, 3, MathTopic.SCIENCE_MATTER, "주사기 끝을 막고 피스톤을 눌렀을 때 부피가 줄어드는 물질은?", "공기(기체)", listOf("물(액체)", "모래(고체)", "철구슬(고체)"), "기체는 입자 사이 거리가 멀어서 누르면 압축되어 부피가 줄어들어요!"),
        ScienceQuestionTemplate(3, 3, MathTopic.SCIENCE_ENERGY, "자석과 철 클립 사이에 종이나 유리판을 끼워도 자석의 힘은?", "그대로 통과해 작용한다", listOf("완전히 사라진다", "반대로 밀어낸다", "유리가 녹는다"), "자기력은 얇은 종이·플라스틱·유리·물도 통과해 작용해요!"),
        ScienceQuestionTemplate(3, 3, MathTopic.SCIENCE_LIFE, "배추흰나비 애벌레가 자라면서 껍질을 벗는 과정을 무엇이라고 할까요?", "허물벗기(탈피)", listOf("광합성", "겨울잠", "증발"), "몸이 커지면서 작아진 껍질을 여러 번 벗고 자라요!"),
        ScienceQuestionTemplate(3, 3, MathTopic.SCIENCE_ENERGY, "큰북을 세게 칠 때와 약하게 칠 때 달라지는 소리의 성질은?", "소리의 세기(크기)", listOf("소리의 색깔", "소리의 냄새", "소리의 모양"), "세게 치면 떨림의 폭(진폭)이 커져 큰 소리가 나요!"),
        ScienceQuestionTemplate(3, 3, MathTopic.SCIENCE_EARTH, "바닷가에서 파도가 바위를 깎아 만든 동굴이나 절벽은 어떤 작용일까요?", "침식 작용", listOf("퇴적 작용", "응결 작용", "발효 작용"), "파도의 힘이 바위를 깎아내는 작용이에요!"),
        ScienceQuestionTemplate(3, 3, MathTopic.SCIENCE_EARTH, "강 하구와 바다가 만나는 곳에 모래와 진흙이 쌓여 생긴 넓은 땅은?", "삼각주(갯벌)", listOf("화구호", "협곡", "빙하"), "강물이 운반해 온 흙이 느려지면서 쌓이는 퇴적 지형이에요!"),

        ScienceQuestionTemplate(4, 4, MathTopic.SCIENCE_MATTER, "물이 끓기 시작하는 온도(1기압 기준)는 몇 도일까요?", "100℃", listOf("0℃", "50℃", "200℃"), "물이 어는점은 0℃, 끓는점은 100℃예요!"),
        ScienceQuestionTemplate(4, 4, MathTopic.SCIENCE_MATTER, "콩과 좁쌀이 섞여 있을 때 알갱이 크기 차이를 이용해 분리하는 도구는?", "체", listOf("자석", "거름종이", "증발접시"), "그물눈 크기를 이용해 작은 알갱이만 아래로 통과시켜요!"),
        ScienceQuestionTemplate(4, 4, MathTopic.SCIENCE_EARTH, "모래가 쌓여 굳어진 퇴적암을 무엇이라고 할까요?", "사암", listOf("이암", "역암", "화강암"), "진흙은 이암, 모래는 사암, 자갈은 역암으로 굳어져요!"),
        ScienceQuestionTemplate(4, 4, MathTopic.SCIENCE_EARTH, "화산이 분출할 때 나오는 물질 중 기체 상태인 것은?", "화산 가스", listOf("용암", "화산탄", "화산재"), "수증기와 이산화황 같은 기체가 함께 뿜어져 나와요!"),
        ScienceQuestionTemplate(4, 4, MathTopic.SCIENCE_ENERGY, "거울에 비친 글자 '가'는 실제와 비교해 어떻게 보일까요?", "좌우가 바뀌어 보인다", listOf("상하가 뒤집혀 보인다", "크기가 10배 커진다", "색깔이 반전된다"), "평면거울은 물체의 왼쪽과 오른쪽이 반대로 보여요!"),
        ScienceQuestionTemplate(4, 4, MathTopic.SCIENCE_ENERGY, "물체의 무게를 정확하게 재기 위해 용수철의 성질을 이용한 도구는?", "용수철저울", listOf("온도계", "나침반", "돋보기"), "무게가 무거울수록 용수철이 더 많이 늘어나는 성질을 이용해요!"),

        ScienceQuestionTemplate(5, 5, MathTopic.SCIENCE_EARTH, "태양계 행성 중 아름다운 고리가 가장 뚜렷하게 보이는 행성은?", "토성", listOf("수성", "화성", "금성"), "얼음과 암석 조각으로 이루어진 거대한 고리를 두르고 있어요!"),
        ScienceQuestionTemplate(5, 5, MathTopic.SCIENCE_EARTH, "태양계 행성 중 산화철 때문에 붉게 보여 '붉은 행성'이라 불리는 것은?", "화성", listOf("목성", "천왕성", "해왕성"), "지구 바로 바깥쪽 궤도를 도는 4번째 행성이에요!"),
        ScienceQuestionTemplate(5, 5, MathTopic.SCIENCE_ENERGY, "보온병 내부를 진공으로 만들어 막으려는 열의 이동 방식은?", "전도와 대류", listOf("굴절과 반사", "증발과 응결", "용해와 침전"), "공기가 없으면 전도와 대류로 열이 빠져나가지 못해요!"),
        ScienceQuestionTemplate(5, 5, MathTopic.SCIENCE_MATTER, "자주색 양배추 지시약을 산성 용액에 넣으면 어떤 색으로 변할까요?", "붉은색 계열", listOf("노란색 계열", "초록색 계열", "검은색"), "산성은 붉은색, 염기성은 푸른색·노란색 계열로 변해요!"),
        ScienceQuestionTemplate(5, 5, MathTopic.SCIENCE_LIFE, "먹이 사슬이 여러 개 얽혀 그물처럼 복잡하게 연결된 것을 무엇이라 할까요?", "먹이 그물", listOf("먹이 피라미드", "광합성 지도", "생태 띠"), "먹이 그물이 복잡할수록 생태계 평형이 잘 유지돼요!"),
        ScienceQuestionTemplate(5, 5, MathTopic.SCIENCE_EARTH, "공기 중 수증기가 지표면 근처의 풀잎 등에 물방울로 맺히는 현상은?", "이슬", listOf("서리", "우박", "태풍"), "밤에 기온이 내려가 수증기가 응결해 풀잎에 맺혀요!"),

        ScienceQuestionTemplate(6, 6, MathTopic.SCIENCE_EARTH, "달이 지구 주위를 공전하며 태양·지구·달이 일직선이 되어 달이 가려지는 현상은?", "월식", listOf("일식", "만조", "유성우"), "지구의 그림자 속에 달이 들어가 어두워지는 현상이에요!"),
        ScienceQuestionTemplate(6, 6, MathTopic.SCIENCE_EARTH, "지구의 자전축이 기울어진 채 태양 주위를 공전하기 때문에 생기는 현상은?", "계절의 변화", listOf("낮과 밤의 반복", "밀물과 썰물", "지진 발생"), "태양의 남중 고도와 낮의 길이가 달라져 사계절이 생겨요!"),
        ScienceQuestionTemplate(6, 6, MathTopic.SCIENCE_MATTER, "공기의 약 78%를 차지하며 과자 봉지 충전재로 쓰이는 기체는?", "질소", listOf("산소", "이산화탄소", "수소"), "다른 물질과 잘 반응하지 않아 음식의 부패를 막아줘요!"),
        ScienceQuestionTemplate(6, 6, MathTopic.SCIENCE_ENERGY, "햇빛이 프리즘을 통과할 때 여러 색깔로 나뉘는 현상은?", "빛의 분산", listOf("빛의 반사", "빛의 흡수", "자기 유도"), "색깔마다 굴절되는 정도가 달라 무지개색으로 펼쳐져요!"),
        ScienceQuestionTemplate(6, 6, MathTopic.SCIENCE_LIFE, "입에서 씹은 음식물이 위와 작은창자를 지나며 영양소로 분해되는 과정은?", "소화", listOf("호흡", "순환", "배설"), "침·위액·쓸개즙 등이 음식물을 몸이 흡수할 수 있게 잘게 쪼개요!"),
        ScienceQuestionTemplate(6, 6, MathTopic.SCIENCE_MATTER, "초가 탈 때 생기는 물질을 확인하기 위해 염화코발트 종이를 대면 푸른색이 어떻게 변할까요?", "붉은색(분홍색)", listOf("초록색", "검은색", "변하지 않는다"), "연소 시 물(수증기)이 생기기 때문에 염화코발트 종이가 붉게 변해요!"),

        // 추가 커리큘럼 과학 문제 (+24)
        ScienceQuestionTemplate(1, 1, MathTopic.SCIENCE_LIFE, "꽃이 피고 난 뒤 씨앗을 품고 자라나는 식물의 부분은?", "열매", listOf("뿌리", "줄기", "잎자루"), "사과·토마토·복숭아처럼 꽃이 진 자리에 열매가 열려요!"),
        ScienceQuestionTemplate(1, 1, MathTopic.SCIENCE_EARTH, "낮에 하늘에서 밝게 빛나며 지구에 빛과 열을 보내 주는 별은?", "태양", listOf("달", "화성", "목성"), "태양은 스스로 빛을 내는 아주 뜨거운 별이에요!"),
        ScienceQuestionTemplate(1, 1, MathTopic.SCIENCE_MATTER, "물속에 넣었을 때 가라앉지 않고 물 위에 둥둥 뜨는 물체는?", "나무 블록", listOf("쇠구슬", "돌멩이", "동전"), "나무나 스티로폼은 물보다 가벼워서 물 위에 떠요!"),
        ScienceQuestionTemplate(1, 1, MathTopic.SCIENCE_ENERGY, "어두운 밤에 그림자가 생기기 위해 꼭 필요한 것은?", "빛", listOf("바람", "소리", "냄새"), "빛이 물체에 가로막혀 통과하지 못할 때 뒤쪽에 그림자가 생겨요!"),

        ScienceQuestionTemplate(2, 2, MathTopic.SCIENCE_LIFE, "애벌레가 번데기를 거쳐 아름다운 날개를 가진 어른이 되는 곤충은?", "나비", listOf("메뚜기", "잠자리", "사마귀"), "알 → 애벌레 → 번데기 → 어른벌레의 완전 탈바꿈을 해요!"),
        ScienceQuestionTemplate(2, 2, MathTopic.SCIENCE_MATTER, "냉동실에 물을 넣어 차갑게 얼리면 어떤 상태로 변할까요?", "고체(얼음)", listOf("기체(수증기)", "액체", "연기"), "액체인 물이 0°C 이하로 내려가면 단단한 고체 얼음이 돼요!"),
        ScienceQuestionTemplate(2, 2, MathTopic.SCIENCE_EARTH, "비 온 뒤 하늘에 햇빛이 물방울을 통과하며 나타나는 일곱 빛깔 띠는?", "무지개", listOf("오로라", "유성", "안개"), "빨·주·노·초·파·남·보 일곱 색깔이 하늘에 펼쳐져요!"),
        ScienceQuestionTemplate(2, 2, MathTopic.SCIENCE_ENERGY, "자석의 같은 극(N극과 N극)을 가까이 대면 어떻게 될까요?", "서로 밀어낸다", listOf("서로 끌어당긴다", "붙어서 녹는다", "빛이 난다"), "같은 극끼리는 밀어내고, 다른 극(N극과 S극)끼리는 끌어당겨요!"),

        ScienceQuestionTemplate(3, 3, MathTopic.SCIENCE_MATTER, "물에 소금을 넣고 저었을 때 소금이 골고루 녹아 투명해지는 현상은?", "용해", listOf("응고", "증발", "연소"), "녹는 물질(소금)을 용질, 녹이는 물질(물)을 용매라고 해요!"),
        ScienceQuestionTemplate(3, 3, MathTopic.SCIENCE_ENERGY, "소리가 전달될 때 공기와 물체가 빠르게 떨리는 현상은?", "진동", listOf("굴절", "반사", "증발"), "북을 치면 북면이 진동해 공기를 통해 우리 귀로 소리가 전달돼요!"),
        ScienceQuestionTemplate(3, 3, MathTopic.SCIENCE_EARTH, "지표면의 바위가 오랜 세월 바람·비·온도 변화로 잘게 부서져 흙이 되는 과정은?", "풍화 작용", listOf("광합성", "소화 작용", "화산 분출"), "큰 바위가 자갈·모래·고운 흙으로 서서히 변해 가요!"),
        ScienceQuestionTemplate(3, 3, MathTopic.SCIENCE_LIFE, "땅속에서 물과 양분을 빨아들이고 식물을 단단히 지탱해 주는 부분은?", "뿌리", listOf("꽃잎", "수술", "열매"), "식물의 뿌리는 흙 속의 수분을 흡수해 줄기로 올려 보내요!"),

        ScienceQuestionTemplate(4, 4, MathTopic.SCIENCE_EARTH, "지층 속에 옛날에 살던 생물의 몸체나 발자국이 돌처럼 굳어 남아 있는 것은?", "화석", listOf("광물", "운석", "보석"), "공룡 발자국이나 삼엽충 화석으로 옛날 지구 환경을 알 수 있어요!"),
        ScienceQuestionTemplate(4, 4, MathTopic.SCIENCE_EARTH, "땅속의 뜨거운 마그마가 지표면으로 뿜어져 나와 굳어 만들어진 지형은?", "화산", listOf("빙하", "삼각주", "사구"), "제주도 한라산과 백두산이 대표적인 화산 지형이에요!"),
        ScienceQuestionTemplate(4, 4, MathTopic.SCIENCE_ENERGY, "빛이 거울에 부딪혀 튕겨 나가는 현상을 무엇이라 할까요?", "빛의 반사", listOf("빛의 굴절", "빛의 분산", "빛의 흡수"), "입사각과 반사각이 같아 거울에 우리 모습이 비쳐요!"),
        ScienceQuestionTemplate(4, 4, MathTopic.SCIENCE_MATTER, "기온이 올라갈 때 기체의 부피는 어떻게 변할까요?", "커진다(팽창한다)", listOf("작아진다", "사라진다", "고체가 된다"), "찌그러진 탁구공을 뜨거운 물에 넣으면 안의 공기가 팽창해 펴져요!"),

        ScienceQuestionTemplate(5, 5, MathTopic.SCIENCE_LIFE, "현미경으로만 볼 수 있으며 요구르트나 김치 발효를 돕는 유익한 미생물은?", "세균(유산균)", listOf("바이러스", "곰팡이 독", "적조"), "우리 장 건강을 돕는 유산균처럼 이로운 세균도 많아요!"),
        ScienceQuestionTemplate(5, 5, MathTopic.SCIENCE_ENERGY, "뜨거운 국그릇에 쇠숟가락을 넣어 두면 손잡이까지 뜨거워지는 열의 이동 방식은?", "전도", listOf("대류", "복사", "증발"), "고체 물질을 따라 뜨거운 곳에서 차가운 곳으로 열이 직접 이동해요!"),
        ScienceQuestionTemplate(5, 5, MathTopic.SCIENCE_EARTH, "지구에서 가장 가까운 행성이 아니라, 태양계에서 가장 크고 대적점이 있는 행성은?", "목성", listOf("수성", "화성", "해왕성"), "태양계 행성 중 가장 거대한 가스 행성이에요!"),
        ScienceQuestionTemplate(5, 5, MathTopic.SCIENCE_MATTER, "탄산음료 속에 녹아 있으며 석회수를 뿌옇게 흐리게 만드는 기체는?", "이산화탄소", listOf("산소", "질소", "헬륨"), "톡 쏘는 탄산 거품이 바로 이산화탄소 기체예요!"),

        ScienceQuestionTemplate(6, 6, MathTopic.SCIENCE_ENERGY, "전류가 흐르는 코일 속에 철심을 넣어 전기가 통할 때만 자석이 되는 장치는?", "전자석", listOf("영구 자석", "건전지", "전구"), "전류의 세기를 조절해 자석의 세기를 바꿀 수 있어 크레인·스피커에 쓰여요!"),
        ScienceQuestionTemplate(6, 6, MathTopic.SCIENCE_LIFE, "식물의 잎이 햇빛을 받아 이산화탄소와 물로 양분(녹말)과 산소를 만드는 작용은?", "광합성", listOf("증산 작용", "호흡 작용", "발효"), "잎의 엽록체에서 일어나 지구 생명체에게 산소를 공급해요!"),
        ScienceQuestionTemplate(6, 6, MathTopic.SCIENCE_LIFE, "우리 몸에서 온몸으로 혈액을 보내는 펌프 역할을 하는 기관은?", "심장", listOf("폐", "위", "콩팥"), "심장이 쉬지 않고 박동해 동맥과 정맥으로 혈액을 순환시켜요!"),
        ScienceQuestionTemplate(6, 6, MathTopic.SCIENCE_EARTH, "달이 태양을 완전히 또는 부분적으로 가려 낮에 어두워지는 천문 현상은?", "일식", listOf("월식", "만조", "백야"), "태양 - 달 - 지구 순서로 일직선이 될 때 일어나요!"),

        // 과학 커리큘럼 추가 확충 (+24)
        ScienceQuestionTemplate(1, 1, MathTopic.SCIENCE_LIFE, "식물이 자라기 위해 햇빛과 함께 꼭 필요한 것은?", "물", listOf("설탕", "기름", "비누"), "화분에 물을 꾸준히 주어야 시들지 않고 잘 자라요!"),
        ScienceQuestionTemplate(1, 1, MathTopic.SCIENCE_MATTER, "얼음을 따뜻한 방에 오래 두면 녹아서 무엇으로 변할까요?", "물(액체)", listOf("돌", "모래", "소금"), "열을 받으면 고체 얼음이 액체 물로 녹아요!"),
        ScienceQuestionTemplate(1, 1, MathTopic.SCIENCE_EARTH, "밤하늘에서 모양이 초승달·반달·보름달로 계속 바뀌어 보이는 천체는?", "달", listOf("태양", "북극성", "화성"), "달이 지구 주위를 돌며 햇빛을 받는 부분이 달라져 보여요!"),
        ScienceQuestionTemplate(1, 1, MathTopic.SCIENCE_ENERGY, "우리 눈으로 색깔과 모양을 볼 수 있게 해 주는 감각 기관은?", "눈(시각)", listOf("코", "귀", "혀"), "빛이 눈에 들어와 물체의 색과 모양을 알아볼 수 있어요!"),

        ScienceQuestionTemplate(2, 2, MathTopic.SCIENCE_ENERGY, "자석에 달라붙는 물체로 알맞은 것은?", "철 클립", listOf("지우개", "나무젓가락", "플라스틱 자"), "자석은 철로 만들어진 물체를 강하게 끌어당겨요!"),
        ScienceQuestionTemplate(2, 2, MathTopic.SCIENCE_LIFE, "강아지나 고양이처럼 젖을 먹고 자라며 털로 덮여 있는 동물은?", "포유류", listOf("곤충", "어류", "파충류"), "알이 아니라 새끼를 낳아 돌보는 따뜻한 피 동물이에요!"),
        ScienceQuestionTemplate(2, 2, MathTopic.SCIENCE_EARTH, "하늘의 수증기가 높이 올라가 식어서 작은 물방울로 모여 떠 있는 것은?", "구름", listOf("지진", "화산", "운석"), "구름 속 물방울이 무거워지면 비나 눈이 되어 내려요!"),
        ScienceQuestionTemplate(2, 2, MathTopic.SCIENCE_MATTER, "설탕과 모래를 물에 넣었을 때 물에 녹지 않고 바닥에 가라앉는 것은?", "모래", listOf("설탕", "소금", "식용 색소"), "설탕은 물에 녹지만 모래는 물에 녹지 않아요!"),

        ScienceQuestionTemplate(3, 3, MathTopic.SCIENCE_LIFE, "배추흰나비의 한살이 순서로 올바른 것은?", "알 → 애벌레 → 번데기 → 어른벌레", listOf("알 → 번데기 → 애벌레 → 어른벌레", "애벌레 → 알 → 어른벌레 → 번데기", "어른벌레 → 번데기 → 애벌레 → 알"), "번데기 시기를 거치는 완전 탈바꿈을 해요!"),
        ScienceQuestionTemplate(3, 3, MathTopic.SCIENCE_MATTER, "공기처럼 일정한 모양과 부피가 없고 담긴 그릇을 가득 채우는 물질의 상태는?", "기체", listOf("고체", "액체", "얼음"), "풍선이나 타이어 속 공기가 대표적인 기체예요!"),
        ScienceQuestionTemplate(3, 3, MathTopic.SCIENCE_ENERGY, "물체가 세게 떨릴수록(진폭이 클수록) 소리는 어떻게 변할까요?", "큰 소리가 난다", listOf("작은 소리가 난다", "소리가 멈춘다", "색깔이 변한다"), "북을 세게 치면 진동 폭이 커져 큰 소리가 울려요!"),
        ScienceQuestionTemplate(3, 3, MathTopic.SCIENCE_EARTH, "강물 상류에서 하류로 내려갈수록 돌의 모양은 어떻게 변할까요?", "작고 둥글둥글해진다", listOf("더 크고 뾰족해진다", "네모 반듯해진다", "유리처럼 녹는다"), "흐르는 물에 굴러 부딪히며 모서리가 깎여 둥글어져요!"),

        ScienceQuestionTemplate(4, 4, MathTopic.SCIENCE_EARTH, "지진의 세기를 숫자로 나타낸 것을 무엇이라 할까요?", "규모(진도)", listOf("기압", "습도", "풍속"), "지진파가 전달하는 에너지 크기를 규모로 표시해요!"),
        ScienceQuestionTemplate(4, 4, MathTopic.SCIENCE_ENERGY, "볼록 거울을 자동차 사이드미러나 골목길 반사경에 쓰는 이유는?", "넓은 범위를 한눈에 볼 수 있어서", listOf("물체를 크게 확대해서", "빛을 모두 흡수해서", "색깔을 바꾸려고"), "볼록 거울은 물체가 작게 보이지만 시야가 아주 넓어져요!"),
        ScienceQuestionTemplate(4, 4, MathTopic.SCIENCE_LIFE, "식물의 잎 뒷면에 주로 있으며 수증기가 빠져나가는 작은 구멍은?", "기공", listOf("뿌리털", "꽃가루", "줄기껍질"), "기공을 통해 물이 수증기로 나가는 것을 증산 작용이라 해요!"),
        ScienceQuestionTemplate(4, 4, MathTopic.SCIENCE_MATTER, "물의 온도가 높아질수록 같은 양의 물에 소금이나 설탕은 보통 어떻게 될까요?", "더 많이 녹는다", listOf("전혀 녹지 않는다", "얼어붙는다", "기체로 날아간다"), "따뜻한 물일수록 용질 입자가 더 활발하게 섞여 잘 녹아요!"),

        ScienceQuestionTemplate(5, 5, MathTopic.SCIENCE_ENERGY, "방 안의 난방기를 아래쪽에 두면 따뜻한 공기가 위로 올라가고 찬 공기가 내려오는 열의 이동은?", "대류", listOf("전도", "복사", "반사"), "액체나 기체가 직접 이동하며 열을 전달하는 현상이에요!"),
        ScienceQuestionTemplate(5, 5, MathTopic.SCIENCE_MATTER, "레몬즙이나 식초처럼 신맛이 나고 푸른 리트머스 종이를 붉게 바꾸는 용액은?", "산성 용액", listOf("염기성 용액", "중성 용액", "순수한 물"), "반대로 비눗물·유리세정제 같은 염기성 용액은 붉은 리트머스 종이를 푸르게 바꿔요!"),
        ScienceQuestionTemplate(5, 5, MathTopic.SCIENCE_EARTH, "태양계 행성 중 아름다운 얼음과 암석 고리를 크게 두르고 있는 행성은?", "토성", listOf("수성", "금성", "화성"), "밀도가 물보다 낮아 거대한 바다에 띄우면 뜰 정도로 가벼운 가스 행성이에요!"),
        ScienceQuestionTemplate(5, 5, MathTopic.SCIENCE_LIFE, "생태계에서 햇빛으로 스스로 양분을 만드는 식물 같은 생물을 무엇이라 할까요?", "생산자", listOf("소비자", "분해자", "기생자"), "생산자(식물) → 소비자(동물) → 분해자(곰팡이·세균)로 이어져요!"),

        ScienceQuestionTemplate(6, 6, MathTopic.SCIENCE_ENERGY, "빛이 공기에서 물이나 유리로 비스듬히 들어갈 때 진행 방향이 꺾이는 현상은?", "빛의 굴절", listOf("빛의 반사", "빛의 직진", "빛의 소멸"), "물컵 속 빨대가 꺾여 보이거나 돋보기가 빛을 모으는 원리예요!"),
        ScienceQuestionTemplate(6, 6, MathTopic.SCIENCE_MATTER, "불이 붙어 타기(연소) 위해 꼭 필요한 3가지 조건은 탈 물질, 발화점 이상의 온도와 무엇일까요?", "산소", listOf("질소", "이산화탄소", "헬륨"), "이 중 하나만 없애도 불이 꺼지는데 이것이 소화의 원리예요!"),
        ScienceQuestionTemplate(6, 6, MathTopic.SCIENCE_LIFE, "우리 몸에서 들이마신 공기의 산소를 혈액에 전달하고 이산화탄소를 내보내는 기관은?", "폐(허파)", listOf("심장", "간", "소장"), "코 → 기관 → 기관지 → 폐로 이어지는 호흡 기관이에요!"),
        ScienceQuestionTemplate(6, 6, MathTopic.SCIENCE_EARTH, "지구가 하루에 한 바퀴씩 서쪽에서 동쪽으로 스스로 도는 운동을 무엇이라 할까요?", "지구의 자전", listOf("지구의 공전", "달의 공전", "대륙 이동"), "지구의 자전 때문에 낮과 밤이 생기고 태양과 별이 동쪽에서 떠요!")
    )

    private val byGrade: Map<Int, List<ScienceQuestionTemplate>> = (1..6).associateWith { g ->
        questionBank.filter { g in it.minGrade..it.maxGrade }.ifEmpty { questionBank }
    }

    fun generate(grade: Int): MathProblem {
        val safeGrade = grade.coerceIn(1, 6)
        val pool = byGrade[safeGrade] ?: questionBank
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
