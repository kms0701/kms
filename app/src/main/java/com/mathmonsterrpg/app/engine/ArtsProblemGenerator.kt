package com.mathmonsterrpg.app.engine

import com.mathmonsterrpg.app.model.MathProblem
import com.mathmonsterrpg.app.model.MathTopic
import kotlin.random.Random

data class ArtsQuestionTemplate(
    val minGrade: Int,
    val maxGrade: Int,
    val topic: MathTopic,
    val question: String,
    val correct: String,
    val distractors: List<String>,
    val hint: String
)

class ArtsProblemGenerator(
    private val random: Random = Random.Default
) {
    private val questionBank: List<ArtsQuestionTemplate> = listOf(
        // ── 1학년 (16문제): 기본 색 혼합, 계이름, 리듬, 기초 악기 ──
        ArtsQuestionTemplate(1, 1, MathTopic.ART_QUIZ, "빨간색 물감과 노란색 물감을 섞으면 어떤 색이 될까요?", "주황색", listOf("초록색", "보라색", "파란색"), "귤이나 당근 같은 따뜻한 주황색이 만들어져요!"),
        ArtsQuestionTemplate(1, 1, MathTopic.ART_QUIZ, "파란색 물감과 노란색 물감을 섞으면 어떤 색이 될까요?", "초록색", listOf("주황색", "보라색", "분홍색"), "나뭇잎과 풀밭 같은 싱그러운 초록색이 돼요!"),
        ArtsQuestionTemplate(1, 1, MathTopic.ART_QUIZ, "빨간색 물감과 파란색 물감을 섞으면 어떤 색이 될까요?", "보라색", listOf("초록색", "주황색", "노란색"), "포도나 가지 같은 신비로운 보라색이 만들어져요!"),
        ArtsQuestionTemplate(1, 1, MathTopic.ART_QUIZ, "빨간색 물감에 하얀색 물감을 섞으면 어떤 색이 될까요?", "분홍색", listOf("갈색", "회색", "초록색"), "벚꽃처럼 부드럽고 밝은 분홍색이 돼요!"),
        ArtsQuestionTemplate(1, 1, MathTopic.ART_QUIZ, "검은색 물감과 하얀색 물감을 섞으면 어떤 색이 될까요?", "회색", listOf("보라색", "주황색", "초록색"), "코끼리나 비구름 같은 회색이 만들어져요!"),
        ArtsQuestionTemplate(1, 1, MathTopic.MUSIC_QUIZ, "계이름 '도-레-미-파-□-라-시-도'에서 빈칸에 들어갈 음은?", "솔", listOf("도", "미", "라"), "파 다음에는 다섯 번째 음인 '솔'이 와요!"),
        ArtsQuestionTemplate(1, 1, MathTopic.MUSIC_QUIZ, "동그란 쇠막대를 삼각형 모양으로 구부려 채로 치는 맑은 소리의 타악기는?", "트라이앵글", listOf("캐스터네츠", "소고", "실로폰"), "세모 모양(Triangle)이라서 트라이앵글이라고 불러요!"),
        ArtsQuestionTemplate(1, 1, MathTopic.MUSIC_QUIZ, "손에 끼우고 딱딱 부딪쳐 경쾌한 리듬을 내는 빨강·파랑 악기는?", "캐스터네츠", listOf("탬버린", "트라이앵글", "피아노"), "조개껍데기처럼 생긴 작은 타악기예요!"),
        ArtsQuestionTemplate(1, 1, MathTopic.MUSIC_QUIZ, "흔들거나 손바닥으로 치면 짤랑짤랑 방울 소리가 나는 둥근 악기는?", "탬버린", listOf("리코더", "바이올린", "하모니카"), "테두리에 작은 금속 징글이 달려 있어 경쾌한 소리가 나요!"),
        ArtsQuestionTemplate(1, 1, MathTopic.MUSIC_QUIZ, "나무 막대를 길이대로 늘어놓고 채로 두드려 멜로디를 연주하는 악기는?", "실로폰", listOf("큰북", "심벌즈", "탬버린"), "짧은 막대는 높은 소리, 긴 막대는 낮은 소리가 나요!"),
        ArtsQuestionTemplate(1, 1, MathTopic.ART_QUIZ, "종이를 반으로 접어 한쪽에만 물감을 짜고 다시 접었다 펴서 좌우 대칭 무늬를 만드는 기법은?", "데칼코마니", listOf("모자이크", "판화", "조소"), "나비 날개처럼 양쪽이 똑같이 찍혀 나오는 재미있는 기법이에요!"),
        ArtsQuestionTemplate(1, 1, MathTopic.ART_QUIZ, "물감을 섞고 덜어 쓰는 납작한 미술 도구는?", "팔레트", listOf("이젤", "컴퍼스", "조각칼"), "여러 색깔 물감을 칸칸이 짜 놓고 붓으로 섞어 써요!"),
        ArtsQuestionTemplate(1, 1, MathTopic.MUSIC_QUIZ, "검은 건반과 흰 건반을 손가락으로 눌러 연주하는 대표적인 건반 악기는?", "피아노", listOf("플루트", "첼로", "트럼펫"), "낮은 음부터 높은 음까지 88개의 건반으로 연주해요!"),
        ArtsQuestionTemplate(1, 1, MathTopic.ART_QUIZ, "찰흙이나 클레이를 손으로 주물러 입체 동물이나 그릇을 만드는 미술 활동은?", "만들기(조소)", listOf("수채화", "서예", "판화"), "앞·뒤·옆 모든 방향에서 볼 수 있는 입체 작품을 만들어요!"),
        ArtsQuestionTemplate(1, 1, MathTopic.MUSIC_QUIZ, "노래를 부를 때 '하나, 둘, 셋 / 하나, 둘, 셋'처럼 3박자 리듬으로 부르는 대표 동요는?", "과수원길", listOf("곰 세 마리", "학교 종", "비행기"), "3박자 왈츠 리듬의 동요로는 '과수원길', '섬집 아기' 등이 있어요!"),
        ArtsQuestionTemplate(1, 1, MathTopic.ART_QUIZ, "크레파스로 먼저 그림을 그린 뒤 그 위에 수채 물감을 칠하면 크레파스 부분이 물감을 튕겨 내는 기법은?", "배틱(물감 튕기기)", listOf("프로타주", "콜라주", "점묘법"), "크레파스의 기름 성분이 물과 섞이지 않는 성질을 이용해요!"),

        // ── 2학년 (16문제): 리듬·박자, 색의 느낌, 다양한 미술 기법 ──
        ArtsQuestionTemplate(2, 2, MathTopic.ART_QUIZ, "동전이나 나뭇잎 위에 종이를 대고 색연필로 문질러 무늬를 베껴 내는 기법은?", "프로타주", listOf("데칼코마니", "점묘법", "수묵화"), "울퉁불퉁한 표면의 질감이 종이에 그대로 나타나요!"),
        ArtsQuestionTemplate(2, 2, MathTopic.ART_QUIZ, "색종이나 잡지 조각을 오려 붙여 하나의 그림으로 완성하는 미술 기법은?", "콜라주", listOf("데칼코마니", "프로타주", "탁본"), "서로 다른 재료를 오려 붙여서 재미있는 장면을 표현해요!"),
        ArtsQuestionTemplate(2, 2, MathTopic.ART_QUIZ, "태양·불꽃처럼 따뜻한 느낌을 주는 색(난색)에 해당하는 것은?", "빨강과 주황", listOf("파랑과 남색", "청록과 하늘색", "검정과 회색"), "따뜻한 색은 활기차고 앞으로 다가오는 느낌을 줘요!"),
        ArtsQuestionTemplate(2, 2, MathTopic.ART_QUIZ, "바다·얼음처럼 차갑고 시원한 느낌을 주는 색(한색)에 해당하는 것은?", "파랑과 청록", listOf("빨강과 노랑", "주황과 분홍", "갈색과 노랑"), "차가운 색은 마음을 차분하고 시원하게 해 줘요!"),
        ArtsQuestionTemplate(2, 2, MathTopic.MUSIC_QUIZ, "입으로 바람을 불어 소리를 내고 손가락으로 구멍을 막아 음을 바꾸는 학교 악기는?", "리코더", listOf("실로폰", "트라이앵글", "캐스터네츠"), "3학년 음악 시간에 가장 먼저 배우는 관악기예요!"),
        ArtsQuestionTemplate(2, 2, MathTopic.MUSIC_QUIZ, "줄을 손가락으로 뜯거나 활로 문질러 소리를 내는 악기는?", "바이올린", listOf("트럼펫", "큰북", "심벌즈"), "4개의 줄을 활로 켜서 아름다운 소리를 내는 현악기예요!"),
        ArtsQuestionTemplate(2, 2, MathTopic.MUSIC_QUIZ, "우리나라 전통 타악기로 한 손에 쥐고 채로 치며 춤을 추는 작은 북은?", "소고", listOf("가야금", "대금", "피리"), "농악이나 탈춤에서 신나게 두드리며 춤을 춰요!"),
        ArtsQuestionTemplate(2, 2, MathTopic.MUSIC_QUIZ, "노래에서 소리를 내지 않고 잠깐 쉬어야 할 때 악보에 그리는 기호는?", "쉼표", listOf("음표", "도돌이표", "높은음자리표"), "쉼표 길이만큼 소리를 멈추고 박자를 세어요!"),
        ArtsQuestionTemplate(2, 2, MathTopic.ART_QUIZ, "미술에서 물감의 3원색(기본이 되는 세 가지 색)은 무엇일까요?", "빨강·노랑·파랑", listOf("초록·보라·주황", "검정·하양·회색", "분홍·하늘·연두"), "이 세 가지 색을 섞어 아주 다양한 색을 만들 수 있어요!"),
        ArtsQuestionTemplate(2, 2, MathTopic.ART_QUIZ, "스케치북을 올려놓고 서서 그림을 그릴 수 있게 받쳐 주는 나무 받침대는?", "이젤", listOf("팔레트", "화선지", "물통"), "화가들이 캔버스를 세워 놓고 그릴 때 사용하는 도구예요!"),
        ArtsQuestionTemplate(2, 2, MathTopic.MUSIC_QUIZ, "한 박자 동안 소리를 내는 가장 기본적인 음표는?", "4분음표(♩)", listOf("온음표", "2분음표", "16분음표"), "까만 머리에 기둥이 하나 달린 '♩'가 4분음표예요!"),
        ArtsQuestionTemplate(2, 2, MathTopic.MUSIC_QUIZ, "두 박자 동안 길게 소리를 내며 머리가 하얗게 비어 있는 음표는?", "2분음표(𝅗𝅥)", listOf("4분음표", "8분음표", "16분음표"), "하얀 머리에 기둥이 하나 달린 음표로 2박자예요!"),
        ArtsQuestionTemplate(2, 2, MathTopic.ART_QUIZ, "자신의 얼굴을 거울로 보고 직접 그린 그림을 무엇이라 할까요?", "자화상", listOf("풍경화", "정물화", "상상화"), "고흐 같은 유명 화가들도 자화상을 많이 남겼어요!"),
        ArtsQuestionTemplate(2, 2, MathTopic.ART_QUIZ, "과일·꽃병·책처럼 움직이지 않는 사물을 놓고 그린 그림은?", "정물화", listOf("풍경화", "인물화", "역사화"), "사물의 모양과 빛·그림자를 자세히 관찰해 그려요!"),
        ArtsQuestionTemplate(2, 2, MathTopic.MUSIC_QUIZ, "오선보 맨 앞에 그려져 음의 높이를 정해 주는 대표적인 기호는?", "높은음자리표(𝄞)", listOf("도돌이표", "쉼표", "세로줄"), "둘째 줄을 '솔'로 정해 주는 예쁜 소용돌이 모양 기호예요!"),
        ArtsQuestionTemplate(2, 2, MathTopic.ART_QUIZ, "산·바다·마을 같은 바깥 경치를 보고 그린 그림은?", "풍경화", listOf("정물화", "자화상", "추상화"), "가까운 것은 크게, 먼 것은 작게 그리면 실감이 나요!"),

        // ── 3학년 (16문제): 음표·쉼표, 색의 3속성, 리코더, 국악 기초 ──
        ArtsQuestionTemplate(3, 3, MathTopic.MUSIC_QUIZ, "4/4박자에서 4박자 동안 길게 소리 내며 기둥이 없는 동그란 음표는?", "온음표", listOf("2분음표", "4분음표", "8분음표"), "기둥 없이 하얀 동그라미 하나로 4박자를 꽉 채워요!"),
        ArtsQuestionTemplate(3, 3, MathTopic.MUSIC_QUIZ, "4분음표의 절반인 반 박자(0.5박자) 동안 소리 내는 꼬리 달린 음표는?", "8분음표(♪)", listOf("온음표", "2분음표", "점2분음표"), "8분음표 두 개(♫)가 모이면 4분음표 한 박자와 같아요!"),
        ArtsQuestionTemplate(3, 3, MathTopic.MUSIC_QUIZ, "2분음표 옆에 점이 붙어 총 3박자 동안 소리 내는 음표는?", "점2분음표", listOf("점4분음표", "온음표", "8분음표"), "점은 원래 음표 길이의 절반을 더해 주므로 2 + 1 = 3박자예요!"),
        ArtsQuestionTemplate(3, 3, MathTopic.MUSIC_QUIZ, "악보에서 특정 구간을 처음으로 돌아가 한 번 더 연주하라는 기호는?", "도돌이표", listOf("늘임표", "이음줄", "붙임줄"), "두 개의 점과 겹세로줄로 표시해 반복 연주를 알려줘요!"),
        ArtsQuestionTemplate(3, 3, MathTopic.ART_QUIZ, "색의 밝고 어두운 정도를 나타내는 색의 속성은 무엇일까요?", "명도", listOf("색상", "채도", "질감"), "하양에 가까울수록 명도가 높고, 검정에 가까울수록 명도가 낮아요!"),
        ArtsQuestionTemplate(3, 3, MathTopic.ART_QUIZ, "색의 맑고 선명한 정도(탁하지 않은 정도)를 나타내는 속성은?", "채도", listOf("명도", "색상", "구도"), "원색은 채도가 높고, 회색이 섞일수록 채도가 낮아져요!"),
        ArtsQuestionTemplate(3, 3, MathTopic.ART_QUIZ, "빨강·노랑·파랑처럼 다른 색과 구별되는 색 고유의 이름을 뜻하는 속성은?", "색상", listOf("명도", "채도", "양감"), "색의 3속성은 색상, 명도, 채도예요!"),
        ArtsQuestionTemplate(3, 3, MathTopic.MUSIC_QUIZ, "우리나라 전통 현악기로 12개의 명주실을 손가락으로 뜯어 연주하는 악기는?", "가야금", listOf("대금", "장구", "꽹과리"), "가야의 가실왕과 우륵이 만든 아름다운 우리나라 대표 현악기예요!"),
        ArtsQuestionTemplate(3, 3, MathTopic.MUSIC_QUIZ, "모래시계 모양의 통 양쪽에 가죽을 대고 궁채와 열채로 치는 국악 타악기는?", "장구", listOf("징", "북", "거문고"), "국악 장단을 이끌어 가는 가장 중심적인 타악기예요!"),
        ArtsQuestionTemplate(3, 3, MathTopic.MUSIC_QUIZ, "대나무로 만들어 가로로 불며 청아하고 시원한 소리를 내는 국악 관악기는?", "대금", listOf("해금", "가야금", "징"), "청공이라는 구멍에 갈대 속껍질(청)을 붙여 특유의 울림을 내요!"),
        ArtsQuestionTemplate(3, 3, MathTopic.ART_QUIZ, "가까이 있는 물체는 크고 진하게, 멀리 있는 물체는 작고 흐리게 그려 공간감을 나타내는 표현법은?", "원근법", listOf("점묘법", "데칼코마니", "콜라주"), "길이나 기찻길이 멀어질수록 한 점으로 모이는 모습도 원근법이에요!"),
        ArtsQuestionTemplate(3, 3, MathTopic.ART_QUIZ, "물체의 밝은 부분과 어두운 부분의 차이를 표현해 입체감을 살리는 것은?", "명암", listOf("배색", "대칭", "패턴"), "빛이 오는 쪽은 밝게, 반대쪽은 어둡게 그림자를 넣어요!"),
        ArtsQuestionTemplate(3, 3, MathTopic.MUSIC_QUIZ, "같은 음높이의 두 음표를 곡선으로 이어 한 번만 소리 내고 길이를 합쳐 연주하는 기호는?", "붙임줄(타이)", listOf("이음줄(슬러)", "스타카토", "도돌이표"), "높이가 같은 두 음을 하나로 길게 이어서 연주해요!"),
        ArtsQuestionTemplate(3, 3, MathTopic.MUSIC_QUIZ, "음표 위나 아래에 작은 점(.)을 찍어 음을 짧고 끊어지게 연주하라는 기호는?", "스타카토", listOf("페르마타", "크레셴도", "레가토"), "통통 튀는 공처럼 짧고 가볍게 끊어서 연주해요!"),
        ArtsQuestionTemplate(3, 3, MathTopic.ART_QUIZ, "먹물과 붓, 화선지를 사용해 먹의 진하고 옅은 농담으로 그리는 우리나라 전통 그림은?", "수묵화", listOf("유화", "아크릴화", "파스텔화"), "먹의 번짐과 여백의 미가 돋보이는 동양화예요!"),
        ArtsQuestionTemplate(3, 3, MathTopic.MUSIC_QUIZ, "아리랑을 부를 때 주로 쓰이는 3박자 계열의 경쾌하고 흥겨운 우리 장단은?", "세마치장단", listOf("진양조장단", "휘모리장단", "행진곡"), "'덩 덩 덕 쿵덕' 하는 아리랑의 대표적인 3분박 3박 장단이에요!"),

        // ── 4학년 (16문제): 국악기·사물놀이, 보색·대비, 전통 미술 ──
        ArtsQuestionTemplate(4, 4, MathTopic.MUSIC_QUIZ, "사물놀이의 네 가지 전통 타악기 구성으로 올바른 것은?", "꽹과리·징·장구·북", listOf("가야금·거문고·대금·해금", "피리·단소·소고·태평소", "실로폰·탬버린·큰북·심벌즈"), "꽹과리(번개), 징(바람), 장구(비), 북(구름)의 자연 소리를 상징해요!"),
        ArtsQuestionTemplate(4, 4, MathTopic.MUSIC_QUIZ, "사물놀이에서 번개 소리에 비유되며 날카롭고 맑은 소리로 전체 장단을 이끄는 악기는?", "꽹과리", listOf("징", "북", "장구"), "상쇠가 꽹과리를 치며 연주의 시작과 끝, 가락 변화를 이끌어요!"),
        ArtsQuestionTemplate(4, 4, MathTopic.MUSIC_QUIZ, "두 줄 사이에 말총 활을 끼워 문질러 애절하고 풍부한 소리를 내는 국악 현악기는?", "해금", listOf("가야금", "거문고", "단소"), "무릎 위에 세워 놓고 연주하는 우리나라 전통 찰현악기예요!"),
        ArtsQuestionTemplate(4, 4, MathTopic.MUSIC_QUIZ, "6개의 줄을 술대라는 작은 대나무 막대로 뜯어 묵직하고 깊은 소리를 내는 국악기는?", "거문고", listOf("가야금", "해금", "피리"), "고구려의 왕산악이 만든 선비들이 사랑한 악기예요!"),
        ArtsQuestionTemplate(4, 4, MathTopic.ART_QUIZ, "색상환에서 서로 마주 보는 위치에 있어 나란히 놓으면 강렬하게 돋보이는 색의 짝은?", "보색(반대색)", listOf("유사색", "무채색", "단색"), "빨강-초록, 파랑-주황, 노랑-보라가 대표적인 보색 관계예요!"),
        ArtsQuestionTemplate(4, 4, MathTopic.ART_QUIZ, "빨간색의 보색(색상환에서 정반대에 있는 색)은 무엇일까요?", "초록색(청록)", listOf("주황색", "노란색", "분홍색"), "크리스마스트리의 빨강과 초록이 서로를 아주 선명하게 돋보이게 해요!"),
        ArtsQuestionTemplate(4, 4, MathTopic.ART_QUIZ, "흰색·회색·검정처럼 색상이 없고 명도만 있는 색을 무엇이라 할까요?", "무채색", listOf("유채색", "보색", "원색"), "채도가 0이며 밝고 어두움(명도)만 존재하는 색이에요!"),
        ArtsQuestionTemplate(4, 4, MathTopic.ART_QUIZ, "조선 시대 서민들의 삶과 소망(복·장수)을 호랑이·까치·모란 등으로 유쾌하게 그린 전통 그림은?", "민화", listOf("초상화", "인상주의", "입체파"), "까치와 호랑이(작호도), 책가도 등이 대표적인 우리 민화예요!"),
        ArtsQuestionTemplate(4, 4, MathTopic.ART_QUIZ, "조선 후기 '씨름', '서당' 등 서민들의 생생한 일상 모습을 풍속화로 그린 화가는?", "김홍도(단원)", listOf("안견", "김정희", "이중섭"), "단원 김홍도는 해학적이고 생동감 넘치는 풍속화로 유명해요!"),
        ArtsQuestionTemplate(4, 4, MathTopic.ART_QUIZ, "조선 후기 '미인도', '단오풍정' 등 섬세하고 화려한 색채의 풍속화를 그린 화가는?", "신윤복(혜원)", listOf("김홍도", "정선", "장승업"), "혜원 신윤복은 여인들의 모습과 도시 풍류를 아름답게 그렸어요!"),
        ArtsQuestionTemplate(4, 4, MathTopic.MUSIC_QUIZ, "악보에서 '점점 세게' 연주하라는 악상 기호는 무엇일까요?", "크레셴도(cresc. / <)", listOf("데크레셴도(>)", "피아노(p)", "포르테(f)"), "소리가 점점 커지도록 왼쪽에서 오른쪽으로 벌어지는 모양(<)이에요!"),
        ArtsQuestionTemplate(4, 4, MathTopic.MUSIC_QUIZ, "악상 기호 'f(포르테)'의 뜻은 무엇일까요?", "세게", listOf("여리게", "매우 여리게", "점점 느리게"), "반대로 'p(피아노)'는 여리게 연주하라는 뜻이에요!"),
        ArtsQuestionTemplate(4, 4, MathTopic.MUSIC_QUIZ, "강강술래나 옹헤야처럼 빠르고 흥겹게 몰아치는 국악 장단은?", "자진모리장단", listOf("진양조장단", "중모리장단", "느린 왈츠"), "신나고 빠른 4박 계열의 국악 장단이에요!"),
        ArtsQuestionTemplate(4, 4, MathTopic.ART_QUIZ, "나무판이나 고무판에 그림을 새기고 잉크를 발라 종이에 여러 장 찍어 내는 미술은?", "판화", listOf("조각", "수채화", "서예"), "한 번 판을 만들면 똑같은 작품을 여러 장 찍을 수 있고 좌우가 반대로 찍혀요!"),
        ArtsQuestionTemplate(4, 4, MathTopic.ART_QUIZ, "전통 한국화에서 매화·난초·국화·대나무를 묶어 부르는 말은?", "사군자", listOf("십장생", "오방색", "삼원색"), "사계절의 고결한 선비 정신을 상징하는 네 가지 식물이에요!"),
        ArtsQuestionTemplate(4, 4, MathTopic.ART_QUIZ, "우리나라 전통 색채인 '오방색'에 해당하는 다섯 가지 색은?", "청·적·황·백·흑", listOf("분홍·보라·연두·하늘·갈색", "금·은·동·철·석", "주황·초록·보라·회색·분홍"), "동(청), 서(백), 남(적), 북(흑), 중앙(황) 다섯 방위를 상징해요!"),

        // ── 5학년 (16문제): 악상·빠르기, 오케스트라, 한국 전통 미술·조형 원리 ──
        ArtsQuestionTemplate(5, 5, MathTopic.MUSIC_QUIZ, "음악의 빠르기 말 중 '빠르게'를 뜻하는 이탈리아어 용어는?", "알레그로(Allegro)", listOf("안단테(Andante)", "아다지오(Adagio)", "라르고(Largo)"), "활기차고 빠르게 연주할 때 쓰는 대표적인 빠르기 말이에요!"),
        ArtsQuestionTemplate(5, 5, MathTopic.MUSIC_QUIZ, "음악의 빠르기 말 중 '걷는 속도로 느리게'를 뜻하는 용어는?", "안단테(Andante)", listOf("알레그로(Allegro)", "프레스토(Presto)", "비바체(Vivace)"), "편안하게 산책하듯 걷는 빠르기로 연주해요!"),
        ArtsQuestionTemplate(5, 5, MathTopic.MUSIC_QUIZ, "오케스트라 악기군 중 입술의 진동으로 소리를 내는 '금관 악기'에 해당하는 것은?", "트럼펫과 호른", listOf("바이올린과 첼로", "플루트와 클라리넷", "팀파니와 심벌즈"), "금속 관으로 만들어져 웅장하고 화려한 소리를 내요!"),
        ArtsQuestionTemplate(5, 5, MathTopic.MUSIC_QUIZ, "오케스트라에서 리드나 취구로 바람을 불어 소리 내는 '목관 악기'에 해당하는 것은?", "클라리넷과 오보에", listOf("트럼펫과 튜바", "비올라와 더블베이스", "마림바와 큰북"), "플루트·오보에·클라리넷·바순이 대표적인 목관 악기예요!"),
        ArtsQuestionTemplate(5, 5, MathTopic.MUSIC_QUIZ, "소리꾼 한 명이 고수의 북장단에 맞춰 노래(창)·말(아니리)·몸짓(너름새)으로 이야기를 들려주는 우리 전통 예술은?", "판소리", listOf("가곡", "시조창", "오페라"), "춘향가·심청가·흥부가 등이 유명하며 유네스코 인류무형문화유산이에요!"),
        ArtsQuestionTemplate(5, 5, MathTopic.MUSIC_QUIZ, "판소리 공연 중 청중이나 고수가 흥을 돋우기 위해 '얼씨구!', '좋다!' 하고 외치는 소리는?", "추임새", listOf("아니리", "너름새", "발림"), "청중도 함께 추임새를 넣으며 공연의 일부가 되는 멋진 문화예요!"),
        ArtsQuestionTemplate(5, 5, MathTopic.MUSIC_QUIZ, "두 개 이상의 서로 다른 성부가 어울려 화음을 이루며 노래하는 형식은?", "합창(중창)", listOf("독창", "제창", "낭송"), "소프라노·알토·테너·베이스 등이 아름다운 화음을 만들어요!"),
        ArtsQuestionTemplate(5, 5, MathTopic.ART_QUIZ, "우리나라 실제 산과 강을 직접 답사해 그린 조선 후기 겸재 정선의 대표작은?", "인왕제색도(금강전도)", listOf("몽유도원도", "모나리자", "별이 빛나는 밤"), "비 갠 뒤 웅장한 인왕산의 모습을 진경산수화로 그렸어요!"),
        ArtsQuestionTemplate(5, 5, MathTopic.ART_QUIZ, "고려 시대에 만들어져 은은한 비취색과 상감 기법으로 세계적인 걸작으로 꼽히는 도자기는?", "고려 청자", listOf("조선 백자", "분청사기", "빗살무늬 토기"), "무늬를 파내고 흰 흙·검은 흙을 메워 넣는 상감 청자가 특히 유명해요!"),
        ArtsQuestionTemplate(5, 5, MathTopic.ART_QUIZ, "순백의 아름다움과 담백한 선비 정신을 담은 조선 시대 대표 도자기는?", "조선 백자", listOf("고려 청자", "신라 토기", "채색 자기"), "달항아리처럼 둥글고 순수한 흰빛이 특징이에요!"),
        ArtsQuestionTemplate(5, 5, MathTopic.ART_QUIZ, "작은 색 점들을 촘촘히 찍어 눈에서 색이 섞여 보이게 그리는 미술 기법은?", "점묘법", listOf("수묵화", "데칼코마니", "프로타주"), "프랑스 화가 조르주 쇠라의 '그랑드 자트 섬의 일요일 오후'가 대표적이에요!"),
        ArtsQuestionTemplate(5, 5, MathTopic.ART_QUIZ, "조형 원리 중 화면의 좌우나 상하가 시각적으로 안정감을 이루는 원리는?", "균형(대칭)", listOf("왜곡", "무질서", "혼란"), "대칭 균형과 비대칭 균형 모두 작품에 안정감을 줘요!"),
        ArtsQuestionTemplate(5, 5, MathTopic.ART_QUIZ, "일상생활에서 쓰는 물건을 더 편리하고 아름답게 계획·설계하는 미술 분야는?", "디자인", listOf("서예", "전각", "벽화"), "제품 디자인, 시각 디자인, 환경 디자인 등이 있어요!"),
        ArtsQuestionTemplate(5, 5, MathTopic.MUSIC_QUIZ, "악상 기호 'mf(메조포르테)'의 뜻으로 알맞은 것은?", "조금 세게", listOf("매우 세게", "매우 여리게", "점점 여리게"), "mp(메조피아노)는 '조금 여리게', mf는 '조금 세게'예요!"),
        ArtsQuestionTemplate(5, 5, MathTopic.ART_QUIZ, "그림에서 실제와 똑같이 그리지 않고 점·선·면·색채만으로 감정이나 생각을 표현하는 미술은?", "추상화", listOf("풍속화", "정물화", "극사실화"), "칸딘스키와 몬드리안이 대표적인 추상 화가예요!"),
        ArtsQuestionTemplate(5, 5, MathTopic.MUSIC_QUIZ, "한 음을 기준으로 '도-미-솔'처럼 세 개의 음을 3도씩 쌓아 올린 화음은?", "3화음(주요 3화음)", listOf("불협화음", "반음계", "단선율"), "으뜸화음(도미솔), 버금딸림화음(파라도), 딸림화음(솔시레)이 대표적이에요!"),

        // ── 6학년 (16문제): 세계 클래식 작곡가, 세계 명화, 현대 미술·건축 ──
        ArtsQuestionTemplate(6, 6, MathTopic.MUSIC_QUIZ, "청력을 잃는 시련 속에서도 '운명 교향곡', '합창 교향곡'을 작곡해 '악성'이라 불리는 작곡가는?", "베토벤", listOf("모차르트", "비발디", "쇼팽"), "9번 교향곡 '환희의 송가'로 인류 평화의 메시지를 남겼어요!"),
        ArtsQuestionTemplate(6, 6, MathTopic.MUSIC_QUIZ, "어린 시절부터 천재적인 재능을 보여 '음악의 신동'이라 불리며 '작은 별 변주곡', '터키 행진곡'을 작곡한 인물은?", "모차르트", listOf("바흐", "슈베르트", "차이콥스키"), "오스트리아 출신으로 수많은 교향곡과 오페라를 남겼어요!"),
        ArtsQuestionTemplate(6, 6, MathTopic.MUSIC_QUIZ, "봄·여름·가을·겨울 사계절의 변화를 바이올린 협주곡 '사계'로 표현한 이탈리아 작곡가는?", "비발디", listOf("베토벤", "브람스", "드뷔시"), "새소리, 폭풍, 겨울 추위까지 악기로 생생하게 묘사했어요!"),
        ArtsQuestionTemplate(6, 6, MathTopic.MUSIC_QUIZ, "'음악의 아버지'라 불리며 바로크 시대 수많은 건반·관현악곡을 남긴 독일 작곡가는?", "바흐", listOf("헨델", "하이든", "리스트"), "G선상의 아리아, 미뉴에트 등으로 유명한 요한 제바스티안 바흐예요!"),
        ArtsQuestionTemplate(6, 6, MathTopic.MUSIC_QUIZ, "아름다운 피아노 곡을 많이 작곡해 '피아노의 시인'이라 불리는 폴란드 출신 작곡가는?", "쇼팽", listOf("베토벤", "모차르트", "비발디"), "녹턴, 강아지 왈츠, 영웅 폴로네이즈 등이 대표작이에요!"),
        ArtsQuestionTemplate(6, 6, MathTopic.MUSIC_QUIZ, "600여 곡의 아름다운 가곡을 작곡해 '가곡의 왕'이라 불리며 '송어', '마왕'을 남긴 작곡가는?", "슈베르트", listOf("쇼팽", "바흐", "차이콥스키"), "피아노 반주와 성악이 어우러진 예술 가곡을 발전시켰어요!"),
        ArtsQuestionTemplate(6, 6, MathTopic.MUSIC_QUIZ, "'백조의 호수', '호두까기 인형' 같은 유명한 발레 음악을 작곡한 러시아 작곡가는?", "차이콥스키", listOf("비발디", "하이든", "슈만"), "화려하고 서정적인 선율로 전 세계인의 사랑을 받아요!"),
        ArtsQuestionTemplate(6, 6, MathTopic.ART_QUIZ, "신비로운 미소를 담은 '모나리자'와 '최후의 만찬'을 그린 르네상스 시대 천재 화가는?", "레오나르도 다 빈치", listOf("빈센트 반 고흐", "파블로 피카소", "클로드 모네"), "미술뿐 아니라 과학·해부학·발명에도 뛰어났던 만능 천재예요!"),
        ArtsQuestionTemplate(6, 6, MathTopic.ART_QUIZ, "'별이 빛나는 밤'과 '해바라기'에서 강렬한 붓 터치와 색채로 감정을 표현한 네덜란드 화가는?", "빈센트 반 고흐", listOf("클로드 모네", "피에트 몬드리안", "폴 세잔"), "후기 인상주의를 대표하며 뜨거운 열정을 화폭에 담았어요!"),
        ArtsQuestionTemplate(6, 6, MathTopic.ART_QUIZ, "빛에 따라 시시각각 변하는 자연의 인상을 '수련', '인상, 해돋이'로 그린 인상주의 대표 화가는?", "클로드 모네", listOf("파블로 피카소", "살바도르 달리", "레오나르도 다 빈치"), "야외에서 빛과 색채의 순간적인 변화를 포착해 그렸어요!"),
        ArtsQuestionTemplate(6, 6, MathTopic.ART_QUIZ, "사물을 여러 시점에서 동시에 바라본 모습을 기하학적으로 분해해 그린 '입체주의(큐비즘)' 창시자는?", "파블로 피카소", listOf("빈센트 반 고흐", "클로드 모네", "미켈란젤로"), "전쟁의 비극을 고발한 '게르니카'와 '우는 여인'이 유명해요!"),
        ArtsQuestionTemplate(6, 6, MathTopic.ART_QUIZ, "우리나라 근현대 화가로 강렬한 필치의 '황소'와 담뱃갑 은지에 그린 '은지화'로 유명한 화가는?", "이중섭", listOf("김홍도", "신윤복", "안견"), "가족에 대한 그리움과 민족의 기상을 황소 그림에 담았어요!"),
        ArtsQuestionTemplate(6, 6, MathTopic.ART_QUIZ, "빨강·파랑·노랑 삼원색과 수직·수평 검은 선만으로 완벽한 조화를 표현한 추상 화가는?", "피에트 몬드리안", listOf("빈센트 반 고흐", "에드바르 뭉크", "레오나르도 다 빈치"), "몬드리안의 기하학적 추상은 현대 건축과 패션 디자인에도 큰 영향을 줬어요!"),
        ArtsQuestionTemplate(6, 6, MathTopic.ART_QUIZ, "인간의 불안과 고독을 강렬한 소용돌이 선으로 표현한 명화 '절규'를 그린 노르웨이 화가는?", "에드바르 뭉크", listOf("클로드 모네", "피카소", "고갱"), "붉은 노을 아래 다리 위에서 귀를 막고 외치는 인물이 인상적이에요!"),
        ArtsQuestionTemplate(6, 6, MathTopic.ART_QUIZ, "텔레비전 모니터를 예술 작품으로 활용해 '비디오 아트의 창시자'라 불리는 한국 출신 세계적 예술가는?", "백남준", listOf("이중섭", "박수근", "김환기"), "기술과 예술을 결합해 전 세계 현대 미술의 새 지평을 열었어요!"),
        ArtsQuestionTemplate(6, 6, MathTopic.MUSIC_QUIZ, "노래·연기·오케스트라 반주·무대 미술이 모두 어우러진 서양의 종합 무대 음악극은?", "오페라", listOf("교향곡", "실내악", "협주곡"), "대사를 대부분 노래(아리아·레치타티보)로 표현하는 화려한 무대 예술이에요!"),

        // ── 음악·미술 커리큘럼 +50% 추가 (+48문제, 학년별 8문제) ──
        // 1학년 (+8)
        ArtsQuestionTemplate(1, 1, MathTopic.ART_QUIZ, "파란색 물감에 하얀색 물감을 섞으면 어떤 색이 될까요?", "하늘색", listOf("보라색", "주황색", "갈색"), "맑은 가을 하늘처럼 밝고 시원한 하늘색이 돼요!"),
        ArtsQuestionTemplate(1, 1, MathTopic.ART_QUIZ, "초록색 물감에 노란색 물감을 많이 섞으면 어떤 색이 될까요?", "연두색", listOf("보라색", "분홍색", "검은색"), "봄날 새싹처럼 밝고 싱그러운 연두색이 만들어져요!"),
        ArtsQuestionTemplate(1, 1, MathTopic.MUSIC_QUIZ, "계이름 '도-레-□-파-솔-라-시-도'에서 빈칸에 들어갈 음은?", "미", listOf("솔", "라", "시"), "세 번째 계이름은 '미'예요!"),
        ArtsQuestionTemplate(1, 1, MathTopic.MUSIC_QUIZ, "양손에 둥근 놋쇠 판을 잡고 크게 맞부딪쳐 '챙!' 소리를 내는 타악기는?", "심벌즈", listOf("트라이앵글", "리코더", "하모니카"), "행진곡이나 클라이맥스에서 시원하게 울려 퍼져요!"),
        ArtsQuestionTemplate(1, 1, MathTopic.ART_QUIZ, "크레파스나 색연필로 종이 위에 여러 가지 선과 도형을 그려 표현하는 기본 활동은?", "그리기(회화)", listOf("합창", "지휘", "연주"), "점·선·면으로 내가 본 것과 상상한 것을 자유롭게 그려요!"),
        ArtsQuestionTemplate(1, 1, MathTopic.MUSIC_QUIZ, "입에 대고 숨을 불거나 들이마시며 여러 구멍으로 멜로디를 연주하는 작은 악기는?", "하모니카", listOf("실로폰", "큰북", "탬버린"), "주머니에 쏙 들어가는 휴대용 리드 악기예요!"),
        ArtsQuestionTemplate(1, 1, MathTopic.ART_QUIZ, "가위와 풀을 이용해 색종이를 접어 학이나 비행기를 만드는 미술 활동은?", "종이접기", listOf("수묵화", "판화", "조각"), "네모난 종이를 접어 멋진 입체 모양을 완성해요!"),
        ArtsQuestionTemplate(1, 1, MathTopic.MUSIC_QUIZ, "학교에서 음악 시간에 다 같이 입을 모아 즐겁게 노래하는 것을 무엇이라 할까요?", "가창(노래 부르기)", listOf("감상", "작곡", "조각"), "바른 자세로 숨을 깊게 쉬고 고운 소리로 노래해요!"),

        // 2학년 (+8)
        ArtsQuestionTemplate(2, 2, MathTopic.MUSIC_QUIZ, "건반을 누르면서 호스로 입바람을 불어 소리를 내는 초등학교 대표 악기는?", "멜로디언(피아니카)", listOf("바이올린", "장구", "심벌즈"), "피아노 건반 모양이라 계이름을 익히기 아주 좋아요!"),
        ArtsQuestionTemplate(2, 2, MathTopic.ART_QUIZ, "손가락에 물감을 직접 묻혀 종이에 찍어 내며 그리는 재미있는 미술 기법은?", "핑거 페인팅", listOf("서예", "탁본", "목판화"), "붓 대신 손가락 끝으로 부드러운 질감을 표현해요!"),
        ArtsQuestionTemplate(2, 2, MathTopic.MUSIC_QUIZ, "금속 막대를 채로 두드려 맑고 영롱한 종소리 같은 멜로디를 내는 악기는?", "철금(메탈로폰)", listOf("우드블록", "캐스터네츠", "큰북"), "나무로 만든 실로폰과 달리 쇠 막대로 만들어 소리가 길게 울려요!"),
        ArtsQuestionTemplate(2, 2, MathTopic.ART_QUIZ, "실이나 털실에 물감을 묻혀 종이 사이에 넣고 당겨 우연한 무늬를 만드는 기법은?", "실 그림(스트링 아트)", listOf("원근법", "점묘법", "정물화"), "실을 잡아당기는 방향에 따라 꽃이나 불꽃 같은 신기한 무늬가 나와요!"),
        ArtsQuestionTemplate(2, 2, MathTopic.MUSIC_QUIZ, "악보에서 다섯 개의 가로줄과 네 개의 칸으로 이루어진 기본 틀을 무엇이라 할까요?", "오선(오선보)", listOf("마디", "세로줄", "쉼표"), "오선 위의 줄과 칸 위치로 음의 높낮이를 나타내요!"),
        ArtsQuestionTemplate(2, 2, MathTopic.ART_QUIZ, "주변에서 볼 수 없는 동화 속 성이나 우주 마을을 머릿속으로 떠올려 그린 그림은?", "상상화", listOf("정물화", "풍경화", "초상화"), "나만의 창의적인 아이디어를 자유롭게 펼쳐 그려요!"),
        ArtsQuestionTemplate(2, 2, MathTopic.MUSIC_QUIZ, "노래에서 '강-약-중강-약'의 리듬으로 행진할 때 주로 쓰는 박자는?", "4/4박자(4박자)", listOf("3/4박자", "6/8박자", "5/4박자"), "한 마디 안에 4분음표가 4개 들어가는 가장 흔한 박자예요!"),
        ArtsQuestionTemplate(2, 2, MathTopic.ART_QUIZ, "물감을 빨대로 '후~' 불어 나뭇가지처럼 퍼지게 만드는 우연의 기법은?", "물감 불기(블로잉)", listOf("프로타주", "모자이크", "조소"), "물감이 사방으로 번지며 살아 있는 나뭇가지 모양이 돼요!"),

        // 3학년 (+8)
        ArtsQuestionTemplate(3, 3, MathTopic.MUSIC_QUIZ, "리코더를 불 때 가장 아름다운 소리를 내기 위한 올바른 호흡과 혀 쓰기는?", "'투(Tu)' 하고 부드럽게 텅잉한다", listOf("최대한 세게 훅 분다", "혀를 쓰지 않고 소리친다", "구멍을 대충 열어 둔다"), "구멍을 손가락 지문으로 꼭 막고 부드럽게 '투' 하고 불어요!"),
        ArtsQuestionTemplate(3, 3, MathTopic.ART_QUIZ, "작은 색종이나 타일 조각을 틈새 없이 촘촘히 붙여 그림을 완성하는 기법은?", "모자이크", listOf("데칼코마니", "수묵화", "프로타주"), "멀리서 보면 작은 조각들이 모여 멋진 하나의 그림이 돼요!"),
        ArtsQuestionTemplate(3, 3, MathTopic.MUSIC_QUIZ, "악보에서 한 마디와 다음 마디를 구분하기 위해 오선에 수직으로 긋는 선은?", "세로줄", listOf("이음줄", "붙임줄", "덧줄"), "곡이 완전히 끝날 때는 굵은 선이 포함된 '끝세로줄'을 그어요!"),
        ArtsQuestionTemplate(3, 3, MathTopic.ART_QUIZ, "만지고 싶을 정도로 거칠거나 매끄러운 물체 표면의 느낌을 미술에서 무엇이라 할까요?", "질감(마티에르)", listOf("명도", "채도", "원근감"), "모래, 천, 나무껍질 등 재료에 따라 다양한 질감을 표현해요!"),
        ArtsQuestionTemplate(3, 3, MathTopic.MUSIC_QUIZ, "음표 위에 반원 안에 점이 찍힌 모양(𝄐)으로 그 음을 2~3배 길게 늘여 연주하라는 기호는?", "늘임표(페르마타)", listOf("스타카토", "도돌이표", "쉼표"), "곡의 끝이나 강조하고 싶은 음을 여운 있게 길게 늘여요!"),
        ArtsQuestionTemplate(3, 3, MathTopic.ART_QUIZ, "서로 다른 높이의 음을 곡선으로 이어 부드럽게 연결해 연주하라는 음악 기호는?", "이음줄(슬러)", listOf("붙임줄", "스타카토", "세로줄"), "같은 음을 잇는 붙임줄과 달리, 높이가 다른 음들을 부드럽게 이어줘요!"),
        ArtsQuestionTemplate(3, 3, MathTopic.MUSIC_QUIZ, "대나무로 만든 짧은 세로 관악기로 5개의 구멍이 있어 초등 고학년 국악 시간에 배우는 악기는?", "단소", listOf("가야금", "장구", "징"), "'중·임·무·황·태' 율명으로 맑고 고운 소리를 내요!"),
        ArtsQuestionTemplate(3, 3, MathTopic.ART_QUIZ, "그림 속 물체가 실제처럼 묵직하고 부피가 있어 보이는 느낌을 무엇이라 할까요?", "양감(입체감)", listOf("색상", "리듬", "평면감"), "명암과 그림자를 잘 넣으면 평면 종이에서도 양감이 살아나요!"),

        // 4학년 (+8)
        ArtsQuestionTemplate(4, 4, MathTopic.MUSIC_QUIZ, "사물놀이에서 바람 소리에 비유되며 크고 웅장하게 길게 울려 퍼지는 둥근 놋쇠 타악기는?", "징", listOf("꽹과리", "장구", "소고"), "부드러운 솜 방망이 채로 쳐서 다른 악기 소리를 감싸 안아요!"),
        ArtsQuestionTemplate(4, 4, MathTopic.ART_QUIZ, "우리나라 전통 수묵화에서 먹과 물에 붓으로 색깔을 은은하게 더해 그린 그림은?", "수묵 담채화", listOf("유화", "점묘화", "팝아트"), "먹의 선과 농담 위에 맑고 옅은 채색을 얹어 우아해요!"),
        ArtsQuestionTemplate(4, 4, MathTopic.MUSIC_QUIZ, "악상 기호 'pp(피아니시모)'의 뜻으로 올바른 것은?", "매우 여리게", listOf("매우 세게", "조금 세게", "점점 빠르게"), "p(여리게)보다 더 조용하고 부드럽게 연주하라는 뜻이에요!"),
        ArtsQuestionTemplate(4, 4, MathTopic.MUSIC_QUIZ, "악상 기호 'ff(포르티시모)'의 뜻으로 올바른 것은?", "매우 세게", listOf("매우 여리게", "점점 느리게", "보통 빠르기로"), "f(세게)보다 훨씬 웅장하고 힘차게 연주해요!"),
        ArtsQuestionTemplate(4, 4, MathTopic.ART_QUIZ, "찰흙·석고·돌·나무 등으로 인물이나 동물의 입체 형상을 깎거나 붙여 만드는 미술은?", "조소(조각과 소조)", listOf("서예", "판화", "수채화"), "깎아 내는 것을 조각, 붙여 빚는 것을 소조라고 해요!"),
        ArtsQuestionTemplate(4, 4, MathTopic.MUSIC_QUIZ, "우리나라 민요 중 '강강술래', '진도 아리랑'처럼 구슬프고 꺾는 소리가 특징인 지역 민요는?", "남도 민요", listOf("경기 민요", "서도 민요", "제주 민요"), "전라도 지역을 중심으로 전해 내려오는 흥과 한이 담긴 민요예요!"),
        ArtsQuestionTemplate(4, 4, MathTopic.ART_QUIZ, "한 가지 색을 중심으로 하양이나 검정을 섞어 밝고 어두운 단계로 조화롭게 꾸미는 배색은?", "단색 배색(명도 대비)", listOf("보색 대비", "무채색", "원색 혼합"), "차분하고 통일감 있는 세련된 느낌을 줘요!"),
        ArtsQuestionTemplate(4, 4, MathTopic.ART_QUIZ, "사람들의 시선을 끌어 행사나 캠페인을 효과적으로 알리기 위해 그림과 짧은 글로 만드는 시각 디자인은?", "포스터", listOf("정물화", "풍속화", "자화상"), "핵심 주제가 한눈에 들어오도록 강렬한 색과 간결한 문구를 써요!"),

        // 5학년 (+8)
        ArtsQuestionTemplate(5, 5, MathTopic.MUSIC_QUIZ, "오케스트라에서 바이올린·비올라·첼로·더블베이스가 속한 악기군은?", "현악기", listOf("금관 악기", "목관 악기", "타악기"), "오케스트라에서 가장 많은 인원을 차지하며 풍부한 선율을 이끌어요!"),
        ArtsQuestionTemplate(5, 5, MathTopic.MUSIC_QUIZ, "음악에서 '점점 느리게' 연주하라는 빠르기 말은?", "리타르단도(rit.)", listOf("알레그로", "크레셴도", "프레스토"), "곡이 끝날 무렵 자연스럽게 속도를 늦출 때 자주 쓰여요!"),
        ArtsQuestionTemplate(5, 5, MathTopic.MUSIC_QUIZ, "두 사람 이상이 같은 가락을 시간 차이를 두고 쫓아가며 부르는 노래 형식('산바람 강바람' 등)은?", "돌림노래(카논)", listOf("독창", "제창", "판소리"), "먼저 부른 파트를 다음 파트가 뒤따라가며 아름다운 어울림을 만들어요!"),
        ArtsQuestionTemplate(5, 5, MathTopic.ART_QUIZ, "우리나라 전통 회화에서 불로장생을 상징하는 해·산·물·소나무·학·거북 등 열 가지를 그린 그림은?", "십장생도", listOf("사군자", "풍속화", "책가도"), "건강과 오래 살기를 기원하며 병풍 등에 아름답게 그렸어요!"),
        ArtsQuestionTemplate(5, 5, MathTopic.ART_QUIZ, "조선 시대 책과 문방구, 도자기 등을 책장에 정갈하게 놓은 모습을 그린 전통 민화는?", "책가도(책거리)", listOf("작호도", "산수화", "인물화"), "학문을 숭상하고 공부를 잘하기 바라는 마음을 담았어요!"),
        ArtsQuestionTemplate(5, 5, MathTopic.ART_QUIZ, "빛의 3원색(빨강·초록·파랑, RGB)을 모두 합치면 어떤 색의 빛이 될까요?", "하얀색(백색광)", listOf("검은색", "갈색", "회색"), "물감은 섞을수록 어두워지지만, 빛은 섞을수록 밝아져 흰빛이 돼요!"),
        ArtsQuestionTemplate(5, 5, MathTopic.MUSIC_QUIZ, "우리나라 전통 국악에서 12율명 중 가장 기준이 되는 첫 번째 음은?", "황종(黃鐘)", listOf("임종", "태주", "무역"), "단소 운지법에서도 '황·태·중·임·남' 5음계를 기본으로 배워요!"),
        ArtsQuestionTemplate(5, 5, MathTopic.ART_QUIZ, "여러 장의 그림을 연속으로 빠르게 보여 주어 움직이는 것처럼 만드는 영상 예술은?", "애니메이션", listOf("판화", "조각", "서예"), "초당 24장 이상의 정지 화면이 이어져 생생한 움직임을 만들어요!"),

        // 6학년 (+8)
        ArtsQuestionTemplate(6, 6, MathTopic.MUSIC_QUIZ, "독주 악기(피아노·바이올린 등)와 오케스트라가 서로 대화하듯 함께 연주하는 대규모 기악곡은?", "협주곡(콘체르토)", listOf("독주곡", "가곡", "행진곡"), "비발디의 '사계'가 대표적인 바이올린 협주곡이에요!"),
        ArtsQuestionTemplate(6, 6, MathTopic.MUSIC_QUIZ, "오케스트라가 연주하는 4악장 구성의 웅장한 대규모 관현악곡은?", "교향곡(심포니)", listOf("자장가", "동요", "왈츠"), "베토벤의 5번 '운명', 9번 '합창' 교향곡이 세계적으로 유명해요!"),
        ArtsQuestionTemplate(6, 6, MathTopic.MUSIC_QUIZ, "종묘에서 조선 역대 왕과 왕비의 제사를 지낼 때 연주하던 음악과 춤으로 유네스코 세계유산인 것은?", "종묘 제례악", listOf("사물놀이", "농악", "아리랑"), "장엄하고 품격 있는 궁중 음악과 일무(춤)가 어우러져요!"),
        ArtsQuestionTemplate(6, 6, MathTopic.ART_QUIZ, "통조림 캔이나 유명인 사진처럼 대중문화의 이미지를 화려한 실크스크린으로 표현한 팝아트 대표 작가는?", "앤디 워홀", listOf("레오나르도 다 빈치", "미켈란젤로", "고흐"), "'캠벨 수프 캔'과 '마릴린 먼로' 연작으로 현대 미술을 바꿨어요!"),
        ArtsQuestionTemplate(6, 6, MathTopic.ART_QUIZ, "소박한 화강암 질감으로 '빨래터', '나무와 두 여인' 등 한국 서민의 따뜻한 일상을 그린 근현대 화가는?", "박수근", listOf("이중섭", "김홍도", "신윤복"), "물감을 여러 번 덧칠해 돌처럼 우툴두툴한 독창적 질감을 만들었어요!"),
        ArtsQuestionTemplate(6, 6, MathTopic.ART_QUIZ, "수많은 푸른 점들을 캔버스 가득 찍어 우주와 고향의 그리움을 노래한 한국 추상미술 거장은?", "김환기", listOf("안견", "정선", "장승업"), "대표작 '어디서 무엇이 되어 다시 만나랴'가 한국 미술의 자랑이에요!"),
        ArtsQuestionTemplate(6, 6, MathTopic.ART_QUIZ, "르네상스 시대 '다비드 상'과 시스티나 성당의 '천지창조' 벽화를 남긴 거장은?", "미켈란젤로", listOf("피카소", "모네", "뭉크"), "조각·회화·건축 모두에 뛰어났던 르네상스 3대 거장 중 한 명이에요!"),
        ArtsQuestionTemplate(6, 6, MathTopic.ART_QUIZ, "스페인 바르셀로나의 '사그라다 파밀리아 성당'처럼 자연의 곡선을 건축에 담아낸 천재 건축가는?", "안토니 가우디", listOf("에펠", "레오나르도 다 빈치", "몬드리안"), "140년 넘게 지어지고 있는 세계에서 가장 독창적인 성당이에요!")
    )

    private val byGrade: Map<Int, List<ArtsQuestionTemplate>> = (1..6).associateWith { g ->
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
