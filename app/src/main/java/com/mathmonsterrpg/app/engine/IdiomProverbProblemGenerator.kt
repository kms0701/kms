package com.mathmonsterrpg.app.engine

import com.mathmonsterrpg.app.model.MathProblem
import com.mathmonsterrpg.app.model.MathTopic
import kotlin.random.Random

private data class IdiomProverbTemplate(
    val minGrade: Int,
    val maxGrade: Int,
    val topic: MathTopic,
    val question: String,
    val correct: String,
    val distractors: List<String>,
    val hint: String
)

class IdiomProverbProblemGenerator(
    private val random: Random = Random.Default
) {
    // 초등 1~6학년 사자성어·우리말 속담 전용 120문제 (학년별 20문제)
    private val questionBank: List<IdiomProverbTemplate> = listOf(
        // ===== 1학년 (20문제: 친숙한 기초 속담 & 쉬운 사자성어 입문) =====
        IdiomProverbTemplate(1, 1, MathTopic.PROVERB_QUIZ, "속담 '가는 말이 고와야 ( )'의 빈칸은?", "오는 말이 곱다", listOf("잠이 잘 온다", "키가 커진다", "친구가 놀란다"), "내가 먼저 예쁘게 말하면 상대방도 예쁘게 대답해 줘요!"),
        IdiomProverbTemplate(1, 1, MathTopic.PROVERB_QUIZ, "속담 '티끌 모아 ( )'의 빈칸에 알맞은 말은?", "태산", listOf("바다", "하늘", "구름"), "작은 먼지라도 꾸준히 모으면 커다란 산이 돼요!"),
        IdiomProverbTemplate(1, 1, MathTopic.PROVERB_QUIZ, "속담 '시작이 ( )이다'의 빈칸에 알맞은 말은?", "반", listOf("끝", "전부", "하나"), "첫걸음을 내디디면 벌써 절반을 해낸 것과 같아요!"),
        IdiomProverbTemplate(1, 1, MathTopic.PROVERB_QUIZ, "속담 '원숭이도 나무에서 ( )'의 빈칸은?", "떨어진다", listOf("잠을 잔다", "노래한다", "웃는다"), "아무리 잘하는 사람도 가끔 실수할 수 있다는 뜻이에요!"),
        IdiomProverbTemplate(1, 1, MathTopic.PROVERB_QUIZ, "속담 '낮말은 새가 듣고 ( )'의 빈칸은?", "밤말은 쥐가 듣는다", listOf("아침말은 개가 듣는다", "밤말은 별이 듣는다", "낮말은 꽃이 듣는다"), "아무도 없을 때도 항상 말조심을 해야 해요!"),
        IdiomProverbTemplate(1, 1, MathTopic.PROVERB_QUIZ, "속담 '백지장도 ( )'의 빈칸에 알맞은 말은?", "맞들면 낫다", listOf("접으면 작다", "그리면 예쁘다", "날리면 빠르다"), "쉬운 일이라도 함께 힘을 합치면 더 쉬워져요!"),
        IdiomProverbTemplate(1, 1, MathTopic.PROVERB_QUIZ, "속담 '콩 심은 데 콩 나고 ( )'의 빈칸은?", "팥 심은 데 팥 난다", listOf("물 준 데 꽃 핀다", "쌀 심은 데 밥 난다", "감 심은 데 배 난다"), "원인에 따라 그에 맞는 결과가 생긴다는 뜻이에요!"),
        IdiomProverbTemplate(1, 1, MathTopic.PROVERB_QUIZ, "속담 '천 리 길도 ( )부터'의 빈칸은?", "한 걸음", listOf("두 걸음", "달리기", "비행기"), "큰일도 작은 첫걸음부터 차근차근 시작해야 해요!"),
        IdiomProverbTemplate(1, 1, MathTopic.PROVERB_QUIZ, "속담 '웃는 얼굴에 ( )'의 뜻은?", "기분 좋게 웃는 사람에게는 화를 내기 어렵다", listOf("웃으면 복이 도망간다", "항상 무섭게 말해야 한다", "울어야 칭찬받는다"), "밝게 웃으며 대하면 서로 사이가 좋아져요!"),
        IdiomProverbTemplate(1, 1, MathTopic.PROVERB_QUIZ, "속담 '식은 죽 먹기'는 어떤 일을 뜻할까요?", "아주 쉬운 일", listOf("아주 어려운 일", "매우 뜨거운 일", "배고픈 일"), "뜨거운 죽은 불어 먹어야 하지만 식은 죽은 금방 먹어요!"),
        IdiomProverbTemplate(1, 1, MathTopic.PROVERB_QUIZ, "속담 '하늘의 별 따기'는 어떤 일을 뜻할까요?", "이루기 아주 어려운 일", listOf("매우 쉬운 일", "밤에 산책하는 일", "별을 세는 일"), "손이 닿지 않는 밤하늘 별을 따는 것처럼 아주 힘들다는 뜻이에요!"),
        IdiomProverbTemplate(1, 1, MathTopic.PROVERB_QUIZ, "속담 '개구리 올챙이 적 생각 못 한다'의 뜻은?", "지금 잘된다고 어려웠던 옛날을 잊어버림", listOf("개구리는 수영을 못한다", "올챙이는 다리가 길다", "봄이 오면 잠을 잔다"), "어려웠던 처음 시절을 잊지 말고 겸손하라는 뜻이에요!"),
        IdiomProverbTemplate(1, 1, MathTopic.PROVERB_QUIZ, "속담 '호랑이도 제 말 하면 온다'의 뜻은?", "누구 이야기를 하고 있을 때 마침 그 사람이 나타남", listOf("호랑이는 말을 잘한다", "산에 가면 호랑이가 있다", "소리를 크게 질러야 한다"), "이야기하던 주인공이 딱 맞게 등장할 때 쓰는 속담이에요!"),
        IdiomProverbTemplate(1, 1, MathTopic.PROVERB_QUIZ, "속담 '그림의 떡'의 뜻은?", "보기만 하고 실제로 가질 수 없는 것", listOf("아주 맛있는 떡", "예쁘게 그린 그림", "명절에 먹는 음식"), "종이에 그려진 떡은 아무리 맛있어 보여도 먹을 수 없어요!"),
        IdiomProverbTemplate(1, 1, MathTopic.IDIOM_QUIZ, "사자성어 '일석이조(一石二鳥)'의 쉬운 뜻은?", "한 번에 두 가지 좋은 일을 얻음", listOf("돌을 멀리 던짐", "새 두 마리를 키움", "아침 일찍 일어남"), "돌 하나로 새 두 마리를 잡는다는 재미있는 말이에요!"),
        IdiomProverbTemplate(1, 1, MathTopic.IDIOM_QUIZ, "사자성어 '작심삼일(作心三日)'의 쉬운 뜻은?", "결심이 사흘 만에 흐지부지됨", listOf("삼 일 동안 여행감", "마음이 아주 착함", "세 친구와 함께 놈"), "다짐을 하고 3일 만에 포기하는 것을 뜻해요!"),
        IdiomProverbTemplate(1, 1, MathTopic.IDIOM_QUIZ, "사자성어 '동문서답(東問西答)'의 쉬운 뜻은?", "물어본 말에 엉뚱한 대답을 함", listOf("정답을 아주 잘 맞힘", "동쪽과 서쪽을 여행함", "큰 소리로 인사함"), "동쪽을 물었는데 서쪽을 대답한다는 뜻이에요!"),
        IdiomProverbTemplate(1, 1, MathTopic.IDIOM_QUIZ, "사자성어 '백발백중(百發百中)'의 쉬운 뜻은?", "쏘는 족족 백 번 다 맞힘", listOf("백 번 틀림", "백 명의 친구가 모임", "멀리 도망감"), "무엇이든 정확하게 척척 맞힌다는 뜻이에요!"),
        IdiomProverbTemplate(1, 1, MathTopic.PROVERB_QUIZ, "속담 '서당 개 삼 년에 풍월을 읊는다'의 뜻은?", "오래 보고 들으면 저절로 익히게 된다", listOf("강아지를 학교에 데려간다", "3년 동안 잠만 잔다", "시를 쓰면 안 된다"), "자꾸 보고 듣다 보면 누구나 실력이 늘어요!"),
        IdiomProverbTemplate(1, 1, MathTopic.PROVERB_QUIZ, "속담 '고래 싸움에 새우 등 터진다'의 뜻은?", "힘센 이들 싸움에 약한 이가 피해를 입음", listOf("새우가 고래를 이김", "바다에서 헤엄을 잘 침", "함께 사이좋게 놈"), "큰 동물들이 싸울 때 옆에 있던 작은 새우가 다쳐요!"),

        // ===== 2학년 (20문제: 생활 속담 & 기초 사자성어) =====
        IdiomProverbTemplate(2, 2, MathTopic.PROVERB_QUIZ, "속담 '세 살 버릇 ( )까지 간다'의 빈칸은?", "여든", listOf("열 살", "스무 살", "내일"), "어릴 때 들인 습관은 어른이 되어서도 오래간다는 뜻이에요!"),
        IdiomProverbTemplate(2, 2, MathTopic.PROVERB_QUIZ, "속담 '소 잃고 ( ) 고친다'의 빈칸은?", "외양간", listOf("지붕", "울타리", "대문"), "일이 이미 잘못된 뒤에 뒤늦게 대비한다는 뜻이에요!"),
        IdiomProverbTemplate(2, 2, MathTopic.PROVERB_QUIZ, "속담 '등잔 밑이 ( )'의 빈칸은?", "어둡다", listOf("밝다", "따뜻하다", "시원하다"), "가까이 있는 것을 오히려 잘 보지 못한다는 뜻이에요!"),
        IdiomProverbTemplate(2, 2, MathTopic.PROVERB_QUIZ, "속담 '우물 안 ( )'의 빈칸은?", "개구리", listOf("물고기", "거북이", "올챙이"), "좁은 세상만 알고 넓은 세상을 모르는 사람을 비유해요!"),
        IdiomProverbTemplate(2, 2, MathTopic.PROVERB_QUIZ, "속담 '돌다리도 ( ) 보고 건너라'의 빈칸은?", "두들겨", listOf("뛰어", "눈 감고", "웃으며"), "안전해 보이는 일도 꼼꼼히 확인하고 조심하라는 뜻이에요!"),
        IdiomProverbTemplate(2, 2, MathTopic.PROVERB_QUIZ, "속담 '발 없는 말이 ( ) 간다'의 빈칸은?", "천 리", listOf("십 리", "옆집", "학교"), "말은 퍼지는 속도가 아주 빠르니 조심해야 해요!"),
        IdiomProverbTemplate(2, 2, MathTopic.PROVERB_QUIZ, "속담 '금강산도 ( )'의 빈칸은?", "식후경", listOf("등산", "소풍", "그림"), "아무리 멋진 구경도 배가 부른 뒤에야 즐겁다는 뜻이에요!"),
        IdiomProverbTemplate(2, 2, MathTopic.PROVERB_QUIZ, "속담 '아니 땐 굴뚝에 ( ) 날까'의 빈칸은?", "연기", listOf("바람", "불꽃", "구름"), "원인이 없는데 결과가 생길 리 없다는 뜻이에요!"),
        IdiomProverbTemplate(2, 2, MathTopic.PROVERB_QUIZ, "속담 '빈 수레가 ( )'의 빈칸은?", "요란하다", listOf("조용하다", "무겁다", "느리다"), "실속 없는 사람이 오히려 더 떠들고 자랑한다는 뜻이에요!"),
        IdiomProverbTemplate(2, 2, MathTopic.PROVERB_QUIZ, "속담 '공든 탑이 ( )'의 빈칸은?", "무너지랴", listOf("작아지랴", "사라지랴", "흔들리랴"), "정성을 다해 노력한 일은 결코 헛되지 않는다는 뜻이에요!"),
        IdiomProverbTemplate(2, 2, MathTopic.PROVERB_QUIZ, "속담 '까마귀 날자 ( ) 떨어진다'의 빈칸은?", "배", listOf("사과", "감", "밤"), "아무 관계없는 일이 우연히 겹쳐 의심받는 상황이에요!"),
        IdiomProverbTemplate(2, 2, MathTopic.PROVERB_QUIZ, "속담 '누워서 ( ) 먹기'의 빈칸은?", "떡", listOf("밥", "사과", "국수"), "아주 손쉽고 편안하게 할 수 있는 일을 뜻해요!"),
        IdiomProverbTemplate(2, 2, MathTopic.IDIOM_QUIZ, "사자성어 '십시일반(十匙一飯)'의 뜻은?", "여러 사람이 조금씩 도우면 큰 힘이 됨", listOf("열 번 도전해 이김", "밥을 아주 많이 먹음", "혼자 모든 일을 함"), "열 숟가락이 모이면 한 그릇 밥이 된다는 뜻이에요!"),
        IdiomProverbTemplate(2, 2, MathTopic.IDIOM_QUIZ, "사자성어 '이심전심(以心傳心)'의 뜻은?", "말하지 않아도 서로 마음이 통함", listOf("마음을 두 번 바꿈", "큰 소리로 말함", "서로 다투고 헤어짐"), "마음에서 마음으로 그대로 전해진다는 뜻이에요!"),
        IdiomProverbTemplate(2, 2, MathTopic.IDIOM_QUIZ, "사자성어 '칠전팔기(七顚八起)'의 뜻은?", "여러 번 실패해도 다시 일어남", listOf("일곱 시에 일어남", "여덟 친구와 놀음", "한 번에 성공함"), "일곱 번 넘어져도 여덟 번 일어난다는 불굴의 의지예요!"),
        IdiomProverbTemplate(2, 2, MathTopic.IDIOM_QUIZ, "사자성어 '동고동락(同苦同樂)'의 뜻은?", "괴로움과 즐거움을 함께 나눔", listOf("같은 반에서 공부함", "음악을 함께 들음", "혼자 어려움을 견딤"), "힘들 때도 기쁠 때도 언제나 함께한다는 뜻이에요!"),
        IdiomProverbTemplate(2, 2, MathTopic.IDIOM_QUIZ, "사자성어 '유비무환(有備無患)'의 뜻은?", "미리 준비하면 근심이 없다", listOf("준비를 미루고 쉰다", "비가 오면 우산을 쓴다", "걱정을 사서 한다"), "준비(備)가 있으면 걱정(患)이 없다는 교훈이에요!"),
        IdiomProverbTemplate(2, 2, MathTopic.IDIOM_QUIZ, "사자성어 '금상첨화(錦上添花)'의 뜻은?", "좋은 일에 더욱 좋은 일이 더해짐", listOf("꽃을 예쁘게 그림", "어려운 일이 겹침", "선물을 잃어버림"), "아름다운 비단 위에 꽃을 더한다는 뜻이에요!"),
        IdiomProverbTemplate(2, 2, MathTopic.PROVERB_QUIZ, "속담 '꿩 먹고 알 먹기'와 가장 뜻이 비슷한 사자성어는?", "일석이조(一石二鳥)", listOf("작심삼일(作心三日)", "동문서답(東問西答)", "설상가상(雪上加霜)"), "한 가지 일로 두 가지 이익을 함께 얻는다는 뜻이에요!"),
        IdiomProverbTemplate(2, 2, MathTopic.PROVERB_QUIZ, "속담 '엎친 데 덮친 격'과 가장 뜻이 비슷한 사자성어는?", "설상가상(雪上加霜)", listOf("금상첨화(錦上添花)", "유비무환(有備無患)", "이심전심(以心傳心)"), "안 좋은 일이 연달아 겹쳐 일어나는 상황이에요!"),

        // ===== 3학년 (20문제: 초등 필수 속담 & 사자성어 짝짓기) =====
        IdiomProverbTemplate(3, 3, MathTopic.PROVERB_QUIZ, "속담 '구슬이 서 말이라도 꿰어야 보배'의 뜻은?", "아무리 좋은 것도 쓸모 있게 다듬고 활용해야 가치가 있다", listOf("보석을 많이 사야 한다", "구슬치기를 잘해야 한다", "바느질을 매일 해야 한다"), "좋은 재료나 재능도 직접 써서 완성해야 빛이 나요!"),
        IdiomProverbTemplate(3, 3, MathTopic.PROVERB_QUIZ, "속담 '바늘 도둑이 소 도둑 된다'의 뜻은?", "작은 나쁜 짓을 고치지 않으면 점점 큰 죄를 짓게 된다", listOf("바느질을 조심해야 한다", "소를 잘 키워야 한다", "물건을 숨겨 두어야 한다"), "사소한 잘못이라도 어릴 때 바로잡아야 해요!"),
        IdiomProverbTemplate(3, 3, MathTopic.PROVERB_QUIZ, "속담 '낫 놓고 기역 자도 모른다'의 뜻은?", "아주 쉬운 글자조차 모를 정도로 몹시 무식함", listOf("농사를 아주 잘 짓는다", "글씨를 예쁘게 쓴다", "도구를 잘 정리한다"), "'ㄱ' 모양을 닮은 낫을 보고도 글자를 모른다는 비유예요!"),
        IdiomProverbTemplate(3, 3, MathTopic.PROVERB_QUIZ, "속담 '뱁새가 황새 따라가다 가랑이 찢어진다'의 뜻은?", "자기 분수와 능력에 맞지 않게 무리하게 남을 따라 하면 해를 입음", listOf("새들은 서로 친하게 지낸다", "다리가 길수록 빨리 걷는다", "누구든 따라 하면 성공한다"), "자신의 처지와 능력에 맞게 행동해야 한다는 교훈이에요!"),
        IdiomProverbTemplate(3, 3, MathTopic.PROVERB_QUIZ, "속담 '벼는 익을수록 고개를 숙인다'의 뜻은?", "실력과 덕이 깊은 사람일수록 더욱 겸손하다", listOf("가을에는 벼가 무겁다", "키가 크면 허리를 숙인다", "농부에게 감사해야 한다"), "잘났다고 뽐내지 않고 겸손한 태도를 강조하는 속담이에요!"),
        IdiomProverbTemplate(3, 3, MathTopic.PROVERB_QUIZ, "속담 '길고 짧은 것은 대어 보아야 안다'의 뜻은?", "누가 더 나은지는 실제로 겨루어 보아야 알 수 있다", listOf("자를 항상 가지고 다녀야 한다", "키가 큰 사람이 무조건 이긴다", "짧은 것이 더 편리하다"), "겉모습만 보고 미리 판단하지 말고 직접 해 보라는 뜻이에요!"),
        IdiomProverbTemplate(3, 3, MathTopic.PROVERB_QUIZ, "속담 '말 한마디에 천 냥 빚도 갚는다'의 뜻은?", "말을 조리 있고 따뜻하게 하면 큰 어려움도 해결할 수 있다", listOf("돈을 빌리면 말로 갚는다", "목소리가 커야 유리하다", "말을 적게 할수록 부자가 된다"), "따뜻하고 지혜로운 말의 큰 힘을 강조해요!"),
        IdiomProverbTemplate(3, 3, MathTopic.PROVERB_QUIZ, "속담 '열 번 찍어 안 넘어가는 나무 없다'의 뜻은?", "아무리 어려운 일도 포기하지 않고 계속 노력하면 결국 이룬다", listOf("나무를 열 번만 베어야 한다", "힘이 세야 성공한다", "한 번에 끝내는 것이 좋다"), "꾸준한 끈기와 노력의 중요성을 알려 주는 속담이에요!"),
        IdiomProverbTemplate(3, 3, MathTopic.PROVERB_QUIZ, "속담 '달면 삼키고 쓰면 뱉는다'의 뜻은?", "자기에게 이익이 되면 가까이하고 불리하면 멀리하는 얄미운 태도", listOf("맛있는 음식만 골라 먹는다", "건강을 위해 쓴 약을 먹는다", "음식을 아껴 먹는다"), "신의 없이 이익만 따지는 행동을 비판하는 속담이에요!"),
        IdiomProverbTemplate(3, 3, MathTopic.PROVERB_QUIZ, "속담 '소귀에 경 읽기'의 뜻은?", "아무리 가르치고 일러 주어도 전혀 알아듣지 못함", listOf("소에게 책을 읽어 주면 좋다", "동물도 공부를 잘한다", "조용히 책을 읽어야 한다"), "상대방이 전혀 이해하거나 귀담아듣지 않을 때 써요!"),
        IdiomProverbTemplate(3, 3, MathTopic.IDIOM_QUIZ, "사자성어 '우공이산(愚公移山)'의 뜻은?", "끊임없이 노력하면 아무리 큰 일도 이룰 수 있음", listOf("산을 피해 돌아감", "어리석어 일을 망침", "산에 올라가 휴식함"), "어리석어 보여도 묵묵히 산을 옮긴다는 이야기에서 나왔어요!"),
        IdiomProverbTemplate(3, 3, MathTopic.IDIOM_QUIZ, "사자성어 '고진감래(苦盡甘來)'의 뜻은?", "고생 끝에 즐거움이 찾아온다", listOf("단 음식만 좋아한다", "어려움을 피해 도망친다", "쓴 약을 먹지 않는다"), "쓴 것(苦)이 다하면 단 것(甘)이 온다는 뜻이에요!"),
        IdiomProverbTemplate(3, 3, MathTopic.IDIOM_QUIZ, "사자성어 '일취월장(日就月將)'의 뜻은?", "날로 달로 실력이 끊임없이 발전함", listOf("해와 달을 구경함", "한 달 동안 여행함", "매일 일찍 잠듦"), "매일매일 쉬지 않고 성장하는 모습을 칭찬할 때 써요!"),
        IdiomProverbTemplate(3, 3, MathTopic.IDIOM_QUIZ, "사자성어 '삼고초려(三顧草廬)'의 뜻은?", "훌륭한 인재를 얻기 위해 정성을 다해 찾아감", listOf("초가집을 세 채 지음", "세 번 생각하고 말함", "풀밭에서 세 번 쉼"), "유비가 제갈량을 모시기 위해 세 번 찾아간 고사예요!"),
        IdiomProverbTemplate(3, 3, MathTopic.IDIOM_QUIZ, "사자성어 '자업자득(自業自得)'의 뜻은?", "자기가 저지른 일의 결과를 자기가 그대로 받음", listOf("혼자 공부해 상을 받음", "남의 물건을 빌려 씀", "어려운 이웃을 도움"), "스스로 지은 일의 대가를 스스로 받는다는 뜻이에요!"),
        IdiomProverbTemplate(3, 3, MathTopic.IDIOM_QUIZ, "사자성어 '인과응보(因果應報)'의 뜻은?", "행한 원인에 따라 그에 맞는 결과를 받음", listOf("과일을 많이 따서 나눔", "서로 칭찬하고 격려함", "시험에서 백 점을 맞음"), "좋은 일을 하면 좋은 결과가, 나쁜 일을 하면 나쁜 결과가 따라요!"),
        IdiomProverbTemplate(3, 3, MathTopic.IDIOM_QUIZ, "사자성어 '문전성시(門前成市)'의 뜻은?", "찾아오는 사람이 많아 집 앞이 시장처럼 붐빔", listOf("시장에서 장사를 함", "집 앞을 깨끗이 청소함", "문을 굳게 닫아 둠"), "손님이 끊이지 않고 몰려드는 번창한 모습이에요!"),
        IdiomProverbTemplate(3, 3, MathTopic.IDIOM_QUIZ, "사자성어 '동분서주(東奔西走)'의 뜻은?", "사방으로 이리저리 매우 바쁘게 뛰어다님", listOf("동쪽과 서쪽으로 여행함", "달리기 대회에서 우승함", "가만히 앉아 생각함"), "일을 처리하느라 쉴 틈 없이 바쁘게 움직이는 모습이에요!"),
        IdiomProverbTemplate(3, 3, MathTopic.IDIOM_QUIZ, "사자성어 '일거양득(一擧兩得)'과 뜻이 같은 사자성어는?", "일석이조(一石二鳥)", listOf("작심삼일(作心三日)", "유비무환(有備無患)", "동문서답(東問西答)"), "한 번의 행동으로 두 가지 이득을 얻는다는 뜻이에요!"),
        IdiomProverbTemplate(3, 3, MathTopic.PROVERB_QUIZ, "속담 '우물 안 개구리'와 뜻이 가장 가까운 사자성어는?", "정저지와(井底之蛙)", listOf("청출어람(靑出於藍)", "대기만성(大器晩成)", "백발백중(百發百中)"), "우물(井) 바닥(底)의 개구리(蛙)라는 뜻의 사자성어예요!"),

        // ===== 4학년 (20문제: 중급 속담 & 핵심 사자성어) =====
        IdiomProverbTemplate(4, 4, MathTopic.IDIOM_QUIZ, "사자성어 '역지사지(易地思之)'의 뜻은?", "상대방과 처지를 바꾸어 생각해 봄", listOf("먼 곳으로 여행을 감", "땅을 넓게 가꿈", "옛날 일을 떠올림"), "남을 배려하고 이해할 때 꼭 필요한 태도예요!"),
        IdiomProverbTemplate(4, 4, MathTopic.IDIOM_QUIZ, "사자성어 '청출어람(靑出於藍)'의 뜻은?", "제자가 스승보다 더 뛰어난 실력을 갖춤", listOf("푸른 바다를 항해함", "가을 하늘이 맑음", "오랜 친구를 만남"), "쪽에서 나온 푸른빛이 원래 쪽보다 더 푸르다는 뜻이에요!"),
        IdiomProverbTemplate(4, 4, MathTopic.IDIOM_QUIZ, "사자성어 '대기만성(大器晩成)'의 뜻은?", "큰 인물은 오랜 노력 끝에 늦게 이루어짐", listOf("큰 그릇을 빨리 만듦", "매일 일찍 일어남", "큰 잔치를 엶"), "당장 결과가 늦더라도 꾸준히 노력하면 크게 성공해요!"),
        IdiomProverbTemplate(4, 4, MathTopic.IDIOM_QUIZ, "사자성어 '새옹지마(塞翁之馬)'의 뜻은?", "인생의 좋은 일과 나쁜 일은 예측하기 어려움", listOf("말을 아주 빠르게 탐", "변방을 굳게 지킴", "노인이 말을 선물함"), "나쁜 일이 복이 되기도 하고, 좋은 일이 화가 되기도 한다는 고사예요!"),
        IdiomProverbTemplate(4, 4, MathTopic.IDIOM_QUIZ, "사자성어 '오비이락(烏飛梨落)'과 뜻이 같은 속담은?", "까마귀 날자 배 떨어진다", listOf("소 잃고 외양간 고친다", "티끌 모아 태산", "등잔 밑이 어둡다"), "우연히 때가 겹쳐 억울하게 의심받는 상황이에요!"),
        IdiomProverbTemplate(4, 4, MathTopic.IDIOM_QUIZ, "사자성어 '화룡점정(畫龍點睛)'의 뜻은?", "가장 중요한 마지막 마무리로 작품을 완성함", listOf("용 그림을 크게 그림", "처음부터 다시 시작함", "위험한 일을 겪음"), "용을 그린 뒤 마지막에 눈동자를 찍어 생명을 불어넣는다는 뜻이에요!"),
        IdiomProverbTemplate(4, 4, MathTopic.IDIOM_QUIZ, "사자성어 '결초보은(結草報恩)'의 뜻은?", "죽어서도 잊지 않고 받은 은혜를 반드시 갚음", listOf("풀을 엮어 집을 지음", "약속 시간을 잘 지킴", "어려운 친구를 위로함"), "풀을 묶어 적장의 말을 넘어뜨려 은혜를 갚은 고사에서 나왔어요!"),
        IdiomProverbTemplate(4, 4, MathTopic.IDIOM_QUIZ, "사자성어 '어부지리(漁夫之利)'의 뜻은?", "둘이 다투는 사이에 제3자가 뜻밖의 이익을 얻음", listOf("물고기를 많이 잡음", "부지런히 일해 성공함", "서로 양보해 화해함"), "도요새와 조개가 다투다 어부에게 둘 다 잡힌 이야기예요!"),
        IdiomProverbTemplate(4, 4, MathTopic.IDIOM_QUIZ, "사자성어 '백문이불여일견(百聞不如一見)'의 뜻은?", "백 번 듣는 것보다 한 번 직접 보는 것이 낫다", listOf("백 권의 책을 다 읽음", "눈을 감고 깊이 생각함", "소문을 빨리 퍼뜨림"), "직접 눈으로 보고 경험하는 것이 가장 확실하다는 뜻이에요!"),
        IdiomProverbTemplate(4, 4, MathTopic.IDIOM_QUIZ, "사자성어 '온고지신(溫故知新)'의 뜻은?", "옛것을 익히고 그것을 바탕으로 새것을 앎", listOf("따뜻한 방에서 휴식함", "새 물건만 골라 씀", "옛 친구에게 편지를 씀"), "과거의 지혜를 배워 새로운 미래를 여는 태도예요!"),
        IdiomProverbTemplate(4, 4, MathTopic.PROVERB_QUIZ, "속담 '마파람에 게 눈 감추듯'의 뜻은?", "음식을 매우 빠른 속도로 먹어 치우는 모습", listOf("바람이 아주 세게 분다", "게가 눈을 꼭 감고 잔다", "천천히 음식을 맛본다"), "눈 깜짝할 사이에 음식이 다 사라질 때 쓰는 속담이에요!"),
        IdiomProverbTemplate(4, 4, MathTopic.PROVERB_QUIZ, "속담 '가재는 게 편'의 뜻은?", "모양이나 처지가 비슷한 사람끼리 서로 편을 듦", listOf("바다 동물은 사이가 좋다", "가재와 게는 싸운다", "힘센 편에 붙어야 한다"), "겉모습과 습성이 닮은 가재와 게가 서로 감싸 준다는 비유예요!"),
        IdiomProverbTemplate(4, 4, MathTopic.PROVERB_QUIZ, "속담 '제 눈에 안경'의 뜻은?", "남이 보기엔 별로라도 자기 마음에 들면 좋아 보임", listOf("시력이 나쁘면 안경을 쓴다", "안경을 쓰면 똑똑해 보인다", "항상 남의 의견을 따라야 한다"), "사람마다 아름다움이나 취향의 기준이 다르다는 뜻이에요!"),
        IdiomProverbTemplate(4, 4, MathTopic.PROVERB_QUIZ, "속담 '도둑이 제 발 저리다'의 뜻은?", "잘못을 저지른 사람이 스스로 불안해하며 들킬까 걱정함", listOf("오래 서 있으면 발이 저리다", "도둑은 달리기가 빠르다", "남을 의심하면 안 된다"), "죄지은 사람이 아무도 뭐라 안 했는데 혼자 찔려하는 모습이에요!"),
        IdiomProverbTemplate(4, 4, MathTopic.PROVERB_QUIZ, "속담 '사공이 많으면 배가 산으로 간다'의 뜻은?", "주장하는 사람이 너무 많으면 일이 엉뚱한 방향으로 감", listOf("배를 여러 사람이 몰아야 빠르다", "산에서도 배를 탈 수 있다", "친구가 많으면 항상 좋다"), "의견이 하나로 모이지 않으면 오히려 일을 그르친다는 뜻이에요!"),
        IdiomProverbTemplate(4, 4, MathTopic.PROVERB_QUIZ, "속담 '호미로 막을 것을 가래로 막는다'의 뜻은?", "작을 때 쉽게 해결할 일을 미루다 크게 키워 고생함", listOf("농기구를 잘 챙겨야 한다", "큰 도구가 항상 더 좋다", "미리 준비해 쉽게 끝낸다"), "작은 문제일 때 바로 고치는 것이 훨씬 쉽다는 교훈이에요!"),
        IdiomProverbTemplate(4, 4, MathTopic.PROVERB_QUIZ, "속담 '고양이 목에 방울 달기'의 뜻은?", "말은 그럴듯하지만 실제로는 실행하기 매우 어려운 계획", listOf("고양이를 예쁘게 꾸미는 일", "매우 간단하고 쉬운 일", "방울 소리가 아름답다"), "쥐들이 회의는 잘했지만 아무도 고양이에게 방울을 달지 못한 우화예요!"),
        IdiomProverbTemplate(4, 4, MathTopic.PROVERB_QUIZ, "속담 '하룻강아지 범 무서운 줄 모른다'의 뜻은?", "철없이 무서운 상대인 줄도 모르고 함부로 덤빔", listOf("강아지가 호랑이보다 세다", "어린 강아지가 용감하다", "동물은 서로 친하다"), "경험이 부족해 위험한 줄 모르고 나서는 모습이에요!"),
        IdiomProverbTemplate(4, 4, MathTopic.IDIOM_QUIZ, "사자성어 '과유불급(過猶不及)'의 뜻은?", "지나친 것은 모자람만 못하다", listOf("많을수록 무조건 좋다", "과일을 많이 먹으면 좋다", "서둘러 끝내야 한다"), "무엇이든 알맞은 정도(중용)를 지키는 것이 가장 좋다는 뜻이에요!"),
        IdiomProverbTemplate(4, 4, MathTopic.IDIOM_QUIZ, "사자성어 '명실상부(名實相符)'의 뜻은?", "이름과 실제 내용이 서로 꼭 들어맞음", listOf("이름만 거창하고 실속이 없음", "서로 다른 의견을 나눔", "약속을 어기고 도망침"), "겉으로 알려진 명성과 실제 실력이 똑같이 훌륭하다는 뜻이에요!"),

        // ===== 5학년 (20문제: 고사성어 유래 & 심화 속담) =====
        IdiomProverbTemplate(5, 5, MathTopic.IDIOM_QUIZ, "사자성어 '각주구검(刻舟求劍)'의 뜻은?", "시대가 변했는데도 융통성 없이 옛 방식만 고집함", listOf("배를 정교하게 조각함", "보물 지도를 찾아 떠남", "검술을 열심히 연습함"), "움직이는 배에 칼 빠진 자리를 새겨 놓고 나중에 찾으려 한 고사예요!"),
        IdiomProverbTemplate(5, 5, MathTopic.IDIOM_QUIZ, "사자성어 '형설지공(螢雪之功)'의 뜻은?", "어려운 환경에서도 열심히 공부해 이룬 훌륭한 공적", listOf("눈사람을 정성껏 만듦", "반딧불이를 관찰함", "부유한 환경에서 공부함"), "반딧불(螢)과 눈빛(雪) 아래에서 책을 읽은 옛 학자들의 고사예요!"),
        IdiomProverbTemplate(5, 5, MathTopic.IDIOM_QUIZ, "사자성어 '사면초가(四面楚歌)'의 뜻은?", "사방이 적에게 둘러싸여 아무 도움도 받을 수 없는 고립 상태", listOf("사방에서 즐거운 노래가 들림", "네 방향에서 친구가 도와줌", "평화로운 잔치가 열림"), "초나라 항우가 사방에서 들리는 초나라 노래에 절망한 고사예요!"),
        IdiomProverbTemplate(5, 5, MathTopic.IDIOM_QUIZ, "사자성어 '조삼모사(朝三暮四)'의 뜻은?", "눈앞의 작은 차이에 속아 결국 같은 결과인 줄 모름", listOf("아침과 저녁에 운동함", "하루에 일곱 번 식사함", "매우 지혜롭게 계획함"), "원숭이들에게 도토리를 아침 3개·저녁 4개 대신 아침 4개·저녁 3개로 준 고사예요!"),
        IdiomProverbTemplate(5, 5, MathTopic.IDIOM_QUIZ, "사자성어 '모순(矛盾)'의 유래로 알맞은 뜻은?", "말이나 행동의 앞뒤가 서로 맞지 않음", listOf("창과 방패를 아주 잘 만듦", "전쟁에서 크게 승리함", "서로 힘을 합쳐 방어함"), "무엇이든 뚫는 창(矛)과 무엇이든 막는 방패(盾)를 함께 판 상인 이야기예요!"),
        IdiomProverbTemplate(5, 5, MathTopic.IDIOM_QUIZ, "사자성어 '와신상담(臥薪嘗膽)'의 뜻은?", "목표를 이루기 위해 온갖 고생을 견디며 마음을 다잡음", listOf("편안한 침대에서 푹 잠", "맛있는 음식을 찾아다님", "일을 포기하고 물러남"), "땔나무 위에서 자고 쓴 쓸개를 핥으며 복수를 다짐한 고사예요!"),
        IdiomProverbTemplate(5, 5, MathTopic.IDIOM_QUIZ, "사자성어 '권토중래(捲土重來)'의 뜻은?", "한 번 실패했어도 힘을 길러 다시 거세게 도전함", listOf("흙을 파서 집을 지음", "실패 뒤 영원히 포기함", "고향으로 돌아가 쉼"), "땅의 흙먼지를 일으키며 다시 쳐들어온다는 기상을 뜻해요!"),
        IdiomProverbTemplate(5, 5, MathTopic.IDIOM_QUIZ, "사자성어 '감언이설(甘言利說)'의 뜻은?", "남의 비위에 맞게 달콤한 말과 이로운 조건으로 꾀는 말", listOf("정직하고 바른 충고", "재미있는 동화 이야기", "서로를 위로하는 칭찬"), "달콤한 말 뒤에 속임수가 숨어 있을 때 조심해야 해요!"),
        IdiomProverbTemplate(5, 5, MathTopic.IDIOM_QUIZ, "사자성어 '동병상련(同病相憐)'의 뜻은?", "같은 처지나 어려움을 겪는 사람끼리 서로 가엾게 여기고 도움", listOf("같은 병원에서 치료받음", "서로 경쟁하며 다툼", "남의 아픔을 모른 척함"), "비슷한 고생을 해 본 사람끼리 가장 깊이 공감한다는 뜻이에요!"),
        IdiomProverbTemplate(5, 5, MathTopic.IDIOM_QUIZ, "사자성어 '구사일생(九死一生)'의 뜻은?", "아홉 번 죽을 뻔하다 한 번 살아남을 만큼 매우 위태로운 고비를 넘김", listOf("아주 평화롭게 살아감", "아홉 번 시험에 합격함", "건강하게 오래 살아감"), "거의 목숨을 잃을 뻔한 절체절명의 위기에서 간신히 살아난 상황이에요!"),
        IdiomProverbTemplate(5, 5, MathTopic.PROVERB_QUIZ, "속담 '개천에서 용 난다'의 뜻은?", "어려운 환경이나 평범한 집안에서 매우 뛰어난 인물이 나옴", listOf("강물에 용이 살고 있다", "부자 집안에서만 성공한다", "물을 깨끗이 지켜야 한다"), "환경이 넉넉하지 않아도 노력으로 크게 성공한 인물을 칭찬할 때 써요!"),
        IdiomProverbTemplate(5, 5, MathTopic.PROVERB_QUIZ, "속담 '배보다 배꼽이 더 크다'의 뜻은?", "중요한 본래의 것보다 딸린 부수적인 것이 더 크거나 비용이 많이 듦", listOf("배가 아주 고프다", "음식을 많이 먹어 배가 부르다", "중요한 일에 집중한다"), "1천 원짜리 물건을 사는데 배송비가 5천 원일 때 딱 맞는 속담이에요!"),
        IdiomProverbTemplate(5, 5, MathTopic.PROVERB_QUIZ, "속담 '지렁이도 밟으면 꿈틀한다'의 뜻은?", "아무리 약하고 순한 사람도 지나치게 업신여기면 저항한다", listOf("지렁이는 흙을 기름지게 한다", "발밑을 조심해서 걸어야 한다", "약한 사람은 늘 참아야 한다"), "약하다고 함부로 괴롭히면 안 된다는 경고를 담고 있어요!"),
        IdiomProverbTemplate(5, 5, MathTopic.PROVERB_QUIZ, "속담 '열 길 물속은 알아도 한 길 사람 속은 모른다'의 뜻은?", "사람의 속마음은 겉으로 드러나지 않아 헤아리기 매우 어렵다", listOf("수영을 배우는 것이 어렵다", "깊은 바다는 위험하다", "사람의 마음을 쉽게 알 수 있다"), "겉모습만 보고 사람의 본심을 단정하기 어렵다는 뜻이에요!"),
        IdiomProverbTemplate(5, 5, MathTopic.PROVERB_QUIZ, "속담 '소 잃고 외양간 고친다'와 뜻이 가장 가까운 사자성어는?", "망양보뢰(亡羊補牢)", listOf("유비무환(有備無患)", "일석이조(一石二鳥)", "청출어람(靑出於藍)"), "양을 잃은(亡羊) 뒤에 우리를 고친다(補牢)는 사자성어예요!"),
        IdiomProverbTemplate(5, 5, MathTopic.PROVERB_QUIZ, "속담 '우물에 가서 숭늉 찾는다'의 뜻은?", "일에는 차례가 있는데 성급하게 결과부터 서두름", listOf("우물물이 아주 시원하다", "밥을 빨리 지어 먹는다", "차근차근 순서를 지킨다"), "쌀도 안 씻고 밥도 안 지었는데 바로 숭늉부터 찾는 성급함을 비유해요!"),
        IdiomProverbTemplate(5, 5, MathTopic.PROVERB_QUIZ, "속담 '가랑비에 옷 젖는 줄 모른다'의 뜻은?", "아주 작은 손해나 변화도 계속 쌓이면 결국 크게 나타남", listOf("비가 올 때는 우산을 써야 한다", "소나기가 훨씬 시원하다", "작은 일은 신경 쓸 필요 없다"), "사소한 낭비나 나쁜 습관도 쌓이면 큰 문제가 돼요!"),
        IdiomProverbTemplate(5, 5, MathTopic.PROVERB_QUIZ, "속담 '콩으로 메주를 쑨다 해도 곧이듣지 않는다'의 뜻은?", "평소 거짓말을 자주 해 진짜 말을 해도 아무도 믿어 주지 않음", listOf("메주는 콩으로 만들지 않는다", "요리를 아주 잘한다", "친구들이 말을 잘 믿는다"), "신뢰를 한 번 잃으면 진실조차 믿기 어렵다는 교훈이에요!"),
        IdiomProverbTemplate(5, 5, MathTopic.IDIOM_QUIZ, "사자성어 '진퇴양난(進退兩難)'의 뜻은?", "나아갈 수도 물러설 수도 없는 몹시 곤란한 처지", listOf("앞으로 힘차게 나아감", "두 가지 길을 모두 성공함", "어려움을 쉽게 피해 감"), "이러지도 저러지도 못하는 난처한 상황을 뜻해요!"),
        IdiomProverbTemplate(5, 5, MathTopic.IDIOM_QUIZ, "사자성어 '천재일우(千載一遇)'의 뜻은?", "천 년에 한 번 만날까 말까 한 아주 귀하고 드문 기회", listOf("천재가 하루에 한 번 나타남", "비가 아주 많이 내림", "기회가 매일 찾아옴"), "다시는 오기 힘든 절호의 찬스를 뜻하는 사자성어예요!"),

        // ===== 6학년 (20문제: 최고급 고사성어·속담 마스터) =====
        IdiomProverbTemplate(6, 6, MathTopic.IDIOM_QUIZ, "사자성어 '토사구팽(兎死狗烹)'의 뜻은?", "필요할 때는 실컷 이용하다가 쓸모가 없어지면 가차 없이 버림", listOf("토끼와 강아지가 사이좋게 지냄", "사냥에 크게 성공해 잔치를 엶", "끝까지 의리를 지킴"), "토끼가 죽으면(兎死) 사냥개를 삶아 먹는다(狗烹)는 고사예요!"),
        IdiomProverbTemplate(6, 6, MathTopic.IDIOM_QUIZ, "사자성어 '파죽지세(破竹之勢)'의 뜻은?", "대나무를 쪼개는 것처럼 거침없이 밀고 나가는 매우 강한 기세", listOf("대나무로 피리를 만드는 솜씨", "기세가 꺾여 후퇴하는 모습", "조심스럽게 천천히 나아감"), "한 번 승기를 잡으면 걷잡을 수 없이 연승하는 기세를 뜻해요!"),
        IdiomProverbTemplate(6, 6, MathTopic.IDIOM_QUIZ, "사자성어 '수주대토(守株待兔)'의 뜻은?", "노력하지 않고 요행만 바라거나 낡은 관습만 고집하는 어리석음", listOf("토끼를 정성껏 돌보며 기름", "미리 철저히 대비함", "나무를 심어 숲을 가꿈"), "그루터기에 부딪혀 죽은 토끼를 본 농부가 농사를 버리고 기다린 고사예요!"),
        IdiomProverbTemplate(6, 6, MathTopic.IDIOM_QUIZ, "사자성어 '견물생심(見物生心)'의 뜻은?", "좋은 물건을 보면 그것을 갖고 싶은 욕심이 저절로 생김", listOf("물건을 보면 아껴 쓰고 싶어짐", "남에게 물건을 나누어 줌", "물건의 가치를 정확히 알아봄"), "눈앞에 탐나는 것이 보이면 마음이 흔들린다는 뜻이에요!"),
        IdiomProverbTemplate(6, 6, MathTopic.IDIOM_QUIZ, "사자성어 '전화위복(轉禍爲福)'의 뜻은?", "불행한 일이나 재앙이 도리어 좋은 기회와 복으로 바뀜", listOf("전화로 좋은 소식을 전함", "좋은 일이 나쁜 일로 바뀜", "복이 저절로 굴러들어 옴"), "위기를 지혜롭게 극복해 오히려 기회로 만들 때 쓰는 말이에요!"),
        IdiomProverbTemplate(6, 6, MathTopic.IDIOM_QUIZ, "사자성어 '고립무원(孤立無援)'의 뜻은?", "외롭게 홀로 서 있어 어디에서도 도움을 받을 데가 없음", listOf("많은 친구들이 응원해 줌", "혼자서도 넉넉히 승리함", "높은 산에 올라 경치를 봄"), "사면초가와 비슷하게 외롭고 고립된 처지를 뜻해요!"),
        IdiomProverbTemplate(6, 6, MathTopic.IDIOM_QUIZ, "사자성어 '타산지석(他山之石)'의 뜻은?", "다른 사람의 잘못이나 하찮은 언행도 나를 다듬는 교훈으로 삼음", listOf("다른 산의 돌을 주워 모음", "남의 탓만 하며 원망함", "산에 올라 체력을 기름"), "다른 산의 거친 돌이라도 내 옥을 가는 데 쓸 수 있다는 뜻이에요!"),
        IdiomProverbTemplate(6, 6, MathTopic.IDIOM_QUIZ, "사자성어 '아전인수(我田引水)'의 뜻은?", "자기에게만 유리하게 억지로 끌어다 붙이는 이기적인 태도", listOf("이웃의 논에 물을 먼저 대 줌", "농사를 부지런히 지음", "공정하게 판단을 내림"), "자기 논(我田)에만 물(水)을 끌어다 댄다(引)는 뜻이에요!"),
        IdiomProverbTemplate(6, 6, MathTopic.IDIOM_QUIZ, "사자성어 '금과옥조(金科玉條)'의 뜻은?", "금이나 옥처럼 귀중하게 여기고 반드시 지켜야 할 규칙이나 교훈", listOf("금과 옥으로 만든 보물 상자", "쉽게 어겨도 되는 규칙", "오래되어 쓸모없는 법"), "가장 소중히 여기는 인생의 좌우명이나 원칙을 뜻해요!"),
        IdiomProverbTemplate(6, 6, MathTopic.IDIOM_QUIZ, "사자성어 '관포지교(管鮑之交)'의 뜻은?", "서로를 깊이 이해하고 믿는 변함없는 아주 두터운 우정", listOf("이익에 따라 금방 깨지는 사이", "서로 경쟁하며 다투는 관계", "스승과 제자 사이의 예절"), "관중과 포숙아의 아름다운 우정 이야기에서 유래했어요!"),
        IdiomProverbTemplate(6, 6, MathTopic.IDIOM_QUIZ, "사자성어 '백절불굴(百折不屈)'의 뜻은?", "백 번 꺾여도 결코 굴복하지 않는 굳센 의지", listOf("한 번 실패하면 바로 포기함", "어려움을 피해 돌아감", "백 번 인사하며 예의를 지킴"), "어떤 시련에도 흔들리지 않는 강한 신념을 뜻해요!"),
        IdiomProverbTemplate(6, 6, MathTopic.IDIOM_QUIZ, "사자성어 '다다익선(多多益善)'의 뜻은?", "많으면 많을수록 더욱 좋다", listOf("적을수록 더 깔끔하다", "지나치면 모자람만 못하다", "하나만 집중해야 한다"), "한신 장군이 병사는 많을수록 잘 지휘할 수 있다고 답한 고사예요!"),
        IdiomProverbTemplate(6, 6, MathTopic.PROVERB_QUIZ, "속담 '되로 주고 말로 받는다'의 뜻은?", "작은 잘못을 저질렀다가 훨씬 큰 보복이나 손해를 돌려받음", listOf("조금 나누어 주면 큰 칭찬을 받음", "말을 많이 해야 이익을 얻음", "공정하게 똑같이 나눔"), "조금 괴롭히거나 잘못했다가 몇 배로 큰 대가를 치르는 상황이에요!"),
        IdiomProverbTemplate(6, 6, MathTopic.PROVERB_QUIZ, "속담 '구더기 무서워 장 못 담글까'의 뜻은?", "다소 방해나 어려움이 있더라도 꼭 해야 할 일은 해내야 한다", listOf("위생이 나쁘면 음식을 만들면 안 된다", "어려운 일은 피하는 것이 상책이다", "장을 담글 때는 조심해야 한다"), "작은 장애물 때문에 중요한 일을 포기해서는 안 된다는 뜻이에요!"),
        IdiomProverbTemplate(6, 6, MathTopic.PROVERB_QUIZ, "속담 '빈대 잡으려다 초가삼간 태운다'의 뜻은?", "작은 해를 없애려다 오히려 훨씬 큰 손해를 입는 어리석음", listOf("집을 깨끗이 청소해야 한다", "벌레를 잡는 것이 가장 중요하다", "큰일을 위해 작은 것을 양보한다"), "사소한 문제를 해결하려다 더 소중한 것을 망치는 상황이에요!"),
        IdiomProverbTemplate(6, 6, MathTopic.PROVERB_QUIZ, "속담 '등 치고 간 내어 먹는다'의 뜻은?", "겉으로는 친절하게 대하는 척하면서 뒤로는 큰 해를 끼침", listOf("등을 두드리며 격려해 준다", "건강한 음식을 챙겨 먹는다", "서로 진심으로 도와준다"), "앞뒤가 다르게 배신하는 몹시 야비한 행동을 뜻해요!"),
        IdiomProverbTemplate(6, 6, MathTopic.PROVERB_QUIZ, "속담 '닭 잡아먹고 오리발 내민다'의 뜻은?", "나쁜 짓을 저질러 놓고 엉뚱한 변명으로 시치미를 뗌", listOf("요리를 아주 다양하게 한다", "잘못을 솔직하게 사과한다", "동물 농장을 운영한다"), "뻔히 드러난 잘못을 어설프게 감추려 할 때 쓰는 속담이에요!"),
        IdiomProverbTemplate(6, 6, MathTopic.PROVERB_QUIZ, "속담 '미꾸라지 한 마리가 온 웅덩이를 흐린다'의 뜻은?", "한 사람의 나쁜 행동이 전체 집단에 나쁜 영향을 미침", listOf("웅덩이 물을 자주 갈아야 한다", "작은 물고기가 수영을 잘한다", "한 사람이 모두를 돕는다"), "공동체에서 한 사람의 무책임한 행동이 모두에게 피해를 줘요!"),
        IdiomProverbTemplate(6, 6, MathTopic.IDIOM_QUIZ, "사자성어 '표리부동(表裏不同)'의 뜻은?", "겉으로 드러나는 모습과 속마음이 서로 다름", listOf("겉과 속이 똑같이 진실함", "표와 그림을 함께 정리함", "서로 다른 나라를 여행함"), "겉으로는 웃지만 속으로는 딴생각을 품은 이중적인 태도예요!"),
        IdiomProverbTemplate(6, 6, MathTopic.IDIOM_QUIZ, "사자성어 '읍참마속(泣斬馬謖)'의 뜻은?", "큰 목적과 공정한 원칙을 위해 아끼는 사람이라도 엄격히 벌함", listOf("친한 사람에게만 특혜를 줌", "눈물을 흘리며 용서해 줌", "말을 타고 빠르게 달림"), "제갈량이 명령을 어긴 아끼는 장수 마속을 눈물을 머금고 처벌한 고사예요!"),

        // 사자성어·속담 추가 확충 (+24)
        IdiomProverbTemplate(1, 1, MathTopic.PROVERB_QUIZ, "속담 '천 리 길도 한 걸음부터'의 뜻은?", "아무리 크고 어려운 일도 작은 첫걸음부터 시작해야 이룰 수 있다", listOf("하루에 천 리를 뛰어야 한다", "신발을 꼭 새로 사야 한다", "멀리 가면 힘들다"), "무슨 일이든 처음 시작이 가장 중요하다는 뜻이에요!"),
        IdiomProverbTemplate(1, 1, MathTopic.PROVERB_QUIZ, "속담 '콩 심은 데 콩 나고 팥 심은 데 팥 난다'의 뜻은?", "모든 일은 원인에 따라 그에 맞는 결과가 나타난다", listOf("농사는 아무렇게나 지어도 된다", "콩과 팥은 맛이 똑같다", "노력 없이도 결과가 생긴다"), "열심히 노력하면 좋은 결과를 얻는다는 뜻이에요!"),
        IdiomProverbTemplate(1, 1, MathTopic.IDIOM_QUIZ, "사자성어 '백발백중(百發百中)'의 뜻은?", "백 번 쏘면 백 번 다 맞히듯 하는 일마다 틀림없이 성공함", listOf("머리카락이 모두 하얗게 변함", "백 번이나 실수함", "화살을 백 개 잃어버림"), "실력이 아주 뛰어나 무엇이든 정확히 해낸다는 뜻이에요!"),
        IdiomProverbTemplate(1, 1, MathTopic.PROVERB_QUIZ, "속담 '호랑이도 제 말 하면 온다'의 뜻은?", "남의 이야기를 하고 있을 때 마침 그 사람이 나타나는 경우", listOf("호랑이가 말을 잘한다", "동물원에 자주 가야 한다", "비밀은 크게 말해야 한다"), "그래서 없는 사람 흉은 보지 말라는 교훈도 담겨 있어요!"),

        IdiomProverbTemplate(2, 2, MathTopic.PROVERB_QUIZ, "속담 '낮말은 새가 듣고 밤말은 쥐가 듣는다'의 뜻은?", "아무도 안 듣는 것 같아도 말은 결국 새어 나가니 항상 말조심해야 한다", listOf("새와 쥐는 귀가 아주 크다", "밤에는 노래를 불러야 한다", "동물에게 비밀을 말해도 된다"), "언제 어디서나 바르고 고운 말을 써야 한다는 속담이에요!"),
        IdiomProverbTemplate(2, 2, MathTopic.PROVERB_QUIZ, "속담 '서당 개 삼 년에 풍월을 읊는다'의 뜻은?", "모르는 사람도 어떤 환경에 오래 있으면 자연스레 보고 배워 알게 된다", listOf("강아지에게 한자를 가르친다", "서당에서 개를 키우면 안 된다", "공부는 3년만 하면 끝난다"), "꾸준히 보고 듣는 환경의 힘이 크다는 뜻이에요!"),
        IdiomProverbTemplate(2, 2, MathTopic.IDIOM_QUIZ, "사자성어 '구사일생(九死一生)'의 뜻은?", "아홉 번 죽을 뻔하다 한 번 살아나듯 아주 큰 위기를 겨우 넘김", listOf("아홉 살에 처음 학교에 감", "매일 평온하게 지냄", "열 번 모두 실패함"), "매우 아슬아슬하고 위험한 고비를 넘겨 살아났을 때 써요!"),
        IdiomProverbTemplate(2, 2, MathTopic.PROVERB_QUIZ, "속담 '원숭이도 나무에서 떨어질 때가 있다'의 뜻은?", "아무리 능숙하고 잘하는 사람도 가끔 실수할 수 있다", listOf("원숭이는 나무를 못 탄다", "실수하면 다시는 도전하지 않는다", "나무는 위험하니 올라가지 않는다"), "잘하는 일이라도 방심하지 말고 항상 조심해야 해요!"),

        IdiomProverbTemplate(3, 3, MathTopic.PROVERB_QUIZ, "속담 '가랑비에 옷 젖는 줄 모른다'의 뜻은?", "작은 손해나 나쁜 습관도 계속 쌓이면 결국 큰 문제가 된다", listOf("비 오는 날에는 우산이 필요 없다", "가랑비는 시원해서 좋다", "옷은 빨리 마른다"), "사소한 낭비나 잘못도 처음부터 조심해야 한다는 뜻이에요!"),
        IdiomProverbTemplate(3, 3, MathTopic.PROVERB_QUIZ, "속담 '소귀에 경 읽기'의 뜻은?", "아무리 좋은 말을 가르쳐 주어도 도무지 알아듣지 못하거나 귀담아듣지 않음", listOf("소에게 책을 읽어 주면 좋아한다", "목소리를 크게 해서 읽어야 한다", "경전을 매일 암송한다"), "충고를 흘려듣고 고치지 않는 태도를 비유해요!"),
        IdiomProverbTemplate(3, 3, MathTopic.IDIOM_QUIZ, "사자성어 '동고동락(同苦同樂)'의 뜻은?", "괴로움과 즐거움을 항상 함께 나누며 지냄", listOf("혼자서만 즐겁게 지냄", "힘든 일은 남에게 미룸", "동쪽과 서쪽으로 헤어짐"), "진정한 친구나 가족이 기쁜 일과 힘든 일을 함께하는 모습이에요!"),
        IdiomProverbTemplate(3, 3, MathTopic.IDIOM_QUIZ, "사자성어 '자업자득(自業自得)'의 뜻은?", "자기가 저지른 일의 결과를 스스로 돌려받음", listOf("남의 잘못을 대신 갚음", "노력 없이 행운을 얻음", "스스로 직업을 구함"), "착한 일을 하면 복을, 나쁜 일을 하면 벌을 자신이 받는다는 뜻이에요!"),

        IdiomProverbTemplate(4, 4, MathTopic.PROVERB_QUIZ, "속담 '등잔 밑이 어둡다'의 뜻은?", "먼 곳의 일은 잘 알면서 오히려 아주 가까이 있는 것을 모르고 지나침", listOf("등잔 불빛이 너무 밝다", "밤에는 책을 읽지 않는다", "가까운 물건이 제일 잘 보인다"), "잃어버린 물건이 바로 눈앞에 있을 때 자주 쓰는 속담이에요!"),
        IdiomProverbTemplate(4, 4, MathTopic.IDIOM_QUIZ, "사자성어 '금상첨화(錦上添花)'의 뜻은?", "비단 위에 꽃을 더하듯 좋은 일 위에 더 좋은 일이 겹침", listOf("비단 옷이 찢어짐", "꽃에 물을 자주 줌", "좋은 일이 갑자기 사라짐"), "이미 훌륭한데 더 멋진 일이 생겼을 때 쓰는 기쁜 성어예요!"),
        IdiomProverbTemplate(4, 4, MathTopic.IDIOM_QUIZ, "사자성어 '설상가상(雪上加霜)'의 뜻은?", "눈 위에 서리까지 내리듯 안 좋은 일에 나쁜 일이 연이어 겹침", listOf("겨울 풍경이 아주 아름다움", "좋은 일이 두 배로 생김", "눈사람을 크게 만듦"), "금상첨화와 정반대 뜻으로 어려운 일이 겹쳤을 때 써요!"),
        IdiomProverbTemplate(4, 4, MathTopic.PROVERB_QUIZ, "속담 '우물 안 개구리'의 뜻은?", "좁은 세상만 보고 자기가 최고인 줄 알며 넓은 세상을 모르는 사람", listOf("개구리가 수영을 잘한다", "우물 물이 아주 시원하다", "겸손하게 세상을 배운다"), "더 넓은 세상을 보고 배우려는 열린 마음을 가져야 해요!"),

        IdiomProverbTemplate(5, 5, MathTopic.IDIOM_QUIZ, "사자성어 '어부지리(漁夫之利)'의 뜻은?", "둘이 서로 다투는 틈을 타 아무 관계없는 제3자가 이익을 차지함", listOf("어부가 물고기를 나누어 줌", "서로 양보해 모두가 이익을 얻음", "바다에서 보물을 찾음"), "도요새와 조개가 다투다 어부에게 잡힌 우화에서 나왔어요!"),
        IdiomProverbTemplate(5, 5, MathTopic.IDIOM_QUIZ, "사자성어 '견물생심(見物生心)'의 뜻은?", "좋은 물건을 직접 눈으로 보면 그것을 갖고 싶은 욕심이 생김", listOf("물건을 보아도 아무 생각이 없음", "물건을 정성껏 만듦", "남에게 물건을 선물함"), "그래서 충동구매를 막으려면 계획적으로 쇼핑해야 해요!"),
        IdiomProverbTemplate(5, 5, MathTopic.PROVERB_QUIZ, "속담 '빛 좋은 개살구'의 뜻은?", "겉모습은 아주 번지르르하고 그럴듯하지만 실제로는 실속이나 맛이 없음", listOf("개살구가 아주 달콤하다", "겉과 속이 똑같이 훌륭하다", "빛이 강해 눈이 부시다"), "겉치레보다 알찬 내실이 중요하다는 교훈을 줘요!"),
        IdiomProverbTemplate(5, 5, MathTopic.IDIOM_QUIZ, "사자성어 '막역지우(莫逆之友)'의 뜻은?", "서로 거스름 없이 마음이 완벽히 통하는 아주 친한 벗", listOf("서로 자주 다투는 사이", "이름만 아는 먼 이웃", "멀리 떨어져 연락 없는 친구"), "허물없이 속마음을 나눌 수 있는 평생의 친구를 뜻해요!"),

        IdiomProverbTemplate(6, 6, MathTopic.IDIOM_QUIZ, "사자성어 '교각살우(矯角殺牛)'의 뜻은?", "소의 뿔을 바로잡으려다 소를 죽이듯 작은 결점을 고치려다 큰일을 망침", listOf("소를 정성껏 길러 부자가 됨", "잘못을 지혜롭게 고침", "뿔이 멋진 소를 자랑함"), "지나친 완벽주의나 무리한 조치가 오히려 큰 화를 부를 때 써요!"),
        IdiomProverbTemplate(6, 6, MathTopic.IDIOM_QUIZ, "사자성어 '명경지수(明鏡止水)'의 뜻은?", "맑은 거울과 고요한 물처럼 아무 잡념 없이 깨끗하고 평온한 마음", listOf("거울이 깨져 조각남", "파도가 거세게 몰아침", "마음이 매우 불안하고 초조함"), "욕심과 흔들림 없이 맑고 고요한 경지를 표현해요!"),
        IdiomProverbTemplate(6, 6, MathTopic.IDIOM_QUIZ, "사자성어 '호가호위(狐假虎威)'의 뜻은?", "여우가 호랑이의 위세를 빌려 남을 위협하듯 남의 권력을 빌려 거들먹거림", listOf("여우와 호랑이가 서로 도움", "스스로 실력을 길러 당당함", "숲속 동물들이 평화롭게 지냄"), "자기 실력 없이 힘센 사람 뒤에 숨어 잘난 척하는 태도를 꼬집어요!"),
        IdiomProverbTemplate(6, 6, MathTopic.IDIOM_QUIZ, "사자성어 '결자해지(結者解之)'의 뜻은?", "매듭을 묶은 사람이 직접 풀어야 하듯 일을 저지른 사람이 스스로 해결해야 함", listOf("남이 저지른 일을 대신 해결함", "문제를 덮어 두고 도망감", "매듭을 더 단단히 묶음"), "자신이 만든 문제는 책임감을 갖고 스스로 해결하라는 뜻이에요!")
    )

    private val byGrade: Map<Int, List<IdiomProverbTemplate>> = (1..6).associateWith { g ->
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
