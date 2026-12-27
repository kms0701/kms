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
    // 전체 96개국 고난도 확장 + 국기만 표시(틀리면 힌트에서 나라 이름 공개)
    // 1~2학년(중상급 입문): 대도시와 헷갈리는 수도 / 3~4학년(상급): 발트·발칸·캅카스·중앙아시아·중동
    // 5학년(고급): 동남아·남아시아·오세아니아·중남미 / 6학년(최고급): 아프리카 전역 심화
    private val questionBank: List<CapitalQuestionTemplate> = listOf(
        // ===== 1~2학년 (14개국: 중상급 입문 - 대도시와 헷갈리는 함정 수도) =====
        CapitalQuestionTemplate(1, 2, "🇨🇦", "캐나다", "오타와", listOf("토론토", "밴쿠버", "몬트리올"), "토론토나 밴쿠버가 아니라 온타리오주에 있는 도시예요!"),
        CapitalQuestionTemplate(1, 2, "🇦🇺", "호주", "캔버라", listOf("시드니", "멜버른", "브리즈번"), "시드니와 멜버른 사이에 계획도시로 만든 수도예요!"),
        CapitalQuestionTemplate(1, 2, "🇧🇷", "브라질", "브라질리아", listOf("리우데자네이루", "상파울루", "살바도르"), "비행기 모양으로 설계된 남미 최대 나라의 계획 수도예요!"),
        CapitalQuestionTemplate(1, 2, "🇨🇭", "스위스", "베른", listOf("취리히", "제네바", "루체른"), "취리히나 제네바가 아니라 '곰'을 뜻하는 이름의 연방 수도예요!"),
        CapitalQuestionTemplate(1, 2, "🇹🇷", "튀르키예", "앙카라", listOf("이스탄불", "이즈미르", "안탈리아"), "이스탄불보다 내륙 중앙에 위치한 튀르키예의 수도예요!"),
        CapitalQuestionTemplate(1, 2, "🇳🇿", "뉴질랜드", "웰링턴", listOf("오클랜드", "크라이스트처치", "퀸스타운"), "오클랜드가 아니라 북섬 남쪽 끝에 있는 바람의 도시예요!"),
        CapitalQuestionTemplate(1, 2, "🇲🇦", "모로코", "라바트", listOf("카사블랑카", "마라케시", "페스"), "카사블랑카나 마라케시가 아니라 대서양 연안의 행정 수도예요!"),
        CapitalQuestionTemplate(1, 2, "🇵🇰", "파키스탄", "이슬라마바드", listOf("카라치", "라호르", "페샤와르"), "항구 도시 카라치에서 북부로 옮겨 만든 계획 수도예요!"),
        CapitalQuestionTemplate(1, 2, "🇿🇦", "남아공(행정수도)", "프리토리아", listOf("요하네스버그", "케이프타운", "더반"), "요하네스버그 북쪽에 있으며 보라색 자카란다 꽃으로 유명해요!"),
        CapitalQuestionTemplate(1, 2, "🇳🇬", "나이지리아", "아부자", listOf("라고스", "카노", "이바단"), "대도시 라고스에서 내륙 중앙으로 옮긴 계획 수도예요!"),
        CapitalQuestionTemplate(1, 2, "🇲🇲", "미얀마", "네피도", listOf("양곤", "만달레이", "바간"), "옛 수도 양곤에서 북쪽으로 새로 옮긴 미얀마의 계획 수도예요!"),
        CapitalQuestionTemplate(1, 2, "🇰🇿", "카자흐스탄", "아스타나", listOf("알마티", "쉼켄트", "카라간다"), "옛 수도 알마티에서 북쪽으로 옮긴 중앙아시아 계획 수도예요!"),
        CapitalQuestionTemplate(1, 2, "🇮🇳", "인도", "뉴델리", listOf("뭄바이", "콜카타", "벵갈루루"), "뭄바이가 아니라 타지마할과 가까운 인도 북부의 수도예요!"),
        CapitalQuestionTemplate(1, 2, "🇻🇳", "베트남", "하노이", listOf("호찌민", "다낭", "나트랑"), "호찌민이 아니라 베트남 북부 홍강 유역에 있는 수도예요!"),

        // ===== 3학년 (18개국: 상급 - 발트3국·중부유럽·지중해·유럽 소국 수도) =====
        CapitalQuestionTemplate(3, 3, "🇭🇷", "크로아티아", "자그레브", listOf("두브로브니크", "스플리트", "자다르"), "두브로브니크가 아니라 내륙 북부에 있는 수도예요!"),
        CapitalQuestionTemplate(3, 3, "🇸🇰", "슬로바키아", "브라티슬라바", listOf("코시체", "질리나", "니트라"), "오스트리아 빈 바로 동쪽 다뉴브강 변에 있는 수도예요!"),
        CapitalQuestionTemplate(3, 3, "🇸🇮", "슬로베니아", "류블랴나", listOf("마리보르", "블레드", "피란"), "용의 다리가 유명하며 알프스 남쪽에 있는 수도예요!"),
        CapitalQuestionTemplate(3, 3, "🇮🇸", "아이슬란드", "레이캬비크", listOf("아쿠레이리", "케플라비크", "비크"), "세계에서 가장 북쪽에 위치한 수도이자 오로라 명소예요!"),
        CapitalQuestionTemplate(3, 3, "🇪🇪", "에스토니아", "탈린", listOf("타르투", "나르바", "파르누"), "발트 3국 중 가장 북쪽 나라의 중세 성벽 도시예요!"),
        CapitalQuestionTemplate(3, 3, "🇱🇻", "라트비아", "리가", listOf("다우가프필스", "리예파야", "유르말라"), "발트 3국 가운데 나라의 아르누보 건축으로 유명한 수도예요!"),
        CapitalQuestionTemplate(3, 3, "🇱🇹", "리투아니아", "빌뉴스", listOf("카우나스", "클라이페다", "샤울랴이"), "발트 3국 중 가장 남쪽 나라의 바로크 양식 수도예요!"),
        CapitalQuestionTemplate(3, 3, "🇲🇹", "몰타", "발레타", listOf("슬리에마", "임디나", "비르구"), "지중해 한가운데 작은 섬나라의 황금빛 성채 수도예요!"),
        CapitalQuestionTemplate(3, 3, "🇨🇾", "키프로스", "니코시아", listOf("리마솔", "라르나카", "파포스"), "지중해 동쪽 섬나라로 세계에서 유일한 분단 수도예요!"),
        CapitalQuestionTemplate(3, 3, "🇱🇮", "리히텐슈타인", "파두츠", listOf("샨", "발처스", "트리젠"), "스위스와 오스트리아 사이 알프스 작은 공국의 수도예요!"),
        CapitalQuestionTemplate(3, 3, "🇦🇩", "안도라", "안도라라베야", listOf("에스칼데스", "엔캄프", "라막사나"), "프랑스와 스페인 사이 피레네 산맥에 있는 유럽 최고 고도 수도예요!"),
        CapitalQuestionTemplate(3, 3, "🇵🇹", "포르투갈", "리스본", listOf("포르투", "파루", "코임브라"), "노란 트램과 에그타르트로 유명한 대서양 연안 수도예요!"),
        CapitalQuestionTemplate(3, 3, "🇧🇪", "벨기에", "브뤼셀", listOf("안트베르펜", "브뤼허", "겐트"), "오줌싸개 동상과 유럽연합(EU) 본부가 있는 도시예요!"),
        CapitalQuestionTemplate(3, 3, "🇮🇪", "아일랜드", "더블린", listOf("코크", "골웨이", "벨파스트"), "초록빛 섬나라 아일랜드 동쪽 해안에 있는 수도예요!"),
        CapitalQuestionTemplate(3, 3, "🇨🇿", "체코", "프라하", listOf("브르노", "체스키크룸로프", "플젠"), "카를교와 동화 같은 붉은 지붕으로 유명한 중부 유럽 수도예요!"),
        CapitalQuestionTemplate(3, 3, "🇵🇱", "폴란드", "바르샤바", listOf("크라쿠프", "그단스크", "브로츠와프"), "크라쿠프가 아니라 쇼팽의 고향으로 유명한 수도예요!"),
        CapitalQuestionTemplate(3, 3, "🇭🇺", "헝가리", "부다페스트", listOf("데브레첸", "세게드", "페치"), "다뉴브강 야경과 국회의사당이 아름다운 도시예요!"),
        CapitalQuestionTemplate(3, 3, "🇧🇾", "벨라루스", "민스크", listOf("고멜", "브레스트", "그로드노"), "동유럽 내륙에 위치한 벨라루스의 중심 수도예요!"),

        // ===== 4학년 (18개국: 상급 심화 - 발칸반도·캅카스·중앙아시아·중동) =====
        CapitalQuestionTemplate(4, 4, "🇷🇴", "루마니아", "부쿠레슈티", listOf("클루지나포카", "브라쇼브", "콘스탄차"), "드라큘라 전설로 유명한 동유럽 나라의 수도예요!"),
        CapitalQuestionTemplate(4, 4, "🇧🇬", "불가리아", "소피아", listOf("플로브디프", "바르나", "부르가스"), "장미와 요거트로 유명한 발칸반도 나라의 수도예요!"),
        CapitalQuestionTemplate(4, 4, "🇷🇸", "세르비아", "베오그라드", listOf("노비사드", "니시", "크라구예바츠"), "다뉴브강과 사바강이 만나는 곳에 있는 발칸 수도예요!"),
        CapitalQuestionTemplate(4, 4, "🇦🇱", "알바니아", "티라나", listOf("두러스", "블로러", "슈코더르"), "쌍두독수리 국기로 유명한 발칸반도 서쪽 나라의 수도예요!"),
        CapitalQuestionTemplate(4, 4, "🇲🇰", "북마케도니아", "스코페", listOf("비톨라", "오흐리드", "쿠마노보"), "발칸반도 내륙에 있으며 태양 모양 국기를 쓰는 나라의 수도예요!"),
        CapitalQuestionTemplate(4, 4, "🇧🇦", "보스니아 헤르체고비나", "사라예보", listOf("모스타르", "바냐루카", "투즐라"), "동서양 문화가 어우러진 발칸반도의 역사적 수도예요!"),
        CapitalQuestionTemplate(4, 4, "🇲🇪", "몬테네그로", "포드고리차", listOf("코토르", "부드바", "닉시치"), "'검은 산'이라는 뜻의 아드리아해 연안 나라 수도예요!"),
        CapitalQuestionTemplate(4, 4, "🇲🇩", "몰도바", "키시너우", listOf("티라스폴", "벌치", "벤데르"), "루마니아와 우크라이나 사이에 있는 와인 명산지의 수도예요!"),
        CapitalQuestionTemplate(4, 4, "🇬🇪", "조지아", "트빌리시", listOf("바투미", "쿠타이시", "루스타비"), "캅카스 산맥 남쪽에 있는 오래된 와인의 본고장 수도예요!"),
        CapitalQuestionTemplate(4, 4, "🇦🇲", "아르메니아", "예레반", listOf("귬리", "바나조르", "바가르샤파트"), "분홍빛 응회암 건물이 많아 '핑크 시티'라 불리는 캅카스 수도예요!"),
        CapitalQuestionTemplate(4, 4, "🇦🇿", "아제르바이잔", "바쿠", listOf("간자", "숨가이트", "민개체비르"), "카스피해 서쪽 해안에 있는 '불의 나라' 수도예요!"),
        CapitalQuestionTemplate(4, 4, "🇺🇿", "우즈베키스탄", "타슈켄트", listOf("사마르칸트", "부하라", "히바"), "사마르칸트가 아니라 실크로드 동쪽 관문 도시예요!"),
        CapitalQuestionTemplate(4, 4, "🇰🇬", "키르기스스탄", "비슈케크", listOf("오시", "잘랄아바트", "카라콜"), "톈산 산맥 북쪽 기슭에 자리한 중앙아시아 수도예요!"),
        CapitalQuestionTemplate(4, 4, "🇹🇯", "타지키스탄", "두샨베", listOf("후잔트", "보흐타르", "쿨롭"), "파미르 고원의 나라로 '월요일'이라는 뜻의 수도예요!"),
        CapitalQuestionTemplate(4, 4, "🇹🇲", "투르크메니스탄", "아시가바트", listOf("투르크메나바트", "다쇼구즈", "마리"), "하얀 대리석 건물로 가득한 중앙아시아 사막의 수도예요!"),
        CapitalQuestionTemplate(4, 4, "🇴🇲", "오만", "무스카트", listOf("살랄라", "소하르", "니즈와"), "아라비아반도 남동쪽 해안에 위치한 항구 수도예요!"),
        CapitalQuestionTemplate(4, 4, "🇧🇭", "바레인", "마나마", listOf("무하라크", "리파", "하마드타운"), "페르시아만의 작은 섬나라 바레인의 수도예요!"),
        CapitalQuestionTemplate(4, 4, "🇱🇧", "레바논", "베이루트", listOf("트리폴리", "시돈", "비블로스"), "국기 가운데 백향목이 그려진 지중해 동부 나라의 수도예요!"),

        // ===== 5학년 (22개국: 고급 - 동남아·남아시아·오세아니아 & 중남미 심화) =====
        CapitalQuestionTemplate(5, 5, "🇰🇭", "캄보디아", "프놈펜", listOf("시엠레아프", "시아누크빌", "바탐방"), "앙코르와트가 있는 시엠레아프가 아니라 메콩강 유역의 수도예요!"),
        CapitalQuestionTemplate(5, 5, "🇱🇦", "라오스", "비엔티안", listOf("루앙프라방", "방비엥", "팍세"), "방비엥과 루앙프라방 남쪽 메콩강 변에 있는 라오스의 수도예요!"),
        CapitalQuestionTemplate(5, 5, "🇧🇳", "브루나이", "반다르스리브가완", listOf("쿠알라블라잇", "투통", "세리아"), "보르네오섬 북쪽에 있는 황금 사원의 나라 수도예요!"),
        CapitalQuestionTemplate(5, 5, "🇹🇱", "동티모르", "딜리", listOf("바우카우", "말리아나", "수아이"), "인도네시아 동쪽 티모르섬에 있는 21세기 첫 독립국의 수도예요!"),
        CapitalQuestionTemplate(5, 5, "🇧🇹", "부탄", "팀부", listOf("파로", "푸나카", "푼촐링"), "히말라야 산속 '행복의 나라'로 신호등이 없는 수도예요!"),
        CapitalQuestionTemplate(5, 5, "🇱🇰", "스리랑카(입법수도)", "스리자야와르데네푸라코테", listOf("콜롬보", "캔디", "갈레"), "상업 중심지 콜롬보 바로 옆에 있는 세계에서 가장 긴 이름의 수도예요!"),
        CapitalQuestionTemplate(5, 5, "🇲🇻", "몰디브", "말레", listOf("아두", "훌루말레", "마푸시"), "인도양의 수많은 산호섬으로 이루어진 나라의 수도예요!"),
        CapitalQuestionTemplate(5, 5, "🇳🇵", "네팔", "카트만두", listOf("포카라", "룸비니", "랄리트푸르"), "에베레스트가 있는 나라의 히말라야 계곡 수도예요!"),
        CapitalQuestionTemplate(5, 5, "🇵🇬", "파푸아뉴기니", "포트모르즈비", listOf("라에", "마당", "마운트하겐"), "호주 북쪽 뉴기니섬 동쪽에 있는 오세아니아 나라의 수도예요!"),
        CapitalQuestionTemplate(5, 5, "🇫🇯", "피지", "수바", listOf("난디", "라우토카", "라바사"), "남태평양의 아름다운 섬나라 피지의 수도예요!"),
        CapitalQuestionTemplate(5, 5, "🇪🇨", "에콰도르", "키토", listOf("과야킬", "쿠엥카", "만타"), "적도 바로 가까이에 있는 세계에서 가장 높은 수도 중 하나예요!"),
        CapitalQuestionTemplate(5, 5, "🇧🇴", "볼리비아(헌법수도)", "수크레", listOf("산타크루스", "코차밤바", "우유니"), "우유니 소금사막의 나라 볼리비아의 헌법상 수도예요!"),
        CapitalQuestionTemplate(5, 5, "🇺🇾", "우루과이", "몬테비데오", listOf("푼타델에스테", "살토", "파이산두"), "제1회 월드컵이 열렸던 남미 우루과이의 항구 수도예요!"),
        CapitalQuestionTemplate(5, 5, "🇵🇾", "파라과이", "아순시온", listOf("시우다드델에스테", "엔카르나시온", "루케"), "남미 내륙에 위치한 파라과이강 변의 수도예요!"),
        CapitalQuestionTemplate(5, 5, "🇬🇾", "가이아나", "조지타운", listOf("린든", "뉴암스테르담", "바르티카"), "남아메리카에서 영어를 공용어로 쓰는 나라의 수도예요!"),
        CapitalQuestionTemplate(5, 5, "🇸🇷", "수리남", "파라마리보", listOf("렐리도르프", "니우니케리", "모엥고"), "남미에서 네덜란드어를 쓰는 작은 나라의 수도예요!"),
        CapitalQuestionTemplate(5, 5, "🇻🇪", "베네수엘라", "카라카스", listOf("마라카이보", "발렌시아", "바르키시메토"), "세계 최고 폭포 앙헬 폭포가 있는 남미 나라의 수도예요!"),
        CapitalQuestionTemplate(5, 5, "🇳🇮", "니카라과", "마나과", listOf("레온", "그라나다", "마사야"), "중앙아메리카에서 가장 큰 호수를 품은 나라의 수도예요!"),
        CapitalQuestionTemplate(5, 5, "🇭🇳", "온두라스", "테구시갈파", listOf("산페드로술라", "라세이바", "코판"), "마야 유적 코판이 있는 중앙아메리카 나라의 수도예요!"),
        CapitalQuestionTemplate(5, 5, "🇸🇻", "엘살바도르", "산살바도르", listOf("산타아나", "산미겔", "소야팡고"), "화산이 많은 중앙아메리카에서 가장 작은 나라의 수도예요!"),
        CapitalQuestionTemplate(5, 5, "🇧🇿", "벨리즈", "벨모판", listOf("벨리즈시티", "산이그나시오", "오렌지워크"), "허리케인 피해 뒤 벨리즈시티에서 내륙으로 옮긴 수도예요!"),
        CapitalQuestionTemplate(5, 5, "🇹🇹", "트리니다드 토바고", "포트오브스페인", listOf("산페르난도", "차과나스", "스카버러"), "카리브해 남쪽 끝 두 개의 큰 섬으로 된 나라의 수도예요!"),

        // ===== 6학년 (24개국: 최고급 마스터 - 아프리카 전역 최고난도 수도) =====
        CapitalQuestionTemplate(6, 6, "🇪🇹", "에티오피아", "아디스아바바", listOf("곤다르", "디레다와", "메켈레"), "'새로운 꽃'이라는 뜻을 가진 아프리카 고원 도시예요!"),
        CapitalQuestionTemplate(6, 6, "🇹🇿", "탄자니아", "도도마", listOf("다르에스살람", "아루샤", "잔지바르"), "항구 도시 다르에스살람이 아니라 내륙에 있는 수도예요!"),
        CapitalQuestionTemplate(6, 6, "🇬🇭", "가나", "아크라", listOf("쿠마시", "타말레", "타코라디"), "카카오로 유명한 서아프리카 가나의 해안 수도예요!"),
        CapitalQuestionTemplate(6, 6, "🇸🇳", "세네갈", "다카르", listOf("생루이", "티에스", "투바"), "아프리카 대륙 가장 서쪽 곶에 위치한 항구 수도예요!"),
        CapitalQuestionTemplate(6, 6, "🇺🇬", "우간다", "캄팔라", listOf("엔테베", "진자", "굴루"), "빅토리아 호수 북쪽에 자리 잡은 동아프리카의 수도예요!"),
        CapitalQuestionTemplate(6, 6, "🇲🇬", "마다가스카르", "안타나나리보", listOf("토아마시나", "마하장가", "안치라베"), "바오바브 나무와 여우원숭이로 유명한 큰 섬나라의 수도예요!"),
        CapitalQuestionTemplate(6, 6, "🇧🇫", "부르키나파소", "와가두구", listOf("보보디울라소", "쿠두구", "반포라"), "서아프리카 사헬 지대 내륙국 부르키나파소의 수도예요!"),
        CapitalQuestionTemplate(6, 6, "🇲🇱", "말리", "바마코", listOf("팀북투", "시카소", "몹티"), "전설의 고대 도시 팀북투가 있는 나라의 나이저강 변 수도예요!"),
        CapitalQuestionTemplate(6, 6, "🇳🇪", "니제르", "니아메", listOf("진데르", "마라디", "아가데즈"), "사하라 사막 남쪽 니제르강 유역에 있는 수도예요!"),
        CapitalQuestionTemplate(6, 6, "🇹🇩", "차드", "은자메나", listOf("문두", "사르", "아베셰"), "아프리카 중앙 사하라 남부에 위치한 차드의 수도예요!"),
        CapitalQuestionTemplate(6, 6, "🇨🇲", "카메룬", "야운데", listOf("두알라", "가루아", "바멘다"), "항구 대도시 두알라가 아니라 내륙 고원에 있는 수도예요!"),
        CapitalQuestionTemplate(6, 6, "🇬🇦", "가봉", "리브르빌", listOf("포르장티", "프랑스빌", "오옘"), "적도가 지나는 중앙아프리카 열대우림 나라의 수도예요!"),
        CapitalQuestionTemplate(6, 6, "🇨🇩", "콩고민주공화국", "킨샤사", listOf("루붐바시", "음부지마이", "고마"), "콩고강을 사이에 두고 브라자빌과 마주 보는 거대 수도예요!"),
        CapitalQuestionTemplate(6, 6, "🇦🇴", "앙골라", "루안다", listOf("우암부", "로비투", "벵겔라"), "아프리카 남서부 대서양 연안의 포르투갈어권 수도예요!"),
        CapitalQuestionTemplate(6, 6, "🇿🇲", "잠비아", "루사카", listOf("리빙스턴", "키트웨", "은돌라"), "빅토리아 폭포로 유명한 남부 아프리카 내륙국의 수도예요!"),
        CapitalQuestionTemplate(6, 6, "🇿🇼", "짐바브웨", "하라레", listOf("불라와요", "무타레", "궤루"), "잠비아와 함께 빅토리아 폭포를 품은 나라의 수도예요!"),
        CapitalQuestionTemplate(6, 6, "🇲🇼", "말라위", "릴롱궤", listOf("블랜타이어", "음주주", "좀바"), "거대한 말라위 호수 서쪽에 자리한 동남아프리카 수도예요!"),
        CapitalQuestionTemplate(6, 6, "🇲🇿", "모잠비크", "마푸투", listOf("베이라", "남풀라", "켈리마느"), "인도양 해안에 길게 뻗은 모잠비크 남쪽 끝의 수도예요!"),
        CapitalQuestionTemplate(6, 6, "🇧🇼", "보츠와나", "가보로네", listOf("프란시스타운", "마운", "카사네"), "칼라하리 사막과 오카방고 델타로 유명한 나라의 수도예요!"),
        CapitalQuestionTemplate(6, 6, "🇳🇦", "나미비아", "빈트후크", listOf("월비스베이", "스와코프문트", "오샤카티"), "붉은 모래 언덕 나미브 사막이 있는 나라의 고원 수도예요!"),
        CapitalQuestionTemplate(6, 6, "🇷🇼", "르완다", "키갈리", listOf("부타레", "기세니", "루헹게리"), "'천 개의 언덕의 나라'라 불리는 동아프리카의 청결한 수도예요!"),
        CapitalQuestionTemplate(6, 6, "🇧🇮", "부룬디", "기테가", listOf("부줌부라", "응고지", "무잉가"), "2019년에 부줌부라에서 내륙 중앙으로 옮긴 새로운 수도예요!"),
        CapitalQuestionTemplate(6, 6, "🇨🇮", "코트디부아르", "야무수크로", listOf("아비장", "부아케", "달로아"), "경제 도시 아비장이 아니라 내륙에 있는 공식 수도예요!"),
        CapitalQuestionTemplate(6, 6, "🇲🇺", "모리셔스", "포트루이스", listOf("쿠레피페", "바코아", "마에부르"), "인도양의 보석 같은 섬나라 모리셔스의 항구 수도예요!"),

        // 추가 세계 수도 문제 (+24)
        CapitalQuestionTemplate(1, 1, "🇸🇬", "싱가포르", "싱가포르", listOf("쿠알라룸푸르", "방콕", "자카르타"), "머라이언 동상으로 유명한 동남아시아의 깨끗한 도시국가예요!"),
        CapitalQuestionTemplate(1, 1, "🇳🇿", "뉴질랜드", "웰링턴", listOf("오클랜드", "크라이스트처치", "퀸스타운"), "오클랜드가 가장 큰 도시지만, 수도는 남쪽 항구 도시 웰링턴이에요!"),
        CapitalQuestionTemplate(1, 1, "🇵🇭", "필리핀", "마닐라", listOf("세부", "다바오", "보라카이"), "7천 개가 넘는 섬으로 이루어진 동남아시아 나라의 수도예요!"),
        CapitalQuestionTemplate(1, 1, "🇮🇳", "인도", "뉴델리", listOf("뭄바이", "콜카타", "방갈로르"), "타지마할과 카레로 유명한 남아시아 대국의 수도예요!"),

        CapitalQuestionTemplate(2, 2, "🇵🇹", "포르투갈", "리스본", listOf("포르투", "파루", "브라가"), "유럽 서쪽 끝 대서양에 면한 에그타르트의 본고장 수도예요!"),
        CapitalQuestionTemplate(2, 2, "🇳🇴", "노르웨이", "오슬로", listOf("베르겐", "트롬쇠", "스타방에르"), "피오르 해안과 노벨 평화상 시상식으로 유명한 북유럽 수도예요!"),
        CapitalQuestionTemplate(2, 2, "🇩🇰", "덴마크", "코펜하겐", listOf("오르후스", "오덴세", "올보르"), "인어공주 동상과 안데르센 동화의 나라 수도예요!"),
        CapitalQuestionTemplate(2, 2, "🇫🇮", "핀란드", "헬싱키", listOf("탐페레", "투르쿠", "로바니에미"), "산타클로스 마을과 사우나로 유명한 북유럽 수도예요!"),

        CapitalQuestionTemplate(3, 3, "🇨🇿", "체코", "프라하", listOf("브르노", "오스트라바", "플젠"), "카를교와 프라하 성이 아름다운 중앙유럽의 수도예요!"),
        CapitalQuestionTemplate(3, 3, "🇭🇺", "헝가리", "부다페스트", listOf("데브레첸", "세게드", "페치"), "다뉴브강 야경이 황홀한 '동유럽의 진주' 수도예요!"),
        CapitalQuestionTemplate(3, 3, "🇮🇪", "아일랜드", "더블린", listOf("코크", "골웨이", "리머릭"), "초록빛 자연과 문학의 나라 아일랜드의 수도예요!"),
        CapitalQuestionTemplate(3, 3, "🇲🇾", "말레이시아", "쿠알라룸푸르", listOf("페낭", "코타키나발루", "조호르바루"), "페트로나스 트윈 타워로 유명한 동남아시아 수도예요!"),

        CapitalQuestionTemplate(4, 4, "🇧🇬", "불가리아", "소피아", listOf("플로브디프", "바르나", "부르가스"), "장미와 요구르트로 유명한 발칸 반도 나라의 수도예요!"),
        CapitalQuestionTemplate(4, 4, "🇷🇴", "루마니아", "부쿠레슈티", listOf("클루지나포카", "티미쇼아라", "브라쇼브"), "카르파티아 산맥과 드라큘라 전설로 알려진 나라의 수도예요!"),
        CapitalQuestionTemplate(4, 4, "🇭🇷", "크로아티아", "자그레브", listOf("두브로브니크", "스플리트", "자다르"), "아드리아해의 보석 같은 나라 크로아티아의 수도예요!"),
        CapitalQuestionTemplate(4, 4, "🇮🇸", "아이슬란드", "레이캬비크", listOf("아쿠레이리", "케플라비크", "셀포스"), "세계에서 가장 북쪽에 위치한 수도로 오로라와 온천이 유명해요!"),

        CapitalQuestionTemplate(5, 5, "🇺🇿", "우즈베키스탄", "타슈켄트", listOf("사마르칸트", "부하라", "히바"), "실크로드의 중심지 중앙아시아 우즈베키스탄의 수도예요!"),
        CapitalQuestionTemplate(5, 5, "🇰🇿", "카자흐스탄", "아스타나", listOf("알마티", "쉼켄트", "카라간다"), "세계에서 가장 넓은 내륙국 카자흐스탄의 미래형 계획 수도예요!"),
        CapitalQuestionTemplate(5, 5, "🇲🇳", "몽골", "울란바토르", listOf("에르데네트", "다르항", "초이발산"), "푸른 초원과 게르로 유명한 몽골의 수도예요!"),
        CapitalQuestionTemplate(5, 5, "🇳🇵", "네팔", "카트만두", listOf("포카라", "랄리트푸르", "비라트나가르"), "에베레스트산이 있는 히말라야 산맥 나라의 수도예요!"),

        CapitalQuestionTemplate(6, 6, "🇧🇹", "부탄", "팀부", listOf("파로", "푸나카", "푼촐링"), "히말라야의 행복지수 왕국으로 신호등이 없는 수도로 유명해요!"),
        CapitalQuestionTemplate(6, 6, "🇧🇳", "브루나이", "반다르스리브가완", listOf("쿠알라블라잇", "세리아", "투통"), "보르네오섬 북쪽의 황금 모스크가 아름다운 동남아 수도예요!"),
        CapitalQuestionTemplate(6, 6, "🇬🇾", "가이아나", "조지타운", listOf("린든", "뉴암스테르담", "안나레지나"), "남아메리카 북부에서 유일하게 영어를 공용어로 쓰는 나라의 수도예요!"),
        CapitalQuestionTemplate(6, 6, "🇸🇷", "수리남", "파라마리보", listOf("렐리도르프", "니우니케리", "모엥고"), "남아메리카에서 네덜란드어를 쓰는 열대우림 나라의 수도예요!"),

        // 세계 수도 추가 확충 (+24)
        CapitalQuestionTemplate(1, 1, "🇰🇷", "대한민국", "서울", listOf("부산", "인천", "대구"), "한강이 흐르고 남산타워가 있는 우리나라의 수도예요!"),
        CapitalQuestionTemplate(1, 1, "🇯🇵", "일본", "도쿄", listOf("오사카", "교토", "삿포로"), "우리나라 동쪽 이웃 나라 일본의 수도예요!"),
        CapitalQuestionTemplate(1, 1, "🇨🇳", "중국", "베이징", listOf("상하이", "광저우", "청두"), "자금성과 만리장성이 가까운 중국의 수도예요!"),
        CapitalQuestionTemplate(1, 1, "🇺🇸", "미국", "워싱턴 D.C.", listOf("뉴욕", "로스앤젤레스", "시카고"), "뉴욕이 가장 크지만 백악관이 있는 공식 수도는 워싱턴 D.C.예요!"),

        CapitalQuestionTemplate(2, 2, "🇬🇧", "영국", "런던", listOf("맨체스터", "리버풀", "에든버러"), "빅벤과 타워 브리지가 유명한 영국의 수도예요!"),
        CapitalQuestionTemplate(2, 2, "🇫🇷", "프랑스", "파리", listOf("리옹", "마르세유", "니스"), "에펠탑과 루브르 박물관이 있는 프랑스의 수도예요!"),
        CapitalQuestionTemplate(2, 2, "🇮🇹", "이탈리아", "로마", listOf("밀라노", "베네치아", "나폴리"), "콜로세움과 로마 제국의 역사가 살아 있는 수도예요!"),
        CapitalQuestionTemplate(2, 2, "🇩🇪", "독일", "베를린", listOf("뮌헨", "프랑크푸르트", "함부르크"), "브란덴부르크 문과 통일의 역사가 있는 독일의 수도예요!"),

        CapitalQuestionTemplate(3, 3, "🇨🇦", "캐나다", "오타와", listOf("토론토", "밴쿠버", "몬트리올"), "토론토나 밴쿠버가 아니라 단풍잎 나라 캐나다의 수도는 오타와예요!"),
        CapitalQuestionTemplate(3, 3, "🇦🇺", "호주", "캔버라", listOf("시드니", "멜버른", "브리즈번"), "시드니와 멜버른 사이에 계획도시로 세운 호주의 공식 수도예요!"),
        CapitalQuestionTemplate(3, 3, "🇧🇷", "브라질", "브라질리아", listOf("리우데자네이루", "상파울루", "살바도르"), "비행기 모양으로 설계된 남미 최대 국가 브라질의 수도예요!"),
        CapitalQuestionTemplate(3, 3, "🇪🇸", "스페인", "마드리드", listOf("바르셀로나", "세비야", "발렌시아"), "프라도 미술관과 스페인 왕궁이 있는 이베리아 반도 중심 수도예요!"),

        CapitalQuestionTemplate(4, 4, "🇨🇭", "스위스", "베른", listOf("취리히", "제네바", "바젤"), "취리히가 금융 중심지지만 연방 의회가 있는 수도는 베른이에요!"),
        CapitalQuestionTemplate(4, 4, "🇹🇷", "튀르키예", "앙카라", listOf("이스탄불", "이즈미르", "안탈리아"), "이스탄불이 가장 크지만 내륙에 있는 공식 수도는 앙카라예요!"),
        CapitalQuestionTemplate(4, 4, "🇲🇦", "모로코", "라바트", listOf("카사블랑카", "마라케시", "페스"), "카사블랑카보다 작지만 대서양 연안에 있는 모로코의 공식 수도예요!"),
        CapitalQuestionTemplate(4, 4, "🇻🇳", "베트남", "하노이", listOf("호찌민", "다낭", "나트랑"), "호찌민이 남부 최대 도시지만 북부의 하노이가 베트남의 수도예요!"),

        CapitalQuestionTemplate(5, 5, "🇿🇦", "남아프리카공화국", "프리토리아(행정)", listOf("요하네스버그", "더반", "포트엘리자베스"), "행정 수도 프리토리아, 입법 케이프타운, 사법 블룸폰테인 3개 수도가 있어요!"),
        CapitalQuestionTemplate(5, 5, "🇳🇬", "나이지리아", "아부자", listOf("라고스", "카노", "이바단"), "아프리카 최대 인구 대국 나이지리아가 1991년에 옮긴 계획 수도예요!"),
        CapitalQuestionTemplate(5, 5, "🇲🇲", "미얀마", "네피도", listOf("양곤", "만달레이", "바간"), "옛 수도 양곤에서 내륙 중앙의 계획도시 네피도로 수도를 옮겼어요!"),
        CapitalQuestionTemplate(5, 5, "🇵🇰", "파키스탄", "이슬라마바드", listOf("카라치", "라호르", "페샤와르"), "항구 도시 카라치에서 북부 산악 지대 계획도시로 옮긴 수도예요!"),

        CapitalQuestionTemplate(6, 6, "🇧🇿", "벨리즈", "벨모판", listOf("벨리즈시티", "산이그나시오", "오렌지워크"), "허리케인 피해를 피해 내륙으로 옮긴 중앙아메리카 작은 나라 수도예요!"),
        CapitalQuestionTemplate(6, 6, "🇫🇯", "피지", "수바", listOf("난디", "라우토카", "라바사"), "남태평양의 아름다운 섬나라 피지의 수도예요!"),
        CapitalQuestionTemplate(6, 6, "🇲🇻", "몰디브", "말레", listOf("아두시티", "푸바물라", "쿨후두푸시"), "인도양 산호섬들로 이루어진 몰디브의 아담한 섬 수도예요!"),
        CapitalQuestionTemplate(6, 6, "🇲🇹", "몰타", "발레타", listOf("슬리에마", "비르키르카라", "모스타"), "지중해 한가운데 요새 도시 전체가 유네스코 세계유산인 수도예요!")
    )

    private val byGrade: Map<Int, List<CapitalQuestionTemplate>> = (1..6).associateWith { g ->
        questionBank.filter { g in it.minGrade..it.maxGrade }.ifEmpty { questionBank }
    }

    fun generate(grade: Int): MathProblem {
        val safeGrade = grade.coerceIn(1, 6)
        val pool = byGrade[safeGrade] ?: questionBank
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
