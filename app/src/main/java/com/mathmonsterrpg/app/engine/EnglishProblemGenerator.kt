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
        // ===== 1학년 (10문제: 알파벳·동물·과일·색깔·인사) =====
        EnglishQuestionTemplate(1, 1, MathTopic.ENGLISH_VOCAB, "'Apple'은 무슨 뜻일까요?", "사과", listOf("바나나", "포도", "딸기"), "빨갛고 아삭아삭 맛있는 과일이에요!"),
        EnglishQuestionTemplate(1, 1, MathTopic.ENGLISH_VOCAB, "'고양이'를 영어로 하면?", "Cat", listOf("Dog", "Pig", "Bird"), "야옹~ 하고 우는 귀여운 동물이에요! (C로 시작)"),
        EnglishQuestionTemplate(1, 1, MathTopic.ENGLISH_VOCAB, "'강아지'를 영어로 하면?", "Dog", listOf("Cat", "Fox", "Cow"), "멍멍! 꼬리를 흔드는 친구예요! (D로 시작)"),
        EnglishQuestionTemplate(1, 1, MathTopic.ENGLISH_VOCAB, "'Blue'는 무슨 색일까요?", "파란색", listOf("빨간색", "노란색", "초록색"), "맑은 하늘과 바다의 색깔이에요!"),
        EnglishQuestionTemplate(1, 1, MathTopic.ENGLISH_EXPR, "'Hello'는 언제 쓰는 인사일까요?", "안녕!", listOf("고마워", "미안해", "잘 자"), "친구를 만났을 때 반갑게 건네는 인사예요!"),
        EnglishQuestionTemplate(1, 1, MathTopic.ENGLISH_VOCAB, "'Yellow'는 무슨 색일까요?", "노란색", listOf("검은색", "하얀색", "보라색"), "바나나와 병아리의 색깔이에요!"),
        EnglishQuestionTemplate(1, 1, MathTopic.ENGLISH_VOCAB, "'Fish'는 어떤 동물일까요?", "물고기", listOf("새", "곰", "사자"), "물속에서 지느러미로 헤엄쳐요!"),
        EnglishQuestionTemplate(1, 1, MathTopic.ENGLISH_VOCAB, "'Sun'은 무슨 뜻일까요?", "태양(해)", listOf("달", "별", "구름"), "낮에 하늘에서 반짝반짝 빛나요!"),
        EnglishQuestionTemplate(1, 1, MathTopic.ENGLISH_VOCAB, "숫자 'Seven'은 몇일까요?", "7", listOf("5", "6", "8"), "One, Two, Three, Four, Five, Six 다음 숫자예요!"),
        EnglishQuestionTemplate(1, 1, MathTopic.ENGLISH_EXPR, "'Goodbye'의 뜻은?", "잘 가!", listOf("어서 와", "고마워", "미안해"), "친구와 헤어질 때 손을 흔들며 하는 인사예요!"),

        // ===== 2학년 (10문제: 일상 단어 & 짧은 표현) =====
        EnglishQuestionTemplate(2, 2, MathTopic.ENGLISH_VOCAB, "'Book'은 무슨 뜻일까요?", "책", listOf("연필", "가방", "지우개"), "도서관에 아주 많이 꽂혀 있는 것이에요!"),
        EnglishQuestionTemplate(2, 2, MathTopic.ENGLISH_VOCAB, "'Rabbit'은 어떤 동물일까요?", "토끼", listOf("사자", "곰", "원숭이"), "귀가 길고 깡총깡총 뛰어다니는 동물이에요!"),
        EnglishQuestionTemplate(2, 2, MathTopic.ENGLISH_EXPR, "'Thank you'의 뜻은?", "고마워요", listOf("배고파요", "안녕히 가세요", "축하해요"), "친구가 도와주었을 때 하는 말이에요!"),
        EnglishQuestionTemplate(2, 2, MathTopic.ENGLISH_VOCAB, "'Happy'는 어떤 기분일까요?", "행복한", listOf("슬픈", "화난", "졸린"), "생일 선물을 받았을 때처럼 기분 좋을 때 써요!"),
        EnglishQuestionTemplate(2, 2, MathTopic.ENGLISH_EXPR, "'Good morning'은 언제 하는 인사일까요?", "아침 인사", listOf("밤 인사", "사과할 때", "축하할 때"), "해가 뜨는 아침에 만났을 때 하는 인사예요!"),
        EnglishQuestionTemplate(2, 2, MathTopic.ENGLISH_VOCAB, "'Milk'는 무엇일까요?", "우유", listOf("주스", "물", "빵"), "하얗고 고소하며 뼈를 튼튼하게 해줘요!"),
        EnglishQuestionTemplate(2, 2, MathTopic.ENGLISH_VOCAB, "'Flower'는 무슨 뜻일까요?", "꽃", listOf("나무", "돌", "바람"), "봄이 되면 알록달록 예쁘게 피어나요!"),
        EnglishQuestionTemplate(2, 2, MathTopic.ENGLISH_EXPR, "'I'm sorry'는 언제 하는 말일까요?", "미안해요", listOf("배불러요", "반가워요", "좋아요"), "실수했을 때 정중하게 사과하는 표현이에요!"),
        EnglishQuestionTemplate(2, 2, MathTopic.ENGLISH_VOCAB, "'Elephant'는 어떤 동물일까요?", "코끼리", listOf("기린", "호랑이", "거북이"), "코가 아주 길고 귀가 큰 동물이에요!"),
        EnglishQuestionTemplate(2, 2, MathTopic.ENGLISH_VOCAB, "'Green'은 무슨 색일까요?", "초록색", listOf("주황색", "분홍색", "갈색"), "나뭇잎과 풀밭의 색깔이에요!"),

        // ===== 3학년 (12문제, 난이도 상향: 정규 영어 시작·동작·가족·can 표현) =====
        EnglishQuestionTemplate(3, 3, MathTopic.ENGLISH_VOCAB, "'School'은 무슨 뜻일까요?", "학교", listOf("병원", "공원", "시장"), "매일 아침 친구들과 공부하러 가는 곳이에요!"),
        EnglishQuestionTemplate(3, 3, MathTopic.ENGLISH_EXPR, "'How are you?'에 알맞은 대답은?", "I'm fine, thank you.", listOf("It's a pencil.", "Yes, I can.", "It's 3 o'clock."), "기분이 어떤지 물어보는 인사예요!"),
        EnglishQuestionTemplate(3, 3, MathTopic.ENGLISH_VOCAB, "'Teacher'는 누구를 뜻할까요?", "선생님", listOf("의사", "요리사", "소방관"), "학교에서 우리를 가르쳐 주시는 분이에요!"),
        EnglishQuestionTemplate(3, 3, MathTopic.ENGLISH_EXPR, "'What's this?'에 알맞은 대답은?", "It's an eraser.", listOf("I'm ten years old.", "I like pizza.", "Yes, I do."), "가까이 있는 물건이 무엇인지 묻는 질문이에요!"),
        EnglishQuestionTemplate(3, 3, MathTopic.ENGLISH_EXPR, "'Can you swim?'의 뜻은?", "수영할 수 있니?", listOf("수영을 좋아하니?", "어디서 수영하니?", "수영장이 어디니?"), "Can은 '~할 수 있다'라는 능력을 물을 때 써요!"),
        EnglishQuestionTemplate(3, 3, MathTopic.ENGLISH_VOCAB, "'Hungry'는 어떤 상태일까요?", "배고픈", listOf("목마른", "추운", "피곤한"), "밥 먹을 시간이 되어 꼬르륵 소리가 날 때 써요!"),
        EnglishQuestionTemplate(3, 3, MathTopic.ENGLISH_EXPR, "'Open the window, please.'의 뜻은?", "창문을 열어 주세요.", listOf("문을 닫아 주세요.", "책을 펴 주세요.", "자리에 앉아 주세요."), "Open(열다) + window(창문)을 합쳐 생각해 보세요!"),
        EnglishQuestionTemplate(3, 3, MathTopic.ENGLISH_VOCAB, "'Breakfast'는 어느 끼니일까요?", "아침 식사", listOf("점심 식사", "저녁 식사", "간식"), "아침에 일어나서 먹는 첫 번째 식사예요!"),
        EnglishQuestionTemplate(3, 3, MathTopic.ENGLISH_EXPR, "'How many apples?'는 무엇을 묻는 말일까요?", "사과가 몇 개인가요?", listOf("사과가 맛있나요?", "사과가 무슨 색인가요?", "사과가 얼마인가요?"), "How many는 셀 수 있는 것의 개수를 물을 때 써요!"),
        EnglishQuestionTemplate(3, 3, MathTopic.ENGLISH_VOCAB, "'Cloudy'는 어떤 날씨일까요?", "흐린", listOf("맑은", "눈 오는", "바람 부는"), "Cloud(구름)가 하늘에 가득 낀 날씨예요!"),
        EnglishQuestionTemplate(3, 3, MathTopic.ENGLISH_EXPR, "'Nice to meet you.'의 뜻은?", "만나서 반가워요.", listOf("또 만나요.", "조심히 가세요.", "축하해요."), "처음 만난 사람에게 반갑게 건네는 인사예요!"),
        EnglishQuestionTemplate(3, 3, MathTopic.ENGLISH_VOCAB, "'Sister'는 가족 중 누구일까요?", "언니·누나·여동생", listOf("형·오빠·남동생", "삼촌", "할머니"), "여자 형제를 부르는 영어 단어예요!"),

        // ===== 4학년 (12문제, 난이도 상향: 요일·시간·장소·현재진행형·소유격) =====
        EnglishQuestionTemplate(4, 4, MathTopic.ENGLISH_VOCAB, "'수요일'을 영어로 하면?", "Wednesday", listOf("Monday", "Tuesday", "Thursday"), "월(Mon)-화(Tue) 다음 세 번째 요일이에요!"),
        EnglishQuestionTemplate(4, 4, MathTopic.ENGLISH_VOCAB, "'목요일'을 영어로 하면?", "Thursday", listOf("Tuesday", "Friday", "Saturday"), "수요일(Wednesday) 다음 날로 Th로 시작해요!"),
        EnglishQuestionTemplate(4, 4, MathTopic.ENGLISH_VOCAB, "'Library'는 어떤 장소일까요?", "도서관", listOf("식당", "우체국", "은행"), "조용히 책을 읽고 빌릴 수 있는 곳이에요!"),
        EnglishQuestionTemplate(4, 4, MathTopic.ENGLISH_VOCAB, "'Delicious'의 뜻은?", "맛있는", listOf("시끄러운", "무거운", "차가운"), "음식이 정말 꿀맛일 때 쓰는 형용사예요!"),
        EnglishQuestionTemplate(4, 4, MathTopic.ENGLISH_EXPR, "'What time is it?'에 알맞은 대답은?", "It's seven thirty.", listOf("It's sunny.", "It's Monday.", "It's mine."), "시간을 물었으니 몇 시 몇 분인지 답해야 해요!"),
        EnglishQuestionTemplate(4, 4, MathTopic.ENGLISH_EXPR, "빈칸에 알맞은 말: 'He ___ reading a book now.'", "is", listOf("am", "are", "do"), "He(그)와 함께 쓰는 be동사로 현재진행형(~하는 중이다)을 만들어요!"),
        EnglishQuestionTemplate(4, 4, MathTopic.ENGLISH_EXPR, "'Whose bag is this?'의 뜻은?", "이것은 누구의 가방인가요?", listOf("이 가방은 얼마인가요?", "가방이 어디 있나요?", "가방이 몇 개인가요?"), "Whose는 '누구의' 주인을 물을 때 쓰는 의문사예요!"),
        EnglishQuestionTemplate(4, 4, MathTopic.ENGLISH_VOCAB, "'Hospital'은 어떤 장소일까요?", "병원", listOf("경찰서", "박물관", "공항"), "몸이 아플 때 의사 선생님을 만나러 가는 곳이에요!"),
        EnglishQuestionTemplate(4, 4, MathTopic.ENGLISH_EXPR, "'How much is this cap?'은 무엇을 묻는 말일까요?", "이 모자는 얼마인가요?", listOf("이 모자는 누구 건가요?", "이 모자는 큰가요?", "모자가 몇 개인가요?"), "How much는 물건의 가격을 물어볼 때 써요!"),
        EnglishQuestionTemplate(4, 4, MathTopic.ENGLISH_VOCAB, "'Autumn(Fall)'은 어느 계절일까요?", "가을", listOf("봄", "여름", "겨울"), "나뭇잎이 떨어지는(Fall) 계절이에요!"),
        EnglishQuestionTemplate(4, 4, MathTopic.ENGLISH_EXPR, "'Don't run in the hallway.'의 뜻은?", "복도에서 뛰지 마세요.", listOf("복도에서 노래하세요.", "교실에서 공부하세요.", "운동장에서 뛰세요."), "Don't + 동사는 '~하지 마세요'라는 금지 표현이에요!"),
        EnglishQuestionTemplate(4, 4, MathTopic.ENGLISH_VOCAB, "'Thirsty'는 어떤 상태일까요?", "목마른", listOf("배고픈", "화난", "행복한"), "시원한 물이 마시고 싶을 때 쓰는 단어예요!"),

        // ===== 5학년 (12문제, 난이도 상향: 3인칭 단수·전치사·조동사·어휘) =====
        EnglishQuestionTemplate(5, 5, MathTopic.ENGLISH_EXPR, "빈칸에 알맞은 말: 'She ___ to school every day.'", "goes", listOf("go", "going", "went"), "주어가 She(3인칭 단수)이고 현재 반복되는 습관이에요!"),
        EnglishQuestionTemplate(5, 5, MathTopic.ENGLISH_EXPR, "빈칸에 알맞은 말: '___ your brother like music?'", "Does", listOf("Do", "Is", "Are"), "주어가 your brother(3인칭 단수)이고 일반동사 like의 의문문이에요!"),
        EnglishQuestionTemplate(5, 5, MathTopic.ENGLISH_EXPR, "'Where is the museum?'의 뜻은?", "박물관은 어디에 있나요?", listOf("박물관은 언제 열어요?", "박물관이 재미있나요?", "박물관에 누가 있나요?"), "Where는 '어디에' 장소를 물을 때 써요!"),
        EnglishQuestionTemplate(5, 5, MathTopic.ENGLISH_VOCAB, "'Between A and B'에서 'Between'의 뜻은?", "~ 사이에", listOf("~ 위에", "~ 아래에", "~ 뒤에"), "은행과 우체국 '사이에' 있다고 말할 때 쓰는 전치사예요!"),
        EnglishQuestionTemplate(5, 5, MathTopic.ENGLISH_VOCAB, "'Important'의 뜻은?", "중요한", listOf("위험한", "심심한", "어려운"), "꼭 기억해야 할 만큼 가치 있다는 뜻이에요!"),
        EnglishQuestionTemplate(5, 5, MathTopic.ENGLISH_VOCAB, "'Different'의 반대말은?", "Same", listOf("Fast", "Tall", "Easy"), "Different는 '다른', 반대말은 '같은(Same)'이에요!"),
        EnglishQuestionTemplate(5, 5, MathTopic.ENGLISH_EXPR, "'Excuse me'는 언제 사용할까요?", "실례합니다", listOf("천만에요", "잘 먹겠습니다", "생일 축하해"), "길을 묻거나 양해를 구할 때 정중하게 써요!"),
        EnglishQuestionTemplate(5, 5, MathTopic.ENGLISH_VOCAB, "'Always'의 반대말로 '전혀 ~않다'는?", "Never", listOf("Often", "Usually", "Sometimes"), "Always(항상)의 정반대 빈도부사예요!"),
        EnglishQuestionTemplate(5, 5, MathTopic.ENGLISH_EXPR, "'Go straight and turn left.'의 뜻은?", "똑바로 가서 왼쪽으로 도세요.", listOf("뒤로 돌아 오른쪽으로 가세요.", "여기서 멈춰 서세요.", "횡단보도를 건너세요."), "straight(똑바로) + turn left(왼쪽으로 돌다)예요!"),
        EnglishQuestionTemplate(5, 5, MathTopic.ENGLISH_VOCAB, "'Dangerous'의 반대말은?", "Safe", listOf("Heavy", "Loud", "Dark"), "Dangerous는 '위험한', 반대말은 '안전한(Safe)'이에요!"),
        EnglishQuestionTemplate(5, 5, MathTopic.ENGLISH_EXPR, "'What do you want to be?'의 뜻은?", "장래에 무엇이 되고 싶니?", listOf("무엇을 먹고 싶니?", "어디에 가고 싶니?", "언제 일어나니?"), "want to be는 '~가 되고 싶다'는 장래 희망 표현이에요!"),
        EnglishQuestionTemplate(5, 5, MathTopic.ENGLISH_VOCAB, "'Practice'의 뜻은?", "연습하다", listOf("약속하다", "준비하다", "기억하다"), "피아노나 영어를 매일 꾸준히 '연습하다'는 뜻이에요!"),

        // ===== 6학년 (12문제, 난이도 상향: 불규칙 과거·비교급/최상급·조동사·중학 대비 어휘) =====
        EnglishQuestionTemplate(6, 6, MathTopic.ENGLISH_EXPR, "빈칸에 알맞은 말: 'I ___ to Jeju last summer.'", "went", listOf("go", "goes", "going"), "last summer(지난여름)는 과거이므로 go의 불규칙 과거형을 써요!"),
        EnglishQuestionTemplate(6, 6, MathTopic.ENGLISH_EXPR, "빈칸에 알맞은 말: 'She ___ a delicious cake yesterday.'", "ate", listOf("eat", "eats", "eated"), "eat(먹다)의 불규칙 과거형은 ate예요!"),
        EnglishQuestionTemplate(6, 6, MathTopic.ENGLISH_EXPR, "빈칸에 알맞은 말: 'Tom is ___ than Minho.'", "taller", listOf("tall", "tallest", "talls"), "than(~보다)이 있으면 비교급(-er)을 써요!"),
        EnglishQuestionTemplate(6, 6, MathTopic.ENGLISH_EXPR, "빈칸에 알맞은 말: 'This is the ___ mountain in Korea.'", "highest", listOf("high", "higher", "more high"), "the + 최상급(-est)으로 '가장 높은'을 표현해요!"),
        EnglishQuestionTemplate(6, 6, MathTopic.ENGLISH_VOCAB, "'Environment'의 뜻은?", "환경", listOf("발명", "축제", "운동"), "지구를 지키기 위해 보호해야 하는 자연과 주변이에요!"),
        EnglishQuestionTemplate(6, 6, MathTopic.ENGLISH_VOCAB, "'Protect'의 뜻은?", "보호하다", listOf("발견하다", "설명하다", "포기하다"), "Protect the Earth(지구를 보호하다)처럼 쓰여요!"),
        EnglishQuestionTemplate(6, 6, MathTopic.ENGLISH_EXPR, "빈칸에 알맞은 말: 'We ___ save water for the Earth.'", "should", listOf("did", "were", "does"), "'~해야 한다'라는 조언·의무를 나타내는 조동사예요!"),
        EnglishQuestionTemplate(6, 6, MathTopic.ENGLISH_EXPR, "빈칸에 알맞은 말: 'We ___ visit Busan tomorrow.'", "will", listOf("did", "was", "were"), "tomorrow(내일)는 미래를 나타내므로 조동사 will을 써요!"),
        EnglishQuestionTemplate(6, 6, MathTopic.ENGLISH_VOCAB, "'Buy(사다)'의 과거형은?", "bought", listOf("buyed", "brought", "built"), "불규칙 변화 동사로, b-o-u-g-h-t로 써요!"),
        EnglishQuestionTemplate(6, 6, MathTopic.ENGLISH_VOCAB, "'Experience'의 뜻은?", "경험", listOf("실험", "설명", "표현"), "여행이나 활동을 통해 직접 겪어 보는 '경험'이에요!"),
        EnglishQuestionTemplate(6, 6, MathTopic.ENGLISH_EXPR, "'Why are you late?'에 알맞은 대답 시작 말은?", "Because...", listOf("Where...", "When...", "Who..."), "Why(왜)로 물으면 Because(왜냐하면)로 대답해요!"),
        EnglishQuestionTemplate(6, 6, MathTopic.ENGLISH_VOCAB, "'Ancient'의 뜻은?", "고대의(아주 옛날의)", listOf("현대의", "미래의", "평범한"), "Ancient Egypt(고대 이집트)처럼 아주 오래된 시대를 뜻해요!"),

        // ===== 추가 확충 문제 (1~6학년 +34문제 → 총 102문제) =====
        EnglishQuestionTemplate(1, 1, MathTopic.ENGLISH_VOCAB, "'Red'는 무슨 색일까요?", "빨간색", listOf("파란색", "초록색", "노란색"), "딸기와 소방차의 색깔이에요!"),
        EnglishQuestionTemplate(1, 1, MathTopic.ENGLISH_VOCAB, "'Bird'는 어떤 동물일까요?", "새", listOf("개구리", "토끼", "사자"), "날개로 하늘을 훨훨 날아다녀요!"),
        EnglishQuestionTemplate(1, 1, MathTopic.ENGLISH_VOCAB, "숫자 'Ten'은 몇일까요?", "10", listOf("8", "9", "12"), "양손 손가락을 모두 합친 수예요!"),
        EnglishQuestionTemplate(1, 1, MathTopic.ENGLISH_VOCAB, "'Water'는 무엇일까요?", "물", listOf("불", "바람", "돌"), "목이 마를 때 시원하게 마셔요!"),

        EnglishQuestionTemplate(2, 2, MathTopic.ENGLISH_VOCAB, "'Banana'는 어떤 과일일까요?", "바나나", listOf("사과", "배", "수박"), "노랗고 길쭉하며 원숭이가 좋아해요!"),
        EnglishQuestionTemplate(2, 2, MathTopic.ENGLISH_VOCAB, "'Star'는 밤하늘의 무엇일까요?", "별", listOf("구름", "비", "바람"), "밤하늘에서 반짝반짝 빛나요!"),
        EnglishQuestionTemplate(2, 2, MathTopic.ENGLISH_VOCAB, "'Friend'의 뜻은?", "친구", listOf("선생님", "부모님", "이웃"), "학교에서 함께 놀고 공부하는 소중한 친구예요!"),
        EnglishQuestionTemplate(2, 2, MathTopic.ENGLISH_EXPR, "'Good night'은 언제 하는 인사일까요?", "잘 자요(밤 인사)", listOf("아침 인사", "점심 인사", "생일 축하"), "잠자리에 들기 전에 하는 인사예요!"),

        EnglishQuestionTemplate(3, 3, MathTopic.ENGLISH_VOCAB, "'Desk'는 교실의 무엇일까요?", "책상", listOf("칠판", "창문", "시계"), "책을 펴고 공부하는 책상이에요!"),
        EnglishQuestionTemplate(3, 3, MathTopic.ENGLISH_VOCAB, "'Chair'는 무엇일까요?", "의자", listOf("책상", "문", "지우개"), "앉아서 공부할 때 사용하는 의자예요!"),
        EnglishQuestionTemplate(3, 3, MathTopic.ENGLISH_EXPR, "'Sit down, please.'의 뜻은?", "앉아 주세요.", listOf("일어나 주세요.", "나가 주세요.", "조용히 해 주세요."), "Sit(앉다) + down(아래로)을 생각해 보세요!"),
        EnglishQuestionTemplate(3, 3, MathTopic.ENGLISH_EXPR, "'I can ride a bike.'의 뜻은?", "나는 자전거를 탈 수 있어요.", listOf("나는 버스를 타요.", "나는 자전거를 샀어요.", "나는 수영을 잘해요."), "ride a bike는 '자전거를 타다'예요!"),
        EnglishQuestionTemplate(3, 3, MathTopic.ENGLISH_VOCAB, "'Snowy'는 어떤 날씨일까요?", "눈이 오는", listOf("비가 오는", "맑은", "더운"), "Snow(눈)가 펑펑 내리는 겨울 날씨예요!"),
        EnglishQuestionTemplate(3, 3, MathTopic.ENGLISH_VOCAB, "'Brother'는 가족 중 누구일까요?", "형·오빠·남동생", listOf("언니·누나", "엄마", "이모"), "남자 형제를 부르는 영어 단어예요!"),

        EnglishQuestionTemplate(4, 4, MathTopic.ENGLISH_VOCAB, "'화요일'을 영어로 하면?", "Tuesday", listOf("Thursday", "Monday", "Saturday"), "월요일(Monday) 바로 다음 날이에요!"),
        EnglishQuestionTemplate(4, 4, MathTopic.ENGLISH_VOCAB, "'토요일'을 영어로 하면?", "Saturday", listOf("Sunday", "Friday", "Wednesday"), "주말의 첫 번째 날이에요!"),
        EnglishQuestionTemplate(4, 4, MathTopic.ENGLISH_EXPR, "빈칸에 알맞은 말: 'They ___ playing soccer.'", "are", listOf("is", "am", "does"), "주어가 They(그들, 복수)일 때 쓰는 be동사예요!"),
        EnglishQuestionTemplate(4, 4, MathTopic.ENGLISH_VOCAB, "'Post office'는 어떤 장소일까요?", "우체국", listOf("소방서", "은행", "도서관"), "편지나 택배를 보내는 곳이에요!"),
        EnglishQuestionTemplate(4, 4, MathTopic.ENGLISH_EXPR, "'What day is it today?'는 무엇을 묻는 말일까요?", "오늘 무슨 요일인가요?", listOf("오늘 날씨가 어때요?", "지금 몇 시인가요?", "오늘 몇 월인가요?"), "day는 요일을 물어볼 때 써요!"),
        EnglishQuestionTemplate(4, 4, MathTopic.ENGLISH_VOCAB, "'Expensive'의 반대말은?", "Cheap", listOf("Big", "Fast", "New"), "Expensive(비싼)의 반대말은 '값싼(Cheap)'이에요!"),

        EnglishQuestionTemplate(5, 5, MathTopic.ENGLISH_EXPR, "빈칸에 알맞은 말: 'He ___ not like carrots.'", "does", listOf("do", "is", "are"), "3인칭 단수 He의 일반동사 부정문에는 does not(doesn't)을 써요!"),
        EnglishQuestionTemplate(5, 5, MathTopic.ENGLISH_VOCAB, "'Behind'의 뜻은?", "~ 뒤에", listOf("~ 앞에", "~ 옆에", "~ 안에"), "in front of(~앞에)의 반대 전치사예요!"),
        EnglishQuestionTemplate(5, 5, MathTopic.ENGLISH_VOCAB, "'Usually'는 어느 정도의 빈도를 뜻할까요?", "보통(대개)", listOf("결코 ~않다", "가끔", "항상 100%"), "Always(항상) 바로 아래 빈도부사로 '보통, 대개'를 뜻해요!"),
        EnglishQuestionTemplate(5, 5, MathTopic.ENGLISH_VOCAB, "'Hobby'의 뜻은?", "취미", listOf("숙제", "직업", "약속"), "여가 시간에 즐겨 하는 활동(독서·그림 등)을 말해요!"),
        EnglishQuestionTemplate(5, 5, MathTopic.ENGLISH_EXPR, "'How often do you exercise?'는 무엇을 묻는 말일까요?", "얼마나 자주 운동하나요?", listOf("어디서 운동하나요?", "누구와 운동하나요?", "무슨 운동을 좋아하나요?"), "How often은 횟수·빈도(얼마나 자주)를 물어요!"),
        EnglishQuestionTemplate(5, 5, MathTopic.ENGLISH_VOCAB, "'Science'는 어느 과목일까요?", "과학", listOf("사회", "미술", "체육"), "실험과 자연을 배우는 과목이에요!"),
        EnglishQuestionTemplate(5, 5, MathTopic.ENGLISH_VOCAB, "'Heavy'의 반대말은?", "Light", listOf("Strong", "Tall", "Long"), "Heavy(무거운)의 반대말은 '가벼운(Light)'이에요!"),

        EnglishQuestionTemplate(6, 6, MathTopic.ENGLISH_VOCAB, "'Write(쓰다)'의 불규칙 과거형은?", "wrote", listOf("writed", "written", "writing"), "I wrote a letter yesterday(어제 편지를 썼다)처럼 써요!"),
        EnglishQuestionTemplate(6, 6, MathTopic.ENGLISH_VOCAB, "'See(보다)'의 불규칙 과거형은?", "saw", listOf("seed", "seen", "seeing"), "I saw a rainbow(무지개를 보았다)처럼 써요!"),
        EnglishQuestionTemplate(6, 6, MathTopic.ENGLISH_EXPR, "빈칸에 알맞은 말: 'This book is ___ interesting than that one.'", "more", listOf("most", "much", "many"), "긴 형용사(interesting)의 비교급은 앞에 more를 붙여요!"),
        EnglishQuestionTemplate(6, 6, MathTopic.ENGLISH_VOCAB, "'Recycle'의 뜻은?", "재활용하다", listOf("버리다", "오염시키다", "만들다"), "플라스틱과 종이를 분리배출해 다시 쓰는 것을 말해요!"),
        EnglishQuestionTemplate(6, 6, MathTopic.ENGLISH_VOCAB, "'Culture'의 뜻은?", "문화", listOf("역사", "기후", "경제"), "Korean culture(한국 문화)처럼 한 나라의 생활 양식을 뜻해요!"),
        EnglishQuestionTemplate(6, 6, MathTopic.ENGLISH_EXPR, "'You must wear a seatbelt.'에서 'must'의 뜻은?", "반드시 ~해야 한다", listOf("~할지도 모른다", "~할 수 없다", "~하지 마라"), "강한 의무나 규칙을 나타낼 때 쓰는 조동사예요!"),
        EnglishQuestionTemplate(6, 6, MathTopic.ENGLISH_VOCAB, "'Success'의 뜻은?", "성공", listOf("실패", "도전", "비밀"), "열심히 노력해 목표를 이룬 '성공'을 뜻해요!"),

        // 추가 커리큘럼 영어 문제 (+18)
        EnglishQuestionTemplate(1, 1, MathTopic.ENGLISH_VOCAB, "'Star'의 뜻은 무엇일까요?", "별", listOf("구름", "비", "바람"), "밤하늘에 반짝이는 '별(Star)'이에요!"),
        EnglishQuestionTemplate(1, 1, MathTopic.ENGLISH_VOCAB, "'Milk'의 뜻은 무엇일까요?", "우유", listOf("주스", "물", "빵"), "키가 쑥쑥 크는 하얀 '우유(Milk)'예요!"),
        EnglishQuestionTemplate(1, 1, MathTopic.ENGLISH_EXPR, "아침에 만났을 때 하는 영어 인사는?", "Good morning!", listOf("Good night!", "See you!", "Thank you!"), "Morning은 '아침'을 뜻해요!"),

        EnglishQuestionTemplate(2, 2, MathTopic.ENGLISH_VOCAB, "'Rainbow'의 뜻은?", "무지개", listOf("번개", "눈송이", "태풍"), "Rain(비) + Bow(활) = 비 온 뒤 뜨는 무지개예요!"),
        EnglishQuestionTemplate(2, 2, MathTopic.ENGLISH_VOCAB, "'Library'의 뜻은?", "도서관", listOf("병원", "공원", "식당"), "책을 빌려 읽는 조용한 '도서관'이에요!"),
        EnglishQuestionTemplate(2, 2, MathTopic.ENGLISH_EXPR, "'How old are you?'는 무엇을 묻는 말일까요?", "몇 살인가요?", listOf("이름이 무엇인가요?", "어디에 사나요?", "기분이 어떤가요?"), "I'm nine years old처럼 나이를 대답해요!"),

        EnglishQuestionTemplate(3, 3, MathTopic.ENGLISH_VOCAB, "'Wednesday'는 무슨 요일일까요?", "수요일", listOf("월요일", "화요일", "목요일"), "Mon(월)-Tue(화)-Wed(수)-Thu(목)-Fri(금) 순서예요!"),
        EnglishQuestionTemplate(3, 3, MathTopic.ENGLISH_VOCAB, "'Autumn(Fall)'은 어느 계절일까요?", "가을", listOf("봄", "여름", "겨울"), "단풍이 떨어지는(Fall) 계절 '가을'이에요!"),
        EnglishQuestionTemplate(3, 3, MathTopic.ENGLISH_EXPR, "'Can you swim?'에 '응, 할 수 있어'라고 답하려면?", "Yes, I can.", listOf("No, I can.", "Yes, I do.", "Yes, I am."), "Can으로 물으면 can으로 대답해요!"),

        EnglishQuestionTemplate(4, 4, MathTopic.ENGLISH_VOCAB, "'Breakfast'의 뜻은?", "아침 식사", listOf("점심 식사", "저녁 식사", "간식"), "아침(Breakfast), 점심(Lunch), 저녁(Dinner)이에요!"),
        EnglishQuestionTemplate(4, 4, MathTopic.ENGLISH_VOCAB, "'Dangerous'의 뜻은?", "위험한", listOf("안전한", "재미있는", "친절한"), "반대말은 '안전한(Safe)'이에요!"),
        EnglishQuestionTemplate(4, 4, MathTopic.ENGLISH_EXPR, "'What time is it?'의 뜻은?", "지금 몇 시인가요?", listOf("오늘 무슨 요일인가요?", "날씨가 어떤가요?", "얼마인가요?"), "It's three o'clock처럼 시간을 알려줘요!"),

        EnglishQuestionTemplate(5, 5, MathTopic.ENGLISH_VOCAB, "'Environment'의 뜻은?", "환경", listOf("발명", "우주", "역사"), "We should protect the environment(우리는 환경을 보호해야 해요)!"),
        EnglishQuestionTemplate(5, 5, MathTopic.ENGLISH_VOCAB, "'Delicious'의 뜻은?", "맛있는", listOf("매운", "차가운", "배고픈"), "This pizza is delicious(이 피자는 정말 맛있어요)!"),
        EnglishQuestionTemplate(5, 5, MathTopic.ENGLISH_EXPR, "'Where is the subway station?'은 무엇을 묻는 말일까요?", "지하철역이 어디에 있나요?", listOf("지하철이 몇 시에 오나요?", "표를 어디서 사나요?", "누가 기차를 타나요?"), "Where는 장소를 물을 때 쓰는 의문사예요!"),

        EnglishQuestionTemplate(6, 6, MathTopic.ENGLISH_VOCAB, "'Go(가다)'의 불규칙 과거형은?", "went", listOf("goed", "gone", "going"), "I went to Jeju Island last summer처럼 써요!"),
        EnglishQuestionTemplate(6, 6, MathTopic.ENGLISH_VOCAB, "'Experience'의 뜻은?", "경험", listOf("약속", "비밀", "규칙"), "It was a great experience(정말 멋진 경험이었어요)!"),
        EnglishQuestionTemplate(6, 6, MathTopic.ENGLISH_EXPR, "빈칸에 알맞은 말: 'She is the ___ student in our class.'", "tallest", listOf("taller", "tall", "more tall"), "정관사 the 뒤에는 가장 ~한을 뜻하는 최상급(-est)을 써요!"),

        // 영어 커리큘럼 추가 확충 (+24)
        EnglishQuestionTemplate(1, 1, MathTopic.ENGLISH_VOCAB, "'Sun'의 뜻은 무엇일까요?", "태양(해)", listOf("달", "별", "비"), "하늘에서 반짝이는 '해(Sun)'예요!"),
        EnglishQuestionTemplate(1, 1, MathTopic.ENGLISH_VOCAB, "'Fish'의 뜻은 무엇일까요?", "물고기", listOf("새", "토끼", "사자"), "물속을 헤엄치는 '물고기(Fish)'예요!"),
        EnglishQuestionTemplate(1, 1, MathTopic.ENGLISH_VOCAB, "'Green'은 어떤 색깔일까요?", "초록색", listOf("빨간색", "파란색", "노란색"), "나뭇잎과 풀밭 색깔 '초록색'이에요!"),
        EnglishQuestionTemplate(1, 1, MathTopic.ENGLISH_EXPR, "고마움을 표현할 때 쓰는 영어 인사는?", "Thank you!", listOf("I'm sorry!", "Good night!", "Sit down!"), "상대방이 'You're welcome(천만에요)'이라고 답해 줘요!"),

        EnglishQuestionTemplate(2, 2, MathTopic.ENGLISH_VOCAB, "'School'의 뜻은?", "학교", listOf("병원", "시장", "바다"), "친구들과 공부하는 '학교(School)'예요!"),
        EnglishQuestionTemplate(2, 2, MathTopic.ENGLISH_VOCAB, "'Happy'의 반대말은?", "Sad", listOf("Good", "Big", "Fast"), "Happy(행복한)의 반대말은 '슬픈(Sad)'이에요!"),
        EnglishQuestionTemplate(2, 2, MathTopic.ENGLISH_VOCAB, "'Winter'는 어느 계절일까요?", "겨울", listOf("봄", "여름", "가을"), "눈이 내리고 추운 계절 '겨울(Winter)'이에요!"),
        EnglishQuestionTemplate(2, 2, MathTopic.ENGLISH_EXPR, "'Nice to meet you.'의 뜻은?", "만나서 반가워요.", listOf("안녕히 가세요.", "이름이 뭐예요?", "미안해요."), "처음 만난 사람에게 반갑게 건네는 인사예요!"),

        EnglishQuestionTemplate(3, 3, MathTopic.ENGLISH_VOCAB, "'Friday'는 무슨 요일일까요?", "금요일", listOf("월요일", "수요일", "일요일"), "목요일(Thursday) 다음은 즐거운 '금요일(Friday)'이에요!"),
        EnglishQuestionTemplate(3, 3, MathTopic.ENGLISH_VOCAB, "'Kitchen'은 집 안의 어느 공간일까요?", "부엌(주방)", listOf("침실", "화장실", "거실"), "맛있는 요리를 만드는 '부엌(Kitchen)'이에요!"),
        EnglishQuestionTemplate(3, 3, MathTopic.ENGLISH_VOCAB, "'Cloudy'는 어떤 날씨일까요?", "흐린", listOf("맑은", "눈 오는", "더운"), "Cloud(구름)에 y를 붙여 '구름 낀·흐린'이 돼요!"),
        EnglishQuestionTemplate(3, 3, MathTopic.ENGLISH_EXPR, "'Do you like apples?'에 '아니, 안 좋아해'라고 답하려면?", "No, I don't.", listOf("No, I am not.", "No, I can't.", "Yes, I don't."), "Do로 물으면 do / don't로 대답해요!"),

        EnglishQuestionTemplate(4, 4, MathTopic.ENGLISH_VOCAB, "'Hospital'의 뜻은?", "병원", listOf("박물관", "도서관", "우체국"), "아플 때 의사 선생님을 만나는 '병원'이에요!"),
        EnglishQuestionTemplate(4, 4, MathTopic.ENGLISH_VOCAB, "'Expensive'의 뜻은?", "비싼", listOf("싼", "빠른", "가벼운"), "반대말은 '싼(Cheap)'이에요!"),
        EnglishQuestionTemplate(4, 4, MathTopic.ENGLISH_VOCAB, "'Vegetable'의 뜻은?", "채소(야채)", listOf("과일", "고기", "과자"), "당근·브로콜리·배추 같은 건강한 '채소'를 뜻해요!"),
        EnglishQuestionTemplate(4, 4, MathTopic.ENGLISH_EXPR, "'How much is this bag?'은 무엇을 묻는 말일까요?", "이 가방은 얼마인가요?", listOf("이 가방은 누구 것인가요?", "가방이 어디에 있나요?", "가방이 몇 개인가요?"), "How much는 가격을 물어볼 때 쓰는 표현이에요!"),

        EnglishQuestionTemplate(5, 5, MathTopic.ENGLISH_VOCAB, "'Future'의 뜻은?", "미래", listOf("과거", "현재", "비밀"), "앞으로 다가올 '미래(Future)'를 뜻해요!"),
        EnglishQuestionTemplate(5, 5, MathTopic.ENGLISH_VOCAB, "'Protect'의 뜻은?", "보호하다·지키다", listOf("파괴하다", "잊어버리다", "빌리다"), "Protect nature(자연을 보호하다)처럼 써요!"),
        EnglishQuestionTemplate(5, 5, MathTopic.ENGLISH_VOCAB, "'Different'의 반대말은?", "Same", listOf("Hard", "Long", "Dark"), "Different(다른)의 반대말은 '같은(Same)'이에요!"),
        EnglishQuestionTemplate(5, 5, MathTopic.ENGLISH_EXPR, "'What are you doing now?'에 알맞은 대답은?", "I am reading a book.", listOf("I read a book yesterday.", "I will read a book.", "I can read a book."), "현재진행형(be + ~ing)으로 지금 하는 일을 대답해요!"),

        EnglishQuestionTemplate(6, 6, MathTopic.ENGLISH_VOCAB, "'Eat(먹다)'의 불규칙 과거형은?", "ate", listOf("eated", "eaten", "eating"), "I ate bibimbap for lunch(점심으로 비빔밥을 먹었어요)!"),
        EnglishQuestionTemplate(6, 6, MathTopic.ENGLISH_VOCAB, "'Important'의 뜻은?", "중요한", listOf("지루한", "위험한", "어두운"), "Health is very important(건강은 매우 중요해요)!"),
        EnglishQuestionTemplate(6, 6, MathTopic.ENGLISH_VOCAB, "'Volunteer'의 뜻은?", "자원봉사자·봉사하다", listOf("운동선수", "과학자", "관광객"), "대가 없이 이웃을 돕는 '자원봉사'를 뜻해요!"),
        EnglishQuestionTemplate(6, 6, MathTopic.ENGLISH_EXPR, "빈칸에 알맞은 말: 'We ___ going to visit Busan next week.'", "are", listOf("is", "am", "was"), "주어가 복수 We이고 미래 계획(be going to)이므로 are를 써요!")
    )

    private val byGrade: Map<Int, List<EnglishQuestionTemplate>> = (1..6).associateWith { g ->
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
