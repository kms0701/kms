package com.mathmonsterrpg.app.engine

import com.mathmonsterrpg.app.model.MathProblem
import com.mathmonsterrpg.app.model.MathTopic
import kotlin.random.Random

private data class KoreanQuestionTemplate(
    val minGrade: Int,
    val maxGrade: Int,
    val topic: MathTopic,
    val question: String,
    val correct: String,
    val distractors: List<String>,
    val hint: String
)

class KoreanProblemGenerator(
    private val random: Random = Random.Default
) {
    // 초등 1~6학년 국어·맞춤법·속담·관용구·문학 표현 96문제
    private val questionBank: List<KoreanQuestionTemplate> = listOf(
        // ===== 1학년 (16문제: 낱말·받침·흉내 내는 말·기초 맞춤법) =====
        KoreanQuestionTemplate(1, 1, MathTopic.KOREAN_SPELLING, "다음 중 맞춤법이 올바른 낱말은?", "연필", listOf("연피", "영필", "연핀"), "글씨를 쓸 때 사용하는 학용품이에요!"),
        KoreanQuestionTemplate(1, 1, MathTopic.KOREAN_SPELLING, "다음 중 맞춤법이 올바른 낱말은?", "꽃잎", listOf("꼬잎", "꼳잎", "꽃입"), "'꽃'과 '잎'이 합쳐진 낱말이에요!"),
        KoreanQuestionTemplate(1, 1, MathTopic.KOREAN_SPELLING, "강아지가 짖는 소리를 흉내 낸 말은?", "멍멍", listOf("야옹", "음메", "꼬끼오"), "강아지가 반갑게 짖을 때 내는 소리예요!"),
        KoreanQuestionTemplate(1, 1, MathTopic.KOREAN_SPELLING, "개구리가 뛰는 모양을 흉내 낸 말은?", "폴짝폴짝", listOf("엉금엉금", "아장아장", "살금살금"), "개구리나 토끼가 가볍게 뛰어오르는 모습이에요!"),
        KoreanQuestionTemplate(1, 1, MathTopic.KOREAN_SPELLING, "'크다'의 반대말은 무엇일까요?", "작다", listOf("길다", "높다", "넓다"), "코끼리는 크고, 개미는 작아요!"),
        KoreanQuestionTemplate(1, 1, MathTopic.KOREAN_SPELLING, "'뜨겁다'의 반대말은 무엇일까요?", "차갑다", listOf("달다", "맵다", "무겁다"), "얼음을 만지면 손이 아주 차가워요!"),
        KoreanQuestionTemplate(1, 1, MathTopic.KOREAN_SPELLING, "다음 중 '과일'을 나타내는 낱말이 아닌 것은?", "당근", listOf("사과", "포도", "수박"), "당근은 과일이 아니라 땅속에서 자라는 채소예요!"),
        KoreanQuestionTemplate(1, 1, MathTopic.KOREAN_SPELLING, "아침에 일어나서 부모님께 드리는 바른 인사는?", "안녕히 주무셨어요?", listOf("다녀왔습니다!", "잘 먹었습니다!", "안녕히 가세요!"), "밤사이 잘 잤는지 여쭙는 아침 인사예요!"),
        KoreanQuestionTemplate(1, 1, MathTopic.KOREAN_SPELLING, "다음 중 받침이 있는 글자는?", "봄", listOf("나", "비", "소"), "'봄'에는 아래에 'ㅁ' 받침이 들어 있어요!"),
        KoreanQuestionTemplate(1, 1, MathTopic.KOREAN_SPELLING, "거북이가 느리게 기어가는 모양을 흉내 낸 말은?", "엉금엉금", listOf("훨훨", "팔랑팔랑", "쌩쌩"), "거북이나 악어가 느릿느릿 기어가는 모습이에요!"),
        KoreanQuestionTemplate(1, 1, MathTopic.KOREAN_SPELLING, "나비가 날아다니는 모양을 흉내 낸 말은?", "팔랑팔랑", listOf("쿵쿵", "데굴데굴", "또각또각"), "가벼운 날개를 흔들며 날아가는 모양이에요!"),
        KoreanQuestionTemplate(1, 1, MathTopic.KOREAN_SPELLING, "'무겁다'의 반대말은 무엇일까요?", "가볍다", listOf("짧다", "어둡다", "느리다"), "깃털은 아주 가볍고, 바위는 무거워요!"),
        KoreanQuestionTemplate(1, 1, MathTopic.KOREAN_SPELLING, "다음 중 맞춤법이 올바른 낱말은?", "떡볶이", listOf("떡복이", "떡뽁이", "떡뽂이"), "매콤달콤 맛있는 분식 음식의 바른 표기예요!"),
        KoreanQuestionTemplate(1, 1, MathTopic.KOREAN_SPELLING, "비가 내리는 소리를 흉내 낸 말은?", "주룩주룩", listOf("반짝반짝", "보글보글", "딸랑딸랑"), "창밖으로 비가 시원하게 내리는 소리예요!"),
        KoreanQuestionTemplate(1, 1, MathTopic.KOREAN_SPELLING, "'열다'의 반대말은 무엇일까요?", "닫다", listOf("잡다", "밀다", "서다"), "문을 열었다가 나갈 때는 다시 닫아요!"),
        KoreanQuestionTemplate(1, 1, MathTopic.KOREAN_SPELLING, "문장을 끝낼 때 마침표(.) 대신 물음표(?)를 쓰는 문장은?", "오늘 점심은 무엇인가요", listOf("오늘 날씨가 맑아요", "정말 멋지구나", "학교에 갑니다"), "궁금한 것을 물어보는 문장 끝에 물음표를 써요!"),

        // ===== 2학년 (16문제: 비슷한 말·반대말·기초 속담·올바른 문장) =====
        KoreanQuestionTemplate(2, 2, MathTopic.KOREAN_PROVERB, "속담 '가는 말이 고와야 ( )'의 빈칸에 알맞은 말은?", "오는 말이 곱다", listOf("친구가 많아진다", "기분이 좋아진다", "칭찬을 받는다"), "내가 먼저 예쁘게 말해야 상대방도 예쁘게 말해 줘요!"),
        KoreanQuestionTemplate(2, 2, MathTopic.KOREAN_PROVERB, "속담 '티끌 모아 ( )'의 빈칸에 알맞은 말은?", "태산", listOf("바다", "하늘", "부자"), "아주 작은 것이라도 꾸준히 모으면 큰 산처럼 커진다는 뜻이에요!"),
        KoreanQuestionTemplate(2, 2, MathTopic.KOREAN_PROVERB, "속담 '원숭이도 나무에서 ( )'의 뜻은?", "잘하는 사람도 실수할 수 있다", listOf("나무를 잘 타야 한다", "바나나를 좋아한다", "항상 조심해서 걸어야 한다"), "나무를 제일 잘 타는 원숭이도 가끔은 떨어질 때가 있어요!"),
        KoreanQuestionTemplate(2, 2, MathTopic.KOREAN_PROVERB, "속담 '낮말은 새가 듣고 ( )'의 빈칸은?", "밤말은 쥐가 듣는다", listOf("아침말은 개가 듣는다", "밤말은 달이 듣는다", "소문은 바람이 전한다"), "아무도 안 듣는 것 같아도 늘 말조심을 해야 한다는 뜻이에요!"),
        KoreanQuestionTemplate(2, 2, MathTopic.KOREAN_SPELLING, "다음 중 '기쁘다'와 비슷한 뜻을 가진 말은?", "즐겁다", listOf("슬프다", "화나다", "무섭다"), "마음이 밝고 신나는 느낌을 나타내는 말이에요!"),
        KoreanQuestionTemplate(2, 2, MathTopic.KOREAN_SPELLING, "다음 중 맞춤법이 올바른 문장은?", "숙제를 얼른 끝냈어.", listOf("숙제를 얼른 끈냈어.", "숙제를 얼른 끝넸어.", "숙제를 얼른 끈넸어."), "'끝 + 내다'가 합쳐져 '끝냈어'로 써요!"),
        KoreanQuestionTemplate(2, 2, MathTopic.KOREAN_SPELLING, "'얼굴이 빨개지다'에서 알맞은 표기는?", "부끄러워서", listOf("부끄러워써", "부그러워서", "북끄러워서"), "쌍기역 '끄' 받침 없이 '부끄러워서'라고 써요!"),
        KoreanQuestionTemplate(2, 2, MathTopic.KOREAN_SPELLING, "'어렵다'의 반대말로 알맞은 것은?", "쉽다", listOf("깊다", "멀다", "높다"), "열심히 공부하면 어려운 문제도 쉬워져요!"),
        KoreanQuestionTemplate(2, 2, MathTopic.KOREAN_SPELLING, "다음 중 높임말로 바르게 고친 것은?", "할머니께서 진지를 드세요.", listOf("할머니가 밥을 먹어요.", "할머니께서 밥을 먹어.", "할머니가 진지를 먹어요."), "'께서', '진지', '드세요'로 어른을 공손하게 높여요!"),
        KoreanQuestionTemplate(2, 2, MathTopic.KOREAN_PROVERB, "속담 '시작이 ( )이다'의 빈칸에 알맞은 말은?", "반", listOf("끝", "전부", "최고"), "무슨 일이든 첫걸음을 떼면 절반은 이미 해낸 것과 같다는 뜻이에요!"),
        KoreanQuestionTemplate(2, 2, MathTopic.KOREAN_PROVERB, "속담 '콩 심은 데 콩 나고 ( )'의 빈칸은?", "팥 심은 데 팥 난다", listOf("쌀 심은 데 밥 난다", "물 준 곳에 꽃 핀다", "씨 뿌린 데 열매 난다"), "모든 일에는 원인에 따른 결과가 나타난다는 뜻이에요!"),
        KoreanQuestionTemplate(2, 2, MathTopic.KOREAN_SPELLING, "다음 중 맞춤법이 올바른 낱말은?", "어떻게", listOf("어떡해 지내니", "엇떻게", "어떻개"), "'어떠하게'가 줄어든 말은 '어떻게'예요!"),
        KoreanQuestionTemplate(2, 2, MathTopic.KOREAN_SPELLING, "다음 중 '깨끗하다'와 반대되는 뜻의 낱말은?", "지저분하다", listOf("맑다", "환하다", "예쁘다"), "방이 어지럽고 정돈되지 않은 모습을 뜻해요!"),
        KoreanQuestionTemplate(2, 2, MathTopic.KOREAN_SPELLING, "일기를 쓸 때 꼭 들어가지 않아도 되는 것은?", "다음 주 날씨 예보", listOf("날짜와 요일", "그날 있었던 일", "나의 생각과 느낌"), "일기는 오늘 겪은 일과 내 마음을 솔직하게 적는 글이에요!"),
        KoreanQuestionTemplate(2, 2, MathTopic.KOREAN_PROVERB, "속담 '백지장도 ( )'의 뜻은?", "쉬운 일이라도 힘을 합치면 더 쉽다", listOf("종이를 아껴 써야 한다", "혼자 하는 것이 빠르다", "글씨를 예쁘게 써야 한다"), "가벼운 흰 종이 한 장도 맞들면 훨씬 수월하다는 뜻이에요!"),
        KoreanQuestionTemplate(2, 2, MathTopic.KOREAN_SPELLING, "다음 중 맞춤법이 올바른 것은?", "며칠", listOf("몇일", "며칠날", "몇칠"), "'몇 일'이 아니라 언제나 '며칠'로 적는 것이 바른 표기예요!"),

        // ===== 3학년 (16문제: 헷갈리는 맞춤법·띄어쓰기·속담·국어사전) =====
        KoreanQuestionTemplate(3, 3, MathTopic.KOREAN_SPELLING, "다음 중 맞춤법이 올바른 문장은?", "이 문제는 금세 풀었어.", listOf("이 문제는 금새 풀었어.", "이 문제는 금세 풀엇어.", "이 문제는 금새 풀엇어."), "'금시에'가 줄어든 말이므로 '금세'가 맞아요!"),
        KoreanQuestionTemplate(3, 3, MathTopic.KOREAN_SPELLING, "다음 중 맞춤법이 올바른 표현은?", "오랜만에 만났다", listOf("오랫만에 만났다", "오랜만애 만났다", "오랫만애 만났다"), "'오래간만에'가 줄어든 말이므로 '오랜만에'가 바른 표기예요!"),
        KoreanQuestionTemplate(3, 3, MathTopic.KOREAN_SPELLING, "국어사전에서 가장 먼저 나오는 낱말은?", "가방", listOf("구름", "나무", "고래"), "자음 순서(ㄱ→ㄴ)와 모음 순서(ㅏ→ㅗ→ㅜ)를 차례대로 살펴보세요!"),
        KoreanQuestionTemplate(3, 3, MathTopic.KOREAN_SPELLING, "다음 중 '다르다'와 '틀리다'를 바르게 쓴 문장은?", "나와 동생은 좋아하는 색이 달라요.", listOf("나와 동생은 좋아하는 색이 틀려요.", "정답이 달라서 틀렸어요가 아니라 같다.", "사과와 배는 모양이 틀려요."), "서로 같지 않을 때는 '다르다', 정답이 아닐 때는 '틀리다'를 써요!"),
        KoreanQuestionTemplate(3, 3, MathTopic.KOREAN_PROVERB, "속담 '소 잃고 ( ) 고친다'의 뜻은?", "이미 일이 잘못된 뒤에야 뒤늦게 대비함", listOf("동물을 잘 돌봐야 함", "집을 튼튼하게 지어야 함", "미리 준비해 성공함"), "소가 없어진 뒤에 외양간을 고쳐도 소용없다는 뜻이에요!"),
        KoreanQuestionTemplate(3, 3, MathTopic.KOREAN_PROVERB, "속담 '천 리 길도 ( )부터'의 빈칸은?", "한 걸음", listOf("두 걸음", "달리기", "지도"), "아무리 큰 일이라도 작은 시작부터 차근차근해야 한다는 뜻이에요!"),
        KoreanQuestionTemplate(3, 3, MathTopic.KOREAN_PROVERB, "속담 '우물 안 개구리'가 비유하는 사람은?", "좁은 세상만 보고 자기가 제일 잘난 줄 아는 사람", listOf("수영을 아주 잘하는 사람", "조용히 책을 읽는 사람", "친구를 잘 돕는 사람"), "우물 밖 넓은 세상을 모르는 개구리에 빗댄 속담이에요!"),
        KoreanQuestionTemplate(3, 3, MathTopic.KOREAN_SPELLING, "다음 중 맞춤법이 올바른 문장은?", "감기가 다 나았어요.", listOf("감기가 다 낳았어요.", "감기가 다 낫았어요.", "감기가 다 나앗어요."), "병이 고쳐질 때는 '낫다 → 나았어요', 알을 낳을 때는 '낳았어요'예요!"),
        KoreanQuestionTemplate(3, 3, MathTopic.KOREAN_SPELLING, "다음 중 맞춤법이 올바른 표현은?", "반드시 약속을 지킬게", listOf("반듯이 약속을 지킬게", "반드쉬 약속을 지킬게", "반뜻이 약속을 지킬게"), "'꼭, 틀림없이'는 '반드시', 모양이 똑바른 것은 '반듯이'예요!"),
        KoreanQuestionTemplate(3, 3, MathTopic.KOREAN_PROVERB, "속담 '발 없는 말이 천 리 간다'의 뜻은?", "말은 퍼지는 속도가 매우 빠르므로 조심해야 한다", listOf("걸음이 아주 빨라야 한다", "편지를 자주 써야 한다", "멀리 여행을 떠나야 한다"), "한 번 한 말은 순식간에 먼 곳까지 소문이 난다는 뜻이에요!"),
        KoreanQuestionTemplate(3, 3, MathTopic.KOREAN_PROVERB, "속담 '등잔 밑이 어둡다'의 뜻은?", "가까이 있는 것을 오히려 잘 알아차리지 못함", listOf("밤에는 불을 켜고 공부해야 함", "멀리 있는 것이 잘 보임", "어두운 곳을 조심해야 함"), "등잔 바로 아래는 그림자가 져서 잘 안 보인다는 데서 나왔어요!"),
        KoreanQuestionTemplate(3, 3, MathTopic.KOREAN_SPELLING, "다음 중 띄어쓰기가 올바른 것은?", "할 수 있다", listOf("할수있다", "할수 있다", "할 수있다"), "'수'는 의존 명사이므로 앞뒤를 모두 띄어 '할 수 있다'로 써요!"),
        KoreanQuestionTemplate(3, 3, MathTopic.KOREAN_SPELLING, "글의 중심 내용이 가장 잘 드러난 문장을 무엇이라 할까요?", "중심 문장", listOf("뒷받침 문장", "꾸미는 문장", "인사 문장"), "문단에서 가장 중요한 생각을 담은 핵심 문장이에요!"),
        KoreanQuestionTemplate(3, 3, MathTopic.KOREAN_PROVERB, "속담 '돌다리도 두들겨 보고 건너라'의 뜻은?", "잘 아는 일이라도 세심하게 확인하고 조심하라", listOf("튼튼한 다리를 만들어라", "개울을 빠르게 건너라", "돌을 모아 다리를 놓아라"), "아무리 안전해 보여도 신중하게 살피라는 교훈이에요!"),
        KoreanQuestionTemplate(3, 3, MathTopic.KOREAN_SPELLING, "다음 중 '어떡해'와 '어떻게'가 바르게 쓰인 것은?", "숙제를 안 해서 어떡해!", listOf("숙제를 안 해서 어떻게!", "어떡해 풀어야 할지 모르겠어.", "이 문제를 어떡해 계산해?"), "'어떻게 해'가 줄어든 말은 '어떡해'예요!"),
        KoreanQuestionTemplate(3, 3, MathTopic.KOREAN_SPELLING, "동사 '먹다'의 기본형을 국어사전에서 찾을 때의 형태는?", "먹다", listOf("먹었다", "먹고", "먹으니"), "국어사전에서는 변하지 않는 기본형('-다')으로 찾아요!"),

        // ===== 4학년 (16문제: 관용표현·높임법·헷갈리는 맞춤법·어휘) =====
        KoreanQuestionTemplate(4, 4, MathTopic.KOREAN_PROVERB, "관용 표현 '발이 넓다'의 뜻은?", "아는 사람이 많고 활동 범위가 넓다", listOf("신발 크기가 매우 크다", "달리기를 아주 잘한다", "여행을 자주 다닌다"), "여기저기 친하게 지내는 사람이 많을 때 쓰는 관용구예요!"),
        KoreanQuestionTemplate(4, 4, MathTopic.KOREAN_PROVERB, "관용 표현 '손이 크다'의 뜻은?", "씀씀이가 후하고 음식을 넉넉히 준비하다", listOf("키가 아주 크다", "피아노를 잘 친다", "물건을 잘 만든다"), "인심이 넉넉해 무엇이든 푸짐하게 베푸는 사람을 뜻해요!"),
        KoreanQuestionTemplate(4, 4, MathTopic.KOREAN_PROVERB, "관용 표현 '귀가 얇다'의 뜻은?", "남의 말을 쉽게 잘 믿고 흔들린다", listOf("소리를 아주 잘 듣는다", "음악을 좋아한다", "고집이 매우 세다"), "주변 사람 말에 금방 마음이 바뀌는 성격을 뜻해요!"),
        KoreanQuestionTemplate(4, 4, MathTopic.KOREAN_PROVERB, "관용 표현 '눈이 높다'의 뜻은?", "사물을 보는 기준이나 안목이 까다롭다", listOf("시력이 매우 좋다", "키가 커서 멀리 본다", "하늘을 자주 올려다본다"), "마음에 드는 기준이 아주 높을 때 쓰는 표현이에요!"),
        KoreanQuestionTemplate(4, 4, MathTopic.KOREAN_PROVERB, "관용 표현 '입이 무겁다'의 뜻은?", "비밀을 잘 지키고 말을 함부로 하지 않는다", listOf("밥을 아주 천천히 먹는다", "목소리가 아주 크다", "노래를 잘 부른다"), "친구의 비밀을 끝까지 지켜 주는 믿음직한 사람을 뜻해요!"),
        KoreanQuestionTemplate(4, 4, MathTopic.KOREAN_SPELLING, "다음 중 맞춤법이 올바른 문장은?", "이 일은 내가 맡을게.", listOf("이 일은 내가 맞을게.", "이 일은 내가 맡을께.", "이 일은 내가 맞을께."), "책임을 진다는 뜻은 '맡다', 어미는 '-을게'가 맞아요!"),
        KoreanQuestionTemplate(4, 4, MathTopic.KOREAN_SPELLING, "다음 중 맞춤법이 올바른 문장은?", "문을 꼭 닫아 둬.", listOf("문을 꼭 닫아 뒈.", "문을 꼭 닿아 둬.", "문을 꼭 닫아 도."), "'두어'가 줄어들면 '둬'가 됩니다!"),
        KoreanQuestionTemplate(4, 4, MathTopic.KOREAN_SPELLING, "다음 중 '돼'와 '되'를 바르게 쓴 문장은?", "이제 집에 가도 돼.", listOf("이제 집에 가도 되.", "안 돼는 일은 하지 마.", "어른이 돼면 무엇이 되고 싶니?"), "'되어'로 바꿀 수 있으면 '돼', '되'로만 쓰이면 '되'가 맞아요!"),
        KoreanQuestionTemplate(4, 4, MathTopic.KOREAN_SPELLING, "다음 중 '안'과 '않'을 바르게 쓴 문장은?", "오늘은 비가 안 온다.", listOf("오늘은 비가 않 온다.", "숙제를 하지 안았다.", "밥을 안 먹지 안았다."), "'아니'로 바꿀 수 있으면 '안', '아니하-'는 '않'을 써요!"),
        KoreanQuestionTemplate(4, 4, MathTopic.KOREAN_PROVERB, "속담 '세 살 버릇 여든까지 간다'의 뜻은?", "어릴 때 든 습관은 나이 들어서도 고치기 어렵다", listOf("건강하게 오래 살아야 한다", "세 살부터 공부를 시작해야 한다", "어른 말씀을 잘 들어야 한다"), "어린 시절에 좋은 습관을 들이는 것이 매우 중요해요!"),
        KoreanQuestionTemplate(4, 4, MathTopic.KOREAN_PROVERB, "속담 '구슬이 서 말이라도 꿰어야 보배'의 뜻은?", "아무리 좋은 것도 쓸모 있게 다듬고 활용해야 가치가 있다", listOf("보석을 많이 모아야 부자가 된다", "바느질을 잘해야 한다", "구슬치기를 열심히 해야 한다"), "좋은 재료나 실력도 직접 써서 완성해야 빛이 난다는 뜻이에요!"),
        KoreanQuestionTemplate(4, 4, MathTopic.KOREAN_SPELLING, "다음 중 '사실'과 '의견' 중 '의견'에 해당하는 문장은?", "독서는 모든 사람에게 가장 좋은 취미이다.", listOf("대한민국의 수도는 서울이다.", "물은 0도에서 언다.", "지구는 태양 주위를 돈다."), "생각이나 주장이 담긴 문장이 '의견'이에요!"),
        KoreanQuestionTemplate(4, 4, MathTopic.KOREAN_SPELLING, "높임 표현으로 바르게 쓰인 문장은?", "선생님께서 교실에 계십니다.", listOf("선생님께서 교실에 있으십니다.", "선생님이 교실에 있어.", "선생님께서 교실에 묵으십니다."), "어른이 머물러 있을 때는 '있다' 대신 특수 높임말 '계시다'를 써요!"),
        KoreanQuestionTemplate(4, 4, MathTopic.KOREAN_PROVERB, "관용 표현 '배꼽을 잡다'의 뜻은?", "참을 수 없을 만큼 크게 웃다", listOf("배가 아주 고프다", "배가 아파서 눕다", "깜짝 놀라다"), "너무 우스워서 배를 움켜쥐고 깔깔 웃는 모습이에요!"),
        KoreanQuestionTemplate(4, 4, MathTopic.KOREAN_SPELLING, "다음 중 맞춤법이 올바른 낱말은?", "설거지", listOf("설겆이", "설거치", "설꺼지"), "옛날에는 '설겆이'였지만 지금은 '설거지'가 표준어예요!"),
        KoreanQuestionTemplate(4, 4, MathTopic.KOREAN_SPELLING, "다음 중 맞춤법이 올바른 표현은?", "깨끗이 씻었다", listOf("깨끗히 씻었다", "깨끋이 씻었다", "깨긋이 씻었다"), "받침이 'ㅅ'으로 끝나는 말 뒤에는 '-이'를 붙여 '깨끗이'로 써요!"),

        // ===== 5학년 (16문제: 문학 표현법·품사·심화 속담·맞춤법) =====
        KoreanQuestionTemplate(5, 5, MathTopic.KOREAN_SPELLING, "'구름이 솜사탕 같다'처럼 '~같이, ~처럼'을 써서 비유하는 표현법은?", "직유법", listOf("은유법", "의인법", "과장법"), "두 대상을 직접 연결어('~처럼', '~같이')로 빗대는 표현이에요!"),
        KoreanQuestionTemplate(5, 5, MathTopic.KOREAN_SPELLING, "'내 마음은 호수요'처럼 A는 B이다 형태로 숨겨서 비유하는 표현법은?", "은유법", listOf("직유법", "반복법", "대구법"), "'~처럼' 없이 원관념과 보조관념을 바로 연결하는 비유예요!"),
        KoreanQuestionTemplate(5, 5, MathTopic.KOREAN_SPELLING, "'바람이 귓가에 속삭인다'처럼 사람이 아닌 것을 사람처럼 표현하는 기법은?", "의인법", listOf("직유법", "과장법", "반어법"), "자연물이나 사물에 사람의 행동·감정을 불어넣는 표현이에요!"),
        KoreanQuestionTemplate(5, 5, MathTopic.KOREAN_SPELLING, "다음 중 맞춤법이 올바른 문장은?", "어제 도서관에서 친구를 만났대.", listOf("어제 도서관에서 친구를 만났데.", "어제 본 영화가 정말 재밌대(내가 직접 본 경우).", "그 아이는 키가 정말 크데(남에게 들은 경우)."), "남에게 들은 말은 '-대', 내가 직접 경험한 일은 '-데'를 써요!"),
        KoreanQuestionTemplate(5, 5, MathTopic.KOREAN_SPELLING, "다음 중 맞춤법이 올바른 표현은?", "역할을 잘 해냈다", listOf("역활을 잘 해냈다", "역알을 잘 해냈다", "열활을 잘 해냈다"), "할 '할(割)' 자를 써서 '역할'이 올바른 표기예요!"),
        KoreanQuestionTemplate(5, 5, MathTopic.KOREAN_SPELLING, "다음 중 맞춤법이 올바른 표현은?", "이 음식은 먹기에 무난하다", listOf("이 음식은 먹기에 문안하다", "이 음식은 먹기에 무란하다", "이 음식은 먹기에 문한하다"), "'어려움이 없다'는 '무난하다', 웃어른 안부를 여쭙는 것은 '문안하다'예요!"),
        KoreanQuestionTemplate(5, 5, MathTopic.KOREAN_PROVERB, "속담 '공든 탑이 무너지랴'의 뜻은?", "정성과 노력을 다해 한 일은 결코 헛되지 않는다", listOf("탑을 아주 높이 쌓아야 한다", "돌을 단단히 붙여야 한다", "운이 좋아야 성공한다"), "꾸준히 정성을 기울이면 반드시 좋은 결과를 얻는다는 뜻이에요!"),
        KoreanQuestionTemplate(5, 5, MathTopic.KOREAN_PROVERB, "속담 '고래 싸움에 새우 등 터진다'의 뜻은?", "강한 자들끼리 다투는 사이에 약한 자가 애꿎은 피해를 입음", listOf("바다 동물을 보호해야 함", "작은 동물이 큰 동물을 이김", "서로 힘을 합쳐 위기를 넘김"), "힘센 세력들의 갈등 때문에 죄 없는 약자가 다치는 상황이에요!"),
        KoreanQuestionTemplate(5, 5, MathTopic.KOREAN_PROVERB, "속담 '빈 수레가 요란하다'의 뜻은?", "실속 없는 사람이 오히려 더 떠들고 잘난 척한다", listOf("수레에 짐을 가득 실어야 한다", "목소리가 큰 사람이 리더가 된다", "조용한 곳에 수레를 두어야 한다"), "진짜 실력이 있는 사람은 겸손하고 차분하다는 교훈이에요!"),
        KoreanQuestionTemplate(5, 5, MathTopic.KOREAN_SPELLING, "문장에서 '누가/무엇이'에 해당하는 주된 성분을 무엇이라 할까요?", "주어", listOf("서술어", "목적어", "부사어"), "'고양이가 잔다'에서 '고양이가'가 주어예요!"),
        KoreanQuestionTemplate(5, 5, MathTopic.KOREAN_SPELLING, "문장에서 주어의 동작이나 상태를 풀이하는 성분은?", "서술어", listOf("주어", "관형어", "독립어"), "'고양이가 잔다'에서 '잔다'처럼 끝에서 풀이해 주는 말이에요!"),
        KoreanQuestionTemplate(5, 5, MathTopic.KOREAN_SPELLING, "다음 중 '로서'와 '로써'가 바르게 쓰인 문장은?", "학생으로서 본분을 다해야 한다.", listOf("학생로써 본분을 다해야 한다.", "대화로서 문제를 해결했다.", "쌀로서 떡을 만들었다."), "자격·신분은 '로서', 도구·수단·재료는 '로써'를 써요!"),
        KoreanQuestionTemplate(5, 5, MathTopic.KOREAN_PROVERB, "관용 표현 '손을 떼다'의 뜻은?", "하던 일을 그만두고 물러나다", listOf("손을 깨끗이 씻다", "박수를 크게 치다", "친구의 손을 잡다"), "더 이상 그 일에 관여하지 않겠다는 뜻의 관용구예요!"),
        KoreanQuestionTemplate(5, 5, MathTopic.KOREAN_PROVERB, "관용 표현 '국수를 먹다'의 뜻은?", "누군가의 결혼식에 가서 축하하다", listOf("점심으로 면 요리를 먹다", "요리사가 되다", "생일 잔치를 열다"), "옛날 결혼식 잔치에서 국수를 대접하던 풍습에서 나온 말이에요!"),
        KoreanQuestionTemplate(5, 5, MathTopic.KOREAN_SPELLING, "다음 중 맞춤법이 올바른 표현은?", "얼마나 기쁜지 모른다", listOf("얼마나 기뿐지 모른다", "얼마나 기쁜지 모르다", "얼마나 기쁘든지 모른다"), "'기쁘다 + -ㄴ지'가 결합해 '기쁜지'가 맞아요!"),
        KoreanQuestionTemplate(5, 5, MathTopic.KOREAN_SPELLING, "토의와 토론의 가장 큰 차이점으로 옳은 것은?", "토의는 해결책을 함께 찾고, 토론은 찬반으로 나누어 주장함", listOf("토의는 혼자 하고 토론은 둘이 함", "토의는 싸우는 것이고 토론은 칭찬함", "둘은 완전히 같은 뜻임"), "토의는 협력적 합의, 토론은 근거를 들어 설득하는 대결이에요!"),

        // ===== 6학년 (16문제: 고급 맞춤법·논설문·비유/반어·고급 속담·어휘) =====
        KoreanQuestionTemplate(6, 6, MathTopic.KOREAN_SPELLING, "글쓴이가 자신의 주장을 논리적인 근거를 들어 독자를 설득하는 글은?", "논설문", listOf("설명문", "기행문", "전기문"), "서론·본론·결론의 짜임으로 주장과 근거를 펼쳐요!"),
        KoreanQuestionTemplate(6, 6, MathTopic.KOREAN_SPELLING, "'속마음과 반대로 겉으로 표현하여 의미를 강조하는' 표현법은?", "반어법", listOf("직유법", "대구법", "도치법"), "실수한 친구에게 '참 잘했다!'라고 말하는 것이 반어법의 예예요!"),
        KoreanQuestionTemplate(6, 6, MathTopic.KOREAN_SPELLING, "'소리 없는 아우성'처럼 겉으로는 모순되지만 깊은 진리를 담은 표현법은?", "역설법", listOf("과장법", "열거법", "설의법"), "앞뒤 말이 부딪히는 듯하지만 깊은 뜻을 전하는 문학 기법이에요!"),
        KoreanQuestionTemplate(6, 6, MathTopic.KOREAN_SPELLING, "다음 중 '부치다'와 '붙이다'가 바르게 쓰인 문장은?", "할머니께 편지를 부쳤다.", listOf("할머니께 편지를 붙였다.", "벽에 포스터를 부쳤다.", "우표를 봉투에 부쳤다."), "편지·짐을 보낼 때는 '부치다', 맞닿게 할 때는 '붙이다'예요!"),
        KoreanQuestionTemplate(6, 6, MathTopic.KOREAN_SPELLING, "다음 중 '맞히다'와 '맞추다'가 바르게 쓰인 문장은?", "퀴즈의 정답을 모두 맞혔다.", listOf("퀴즈의 정답을 모두 맞췄다.", "시계 시간을 정확히 맞혔다.", "퍼즐 조각을 서로 맞혔다."), "정답이나 과녁을 적중시킬 때는 '맞히다', 서로 비교·조정할 때는 '맞추다'예요!"),
        KoreanQuestionTemplate(6, 6, MathTopic.KOREAN_SPELLING, "다음 중 맞춤법이 올바른 문장은?", "며칠 뒤에 다시 봬요.", listOf("며칠 뒤에 다시 뵈요.", "며칠 뒤에 다시 봬어요.", "며칠 뒤에 다시 뵈어요(줄임말은 뵈요)."), "'뵈어요'가 줄어들면 '봬요'가 올바른 표기예요!"),
        KoreanQuestionTemplate(6, 6, MathTopic.KOREAN_SPELLING, "다음 중 '너머'와 '넘어'가 바르게 쓰인 문장은?", "산 너머 남촌에는 누가 살길래", listOf("산 넘어 남촌에는 누가 살길래", "담을 너머 공을 주웠다", "고개를 너머 걸어갔다"), "장소·공간을 뜻하는 명사는 '너머', 동작은 동사 '넘어'예요!"),
        KoreanQuestionTemplate(6, 6, MathTopic.KOREAN_SPELLING, "다음 중 '가리키다'와 '가르치다'가 바르게 쓰인 문장은?", "손가락으로 북극성을 가리켰다.", listOf("손가락으로 북극성을 가르쳤다.", "선생님께서 수학을 가리키신다.", "동생에게 한글을 가리켰다."), "방향을 짚어 보일 때는 '가리키다', 지식을 알려 줄 때는 '가르치다'예요!"),
        KoreanQuestionTemplate(6, 6, MathTopic.KOREAN_PROVERB, "속담 '바늘 도둑이 소 도둑 된다'의 뜻은?", "작은 나쁜 짓도 고치지 않으면 점점 큰 죄를 짓게 된다", listOf("바느질을 잘해야 부자가 된다", "소를 잘 지켜야 한다", "물건을 빌리면 꼭 돌려줘야 한다"), "사소한 잘못이라도 처음부터 바로잡아야 한다는 교훈이에요!"),
        KoreanQuestionTemplate(6, 6, MathTopic.KOREAN_PROVERB, "속담 '서당 개 삼 년에 풍월을 읊는다'의 뜻은?", "무식한 사람도 한 분야에 오래 있으면 저절로 지식과 경험을 얻음", listOf("강아지를 학교에 데려가면 좋다", "3년 동안 시를 외워야 한다", "서당에서 열심히 놀아야 한다"), "꾸준히 보고 듣는 환경의 힘이 크다는 뜻이에요!"),
        KoreanQuestionTemplate(6, 6, MathTopic.KOREAN_PROVERB, "속담 '뱁새가 황새 따라가다 가랑이 찢어진다'의 뜻은?", "자기 분수나 능력에 맞지 않게 무리하게 남을 따라 하면 해를 입음", listOf("새들은 서로 사이좋게 지내야 함", "다리가 긴 새가 더 빨리 걸음", "목표를 높게 세워야 성공함"), "자신의 처지와 능력에 맞게 행동해야 한다는 뜻이에요!"),
        KoreanQuestionTemplate(6, 6, MathTopic.KOREAN_PROVERB, "관용 표현 '미역국을 먹다'의 뜻은?", "시험이나 선거에서 떨어지다", listOf("생일 축하를 받다", "건강한 바다 음식을 먹다", "요리 대회에서 우승하다"), "미역이 미끄러워서 '미끄러지다(떨어지다)'에 빗댄 관용구예요!"),
        KoreanQuestionTemplate(6, 6, MathTopic.KOREAN_SPELLING, "다음 중 외래어 표기법이 올바른 것은?", "콘텐츠", listOf("컨텐츠", "콘탠츠", "컨탠츠"), "국립국어원 표준 외래어 표기는 '콘텐츠(contents)'예요!"),
        KoreanQuestionTemplate(6, 6, MathTopic.KOREAN_SPELLING, "다음 중 순우리말(고유어)만으로 이루어진 짝은?", "하늘·미리내(은하수)", listOf("학교·도서관", "컴퓨터·라디오", "우주·행성"), "'하늘'과 은하수를 뜻하는 '미리내'는 아름다운 순우리말이에요!"),
        KoreanQuestionTemplate(6, 6, MathTopic.KOREAN_SPELLING, "논설문에서 주장을 뒷받침할 때 '타당한 근거'의 조건으로 가장 알맞은 것은?", "주장과 관련이 깊고 믿을 수 있는 사실·자료에 바탕을 둠", listOf("내 기분과 추측만 적음", "주장과 전혀 상관없는 재미있는 이야기", "어려운 한자만 많이 사용함"), "객관적인 통계·사례·전문가 의견이 설득력을 높여 줘요!"),
        KoreanQuestionTemplate(6, 6, MathTopic.KOREAN_PROVERB, "관용 표현 '식은 죽 먹기'의 뜻은?", "아주 쉬워서 힘들이지 않고 해낼 수 있는 일", listOf("음식이 식기 전에 빨리 먹어야 함", "아플 때 죽을 먹어야 함", "요리가 매우 어려움"), "뜨거운 죽은 호호 불어야 하지만 식은 죽은 금방 먹을 수 있어요!"),

        // ===== 1.5배 확장 추가 문제 (1~6학년 +48문제) =====
        // 1학년 추가 (+8)
        KoreanQuestionTemplate(1, 1, MathTopic.KOREAN_SPELLING, "고양이가 우는 소리를 흉내 낸 말은?", "야옹", listOf("멍멍", "꿀꿀", "짹짹"), "귀여운 고양이가 반갑게 부를 때 내는 소리예요!"),
        KoreanQuestionTemplate(1, 1, MathTopic.KOREAN_SPELLING, "아기가 처음 걸음마를 떼는 모양을 흉내 낸 말은?", "아장아장", listOf("성큼성큼", "깡총깡총", "엉금엉금"), "작은 발로 뒤뚱거리며 귀엽게 걷는 모습이에요!"),
        KoreanQuestionTemplate(1, 1, MathTopic.KOREAN_SPELLING, "'길다'의 반대말은 무엇일까요?", "짧다", listOf("높다", "넓다", "크다"), "기린의 목은 길고, 토끼의 꼬리는 짧아요!"),
        KoreanQuestionTemplate(1, 1, MathTopic.KOREAN_SPELLING, "'밝다'의 반대말은 무엇일까요?", "어둡다", listOf("맑다", "희다", "깊다"), "낮에는 환하고 밝지만, 밤에는 불을 끄면 어두워요!"),
        KoreanQuestionTemplate(1, 1, MathTopic.KOREAN_SPELLING, "다음 중 '탈것'을 나타내는 낱말이 아닌 것은?", "책상", listOf("기차", "비행기", "자전거"), "책상은 공부할 때 쓰는 가구예요!"),
        KoreanQuestionTemplate(1, 1, MathTopic.KOREAN_SPELLING, "다음 중 맞춤법이 올바른 낱말은?", "호랑이", listOf("호량이", "호랑니", "홀랑이"), "어흥! 숲속의 용감한 동물의 바른 표기예요!"),
        KoreanQuestionTemplate(1, 1, MathTopic.KOREAN_SPELLING, "놀라거나 감동했을 때 문장 끝에 쓰는 문장 부호는?", "느낌표(!)", listOf("물음표(?)", "쉼표(,)", "마침표(.)"), "'와, 정말 멋지다!'처럼 감정을 강하게 나타낼 때 써요!"),
        KoreanQuestionTemplate(1, 1, MathTopic.KOREAN_SPELLING, "다음 중 쌍자음(ㄲ, ㄸ, ㅃ, ㅆ, ㅉ)이 들어간 낱말은?", "토끼", listOf("사자", "여우", "하마"), "'토끼'의 '끼'에 쌍기역(ㄲ)이 들어 있어요!"),

        // 2학년 추가 (+8)
        KoreanQuestionTemplate(2, 2, MathTopic.KOREAN_SPELLING, "다음 중 '예쁘다'와 비슷한 뜻을 가진 낱말은?", "곱다", listOf("밉다", "크다", "쓰다"), "고운 한복, 고운 마음처럼 아름답다는 뜻이에요!"),
        KoreanQuestionTemplate(2, 2, MathTopic.KOREAN_SPELLING, "다음 중 맞춤법이 올바른 문장은?", "친구와 재미있게 놀았어.", listOf("친구와 재밋게 놀았어.", "친구와 재미잇게 놀았어.", "친구와 재미있게 놀앗어."), "'재미 + 있게'와 '놀 + 았어'가 바른 표기예요!"),
        KoreanQuestionTemplate(2, 2, MathTopic.KOREAN_SPELLING, "다음 중 어른께 드리는 높임말이 바르게 짝지어진 것은?", "나이 → 연세", listOf("밥 → 물", "집 → 방", "이름 → 별명"), "할아버지·할머니의 나이는 '연세'라고 높여 불러요!"),
        KoreanQuestionTemplate(2, 2, MathTopic.KOREAN_SPELLING, "다음 중 '빠르다'의 반대말은?", "느리다", listOf("높다", "멀다", "가깝다"), "치타는 빠르고, 달팽이는 아주 느려요!"),
        KoreanQuestionTemplate(2, 2, MathTopic.KOREAN_SPELLING, "다음 중 맞춤법이 올바른 낱말은?", "도깨비", listOf("도께비", "독깨비", "도개비"), "방망이를 들고 나타나는 옛이야기 속 도깨비예요!"),
        KoreanQuestionTemplate(2, 2, MathTopic.KOREAN_SPELLING, "누군가의 말을 그대로 옮겨 적을 때 앞뒤에 붙이는 문장 부호는?", "큰따옴표(\" \")", listOf("물음표(?)", "가운뎃점(·)", "물결표(~)"), "대화 글에서 소리 내어 한 말을 감싸 줄 때 써요!"),
        KoreanQuestionTemplate(2, 2, MathTopic.KOREAN_SPELLING, "다음 중 맞춤법이 올바른 표현은?", "꼭꼭 씹어 먹어라", listOf("꼭꼭 십어 먹어라", "꼭꼭 씹어 머거라", "꼭꼭 시버 먹어라"), "음식을 이로 잘게 부수는 동작은 '씹다'예요!"),
        KoreanQuestionTemplate(2, 2, MathTopic.KOREAN_SPELLING, "동시를 읽을 때 느껴지는 말의 재미있는 가락을 무엇이라 할까요?", "리듬감(운율)", listOf("줄거리", "차례", "설명"), "비슷한 말이 반복되거나 흉내 내는 말이 쓰이면 리듬감이 살아요!"),

        // 3학년 추가 (+8)
        KoreanQuestionTemplate(3, 3, MathTopic.KOREAN_SPELLING, "다음 중 맞춤법이 올바른 표현은?", "가르쳐 주세요", listOf("가르켜 주세요", "갈켜 주세요", "가르처 주세요"), "'가르치다 + 어'가 줄어 '가르쳐'가 올바른 표기예요!"),
        KoreanQuestionTemplate(3, 3, MathTopic.KOREAN_SPELLING, "다음 중 맞춤법이 올바른 낱말은?", "바라다", listOf("바래다(소원할 때)", "바라타", "발하다"), "'잘되기를 바라다 → 바래(X), 바라(O)'가 표준어예요!"),
        KoreanQuestionTemplate(3, 3, MathTopic.KOREAN_SPELLING, "국어사전에서 '다람쥐', '도토리', '두더지', '들꽃' 중 가장 마지막에 나오는 낱말은?", "들꽃", listOf("다람쥐", "도토리", "두더지"), "모음 순서(ㅏ → ㅗ → ㅜ → ㅡ)에서 'ㅡ'가 가장 뒤에 나와요!"),
        KoreanQuestionTemplate(3, 3, MathTopic.KOREAN_SPELLING, "다음 중 띄어쓰기가 올바른 것은?", "집에 갈 뿐만 아니라", listOf("집에 갈뿐만아니라", "집에갈 뿐 만 아니라", "집에 갈뿐 만 아니라"), "'뿐'은 의존 명사여서 앞말과 띄고 '뿐만'으로 붙여 써요!"),
        KoreanQuestionTemplate(3, 3, MathTopic.KOREAN_SPELLING, "이야기에서 사건이 일어나는 시간과 장소를 무엇이라 할까요?", "배경", listOf("인물", "사건", "제목"), "언제, 어디에서 일어난 이야기인지 알려 주는 요소예요!"),
        KoreanQuestionTemplate(3, 3, MathTopic.KOREAN_SPELLING, "다음 중 맞춤법이 올바른 문장은?", "문제가 너무 어렵더라고요.", listOf("문제가 너무 어렵더라구요.", "문제가 너무 어렵드라고요.", "문제가 너무 어렵드라구요."), "과거 경험을 말할 때는 '-더라고요'가 표준어예요!"),
        KoreanQuestionTemplate(3, 3, MathTopic.KOREAN_SPELLING, "다음 중 '이따가'와 '있다가'가 바르게 쓰인 문장은?", "이따가 저녁에 다시 만나자.", listOf("있다가 저녁에 다시 만나자.", "조금만 이따가 출발하자(머무르다).", "집에 이따가 나갔다."), "'조금 지난 뒤에'는 '이따가', 머물러 있다는 뜻은 '있다가'예요!"),
        KoreanQuestionTemplate(3, 3, MathTopic.KOREAN_SPELLING, "글의 내용을 한눈에 알기 쉽게 간추려 정리하는 것을 무엇이라 할까요?", "요약하기", listOf("늘여 쓰기", "베껴 쓰기", "상상하기"), "중심 문장을 찾고 중요하지 않은 내용은 빼면 잘 요약할 수 있어요!"),

        // 4학년 추가 (+8)
        KoreanQuestionTemplate(4, 4, MathTopic.KOREAN_SPELLING, "다음 중 맞춤법이 올바른 표현은?", "며칠 만에 만났다", listOf("몇일 만에 만났다", "며칠만에 만났다", "몇일만에 만났다"), "'며칠'이 맞고, 시간의 경과를 나타내는 '만'은 앞말과 띄어 써요!"),
        KoreanQuestionTemplate(4, 4, MathTopic.KOREAN_SPELLING, "다음 중 '왠지'와 '웬지'가 바르게 쓰인 문장은?", "오늘은 왠지 기분이 좋다.", listOf("오늘은 웬지 기분이 좋다.", "왠 사람이 문 앞에 서 있다.", "왠 떡이냐!"), "'왜인지'의 줄임말은 '왠지', 나머지는 모두 '웬'을 써요!"),
        KoreanQuestionTemplate(4, 4, MathTopic.KOREAN_SPELLING, "다음 중 '던지'와 '든지'가 바르게 쓰인 문장은?", "사과든지 배든지 다 좋아해.", listOf("사과던지 배던지 다 좋아해.", "어제 얼마나 춥든지 몰라.", "지난주에 무엇을 먹든지 기억나?"), "선택을 나타낼 때는 '-든지', 과거 회상은 '-던지'를 써요!"),
        KoreanQuestionTemplate(4, 4, MathTopic.KOREAN_SPELLING, "어떤 대상이나 현상을 알기 쉽게 객관적인 사실로 풀어쓴 글은?", "설명문", listOf("논설문", "동시", "일기"), "독자에게 정확한 정보를 전달하는 것이 목적이에요!"),
        KoreanQuestionTemplate(4, 4, MathTopic.KOREAN_SPELLING, "다음 중 맞춤법이 올바른 낱말은?", "곰곰이 생각했다", listOf("곰곰히 생각했다", "곰고미 생각했다", "곰곰의 생각했다"), "부사 '곰곰'에 '-이'가 붙어 '곰곰이'가 올바른 표기예요!"),
        KoreanQuestionTemplate(4, 4, MathTopic.KOREAN_SPELLING, "다음 중 '채'와 '체'가 바르게 쓰인 문장은?", "신발을 신은 채 방에 들어왔다.", listOf("신발을 신은 체 방에 들어왔다.", "모르는 채 지나갔다.", "자는 채 눈을 감았다."), "그 상태 그대로는 '채', 거짓으로 꾸미는 것은 '체'예요!"),
        KoreanQuestionTemplate(4, 4, MathTopic.KOREAN_SPELLING, "다음 중 높임법이 올바르게 쓰인 문장은?", "할아버지께 선물을 드렸어요.", listOf("할아버지에게 선물을 줬어요.", "할아버지께서 선물을 드렸어요.", "할아버지께 선물을 줬어요."), "받는 어른을 높일 때는 '께'와 '드리다'를 써요!"),
        KoreanQuestionTemplate(4, 4, MathTopic.KOREAN_SPELLING, "대화에서 상대방의 말을 잘 듣고 있음을 보여 주는 공감적 듣기 태도는?", "고개를 끄덕이며 눈을 맞추고 호응한다", listOf("말을 끊고 내 이야기만 한다", "휴대폰을 보며 대답한다", "다른 곳을 쳐다보며 웃는다"), "상대방의 감정을 이해하고 반응해 주는 것이 공감적 듣기예요!"),

        // 5학년 추가 (+8)
        KoreanQuestionTemplate(5, 5, MathTopic.KOREAN_SPELLING, "실제보다 훨씬 크게 부풀려 강조하는 문학 표현법은?", "과장법", listOf("의인법", "직유법", "반어법"), "'간이 콩알만 해졌다', '눈물이 강물처럼 흘렀다'가 대표적이에요!"),
        KoreanQuestionTemplate(5, 5, MathTopic.KOREAN_SPELLING, "문장에서 사람이나 사물의 이름을 나타내는 품사는?", "명사", listOf("동사", "형용사", "부사"), "하늘, 학교, 강아지처럼 대상을 부르는 이름 말이에요!"),
        KoreanQuestionTemplate(5, 5, MathTopic.KOREAN_SPELLING, "문장에서 사람이나 사물의 움직임을 나타내는 품사는?", "동사", listOf("명사", "형용사", "감탄사"), "달리다, 먹다, 웃다처럼 동작을 나타내는 말이에요!"),
        KoreanQuestionTemplate(5, 5, MathTopic.KOREAN_SPELLING, "다음 중 맞춤법이 올바른 표현은?", "어이없다 / 어처구니없다", listOf("어의없다 / 어처구니없다", "어이없다 / 어처구이없다", "어의없다 / 어처구니업다"), "'어의(임금의 의사)'가 아니라 '어이없다'가 맞는 표기예요!"),
        KoreanQuestionTemplate(5, 5, MathTopic.KOREAN_SPELLING, "다음 중 '반드시'와 '반듯이'가 바르게 쓰인 문장은?", "고개를 반듯이 들고 걸었다.", listOf("고개를 반드시 들고 걸었다.", "약속은 반듯이 지켜야 한다.", "내일은 반듯이 비가 올 것이다."), "모양이 비뚤지 않고 바를 때는 '반듯이', 꼭은 '반드시'예요!"),
        KoreanQuestionTemplate(5, 5, MathTopic.KOREAN_SPELLING, "다음 중 '늘이다'와 '늘리다'가 바르게 쓰인 문장은?", "고무줄을 길게 늘였다.", listOf("고무줄을 길게 늘렸다.", "용돈을 조금 늘여 주세요.", "운동 시간을 늘였다."), "길이를 길게 할 때는 '늘이다', 수나 양·실력을 많게 할 때는 '늘리다'예요!"),
        KoreanQuestionTemplate(5, 5, MathTopic.KOREAN_SPELLING, "낱말의 짜임 중 '밤낮(밤+낮)'처럼 둘 이상의 어근이 합쳐져 만든 말은?", "합성어", listOf("단일어", "파생어", "외래어"), "뜻을 가진 뿌리(어근)끼리 만나 새로운 낱말이 된 경우예요!"),
        KoreanQuestionTemplate(5, 5, MathTopic.KOREAN_SPELLING, "낱말 '풋사과(풋+사과)'처럼 접두사나 접미사가 붙어 만들어진 말은?", "파생어", listOf("단일어", "합성어", "한자어"), "'풋-'처럼 홀로 쓰이지 못하는 접사가 붙은 낱말이에요!"),

        // 6학년 추가 (+8)
        KoreanQuestionTemplate(6, 6, MathTopic.KOREAN_SPELLING, "누구나 다 아는 사실을 의문문 형식으로 물어 의미를 강조하는 표현법은?", "설의법", listOf("반어법", "역설법", "직유법"), "'누가 이 아름다운 자연을 사랑하지 않으랴?'가 대표적이에요!"),
        KoreanQuestionTemplate(6, 6, MathTopic.KOREAN_SPELLING, "다음 중 '결재'와 '결제'가 바르게 쓰인 문장은?", "카드로 물건 값을 결제했다.", listOf("카드로 물건 값을 결재했다.", "부장님께 서류 결제를 받았다.", "은행에서 세금을 결재했다."), "돈을 지불할 때는 '결제(決濟)', 서류를 승인받을 때는 '결재(決裁)'예요!"),
        KoreanQuestionTemplate(6, 6, MathTopic.KOREAN_SPELLING, "다음 중 '개발'과 '계발'이 바르게 쓰인 문장은?", "꾸준한 독서로 잠재 능력을 계발했다.", listOf("꾸준한 독서로 잠재 능력을 개발했다(X).", "신도시를 계발했다.", "새 스마트폰 앱을 계발했다."), "재능·정신을 일깨울 때는 '계발', 토지·기술을 만들 때는 '개발'이에요!"),
        KoreanQuestionTemplate(6, 6, MathTopic.KOREAN_SPELLING, "다음 중 '율'과 '률'의 표기가 올바른 짝은?", "합격률 · 백분율", listOf("합격율 · 백분률", "성공율 · 할인율", "출석율 · 실패률"), "모음이나 'ㄴ' 받침 뒤에는 '율', 그 외 받침 뒤에는 '률'을 써요!"),
        KoreanQuestionTemplate(6, 6, MathTopic.KOREAN_SPELLING, "다음 중 외래어 표기법이 올바른 것은?", "로봇 · 주스 · 카페", listOf("로보트 · 쥬스 · 까페", "로봇 · 쥬스 · 카페", "로보트 · 주스 · 까페"), "국립국어원 표준 외래어 표기는 '로봇, 주스, 카페'예요!"),
        KoreanQuestionTemplate(6, 6, MathTopic.KOREAN_SPELLING, "비슷한 문장 구조를 나란히 짝지어 리듬감과 의미를 강조하는 표현법은?", "대구법", listOf("도치법", "반어법", "과장법"), "'콩 심은 데 콩 나고, 팥 심은 데 팥 난다'가 대표적인 대구법이에요!"),
        KoreanQuestionTemplate(6, 6, MathTopic.KOREAN_SPELLING, "문장의 원래 순서를 의도적으로 바꾸어 여운이나 강조 효과를 주는 표현법은?", "도치법", listOf("대구법", "의인법", "은유법"), "'가야 할 때가 언제인가를 분명히 알고 가는 이의 뒷모습은 얼마나 아름다운가'처럼 어순을 바꿀 때 써요!"),
        KoreanQuestionTemplate(6, 6, MathTopic.KOREAN_SPELLING, "다음 중 '다르다'와 '틀리다'의 쓰임이 모두 올바른 것은?", "정답이 틀려서 다시 풀었더니 이전과 다른 방법이 떠올랐다.", listOf("정답이 달라서 다시 풀었더니 이전과 틀린 방법이 떠올랐다.", "내 의견과 네 의견은 완전히 틀리다.", "두 쌍둥이는 성격이 서로 틀리다."), "오답일 때는 '틀리다', 서로 같지 않을 때는 '다르다'가 정확해요!"),

        // 국어 커리큘럼 추가 확충 (+24)
        KoreanQuestionTemplate(1, 1, MathTopic.KOREAN_SPELLING, "토끼가 뛰어가는 모습을 흉내 내는 말로 가장 알맞은 것은?", "깡총깡총", listOf("어슬렁어슬렁", "엉금엉금", "뒤뚱뒤뚱"), "거북이는 엉금엉금, 펭귄은 뒤뚱뒤뚱, 토끼는 깡총깡총이에요!"),
        KoreanQuestionTemplate(1, 1, MathTopic.KOREAN_SPELLING, "'넓다'의 반대말로 알맞은 낱말은?", "좁다", listOf("크다", "높다", "길다"), "넓은 운동장의 반대말은 '좁은 골목'이에요!"),
        KoreanQuestionTemplate(1, 1, MathTopic.KOREAN_SPELLING, "비가 내리는 소리를 흉내 내는 말로 알맞은 것은?", "주룩주룩", listOf("반짝반짝", "데굴데굴", "팔랑팔랑"), "소리를 흉내 내는 말을 의성어라고 해요!"),
        KoreanQuestionTemplate(1, 1, MathTopic.KOREAN_SPELLING, "물어보는 문장 끝에 붙이는 문장 부호는?", "물음표(?)", listOf("마침표(.)", "쉼표(,)", "느낌표(!)"), "'오늘 급식은 뭐예요?'처럼 궁금한 것을 물을 때 물음표를 써요!"),

        KoreanQuestionTemplate(2, 2, MathTopic.KOREAN_SPELLING, "할머니께 '밥 먹었어요?'를 알맞은 높임 표현으로 바꾼 것은?", "진지 드셨어요?", listOf("밥 드셨어요?", "진지 먹었어요?", "밥 잡수었니?"), "어른께는 '밥 → 진지', '먹다 → 드시다(잡수시다)'로 높여 말해요!"),
        KoreanQuestionTemplate(2, 2, MathTopic.KOREAN_SPELLING, "다음 중 맞춤법이 올바르게 쓰인 낱말은?", "며칠", listOf("몇일", "몃일", "며칠날"), "발음이 [며칠]이므로 표기도 항상 '며칠'로 써요!"),
        KoreanQuestionTemplate(2, 2, MathTopic.KOREAN_SPELLING, "'기쁘다'와 비슷한 뜻을 가진 낱말은?", "즐겁다(행복하다)", listOf("슬프다", "화나다", "무섭다"), "뜻이 비슷한 낱말을 유의어(비슷한 말)라고 해요!"),
        KoreanQuestionTemplate(2, 2, MathTopic.KOREAN_SPELLING, "깜짝 놀라거나 감동했을 때 문장 끝에 붙이는 문장 부호는?", "느낌표(!)", listOf("물음표(?)", "가운뎃점(·)", "쉼표(,)"), "'와, 무지개가 떴다!'처럼 강한 감정을 나타낼 때 써요!"),

        KoreanQuestionTemplate(3, 3, MathTopic.KOREAN_SPELLING, "다음 중 맞춤법이 올바른 표현은?", "오랜만에 만났다.", listOf("오랫만에 만났다.", "오랜만에 만낫다.", "오랫만애 만났다."), "'오래간만에'가 줄어든 말이므로 '오랜만에'가 맞아요!"),
        KoreanQuestionTemplate(3, 3, MathTopic.KOREAN_SPELLING, "다음 중 맞춤법이 올바른 문장은?", "금세 어두워졌다.", listOf("금새 어두워졌다.", "금새 어두워졋다.", "금세 어두워졋다."), "'금시에'가 줄어든 말이므로 '금세'가 올바른 표기예요!"),
        KoreanQuestionTemplate(3, 3, MathTopic.KOREAN_PROVERB, "관용 표현 '귀가 얇다'의 뜻으로 알맞은 것은?", "남의 말을 쉽게 믿고 잘 흔들린다", listOf("귀 크기가 작다", "소리를 잘 못 듣는다", "음악을 아주 좋아한다"), "줏대 없이 주변 이야기에 쉽게 흔들릴 때 쓰는 표현이에요!"),
        KoreanQuestionTemplate(3, 3, MathTopic.KOREAN_SPELLING, "글에서 각 문단의 가장 중요한 생각을 담은 문장을 무엇이라 할까요?", "중심 문장", listOf("뒷받침 문장", "꾸미는 문장", "감탄 문장"), "중심 문장을 찾으면 글 전체 내용을 쉽게 요약할 수 있어요!"),

        KoreanQuestionTemplate(4, 4, MathTopic.KOREAN_SPELLING, "다음 중 '되'와 '돼'의 쓰임이 올바른 문장은?", "이제 숙제를 다 해도 돼.", listOf("이제 숙제를 다 해도 되.", "훌륭한 어른이 돼고 싶다.", "비가 오면 안 되요."), "'되어'로 바꾸어 자연스러우면 '돼', '되' 그대로면 '되'를 써요!"),
        KoreanQuestionTemplate(4, 4, MathTopic.KOREAN_SPELLING, "다음 중 '왠지'와 '웬지'의 표기가 올바른 것은?", "오늘은 왠지 좋은 일이 생길 것 같다.", listOf("오늘은 웬지 좋은 일이 생길 것 같다.", "왠 일로 일찍 왔니?", "그게 왠 소리야?"), "'왜인지'가 줄어든 말은 '왠지', 나머지는 대부분 '웬(웬일, 웬만큼)'을 써요!"),
        KoreanQuestionTemplate(4, 4, MathTopic.KOREAN_PROVERB, "관용 표현 '손이 크다'의 뜻으로 알맞은 것은?", "씀씀이가 크고 넉넉하다", listOf("손바닥 길이가 길다", "물건을 잘 떨어뜨린다", "글씨를 크게 쓴다"), "음식을 아주 푸짐하게 차리거나 베푸는 규모가 클 때 써요!"),
        KoreanQuestionTemplate(4, 4, MathTopic.KOREAN_SPELLING, "어떤 대상이나 현상을 알기 쉽게 풀어서 정보를 전달하는 목적의 글은?", "설명문", listOf("기행문", "동시", "일기"), "처음-가운데-끝 구조로 객관적인 사실을 알기 쉽게 설명해요!"),

        KoreanQuestionTemplate(5, 5, MathTopic.KOREAN_SPELLING, "'내 마음은 호수요'처럼 '~은 ~이다' 형태로 대상을 직접 빗대어 표현하는 비유법은?", "은유법", listOf("직유법", "과장법", "반어법"), "'~처럼·~같이'를 쓰면 직유법, 곧바로 연결하면 은유법이에요!"),
        KoreanQuestionTemplate(5, 5, MathTopic.KOREAN_SPELLING, "'바람이 나뭇잎에게 속삭인다'처럼 사람이 아닌 대상을 사람처럼 표현하는 법은?", "의인법", listOf("직유법", "대구법", "도치법"), "자연물이나 사물에 사람의 감정과 행동을 불어넣어 생생하게 표현해요!"),
        KoreanQuestionTemplate(5, 5, MathTopic.KOREAN_SPELLING, "다음 중 '로서'와 '로써'가 올바르게 쓰인 문장은?", "학생으로서 본분을 다하고, 대화로써 갈등을 풀었다.", listOf("학생로써 본분을 다하고, 대화로서 갈등을 풀었다.", "연필로서 그림을 그렸다.", "반장로써 회의를 이끌었다."), "지위·자격은 '로서', 수단·도구·재료는 '로써'를 써요!"),
        KoreanQuestionTemplate(5, 5, MathTopic.KOREAN_SPELLING, "낱말 '밤낮', '돌다리'처럼 둘 이상의 어근이 합쳐져 이루어진 말은?", "합성어", listOf("파생어", "단일어", "외래어"), "접사가 붙어 만들어진 '풋사과·지우개'는 파생어, 어근끼리 합치면 합성어예요!"),

        KoreanQuestionTemplate(6, 6, MathTopic.KOREAN_SPELLING, "주장과 그 주장을 뒷받침하는 타당한 근거를 들어 독자를 설득하는 글은?", "논설문", listOf("설명문", "전기문", "수필"), "서론(주장 제시) - 본론(근거와 사례) - 결론(요약 및 강조)으로 구성해요!"),
        KoreanQuestionTemplate(6, 6, MathTopic.KOREAN_SPELLING, "'소리 없는 아우성'처럼 겉으로는 모순되어 보이지만 그 속에 깊은 진실을 담은 표현법은?", "역설법", listOf("직유법", "의인법", "대구법"), "서로 반대되는 말을 나란히 놓아 강렬한 여운을 남겨요!"),
        KoreanQuestionTemplate(6, 6, MathTopic.KOREAN_SPELLING, "실제 속마음과 정반대로 말하여 의미를 강조하는 표현법('늦게 온 친구에게 참 일찍도 왔네')은?", "반어법", listOf("역설법", "과장법", "은유법"), "비꼬거나 강조할 때 본뜻과 반대되는 표현을 쓰는 수사법이에요!"),
        KoreanQuestionTemplate(6, 6, MathTopic.KOREAN_SPELLING, "다음 중 '부치다'와 '붙이다'가 올바르게 쓰인 문장은?", "편지에 우표를 붙여서 할머니께 부쳤다.", listOf("편지에 우표를 부쳐서 할머니께 붙였다.", "전기를 붙여서 요리했다.", "비밀에 붙였다."), "맞닿아 떨어지지 않게 할 때는 '붙이다', 보내거나 안건에 올릴 때는 '부치다'예요!")
    )

    private val byGrade: Map<Int, List<KoreanQuestionTemplate>> = (1..6).associateWith { g ->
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
