package com.mathmonsterrpg.app.engine

import com.mathmonsterrpg.app.model.MathProblem
import com.mathmonsterrpg.app.model.MathTopic
import kotlin.random.Random

private data class HistoryQuestionTemplate(
    val minGrade: Int,
    val maxGrade: Int,
    val topic: MathTopic,
    val question: String,
    val correct: String,
    val distractors: List<String>,
    val hint: String
)

class HistoryProblemGenerator(
    private val random: Random = Random.Default
) {
    // 초등 1~6학년 한국사·세계사 및 위인·인물 96문제
    private val questionBank: List<HistoryQuestionTemplate> = listOf(
        // ===== 1학년 (14문제: 친숙한 위인·전통 문화 기초) =====
        HistoryQuestionTemplate(1, 1, MathTopic.HISTORY_FIGURE, "백성들이 쉽게 글을 읽고 쓰도록 '한글(훈민정음)'을 만드신 조선의 임금님은?", "세종대왕", listOf("태조 이성계", "정조대왕", "광개토대왕"), "만원짜리 지폐에도 얼굴이 그려져 있는 위대한 임금님이에요!"),
        HistoryQuestionTemplate(1, 1, MathTopic.HISTORY_FIGURE, "거북선을 앞세워 바다에서 우리나라를 지켜낸 위대한 장군님은?", "이순신 장군", listOf("을지문덕 장군", "강감찬 장군", "김유신 장군"), "100원짜리 동전과 광화문 광장 동상으로 유명한 충무공이에요!"),
        HistoryQuestionTemplate(1, 1, MathTopic.HISTORY_FIGURE, "우리나라 최초의 나라인 '고조선'을 세운 인물은?", "단군왕검", listOf("주몽", "박혁거세", "왕건"), "개천절(10월 3일)은 이 분이 고조선을 세운 날을 기념해요!"),
        HistoryQuestionTemplate(1, 1, MathTopic.HISTORY_FIGURE, "5만 원권 지폐에 그려져 있으며 그림과 글씨에 뛰어났던 조선의 여성 예술가는?", "신사임당", listOf("유관순", "허난설헌", "김만덕"), "5천 원권 지폐의 주인공 율곡 이이의 어머니예요!"),
        HistoryQuestionTemplate(1, 1, MathTopic.HISTORY_FIGURE, "5천 원권 지폐에 그려져 있으며 '십만양병설'을 주장한 조선의 학자는?", "율곡 이이", listOf("퇴계 이황", "정약용", "허준"), "신사임당의 아들로 어릴 때부터 학문이 매우 뛰어났어요!"),
        HistoryQuestionTemplate(1, 1, MathTopic.HISTORY_EVENT, "조선 시대에 임금님이 살며 나라를 다스렸던 서울의 대표적인 궁궐은?", "경복궁", listOf("불국사", "첨성대", "석굴암"), "광화문을 지나면 바로 만날 수 있는 조선의 첫 번째 궁궐이에요!"),
        HistoryQuestionTemplate(1, 1, MathTopic.HISTORY_EVENT, "이순신 장군이 바다 싸움에서 활약하도록 만든 철갑 거북 모양의 배는?", "거북선", listOf("판옥선", "잠수함", "범선"), "등에 뾰족한 쇠못이 꽂혀 있고 용머리에서 대포를 쏘았어요!"),
        HistoryQuestionTemplate(1, 1, MathTopic.HISTORY_EVENT, "우리나라의 국기인 태극기 가운데에 있는 빨강과 파랑의 둥근 무늬 이름은?", "태극 문양", listOf("무궁화 문양", "해와 달 문양", "별자리 문양"), "빨강은 양, 파랑은 음을 뜻하며 조화를 나타내요!"),
        HistoryQuestionTemplate(1, 1, MathTopic.HISTORY_EVENT, "우리나라를 상징하는 꽃으로 여름부터 가을까지 계속 피고 지는 꽃은?", "무궁화", listOf("진달래", "개나리", "벚꽃"), "애국가에도 '무궁화 삼천리 화려강산'으로 나와요!"),
        HistoryQuestionTemplate(1, 1, MathTopic.HISTORY_EVENT, "음력 1월 1일에 어른들께 세배를 드리고 떡국을 먹는 우리나라 명절은?", "설날", listOf("추석", "단오", "정월대보름"), "새해를 맞이하며 윷놀이와 연날리기를 즐기는 날이에요!"),
        HistoryQuestionTemplate(1, 1, MathTopic.HISTORY_EVENT, "음력 8월 15일에 햇곡식으로 송편을 빚고 보름달을 보며 소원을 비는 명절은?", "추석", listOf("설날", "한식", "동지"), "풍성한 가을 수확에 감사하는 '한가위'라고도 불러요!"),
        HistoryQuestionTemplate(1, 1, MathTopic.HISTORY_EVENT, "우리나라 고유의 전통 의상으로 저고리와 치마 또는 바지로 이루어진 옷은?", "한복", listOf("기모노", "치파오", "아오자이"), "명절이나 경사스러운 날에 곱게 차려입는 우리 옷이에요!"),
        HistoryQuestionTemplate(1, 1, MathTopic.HISTORY_EVENT, "세종대왕이 한글을 처음 발표할 때 붙였던 원래 이름은?", "훈민정음", listOf("동의보감", "삼국사기", "난중일기"), "'백성을 가르치는 바른 소리'라는 뜻을 가지고 있어요!"),
        HistoryQuestionTemplate(1, 1, MathTopic.HISTORY_FIGURE, "어린이날을 만들고 어린이들을 사랑하여 '어린이'라는 말을 널리 퍼뜨린 분은?", "방정환", listOf("안창호", "주시경", "김구"), "5월 5일 어린이날을 만든 소파 선생님이에요!"),

        // ===== 2학년 (14문제: 한국·세계 위인과 발명가·문화유산) =====
        HistoryQuestionTemplate(2, 2, MathTopic.HISTORY_FIGURE, "조선 시대에 해시계(앙부일구)와 물시계(자격루)를 만든 뛰어난 과학자는?", "장영실", listOf("허준", "김정호", "최무선"), "세종대왕의 신임을 받아 많은 과학 기구를 발명했어요!"),
        HistoryQuestionTemplate(2, 2, MathTopic.HISTORY_FIGURE, "백성들을 위해 의학 백과사전 '동의보감'을 지은 조선의 명의는?", "허준", listOf("이제마", "장영실", "정약용"), "유네스코 세계기록유산에 오른 훌륭한 의학책을 남겼어요!"),
        HistoryQuestionTemplate(2, 2, MathTopic.HISTORY_FIGURE, "전국을 발로 걸어 다니며 정밀한 우리나라 지도 '대동여지도'를 만든 인물은?", "김정호", listOf("안견", "김홍도", "장보고"), "산과 강, 도로와 거리까지 정확히 그린 조선의 지도 제작자예요!"),
        HistoryQuestionTemplate(2, 2, MathTopic.HISTORY_FIGURE, "전구와 축음기 등 1,000개가 넘는 발명품을 만든 '발명왕'은?", "에디슨", listOf("뉴턴", "아인슈타인", "다윈"), "'천재는 1%의 영감과 99%의 노력'이라는 명언을 남겼어요!"),
        HistoryQuestionTemplate(2, 2, MathTopic.HISTORY_FIGURE, "인류 최초로 동력 비행기를 만들어 하늘을 나는 데 성공한 형제는?", "라이트 형제", listOf("그림 형제", "몽골피에 형제", "퀴리 부부"), "자전거 수리점을 운영하며 끝없는 실험 끝에 하늘을 날았어요!"),
        HistoryQuestionTemplate(2, 2, MathTopic.HISTORY_FIGURE, "보지도 듣지도 못하는 장애를 극복하고 설리번 선생님과 함께 희망을 전한 인물은?", "헬렌 켈러", listOf("나이팅게일", "마리 퀴리", "안네 프랑크"), "손바닥에 글씨를 쓰며 '물(Water)'이라는 단어를 깨달았어요!"),
        HistoryQuestionTemplate(2, 2, MathTopic.HISTORY_FIGURE, "전쟁터에서 밤에도 등불을 들고 다친 군인들을 돌보아 '백의의 천사'로 불린 인물은?", "나이팅게일", listOf("헬렌 켈러", "잔 다르크", "테레사 수녀"), "현대 간호학의 어머니로 5월 12일은 국제 간호사의 날이에요!"),
        HistoryQuestionTemplate(2, 2, MathTopic.HISTORY_FIGURE, "귀가 들리지 않는 고통을 이겨내고 '운명 교향곡'과 '합창 교향곡'을 만든 음악가는?", "베토벤", listOf("모차르트", "쇼팽", "바흐"), "'악성(음악의 성인)'이라 불리는 독일의 위대한 작곡가예요!"),
        HistoryQuestionTemplate(2, 2, MathTopic.HISTORY_FIGURE, "어린 시절부터 천재적인 재능으로 '작은 별 변주곡' 등을 작곡한 오스트리아 음악가는?", "모차르트", listOf("베토벤", "비발디", "차이콥스키"), "5살 때부터 작곡을 시작한 '음악의 신동'이에요!"),
        HistoryQuestionTemplate(2, 2, MathTopic.HISTORY_FIGURE, "1919년 천안 아우내 장터에서 '대한 독립 만세'를 외치다 순국한 열사는?", "유관순 열사", listOf("윤봉길 의사", "안중근 의사", "신사임당"), "어린 나이에도 나라의 독립을 위해 끝까지 굴하지 않았어요!"),
        HistoryQuestionTemplate(2, 2, MathTopic.HISTORY_FIGURE, "1909년 하얼빈역에서 침략의 원흉 이토 히로부미를 처단한 독립운동가는?", "안중근 의사", listOf("김구 선생", "안창호 선생", "이봉창 의사"), "손도장(수인)과 '동양평화론'으로 유명한 위대한 의사예요!"),
        HistoryQuestionTemplate(2, 2, MathTopic.HISTORY_EVENT, "신라 선덕여왕 때 경주에 세운 동양에서 가장 오래된 천문대는?", "첨성대", listOf("석굴암", "다보탑", "황룡사"), "별과 하늘의 움직임을 관찰하던 돌탑 모양의 건축물이에요!"),
        HistoryQuestionTemplate(2, 2, MathTopic.HISTORY_EVENT, "경주 토함산에 화강암을 깎아 만든 신라 시대의 세계문화유산 석굴 사원은?", "석굴암", listOf("불국사", "첨성대", "경복궁"), "가운데에 온화한 본존불상이 모셔져 있는 뛰어난 건축물이에요!"),
        HistoryQuestionTemplate(2, 2, MathTopic.HISTORY_EVENT, "이순신 장군이 전쟁 중에 직접 기록하여 국보로 지정된 일기는?", "난중일기", listOf("징비록", "동의보감", "삼국유사"), "전쟁 상황과 장군님의 깊은 고민이 생생하게 담겨 있어요!"),

        // ===== 3학년 (16문제: 삼국·고려 위인 + 세계 과학·탐험 인물) =====
        HistoryQuestionTemplate(3, 3, MathTopic.HISTORY_FIGURE, "고구려의 영토를 만주 벌판까지 크게 넓힌 정복 군주는?", "광개토대왕", listOf("근초고왕", "진흥왕", "태조 왕건"), "아들 장수왕이 아버지의 업적을 기려 거대한 비석을 세웠어요!"),
        HistoryQuestionTemplate(3, 3, MathTopic.HISTORY_FIGURE, "고구려에 쳐들어온 수나라 대군을 '살수 대첩'에서 크게 물리친 장군은?", "을지문덕", listOf("연개소문", "강감찬", "김유신"), "수나라 장수 우중문에게 지혜로운 시(여수장우중문시)를 보냈어요!"),
        HistoryQuestionTemplate(3, 3, MathTopic.HISTORY_FIGURE, "신라의 화랑 출신으로 백제와 고구려를 물리치고 삼국 통일에 큰 공을 세운 장군은?", "김유신", listOf("계백", "장보고", "이순신"), "무열왕 김춘추와 힘을 합쳐 신라의 삼국 통일을 이끌었어요!"),
        HistoryQuestionTemplate(3, 3, MathTopic.HISTORY_FIGURE, "백제 말기 황산벌 전투에서 5천 결사대를 이끌고 끝까지 맞서 싸운 장군은?", "계백", listOf("김유신", "을지문덕", "최영"), "나라를 지키기 위해 끝까지 싸운 백제의 충신이에요!"),
        HistoryQuestionTemplate(3, 3, MathTopic.HISTORY_FIGURE, "통일 신라 시대 완도에 '청해진'을 세워 해적을 소탕하고 해상 무역을 이끈 인물은?", "장보고", listOf("원효", "왕건", "김정호"), "동아시아 바다를 주름잡아 '바다의 왕자(해상왕)'로 불렸어요!"),
        HistoryQuestionTemplate(3, 3, MathTopic.HISTORY_FIGURE, "후삼국 시대를 통일하고 '고려'를 건국한 첫 번째 임금은?", "태조 왕건", listOf("태조 이성계", "궁예", "견훤"), "개경(개성)을 도읍으로 삼고 고구려의 뒤를 이으려 했어요!"),
        HistoryQuestionTemplate(3, 3, MathTopic.HISTORY_FIGURE, "고려 시대에 거란의 3차 침입을 '귀주 대첩'으로 크게 물리친 명장은?", "강감찬", listOf("서희", "윤관", "최무선"), "서울 낙성대는 이 장군님이 태어날 때 별이 떨어졌다는 곳이에요!"),
        HistoryQuestionTemplate(3, 3, MathTopic.HISTORY_FIGURE, "고려 말 원나라에서 목화씨를 붓두껍에 숨겨 들여와 백성들의 겨울옷 문제를 해결한 인물은?", "문익점", listOf("최무선", "정몽주", "장영실"), "솜옷과 무명천이 널리 보급되어 백성들이 따뜻하게 겨울을 났어요!"),
        HistoryQuestionTemplate(3, 3, MathTopic.HISTORY_FIGURE, "고려 말 스스로 화약을 제조해 '화통도감'을 세우고 왜구를 물리친 과학자는?", "최무선", listOf("장영실", "이천", "정약용"), "진포 대첩에서 우리나라 최초로 화포를 사용해 대승을 거두었어요!"),
        HistoryQuestionTemplate(3, 3, MathTopic.HISTORY_FIGURE, "망원경으로 목성의 위성을 관측하고 '그래도 지구는 돈다'는 말로 유명한 이탈리아 과학자는?", "갈릴레오 갈릴레이", listOf("뉴턴", "아인슈타인", "코페르니쿠스"), "지동설을 지지하고 근대 과학의 기초를 다진 천문학자예요!"),
        HistoryQuestionTemplate(3, 3, MathTopic.HISTORY_FIGURE, "떨어지는 사과를 보고 '만유인력의 법칙'을 발견한 영국의 과학자는?", "아이작 뉴턴", listOf("갈릴레이", "에디슨", "다윈"), "물체의 운동 법칙과 빛의 스펙트럼도 밝혀냈어요!"),
        HistoryQuestionTemplate(3, 3, MathTopic.HISTORY_FIGURE, "'모나리자'와 '최후의 만찬'을 그렸으며 과학·해부학에도 능했던 르네상스 천재는?", "레오나르도 다빈치", listOf("미켈란젤로", "피카소", "반 고흐"), "하늘을 나는 기계 설계도까지 남긴 이탈리아의 만능 천재예요!"),
        HistoryQuestionTemplate(3, 3, MathTopic.HISTORY_FIGURE, "라듐과 폴로늄을 발견해 여성 최초로 노벨상을 2번(물리학·화학) 수상한 과학자는?", "마리 퀴리", listOf("나이팅게일", "로잘린드 프랭클린", "헬렌 켈러"), "방사능 연구에 평생을 바친 폴란드 출신 과학자예요!"),
        HistoryQuestionTemplate(3, 3, MathTopic.HISTORY_FIGURE, "1492년 대서양을 건너 아메리카 대륙에 도착한 이탈리아 출신 탐험가는?", "콜럼버스", listOf("마젤란", "마르코 폴로", "바스쿠 다 가마"), "인도로 가는 서쪽 항로를 찾다가 신대륙을 발견했어요!"),
        HistoryQuestionTemplate(3, 3, MathTopic.HISTORY_FIGURE, "아프리카 랑바레네에 병원을 세우고 평생 의료 봉사를 실천해 노벨 평화상을 받은 인물은?", "슈바이처", listOf("파스퇴르", "간디", "링컨"), "'생명 외경' 사상으로 유명한 독일 출신 의사·음악가예요!"),
        HistoryQuestionTemplate(3, 3, MathTopic.HISTORY_FIGURE, "신라의 승려로 해골물을 마시고 '모든 것은 마음먹기에 달렸다'는 깨달음을 얻은 인물은?", "원효 대사", listOf("의상 대사", "혜초", "지눌"), "어려운 불교를 일반 백성들도 쉽게 알도록 널리 전했어요!"),

        // ===== 4학년 (16문제: 조선 문화·위인 + 세계사 대표 인물) =====
        HistoryQuestionTemplate(4, 4, MathTopic.HISTORY_FIGURE, "1392년 위화도 회군 이후 고려를 무너뜨리고 조선을 건국한 첫 번째 임금은?", "태조 이성계", listOf("태종 이방원", "세종대왕", "정도전"), "한양(지금의 서울)으로 도읍을 옮겨 조선 500년의 시작을 열었어요!"),
        HistoryQuestionTemplate(4, 4, MathTopic.HISTORY_FIGURE, "거중기를 설계해 수원 화성을 쌓고 '목민심서'를 쓴 조선 후기 실학자는?", "정약용", listOf("박지원", "김정호", "허준"), "호는 '다산'으로, 백성을 사랑하는 실용적 학문을 집대성했어요!"),
        HistoryQuestionTemplate(4, 4, MathTopic.HISTORY_FIGURE, "'씨름', '서당' 등 조선 서민들의 일상을 생생하게 그린 조선 후기 풍속화가는?", "김홍도", listOf("안견", "정선", "김정희"), "호는 '단원'으로 신윤복과 함께 조선 후기 풍속화를 대표해요!"),
        HistoryQuestionTemplate(4, 4, MathTopic.HISTORY_FIGURE, "조선 시대에 평생 청렴하게 살며 세종대왕을 도운 대표적인 청백리 정승은?", "황희", listOf("이완용", "윤원형", "정도전"), "비 새는 초가집에 살면서도 나라와 백성을 먼저 생각했어요!"),
        HistoryQuestionTemplate(4, 4, MathTopic.HISTORY_FIGURE, "조선 정조 때 제주도에서 큰 흉년이 들자 전 재산을 털어 백성을 구한 여성 거상은?", "김만덕", listOf("신사임당", "허난설헌", "논개"), "정조 임금님이 그 선행을 기려 소원대로 금강산을 구경하게 해 주었어요!"),
        HistoryQuestionTemplate(4, 4, MathTopic.HISTORY_FIGURE, "미국의 제16대 대통령으로 노예 해방을 이끌고 '국민의, 국민에 의한, 국민을 위한 정치'를 연설한 인물은?", "에이브러햄 링컨", listOf("조지 워싱턴", "토머스 제퍼슨", "루스벨트"), "게티즈버그 연설로 민주주의의 정신을 전 세계에 알렸어요!"),
        HistoryQuestionTemplate(4, 4, MathTopic.HISTORY_FIGURE, "미국 독립전쟁을 승리로 이끌고 미국의 초대 대통령이 된 인물은?", "조지 워싱턴", listOf("링컨", "나폴레옹", "처칠"), "미국의 수도 '워싱턴 D.C.'가 바로 이 분의 이름에서 따왔어요!"),
        HistoryQuestionTemplate(4, 4, MathTopic.HISTORY_FIGURE, "프랑스 혁명 이후 유럽 대부분을 정복하고 '내 사전에 불가능은 없다'는 말로 유명한 황제는?", "나폴레옹", listOf("루이 14세", "알렉산드로스", "카이사르"), "알프스 산맥을 넘으며 유럽에 자유주의와 법전을 퍼뜨렸어요!"),
        HistoryQuestionTemplate(4, 4, MathTopic.HISTORY_FIGURE, "인도가 영국으로부터 독립하도록 '비폭력·불복종 운동'을 이끈 위대한 지도자는?", "마하트마 간디", listOf("넬슨 만델라", "마틴 루터 킹", "네루"), "소금 행진 등으로 폭력 없이 평화롭게 독립을 이끌었어요!"),
        HistoryQuestionTemplate(4, 4, MathTopic.HISTORY_FIGURE, "남아프리카공화국의 흑백 인종차별(아파르트헤이트)을 철폐하고 첫 흑인 대통령이 된 인물은?", "넬슨 만델라", listOf("간디", "마틴 루터 킹", "오바마"), "27년간 감옥에 갇혀 있으면서도 용서와 화해를 실천했어요!"),
        HistoryQuestionTemplate(4, 4, MathTopic.HISTORY_FIGURE, "'상대성 이론'을 발표해 현대 물리학의 혁명을 일으킨 천재 과학자는?", "알베르트 아인슈타인", listOf("뉴턴", "갈릴레이", "다윈"), "E=mc² 공식과 광전 효과로 노벨 물리학상을 받았어요!"),
        HistoryQuestionTemplate(4, 4, MathTopic.HISTORY_FIGURE, "미생물 연구를 통해 저온 살균법과 광견병 백신을 개발한 프랑스의 과학자는?", "루이 파스퇴르", listOf("플레밍", "제너", "다윈"), "우유를 안전하게 마실 수 있게 만든 살균법으로도 유명해요!"),
        HistoryQuestionTemplate(4, 4, MathTopic.HISTORY_FIGURE, "'로미오와 줄리엣', '햄릿' 등 불멸의 희곡을 남긴 영국의 대문호는?", "윌리엄 셰익스피어", listOf("안데르센", "톨스토이", "괴테"), "영국에서 '인도와도 바꾸지 않겠다'고 자부하는 위대한 극작가예요!"),
        HistoryQuestionTemplate(4, 4, MathTopic.HISTORY_FIGURE, "인왕제색도와 금강전도처럼 우리나라 실제 산천을 그린 '진경산수화'의 대가는?", "겸재 정선", listOf("김홍도", "신윤복", "장승업"), "중국 그림을 베끼지 않고 우리 땅의 아름다움을 직접 그렸어요!"),
        HistoryQuestionTemplate(4, 4, MathTopic.HISTORY_FIGURE, "조선 후기 '열하일기'와 '양반전', '허생전'을 써서 사회를 풍자한 실학자는?", "박지원", listOf("정약용", "이황", "이이"), "청나라를 다녀온 뒤 선진 문물을 받아들이자고 주장한 북학파예요!"),
        HistoryQuestionTemplate(4, 4, MathTopic.HISTORY_FIGURE, "인류 역사상 최초로 세계 일주 항해를 이끈 포르투갈 출신 탐험가는?", "마젤란", listOf("콜럼버스", "마르코 폴로", "아문센"), "지구가 둥글다는 사실을 실제 항해로 증명했어요!"),

        // ===== 5학년 (18문제: 초등 5학년 한국사 커리큘럼 - 고조선~조선 후기) =====
        HistoryQuestionTemplate(5, 5, MathTopic.HISTORY_EVENT, "고조선의 법인 '8조법'에서 사람을 죽인 자는 즉시 죽인다는 조항이 보여주는 가치는?", "생명 존중", listOf("신분 차별", "해상 무역", "농업 장려"), "고조선 사회가 사람의 생명과 노동력을 매우 중시했음을 알 수 있어요!"),
        HistoryQuestionTemplate(5, 5, MathTopic.HISTORY_EVENT, "고구려·백제·신라와 함께 한반도 남부에서 풍부한 철기 문화를 발전시킨 연맹 왕국은?", "가야", listOf("발해", "고조선", "탐라"), "김수로왕이 세운 금관가야 등 철제 갑옷과 투구가 뛰어났어요!"),
        HistoryQuestionTemplate(5, 5, MathTopic.HISTORY_FIGURE, "고구려가 멸망한 뒤 고구려 유민과 말갈족을 모아 '발해'를 세운 인물은?", "대조영", listOf("광개토대왕", "장수왕", "왕건"), "발해는 전성기에 '해동성국'이라 불리며 고구려를 계승했어요!"),
        HistoryQuestionTemplate(5, 5, MathTopic.HISTORY_EVENT, "고려 시대에 몽골의 침입을 부처의 힘으로 막아내기 위해 8만여 장의 나무판에 새긴 문화유산은?", "팔만대장경", listOf("직지심체요절", "훈민정음", "삼국사기"), "현재 경남 합천 해인사 장경판전에 완벽하게 보존되어 있어요!"),
        HistoryQuestionTemplate(5, 5, MathTopic.HISTORY_EVENT, "1377년 고려 청주 흥덕사에서 인쇄되어 세계에서 가장 오래된 현존 금속활자본으로 인정받은 책은?", "직지심체요절", listOf("팔만대장경", "조선왕조실록", "동의보감"), "구텐베르크의 금속활자보다 약 78년이나 앞선 우리 문화유산이에요!"),
        HistoryQuestionTemplate(5, 5, MathTopic.HISTORY_EVENT, "고려 시대에 비취색 바탕에 문양을 파내고 다른 흙을 채워 넣는 상감 기법으로 만든 도자기는?", "고려청자", listOf("조선백자", "분청사기", "빗살무늬토기"), "아름다운 비색(비취색)으로 중국 송나라에서도 극찬을 받았어요!"),
        HistoryQuestionTemplate(5, 5, MathTopic.HISTORY_EVENT, "고려 성종 때 거란의 1차 침입 당시 뛰어난 외교 담판으로 '강동 6주'를 얻어낸 인물은?", "서희", listOf("강감찬", "윤관", "최영"), "싸우지 않고 말로써 오히려 영토를 넓힌 위대한 외교관이에요!"),
        HistoryQuestionTemplate(5, 5, MathTopic.HISTORY_EVENT, "조선 세종 때 비가 내린 양을 정확하게 재기 위해 세계 최초로 만든 기상 관측 기구는?", "측우기", listOf("앙부일구", "혼천의", "자격루"), "농사에 꼭 필요한 강수량을 전국에서 과학적으로 측정했어요!"),
        HistoryQuestionTemplate(5, 5, MathTopic.HISTORY_EVENT, "조선 태조부터 철종까지 472년간의 역사를 날마다 기록해 유네스코 세계기록유산에 오른 책은?", "조선왕조실록", listOf("삼국사기", "고려사", "난중일기"), "임금조차 함부로 볼 수 없도록 사관들이 공정하게 기록했어요!"),
        HistoryQuestionTemplate(5, 5, MathTopic.HISTORY_EVENT, "1592년 일본이 조선을 침략해 7년간 이어진 전쟁으로, 이순신과 의병이 활약한 사건은?", "임진왜란", listOf("병자호란", "정묘호란", "병인양요"), "한산도 대첩·행주 대첩·진주 대첩 등 수많은 승리를 거두었어요!"),
        HistoryQuestionTemplate(5, 5, MathTopic.HISTORY_FIGURE, "임진왜란 때 행주산성에서 백성과 부녀자들까지 힘을 합쳐 일본군을 물리친 장군은?", "권율 장군", listOf("김시민 장군", "곽재우 장군", "신립 장군"), "행주치마에 돌을 날라 싸웠다는 이야기가 전해지는 '행주 대첩'이에요!"),
        HistoryQuestionTemplate(5, 5, MathTopic.HISTORY_EVENT, "조선 정조가 아버지 사도세자를 기리고 개혁 정치를 펼치기 위해 거중기를 써서 지은 성곽은?", "수원 화성", listOf("남한산성", "행주산성", "북한산성"), "정약용의 과학 기술이 집약된 유네스코 세계문화유산이에요!"),
        HistoryQuestionTemplate(5, 5, MathTopic.HISTORY_EVENT, "1636년 청나라가 침략하자 인조가 남한산성에서 항전하다 항복한 뼈아픈 사건은?", "병자호란", listOf("임진왜란", "신미양요", "갑신정변"), "삼전도에서 굴욕적인 화의를 맺은 뒤 북벌 운동이 일어났어요!"),
        HistoryQuestionTemplate(5, 5, MathTopic.HISTORY_EVENT, "조선 후기 고종을 대신해 정치를 하며 경복궁을 중건하고 서양과의 통상을 거부한 인물은?", "흥선대원군", listOf("김옥균", "전봉준", "최제우"), "전국 각지에 '척화비'를 세워 쇄국 정책을 펼쳤어요!"),
        HistoryQuestionTemplate(5, 5, MathTopic.HISTORY_EVENT, "1884년 김옥균 등 급진 개화파가 자주 독립과 근대 개혁을 위해 일으켰으나 3일 만에 끝난 사건은?", "갑신정변", listOf("임오군란", "동학농민운동", "을미사변"), "'3일 천하'로 끝났지만 우리나라 최초의 근대적 정치 개혁 시도예요!"),
        HistoryQuestionTemplate(5, 5, MathTopic.HISTORY_EVENT, "1894년 전봉준을 중심으로 탐관오리 처벌과 외세 배격을 외치며 농민들이 일으킨 운동은?", "동학농민운동", listOf("3·1 운동", "갑오개혁", "독립협회 운동"), "'사람이 곧 하늘이다(인내천)'라는 평등 사상을 바탕으로 일어났어요!"),
        HistoryQuestionTemplate(5, 5, MathTopic.HISTORY_EVENT, "조선 후기 백성들의 생활에 실제로 도움이 되는 학문을 연구하자고 등장한 학풍은?", "실학", listOf("성리학", "불교", "도교"), "이익·박지원·정약용 등이 토지 개혁과 상공업 발전을 주장했어요!"),
        HistoryQuestionTemplate(5, 5, MathTopic.HISTORY_EVENT, "1866년 프랑스군이 강화도를 침략했을 때 한성근·양헌수 부대가 물리친 사건은?", "병인양요", listOf("신미양요", "임진왜란", "강화도 조약"), "이때 프랑스군이 외규장각 의궤를 약탈해 갔다가 2011년에 돌아왔어요!"),

        // ===== 6학년 (18문제: 근현대사·독립운동·민주화 + 세계사 핵심) =====
        HistoryQuestionTemplate(6, 6, MathTopic.HISTORY_EVENT, "1897년 고종이 자주 독립 국가임을 선포하며 조선의 국호를 바꾼 이름은?", "대한제국", listOf("대한민국", "고려국", "신라국"), "고종은 황제에 오르고 '광무개혁'을 추진했어요!"),
        HistoryQuestionTemplate(6, 6, MathTopic.HISTORY_EVENT, "1905년 일본이 대한제국의 외교권을 강제로 빼앗기 위해 강압적으로 맺은 조약은?", "을사늑약", listOf("강화도 조약", "한일 병합 조약", "조미 수호 통상 조약"), "고종은 이 조약의 부당함을 알리기 위해 헤이그 특사를 파견했어요!"),
        HistoryQuestionTemplate(6, 6, MathTopic.HISTORY_EVENT, "1919년 3월 1일 민족대표 33인의 독립선언서 낭독으로 시작된 전국적 만세 운동은?", "3·1 운동", listOf("6·10 만세 운동", "광주 학생 항일 운동", "동학농민운동"), "이 운동을 계기로 상하이에 대한민국 임시정부가 수립되었어요!"),
        HistoryQuestionTemplate(6, 6, MathTopic.HISTORY_EVENT, "3·1 운동 직후인 1919년 4월 중국 상하이에 세워진 우리나라 최초의 민주 공화정 정부는?", "대한민국 임시정부", listOf("대한제국 정부", "조선 총독부", "신민회"), "오늘날 대한민국 헌법은 임시정부의 법통을 계승하고 있어요!"),
        HistoryQuestionTemplate(6, 6, MathTopic.HISTORY_FIGURE, "대한민국 임시정부를 이끌며 '백범일지'를 쓰고 광복 후 통일 정부 수립을 위해 노력한 지도자는?", "김구 선생", listOf("이승만", "박정희", "흥선대원군"), "'나의 소원'에서 높은 문화의 힘을 가진 나라를 꿈꾸었어요!"),
        HistoryQuestionTemplate(6, 6, MathTopic.HISTORY_FIGURE, "1932년 중국 상하이 훙커우 공원에서 일본군 수뇌부를 처단한 한인애국단 의사는?", "윤봉길 의사", listOf("안중근 의사", "이봉창 의사", "홍범도 장군"), "이 의거로 중국과 세계가 한국 독립운동을 적극 지원하게 되었어요!"),
        HistoryQuestionTemplate(6, 6, MathTopic.HISTORY_FIGURE, "1920년 만주 봉오동에서 독립군을 이끌고 일본 정규군을 크게 물리친 장군은?", "홍범도 장군", listOf("김좌진 장군", "지청천 장군", "신돌석 장군"), "'날으는 홍범도'라 불리며 봉오동 전투를 승리로 이끌었어요!"),
        HistoryQuestionTemplate(6, 6, MathTopic.HISTORY_FIGURE, "1920년 북로군정서군을 이끌고 일본군과 맞서 독립군 최대 승리인 '청산리 대첩'을 거둔 장군은?", "김좌진 장군", listOf("안중근 의사", "김구 선생", "이순신 장군"), "홍범도 장군 부대 등과 연합해 일본군 대부대를 격파했어요!"),
        HistoryQuestionTemplate(6, 6, MathTopic.HISTORY_EVENT, "1945년 8월 15일 우리나라가 35년간의 일제 강점기에서 벗어나 자유를 되찾은 날은?", "광복절", listOf("개천절", "제헌절", "삼일절"), "'빛을 되찾은 날'이라는 뜻으로 해마다 8월 15일에 기념해요!"),
        HistoryQuestionTemplate(6, 6, MathTopic.HISTORY_EVENT, "1960년 3·15 부정 선거에 맞서 학생과 시민들이 일어나 독재 정권을 무너뜨린 민주화 운동은?", "4·19 혁명", listOf("5·18 민주화 운동", "6월 민주 항쟁", "3·1 운동"), "국민의 힘으로 자유와 민주주의를 지켜낸 위대한 시민 혁명이에요!"),
        HistoryQuestionTemplate(6, 6, MathTopic.HISTORY_EVENT, "1980년 광주 시민들이 신군부의 비상계엄 확대에 맞서 민주주의를 지키려 싸운 사건은?", "5·18 민주화 운동", listOf("4·19 혁명", "6월 민주 항쟁", "부마 민주 항쟁"), "관련 기록물이 유네스코 세계기록유산에 등재되어 있어요!"),
        HistoryQuestionTemplate(6, 6, MathTopic.HISTORY_EVENT, "1987년 국민들이 대통령 직선제를 요구하며 전국에서 시위해 민주화를 이뤄낸 사건은?", "6월 민주 항쟁", listOf("4·19 혁명", "5·18 민주화 운동", "6·25 전쟁"), "이 항쟁의 결과로 국민이 직접 대통령을 뽑는 직선제가 부활했어요!"),
        HistoryQuestionTemplate(6, 6, MathTopic.HISTORY_EVENT, "14~16세기 이탈리아에서 시작되어 고대 그리스·로마 문화를 되살린 인간 중심의 문예 부흥 운동은?", "르네상스", listOf("산업 혁명", "종교 개혁", "신항로 개척"), "다빈치·미켈란젤로·라파엘로 등 위대한 예술가들이 활약했어요!"),
        HistoryQuestionTemplate(6, 6, MathTopic.HISTORY_EVENT, "18세기 영국에서 제임스 와트의 증기기관 개량으로 시작되어 공장제 기계 공업을 연 변화는?", "산업 혁명", listOf("프랑스 혁명", "르네상스", "시민 혁명"), "기차와 기선이 등장하며 인류의 생활 방식이 크게 바뀌었어요!"),
        HistoryQuestionTemplate(6, 6, MathTopic.HISTORY_EVENT, "1789년 '자유·평등·박애'를 외치며 바스티유 감옥을 습격하고 인권 선언을 발표한 사건은?", "프랑스 혁명", listOf("미국 독립 혁명", "산업 혁명", "명예 혁명"), "왕의 절대 권력을 무너뜨리고 현대 민주주의의 토대를 놓았어요!"),
        HistoryQuestionTemplate(6, 6, MathTopic.HISTORY_FIGURE, "'나에게는 꿈이 있습니다' 연설로 미국의 흑인 인권 운동을 이끌어 노벨 평화상을 받은 인물은?", "마틴 루터 킹", listOf("넬슨 만델라", "링컨", "간디"), "피부색이 아닌 인격으로 평가받는 세상을 꿈꾸며 비폭력 운동을 펼쳤어요!"),
        HistoryQuestionTemplate(6, 6, MathTopic.HISTORY_FIGURE, "제2차 세계대전 중 나치의 박해를 피해 숨어 지내며 쓴 일기로 전쟁의 참혹함을 알린 소녀는?", "안네 프랑크", listOf("헬렌 켈러", "잔 다르크", "마리 퀴리"), "'안네의 일기'는 전 세계에서 읽히는 평화의 메시지가 되었어요!"),
        HistoryQuestionTemplate(6, 6, MathTopic.HISTORY_EVENT, "1950년 6월 25일 북한의 남침으로 시작되어 3년간 이어져 남북 분단이 고착된 비극적인 전쟁은?", "6·25 전쟁", listOf("임진왜란", "청일 전쟁", "러일 전쟁"), "1953년 7월 27일 정전 협정으로 현재의 휴전선이 만들어졌어요!"),

        // ===== 1.5배 확장 추가 문제 (1~6학년 +48문제) =====
        // 1학년 추가 (+8)
        HistoryQuestionTemplate(1, 1, MathTopic.HISTORY_EVENT, "우리나라의 전통 발효 음식으로 배추와 무를 고춧가루 양념에 버무려 담그는 음식은?", "김치", listOf("초밥", "피자", "파스타"), "유네스코 인류무형문화유산으로 등재된 김장 문화예요!"),
        HistoryQuestionTemplate(1, 1, MathTopic.HISTORY_EVENT, "우리나라의 전통 가옥으로 바닥에 불을 때서 방을 따뜻하게 하는 난방 방식은?", "온돌", listOf("벽난로", "에어컨", "가스레인지"), "추운 겨울에도 방바닥을 뜨끈뜨끈하게 데워 주는 과학적인 난방이에요!"),
        HistoryQuestionTemplate(1, 1, MathTopic.HISTORY_EVENT, "우리나라의 국경일로 10월 9일에 한글의 우수성을 기리는 날은?", "한글날", listOf("어린이날", "식목일", "현충일"), "세종대왕이 훈민정음을 반포한 것을 기념하는 날이에요!"),
        HistoryQuestionTemplate(1, 1, MathTopic.HISTORY_EVENT, "우리나라 전통 놀이로 네 개의 나무 막대를 던져 도·개·걸·윷·모로 말을 옮기는 놀이는?", "윷놀이", listOf("체스", "장기", "볼링"), "설날에 온 가족이 둘러앉아 즐기는 신나는 민속놀이예요!"),
        HistoryQuestionTemplate(1, 1, MathTopic.HISTORY_FIGURE, "1천 원권 지폐에 그려져 있는 조선 시대의 훌륭한 성리학자는?", "퇴계 이황", listOf("율곡 이이", "정약용", "허준"), "안동 도산서원에서 많은 제자를 길러낸 위대한 학자예요!"),
        HistoryQuestionTemplate(1, 1, MathTopic.HISTORY_EVENT, "우리나라 서울의 상징이자 조선 시대 한양 도성의 남쪽 정문이었던 국보 1호는?", "숭례문(남대문)", listOf("흥인지문", "광화문", "독립문"), "서울 한복판에 우뚝 서 있는 우리나라의 대표적인 문화재예요!"),
        HistoryQuestionTemplate(1, 1, MathTopic.HISTORY_EVENT, "명절이나 마을 잔치에서 꽹과리·징·장구·북 네 가지 악기로 신나게 연주하는 음악은?", "사물놀이", listOf("오케스트라", "합창단", "재즈 밴드"), "천둥·바람·비·구름의 소리를 닮은 우리 전통 타악 연주예요!"),
        HistoryQuestionTemplate(1, 1, MathTopic.HISTORY_EVENT, "우리나라의 전통 무예이자 올림픽 정식 종목으로 흰 도복을 입고 겨루는 스포츠는?", "태권도", listOf("유도", "펜싱", "복싱"), "전 세계 어린이들이 배우는 대한민국의 대표 국기 스포츠예요!"),

        // 2학년 추가 (+8)
        HistoryQuestionTemplate(2, 2, MathTopic.HISTORY_FIGURE, "우리말과 한글을 지키고 연구하여 '한글'이라는 이름을 널리 퍼뜨린 국어학자는?", "주시경", listOf("장영실", "김정호", "최무선"), "일제 강점기에도 우리말 문법과 사전을 연구한 큰 스승이에요!"),
        HistoryQuestionTemplate(2, 2, MathTopic.HISTORY_FIGURE, "덴마크의 동화 작가로 '미운 오리 새끼', '인어공주', '성냥팔이 소녀'를 쓴 인물은?", "안데르센", listOf("셰익스피어", "그림 형제", "이솝"), "전 세계 어린이들에게 꿈과 감동을 선물한 동화의 아버지예요!"),
        HistoryQuestionTemplate(2, 2, MathTopic.HISTORY_FIGURE, "고대 그리스에서 '토끼와 거북이', '여우와 신포도' 등 교훈적인 우화를 남긴 인물은?", "이솝", listOf("소크라테스", "아르키메데스", "호메로스"), "동물을 주인공으로 지혜로운 교훈을 담은 '이솝 우화'의 주인공이에요!"),
        HistoryQuestionTemplate(2, 2, MathTopic.HISTORY_FIGURE, "인류 최초로 달 표면에 발을 내디뎌 '한 인간에게는 작은 한 걸음'이라 말한 우주비행사는?", "닐 암스트롱", listOf("유리 가가린", "에디슨", "라이트 형제"), "1969년 아폴로 11호를 타고 달에 착륙했어요!"),
        HistoryQuestionTemplate(2, 2, MathTopic.HISTORY_FIGURE, "목욕탕에서 물이 넘치는 것을 보고 '유레카!'를 외친 고대 그리스의 수학자·과학자는?", "아르키메데스", listOf("피타고라스", "뉴턴", "갈릴레이"), "부력의 원리와 지레의 원리를 발견한 천재 과학자예요!"),
        HistoryQuestionTemplate(2, 2, MathTopic.HISTORY_EVENT, "경주 불국사 앞뜰에 나란히 서 있는 두 개의 유명한 신라 석탑은?", "석가탑과 다보탑", listOf("첨성대와 석굴암", "미륵사지 석탑과 경천사탑", "에밀레종과 광개토대왕릉비"), "10원짜리 동전에도 새겨져 있는 다보탑과 단정한 석가탑이에요!"),
        HistoryQuestionTemplate(2, 2, MathTopic.HISTORY_FIGURE, "'별이 빛나는 밤'과 '해바라기' 등 강렬한 붓터치로 유명한 네덜란드 화가는?", "빈센트 반 고흐", listOf("레오나르도 다빈치", "피카소", "모네"), "노란 해바라기와 밤하늘 별빛을 사랑한 위대한 화가예요!"),
        HistoryQuestionTemplate(2, 2, MathTopic.HISTORY_FIGURE, "전화를 발명하여 멀리 떨어진 사람과 목소리로 대화할 수 있게 만든 발명가는?", "알렉산더 그레이엄 벨", listOf("에디슨", "노벨", "구텐베르크"), "최초로 전화를 통해 조수 왓슨을 불러 통화에 성공했어요!"),

        // 3학년 추가 (+8)
        HistoryQuestionTemplate(3, 3, MathTopic.HISTORY_FIGURE, "백제의 전성기를 이끌며 일본과 중국까지 활발히 교류한 위대한 임금은?", "근초고왕", listOf("의자왕", "진흥왕", "장수왕"), "4세기 백제의 영토를 크게 넓히고 '칠지도'를 일본에 전해 주었어요!"),
        HistoryQuestionTemplate(3, 3, MathTopic.HISTORY_FIGURE, "신라의 화랑도를 국가 조직으로 정비하고 한강 유역을 차지한 임금은?", "진흥왕", listOf("선덕여왕", "문무왕", "박혁거세"), "영토를 넓힌 뒤 북한산 순수비 등 네 개의 순수비를 세웠어요!"),
        HistoryQuestionTemplate(3, 3, MathTopic.HISTORY_FIGURE, "고구려를 세운 시조로 활을 매우 잘 쏘아 이름이 '활 잘 쏘는 사람'을 뜻하는 인물은?", "주몽(동명성왕)", listOf("온조", "박혁거세", "김수로"), "부여에서 내려와 졸본에 고구려를 건국했어요!"),
        HistoryQuestionTemplate(3, 3, MathTopic.HISTORY_FIGURE, "신라 말기 당나라에서 유학하고 돌아와 뛰어난 문장력을 뽐낸 대학자는?", "최치원", listOf("원효", "김유신", "장보고"), "12살에 유학을 떠나 당나라 과거에 급제한 천재 학자예요!"),
        HistoryQuestionTemplate(3, 3, MathTopic.HISTORY_FIGURE, "다이너마이트를 발명하고 그 재산으로 인류에 공헌한 이들에게 주는 상을 만든 스웨덴 과학자는?", "알프레드 노벨", listOf("에디슨", "뉴턴", "파스퇴르"), "매년 물리·화학·생리의학·문학·평화·경제학 분야의 노벨상이 수여돼요!"),
        HistoryQuestionTemplate(3, 3, MathTopic.HISTORY_FIGURE, "영국의 생물학자로 갈라파고스 제도를 탐사하고 '종의 기원'을 발표해 진화론을 세운 인물은?", "찰스 다윈", listOf("멘델", "파스퇴르", "뉴턴"), "자연선택을 통해 생물이 환경에 맞게 진화한다는 이론을 발표했어요!"),
        HistoryQuestionTemplate(3, 3, MathTopic.HISTORY_FIGURE, "인류 최초로 남극점에 도달한 노르웨이의 극지 탐험가는?", "로알 아문센", listOf("콜럼버스", "마젤란", "마르코 폴로"), "치밀한 준비와 썰매개를 활용해 1911년 남극점 정복에 성공했어요!"),
        HistoryQuestionTemplate(3, 3, MathTopic.HISTORY_FIGURE, "독일에서 금속활자 인쇄술을 개발해 유럽에 책과 지식을 널리 퍼뜨린 인물은?", "구텐베르크", listOf("다빈치", "갈릴레이", "코페르니쿠스"), "대량 인쇄의 시대를 열어 르네상스와 종교 개혁을 앞당겼어요!"),

        // 4학년 추가 (+8)
        HistoryQuestionTemplate(4, 4, MathTopic.HISTORY_FIGURE, "조선 후기 '미인도', '단오풍정' 등 양반과 여인들의 생활을 섬세하게 그린 풍속화가는?", "신윤복", listOf("김홍도", "정선", "김정희"), "호는 '혜원'으로 화려한 색채와 세련된 선이 특징이에요!"),
        HistoryQuestionTemplate(4, 4, MathTopic.HISTORY_FIGURE, "조선 후기 독창적인 글씨체 '추사체'를 완성하고 '세한도'를 그린 서예가·금석학자는?", "김정희", listOf("한석봉", "안평대군", "김홍도"), "제주도 유배 시절에 제자의 의리에 감동해 '세한도'를 그려 주었어요!"),
        HistoryQuestionTemplate(4, 4, MathTopic.HISTORY_FIGURE, "조선 세종 때 4군 6진을 개척해 오늘날 압록강·두만강 국경선을 확정한 장군은?", "최윤덕·김종서", listOf("이순신·권율", "강감찬·서희", "을지문덕·연개소문"), "북방 여진족을 몰아내고 우리나라 북쪽 영토를 넓혔어요!"),
        HistoryQuestionTemplate(4, 4, MathTopic.HISTORY_FIGURE, "임진왜란 때 진주성에서 적은 군사로 일본군 대군을 물리친 '진주 대첩'의 명장은?", "김시민 장군", listOf("권율 장군", "신립 장군", "최영 장군"), "한산도 대첩·행주 대첩과 함께 임진왜란 3대 대첩으로 꼽혀요!"),
        HistoryQuestionTemplate(4, 4, MathTopic.HISTORY_FIGURE, "영국의 세균학자로 푸른곰팡이에서 세계 최초의 항생제 '페니실린'을 발견한 인물은?", "알렉산더 플레밍", listOf("파스퇴르", "제너", "다윈"), "세균 감염으로 죽어가던 수많은 생명을 구한 기적의 약을 발견했어요!"),
        HistoryQuestionTemplate(4, 4, MathTopic.HISTORY_FIGURE, "프랑스의 소녀 영웅으로 백년전쟁에서 오를레앙을 구하고 나라를 지킨 인물은?", "잔 다르크", listOf("나이팅게일", "마리 퀴리", "클레오파트라"), "17세의 나이에 깃발을 들고 프랑스군에 용기를 불어넣었어요!"),
        HistoryQuestionTemplate(4, 4, MathTopic.HISTORY_FIGURE, "인도 콜카타에서 평생 가난하고 병든 이들을 돌보아 노벨 평화상을 받은 수녀님은?", "마더 테레사", listOf("나이팅게일", "헬렌 켈러", "안네 프랑크"), "'빈민가의 성녀'로 불리며 사랑과 봉사를 실천했어요!"),
        HistoryQuestionTemplate(4, 4, MathTopic.HISTORY_FIGURE, "이탈리아의 상인으로 원나라(중국)를 여행하고 돌아와 '동방견문록'을 남긴 인물은?", "마르코 폴로", listOf("콜럼버스", "마젤란", "바스쿠 다 가마"), "유럽 사람들에게 동양의 발전된 문물을 처음 소개했어요!"),

        // 5학년 추가 (+8)
        HistoryQuestionTemplate(5, 5, MathTopic.HISTORY_EVENT, "고려 시대에 김부식이 왕명을 받아 편찬한 우리나라 현존 최고(最古)의 정사 역사책은?", "삼국사기", listOf("삼국유사", "조선왕조실록", "고려사"), "고구려·백제·신라의 역사를 유교적 합리주의 관점으로 기록했어요!"),
        HistoryQuestionTemplate(5, 5, MathTopic.HISTORY_EVENT, "고려 후기 일연 스님이 단군 신화와 향가 등 다양한 설화를 담아 쓴 역사책은?", "삼국유사", listOf("삼국사기", "동국통감", "경국대전"), "우리 민족의 시조인 단군 이야기를 전해 준 소중한 기록이에요!"),
        HistoryQuestionTemplate(5, 5, MathTopic.HISTORY_EVENT, "조선 성종 때 완성되어 조선 500년 통치의 기본 틀이 된 최고 법전은?", "경국대전", listOf("8조법", "대전회통", "훈민정음"), "세조 때 편찬을 시작해 성종 때 반포된 조선의 헌법 같은 법전이에요!"),
        HistoryQuestionTemplate(5, 5, MathTopic.HISTORY_FIGURE, "조선 숙종 때 일본으로 건너가 울릉도와 독도가 조선 땅임을 확인받고 돌아온 어부는?", "안용복", listOf("장보고", "이사부", "김정호"), "조선의 바다와 독도를 지킨 용감한 민간 외교가예요!"),
        HistoryQuestionTemplate(5, 5, MathTopic.HISTORY_EVENT, "신라 지증왕 때 이사부 장군이 나무 사자를 앞세워 우산국(울릉도·독도)을 복속시킨 시대는?", "삼국 시대(신라)", listOf("고조선 시대", "고려 시대", "조선 시대"), "삼국사기에 기록된 512년 신라의 우산국 복속 사건이에요!"),
        HistoryQuestionTemplate(5, 5, MathTopic.HISTORY_EVENT, "1876년 일본의 운요호 사건을 계기로 조선이 외국과 맺은 최초의 근대적 불평등 조약은?", "강화도 조약", listOf("을사늑약", "조미 수호 통상 조약", "한일 병합 조약"), "부산·원산·인천 3개 항구를 개항하게 된 조약이에요!"),
        HistoryQuestionTemplate(5, 5, MathTopic.HISTORY_FIGURE, "임진왜란 때 붉은 옷을 입고 의병을 일으켜 '홍의장군'이라 불리며 크게 활약한 의병장은?", "곽재우 장군", listOf("권율 장군", "이순신 장군", "유성룡"), "경남 의령에서 최초로 의병을 일으켜 일본군을 물리쳤어요!"),
        HistoryQuestionTemplate(5, 5, MathTopic.HISTORY_EVENT, "고려 시대에 몽골 침입에 맞서 수도를 강화도로 옮기고 끝까지 항전한 특수 부대는?", "삼별초", listOf("화랑도", "별무반", "훈련도감"), "강화도→진도→제주도로 옮겨 가며 자주정신을 지켜냈어요!"),

        // 6학년 추가 (+8)
        HistoryQuestionTemplate(6, 6, MathTopic.HISTORY_FIGURE, "1896년 독립신문을 창간하고 독립문을 세워 민중 계몽에 앞장선 독립협회 지도자는?", "서재필", listOf("김옥균", "전봉준", "흥선대원군"), "순한글과 영문으로 된 우리나라 최초의 민간 신문을 만들었어요!"),
        HistoryQuestionTemplate(6, 6, MathTopic.HISTORY_FIGURE, "일제 강점기 '민족의 실력을 기르자'며 신민회와 흥사단을 세운 독립운동가는?", "도산 안창호", listOf("윤봉길", "홍범도", "김좌진"), "무실역행(참되고 힘써 행함)을 강조하며 교육과 산업을 이끌었어요!"),
        HistoryQuestionTemplate(6, 6, MathTopic.HISTORY_EVENT, "1929년 광주에서 한국 학생과 일본 학생의 충돌을 계기로 전국으로 퍼진 항일 학생 운동은?", "광주 학생 항일 운동", listOf("3·1 운동", "6·10 만세 운동", "4·19 혁명"), "3·1 운동 이후 일제 강점기 최대 규모의 민족 독립운동이에요!"),
        HistoryQuestionTemplate(6, 6, MathTopic.HISTORY_EVENT, "1948년 7월 17일 대한민국 최초의 헌법이 제정·공포된 것을 기념하는 국경일은?", "제헌절", listOf("광복절", "개천절", "삼일절"), "민주 공화국 대한민국의 기본 법인 헌법이 탄생한 날이에요!"),
        HistoryQuestionTemplate(6, 6, MathTopic.HISTORY_EVENT, "1988년 대한민국 서울에서 열려 냉전 시대 동서 진영이 함께 참여한 세계인의 스포츠 축제는?", "서울 올림픽", listOf("평창 동계올림픽", "한일 월드컵", "부산 아시안게임"), "'손에 손잡고' 주제가와 호돌이 마스코트로 세계에 한국을 알렸어요!"),
        HistoryQuestionTemplate(6, 6, MathTopic.HISTORY_EVENT, "1945년 제2차 세계대전이 끝난 뒤 세계 평화와 국제 협력을 위해 창설된 국제기구는?", "국제 연합(UN)", listOf("유럽 연합(EU)", "아세안(ASEAN)", "국제 올림픽 위원회(IOC)"), "전쟁을 막고 인권과 평화를 지키기 위해 전 세계 나라가 모였어요!"),
        HistoryQuestionTemplate(6, 6, MathTopic.HISTORY_EVENT, "1989년 동독과 서독을 가로막던 장벽이 무너지며 냉전 종식과 독일 통일의 상징이 된 사건은?", "베를린 장벽 붕괴", listOf("프랑스 혁명", "산업 혁명", "미국 독립 혁명"), "28년간 갈라져 있던 독일 시민들이 평화롭게 하나가 되었어요!"),
        HistoryQuestionTemplate(6, 6, MathTopic.HISTORY_FIGURE, "대한민국 최초의 여성 비행사이자 독립운동가로 하늘을 날며 독립을 꿈꾼 인물은?", "권기옥", listOf("유관순", "신사임당", "김만덕"), "대한민국 임시정부의 지원으로 비행학교를 졸업해 독립군에 힘썼어요!"),

        // 역사·인물 추가 확충 (+24)
        HistoryQuestionTemplate(1, 1, MathTopic.HISTORY_FIGURE, "우리나라 최초의 국가인 고조선을 세운 건국 시조는 누구일까요?", "단군왕검", listOf("주몽", "왕건", "이성계"), "널리 인간을 이롭게 한다는 '홍익인간'의 이념으로 나라를 세웠어요!"),
        HistoryQuestionTemplate(1, 1, MathTopic.HISTORY_EVENT, "조선 시대 왕이 살며 나라를 다스리던 서울의 대표적인 궁궐은?", "경복궁", listOf("불국사", "첨성대", "수원 화성"), "광화문을 지나 들어가면 웅장한 근정전이 있어요!"),
        HistoryQuestionTemplate(1, 1, MathTopic.HISTORY_FIGURE, "임진왜란 때 거북선과 학익진 전법으로 우리나라 바다를 지킨 장군은?", "이순신", listOf("강감찬", "김유신", "을지문덕"), "한산도 대첩과 명량 해전에서 기적 같은 승리를 거두셨어요!"),
        HistoryQuestionTemplate(1, 1, MathTopic.HISTORY_EVENT, "우리나라 옛날 왕들이 살던 곳으로 지붕에 기와를 얹어 지은 전통 집은?", "한옥(기와집)", listOf("이글루", "게르", "피라미드"), "여름에는 시원한 대청마루, 겨울에는 따뜻한 온돌이 있어요!"),

        HistoryQuestionTemplate(2, 2, MathTopic.HISTORY_FIGURE, "세종대왕 때 해시계 '앙부일구'와 물시계 '자격루'를 발명한 천재 과학자는?", "장영실", listOf("허준", "김정호", "정약용"), "노비 신분이었지만 뛰어난 재능을 인정받아 훌륭한 발명품을 많이 남겼어요!"),
        HistoryQuestionTemplate(2, 2, MathTopic.HISTORY_FIGURE, "어린이날을 만들고 어린이 잡지 '어린이'를 펴낸 어린이 사랑 운동가는?", "방정환", listOf("안중근", "김구", "윤봉길"), "'어린이'라는 높임말을 널리 퍼뜨리신 소파 방정환 선생님이에요!"),
        HistoryQuestionTemplate(2, 2, MathTopic.HISTORY_FIGURE, "전구와 축음기 등 1,000개가 넘는 발명품을 남긴 '발명왕'은?", "토머스 에디슨", listOf("아이작 뉴턴", "갈릴레이", "라이트 형제"), "'천재는 1%의 영감과 99%의 노력'이라는 명언을 남겼어요!"),
        HistoryQuestionTemplate(2, 2, MathTopic.HISTORY_EVENT, "신라 시대 경주에 세워져 밤하늘의 별을 관찰하던 동양에서 가장 오래된 천문대는?", "첨성대", listOf("다보탑", "석굴암", "미륵사지 석탑"), "선덕여왕 때 돌을 정교하게 쌓아 만든 아름다운 천문대예요!"),

        HistoryQuestionTemplate(3, 3, MathTopic.HISTORY_FIGURE, "고구려를 세운 건국 시조로 활을 아주 잘 쏘았던 인물은?", "주몽(동명성왕)", listOf("온조", "박혁거세", "김수로"), "부여에서 내려와 졸본에 고구려를 세웠어요!"),
        HistoryQuestionTemplate(3, 3, MathTopic.HISTORY_FIGURE, "고려 시대 거란의 침략을 귀주 대첩에서 크게 물리친 명장은?", "강감찬", listOf("이순신", "계백", "장보고"), "흥화진과 귀주에서 지혜로운 전술로 나라를 지켰어요!"),
        HistoryQuestionTemplate(3, 3, MathTopic.HISTORY_FIGURE, "세계 최초로 동력 비행기를 만들어 하늘을 나는 꿈을 이룬 미국의 형제는?", "라이트 형제", listOf("에디슨", "벨", "포드"), "1903년 키티호크 언덕에서 인류 최초의 동력 비행에 성공했어요!"),
        HistoryQuestionTemplate(3, 3, MathTopic.HISTORY_EVENT, "신라의 승려 혜초가 인도와 중앙아시아를 여행하고 남긴 귀중한 여행기는?", "왕오천축국전", listOf("삼국사기", "삼국유사", "동의보감"), "8세기 서역과 인도의 모습을 생생하게 기록한 세계적 자료예요!"),

        HistoryQuestionTemplate(4, 4, MathTopic.HISTORY_FIGURE, "조선 시대 수원 화성을 설계하고 무거운 돌을 들어 올리는 '거중기'를 만든 실학자는?", "정약용(다산)", listOf("김홍도", "이황", "이이"), "목민심서 등 500여 권의 책을 남긴 조선 후기 대표 실학자예요!"),
        HistoryQuestionTemplate(4, 4, MathTopic.HISTORY_FIGURE, "평생 전국을 직접 걸어 다니며 정밀한 우리나라 지도 '대동여지도'를 만든 지리학자는?", "김정호", listOf("장영실", "허준", "박지원"), "10리마다 눈금을 표시해 거리까지 알 수 있는 목판 지도를 만들었어요!"),
        HistoryQuestionTemplate(4, 4, MathTopic.HISTORY_FIGURE, "방사성 원소 라듐과 폴로늄을 발견해 여성 최초로 노벨상을 두 번 받은 과학자는?", "마리 퀴리", listOf("나이팅게일", "헬렌 켈러", "잔 다르크"), "물리학상과 화학상을 모두 받은 위대한 과학자예요!"),
        HistoryQuestionTemplate(4, 4, MathTopic.HISTORY_EVENT, "1377년 고려 청주 흥덕사에서 인쇄되어 세계에서 가장 오래된 금속활자본으로 인정받은 책은?", "직지심체요절(직지)", listOf("팔만대장경", "훈민정음", "조선왕조실록"), "구텐베르크의 금속활자보다 약 70년 앞서 만들어진 자랑스러운 문화유산이에요!"),

        HistoryQuestionTemplate(5, 5, MathTopic.HISTORY_EVENT, "고구려 멸망 후 대조영이 고구려 유민과 말갈족을 이끌고 만주에 세워 '해동성국'이라 불린 나라는?", "발해", listOf("후백제", "태봉", "가야"), "남쪽의 통일신라와 함께 '남북국 시대'를 이루었어요!"),
        HistoryQuestionTemplate(5, 5, MathTopic.HISTORY_EVENT, "조선 태조부터 철종까지 472년간의 역사를 매일 빠짐없이 기록해 유네스코 세계기록유산에 오른 책은?", "조선왕조실록", listOf("삼국사기", "고려사", "난중일기"), "임금도 함부로 볼 수 없게 해 공정성과 객관성을 지켰어요!"),
        HistoryQuestionTemplate(5, 5, MathTopic.HISTORY_FIGURE, "조선 후기 상업과 기술 발전을 강조하며 '열하일기'와 '허생전'을 쓴 북학파 실학자는?", "박지원(연암)", listOf("정철", "윤선도", "허균"), "청나라의 선진 문물을 배우자고 주장하며 양반 사회의 모순을 풍자했어요!"),
        HistoryQuestionTemplate(5, 5, MathTopic.HISTORY_EVENT, "1894년 전봉준을 중심으로 탐관오리의 횡포와 외세 침략에 맞서 일어난 농민 운동은?", "동학 농민 운동", listOf("임오군란", "갑신정변", "을미사변"), "사람이 곧 하늘이라는 평등 정신을 외친 반봉건·반외세 운동이에요!"),

        HistoryQuestionTemplate(6, 6, MathTopic.HISTORY_FIGURE, "1919년 대한민국 임시정부를 이끌며 '나의 소원'에서 높은 문화의 힘을 강조한 독립운동가는?", "백범 김구", listOf("흥선대원군", "이완용", "김옥균"), "평생을 조국의 완전한 자주독립과 통일을 위해 바치셨어요!"),
        HistoryQuestionTemplate(6, 6, MathTopic.HISTORY_EVENT, "1960년 3·15 부정선거에 항의해 학생과 시민이 일어나 민주주의를 지켜 낸 혁명은?", "4·19 혁명", listOf("3·1 운동", "광복절", "제헌절"), "국민의 힘으로 독재 정권을 무너뜨린 자랑스러운 민주화 역사예요!"),
        HistoryQuestionTemplate(6, 6, MathTopic.HISTORY_EVENT, "1987년 대통령을 국민이 직접 뽑는 직선제 개헌을 이끌어 낸 전국적 민주화 운동은?", "6월 민주 항쟁", listOf("갑오개혁", "을사늑약", "동학 운동"), "오늘날 우리가 직접 대통령을 뽑을 수 있게 된 결정적 계기예요!"),
        HistoryQuestionTemplate(6, 6, MathTopic.HISTORY_EVENT, "18세기 영국에서 증기 기관 발명과 공장제 기계 공업으로 인류 생활을 크게 바꾼 사건은?", "산업 혁명", listOf("십자군 전쟁", "르네상스", "지리상의 발견"), "기차·증기선·대량 생산이 시작되며 현대 산업 사회로 나아갔어요!")
    )

    private val byGrade: Map<Int, List<HistoryQuestionTemplate>> = (1..6).associateWith { g ->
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
