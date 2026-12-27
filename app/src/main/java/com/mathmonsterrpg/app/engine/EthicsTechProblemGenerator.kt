package com.mathmonsterrpg.app.engine

import com.mathmonsterrpg.app.model.MathProblem
import com.mathmonsterrpg.app.model.MathTopic
import kotlin.random.Random

data class EthicsTechQuestionTemplate(
    val minGrade: Int,
    val maxGrade: Int,
    val topic: MathTopic,
    val question: String,
    val correct: String,
    val distractors: List<String>,
    val hint: String
)

class EthicsTechProblemGenerator(
    private val random: Random = Random.Default
) {
    private val questionBank: List<EthicsTechQuestionTemplate> = listOf(
        // ── 1학년 (16문제): 바른생활, 예절, 교통·화재·위생 안전 ──
        EthicsTechQuestionTemplate(1, 1, MathTopic.TECH_CODING, "횡단보도를 건널 때 신호등이 초록불로 바뀐 뒤 가장 먼저 해야 할 행동은?", "좌우를 살피고 차가 멈췄는지 확인한다", listOf("바로 전력 질주한다", "스마트폰을 보며 걷는다", "공을 튀기며 건넌다"), "초록불이라도 차가 완전히 멈춘 것을 확인하고 손을 들고 건너요!"),
        EthicsTechQuestionTemplate(1, 1, MathTopic.TECH_CODING, "집이나 학교에서 불이 났을 때 신고해야 하는 긴급 전화번호는?", "119", listOf("112", "114", "131"), "불이 나거나 응급 환자가 생겼을 때는 119로 신고해요!"),
        EthicsTechQuestionTemplate(1, 1, MathTopic.TECH_CODING, "범죄 신고나 길을 잃었을 때 경찰의 도움을 요청하는 전화번호는?", "112", listOf("119", "120", "1339"), "경찰서 긴급 신고 번호는 112예요!"),
        EthicsTechQuestionTemplate(1, 1, MathTopic.TECH_CODING, "밖에서 놀다 들어왔거나 밥을 먹기 전에 병균을 없애기 위해 꼭 해야 할 일은?", "비누로 30초 이상 손을 씻는다", listOf("옷에 손을 닦는다", "물만 살짝 묻힌다", "그냥 바로 먹는다"), "손바닥·손등·손가락 사이·손톱 밑까지 꼼꼼히 씻어야 건강해요!"),
        EthicsTechQuestionTemplate(1, 1, MathTopic.ETHICS_QUIZ, "친구가 실수로 내 연필을 떨어뜨리고 사과했을 때 가장 바른 태도는?", "괜찮다고 말하며 웃어 준다", listOf("화를 내며 밀친다", "친구의 연필도 던진다", "하루 종일 말을 안 건다"), "실수를 너그럽게 용서하면 우정이 더 깊어져요!"),
        EthicsTechQuestionTemplate(1, 1, MathTopic.ETHICS_QUIZ, "다른 사람의 물건을 빌리고 싶을 때 먼저 해야 할 행동은?", "허락을 구한다", listOf("몰래 가져간다", "쓰고 나서 말하지 않는다", "마음대로 숨긴다"), "꼭 '빌려도 될까?' 물어보고 소중히 쓴 뒤 돌려줘야 해요!"),
        EthicsTechQuestionTemplate(1, 1, MathTopic.TECH_CODING, "불이 나서 연기가 가득할 때 대피하는 올바른 자세는?", "젖은 수건으로 코와 입을 막고 자세를 낮춘다", listOf("서서 천천히 걸어간다", "엘리베이터를 탄다", "창문 밖으로 뛰어내린다"), "연기는 위로 올라가므로 자세를 낮추고 계단으로 대피해야 해요!"),
        EthicsTechQuestionTemplate(1, 1, MathTopic.TECH_CODING, "화재가 발생했을 때 건물 밖으로 대피할 때 절대 타면 안 되는 것은?", "엘리베이터", listOf("비상 계단", "1층 출입문", "운동장 통로"), "전기가 끊겨 갇힐 수 있으므로 반드시 계단을 이용해요!"),
        EthicsTechQuestionTemplate(1, 1, MathTopic.ETHICS_QUIZ, "급식실이나 놀이기구 앞에서 지켜야 할 가장 기본적인 질서는?", "차례대로 줄을 선다", listOf("친구를 밀치고 새치기한다", "큰 소리로 떠든다", "바닥에 드러눕는다"), "줄을 잘 서면 모두가 안전하고 빠르게 이용할 수 있어요!"),
        EthicsTechQuestionTemplate(1, 1, MathTopic.TECH_CODING, "밥을 먹은 뒤 충치를 예방하기 위해 꼭 해야 하는 생활 습관은?", "올바르게 양치질을 한다", listOf("사탕을 바로 먹는다", "바로 잠을 잔다", "물로만 한 번 헹군다"), "하루 세 번 식후 3분 이내에 구석구석 양치해요!"),
        EthicsTechQuestionTemplate(1, 1, MathTopic.ETHICS_QUIZ, "고마운 도움을 받았을 때 건네는 예절 바른 인사는?", "감사합니다", listOf("당연하지", "저리 가", "모르겠어"), "고마운 마음을 말로 표현하면 서로 기분이 좋아져요!"),
        EthicsTechQuestionTemplate(1, 1, MathTopic.TECH_CODING, "낯선 사람이 과자나 선물을 주며 차에 타라고 할 때 올바른 행동은?", "'안 돼요! 싫어요!' 외치고 안전한 곳으로 피한다", listOf("선물이 궁금해서 따라간다", "조용히 차에 탄다", "아무 말 없이 서 있는다"), "주변 어른이나 아동안전지킴이집으로 바로 도움을 요청해요!"),
        EthicsTechQuestionTemplate(1, 1, MathTopic.ETHICS_QUIZ, "교실 복도를 다닐 때 안전을 위해 지켜야 할 규칙은?", "천천히 걸어 다닌다", listOf("전속력으로 달린다", "친구를 밀며 간다", "눈을 감고 걷는다"), "복도에서 뛰면 친구와 부딪혀 크게 다칠 수 있어요!"),
        EthicsTechQuestionTemplate(1, 1, MathTopic.TECH_CODING, "자동차에 탔을 때 뒷좌석에서도 반드시 매야 하는 안전장치는?", "안전벨트", listOf("선글라스", "모자", "목도리"), "전 좌석 안전벨트 착용은 생명을 지키는 필수 약속이에요!"),
        EthicsTechQuestionTemplate(1, 1, MathTopic.ETHICS_QUIZ, "내가 잘못을 했을 때 가장 용기 있고 바른 행동은?", "솔직하게 인정하고 사과한다", listOf("친구 탓으로 돌린다", "거짓말로 숨긴다", "도망간다"), "잘못을 솔직히 인정하고 고치려 노력하는 것이 정직이에요!"),
        EthicsTechQuestionTemplate(1, 1, MathTopic.TECH_CODING, "뜨거운 냄비나 전기 콘센트 근처에서 지켜야 할 안전 수칙은?", "만지지 않고 거리를 둔다", listOf("젖은 손으로 만져 본다", "젓가락을 꽂아 본다", "가까이에서 장난친다"), "화상과 감전 사고를 막기 위해 절대 장난치지 않아요!"),

        // ── 2학년 (16문제): 배려, 약속, 재난 안전, 환경·건강 습관 ──
        EthicsTechQuestionTemplate(2, 2, MathTopic.TECH_CODING, "교실에 있을 때 갑자기 지진이 일어나 땅이 흔들리면 가장 먼저 해야 할 행동은?", "책상 아래로 들어가 머리를 보호한다", listOf("창문 가까이 서 있는다", "엘리베이터로 뛰어간다", "책장 옆에 붙어 선다"), "떨어지는 물건으로부터 머리와 목을 보호한 뒤 흔들림이 멈추면 운동장으로 대피해요!"),
        EthicsTechQuestionTemplate(2, 2, MathTopic.TECH_CODING, "자전거를 탈 때 머리를 보호하기 위해 반드시 써야 하는 안전 장비는?", "안전모(헬멧)", listOf("야구모자", "털모자", "왕관"), "헬멧과 보호대를 착용해야 넘어져도 크게 다치지 않아요!"),
        EthicsTechQuestionTemplate(2, 2, MathTopic.ETHICS_QUIZ, "친구와 놀이 시간 약속을 했을 때 지켜야 할 바른 태도는?", "약속 시간을 지키고 늦으면 미리 알린다", listOf("기분 내킬 때만 간다", "말 없이 가지 않는다", "친구가 기다려도 신경 쓰지 않는다"), "작은 약속을 잘 지킬 때 친구의 믿음이 쌓여요!"),
        EthicsTechQuestionTemplate(2, 2, MathTopic.TECH_CODING, "플라스틱 병을 분리배출할 때 올바른 방법은?", "내용물을 비우고 라벨을 떼어 플라스틱 함에 넣는다", listOf("음료가 남은 채로 일반 쓰레기에 버린다", "종이함에 함께 넣는다", "길바닥에 버린다"), "깨끗이 헹구고 라벨을 떼어야 재활용이 잘 돼요!"),
        EthicsTechQuestionTemplate(2, 2, MathTopic.ETHICS_QUIZ, "도서관이나 박물관 같은 공공장소에서 지켜야 할 예절은?", "조용히 말하고 뛰어다니지 않는다", listOf("큰 소리로 전화 통화를 한다", "음식을 흘리며 먹는다", "전시물을 마음대로 만진다"), "여러 사람이 함께 쓰는 공간에서는 남을 배려해야 해요!"),
        EthicsTechQuestionTemplate(2, 2, MathTopic.TECH_CODING, "여름철 물놀이를 하기 전에 심장 마비와 쥐남을 막기 위해 꼭 해야 할 일은?", "충분한 준비 운동을 한다", listOf("곧바로 깊은 물에 뛰어든다", "밥을 배불리 먹자마자 들어간다", "구명조끼를 벗는다"), "심장에서 먼 팔다리부터 물을 적시고 준비 운동을 해요!"),
        EthicsTechQuestionTemplate(2, 2, MathTopic.ETHICS_QUIZ, "몸이 불편하거나 도움이 필요한 친구를 보았을 때 알맞은 행동은?", "도움이 필요한지 먼저 물어보고 돕는다", listOf("이상하게 쳐다보며 웃는다", "무조건 내 마음대로 끌고 간다", "모른 척 지나간다"), "상대의 입장을 존중하며 필요한 도움을 주는 것이 진정한 배려예요!"),
        EthicsTechQuestionTemplate(2, 2, MathTopic.TECH_CODING, "스마트폰이나 태블릿을 오래 사용할 때 눈 건강을 지키기 위한 좋은 습관은?", "정해진 시간만 사용하고 틈틈이 먼 곳을 보며 눈을 쉬게 한다", listOf("어두운 이불 속에서 가까이 본다", "하루 종일 쉬지 않고 본다", "걸어가면서 화면을 본다"), "밝은 곳에서 바른 자세로 보고 눈을 자주 깜박여 주세요!"),
        EthicsTechQuestionTemplate(2, 2, MathTopic.ETHICS_QUIZ, "가족을 위해 내가 집에서 실천할 수 있는 효도와 협동은?", "내 방을 스스로 정리하고 심부름을 돕는다", listOf("장난감을 어지르고 치우지 않는다", "어른께 반말을 쓴다", "밥을 투정 부리며 남긴다"), "스스로 할 일을 하고 가족을 돕는 것이 멋진 어린이예요!"),
        EthicsTechQuestionTemplate(2, 2, MathTopic.TECH_CODING, "겨울철 빙판길에서 넘어지지 않기 위해 걸을 때 올바른 방법은?", "주머니에서 손을 빼고 보폭을 좁게 걷는다", listOf("주머니에 손을 넣고 뛴다", "발을 크게 내딛으며 달린다", "뒤로 걸어간다"), "손을 빼고 미끄럼 방지 신발을 신으면 넘어져도 덜 다쳐요!"),
        EthicsTechQuestionTemplate(2, 2, MathTopic.ETHICS_QUIZ, "친구가 발표할 때 듣는 사람이 가져야 할 바른 태도는?", "발표하는 친구를 바라보며 경청한다", listOf("옆 친구와 귓속말로 장난친다", "틀릴 때마다 놀린다", "책상에 엎드려 잔다"), "진심으로 귀 기울여 들어 주면 발표하는 친구가 용기를 얻어요!"),
        EthicsTechQuestionTemplate(2, 2, MathTopic.TECH_CODING, "전기와 물을 아끼기 위해 우리가 매일 실천할 수 있는 행동은?", "안 쓰는 방의 불을 끄고 양치할 때 컵을 사용한다", listOf("물을 계속 틀어 놓는다", "냉장고 문을 오래 열어 둔다", "TV를 켜 둔 채 나간다"), "작은 에너지 절약이 지구를 지키는 큰 힘이 돼요!"),
        EthicsTechQuestionTemplate(2, 2, MathTopic.ETHICS_QUIZ, "반려동물을 키울 때 지켜야 할 생명 존중의 태도는?", "끝까지 책임감을 갖고 정성껏 돌본다", listOf("귀찮아지면 버린다", "장난감처럼 함부로 다룬다", "먹이를 주지 않는다"), "동물도 아픔과 감정을 느끼는 소중한 생명이에요!"),
        EthicsTechQuestionTemplate(2, 2, MathTopic.TECH_CODING, "미세먼지가 매우 나쁜 날 건강을 지키기 위한 올바른 행동은?", "야외 활동을 줄이고 보건용 마스크를 착용한다", listOf("창문을 활짝 열고 운동한다", "마스크 없이 오래 뛰어논다", "손을 씻지 않는다"), "외출 후에는 손과 얼굴을 깨끗이 씻고 물을 자주 마셔요!"),
        EthicsTechQuestionTemplate(2, 2, MathTopic.ETHICS_QUIZ, "길에서 주인의 이름이 적힌 지갑을 주웠을 때 가장 바른 행동은?", "주인이나 경찰서·선생님께 돌려드린다", listOf("아무도 안 보니 내가 가진다", "안에 있는 돈만 꺼낸다", "쓰레기통에 버린다"), "남의 물건을 탐내지 않고 돌려주는 것이 정직한 마음이에요!"),
        EthicsTechQuestionTemplate(2, 2, MathTopic.TECH_CODING, "식사할 때 골고루 영양을 섭취하기 위한 올바른 식습관은?", "채소·고기·곡물 등 다양한 음식을 편식하지 않고 먹는다", listOf("달콤한 과자만 먹는다", "채소는 모두 골라낸다", "탄산음료로 밥을 대신한다"), "골고루 먹어야 키도 쑥쑥 크고 병에 잘 걸리지 않아요!"),

        // ── 3학년 (16문제): 정직·인내·공정, 갈등 해결, 디지털 예절 ──
        EthicsTechQuestionTemplate(3, 3, MathTopic.ETHICS_QUIZ, "아무도 보지 않는 곳에서도 옳은 일을 하고 거짓말하지 않는 덕목은?", "정직", listOf("욕심", "교만", "편견"), "정직한 사람은 스스로 떳떳하고 다른 사람의 신뢰를 얻어요!"),
        EthicsTechQuestionTemplate(3, 3, MathTopic.ETHICS_QUIZ, "어려움이나 힘든 일이 있어도 포기하지 않고 끝까지 참고 노력하는 마음은?", "인내(끈기)", listOf("성급함", "포기", "무관심"), "끈기 있게 도전하면 어렵던 문제도 결국 해낼 수 있어요!"),
        EthicsTechQuestionTemplate(3, 3, MathTopic.ETHICS_QUIZ, "친구와 의견이 달라 다툼이 생겼을 때 가장 바람직한 해결 방법은?", "서로의 이야기를 듣고 대화와 타협으로 해결한다", listOf("목소리가 큰 사람 뜻대로 한다", "주먹으로 해결한다", "서로 험담을 퍼뜨린다"), "감정을 가라앉히고 '나 전달법'으로 차분히 이야기해 봐요!"),
        EthicsTechQuestionTemplate(3, 3, MathTopic.ETHICS_QUIZ, "친구의 잘못을 비난하는 대신 내 감정을 부드럽게 표현하는 대화법('네가 ~해서 내가 속상했어')은?", "나 전달법(I-Message)", listOf("명령법", "비난법", "침묵법"), "상대를 공격하지 않고 내 마음을 솔직히 전해 갈등을 줄여요!"),
        EthicsTechQuestionTemplate(3, 3, MathTopic.ETHICS_QUIZ, "인터넷이나 메신저에서 지켜야 할 예절을 무엇이라고 할까요?", "네티켓(디지털 예절)", listOf("해킹", "스팸", "도배"), "얼굴이 보이지 않아도 화면 너머의 상대를 존중하며 고운 말을 써요!"),
        EthicsTechQuestionTemplate(3, 3, MathTopic.TECH_CODING, "온라인에서 내 이름·주소·전화번호·비밀번호 같은 소중한 정보를 무엇이라 할까요?", "개인정보", listOf("공개 자료", "광고 정보", "날씨 정보"), "개인정보는 함부로 게시판에 올리거나 모르는 사람에게 알려 주면 안 돼요!"),
        EthicsTechQuestionTemplate(3, 3, MathTopic.ETHICS_QUIZ, "겉모습이나 국적·성별만으로 사람을 미리 나쁘게 판단하는 잘못된 생각은?", "편견(고정관념)", listOf("공감", "배려", "협동"), "편견을 버리고 사람 그대로의 장점을 바라보아야 해요!"),
        EthicsTechQuestionTemplate(3, 3, MathTopic.ETHICS_QUIZ, "다른 사람의 기쁨과 슬픔을 내 마음처럼 함께 느끼고 이해하는 능력은?", "공감", listOf("질투", "이기심", "무시"), "공감은 따뜻한 공동체를 만드는 가장 중요한 마음이에요!"),
        EthicsTechQuestionTemplate(3, 3, MathTopic.TECH_CODING, "태풍이나 집중호우 경보가 내렸을 때 안전을 위한 올바른 행동은?", "실내에 머물고 하천이나 계곡에 가까이 가지 않는다", listOf("우산을 쓰고 계곡 구경을 간다", "강가에서 물놀이를 한다", "옥상에 올라가 바람을 맞는다"), "갑자기 물이 불어날 수 있으므로 하천·지하차도를 피해야 해요!"),
        EthicsTechQuestionTemplate(3, 3, MathTopic.ETHICS_QUIZ, "규칙을 지킬 때 친한 친구라고 봐주지 않고 누구에게나 똑같은 기준을 적용하는 태도는?", "공정함", listOf("편애", "불공정", "특혜"), "공정한 규칙이 지켜질 때 모두가 억울하지 않고 믿을 수 있어요!"),
        EthicsTechQuestionTemplate(3, 3, MathTopic.TECH_CODING, "컴퓨터나 스마트폰에서 안전한 비밀번호를 만드는 방법으로 가장 좋은 것은?", "영어·숫자·기호를 섞어 길게 만든다", listOf("1234로 간단히 만든다", "내 생일만 쓴다", "친구들과 똑같이 맞춘다"), "추측하기 어렵게 만들고 주기적으로 바꾸는 것이 안전해요!"),
        EthicsTechQuestionTemplate(3, 3, MathTopic.ETHICS_QUIZ, "하고 싶은 일을 참아 내며 스스로 정한 계획과 규칙을 지키는 힘은?", "절제", listOf("방종", "충동", "게으름"), "게임 시간이나 군것질을 스스로 조절하는 멋진 습관이에요!"),
        EthicsTechQuestionTemplate(3, 3, MathTopic.TECH_CODING, "음식물 쓰레기를 줄이기 위해 실천할 수 있는 올바른 행동은?", "먹을 만큼만 적당히 덜어 남기지 않고 먹는다", listOf("욕심내어 잔뜩 담고 버린다", "유통기한을 확인하지 않는다", "일반 봉투에 몰래 버린다"), "음식물 쓰레기를 줄이면 온실가스와 환경오염도 크게 줄어들어요!"),
        EthicsTechQuestionTemplate(3, 3, MathTopic.ETHICS_QUIZ, "모둠 과제를 할 때 모든 친구가 힘을 모아 목표를 이루는 가치는?", "협동", listOf("독단", "방관", "경쟁만 하기"), "각자 맡은 역할을 성실히 해낼 때 혼자보다 훨씬 멋진 결과가 나와요!"),
        EthicsTechQuestionTemplate(3, 3, MathTopic.TECH_CODING, "엘리베이터가 갑자기 멈추어 갇혔을 때 가장 안전하고 올바른 행동은?", "비상 통화 버튼을 누르고 침착하게 구조를 기다린다", listOf("문을 억지로 벌려 빠져나온다", "안에서 점프를 한다", "천장 문을 뜯는다"), "억지로 탈출하려다 추락할 수 있으니 비상 버튼으로 연락하고 기다려요!"),
        EthicsTechQuestionTemplate(3, 3, MathTopic.ETHICS_QUIZ, "감사할 일을 떠올리며 긍정적인 마음을 가질 때 생기는 좋은 변화는?", "행복감이 높아지고 이웃과 관계가 좋아진다", listOf("불평이 더 많아진다", "친구가 멀어진다", "화가 더 자주 난다"), "작은 일에도 감사하면 하루가 훨씬 즐겁고 건강해져요!"),

        // ── 4학년 (16문제): 저작권, 다문화·인권, 준법, 생태 환경 윤리 ──
        EthicsTechQuestionTemplate(4, 4, MathTopic.TECH_CODING, "다른 사람이 창작한 글·그림·음악·영상을 법으로 보호해 주는 권리는?", "저작권", listOf("소유권", "참정권", "행복추구권"), "남의 창작물을 허락 없이 베끼거나 불법 복제하면 저작권 침해예요!"),
        EthicsTechQuestionTemplate(4, 4, MathTopic.TECH_CODING, "과제를 할 때 인터넷에서 찾은 글이나 사진을 사용할 때 지켜야 할 올바른 방법은?", "출처를 분명히 밝히고 허용된 범위에서 사용한다", listOf("내가 쓴 것처럼 그대로 복사한다", "작가 이름을 지우고 올린다", "유료 이미지를 몰래 저장해 판다"), "창작자의 노력을 존중해 출처를 표기하는 습관이 중요해요!"),
        EthicsTechQuestionTemplate(4, 4, MathTopic.ETHICS_QUIZ, "서로 다른 언어·음식·전통을 가진 여러 문화가 함께 어우러져 살아가는 사회는?", "다문화 사회", listOf("단일 폐쇄 사회", "고립 사회", "획일 사회"), "문화적 다양성을 인정하고 존중하면 사회가 더 풍요로워져요!"),
        EthicsTechQuestionTemplate(4, 4, MathTopic.ETHICS_QUIZ, "민주 사회에서 다 함께 약속한 법과 규칙을 스스로 잘 지키는 정신은?", "준법정신", listOf("이기주의", "권위주의", "무법주의"), "신호등 지키기, 줄 서기처럼 작은 법부터 지키는 것이 시민의 기본이에요!"),
        EthicsTechQuestionTemplate(4, 4, MathTopic.TECH_CODING, "인터넷이나 SNS에서 근거 없는 소문이나 가짜 뉴스를 보았을 때 올바른 태도는?", "신뢰할 수 있는 출처인지 사실 확인(팩트 체크)을 한다", listOf("재미있으니 바로 친구들에게 퍼뜨린다", "제목만 보고 무조건 믿는다", "악성 댓글을 단다"), "확인되지 않은 정보를 퍼뜨리면 다른 사람에게 큰 피해를 줄 수 있어요!"),
        EthicsTechQuestionTemplate(4, 4, MathTopic.ETHICS_QUIZ, "학교 폭력이나 따돌림 장면을 목격했을 때 용기 있는 방어자의 행동은?", "어른이나 선생님께 바로 알리고 피해 친구를 돕는다", listOf("재미있다고 같이 웃는다", "휴대전화로 찍어 올린다", "아무 일도 없는 척 외면한다"), "방관하지 않고 알리는 작은 용기가 친구를 구할 수 있어요!"),
        EthicsTechQuestionTemplate(4, 4, MathTopic.TECH_CODING, "버려지는 물건에 새로운 디자인과 가치를 더해 더 멋진 제품으로 재탄생시키는 활동은?", "업사이클링(새활용)", listOf("일회용품 남용", "무단 투기", "과소비"), "폐현수막으로 가방을 만들거나 유리병으로 화분을 만드는 것이 대표적이에요!"),
        EthicsTechQuestionTemplate(4, 4, MathTopic.ETHICS_QUIZ, "자신의 일에 최선을 다하고 그 결과에 대해 기꺼이 받아들이는 태도는?", "책임감", listOf("변명", "회피", "무책임"), "맡은 역할을 끝까지 완수하는 사람이 믿음직한 리더가 돼요!"),
        EthicsTechQuestionTemplate(4, 4, MathTopic.TECH_CODING, "심장이 멈춘 응급 환자를 살리기 위해 가슴을 규칙적으로 압박하는 응급 처치는?", "심폐소생술(CPR)", listOf("스트레칭", "체온 측정", "안대 착용"), "4분의 골든타임 안에 119 신고와 심폐소생술을 하면 생명을 살릴 수 있어요!"),
        EthicsTechQuestionTemplate(4, 4, MathTopic.ETHICS_QUIZ, "어려움에 처한 이웃을 대가 없이 자발적으로 돕는 따뜻한 활동은?", "봉사 활동", listOf("강제 노동", "영리 사업", "경쟁 시합"), "나눔과 봉사를 통해 나 자신도 보람과 성장을 느껴요!"),
        EthicsTechQuestionTemplate(4, 4, MathTopic.TECH_CODING, "스마트폰 게임이나 영상에 지나치게 빠져 일상생활이 어려워지는 현상을 예방하려면?", "사용 시간과 규칙을 정해 스스로 실천한다", listOf("밤새도록 게임을 한다", "숙제를 미루고 영상만 본다", "알람을 끄고 계속한다"), "운동·독서·취미 활동과 균형을 맞추는 디지털 웰빙이 중요해요!"),
        EthicsTechQuestionTemplate(4, 4, MathTopic.ETHICS_QUIZ, "자연과 인간이 서로 해치지 않고 함께 살아가야 한다는 윤리적 태도는?", "생태 감수성(환경 윤리)", listOf("자연 파괴주의", "자원 남용", "무관심"), "미래 세대에게도 깨끗한 지구를 물려줄 책임이 우리에게 있어요!"),
        EthicsTechQuestionTemplate(4, 4, MathTopic.ETHICS_QUIZ, "남과 비교하며 부러워하기보다 나만의 장점과 가치를 소중히 여기는 마음은?", "자존감(자기 존중)", listOf("열등감", "자만심", "시기심"), "나를 사랑하고 존중할 줄 아는 사람이 남도 진심으로 존중해요!"),
        EthicsTechQuestionTemplate(4, 4, MathTopic.TECH_CODING, "온라인 대화방에서 특정 친구를 초대해 욕설하거나 따돌리는 행위는 무엇에 해당할까요?", "사이버 폭력(명백한 학교 폭력)", listOf("단순한 장난", "자유로운 표현", "재미있는 놀이"), "온라인에서의 언어폭력과 따돌림도 심각한 폭력이며 처벌 대상이에요!"),
        EthicsTechQuestionTemplate(4, 4, MathTopic.ETHICS_QUIZ, "서로 다른 의견을 가진 친구들이 합리적으로 결론을 내리기 위해 지켜야 할 토론 태도는?", "근거를 들어 말하고 상대의 인격을 존중한다", listOf("상대의 말을 자르고 소리친다", "인신공격을 한다", "내 의견만 고집한다"), "의견에 대해 반박할 뿐 사람을 공격하지 않는 것이 올바른 토론이에요!"),
        EthicsTechQuestionTemplate(4, 4, MathTopic.TECH_CODING, "가정에서 안전하게 전기를 사용하기 위해 지켜야 할 문어발식 콘센트 예방 수칙은?", "하나의 멀티탭에 너무 많은 가전제품을 동시에 꽂지 않는다", listOf("가능한 모든 플러그를 한 곳에 꽂는다", "전선이 벗겨져도 그냥 쓴다", "젖은 손으로 플러그를 뽑는다"), "과부하로 열이 나 화재가 발생할 수 있으므로 정격 용량을 지켜요!"),

        // ── 5학년 (16문제): 실과(6대 영양소·재배·생활), 소프트웨어 알고리즘(순차·반복·조건) ──
        EthicsTechQuestionTemplate(5, 5, MathTopic.TECH_CODING, "문제를 해결하기 위한 절차나 단계별 명령의 순서를 컴퓨터 과학에서 무엇이라 할까요?", "알고리즘", listOf("하드웨어", "모니터", "배터리"), "요리 레시피처럼 문제를 차근차근 해결하는 절차예요!"),
        EthicsTechQuestionTemplate(5, 5, MathTopic.TECH_CODING, "코딩에서 명령어를 위에서 아래로 정해진 순서대로 하나씩 실행하는 구조는?", "순차 구조", listOf("반복 구조", "선택(조건) 구조", "무작위 구조"), "1단계 → 2단계 → 3단계 차례대로 실행되는 가장 기본 구조예요!"),
        EthicsTechQuestionTemplate(5, 5, MathTopic.TECH_CODING, "코딩에서 '10번 반복하기'처럼 같은 동작을 여러 번 효율적으로 실행하게 하는 구조는?", "반복 구조", listOf("순차 구조", "조건 구조", "출력 구조"), "반복 구조를 쓰면 길고 지루한 코드를 짧고 깔끔하게 줄일 수 있어요!"),
        EthicsTechQuestionTemplate(5, 5, MathTopic.TECH_CODING, "코딩에서 '만약 비가 온다면 우산을 챙긴다'처럼 상황에 따라 다른 행동을 고르는 구조는?", "선택(조건) 구조", listOf("순차 구조", "반복 구조", "저장 구조"), "조건이 참(True)인지 거짓(False)인지에 따라 실행 경로가 달라져요!"),
        EthicsTechQuestionTemplate(5, 5, MathTopic.TECH_CODING, "우리 몸의 근육과 뼈를 만들고 성장을 돕는 영양소로 고기·생선·달걀·콩에 풍부한 것은?", "단백질", listOf("탄수화물", "지방", "무기질"), "성장기 초등학생에게 꼭 필요한 몸의 구성 영양소예요!"),
        EthicsTechQuestionTemplate(5, 5, MathTopic.TECH_CODING, "밥·빵·감자·고구마 등에 많이 들어 있어 우리 몸의 주요 에너지원이 되는 영양소는?", "탄수화물", listOf("비타민", "무기질", "물"), "우리가 뛰어놀고 공부하는 데 필요한 에너지를 공급해 줘요!"),
        EthicsTechQuestionTemplate(5, 5, MathTopic.TECH_CODING, "과일과 채소에 풍부하며 몸의 기능을 조절하고 면역력을 높여 주는 영양소는?", "비타민", listOf("탄수화물", "지방", "단백질"), "적은 양이지만 부족하면 피로하거나 병에 걸리기 쉬워요!"),
        EthicsTechQuestionTemplate(5, 5, MathTopic.TECH_CODING, "우유·멸치 등에 풍부한 칼슘처럼 뼈와 이를 튼튼하게 해 주는 영양소는?", "무기질", listOf("탄수화물", "지방", "당류"), "칼슘·철분 등이 대표적인 무기질이에요!"),
        EthicsTechQuestionTemplate(5, 5, MathTopic.TECH_CODING, "실과에서 식물을 화분에 잘 기르기 위해 필요한 기본 3요소는 햇빛·물과 무엇일까요?", "알맞은 온도(흙과 공기)", listOf("소금물", "탄산음료", "어두운 옷장"), "식물 종류에 따라 햇빛과 물 주는 주기를 알맞게 맞춰 줘야 해요!"),
        EthicsTechQuestionTemplate(5, 5, MathTopic.TECH_CODING, "컴퓨터의 물리적 장치(키보드·모니터·CPU 등)를 가리키는 말은?", "하드웨어", listOf("소프트웨어", "알고리즘", "네트워크"), "반대로 컴퓨터를 작동시키는 프로그램들은 '소프트웨어'라고 해요!"),
        EthicsTechQuestionTemplate(5, 5, MathTopic.TECH_CODING, "음식 조리 전 식중독을 예방하기 위해 도마와 칼을 다루는 올바른 위생 방법은?", "채소용과 생선·고기용을 구분하거나 깨끗이 씻어 사용한다", listOf("물기만 닦고 계속 쓴다", "고기를 썬 도마에 바로 과일을 썬다", "세제 없이 사용한다"), "교차 오염을 막아야 안전한 요리를 만들 수 있어요!"),
        EthicsTechQuestionTemplate(5, 5, MathTopic.ETHICS_QUIZ, "감정이 격해져 화가 날 때 바로 폭발하지 않고 10초 세기·심호흡 등으로 다스리는 능력은?", "감정 조절", listOf("감정 폭발", "감정 억압", "무감정"), "내 감정을 건강하게 알아차리고 차분히 표현하는 연습이 중요해요!"),
        EthicsTechQuestionTemplate(5, 5, MathTopic.ETHICS_QUIZ, "다른 사람의 외모·배경·성적이 아니라 인격과 노력을 존중하는 태도는?", "인간 존중", listOf("외모 지상주의", "서열주의", "차별주의"), "모든 사람은 고유한 가치와 존엄을 지닌 소중한 존재예요!"),
        EthicsTechQuestionTemplate(5, 5, MathTopic.TECH_CODING, "생활 속 불편함을 발견해 새롭고 편리한 아이디어를 떠올려 만드는 활동은?", "발명", listOf("모방", "폐기", "방치"), "기존 물건에 더하기·빼기·모양 바꾸기 기법으로 누구나 발명할 수 있어요!"),
        EthicsTechQuestionTemplate(5, 5, MathTopic.TECH_CODING, "식품 포장지의 '영양 성분 표시'를 확인하는 가장 중요한 이유는?", "열량·당류·나트륨 등을 확인해 건강한 식품을 고르기 위해", listOf("포장지 색깔을 보기 위해", "가격을 깎기 위해", "무게를 늘리기 위해"), "당류와 나트륨이 지나치게 높은 간식은 줄이는 것이 건강에 좋아요!"),
        EthicsTechQuestionTemplate(5, 5, MathTopic.ETHICS_QUIZ, "긍정적인 언어 습관이 우리 뇌와 인간관계에 미치는 영향으로 알맞은 것은?", "자신감과 신뢰가 높아지고 갈등이 줄어든다", listOf("아무런 영향이 없다", "상대방이 기분 나빠진다", "문제가 더 커진다"), "칭찬과 격려의 말은 듣는 사람과 말하는 사람 모두를 성장시켜요!"),

        // ── 6학년 (16문제): 코딩 변수·디버깅·이진수·AI 윤리, 진로, 탄소중립·세계시민 ──
        EthicsTechQuestionTemplate(6, 6, MathTopic.TECH_CODING, "코딩에서 점수나 이름처럼 변하는 값을 저장해 두는 이름 붙은 상자를 무엇이라 할까요?", "변수(Variable)", listOf("버그", "픽셀", "프린터"), "게임에서 점수(score)가 10점씩 올라갈 때 변수를 사용해요!"),
        EthicsTechQuestionTemplate(6, 6, MathTopic.TECH_CODING, "프로그램을 실행할 때 생기는 오류(버그)를 찾아내고 올바르게 고치는 과정은?", "디버깅(Debugging)", listOf("코딩 삭제", "포맷", "다운로드"), "오류 원인을 차근차근 추적해 고치는 것이 실력 향상의 핵심이에요!"),
        EthicsTechQuestionTemplate(6, 6, MathTopic.TECH_CODING, "컴퓨터가 모든 문자·그림·소리를 처리할 때 사용하는 두 숫자로 이루어진 수 체계는?", "이진수(0과 1)", listOf("십진수(0~9)", "로마 숫자", "오진수"), "전기 신호가 꺼짐(0)과 켜짐(1)으로 모든 디지털 정보를 표현해요!"),
        EthicsTechQuestionTemplate(6, 6, MathTopic.TECH_CODING, "기계가 많은 데이터를 학습해 스스로 패턴을 찾고 예측·판단하도록 만드는 기술은?", "인공지능(AI)", listOf("증기 기관", "타자기", "나침반"), "음성 인식, 번역, 추천 시스템 등 우리 생활 곳곳에 AI가 쓰이고 있어요!"),
        EthicsTechQuestionTemplate(6, 6, MathTopic.TECH_CODING, "인공지능(AI)을 개발하고 사용할 때 반드시 지켜야 할 윤리 원칙으로 알맞은 것은?", "공정하고 안전하며 사람의 인권을 해치지 않게 사용한다", listOf("남의 얼굴을 허락 없이 합성한다", "편향된 데이터만 넣는다", "숙제를 통째로 베껴 낸다"), "AI는 사람을 돕는 도구이므로 책임감과 윤리 의식이 필수예요!"),
        EthicsTechQuestionTemplate(6, 6, MathTopic.TECH_CODING, "복잡한 큰 문제를 해결하기 쉽도록 여러 개의 작은 문제로 나누는 컴퓨팅 사고력 과정은?", "문제 분해", listOf("문제 회피", "단순 암기", "무작위 실행"), "큰 문제를 작게 쪼개 하나씩 해결하면 복잡한 과제도 쉽게 풀려요!"),
        EthicsTechQuestionTemplate(6, 6, MathTopic.TECH_CODING, "태양광·풍력·수력처럼 고갈되지 않고 온실가스를 거의 배출하지 않는 친환경 에너지는?", "신재생 에너지", listOf("화석 연료", "석탄 에너지", "중유 에너지"), "기후 위기를 막기 위해 화석 연료에서 신재생 에너지로 전환하고 있어요!"),
        EthicsTechQuestionTemplate(6, 6, MathTopic.TECH_CODING, "인간 활동으로 배출하는 온실가스 양과 흡수·제거하는 양을 같게 만들어 순 배출량을 '0'으로 만드는 목표는?", "탄소 중립(Net-Zero)", listOf("탄소 증가", "산업 혁명", "대량 소비"), "에너지 절약, 나무 심기, 친환경 교통 이용이 탄소 중립 실천이에요!"),
        EthicsTechQuestionTemplate(6, 6, MathTopic.ETHICS_QUIZ, "현재 세대의 필요를 충족하면서도 미래 세대가 사용할 자원과 환경을 해치지 않는 발전은?", "지속 가능한 발전", listOf("무분별한 개발", "단기 이익 추구", "자원 고갈 발전"), "경제 성장·사회 평등·환경 보호가 조화를 이루어야 해요!"),
        EthicsTechQuestionTemplate(6, 6, MathTopic.ETHICS_QUIZ, "자신의 흥미·적성·가치관을 탐색해 앞으로 어떤 일을 하며 살아갈지 설계하는 과정은?", "진로 탐색", listOf("단순 모방", "우연 기다리기", "포기 선언"), "내가 좋아하고 잘하는 것, 사회에 기여할 수 있는 일을 찾아보는 과정이에요!"),
        EthicsTechQuestionTemplate(6, 6, MathTopic.ETHICS_QUIZ, "우리나라뿐 아니라 지구촌 전체의 평화·빈곤·환경 문제에 관심을 갖고 행동하는 사람은?", "세계 시민", listOf("방관자", "고립주의자", "이기주의자"), "지구촌 문제는 국경을 넘어 모두가 함께 해결해야 해요!"),
        EthicsTechQuestionTemplate(6, 6, MathTopic.TECH_CODING, "코딩에서 자주 쓰는 명령어 묶음에 이름을 붙여 필요할 때마다 불러 쓰는 기능은?", "함수(Function)", listOf("변수", "주석", "오류"), "함수를 만들면 코드를 재사용하기 쉬워지고 구조가 깔끔해져요!"),
        EthicsTechQuestionTemplate(6, 6, MathTopic.TECH_CODING, "로봇이 주변의 빛·소리·거리·온도 같은 외부 정보를 감지하기 위해 사용하는 부품은?", "센서(Sensor)", listOf("바퀴", "나사", "케이스"), "초음파 센서로 장애물을 피하고 빛 센서로 어두우면 불을 켜요!"),
        EthicsTechQuestionTemplate(6, 6, MathTopic.ETHICS_QUIZ, "공정한 무역을 통해 개발도상국 생산자에게 정당한 대가를 지불하는 윤리적 소비 운동은?", "공정 무역", listOf("불공정 거래", "덤핑 판매", "독점 거래"), "초콜릿·커피 생산 농민의 정당한 노동 대가와 아동 노동 금지를 지켜요!"),
        EthicsTechQuestionTemplate(6, 6, MathTopic.TECH_CODING, "디지털 기기에서 화면을 구성하는 가장 작은 점의 단위를 무엇이라 할까요?", "픽셀(Pixel)", listOf("바이트", "헤르츠", "볼트"), "픽셀 수가 많을수록 사진과 화면이 더 선명하고 고화질로 보여요!"),
        EthicsTechQuestionTemplate(6, 6, MathTopic.ETHICS_QUIZ, "갈등이나 폭력 없이 서로의 인권과 다양성을 존중하며 공존하는 평화를 이루기 위한 자세는?", "대화와 연대, 비폭력 실천", listOf("힘으로 제압하기", "다름을 배척하기", "무관심으로 일관하기"), "일상 속 작은 배려와 평화로운 소통이 세계 평화의 시작이에요!"),

        // ── 도덕·실과·코딩 커리큘럼 +50% 추가 (+48문제, 학년별 8문제) ──
        // 1학년 (+8)
        EthicsTechQuestionTemplate(1, 1, MathTopic.TECH_CODING, "비 오는 날 우산을 쓰고 걸을 때 차가 잘 보이도록 돕는 가장 안전한 우산은?", "투명 우산 또는 밝은 노란 우산", listOf("아주 어두운 검은 우산", "시야를 가리는 큰 우산", "우산 없이 뛰기"), "앞이 잘 보이는 투명 우산과 밝은 색 비옷이 교통사고를 막아줘요!"),
        EthicsTechQuestionTemplate(1, 1, MathTopic.ETHICS_QUIZ, "교실에서 선생님이 말씀하실 때 바른 듣기 자세는?", "선생님을 바라보며 바르게 앉아 듣는다", listOf("창밖을 보며 떠든다", "의자를 뒤로 젖히며 흔든다", "장난감을 꺼내 논다"), "눈을 맞추고 집중하면 수업 내용이 쏙쏙 들어와요!"),
        EthicsTechQuestionTemplate(1, 1, MathTopic.TECH_CODING, "놀이터에서 그네를 탈 때 안전을 위해 지켜야 할 규칙은?", "움직이는 그네 앞뒤로 가까이 가지 않는다", listOf("그네 위에서 서서 뛴다", "타고 있는 친구를 세게 민다", "그네가 높이 올라갔을 때 뛰어내린다"), "그네가 완전히 멈춘 뒤에 타고 내려야 안전해요!"),
        EthicsTechQuestionTemplate(1, 1, MathTopic.ETHICS_QUIZ, "아침에 일어나 가족들과 만났을 때 하는 따뜻한 인사는?", "안녕히 주무셨어요!", listOf("밥 빨리 줘!", "아무 말도 안 한다", "문 쾅 닫고 나간다"), "하루를 기분 좋게 시작하는 고운 인사 예절이에요!"),
        EthicsTechQuestionTemplate(1, 1, MathTopic.TECH_CODING, "감기나 독감에 걸려 기침이 나올 때 남에게 옮기지 않는 올바른 기침 예절은?", "옷소매 안쪽으로 입과 코를 가리고 기침한다", listOf("손바닥에 대고 기침한 뒤 손잡이를 만진다", "친구 얼굴 쪽으로 기침한다", "그냥 허공에 크게 기침한다"), "휴지나 옷소매로 가리고 기침한 뒤 손을 씻어요!"),
        EthicsTechQuestionTemplate(1, 1, MathTopic.ETHICS_QUIZ, "수업이 끝나고 집에 돌아가기 전 내 자리에서 꼭 해야 할 일은?", "책상과 의자를 정리하고 쓰레기를 치운다", listOf("물건을 바닥에 두고 나간다", "의자를 복도에 둔다", "친구 필통을 숨긴다"), "내 주변을 스스로 정리하는 멋진 습관이에요!"),
        EthicsTechQuestionTemplate(1, 1, MathTopic.TECH_CODING, "주차된 자동차 뒤쪽이나 사이에서 숨바꼭질을 하면 안 되는 이유는?", "운전자가 작은 어린이를 못 보고 사고가 날 수 있어서", listOf("재미가 없어서", "옷이 더러워져서", "시간이 오래 걸려서"), "주차장과 골목길에서는 절대 차 주변에서 놀지 않아요!"),
        EthicsTechQuestionTemplate(1, 1, MathTopic.ETHICS_QUIZ, "친구가 슬퍼하거나 울고 있을 때 가장 따뜻한 말은?", "'무슨 일 있어? 내가 옆에 있어 줄게'", listOf("'울보야!'", "'시끄러워'", "'나랑 상관없어'"), "다정한 위로 한마디가 친구에게 큰 힘이 돼요!"),

        // 2학년 (+8)
        EthicsTechQuestionTemplate(2, 2, MathTopic.TECH_CODING, "계단을 오르내릴 때 넘어지지 않기 위해 지켜야 할 안전 수칙은?", "난간을 잡고 한 칸씩 걸어 다닌다", listOf("두세 칸씩 뛰어내린다", "친구를 뒤에서 밀며 간다", "책을 읽으며 내려간다"), "계단에서 장난치면 크게 다칠 수 있어요!"),
        EthicsTechQuestionTemplate(2, 2, MathTopic.ETHICS_QUIZ, "가족이나 친구에게 지켜야 할 고운 말 사용 습관은?", "상대방 기분을 생각하며 부드럽고 예의 바른 말을 쓴다", listOf("별명으로 놀린다", "거친 욕설을 따라 한다", "명령하듯 소리친다"), "고운 말은 듣는 사람도 말하는 사람도 행복하게 만들어요!"),
        EthicsTechQuestionTemplate(2, 2, MathTopic.TECH_CODING, "여름철 폭염(매우 더운 날)에 건강을 지키기 위한 올바른 행동은?", "물을 자주 마시고 한낮 야외 활동을 줄인다", listOf("뙤약볕에서 오래 달린다", "물을 전혀 마시지 않는다", "두꺼운 겨울 옷을 입는다"), "모자를 쓰고 시원한 그늘에서 충분히 쉬어야 해요!"),
        EthicsTechQuestionTemplate(2, 2, MathTopic.ETHICS_QUIZ, "학교의 책상·화장실·도서 같은 공공 물건을 대하는 바른 태도는?", "내 물건처럼 아끼고 깨끗하게 사용한다", listOf("낙서를 가득 해 둔다", "고장 나든 말든 함부로 다룬다", "집으로 몰래 가져간다"), "다음에 사용할 친구와 후배를 배려하는 마음이에요!"),
        EthicsTechQuestionTemplate(2, 2, MathTopic.TECH_CODING, "종이류(박스·신문지)를 분리배출할 때 올바른 방법은?", "테이프와 스티커를 떼고 납작하게 접어 배출한다", listOf("음식물이 묻은 채로 넣는다", "비닐과 섞어서 버린다", "물기에 젖게 둔다"), "테이프·스프링 같은 이물질을 제거해야 깨끗이 재활용돼요!"),
        EthicsTechQuestionTemplate(2, 2, MathTopic.ETHICS_QUIZ, "운동 경기나 보드게임에서 졌을 때 멋진 스포츠맨십 태도는?", "이긴 친구에게 축하하고 다음을 기약한다", listOf("판을 뒤엎고 화낸다", "반칙했다고 억지를 부린다", "친구와 다시는 안 논다"), "결과를 깨끗이 인정하고 최선을 다하는 모습이 진짜 승자예요!"),
        EthicsTechQuestionTemplate(2, 2, MathTopic.TECH_CODING, "에스컬레이터를 탈 때 지켜야 할 가장 중요한 안전 수칙은?", "손잡이를 잡고 노란 안전선 안에 가만히 서서 탄다", listOf("위에서 뛰어 올라간다", "거꾸로 걸어 내려간다", "손잡이 밖으로 몸을 내민다"), "걷거나 뛰면 넘어져 연쇄 사고가 날 수 있어요!"),
        EthicsTechQuestionTemplate(2, 2, MathTopic.ETHICS_QUIZ, "스스로 할 수 있는 숙제나 준비물 챙기기를 대하는 바른 태도는?", "매일 저녁 스스로 확인하고 미리 챙긴다", listOf("항상 부모님께 맡긴다", "학교에 가서 친구 것을 빌린다", "안 챙겨도 상관없다"), "스스로 책임지고 준비하는 자주적인 어린이가 멋져요!"),

        // 3학년 (+8)
        EthicsTechQuestionTemplate(3, 3, MathTopic.ETHICS_QUIZ, "내 잘못이 드러났을 때 변명하지 않고 솔직하게 털어놓는 용기와 관련된 덕목은?", "정직과 책임", listOf("교만", "질투", "무관심"), "거짓말은 또 다른 거짓말을 낳지만 정직은 신뢰를 지켜 줘요!"),
        EthicsTechQuestionTemplate(3, 3, MathTopic.TECH_CODING, "모르는 사람이 보낸 출처 불명의 링크(URL)나 첨부파일을 받았을 때 올바른 행동은?", "절대 누르지 않고 삭제하거나 어른께 알린다", listOf("궁금하니 바로 눌러 본다", "친구들에게 공유한다", "내 비밀번호를 입력한다"), "악성코드나 스미싱 피해를 막기 위해 함부로 클릭하지 않아요!"),
        EthicsTechQuestionTemplate(3, 3, MathTopic.ETHICS_QUIZ, "다른 사람의 입장이 되어 생각해 보는 '역지사지'의 실천으로 알맞은 것은?", "내가 당하면 싫을 말이나 장난은 친구에게도 하지 않는다", listOf("내 기분만 중요하게 여긴다", "약한 친구를 놀린다", "내 차례만 챙긴다"), "상대방 마음을 먼저 헤아리면 다툼이 크게 줄어요!"),
        EthicsTechQuestionTemplate(3, 3, MathTopic.TECH_CODING, "바닷가나 계곡에서 물에 빠진 사람을 발견했을 때 어린이가 해야 할 가장 안전한 행동은?", "직접 뛰어들지 않고 119에 신고하며 주변 어른께 알리고 튜브 등을 던져 준다", listOf("수영해서 바로 혼자 구하러 들어간다", "아무것도 안 하고 지켜본다", "사진을 찍는다"), "직접 뛰어들면 함께 위험해질 수 있어 구조 요청과 부력 물체 전달이 우선이에요!"),
        EthicsTechQuestionTemplate(3, 3, MathTopic.ETHICS_QUIZ, "시간을 효율적으로 쓰고 해야 할 일을 미루지 않기 위해 세우는 좋은 습관은?", "하루 계획표를 세우고 우선순위를 정해 실천한다", listOf("마감 직전까지 놀기만 한다", "계획 없이 즉흥적으로 산다", "밤늦게까지 자지 않는다"), "해야 할 일과 쉴 시간을 균형 있게 나누면 하루가 알차져요!"),
        EthicsTechQuestionTemplate(3, 3, MathTopic.TECH_CODING, "겨울철 난방 기구(전기장판·히터)를 안전하게 쓰는 방법은?", "외출 시 전원을 끄고 주변에 타기 쉬운 이불·종이를 두지 않는다", listOf("종이 상자를 히터 위에 올려 둔다", "하루 종일 켜 두고 외출한다", "전선을 꺾어 놓는다"), "화재 예방을 위해 항상 안전 거리를 유지하고 전원을 확인해요!"),
        EthicsTechQuestionTemplate(3, 3, MathTopic.ETHICS_QUIZ, "친구의 비밀을 들었을 때 지켜야 할 우정의 예절은?", "다른 사람에게 함부로 퍼뜨리지 않고 지켜 준다", listOf("반 단체방에 올린다", "소문을 부풀려 말한다", "놀릴 때 써먹는다"), "비밀을 지켜 줄 때 친구와 깊은 믿음이 생겨요!"),
        EthicsTechQuestionTemplate(3, 3, MathTopic.TECH_CODING, "온라인에서 다른 사람의 사진이나 영상을 허락 없이 올리면 침해하게 되는 권리는?", "초상권", listOf("참정권", "납세권", "통행권"), "친구의 얼굴이 나온 사진을 올릴 때도 반드시 먼저 허락을 받아야 해요!"),

        // 4학년 (+8)
        EthicsTechQuestionTemplate(4, 4, MathTopic.ETHICS_QUIZ, "사회적 약자(장애인·노인·어린이)를 위해 계단 옆에 경사로와 점자 블록을 설치하는 것은?", "배려와 인권 보장(배리어 프리)", listOf("불필요한 낭비", "특혜 제공", "규칙 위반"), "모두가 불편 없이 안전하게 이동할 수 있는 따뜻한 사회를 만들어요!"),
        EthicsTechQuestionTemplate(4, 4, MathTopic.TECH_CODING, "재활용을 실천할 때 '3R' 원칙(Reduce·Reuse·Recycle) 중 쓰레기 발생 자체를 줄이는 것은?", "줄이기(Reduce)", listOf("다시 쓰기(Reuse)", "재활용하기(Recycle)", "태우기"), "일회용 컵 대신 텀블러를 쓰는 것처럼 애초에 쓰레기를 덜 만드는 것이 가장 좋아요!"),
        EthicsTechQuestionTemplate(4, 4, MathTopic.ETHICS_QUIZ, "다수결로 결정된 학급 규칙이 마음에 들지 않을 때 민주 시민의 바른 태도는?", "우선 규칙을 지키되, 다음 회의에서 합리적인 개선 의견을 제안한다", listOf("혼자 규칙을 어긴다", "회의 결과를 무시한다", "친구들과 싸운다"), "약속된 절차에 따라 의견을 내고 합의된 규칙을 존중해요!"),
        EthicsTechQuestionTemplate(4, 4, MathTopic.TECH_CODING, "가정에서 가스 누출이 의심될 때 절대 하면 안 되는 위험한 행동은?", "전기 스위치를 켜거나 불꽃(라이터)을 켠다", listOf("창문을 활짝 열어 환기한다", "가스 밸브를 잠근다", "밖으로 대피해 119에 신고한다"), "작은 전기 스파크로도 폭발할 수 있어 환기와 대피가 최우선이에요!"),
        EthicsTechQuestionTemplate(4, 4, MathTopic.ETHICS_QUIZ, "남의 성공을 시기하기보다 진심으로 축하하고 장점을 배우려는 마음은?", "관용과 열린 마음", listOf("질투심", "편협함", "배타심"), "친구의 좋은 점을 인정하고 배우면 나도 함께 성장해요!"),
        EthicsTechQuestionTemplate(4, 4, MathTopic.TECH_CODING, "디지털 기기에서 소프트웨어 저작권을 지키며 정당하게 사용하는 방법은?", "정품 소프트웨어를 구매하거나 무료·오픈소스 허가 범위 내에서 사용한다", listOf("불법 복제 파일을 내려받는다", "암호를 뚫어 공짜로 쓴다", "유료 프로그램을 몰래 복사해 판다"), "개발자의 노력을 존중하는 정품 사용이 디지털 시민의 기본이에요!"),
        EthicsTechQuestionTemplate(4, 4, MathTopic.ETHICS_QUIZ, "전통 문화와 현대 문화를 조화롭게 계승하기 위해 우리가 가져야 할 태도는?", "우리 전통의 소중함을 알고 오늘날에 맞게 창의적으로 발전시킨다", listOf("옛것은 무조건 버린다", "외국 문화만 따라 한다", "새로운 변화를 거부한다"), "전통을 바탕으로 새로운 문화를 창조할 때 세계적으로 빛나요!"),
        EthicsTechQuestionTemplate(4, 4, MathTopic.TECH_CODING, "화재 초기에 불을 끄는 소화기 사용 순서(안전핀 → 노즐 → 손잡이) 중 가장 먼저 할 일은?", "안전핀을 뽑는다", listOf("손잡이를 먼저 세게 누른다", "소화기를 불 속에 던진다", "호스를 자른다"), "안전핀을 뽑고, 바람을 등진 채 호스를 불쪽으로 향하고, 손잡이를 쥐어 빗자루 쓸듯 뿌려요!"),

        // 5학년 (+8)
        EthicsTechQuestionTemplate(5, 5, MathTopic.TECH_CODING, "실과에서 바느질할 때 실이 빠지지 않도록 바느질 시작과 끝에 만드는 것은?", "매듭(시작 매듭·마무리 매듭)", listOf("가위질", "다림질", "단추 구멍"), "튼튼하게 매듭을 지어야 꿰맨 옷감이 풀리지 않아요!"),
        EthicsTechQuestionTemplate(5, 5, MathTopic.TECH_CODING, "6대 영양소 중 체온을 유지하고 농축된 에너지를 저장하며 견과류·식물성 기름에 많은 것은?", "지방", listOf("비타민", "무기질", "물"), "너무 많이 먹으면 비만이 되지만 적당량은 꼭 필요한 영양소예요!"),
        EthicsTechQuestionTemplate(5, 5, MathTopic.TECH_CODING, "우리 몸의 약 60~70%를 차지하며 영양소를 운반하고 체온을 조절하는 필수 요소는?", "물(수분)", listOf("탄수화물", "단백질", "지방"), "갈증을 느끼기 전에 깨끗한 물을 자주 마시는 것이 건강에 좋아요!"),
        EthicsTechQuestionTemplate(5, 5, MathTopic.TECH_CODING, "블록 코딩(엔트리·스크래치 등)에서 '깃발을 클릭했을 때'처럼 동작을 시작하게 하는 계기는?", "이벤트(사건)", listOf("변수", "배경", "소리"), "키보드 누르기, 마우스 클릭 같은 이벤트가 프로그램 실행을 시작해요!"),
        EthicsTechQuestionTemplate(5, 5, MathTopic.TECH_CODING, "컴퓨터에서 입력 장치(키보드·마우스·마이크)와 달리 처리 결과를 보여 주는 '출력 장치'는?", "모니터와 스피커", listOf("키보드와 마우스", "스캐너와 마이크", "웹캠과 터치패드"), "화면·소리·인쇄물로 결과를 내보내는 장치가 출력 장치예요!"),
        EthicsTechQuestionTemplate(5, 5, MathTopic.ETHICS_QUIZ, "어려운 상황에 처해도 희망을 잃지 않고 스스로를 다독이며 다시 일어나는 마음의 힘은?", "회복 탄력성(긍정적 태도)", listOf("포기심", "냉소주의", "무력감"), "실패를 배움의 기회로 삼으면 더 단단하게 성장해요!"),
        EthicsTechQuestionTemplate(5, 5, MathTopic.TECH_CODING, "실과에서 수경 재배(물에서 식물 기르기)의 장점으로 알맞은 것은?", "흙 없이도 실내에서 깨끗하게 식물을 기를 수 있다", listOf("햇빛이 전혀 필요 없다", "물을 평생 안 갈아도 된다", "나무가 하루 만에 10m 자란다"), "실내 공기 정화와 식물 관찰을 깔끔하게 할 수 있어요!"),
        EthicsTechQuestionTemplate(5, 5, MathTopic.ETHICS_QUIZ, "인터넷 댓글을 달기 전 스스로에게 물어보아야 할 가장 중요한 질문은?", "'상대방의 얼굴을 직접 보고도 할 수 있는 말인가?'", listOf("'익명이니까 아무 말이나 해도 되겠지?'", "'조회수가 많이 나올까?'", "'남들도 욕하니까 나도 쓸까?'"), "선플(따뜻한 댓글) 문화가 건강한 인터넷 세상을 만들어요!"),

        // 6학년 (+8)
        EthicsTechQuestionTemplate(6, 6, MathTopic.TECH_CODING, "이진수 '101'을 우리가 일상에서 쓰는 십진수로 바꾸면 얼마일까요?", "5", listOf("3", "4", "6"), "1×4 + 0×2 + 1×1 = 5예요! 컴퓨터는 모든 숫자를 2의 거듭제곱으로 표현해요!"),
        EthicsTechQuestionTemplate(6, 6, MathTopic.TECH_CODING, "인공지능이 학습 데이터에 편견이 섞여 있어 특정 집단을 차별하는 문제를 무엇이라 할까요?", "AI 편향성(알고리즘 편향)", listOf("딥러닝 완성", "하드웨어 고장", "배터리 방전"), "다양하고 공정한 데이터를 학습시켜야 모두가 신뢰할 수 있는 AI가 돼요!"),
        EthicsTechQuestionTemplate(6, 6, MathTopic.TECH_CODING, "인공지능 기술로 실제 사람의 얼굴이나 목소리를 정교하게 합성해 만든 가짜 영상은?", "딥페이크(Deepfake)", listOf("오픈소스", "알고리즘", "클라우드"), "남의 얼굴을 허락 없이 합성해 유포하는 것은 심각한 범죄예요!"),
        EthicsTechQuestionTemplate(6, 6, MathTopic.TECH_CODING, "인터넷으로 연결된 수많은 사물(냉장고·조명·보일러 등)이 데이터를 주고받으며 자동 작동하는 기술은?", "사물인터넷(IoT)", listOf("종이 신문", "증기 기관", "수동 타자기"), "스마트 홈처럼 일상 물건들이 인터넷으로 연결되어 생활을 편리하게 해요!"),
        EthicsTechQuestionTemplate(6, 6, MathTopic.TECH_CODING, "현실 세계 위에 3D 가상 이미지나 정보를 겹쳐서 보여 주는 기술(예: 길 안내, 포켓몬 게임)은?", "증강 현실(AR)", listOf("단순 녹음", "흑백 사진", "인쇄술"), "실제 카메라 화면 위에 디지털 정보를 덧씌워 생생하게 보여줘요!"),
        EthicsTechQuestionTemplate(6, 6, MathTopic.ETHICS_QUIZ, "유엔(UN)이 2030년까지 빈곤 퇴치·기후 대응·평화 등을 위해 정한 17가지 지구촌 공동 목표는?", "지속가능발전목표(SDGs)", listOf("올림픽 종목", "우주 탐사 규칙", "무역 관세표"), "전 세계 모든 나라와 시민이 함께 실천하는 약속이에요!"),
        EthicsTechQuestionTemplate(6, 6, MathTopic.ETHICS_QUIZ, "통일된 한반도와 평화로운 미래를 준비하기 위해 우리가 가져야 할 바람직한 자세는?", "서로의 차이를 이해하고 평화적 교류와 공존을 모색한다", listOf("무조건 갈등만 키운다", "역사에 무관심하다", "대화를 단절한다"), "평화 감수성과 상호 존중의 마음을 기르는 것이 중요해요!"),
        EthicsTechQuestionTemplate(6, 6, MathTopic.TECH_CODING, "복잡한 정보에서 불필요한 세부 사항은 빼고 핵심 원리만 간추려내는 컴퓨팅 사고력 요소는?", "추상화(Abstraction)", listOf("복사 붙여넣기", "무작위 추측", "데이터 삭제"), "지하철 노선도처럼 꼭 필요한 핵심 정보만 단순화해 문제를 쉽게 풀어요!")
    )

    private val byGrade: Map<Int, List<EthicsTechQuestionTemplate>> = (1..6).associateWith { g ->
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
