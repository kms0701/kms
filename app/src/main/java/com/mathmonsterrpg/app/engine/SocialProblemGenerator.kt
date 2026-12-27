package com.mathmonsterrpg.app.engine

import com.mathmonsterrpg.app.model.MathProblem
import com.mathmonsterrpg.app.model.MathTopic
import kotlin.random.Random

data class SocialQuestionTemplate(
    val minGrade: Int,
    val maxGrade: Int,
    val topic: MathTopic,
    val question: String,
    val correct: String,
    val distractors: List<String>,
    val hint: String
)

class SocialProblemGenerator(
    private val random: Random = Random.Default
) {
    private val questionBank: List<SocialQuestionTemplate> = listOf(
        // ── 1학년 (16문제): 우리 동네, 가족·이웃, 기관, 교통 ──
        SocialQuestionTemplate(1, 1, MathTopic.SOCIAL_GEOGRAPHY, "편지나 소포를 다른 곳에 보내 주는 우리 동네 기관은?", "우체국", listOf("소방서", "병원", "도서관"), "빨간 우체통이 있는 우체국에서 편지와 택배를 보내요!"),
        SocialQuestionTemplate(1, 1, MathTopic.SOCIAL_CIVICS, "불이 났을 때 출동해 불을 끄고 사람을 구해 주는 곳은?", "소방서", listOf("우체국", "은행", "서점"), "119에 신고하면 소방서에서 소방차가 달려와요!"),
        SocialQuestionTemplate(1, 1, MathTopic.SOCIAL_CIVICS, "우리 동네를 안전하게 지키고 길을 잃었을 때 도와주는 곳은?", "경찰서", listOf("빵집", "문구점", "세탁소"), "경찰관 아저씨·언니가 치안을 지켜 주는 곳이에요!"),
        SocialQuestionTemplate(1, 1, MathTopic.SOCIAL_ECONOMY, "필요한 물건을 사고팔 수 있도록 여러 가게가 모여 있는 곳은?", "시장", listOf("놀이터", "우체국", "소방서"), "채소, 과일, 옷 등 다양한 물건을 파는 곳이에요!"),
        SocialQuestionTemplate(1, 1, MathTopic.SOCIAL_GEOGRAPHY, "많은 책을 빌려 읽고 조용히 공부할 수 있는 우리 동네 장소는?", "도서관", listOf("마트", "약국", "수영장"), "도서관에서는 여러 사람이 함께 책을 읽으므로 조용히 해요!"),
        SocialQuestionTemplate(1, 1, MathTopic.SOCIAL_GEOGRAPHY, "하늘을 날아 먼 나라까지 빠르게 이동할 수 있는 교통수단은?", "비행기", listOf("자전거", "지하철", "배"), "공항에서 출발해 바다 건너 다른 나라로 갈 때 타요!"),
        SocialQuestionTemplate(1, 1, MathTopic.SOCIAL_GEOGRAPHY, "바다 위를 떠다니며 사람이나 많은 짐을 실어 나르는 교통수단은?", "배", listOf("기차", "버스", "헬리콥터"), "항구에서 출발해 섬이나 다른 나라로 이동해요!"),
        SocialQuestionTemplate(1, 1, MathTopic.SOCIAL_ECONOMY, "용돈을 쓰지 않고 차곡차곡 모아 두는 것을 무엇이라고 할까요?", "저축", listOf("낭비", "교환", "배달"), "저금통이나 은행에 돈을 모아 두는 습관이에요!"),
        SocialQuestionTemplate(1, 1, MathTopic.SOCIAL_CIVICS, "우리나라의 봄·여름·가을·겨울 중 나뭇잎이 알록달록 단풍으로 물드는 계절은?", "가을", listOf("봄", "여름", "겨울"), "추석이 있고 시원한 바람이 부는 계절이에요!"),
        SocialQuestionTemplate(1, 1, MathTopic.SOCIAL_CIVICS, "음력 1월 1일에 떡국을 먹고 어른들께 세배를 드리는 우리나라 명절은?", "설날", listOf("추석", "단오", "식목일"), "새해를 맞이해 가족들이 모여 덕담을 나누는 날이에요!"),
        SocialQuestionTemplate(1, 1, MathTopic.SOCIAL_CIVICS, "음력 8월 15일에 송편을 빚어 먹고 보름달을 보며 소원을 비는 명절은?", "추석", listOf("설날", "어린이날", "한글날"), "가을 햇곡식으로 차례를 지내는 한가위예요!"),
        SocialQuestionTemplate(1, 1, MathTopic.SOCIAL_ECONOMY, "아픈 사람을 치료해 주고 건강을 돌봐 주는 우리 동네 기관은?", "병원", listOf("미용실", "철물점", "꽃집"), "의사 선생님과 간호사 선생님이 계시는 곳이에요!"),
        SocialQuestionTemplate(1, 1, MathTopic.SOCIAL_GEOGRAPHY, "땅속 철길로 달려 차가 막히지 않고 빠르게 이동하는 도시 교통수단은?", "지하철", listOf("트랙터", "유람선", "마차"), "도시에서 많은 사람들이 출퇴근할 때 이용해요!"),
        SocialQuestionTemplate(1, 1, MathTopic.SOCIAL_ECONOMY, "돈을 안전하게 보관해 주거나 저축할 수 있는 곳은?", "은행", listOf("극장", "박물관", "식당"), "통장을 만들고 용돈을 저금할 수 있는 기관이에요!"),
        SocialQuestionTemplate(1, 1, MathTopic.SOCIAL_CIVICS, "이웃과 엘리베이터나 복도에서 만났을 때 가장 알맞은 행동은?", "밝게 인사한다", listOf("못 본 척 지나간다", "큰 소리로 뛴다", "문을 세게 닫는다"), "반갑게 인사하면 이웃과 사이좋게 지낼 수 있어요!"),
        SocialQuestionTemplate(1, 1, MathTopic.SOCIAL_GEOGRAPHY, "우리나라 국기의 이름은 무엇일까요?", "태극기", listOf("성조기", "일장기", "오성홍기"), "흰 바탕에 태극 문양과 건곤감리 4괘가 그려져 있어요!"),

        // ── 2학년 (16문제): 동네 지도, 직업, 사계절, 세계 이웃 ──
        SocialQuestionTemplate(2, 2, MathTopic.SOCIAL_GEOGRAPHY, "동네의 건물과 도로 위치를 한눈에 보기 쉽게 줄여서 그린 그림은?", "지도", listOf("일기장", "달력", "시간표"), "지도를 보면 학교와 우리 집 위치를 쉽게 찾을 수 있어요!"),
        SocialQuestionTemplate(2, 2, MathTopic.SOCIAL_ECONOMY, "농부가 논과 밭에서 땀 흘려 길러 우리 식탁에 오르게 하는 것은?", "쌀과 채소", listOf("자동차", "스마트폰", "책상"), "농촌에서는 벼, 배추, 사과 같은 농산물을 생산해요!"),
        SocialQuestionTemplate(2, 2, MathTopic.SOCIAL_ECONOMY, "바다에서 물고기나 미역·조개 등을 잡아 생활하는 직업은?", "어부", listOf("목수", "소방관", "요리사"), "어촌에서 수산물을 잡는 일을 해요!"),
        SocialQuestionTemplate(2, 2, MathTopic.SOCIAL_CIVICS, "우리나라를 상징하는 꽃(국화)은 무엇일까요?", "무궁화", listOf("장미", "해바라기", "튤립"), "여름부터 가을까지 끊임없이 피어나는 아름다운 꽃이에요!"),
        SocialQuestionTemplate(2, 2, MathTopic.SOCIAL_CIVICS, "매년 5월 5일 어린이들이 밝고 건강하게 자라도록 기념하는 날은?", "어린이날", listOf("어버이날", "스승의날", "광복절"), "소파 방정환 선생님이 어린이의 권리를 위해 만드셨어요!"),
        SocialQuestionTemplate(2, 2, MathTopic.SOCIAL_GEOGRAPHY, "지도에서 보통 위쪽이 가리키는 방향은 어느 쪽일까요?", "북쪽", listOf("남쪽", "동쪽", "서쪽"), "나침반의 빨간 바늘(N)이 가리키는 방향이 북쪽이에요!"),
        SocialQuestionTemplate(2, 2, MathTopic.SOCIAL_GEOGRAPHY, "아침에 해가 떠오르는 방향은 어느 쪽일까요?", "동쪽", listOf("서쪽", "남쪽", "북쪽"), "해는 동쪽에서 떠서 저녁에 서쪽으로 져요!"),
        SocialQuestionTemplate(2, 2, MathTopic.SOCIAL_ECONOMY, "물건을 살 때 꼭 필요한 것인지 먼저 생각해 보고 사는 태도는?", "알뜰한 소비", listOf("충동 구매", "무조건 사재기", "물건 버리기"), "필요한 것과 갖고 싶은 것을 구분해 계획적으로 사요!"),
        SocialQuestionTemplate(2, 2, MathTopic.SOCIAL_CIVICS, "우리나라의 전통 옷으로 저고리와 치마·바지로 이루어진 옷은?", "한복", listOf("기모노", "치파오", "아오자이"), "설날이나 추석에 곱게 차려입는 우리나라 전통 의상이에요!"),
        SocialQuestionTemplate(2, 2, MathTopic.SOCIAL_GEOGRAPHY, "우리나라의 수도는 어디일까요?", "서울", listOf("부산", "인천", "대전"), "한강이 흐르고 경복궁과 남산타워가 있는 대한민국의 수도예요!"),
        SocialQuestionTemplate(2, 2, MathTopic.SOCIAL_ECONOMY, "공장에서 여러 부품을 조립해 자동차나 장난감을 만드는 일은?", "생산", listOf("소비", "휴식", "관광"), "사람들에게 필요한 물건을 만들어 내는 활동을 생산이라 해요!"),
        SocialQuestionTemplate(2, 2, MathTopic.SOCIAL_CIVICS, "여러 나라 사람들이 모여 사는 우리 반에서 지켜야 할 태도는?", "서로의 문화를 존중한다", listOf("다르다고 놀린다", "우리 문화만 옳다고 한다", "대화를 피한다"), "다른 나라의 음식·언어·문화를 존중하면 모두가 행복해요!"),
        SocialQuestionTemplate(2, 2, MathTopic.SOCIAL_GEOGRAPHY, "눈이 많이 내리고 추워서 스키와 썰매를 즐길 수 있는 계절은?", "겨울", listOf("봄", "여름", "가을"), "12월~2월에 해당하는 가장 추운 계절이에요!"),
        SocialQuestionTemplate(2, 2, MathTopic.SOCIAL_ECONOMY, "다 읽은 동화책이나 작아진 옷을 친구와 나누어 쓰는 활동은?", "나눔과 재사용", listOf("쓰레기 투기", "새 물건만 사기", "숨겨 두기"), "아나바다(아껴 쓰고 나눠 쓰고 바꿔 쓰고 다시 쓰기) 실천이에요!"),
        SocialQuestionTemplate(2, 2, MathTopic.SOCIAL_CIVICS, "주민등록등본을 떼거나 동네 민원을 도와주는 행정 기관은?", "주민센터(행정복지센터)", listOf("영화관", "놀이공원", "동물원"), "동네 주민들의 생활과 복지를 돕는 가까운 공공기관이에요!"),
        SocialQuestionTemplate(2, 2, MathTopic.SOCIAL_GEOGRAPHY, "강이나 바다를 건너기 위해 차와 사람이 다닐 수 있게 놓은 구조물은?", "다리(교량)", listOf("터널", "등대", "방파제"), "한강에는 반포대교, 마포대교 등 여러 다리가 놓여 있어요!"),

        // ── 3학년 (16문제): 우리 고장, 지도 기호, 교통·통신 발달, 옛날과 오늘날 ──
        SocialQuestionTemplate(3, 3, MathTopic.SOCIAL_GEOGRAPHY, "지도에서 학교·병원·우체국 등을 간단한 그림으로 약속해 나타낸 것은?", "지도 기호", listOf("방위표", "축척", "등고선"), "지도 기호를 쓰면 복잡한 실제 건물을 한눈에 알아볼 수 있어요!"),
        SocialQuestionTemplate(3, 3, MathTopic.SOCIAL_GEOGRAPHY, "지도에서 동·서·남·북의 방향을 알려 주는 표시를 무엇이라 할까요?", "방위표", listOf("범례", "축척", "위도"), "방위표가 없을 때는 보통 위쪽을 북쪽으로 약속해요!"),
        SocialQuestionTemplate(3, 3, MathTopic.SOCIAL_GEOGRAPHY, "지도에 쓰인 기호들이 각각 무엇을 뜻하는지 모아 설명해 놓은 상자는?", "범례", listOf("축척", "방위표", "지명"), "지도의 한쪽 모서리에 있는 범례를 보면 기호 뜻을 알 수 있어요!"),
        SocialQuestionTemplate(3, 3, MathTopic.SOCIAL_GEOGRAPHY, "옛날에 먼 곳의 소식을 전하기 위해 산봉우리에서 불과 연기를 피워 알린 통신 수단은?", "봉수", listOf("파발", "전신기", "인공위성"), "낮에는 연기, 밤에는 횃불로 위급한 소식을 빠르게 전했어요!"),
        SocialQuestionTemplate(3, 3, MathTopic.SOCIAL_GEOGRAPHY, "옛날에 말을 타고 역을 오가며 공문서와 편지를 빠르게 전하던 제도는?", "파발(역참)", listOf("봉수", "이메일", "라디오"), "중요한 나랏일을 말 탄 전령이 릴레이로 전달했어요!"),
        SocialQuestionTemplate(3, 3, MathTopic.SOCIAL_ECONOMY, "오늘날 스마트폰과 인터넷의 발달로 달라진 생활 모습으로 알맞은 것은?", "전 세계 사람과 실시간으로 소통한다", listOf("편지가 도착하는 데 한 달 걸린다", "멀리 있는 가족 얼굴을 볼 수 없다", "뉴스를 일주일 뒤에나 안다"), "영상 통화와 메시지로 시간과 공간의 제약을 넘어 소통해요!"),
        SocialQuestionTemplate(3, 3, MathTopic.SOCIAL_GEOGRAPHY, "옛날 우리 조상들이 겨울에 방을 따뜻하게 하기 위해 바닥 아래로 열기를 보낸 난방 방식은?", "온돌", listOf("벽난로", "라디에이터", "에어컨"), "아궁이에서 불을 때면 구들장이 데워져 방바닥이 따뜻해져요!"),
        SocialQuestionTemplate(3, 3, MathTopic.SOCIAL_GEOGRAPHY, "옛날 한옥에서 여름철 시원한 바람이 통하도록 바닥을 띄워 만든 공간은?", "대청마루", listOf("아궁이", "굴뚝", "장독대"), "앞뒤 문을 열면 시원한 맞바람이 불어 여름을 시원하게 보냈어요!"),
        SocialQuestionTemplate(3, 3, MathTopic.SOCIAL_ECONOMY, "고장의 자연환경에 따라 바닷가 마을에서 주로 발달하는 산업은?", "어업과 양식업", listOf("임업", "광업", "고랭지 농업"), "바다와 갯벌이 가까워 물고기 잡이와 김·굴 양식이 발달해요!"),
        SocialQuestionTemplate(3, 3, MathTopic.SOCIAL_GEOGRAPHY, "하늘에서 땅을 내려다보며 찍어 실제 지형과 건물을 생생하게 볼 수 있는 사진은?", "항공 사진(위성 사진)", listOf("초상화", "풍경화", "만화"), "지도와 항공 사진을 함께 보면 고장의 모습을 더 정확히 이해해요!"),
        SocialQuestionTemplate(3, 3, MathTopic.SOCIAL_CIVICS, "우리 고장에 전해 내려오는 탑·성곽·향교 같은 조상들의 귀중한 발자취를 무엇이라 할까요?", "문화유산", listOf("공산품", "기념품", "광고판"), "유형 문화유산과 무형 문화유산 모두 소중히 보존해야 해요!"),
        SocialQuestionTemplate(3, 3, MathTopic.SOCIAL_ECONOMY, "고속 철도(KTX)가 개통되면서 우리 생활에 생긴 가장 큰 변화는?", "먼 도시로 이동하는 시간이 크게 줄었다", listOf("기차 요금이 무료가 되었다", "바다 건너 유럽까지 기차로 간다", "도로가 모두 사라졌다"), "서울에서 부산까지 2시간 반 만에 갈 수 있어 일일 생활권이 넓어졌어요!"),
        SocialQuestionTemplate(3, 3, MathTopic.SOCIAL_CIVICS, "옛날 마을 사람들이 모내기나 추수 때 서로 품을 나누어 돕던 전통 공동 노동은?", "두레(품앗이)", listOf("경매", "세금", "무역"), "힘든 농사일을 마을 이웃이 함께 도우며 협동했어요!"),
        SocialQuestionTemplate(3, 3, MathTopic.SOCIAL_GEOGRAPHY, "산이 많고 골짜기가 깊은 고장에서 주로 발달하는 산업은?", "임업과 산림 관광", listOf("원양 어업", "염전업", "해운업"), "나무를 가꾸고 버섯·산나물을 채취하며 숲 체험을 즐겨요!"),
        SocialQuestionTemplate(3, 3, MathTopic.SOCIAL_ECONOMY, "물건이나 서비스를 만들지 않고 다른 사람에게 편리함을 제공하는 일(병원·미용실·버스)은?", "서비스업", listOf("농업", "어업", "광업"), "사람들의 생활을 편리하게 도와주는 다양한 직업이 포함돼요!"),
        SocialQuestionTemplate(3, 3, MathTopic.SOCIAL_CIVICS, "옛날에는 대가족이 많이 살았지만, 오늘날 가장 흔한 가족 형태는?", "핵가족(부모와 자녀)", listOf("부족 사회", "대가족 4대 동거", "유목 가족"), "산업화와 도시화로 가족 구성원 수가 줄어든 핵가족이 많아졌어요!"),

        // ── 4학년 (16문제): 축척·등고선, 촌락과 도시, 지방자치, 현명한 소비 ──
        SocialQuestionTemplate(4, 4, MathTopic.SOCIAL_GEOGRAPHY, "지도에서 실제 거리를 얼마나 줄였는지 비율로 나타낸 것은?", "축척", listOf("범례", "방위표", "경도"), "1:50,000은 지도 위 1cm가 실제 500m임을 뜻해요!"),
        SocialQuestionTemplate(4, 4, MathTopic.SOCIAL_GEOGRAPHY, "지도에서 땅의 높이가 같은 곳을 선으로 이어 산의 높낮이를 나타낸 것은?", "등고선", listOf("위선", "경선", "철도선"), "등고선 간격이 좁을수록 경사가 가파른 산이에요!"),
        SocialQuestionTemplate(4, 4, MathTopic.SOCIAL_GEOGRAPHY, "지도에서 등고선 사이의 간격이 아주 좁게 그려진 곳은 어떤 지형일까요?", "경사가 가파른 곳", listOf("평평한 들판", "넓은 바다", "완만한 언덕"), "높이 변화가 급격해서 선들이 촘촘하게 모여 있어요!"),
        SocialQuestionTemplate(4, 4, MathTopic.SOCIAL_GEOGRAPHY, "인구가 많고 높은 건물·교통·상업 시설이 모여 있는 지역은?", "도시", listOf("촌락", "어촌", "산지촌"), "회사와 백화점, 지하철 등이 발달해 많은 사람이 모여 살아요!"),
        SocialQuestionTemplate(4, 4, MathTopic.SOCIAL_GEOGRAPHY, "농촌·어촌·산지촌처럼 자연환경을 직접 이용해 생활하는 지역을 통틀어 무엇이라 할까요?", "촌락", listOf("수도권", "공업 단지", "신도시"), "도시와 촌락은 농산물과 공산품을 주고받으며 서로 도움을 주어요!"),
        SocialQuestionTemplate(4, 4, MathTopic.SOCIAL_CIVICS, "지역 주민들이 스스로 대표를 뽑아 지역의 일을 직접 결정하고 처리하는 제도는?", "지방 자치 제도", listOf("왕정 제도", "군사 제도", "봉건 제도"), "시장·도지사와 지방 의원을 주민이 직접 선거로 뽑아요!"),
        SocialQuestionTemplate(4, 4, MathTopic.SOCIAL_CIVICS, "지역 주민을 대표해 지역의 법(조례)을 만들고 예산을 심의하는 기관은?", "지방 의회", listOf("대법원", "우체국", "소방본부"), "시청·도청이 일을 잘하는지 감시하고 주민 의견을 반영해요!"),
        SocialQuestionTemplate(4, 4, MathTopic.SOCIAL_CIVICS, "지역의 중요한 정책을 주민들이 직접 찬성·반대 투표로 결정하는 제도는?", "주민 투표", listOf("국민 청원", "학급 회의", "여론 조사"), "지역 주민의 뜻을 직접 행정에 반영하는 민주적 방법이에요!"),
        SocialQuestionTemplate(4, 4, MathTopic.SOCIAL_ECONOMY, "사람들의 욕구는 무한한데 이를 채워 줄 자원이 부족한 현상을 무엇이라 할까요?", "희소성", listOf("풍요성", "대량 생산", "무한 공급"), "자원의 희소성 때문에 우리는 항상 선택을 해야 해요!"),
        SocialQuestionTemplate(4, 4, MathTopic.SOCIAL_ECONOMY, "어떤 하나를 선택함으로써 포기해야 하는 다른 것들 중 가장 가치 있는 것은?", "기회비용", listOf("세금", "이자", "할인율"), "용돈으로 공책을 사면 대신 포기한 아이스크림의 가치가 기회비용이에요!"),
        SocialQuestionTemplate(4, 4, MathTopic.SOCIAL_ECONOMY, "물건을 살 때 가격·품질·유통기한·필요성을 꼼꼼히 따져 보는 소비자는?", "합리적 소비자", listOf("충동 소비자", "과시 소비자", "모방 소비자"), "예산 안에서 가장 큰 만족을 얻도록 계획적으로 소비해요!"),
        SocialQuestionTemplate(4, 4, MathTopic.SOCIAL_ECONOMY, "우리나라의 화폐(돈)를 발행하고 물가를 안정시키는 중앙은행은?", "한국은행", listOf("시중은행", "우체국", "증권거래소"), "천 원, 만 원, 오만 원 지폐와 동전을 발행하는 나라의 중앙은행이에요!"),
        SocialQuestionTemplate(4, 4, MathTopic.SOCIAL_CIVICS, "지역의 공공기관(시청·도청)을 운영하는 데 쓰기 위해 주민들이 내는 돈은?", "지방세(세금)", listOf("용돈", "벌금", "기부금"), "도로 건설, 공원 관리, 도서관 운영 등 모두를 위해 쓰여요!"),
        SocialQuestionTemplate(4, 4, MathTopic.SOCIAL_GEOGRAPHY, "도시에서 많은 사람들이 출퇴근 시간대에 몰려 도로가 심하게 막히는 문제는?", "교통 혼잡", listOf("인구 감소", "고령화", "사막화"), "대중교통 이용과 자전거 도로 확충으로 해결하려 노력해요!"),
        SocialQuestionTemplate(4, 4, MathTopic.SOCIAL_ECONOMY, "물건이나 서비스를 사고팔기 위해 판매자와 구매자가 만나는 모든 공간(온라인 포함)은?", "시장", listOf("창고", "공장", "시청"), "전통시장, 대형마트뿐 아니라 인터넷 쇼핑몰도 시장이에요!"),
        SocialQuestionTemplate(4, 4, MathTopic.SOCIAL_CIVICS, "지역 문제를 해결하기 위해 주민들이 모여 의견을 나누고 해결책을 찾는 모임은?", "주민 공청회(토론회)", listOf("운동회", "음악회", "전시회"), "서로 다른 의견을 듣고 대화와 타협으로 합의점을 찾아요!"),

        // ── 5학년 (16문제): 대한민국 영토·지형·기후, 인권, 헌법, 기본권과 의무 ──
        SocialQuestionTemplate(5, 5, MathTopic.SOCIAL_GEOGRAPHY, "대한민국의 가장 동쪽 끝에 위치한 우리 고유의 아름다운 섬은?", "독도", listOf("마라도", "백령도", "강화도"), "경상북도 울릉군에 속하며 동도와 서도, 89개의 부속 도서로 이루어져 있어요!"),
        SocialQuestionTemplate(5, 5, MathTopic.SOCIAL_GEOGRAPHY, "대한민국의 가장 남쪽 끝에 있는 섬은 어디일까요?", "마라도", listOf("독도", "울릉도", "거제도"), "제주도 남쪽에 위치한 우리나라 최남단 섬이에요!"),
        SocialQuestionTemplate(5, 5, MathTopic.SOCIAL_GEOGRAPHY, "우리나라 지형의 특징으로 동쪽은 높고 서쪽은 낮은 지형을 네 글자로 무엇이라 할까요?", "동고서저", listOf("서고동저", "남고북저", "북고남저"), "동쪽에 태백산맥이 솟아 있어 큰 강들이 대부분 서해나 남해로 흘러요!"),
        SocialQuestionTemplate(5, 5, MathTopic.SOCIAL_GEOGRAPHY, "우리나라 서해안과 남해안처럼 해안선이 복잡하고 섬과 갯벌이 많은 해안 지형은?", "리아스식 해안", listOf("피오르 해안", "산호초 해안", "단조 해안"), "바닷물이 육지 깊숙이 들어와 천연 항구와 갯벌이 발달했어요!"),
        SocialQuestionTemplate(5, 5, MathTopic.SOCIAL_GEOGRAPHY, "한 나라의 주권이 미치는 범위인 영역의 3요소는 영토·영해와 무엇일까요?", "영공", listOf("영산", "영강", "영림"), "영토(땅), 영해(바다), 영공(하늘) 모두 소중한 우리 영역이에요!"),
        SocialQuestionTemplate(5, 5, MathTopic.SOCIAL_GEOGRAPHY, "우리나라 여름철에 남동쪽 바다에서 불어와 덥고 습한 날씨를 만드는 바람은?", "남동 계절풍", listOf("북서 계절풍", "편서풍", "무역풍"), "겨울에는 시베리아에서 북서 계절풍이 불어 춥고 건조해요!"),
        SocialQuestionTemplate(5, 5, MathTopic.SOCIAL_GEOGRAPHY, "우리나라에서 가장 긴 강으로 백두산에서 발원해 서해로 흐르는 강은?", "압록강", listOf("한강", "낙동강", "금강"), "남한에서 가장 긴 강은 낙동강이고, 한반도 전체에서는 압록강이 가장 길어요!"),
        SocialQuestionTemplate(5, 5, MathTopic.SOCIAL_CIVICS, "모든 사람이 태어나면서부터 당연히 누려야 할 존엄과 권리를 무엇이라 할까요?", "인권", listOf("특권", "재산권", "저작권"), "성별·나이·인종·장애와 상관없이 누구나 존중받을 권리가 있어요!"),
        SocialQuestionTemplate(5, 5, MathTopic.SOCIAL_CIVICS, "한 나라의 가장 기본이 되고 최고 효력을 가지는 근본 법은?", "헌법", listOf("조례", "규칙", "계약서"), "대한민국 헌법은 국민의 기본권과 국가 기관의 운영 원리를 담고 있어요!"),
        SocialQuestionTemplate(5, 5, MathTopic.SOCIAL_CIVICS, "모든 국민이 성별·종교·신분에 따라 차별받지 않을 권리를 헌법의 어떤 기본권이라 할까요?", "평등권", listOf("참정권", "청구권", "자유권"), "법 앞에서 모든 국민은 평등하다는 중요한 권리예요!"),
        SocialQuestionTemplate(5, 5, MathTopic.SOCIAL_CIVICS, "국민이 선거에 참여하거나 공무원이 되어 나라 정치에 참여할 수 있는 기본권은?", "참정권", listOf("사회권", "자유권", "평등권"), "민주 국가에서 국민이 주인으로서 정치에 참여하는 권리예요!"),
        SocialQuestionTemplate(5, 5, MathTopic.SOCIAL_CIVICS, "대한민국 국민의 4대 의무(납세·국방·교육·근로)에 해당하지 않는 것은?", "여행의 의무", listOf("납세의 의무", "국방의 의무", "교육의 의무"), "헌법이 정한 국민의 의무는 납세·국방·교육·근로(및 환경보전)예요!"),
        SocialQuestionTemplate(5, 5, MathTopic.SOCIAL_CIVICS, "일상생활에서 인권 침해를 당했을 때 구제를 요청할 수 있는 국가 기관은?", "국가인권위원회", listOf("기상청", "산림청", "통계청"), "차별이나 인권 침해를 조사하고 개선을 권고하는 독립 기관이에요!"),
        SocialQuestionTemplate(5, 5, MathTopic.SOCIAL_GEOGRAPHY, "우리나라 전체 인구의 절반 이상이 모여 사는 서울·인천·경기도 지역을 무엇이라 할까요?", "수도권", listOf("영남권", "호남권", "충청권"), "교통·일자리·교육 시설이 집중되어 인구 밀도가 매우 높아요!"),
        SocialQuestionTemplate(5, 5, MathTopic.SOCIAL_GEOGRAPHY, "저출산과 평균 수명 연장으로 전체 인구 중 65세 이상 노인 비율이 높아지는 현상은?", "고령화", listOf("도시화", "산업화", "세계화"), "우리나라는 초고령 사회로 빠르게 진입하고 있어요!"),
        SocialQuestionTemplate(5, 5, MathTopic.SOCIAL_CIVICS, "법이 필요한 가장 중요한 이유로 알맞은 것은?", "사회 질서를 유지하고 국민의 권리를 보호하기 위해", listOf("사람들을 무조건 벌주기 위해", "힘센 사람만 보호하기 위해", "세금을 없애기 위해"), "법은 약속을 지키고 약자의 권리를 보호해 안전한 사회를 만들어요!"),

        // ── 6학년 (16문제): 민주주의, 삼권분립, 선거 4원칙, 시장경제·무역, 세계화 ──
        SocialQuestionTemplate(6, 6, MathTopic.SOCIAL_CIVICS, "국가의 주권이 국민에게 있고 국민을 위해 정치가 이루어지는 정치 제도는?", "민주주의", listOf("전제 군주제", "독재 정치", "귀족 정치"), "대한민국 헌법 제1조에 '대한민국은 민주공화국이다'라고 명시되어 있어요!"),
        SocialQuestionTemplate(6, 6, MathTopic.SOCIAL_CIVICS, "국가 권력이 한 곳에 집중되지 않도록 국회·정부·법원으로 나누어 견제하는 원리는?", "삼권 분립", listOf("권력 집중", "다수결의 원칙", "지방 분권"), "입법부(국회), 행정부(정부), 사법부(법원)가 서로 견제하고 균형을 이뤄요!"),
        SocialQuestionTemplate(6, 6, MathTopic.SOCIAL_CIVICS, "국민을 대표해 법률을 만들고 나라의 예산안을 심의·확정하는 국가 기관은?", "국회", listOf("법원", "행정부", "감사원"), "국민이 뽑은 국회의원들이 모여 입법 활동을 하는 기관이에요!"),
        SocialQuestionTemplate(6, 6, MathTopic.SOCIAL_CIVICS, "국회가 만든 법에 따라 나라의 살림을 맡아 실제 정책을 집행하는 기관은?", "정부(행정부)", listOf("국회", "대법원", "헌법재판소"), "대통령과 국무총리, 각 부처 장관들이 정책을 실행해요!"),
        SocialQuestionTemplate(6, 6, MathTopic.SOCIAL_CIVICS, "법을 어겼는지 판단하고 사람들 사이의 다툼을 재판으로 해결하는 기관은?", "법원(사법부)", listOf("국회", "행정부", "선거관리위원회"), "공정한 재판을 위해 법원은 독립적으로 판결을 내려요!"),
        SocialQuestionTemplate(6, 6, MathTopic.SOCIAL_CIVICS, "민주 선거의 4대 원칙(보통·평등·직접·비밀 선거) 중 '누구에게 투표했는지 남이 알지 못하게 하는 원칙'은?", "비밀 선거", listOf("보통 선거", "평등 선거", "직접 선거"), "다른 사람의 눈치를 보지 않고 자유롭게 소신껏 투표할 수 있어요!"),
        SocialQuestionTemplate(6, 6, MathTopic.SOCIAL_CIVICS, "선거에서 재산·학력·성별과 상관없이 모든 유권자가 똑같이 1표씩 행사하는 원칙은?", "평등 선거", listOf("비밀 선거", "직접 선거", "간접 선거"), "표의 가치가 모두 동일해야 한다는 민주주의 핵심 원칙이에요!"),
        SocialQuestionTemplate(6, 6, MathTopic.SOCIAL_ECONOMY, "시장에서 물건을 사려는 사람(수요)이 팔려는 양(공급)보다 훨씬 많아지면 물건 가격은 보통 어떻게 될까요?", "올라간다", listOf("내려간다", "0원이 된다", "변하지 않는다"), "인기가 많아 구하기 어려워지면 가격이 상승하는 것이 시장 원리예요!"),
        SocialQuestionTemplate(6, 6, MathTopic.SOCIAL_ECONOMY, "물건의 전반적인 가격 수준이 지속적으로 오르고 화폐 가치가 떨어지는 경제 현상은?", "인플레이션(물가 상승)", listOf("디플레이션", "환율 하락", "무역 흑자"), "같은 만 원으로 살 수 있는 물건이 줄어드는 현상이에요!"),
        SocialQuestionTemplate(6, 6, MathTopic.SOCIAL_ECONOMY, "우리나라 기업이 만든 반도체·자동차 등을 외국에 판매하는 경제 활동은?", "수출", listOf("수입", "저축", "소비"), "외국에서 원유나 식량을 사 오는 것은 '수입'이라고 해요!"),
        SocialQuestionTemplate(6, 6, MathTopic.SOCIAL_ECONOMY, "우리나라 돈(원)과 외국 돈(달러 등)을 바꿀 때의 교환 비율을 무엇이라 할까요?", "환율", listOf("금리", "세율", "물가 지수"), "예를 들어 1달러 = 1,350원처럼 국가 간 화폐 교환 비율을 뜻해요!"),
        SocialQuestionTemplate(6, 6, MathTopic.SOCIAL_ECONOMY, "가계·기업·정부 중 기업에 노동력을 제공하고 임금을 받아 소비 생활을 하는 경제 주체는?", "가계", listOf("기업", "정부", "중앙은행"), "가계는 소비의 주체이면서 기업에 생산 요소를 제공해요!"),
        SocialQuestionTemplate(6, 6, MathTopic.SOCIAL_ECONOMY, "국가 간 무역이 일어나는 가장 근본적인 이유는?", "나라마다 자연환경·자원·기술이 달라 서로 유리한 것을 교환하기 위해", listOf("모든 나라가 똑같은 물건만 만들기 위해", "돈을 쓰지 않기 위해", "국내 시장을 없애기 위해"), "각 나라가 잘 만드는 물건을 수출하고 부족한 것을 수입하면 모두 이익이에요!"),
        SocialQuestionTemplate(6, 6, MathTopic.SOCIAL_GEOGRAPHY, "지구 온난화를 막기 위해 전 세계 국가들이 온실가스 배출을 줄이기로 약속한 국제 협약은?", "파리 기후 협정", listOf("베르사유 조약", "한미 FTA", "올림픽 헌장"), "지구 평균 기온 상승을 1.5°C 이하로 억제하기 위해 협력하고 있어요!"),
        SocialQuestionTemplate(6, 6, MathTopic.SOCIAL_CIVICS, "다수결의 원칙으로 결정할 때 반드시 함께 지켜야 할 민주적 태도는?", "소수의 의견도 존중하고 배려한다", listOf("소수 의견은 무조건 무시한다", "토론 없이 바로 투표한다", "진 사람은 규칙을 따르지 않는다"), "충분한 토론과 소수 의견 존중이 있어야 진정한 민주주의예요!"),
        SocialQuestionTemplate(6, 6, MathTopic.SOCIAL_GEOGRAPHY, "국경을 넘어 세계 여러 나라가 경제·문화·정보로 긴밀하게 연결되는 현상은?", "세계화", listOf("쇄국 정책", "고립화", "지방화"), "K-팝, 글로벌 무역, 국제 기구 협력 등이 대표적인 세계화 모습이에요!"),

        // ── 사회·경제 커리큘럼 +50% 추가 (+48문제, 학년별 8문제) ──
        // 1학년 (+8)
        SocialQuestionTemplate(1, 1, MathTopic.SOCIAL_GEOGRAPHY, "기차를 타고 다른 도시로 여행을 떠날 때 이용하는 장소는?", "기차역", listOf("소방서", "우체국", "약국"), "기차표(승차권)를 끊고 플랫폼에서 기차를 타요!"),
        SocialQuestionTemplate(1, 1, MathTopic.SOCIAL_ECONOMY, "아플 때 의사 선생님의 처방전을 가지고 약을 사러 가는 곳은?", "약국", listOf("서점", "은행", "꽃집"), "약사 선생님이 올바른 약 복용법을 알려 주세요!"),
        SocialQuestionTemplate(1, 1, MathTopic.SOCIAL_CIVICS, "우리나라의 국경일 중 10월 9일에 한글 창제를 기념하는 날은?", "한글날", listOf("식목일", "어린이날", "현충일"), "세종대왕이 훈민정음을 반포한 것을 기리는 뜻깊은 날이에요!"),
        SocialQuestionTemplate(1, 1, MathTopic.SOCIAL_GEOGRAPHY, "꽃이 피고 따뜻한 바람이 불어 새 학년이 시작되는 계절은?", "봄", listOf("여름", "가을", "겨울"), "3월~5월에 해당하는 새싹이 돋아나는 계절이에요!"),
        SocialQuestionTemplate(1, 1, MathTopic.SOCIAL_ECONOMY, "내가 갖고 싶은 장난감을 사기 위해 용돈을 기록하는 작은 공책은?", "용돈 기입장", listOf("그림일기", "단어장", "악보집"), "수입과 지출을 적으면 알뜰한 경제 습관이 길러져요!"),
        SocialQuestionTemplate(1, 1, MathTopic.SOCIAL_CIVICS, "가족 구성원 중 아버지와 어머니의 부모님을 부르는 호칭은?", "할아버지·할머니", listOf("삼촌·이모", "사촌·고모", "형·누나"), "명절에 찾아뵙고 인사를 드리는 소중한 가족이에요!"),
        SocialQuestionTemplate(1, 1, MathTopic.SOCIAL_GEOGRAPHY, "비가 많이 오고 날씨가 가장 더워 바다나 계곡으로 피서를 가는 계절은?", "여름", listOf("봄", "가을", "겨울"), "수박과 참외가 맛있고 장마가 찾아오는 계절이에요!"),
        SocialQuestionTemplate(1, 1, MathTopic.SOCIAL_CIVICS, "동네 공원에서 쓰레기가 생겼을 때 가장 올바른 행동은?", "쓰레기통에 버리거나 집으로 가져간다", listOf("벤치 아래 숨긴다", "잔디밭에 던진다", "연못에 빠뜨린다"), "모두가 함께 쓰는 공원을 깨끗하게 지켜요!"),

        // 2학년 (+8)
        SocialQuestionTemplate(2, 2, MathTopic.SOCIAL_GEOGRAPHY, "저녁에 해가 지는 방향은 어느 쪽일까요?", "서쪽", listOf("동쪽", "남쪽", "북쪽"), "해는 동쪽에서 떠서 서쪽으로 저물어요!"),
        SocialQuestionTemplate(2, 2, MathTopic.SOCIAL_ECONOMY, "과수원에서 사과·배·복숭아 같은 과일을 길러 수확하는 직업은?", "과수원 농부", listOf("조종사", "건축가", "변호사"), "사계절 내내 정성껏 나무를 가꾸어 맛있는 과일을 길러요!"),
        SocialQuestionTemplate(2, 2, MathTopic.SOCIAL_CIVICS, "매년 5월 8일 부모님의 은혜에 감사하며 카네이션을 달아 드리는 날은?", "어버이날", listOf("어린이날", "스승의날", "한글날"), "부모님께 감사 편지를 쓰고 마음을 표현해요!"),
        SocialQuestionTemplate(2, 2, MathTopic.SOCIAL_GEOGRAPHY, "우리나라 삼면(동·서·남)을 둘러싼 바다 중 제주도가 있는 바다는?", "남해", listOf("동해", "서해", "북극해"), "우리나라 남쪽 따뜻한 바다에 제주도가 자리 잡고 있어요!"),
        SocialQuestionTemplate(2, 2, MathTopic.SOCIAL_ECONOMY, "가게에서 물건을 산 뒤 금액과 날짜가 적혀 나오는 종이는?", "영수증", listOf("초대장", "성적표", "지도"), "물건을 교환하거나 환불할 때 꼭 필요한 증빙이에요!"),
        SocialQuestionTemplate(2, 2, MathTopic.SOCIAL_CIVICS, "우리나라 전통 명절 '정월 대보름'에 건강을 빌며 깨물어 먹는 견과류는?", "부럼(호두·땅콩)", listOf("송편", "팥죽", "떡국"), "부럼을 깨물면 한 해 동안 부스럼이 나지 않고 이가 튼튼해진다고 해요!"),
        SocialQuestionTemplate(2, 2, MathTopic.SOCIAL_GEOGRAPHY, "산속을 뚫어 자동차나 기차가 빠르고 안전하게 지나가도록 만든 길은?", "터널", listOf("항구", "공항", "등대"), "높은 산을 돌아가지 않고 곧장 통과할 수 있어요!"),
        SocialQuestionTemplate(2, 2, MathTopic.SOCIAL_ECONOMY, "옛날에 돈이 없을 때 쌀과 생선처럼 물건과 물건을 직접 맞바꾸던 거래 방식은?", "물물교환", listOf("신용카드", "온라인 결제", "계좌 이체"), "화폐가 생기기 전에는 서로 필요한 물건을 직접 교환했어요!"),

        // 3학년 (+8)
        SocialQuestionTemplate(3, 3, MathTopic.SOCIAL_GEOGRAPHY, "우리나라에서 가장 큰 섬으로 한라산과 돌하르방이 유명한 곳은?", "제주도", listOf("울릉도", "거제도", "강화도"), "화산 활동으로 만들어진 아름다운 세계자연유산 섬이에요!"),
        SocialQuestionTemplate(3, 3, MathTopic.SOCIAL_CIVICS, "고장의 역사와 옛 물건들을 모아 전시해 누구나 배울 수 있는 곳은?", "박물관", listOf("백화점", "터미널", "체유관"), "선사시대 유물부터 전통 생활 도구까지 직접 볼 수 있어요!"),
        SocialQuestionTemplate(3, 3, MathTopic.SOCIAL_ECONOMY, "옛날 5일마다 한 번씩 열려 고장 사람들이 모여 물건을 사고팔던 전통 시장은?", "오일장", listOf("백화점", "편의점", "면세점"), "지금도 전국 여러 고장에 정겨운 오일장이 남아 있어요!"),
        SocialQuestionTemplate(3, 3, MathTopic.SOCIAL_GEOGRAPHY, "강물이 바다로 흘러드는 하구에 모래와 흙이 쌓여 만들어진 넓은 평야는?", "삼각주(충적 평야)", listOf("화산", "빙하", "협곡"), "땅이 기름지고 평평해 옛날부터 농사가 잘 되었어요!"),
        SocialQuestionTemplate(3, 3, MathTopic.SOCIAL_CIVICS, "우리 조상들이 김치를 오래 보관하기 위해 땅속에 묻어 두던 전통 그릇은?", "옹기(김장독)", listOf("유리병", "플라스틱 통", "종이 상자"), "숨 쉬는 그릇 옹기 덕분에 김치가 맛있게 발효돼요!"),
        SocialQuestionTemplate(3, 3, MathTopic.SOCIAL_ECONOMY, "사람이나 짐을 실어 나르기 위해 바다에 배가 안전하게 드나드는 시설은?", "항구(항만)", listOf("활주로", "철도역", "고속도로"), "부산항과 인천항이 우리나라의 대표적인 무역 항구예요!"),
        SocialQuestionTemplate(3, 3, MathTopic.SOCIAL_GEOGRAPHY, "지도에서 북쪽을 기준으로 오른쪽 방향은 어느 방위일까요?", "동쪽", listOf("서쪽", "남쪽", "북서쪽"), "위(북), 아래(남), 오른쪽(동), 왼쪽(서)이에요!"),
        SocialQuestionTemplate(3, 3, MathTopic.SOCIAL_CIVICS, "유형 문화유산과 달리 판소리·강강술래·김장 문화처럼 형태가 없이 전해지는 유산은?", "무형 문화유산", listOf("천연기념물", "지정 석탑", "고분군"), "기술·예술·전통 풍습이 사람에서 사람으로 이어져 내려와요!"),

        // 4학년 (+8)
        SocialQuestionTemplate(4, 4, MathTopic.SOCIAL_GEOGRAPHY, "지도에서 땅이 높을수록 더 진하게 칠하는 등고선 색깔은 보통 어떤 색일까요?", "갈색(고동색)", listOf("파란색", "하늘색", "하얀색"), "낮은 평야는 초록색, 높은 산지는 노랑 → 주황 → 갈색으로 칠해요!"),
        SocialQuestionTemplate(4, 4, MathTopic.SOCIAL_CIVICS, "우리 지역의 행정을 총괄하는 시·도청의 대표(시장·도지사)를 뽑는 선거는?", "지방 선거", listOf("대통령 선거", "국회의원 선거", "반장 선거"), "4년마다 주민들이 직접 지역 일꾼을 투표로 뽑아요!"),
        SocialQuestionTemplate(4, 4, MathTopic.SOCIAL_ECONOMY, "돈을 은행에 맡기면 일정 기간 뒤 원금에 더해져 받는 돈은?", "이자", listOf("세금", "벌금", "수수료"), "저축을 하면 원금뿐 아니라 이자도 함께 쌓여요!"),
        SocialQuestionTemplate(4, 4, MathTopic.SOCIAL_ECONOMY, "물건이나 서비스를 만들 때 여러 사람이 공정을 나누어 맡아 효율을 높이는 방식은?", "분업", listOf("독점", "자급자족", "물물교환"), "각자 잘하는 부분에 집중하면 더 빠르고 품질 좋게 만들 수 있어요!"),
        SocialQuestionTemplate(4, 4, MathTopic.SOCIAL_GEOGRAPHY, "촌락의 젊은이들이 일자리와 교육을 찾아 도시로 빠져나가 인구가 줄어드는 현상은?", "이촌향도 현상", listOf("귀농 현상", "세계화", "정보화"), "이로 인해 촌락은 일손 부족과 고령화 문제를 겪기도 해요!"),
        SocialQuestionTemplate(4, 4, MathTopic.SOCIAL_CIVICS, "소비자가 물건 결함으로 피해를 입었을 때 상담과 구제를 도와주는 공공기관은?", "한국소비자원", listOf("기상청", "특허청", "산림청"), "1372 소비자상담센터를 통해 피해 구제를 신청할 수 있어요!"),
        SocialQuestionTemplate(4, 4, MathTopic.SOCIAL_ECONOMY, "현금이 없어도 통장에 들어 있는 잔액 범위 안에서 바로 결제되는 카드는?", "체크카드", listOf("교통카드 전용", "할인 쿠폰", "도서 상품권"), "통장 잔액만큼만 쓰므로 계획적인 소비에 도움이 돼요!"),
        SocialQuestionTemplate(4, 4, MathTopic.SOCIAL_GEOGRAPHY, "도시 주변에 공원·숲을 보전해 무분별한 개발을 막기 위해 지정한 녹지 구역은?", "개발 제한 구역(그린벨트)", listOf("공업 단지", "신도시", "자유무역지역"), "도시의 공기를 맑게 유지하고 자연환경을 지켜 줘요!"),

        // 5학년 (+8)
        SocialQuestionTemplate(5, 5, MathTopic.SOCIAL_GEOGRAPHY, "우리나라에서 가장 높은 산으로 천지 호수가 있는 산은?", "백두산(2,744m)", listOf("한라산", "지리산", "설악산"), "남한에서 가장 높은 산은 한라산(1,947m), 한반도 전체는 백두산이에요!"),
        SocialQuestionTemplate(5, 5, MathTopic.SOCIAL_GEOGRAPHY, "우리나라의 위치 중 아시아 대륙 동쪽에 바다로 길게 뻗어 나온 지형을 무엇이라 할까요?", "반도(한반도)", listOf("섬나라", "내륙국", "군도"), "삼면이 바다이고 한쪽은 대륙과 연결되어 대륙과 해양을 잇는 다리 역할을 해요!"),
        SocialQuestionTemplate(5, 5, MathTopic.SOCIAL_GEOGRAPHY, "여름철 북태평양 고기압과 찬 공기가 만나 한 달 가까이 비가 자주 내리는 시기는?", "장마철", listOf("건기", "겨울 가뭄", "꽃샘추위"), "우리나라 연 강수량의 절반 이상이 여름철에 집중돼요!"),
        SocialQuestionTemplate(5, 5, MathTopic.SOCIAL_CIVICS, "인간다운 생활을 하기 위해 국가에 교육·복지·환경 보호를 요구할 수 있는 기본권은?", "사회권", listOf("자유권", "참정권", "평등권"), "국민 누구나 최소한의 인간다운 삶을 보장받도록 하는 권리예요!"),
        SocialQuestionTemplate(5, 5, MathTopic.SOCIAL_CIVICS, "국가의 잘못이나 침해로 권리를 잃었을 때 법원에 재판을 청구할 수 있는 기본권은?", "청구권", listOf("자유권", "평등권", "사회권"), "다른 기본권을 지키기 위한 수단이 되는 중요한 권리예요!"),
        SocialQuestionTemplate(5, 5, MathTopic.SOCIAL_CIVICS, "어린이도 생존·보호·발달·참여의 권리를 가진다는 국제 약속은?", "유엔 아동권리협약", listOf("파리 기후 협정", "제네바 협약", "런던 조약"), "전 세계 대부분의 나라가 어린이의 인권을 지키기로 약속했어요!"),
        SocialQuestionTemplate(5, 5, MathTopic.SOCIAL_GEOGRAPHY, "우리나라 겨울철에 3일은 춥고 4일은 따뜻한 날씨가 반복되는 기상 현상은?", "삼한사온", listOf("열대야", "장마 전선", "높새바람"), "시베리아 고기압의 세력이 강해졌다 약해졌다 하면서 생겨요!"),
        SocialQuestionTemplate(5, 5, MathTopic.SOCIAL_CIVICS, "법의 종류 중 국회를 통과해 만들어지며 국민 생활의 기준이 되는 것은?", "법률", listOf("학급 규칙", "가훈", "일기"), "헌법 아래에서 국회가 제정하는 공식적인 국가 규범이에요!"),

        // 6학년 (+8)
        SocialQuestionTemplate(6, 6, MathTopic.SOCIAL_CIVICS, "법률이 헌법에 어긋나는지(위헌 여부) 최종 심판하는 대한민국의 독립 기관은?", "헌법재판소", listOf("국세청", "한국은행", "국회 사무처"), "헌법의 수호자 역할을 하며 국민의 기본권을 최종 보호해요!"),
        SocialQuestionTemplate(6, 6, MathTopic.SOCIAL_CIVICS, "공정한 재판을 위해 한 사건을 최대 세 번(1심·2심·대법원)까지 재판받을 수 있게 한 제도는?", "삼심제", listOf("단심제", "삼권분립", "다수결제"), "억울한 판결을 줄이고 국민의 인권을 보호하기 위한 제도예요!"),
        SocialQuestionTemplate(6, 6, MathTopic.SOCIAL_ECONOMY, "시장에서 오직 한 기업이 물건 공급을 완전히 장악해 가격을 마음대로 올리는 상태는?", "독점", listOf("완전 경쟁", "공정 거래", "자유 무역"), "공정거래위원회가 독점과 불공정 담합을 막아 소비자를 보호해요!"),
        SocialQuestionTemplate(6, 6, MathTopic.SOCIAL_ECONOMY, "한 나라 안에서 1년 동안 생산된 모든 최종 재화와 서비스의 시장 가치 합계는?", "국내총생산(GDP)", listOf("소비자물가지수", "환율", "기준금리"), "한 나라의 경제 규모와 성장 속도를 나타내는 대표적인 지표예요!"),
        SocialQuestionTemplate(6, 6, MathTopic.SOCIAL_ECONOMY, "외국에서 수입하는 물건에 나라가 부과하는 세금으로 국내 산업을 보호하는 역할도 하는 것은?", "관세", listOf("소득세", "재산세", "지방세"), "자유무역협정(FTA)을 맺으면 나라 간 관세를 낮추거나 없애요!"),
        SocialQuestionTemplate(6, 6, MathTopic.SOCIAL_GEOGRAPHY, "세계 5대양 중 아시아·아메리카·오세아니아 사이에 펼쳐진 지구에서 가장 넓은 바다는?", "태평양", listOf("대서양", "인도양", "북극해"), "지구 전체 바다 면적의 거의 절반을 차지하는 가장 큰 대양이에요!"),
        SocialQuestionTemplate(6, 6, MathTopic.SOCIAL_GEOGRAPHY, "세계 6대주 중 면적이 가장 넓고 세계 인구의 절반 이상이 살고 있는 대륙은?", "아시아", listOf("유럽", "아프리카", "오세아니아"), "대한민국·중국·인도·일본 등이 속한 가장 거대한 대륙이에요!"),
        SocialQuestionTemplate(6, 6, MathTopic.SOCIAL_CIVICS, "국가 간 영토·무역·인권 분쟁을 평화적으로 해결하고 국제 협력을 돕는 대표 기구는?", "국제연합(UN)", listOf("국제올림픽위원회", "국제축구연맹", "세계기상기구"), "유니세프(UNICEF), 유네스코(UNESCO) 등 다양한 전문 기구가 함께 활동해요!")
    )

    private val byGrade: Map<Int, List<SocialQuestionTemplate>> = (1..6).associateWith { g ->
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
