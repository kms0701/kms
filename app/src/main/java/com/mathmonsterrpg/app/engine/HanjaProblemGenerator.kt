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
        // ===== 1학년 (10문제: 8급 입문 기초 자연·숫자) =====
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

        // ===== 2학년 (10문제: 8급 완성 사람·크기·요일·가족) =====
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

        // ===== 3학년 (12문제, 난이도 상향: 7급 한자 + 2음절 한자어 뜻) =====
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

        // ===== 4학년 (12문제, 난이도 상향: 6급 한자 + 반대자 + 기초 사자성어) =====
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

        // ===== 5학년 (12문제, 난이도 상향: 5급 한자 + 사자성어) =====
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

        // ===== 6학년 (12문제, 난이도 상향: 4급·준3급 한자 + 심화 고사성어) =====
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
        HanjaQuestionTemplate(6, 6, MathTopic.HANJA_IDIOM, "'어부지리(漁夫之利)'의 뜻은?", "둘이 다투는 사이에 제3자가 이익을 얻음", listOf("물고기를 아주 많이 잡음", "부지런히 일해 부자가 됨", "서로 양보해 평화를 지킴"), "도요새와 조개가 다투다 어부에게 잡힌 이야기에서 나왔어요!")
    )

    fun generate(grade: Int): MathProblem {
        val safeGrade = grade.coerceIn(1, 6)
        val exact = questionBank.filter { safeGrade in it.minGrade..it.maxGrade }
        val pool = if (exact.isNotEmpty()) exact else questionBank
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
