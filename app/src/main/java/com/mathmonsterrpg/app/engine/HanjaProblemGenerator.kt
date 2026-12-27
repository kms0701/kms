package com.mathmonsterrpg.app.engine

import com.mathmonsterrpg.app.model.MathProblem
import com.mathmonsterrpg.app.model.MathTopic
import kotlin.random.Random

private data class HanjaQuestionTemplate(
    val minGrade: Int,
    val maxGrade: Int,
    val topic: MathTopic,
    val question: String,
    val correct: String,
    val distractors: List<String>,
    val hint: String
)

class HanjaProblemGenerator(
    private val random: Random = Random.Default
) {
    private val questionBank: List<HanjaQuestionTemplate> = listOf(
        // ===== 1학년 (16문제: 8급 입문 기초 자연·숫자·신체) =====
        HanjaQuestionTemplate(1, 1, MathTopic.HANJA_READING, "한자 '山'의 훈(뜻)과 음(소리)은?", "뫼 산", listOf("물 수", "불 화", "나무 목"), "산봉우리 세 개가 우뚝 솟아 있는 모양을 본뜬 글자예요!"),
        HanjaQuestionTemplate(1, 1, MathTopic.HANJA_READING, "한자 '水'의 훈과 음은?", "물 수", listOf("불 화", "흙 토", "달 월"), "시냇물이 졸졸 흘러가는 모습을 본뜬 글자예요!"),
        HanjaQuestionTemplate(1, 1, MathTopic.HANJA_READING, "한자 '火'의 훈과 음은?", "불 화", listOf("물 수", "날 일", "나무 목"), "활활 타오르는 모닥불 모양을 닮았어요!"),
        HanjaQuestionTemplate(1, 1, MathTopic.HANJA_READING, "한자 '木'의 훈과 음은?", "나무 목", listOf("쇠 금", "흙 토", "사람 인"), "나무의 기둥과 가지, 뿌리 모양을 본뜬 글자예요!"),
        HanjaQuestionTemplate(1, 1, MathTopic.HANJA_READING, "한자 '日'의 훈과 음은?", "날 일", listOf("달 월", "별 성", "하늘 천"), "동그란 태양을 네모나게 그려 만든 글자예요!"),
        HanjaQuestionTemplate(1, 1, MathTopic.HANJA_READING, "한자 '月'의 훈과 음은?", "달 월", listOf("날 일", "불 화", "물 수"), "밤하늘에 뜬 초승달 모양을 본뜬 글자예요!"),
        HanjaQuestionTemplate(1, 1, MathTopic.HANJA_READING, "한자 '一'의 훈과 음은?", "한 일", listOf("두 이", "석 삼", "열 십"), "손가락 하나를 옆으로 쭉 편 모양이에요!"),
        HanjaQuestionTemplate(1, 1, MathTopic.HANJA_READING, "한자 '五'의 훈과 음은?", "다섯 오", listOf("넷 사", "여섯 육", "일곱 칠"), "한 손의 손가락 개수인 5를 뜻해요!"),
        HanjaQuestionTemplate(1, 1, MathTopic.HANJA_READING, "한자 '十'의 훈과 음은?", "열 십", listOf("일백 백", "일천 천", "여덟 팔"), "가로와 세로가 십자(+) 모양으로 만난 숫자 10이에요!"),
        HanjaQuestionTemplate(1, 1, MathTopic.HANJA_READING, "한자 '口'의 훈과 음은?", "입 구", listOf("눈 목", "귀 이", "손 수"), "동그랗게 벌린 입 모양을 네모로 그린 글자예요!"),
        HanjaQuestionTemplate(1, 1, MathTopic.HANJA_READING, "한자 '目'의 훈과 음은?", "눈 목", listOf("입 구", "귀 이", "손 수"), "사람의 눈 모양을 세로로 세워 그린 글자예요!"),
        HanjaQuestionTemplate(1, 1, MathTopic.HANJA_READING, "한자 '手'의 훈과 음은?", "손 수", listOf("발 족", "눈 목", "입 구"), "다섯 손가락을 펼친 손 모양을 본뜬 글자예요!"),
        HanjaQuestionTemplate(1, 1, MathTopic.HANJA_READING, "한자 '足'의 훈과 음은?", "발 족", listOf("손 수", "머리 두", "몸 신"), "축구(足球)에 쓰이며 다리와 발 모양을 본뜬 글자예요!"),
        HanjaQuestionTemplate(1, 1, MathTopic.HANJA_READING, "한자 '二'의 훈과 음은?", "두 이", listOf("한 일", "석 삼", "넉 사"), "가로 획이 두 줄 그어진 숫자 2예요!"),
        HanjaQuestionTemplate(1, 1, MathTopic.HANJA_READING, "한자 '三'의 훈과 음은?", "석 삼", listOf("두 이", "넉 사", "다섯 오"), "가로 획이 세 줄 그어진 숫자 3이에요!"),
        HanjaQuestionTemplate(1, 1, MathTopic.HANJA_READING, "한자 '八'의 훈과 음은?", "여덟 팔", listOf("일곱 칠", "아홉 구", "열 십"), "양쪽으로 갈라진 숫자 8을 나타내는 글자예요!"),

        // ===== 2학년 (16문제: 8급 완성 사람·크기·요일·가족·자연) =====
        HanjaQuestionTemplate(2, 2, MathTopic.HANJA_READING, "한자 '大'의 훈과 음은?", "큰 대", listOf("작을 소", "가운데 중", "사람 인"), "사람이 두 팔과 다리를 크게 벌리고 서 있는 모습이에요!"),
        HanjaQuestionTemplate(2, 2, MathTopic.HANJA_READING, "한자 '小'의 훈과 음은?", "작을 소", listOf("큰 대", "많을 다", "길 장"), "작은 알갱이 세 개가 모여 있는 모습을 본뜬 글자예요!"),
        HanjaQuestionTemplate(2, 2, MathTopic.HANJA_READING, "한자 '人'의 훈과 음은?", "사람 인", listOf("큰 대", "들 입", "아이 아"), "두 다리로 서서 걷는 사람의 옆모습을 본뜬 글자예요!"),
        HanjaQuestionTemplate(2, 2, MathTopic.HANJA_READING, "한자 '王'의 훈과 음은?", "임금 왕", listOf("옥 옥", "주인 주", "흙 토"), "하늘·사람·땅을 하나로 잇는 왕을 뜻하는 글자예요!"),
        HanjaQuestionTemplate(2, 2, MathTopic.HANJA_READING, "한자 '土'의 훈과 음은?", "흙 토", listOf("쇠 금", "돌 석", "나무 목"), "토요일(土曜日)에 쓰이며 땅 위에 흙이 쌓인 모습이에요!"),
        HanjaQuestionTemplate(2, 2, MathTopic.HANJA_READING, "한자 '金'의 훈과 음은?", "쇠 금", listOf("흙 토", "물 수", "불 화"), "금요일(金曜日)에 쓰이며 황금과 쇠를 뜻해요!"),
        HanjaQuestionTemplate(2, 2, MathTopic.HANJA_READING, "한자 '父'의 훈과 음은?", "아버지 부", listOf("어머니 모", "형 형", "아우 제"), "부모(父母)의 첫 글자로 아버지를 뜻해요!"),
        HanjaQuestionTemplate(2, 2, MathTopic.HANJA_READING, "한자 '母'의 훈과 음은?", "어머니 모", listOf("아버지 부", "누이 자", "계집 녀"), "아기를 품에 안고 돌보는 어머니의 모습이에요!"),
        HanjaQuestionTemplate(2, 2, MathTopic.HANJA_READING, "한자 '上'의 훈과 음은?", "위 상", listOf("아래 하", "가운데 중", "왼 좌"), "기준선보다 위쪽을 가리키는 글자예요!"),
        HanjaQuestionTemplate(2, 2, MathTopic.HANJA_READING, "한자 '下'의 훈과 음은?", "아래 하", listOf("위 상", "앞 전", "뒤 후"), "기준선보다 아래쪽을 가리키는 글자예요!"),
        HanjaQuestionTemplate(2, 2, MathTopic.HANJA_READING, "한자 '中'의 훈과 음은?", "가운데 중", listOf("위 상", "아래 하", "바깥 외"), "네모의 한가운데를 세로로 뚫은 모양이에요!"),
        HanjaQuestionTemplate(2, 2, MathTopic.HANJA_READING, "한자 '兄'의 훈과 음은?", "형 형", listOf("아우 제", "아버지 부", "아들 자"), "형제(兄弟)의 첫 글자로 손위 남자 형제를 뜻해요!"),
        HanjaQuestionTemplate(2, 2, MathTopic.HANJA_READING, "한자 '弟'의 훈과 음은?", "아우 제", listOf("형 형", "누이 매", "어머니 모"), "형제(兄弟)의 둘째 글자로 동생을 뜻해요!"),
        HanjaQuestionTemplate(2, 2, MathTopic.HANJA_READING, "한자 '白'의 훈과 음은?", "흰 백", listOf("검을 흑", "붉을 적", "푸를 청"), "백설공주(白雪)처럼 하얀 색을 뜻하는 글자예요!"),
        HanjaQuestionTemplate(2, 2, MathTopic.HANJA_READING, "한자 '靑'의 훈과 음은?", "푸를 청", listOf("흰 백", "붉을 적", "누를 황"), "청포도, 청개구리처럼 푸른 색을 뜻해요!"),
        HanjaQuestionTemplate(2, 2, MathTopic.HANJA_READING, "한자 '門'의 훈과 음은?", "문 문", listOf("집 가", "방 실", "길 도"), "양쪽으로 여닫는 대문의 모양을 그대로 본뜬 글자예요!"),

        // ===== 3학년 (18문제, 난이도 상향: 7급 한자 + 2음절 한자어 뜻) =====
        HanjaQuestionTemplate(3, 3, MathTopic.HANJA_READING, "한자 '學'의 훈과 음은?", "배울 학", listOf("가르칠 교", "글 문", "책 책"), "학교(學校)의 첫 글자로, 공부하고 배운다는 뜻이에요!"),
        HanjaQuestionTemplate(3, 3, MathTopic.HANJA_READING, "한자 '校'의 훈과 음은?", "학교 교", listOf("배울 학", "집 가", "방 실"), "학교(學校), 교실(教室)에 쓰이는 글자예요!"),
        HanjaQuestionTemplate(3, 3, MathTopic.HANJA_READING, "한자 '春'의 훈과 음은?", "봄 춘", listOf("여름 하", "가을 추", "겨울 동"), "따뜻한 햇살 아래 새싹이 돋아나는 계절이에요!"),
        HanjaQuestionTemplate(3, 3, MathTopic.HANJA_READING, "한자 '夏'의 훈과 음은?", "여름 하", listOf("봄 춘", "가을 추", "겨울 동"), "무더운 여름 방학을 한자로 '하계(夏季)'라고 해요!"),
        HanjaQuestionTemplate(3, 3, MathTopic.HANJA_READING, "한자 '秋'의 훈과 음은?", "가을 추", listOf("봄 춘", "여름 하", "겨울 동"), "벼(禾)가 불(火)처럼 노랗게 익어가는 계절이에요!"),
        HanjaQuestionTemplate(3, 3, MathTopic.HANJA_READING, "한자 '冬'의 훈과 음은?", "겨울 동", listOf("봄 춘", "여름 하", "가을 추"), "아래 두 점이 얼음(氷)을 뜻해 추운 겨울을 나타내요!"),
        HanjaQuestionTemplate(3, 3, MathTopic.HANJA_READING, "한자 '東'의 훈과 음은?", "동녘 동", listOf("서녘 서", "남녘 남", "북녘 북"), "나무(木) 사이로 해(日)가 떠오르는 방향이에요!"),
        HanjaQuestionTemplate(3, 3, MathTopic.HANJA_READING, "한자 '西'의 훈과 음은?", "서녘 서", listOf("동녘 동", "남녘 남", "북녘 북"), "해가 지면 새가 둥지로 돌아가는 방향이에요!"),
        HanjaQuestionTemplate(3, 3, MathTopic.HANJA_READING, "한자 '南'의 훈과 음은?", "남녘 남", listOf("동녘 동", "서녘 서", "북녘 북"), "우리나라 남쪽 바다를 '남해(南海)'라고 해요!"),
        HanjaQuestionTemplate(3, 3, MathTopic.HANJA_READING, "한자 '北'의 훈과 음은?", "북녘 북", listOf("동녘 동", "서녘 서", "남녘 남"), "두 사람이 등을 맞대고 서 있는 모습에서 나온 방위예요!"),
        HanjaQuestionTemplate(3, 3, MathTopic.HANJA_READING, "한자어 '山水(산수)'의 뜻은?", "산과 물(자연 경치)", listOf("불과 바람", "해와 달", "봄과 가을"), "뫼 산(山)과 물 수(水)가 합쳐진 말이에요!"),
        HanjaQuestionTemplate(3, 3, MathTopic.HANJA_READING, "한자 '天'의 반대 뜻을 가진 한자는?", "地(땅 지)", listOf("人(사람 인)", "日(날 일)", "山(뫼 산)"), "하늘 천(天)의 반대말은 땅 지(地)로 '천지(天地)'라고 해요!"),
        HanjaQuestionTemplate(3, 3, MathTopic.HANJA_READING, "한자 '國'의 훈과 음은?", "나라 국", listOf("임금 왕", "백성 민", "집 가"), "대한민국(大韓民國)의 마지막 글자로 나라를 뜻해요!"),
        HanjaQuestionTemplate(3, 3, MathTopic.HANJA_READING, "한자 '民'의 훈과 음은?", "백성 민", listOf("나라 국", "사람 인", "스승 사"), "국민(國民), 시민(市民)에 쓰이며 나라의 백성을 뜻해요!"),
        HanjaQuestionTemplate(3, 3, MathTopic.HANJA_READING, "한자 '海'의 훈과 음은?", "바다 해", listOf("강 강", "물 수", "호수 호"), "동해(東海), 서해(西海)에 쓰이며 넓은 바다를 뜻해요!"),
        HanjaQuestionTemplate(3, 3, MathTopic.HANJA_READING, "한자어 '出入(출입)'의 뜻은?", "나가고 들어감", listOf("올라가고 내려감", "열고 닫음", "읽고 씀"), "날 출(出)과 들 입(入)이 합쳐진 말이에요!"),
        HanjaQuestionTemplate(3, 3, MathTopic.HANJA_READING, "한자어 '左右(좌우)'의 뜻은?", "왼쪽과 오른쪽", listOf("앞쪽과 뒤쪽", "위쪽과 아래쪽", "안쪽과 바깥쪽"), "왼 좌(左)와 오른 우(右)가 합쳐진 방향 말이에요!"),
        HanjaQuestionTemplate(3, 3, MathTopic.HANJA_READING, "한자 '生(날 생)'의 반대 뜻을 가진 한자는?", "死(죽을 사)", listOf("活(살 활)", "長(길 장)", "老(늙을 로)"), "삶과 죽음을 합쳐 '생사(生死)'라고 해요!"),

        // ===== 4학년 (18문제, 난이도 상향: 6급 한자 + 반대자 + 기초 사자성어) =====
        HanjaQuestionTemplate(4, 4, MathTopic.HANJA_READING, "한자 '心'의 훈과 음은?", "마음 심", listOf("몸 신", "손 수", "눈 목"), "두근두근 뛰는 심장과 마음을 뜻하는 글자예요!"),
        HanjaQuestionTemplate(4, 4, MathTopic.HANJA_READING, "한자 '花'의 훈과 음은?", "꽃 화", listOf("풀 초", "숲 림", "잎 엽"), "윗부분에 풀(艹)이 있고 예쁘게 피어나는 것이에요!"),
        HanjaQuestionTemplate(4, 4, MathTopic.HANJA_READING, "한자 '森'의 훈과 음은?", "나무 빽빽할 삼", listOf("수풀 림", "나무 목", "풀 초"), "나무(木)가 세 그루나 모여 울창한 숲을 이룬 글자예요!"),
        HanjaQuestionTemplate(4, 4, MathTopic.HANJA_READING, "한자 '休'의 훈과 음은?", "쉴 휴", listOf("몸 체", "나무 목", "갈 행"), "사람(亻)이 나무(木) 그늘에 기대어 쉬는 모습이에요!"),
        HanjaQuestionTemplate(4, 4, MathTopic.HANJA_READING, "한자 '强(강할 강)'의 반대 한자는?", "弱(약할 약)", listOf("重(무거울 중)", "高(높을 고)", "長(길 장)"), "강하고 약함을 합쳐 '강약(强弱)'이라고 해요!"),
        HanjaQuestionTemplate(4, 4, MathTopic.HANJA_READING, "한자 '始(비로소 시)'의 반대 한자는?", "終(마칠 종)", listOf("先(먼저 선)", "新(새 신)", "古(옛 고)"), "시작과 끝을 합쳐 '시종(始終)'이라고 해요!"),
        HanjaQuestionTemplate(4, 4, MathTopic.HANJA_READING, "한자어 '讀書(독서)'의 뜻은?", "책을 읽음", listOf("글씨를 씀", "그림을 그림", "노래를 부름"), "읽을 독(讀)과 글 서(書)가 합쳐진 말이에요!"),
        HanjaQuestionTemplate(4, 4, MathTopic.HANJA_IDIOM, "'일석이조(一石二鳥)'의 뜻은?", "한 가지 일로 두 가지 이익을 얻음", listOf("매우 빠르게 달림", "친구를 도와줌", "매일 아침 일찍 일어남"), "돌(石) 하나로 새(鳥) 두 마리를 잡는다는 뜻이에요!"),
        HanjaQuestionTemplate(4, 4, MathTopic.HANJA_IDIOM, "'작심삼일(作心三日)'의 뜻은?", "결심이 사흘을 넘기지 못함", listOf("삼 일 동안 여행함", "마음이 매우 넓음", "세 사람이 힘을 합침"), "마음(心)을 먹은 것이 3일(三日) 만에 흐지부지된다는 뜻이에요!"),
        HanjaQuestionTemplate(4, 4, MathTopic.HANJA_IDIOM, "'이심전심(以心傳心)'의 뜻은?", "말하지 않아도 마음으로 통함", listOf("두 번 생각하고 말함", "마음을 굳게 먹음", "서로 다투고 화해함"), "마음(心)으로써 마음(心)에 전한다(傳)는 뜻이에요!"),
        HanjaQuestionTemplate(4, 4, MathTopic.HANJA_IDIOM, "'동문서답(東問西答)'의 뜻은?", "물음에 전혀 엉뚱한 대답을 함", listOf("동쪽과 서쪽을 여행함", "질문을 아주 잘함", "정확하게 답을 맞힘"), "동쪽(東)을 물었는데(問) 서쪽(西)을 대답한다(答)는 뜻이에요!"),
        HanjaQuestionTemplate(4, 4, MathTopic.HANJA_IDIOM, "'십시일반(十匙一飯)'의 뜻은?", "여러 사람이 조금씩 도우면 큰 힘이 됨", listOf("열 번 도전해 성공함", "밥을 아주 빨리 먹음", "혼자서 모든 일을 해결함"), "열(十) 숟가락(匙)이 모이면 한 그릇 밥(一飯)이 된다는 뜻이에요!"),
        HanjaQuestionTemplate(4, 4, MathTopic.HANJA_READING, "한자 '林'의 훈과 음은?", "수풀 림", listOf("나무 빽빽할 삼", "나무 목", "풀 초"), "나무(木) 두 그루가 나란히 서서 숲을 이룬 글자예요!"),
        HanjaQuestionTemplate(4, 4, MathTopic.HANJA_READING, "한자 '輕(가벼울 경)'의 반대 한자는?", "重(무거울 중)", listOf("高(높을 고)", "低(낮을 저)", "短(짧을 단)"), "가볍고 무거움을 합쳐 '경중(輕重)'이라고 해요!"),
        HanjaQuestionTemplate(4, 4, MathTopic.HANJA_READING, "한자 '新(새 신)'의 반대 한자는?", "舊(옛 구)", listOf("今(이제 금)", "初(처음 초)", "明(밝을 명)"), "새것과 옛것을 합쳐 '신구(新舊)'라고 해요!"),
        HanjaQuestionTemplate(4, 4, MathTopic.HANJA_IDIOM, "'칠전팔기(七顚八起)'의 뜻은?", "여러 번 실패해도 굴하지 않고 다시 일어남", listOf("일곱 시에 일어나 공부함", "여덟 친구와 사이좋게 지냄", "한 번에 큰 성공을 거둠"), "일곱 번 넘어져도(七顚) 여덟 번 일어난다(八起)는 뜻이에요!"),
        HanjaQuestionTemplate(4, 4, MathTopic.HANJA_IDIOM, "'삼고초려(三顧草廬)'의 뜻은?", "훌륭한 인재를 얻기 위해 정성을 다함", listOf("세 번 생각하고 말함", "초가집을 세 채 지음", "풀밭에서 세 시간 쉼"), "유비가 제갈량을 얻기 위해 초가집을 세 번 찾아간 이야기예요!"),
        HanjaQuestionTemplate(4, 4, MathTopic.HANJA_IDIOM, "'동고동락(同苦同樂)'의 뜻은?", "괴로움과 즐거움을 함께 나눔", listOf("같은 학교에 함께 다님", "음악을 들으며 춤을 춤", "혼자서 어려움을 견딤"), "괴로움(苦)도 함께(同), 즐거움(樂)도 함께(同)한다는 뜻이에요!"),

        // ===== 5학년 (18문제, 난이도 상향: 5급 한자 + 사자성어) =====
        HanjaQuestionTemplate(5, 5, MathTopic.HANJA_READING, "한자 '力'의 훈과 음은?", "힘 력", listOf("칼 도", "마음 심", "빛 광"), "노력(努力), 체력(體力)에 쓰이는 글자예요!"),
        HanjaQuestionTemplate(5, 5, MathTopic.HANJA_READING, "한자 '明'의 훈과 음은?", "밝을 명", listOf("어두울 암", "맑을 청", "높을 고"), "해(日)와 달(月)이 함께 모여 아주 밝다는 뜻이에요!"),
        HanjaQuestionTemplate(5, 5, MathTopic.HANJA_READING, "한자 '友'의 훈과 음은?", "벗 우", listOf("스승 사", "임금 왕", "어머니 모"), "우정(友情)에 쓰이며, 두 손을 맞잡은 친구를 뜻해요!"),
        HanjaQuestionTemplate(5, 5, MathTopic.HANJA_READING, "한자 '孝'의 훈과 음은?", "효도 효", listOf("사랑 애", "믿을 신", "예절 례"), "어른(老)을 아들(子)이 정성껏 업고 모시는 모습이에요!"),
        HanjaQuestionTemplate(5, 5, MathTopic.HANJA_READING, "한자 '愛'의 훈과 음은?", "사랑 애", listOf("기쁠 희", "성낼 노", "슬플 애"), "마음(心)을 다해 아끼고 사랑한다는 뜻이에요!"),
        HanjaQuestionTemplate(5, 5, MathTopic.HANJA_READING, "한자 '和'의 훈과 음은?", "화목할 화", listOf("싸울 전", "나눌 분", "같을 동"), "평화(平和), 화합(和合)에 쓰이는 글자예요!"),
        HanjaQuestionTemplate(5, 5, MathTopic.HANJA_IDIOM, "'유비무환(有備無患)'의 뜻은?", "미리 준비하면 근심이 없다", listOf("정직하게 행동한다", "서로 힘을 합친다", "끝까지 포기하지 않는다"), "준비(備)가 있으면(有) 걱정(患)이 없다(無)는 뜻이에요!"),
        HanjaQuestionTemplate(5, 5, MathTopic.HANJA_IDIOM, "'백발백중(百發百中)'의 뜻은?", "백 번 쏘아 백 번 다 맞힘", listOf("아주 오래된 이야기", "백 명의 친구가 모임", "어려운 문제를 피함"), "무슨 일이든 정확하게 척척 맞힌다는 뜻이에요!"),
        HanjaQuestionTemplate(5, 5, MathTopic.HANJA_IDIOM, "'설상가상(雪上加霜)'의 뜻은?", "어려운 일이 겹쳐서 일어남", listOf("좋은 일이 연달아 생김", "눈사람을 크게 만듦", "겨울이 지나 봄이 옴"), "눈(雪) 위에(上) 서리(霜)까지 더한다(加)는 뜻이에요!"),
        HanjaQuestionTemplate(5, 5, MathTopic.HANJA_IDIOM, "'금상첨화(錦上添花)'의 뜻은?", "좋은 일에 더욱 좋은 일이 더해짐", listOf("꽃을 예쁘게 가꿈", "어려움을 꿋꿋이 이김", "약속을 꼭 지킴"), "비단(錦) 위에(上) 꽃(花)을 더한다(添)는 뜻이에요!"),
        HanjaQuestionTemplate(5, 5, MathTopic.HANJA_IDIOM, "'우공이산(愚公移山)'의 뜻은?", "끊임없이 노력하면 큰 일도 이룸", listOf("산에 올라 경치를 봄", "일을 미루다 실패함", "지름길로 빠르게 감"), "어리석어 보여도 묵묵히 산을 옮긴다는 뜻이에요!"),
        HanjaQuestionTemplate(5, 5, MathTopic.HANJA_IDIOM, "'자업자득(自業自得)'의 뜻은?", "자기가 저지른 일의 결과를 자기가 받음", listOf("스스로 공부해 1등함", "남의 물건을 빌려 씀", "어려운 친구를 도움"), "스스로(自) 지은 일(業)을 스스로(自) 얻는다(得)는 뜻이에요!"),
        HanjaQuestionTemplate(5, 5, MathTopic.HANJA_READING, "한자 '勇'의 훈과 음은?", "날랠(용감할) 용", listOf("힘 력", "믿을 신", "옳을 의"), "용기(勇氣), 용사(勇士)에 쓰이며 씩씩하고 굳셈을 뜻해요!"),
        HanjaQuestionTemplate(5, 5, MathTopic.HANJA_READING, "한자 '禮'의 훈과 음은?", "예도(예절) 례", listOf("효도 효", "충성 충", "지혜 지"), "예절(禮節), 경례(敬禮)에 쓰이는 바른 예의를 뜻해요!"),
        HanjaQuestionTemplate(5, 5, MathTopic.HANJA_IDIOM, "'인과응보(因果應報)'의 뜻은?", "행한 원인에 따라 그에 맞는 결과를 받음", listOf("과일을 많이 수확함", "서로 칭찬하고 격려함", "어려운 시험에 합격함"), "원인(因)과 결과(果)가 반드시 서로 응하여 갚아진다는 뜻이에요!"),
        HanjaQuestionTemplate(5, 5, MathTopic.HANJA_IDIOM, "'일취월장(日就月將)'의 뜻은?", "날로 달로 실력이 끊임없이 발전함", listOf("해와 달을 관찰함", "한 달 동안 여행함", "매일 일찍 잠자리에 듦"), "날(日)마다 나아가고 달(月)마다 발전한다는 뜻이에요!"),
        HanjaQuestionTemplate(5, 5, MathTopic.HANJA_IDIOM, "'고진감래(苦盡甘來)'의 뜻은?", "고생 끝에 즐거움이 찾아옴", listOf("달콤한 음식을 좋아함", "어려움을 피해 도망침", "옛날 이야기를 들려줌"), "쓴 것(苦)이 다하면(盡) 단 것(甘)이 온다(來)는 뜻이에요!"),
        HanjaQuestionTemplate(5, 5, MathTopic.HANJA_IDIOM, "'문전성시(門前成市)'의 뜻은?", "찾아오는 사람이 많아 문 앞이 시장처럼 붐빔", listOf("시장에서 물건을 팜", "집 앞을 깨끗이 청소함", "문을 굳게 닫아 잠금"), "문(門) 앞(前)이 시장(市)을 이룬다(成)는 뜻이에요!"),

        // ===== 6학년 (18문제, 난이도 상향: 4급·준3급 한자 + 심화 고사성어) =====
        HanjaQuestionTemplate(6, 6, MathTopic.HANJA_READING, "한자 '信'의 훈과 음은?", "믿을 신", listOf("말씀 언", "뜻 의", "생각 사"), "사람(亻)이 한 말(言)은 믿을 수 있어야 한다는 뜻이에요!"),
        HanjaQuestionTemplate(6, 6, MathTopic.HANJA_READING, "한자 '智'의 훈과 음은?", "지혜 지", listOf("알 지", "힘 력", "용기 용"), "지혜(智慧)에 쓰이며 사리를 밝게 아는 슬기를 뜻해요!"),
        HanjaQuestionTemplate(6, 6, MathTopic.HANJA_READING, "한자 '義'의 훈과 음은?", "옳을 의", listOf("어질 인", "예도 례", "믿을 신"), "정의(正義), 의리(義理)에 쓰이는 바른 도리를 뜻해요!"),
        HanjaQuestionTemplate(6, 6, MathTopic.HANJA_READING, "한자 '誠'의 훈과 음은?", "정성 성", listOf("이룰 성", "재 성", "별 성"), "성실(誠實), 정성(精誠)에 쓰이는 진실한 마음이에요!"),
        HanjaQuestionTemplate(6, 6, MathTopic.HANJA_IDIOM, "'역지사지(易地思之)'의 뜻은?", "처지를 바꾸어 생각해 봄", listOf("먼 곳으로 여행을 떠남", "책을 백 번 읽음", "시간을 아껴 씀"), "상대방과 자리(地)를 바꾸어(易) 생각(思)한다는 뜻이에요!"),
        HanjaQuestionTemplate(6, 6, MathTopic.HANJA_IDIOM, "'청출어람(靑出於藍)'의 뜻은?", "제자가 스승보다 더 뛰어남", listOf("푸른 바다로 항해함", "가을 하늘이 매우 맑음", "오랜 친구를 다시 만남"), "쪽빛에서 나온 푸른색이 원래 쪽빛보다 더 푸르다는 뜻이에요!"),
        HanjaQuestionTemplate(6, 6, MathTopic.HANJA_IDIOM, "'대기만성(大器晩成)'의 뜻은?", "큰 그릇은 늦게 이루어짐", listOf("큰 잔치를 열어 축하함", "매일 일찍 일어나 공부함", "어려운 일을 쉽게 끝냄"), "크게 될 사람은 오랜 노력 끝에 늦게 성공한다는 뜻이에요!"),
        HanjaQuestionTemplate(6, 6, MathTopic.HANJA_IDIOM, "'새옹지마(塞翁之馬)'의 뜻은?", "인생의 길흉화복은 예측하기 어려움", listOf("말을 아주 빠르게 탐", "국경을 굳게 지킴", "노인이 지혜롭게 다스림"), "변방 노인의 말 이야기에서 유래한 고사성어예요!"),
        HanjaQuestionTemplate(6, 6, MathTopic.HANJA_IDIOM, "'오비이락(烏飛梨落)'의 뜻은?", "아무 관계없는 일이 우연히 겹쳐 의심받음", listOf("까마귀가 높이 날아오름", "가을 배가 아주 달콤함", "서로 힘을 합쳐 위기를 넘김"), "까마귀(烏) 날자(飛) 배(梨) 떨어진다(落)는 뜻이에요!"),
        HanjaQuestionTemplate(6, 6, MathTopic.HANJA_IDIOM, "'화룡점정(畫龍點睛)'의 뜻은?", "가장 중요한 마지막 마무리로 완성함", listOf("용 그림을 아주 크게 그림", "매우 위험한 일을 겪음", "처음부터 다시 시작함"), "용(龍)을 그려(畫) 마지막에 눈동자(睛)를 찍는다(點)는 뜻이에요!"),
        HanjaQuestionTemplate(6, 6, MathTopic.HANJA_IDIOM, "'결초보은(結草報恩)'의 뜻은?", "죽어서도 잊지 않고 은혜를 갚음", listOf("풀을 엮어 집을 지음", "약속을 끝까지 지킴", "어려운 사람을 먼저 도움"), "풀(草)을 묶어(結) 은혜(恩)를 갚는다(報)는 뜻이에요!"),
        HanjaQuestionTemplate(6, 6, MathTopic.HANJA_IDIOM, "'어부지리(漁夫之利)'의 뜻은?", "둘이 다투는 사이에 제3자가 이익을 얻음", listOf("물고기를 아주 많이 잡음", "부지런히 일해 부자가 됨", "서로 양보해 평화를 지킴"), "도요새와 조개가 다투다 어부에게 잡힌 이야기에서 나왔어요!"),
        HanjaQuestionTemplate(6, 6, MathTopic.HANJA_READING, "한자 '謙'의 훈과 음은?", "겸손할 겸", listOf("교만할 교", "정직할 직", "부지런할 근"), "겸손(謙遜)에 쓰이며 스스로를 낮추는 태도를 뜻해요!"),
        HanjaQuestionTemplate(6, 6, MathTopic.HANJA_IDIOM, "'온고지신(溫故知新)'의 뜻은?", "옛것을 익히고 그것을 미루어 새것을 앎", listOf("따뜻한 곳에서 휴식함", "새 물건만 골라 씀", "옛 친구에게 편지를 씀"), "옛것(故)을 익혀(溫) 새것(新)을 안다(知)는 논어의 말씀이에요!"),
        HanjaQuestionTemplate(6, 6, MathTopic.HANJA_IDIOM, "'백문이불여일견(百聞不如一見)'의 뜻은?", "백 번 듣는 것보다 한 번 직접 보는 것이 낫다", listOf("백 권의 책을 모두 읽음", "눈을 감고 깊이 생각함", "소문을 빠르게 퍼뜨림"), "직접 경험하고 확인하는 것이 가장 확실하다는 뜻이에요!"),
        HanjaQuestionTemplate(6, 6, MathTopic.HANJA_IDIOM, "'각주구검(刻舟求劍)'의 뜻은?", "시대가 변했는데도 옛 방식만 고집하는 어리석음", listOf("배를 정성껏 조각함", "보물 지도를 찾아 떠남", "검술을 열심히 연마함"), "움직이는 배에 칼 빠진 자리를 표시해 놓고 찾으려 한 고사예요!"),
        HanjaQuestionTemplate(6, 6, MathTopic.HANJA_IDIOM, "'형설지공(螢雪之功)'의 뜻은?", "어려운 환경에서도 열심히 공부해 이룬 공적", listOf("눈사람을 정교하게 만듦", "여름밤 반딧불이를 구경함", "친구의 숙제를 대신 해줌"), "반딧불(螢)과 눈빛(雪) 아래에서 공부한 옛 학자 이야기예요!"),
        HanjaQuestionTemplate(6, 6, MathTopic.HANJA_IDIOM, "'사면초가(四面楚歌)'의 뜻은?", "사방이 적에게 둘러싸여 도움을 받을 곳이 없음", listOf("사방에서 즐거운 노랫소리가 들림", "네 방향의 바람이 시원함", "모든 사람이 나를 응원함"), "초나라 항우가 사방에서 들리는 초나라 노래에 절망한 고사예요!"),

        // 추가 커리큘럼 한자 문제 (+16)
        HanjaQuestionTemplate(1, 1, MathTopic.HANJA_READING, "한자 '花'의 훈과 음은?", "꽃 화", listOf("나무 목", "풀 초", "열매 과"), "화분(花盆), 무궁화(無窮花)에 쓰이는 '꽃 화'예요!"),
        HanjaQuestionTemplate(1, 1, MathTopic.HANJA_READING, "한자 '雨'의 훈과 음은?", "비 우", listOf("눈 설", "구름 운", "바람 풍"), "우산(雨傘), 우비(雨備)에 쓰이는 '비 우'예요!"),
        HanjaQuestionTemplate(1, 1, MathTopic.HANJA_READING, "한자 '川'의 훈과 음은?", "내 천", listOf("산 산", "바다 해", "들 야"), "하천(河川), 청계천(淸溪川)에 쓰이는 시냇물 모양 한자예요!"),

        HanjaQuestionTemplate(2, 2, MathTopic.HANJA_READING, "한자 '春'의 훈과 음은?", "봄 춘", listOf("여름 하", "가을 추", "겨울 동"), "춘분(春分), 청춘(靑春)에 쓰이는 '봄 춘'이에요!"),
        HanjaQuestionTemplate(2, 2, MathTopic.HANJA_READING, "한자 '秋'의 훈과 음은?", "가을 추", listOf("봄 춘", "겨울 동", "여름 하"), "추석(秋夕), 추수(秋收)에 쓰이는 '가을 추'예요!"),
        HanjaQuestionTemplate(2, 2, MathTopic.HANJA_READING, "한자 '海'의 훈과 음은?", "바다 해", listOf("강 강", "호수 호", "섬 도"), "동해(東海), 해수욕장(海水浴場)에 쓰이는 한자예요!"),

        HanjaQuestionTemplate(3, 3, MathTopic.HANJA_READING, "한자 '友'의 훈과 음은?", "벗 우", listOf("스승 사", "아우 제", "형 형"), "우정(友情), 친구(親舊)처럼 소중한 친구를 뜻해요!"),
        HanjaQuestionTemplate(3, 3, MathTopic.HANJA_READING, "한자 '愛'의 훈과 음은?", "사랑 애", listOf("믿을 신", "바랄 망", "기쁠 희"), "애국(愛國), 애완(愛玩)에 쓰이는 '사랑 애'예요!"),
        HanjaQuestionTemplate(3, 3, MathTopic.HANJA_READING, "한자 '勇'의 훈과 음은?", "날랠(용감할) 용", listOf("착할 선", "지혜 지", "힘 력"), "용기(勇氣), 용사(勇士)에 쓰이는 한자예요!"),

        HanjaQuestionTemplate(4, 4, MathTopic.HANJA_READING, "한자 '和'의 훈과 음은?", "화목할 화", listOf("다툴 쟁", "싸울 전", "나눌 분"), "평화(平和), 조화(調和)에 쓰이는 따뜻한 한자예요!"),
        HanjaQuestionTemplate(4, 4, MathTopic.HANJA_READING, "한자 '信'의 훈과 음은?", "믿을 신", listOf("의심 의", "거짓 위", "숨길 은"), "신뢰(信賴), 자신감(自信感)에 쓰이며 사람(亻)의 말(言)을 믿는다는 뜻이에요!"),
        HanjaQuestionTemplate(4, 4, MathTopic.HANJA_READING, "한자 '義'의 훈과 음은?", "옳을 의", listOf("이로울 리", "부끄러울 치", "게으를 태"), "정의(正義), 의병(義兵)에 쓰이는 '옳을 의'예요!"),

        HanjaQuestionTemplate(5, 5, MathTopic.HANJA_READING, "한자 '創'의 훈과 음은?", "비롯할(만들) 창", listOf("따를 종", "없앨 멸", "고칠 개"), "창의(創意), 창조(創造)에 쓰이는 '새로 만들 창'이에요!"),
        HanjaQuestionTemplate(5, 5, MathTopic.HANJA_READING, "한자 '環'의 훈과 음은?", "고리 환", listOf("끝 말", "모서리 각", "줄 선"), "환경(環境), 순환(循環)에 쓰이는 둥근 고리 한자예요!"),

        HanjaQuestionTemplate(6, 6, MathTopic.HANJA_IDIOM, "'청출어람(靑出於藍)'의 뜻은?", "제자가 스승보다 더 뛰어남", listOf("푸른 바다가 매우 깊음", "옛 친구와 다시 만남", "서로 양보하며 지냄"), "쪽풀에서 나온 푸른빛이 쪽풀보다 더 푸르다는 뜻이에요!"),
        HanjaQuestionTemplate(6, 6, MathTopic.HANJA_IDIOM, "'수주대토(守株待兔)'의 뜻은?", "변화를 모르고 요행만 바라며 한곳만 지키는 어리석음", listOf("토끼를 정성껏 기름", "나무를 많이 심어 숲을 가꿈", "부지런히 밭을 갈아 풍년이 듦"), "그루터기만 지키며 토끼가 또 부딪혀 오기를 기다린 농부 이야기예요!"),

        // 한자 커리큘럼 추가 확충 (+24)
        HanjaQuestionTemplate(1, 1, MathTopic.HANJA_READING, "한자 '天'의 훈과 음은?", "하늘 천", listOf("땅 지", "사람 인", "불 화"), "천지(天地), 천사(天使)에 쓰이는 '하늘 천'이에요!"),
        HanjaQuestionTemplate(1, 1, MathTopic.HANJA_READING, "한자 '地'의 훈과 음은?", "땅 지", listOf("하늘 천", "물 수", "산 산"), "지구(地球), 지도(地圖)에 쓰이는 '땅 지'예요!"),
        HanjaQuestionTemplate(1, 1, MathTopic.HANJA_READING, "한자 '白'의 훈과 음은?", "흰 백", listOf("검을 흑", "푸를 청", "붉을 적"), "백설(白雪), 백자(白磁)에 쓰이는 '흰 백'이에요!"),
        HanjaQuestionTemplate(1, 1, MathTopic.HANJA_READING, "한자 '靑'의 훈과 음은?", "푸를 청", listOf("흰 백", "누를 황", "붉을 적"), "청룡(靑龍), 청춘(靑春)에 쓰이는 '푸를 청'이에요!"),

        HanjaQuestionTemplate(2, 2, MathTopic.HANJA_READING, "한자 '夏'의 훈과 음은?", "여름 하", listOf("봄 춘", "가을 추", "겨울 동"), "하계(夏季), 하지(夏至)에 쓰이는 '여름 하'예요!"),
        HanjaQuestionTemplate(2, 2, MathTopic.HANJA_READING, "한자 '冬'의 훈과 음은?", "겨울 동", listOf("봄 춘", "여름 하", "가을 추"), "동계(冬季), 동면(冬眠)에 쓰이는 '겨울 동'이에요!"),
        HanjaQuestionTemplate(2, 2, MathTopic.HANJA_READING, "한자 '風'의 훈과 음은?", "바람 풍", listOf("비 우", "구름 운", "눈 설"), "태풍(颱風), 풍력(風力)에 쓰이는 '바람 풍'이에요!"),
        HanjaQuestionTemplate(2, 2, MathTopic.HANJA_READING, "한자 '雲'의 훈과 음은?", "구름 운", listOf("비 우", "바람 풍", "번개 전"), "구름(雲), 백운(白雲)에 쓰이는 한자예요!"),

        HanjaQuestionTemplate(3, 3, MathTopic.HANJA_READING, "한자 '林'의 훈과 음은?", "수풀 림", listOf("나무 목", "풀 초", "꽃 화"), "나무(木) 두 개가 나란히 서서 '수풀 림'이 되었어요!"),
        HanjaQuestionTemplate(3, 3, MathTopic.HANJA_READING, "한자 '森'의 훈과 음은?", "빽빽할(나무 빽빽할) 삼", listOf("수풀 림", "산 산", "바다 해"), "나무(木) 세 개가 모여 울창한 숲 '삼림(森林)'을 이뤄요!"),
        HanjaQuestionTemplate(3, 3, MathTopic.HANJA_READING, "한자 '明'의 훈과 음은?", "밝을 명", listOf("어두울 암", "클 대", "작을 소"), "해(日)와 달(月)이 함께 있어 '밝을 명'이 되었어요!"),
        HanjaQuestionTemplate(3, 3, MathTopic.HANJA_READING, "한자 '休'의 훈과 음은?", "쉴 휴", listOf("일할 로", "걸을 보", "달릴 주"), "사람(亻)이 나무(木) 옆에 기대어 '쉴 휴'예요!"),

        HanjaQuestionTemplate(4, 4, MathTopic.HANJA_READING, "한자 '孝'의 훈과 음은?", "효도 효", listOf("사랑 애", "공경 경", "충성 충"), "효도(孝道), 효자(孝子)처럼 부모님을 공경하는 마음이에요!"),
        HanjaQuestionTemplate(4, 4, MathTopic.HANJA_READING, "한자 '禮'의 훈과 음은?", "예도(예절) 례", listOf("옳을 의", "믿을 신", "지혜 지"), "예절(禮節), 예의(禮儀)에 쓰이는 한자예요!"),
        HanjaQuestionTemplate(4, 4, MathTopic.HANJA_READING, "한자 '智'의 훈과 음은?", "지혜 지", listOf("힘 력", "용기 용", "착할 선"), "지혜(智慧), 인공지능(人工知能·智)에 쓰여요!"),
        HanjaQuestionTemplate(4, 4, MathTopic.HANJA_READING, "한자 '平'의 훈과 음은?", "평평할 평", listOf("높을 고", "깊을 심", "좁을 협"), "평화(平和), 평등(平等)에 쓰이는 '평평할 평'이에요!"),

        HanjaQuestionTemplate(5, 5, MathTopic.HANJA_READING, "한자 '公'의 훈과 음은?", "공평할 공", listOf("사사로울 사", "혼자 독", "다를 이"), "공공(公共), 공정(公正), 공원(公園)에 쓰여요!"),
        HanjaQuestionTemplate(5, 5, MathTopic.HANJA_READING, "한자 '民'의 훈과 음은?", "백성 민", listOf("임금 왕", "나라 국", "신하 신"), "국민(國民), 민주주의(民主主義)에 쓰이는 '백성 민'이에요!"),
        HanjaQuestionTemplate(5, 5, MathTopic.HANJA_READING, "한자 '法'의 훈과 음은?", "법 법", listOf("길 도", "뜻 의", "글 문"), "헌법(憲法), 법률(法律)에 쓰이는 '법 법'이에요!"),
        HanjaQuestionTemplate(5, 5, MathTopic.HANJA_READING, "한자 '協'의 훈과 음은?", "화합할 협", listOf("다툴 쟁", "나눌 분", "흩어질 산"), "협동(協同), 협력(協力)에 쓰이는 힘을 합친다는 한자예요!"),

        HanjaQuestionTemplate(6, 6, MathTopic.HANJA_IDIOM, "'일취월장(日就月將)'의 뜻은?", "날로 달로 학업이나 실력이 끊임없이 발전함", listOf("하루 종일 잠만 잠", "달빛 아래 산책함", "한 번 실패하고 포기함"), "날(日)로 나아가고 달(月)로 성장한다는 뜻의 멋진 성어예요!"),
        HanjaQuestionTemplate(6, 6, MathTopic.HANJA_IDIOM, "'대기만성(大器晩成)'의 뜻은?", "큰 그릇은 늦게 이루어지듯 큰 인물은 오랜 노력 끝에 성공함", listOf("작은 그릇을 빨리 만듦", "늦잠을 자주 잠", "큰소리로 노래함"), "조급해하지 않고 꾸준히 실력을 쌓으면 크게 성공한다는 뜻이에요!"),
        HanjaQuestionTemplate(6, 6, MathTopic.HANJA_IDIOM, "'전화위복(轉禍爲福)'의 뜻은?", "안 좋은 일이 오히려 계기가 되어 복과 좋은 결과로 바뀜", listOf("전화를 자주 걸어 안부를 물음", "복을 남에게 넘겨줌", "화재 예방을 철저히 함"), "위기를 기회로 바꾸는 긍정적인 지혜를 뜻해요!"),
        HanjaQuestionTemplate(6, 6, MathTopic.HANJA_IDIOM, "'동문서답(東問西答)'의 뜻은?", "묻는 말과는 전혀 상관없는 엉뚱한 대답을 함", listOf("동쪽과 서쪽 방향을 정확히 앎", "질문에 아주 논리적으로 답함", "친절하게 길을 안내함"), "동쪽(東)을 물었는데 서쪽(西)을 대답한다는 재미있는 사자성어예요!")
    )

    private val byGrade: Map<Int, List<HanjaQuestionTemplate>> = (1..6).associateWith { g ->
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
