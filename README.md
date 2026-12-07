# TenYearDiary
share what happened today with your diary. 
see what happened up to ten years ago.
TenYearDiary(가칭)은 10년 일기의 디지털화를 통해 사용자가 오늘의 있었던 일을 짧은 글로 정리하고 10년 전의 오늘 있었던 일을 돌아볼 수 있게 하는 모바일 앱입니다.
## 기획의도

//## 개발기간

## 서비스 아키텍처
TenYearDiary/
│
├── data/
│   ├── DiaryEntity.kt
│   ├── DiaryDao.kt
│   ├── DiaryDatabase.kt
│   └── DiaryRepository.kt
│
├── domain/
│   └── DiaryUseCase.kt
│
├── ui/
│   ├── MainScreen.kt
│   ├── WriteScreen.kt
│   └── HistoryScreen.kt
│
└── MainActivity.kt
## 주 사용 기술
<summary>Frontend/UI</summary>
<details>
- Jetpack Compose: UI
</details>

<summary>Backend</summary>
<details>
- Kotlin(ver): 개발 언어
- SQLite: 데이터베이스
</details>

<summary>개발환경</summary>
<details>
- VS Code: 주 코드 편집
- Android Studio: SDK, 에뮬레이터, 빌드 관리
- Gradle: 빌드 시스템
- Git
- GitHub
</details>

## 주요 기능
1. 기록 작성
  - 오늘 날짜 자동 표시
  - 50자 이내 일기 작성
2. 기록 저장
  - Room 데이터베이스에 저장
  - 앱을 종료해도 기록 유지
3. 기록 조회
  - 특정 월/일을 기준으로 과거 10년까지의 기록을 조회, 연도 순으로 표시
4. 기록 수정 및 삭제
  - 기존 일기 수정
  - 기존 일기 삭제
5. 달력 화면
  - 날짜별 기록 여부 표시
  - 날짜 선택 시 해당 날짜의 10년 기록 조회
## 기술적 의사결정
## Trouble Shooting
## 향후 개선 계획
## 유저 피드백

### Entity Relationship Diagram
### 데이터베이스 구조
|항목|자료형|설명|
|---|---|---|
|id|Long 또는 Int|기록 식별자|
|date|String|날짜(YYYY-MM-DD)|
|content|String|일기 내용|
