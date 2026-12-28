# 🚀 에듀몬스터(EduMonster) Google Play 스토어 출시 가이드

## 1. 앱 기본 식별 정보
- **앱 이름**: 에듀몬스터 (EduMonster)
- **패키지 ID (`applicationId`)**: `com.kms0701.edumonster` *(첫 업로드 후 변경 불가)*
- **버전**: `1.0.0` (`versionCode = 1`)
- **최소/타겟 SDK**: `minSdk = 26` (Android 8.0) / `targetSdk = 35` (Android 15)
- **문의 이메일**: `koyuote1024@gmail.com`

---

## 2. 빌드 산출물 위치
Gradle 빌드(`gradle assembleRelease bundleRelease`) 완료 후 생성되는 파일입니다.
- **Google Play 업로드용 (필수 — AAB)**:
  `app/build/outputs/bundle/release/EduMonster-v1.0.0-release.aab`
- **직접 설치/테스트용 (서명된 Release APK)**:
  `app/build/outputs/apk/release/EduMonster-v1.0.0-release.apk`
- **디버그 테스트용 (Debug APK)**:
  `app/build/outputs/apk/debug/EduMonster-v1.0.0-debug.apk`

> ⚠️ **중요 (키스토어 백업)**
> `release-keys/edumonster-upload.jks`와 `keystore.properties`는 보안상 `.gitignore`에 포함되어 GitHub에 올라가지 않습니다.
> **반드시 안전한 개인 클라우드(Google Drive 등)나 USB에 백업해 두세요!** 분실 시 향후 앱 업데이트 서명에 문제가 생길 수 있습니다. (Play 앱 서명 사용 시 재설정 요청 가능)

---

## 3. 스토어 등록 에셋 (준비 완료)
`store-assets/` 폴더에 Google Play 규격에 맞게 생성되어 있습니다.
- **앱 아이콘 (512×512 PNG)**: `store-assets/play-store-icon-512x512.png`
- **그래픽 이미지 / Feature Graphic (1024×500 PNG)**: `store-assets/play-store-feature-1024x500.png`
- **휴대전화 스크린샷 (최소 2장 필요)**: 앱을 에뮬레이터나 스마트폰에서 실행한 뒤 홈 화면, 배틀 화면, 꾸미기 상점, 미니게임 화면 등 2~8장을 캡처하여 업로드하세요.

---

## 4. 개인정보처리방침 URL 활성화 (GitHub Pages — 무료)
`docs/privacy-policy.html` 파일이 저장소에 포함되어 있습니다.
1. GitHub 저장소(`https://github.com/kms0701/kms`) → **Settings** → **Pages** 이동
2. **Source**: `Deploy from a branch` 선택
3. **Branch**: `main` / 폴더: `/docs` 선택 후 **Save**
4. 1~2분 후 아래 주소를 Google Play Console **개인정보처리방침 URL**에 입력:
   `https://kms0701.github.io/kms/privacy-policy.html`

---

## 5. 스토어 등록정보 문구 (복사해서 바로 사용)

### 간단한 설명 (80자 이내)
`초등 1~6학년을 위한 100% 오프라인 학습 RPG! 57종 캐릭터와 12개 과목 몬스터 배틀!`

### 자세한 설명
```text
🐱⚔️ 공부하면서 즐기는 초등학생 맞춤 오프라인 학습 RPG, 에듀몬스터(EduMonster)!

인터넷 연결 없이도, 광고 없이도, 언제 어디서나 안전하게 즐길 수 있는 초등 1~6학년 전 과목 학습 게임입니다.

✨ 주요 특징
• 12개 초등 교과 커리큘럼: 수학(연산·서술형·시계·도형), 과학, 영어, 한자, 동물, 세계 수도·국기, 역사·인물, 사자성어·속담, 국어, 사회, 음악·미술, 안전·생활
• 학년별 맞춤 난이도: 1~6학년 선택에 따라 문제 난이도가 자동 조절됩니다.
• 57종의 귀여운 캐릭터: 고양이, 강아지, 토끼, 동물 친구, 음식 믹스(만두·다람쥐 등), 상상속 동물까지! 캐릭터를 누르면 24가지 랜덤 리액션과 효과음이 나와요.
• 다채로운 꾸미기 & 장비 염색: 모자 20종, 얼굴 장식 15종, 망토 색상 18종, 무기·방패·목걸이·모자 염색 강화까지!
• 재미있는 미니게임 6종: 하트가 소진되어도 기억력 카드, 곤충 맞추기, 퍼즐 등 미니게임으로 즐겁게 재충전!
• 잔잔한 배경음악 & 다채로운 효과음: 승리의 팡파르 노래와 승리 포즈, 생동감 있는 전투 액션!
• 부모님 안심 기능: 완전 오프라인, 광고 없음, 결제 없음, 플레이 시간 제한 및 과목별 학습 통계 확인 가능!
```

---

## 6. Google Play Console 업로드 체크리스트
1. **Google Play Console**([play.google.com/console](https://play.google.com/console)) 가입 (개발자 등록비 1회 $25)
2. **앱 만들기** → 앱 이름 `에듀몬스터`, 기본 언어 `한국어`, 유형 `게임`, 무료 선택
3. **앱 콘텐츠 (필수 설문 작성)**:
   - **개인정보처리방침**: `https://kms0701.github.io/kms/privacy-policy.html`
   - **광고**: `아니요, 앱에 광고가 포함되어 있지 않습니다`
   - **앱 액세스 권한**: `특수 액세스 권한 없이 모든 기능 사용 가능`
   - **콘텐츠 등급 (IARC)**: 교육/캐주얼 게임 설문 완료 → 전체이용가(All Ages)
   - **타겟층 및 콘텐츠 (Google Play 가족 정책)**:
     - 타겟 연령층: 만 6~8세, 만 9~12세 (초등학생 포함) 선택
     - *주의*: 완전 오프라인·무광고·무수집 앱이므로 가족 정책 심사에 매우 유리합니다.
   - **데이터 보안 (Data Safety)**:
     - "앱에서 필수 사용자 데이터 유형을 수집하거나 공유하나요?" → **아니요**
4. **프로덕션 (또는 비공개 테스트)** → 새 버전 만들기:
   - Play 앱 서명(Play App Signing) 사용 동의
   - `EduMonster-v1.0.0-release.aab` 업로드
   - 출시 노트 작성 후 **검토 및 출시**
   - *(개인 개발자 신규 계정의 경우, 프로덕션 출시 전 12명 이상 14일 비공개 테스트 요건이 적용될 수 있습니다.)*

---

## 7. 다음 업데이트 시 버전 올리기
`app/build.gradle.kts` 상단의 `appVersionCode`와 `appVersionName`을 올린 뒤 다시 `gradle bundleRelease`를 실행하면 새 버전 AAB가 생성됩니다.
```kotlin
val appVersionCode = 2
val appVersionName = "1.0.1"
```
