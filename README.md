# 💯 토익 빈출 단어장 (Android App)

Jetpack Compose와 Kotlin을 사용하여 개발한 네이티브 안드로이드 영어 단어장 앱입니다. 100개의 토익 빈출 단어를 효율적으로 학습할 수 있도록 다양한 기능을 구현했습니다.

---

## ✨ 주요 기능 (Key Features)

* **플래시 카드 UI:** 단어를 탭하여 뜻을 확인하는 플래시 카드 인터페이스
* **학습 상태 저장 (북마크):** `SharedPreferences`를 사용해 '외운 단어' 상태를 앱을 껐다 켜도 영구적으로 저장합니다.
* **단어 필터링:** '전체 단어', '외운 단어', '미외운 단어' 3가지 상태로 필터링하여 볼 수 있습니다.
* **단어 섞기 (Shuffle):** 'Replay' 버튼을 눌러 현재 목록의 순서를 무작위로 섞어 학습 효과를 높입니다.
* **동적 애니메이션:**
    * **카드 전환:** 다음/이전 단어로 넘어갈 때 부드러운 슬라이드 효과 적용
    * **뜻 표시:** 뜻이 나타날 때 페이드 인/아웃 효과 적용
* **가독성 높은 예문:** 예문 속의 학습 단어를 **굵게(Bold)** 표시하여 가독성을 높였습니다.

---

## 🛠️ 사용된 기술 (Tech Stack)

* **Language:** Kotlin
* **UI:** Jetpack Compose (Material 3)
* **State Management:** `remember`, `mutableStateOf`, `LaunchedEffect`
* **Animation:** `AnimatedContent`, `AnimatedVisibility`
* **Data:** Local JSON (`assets`), `SharedPreferences` (학습 상태 저장)
* **Parsing:** `Gson`

---
