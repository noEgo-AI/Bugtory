# Bugtory
- (2025-03-08 ~ 2025-05-20)
- Bugtory는 Kotlin Multiplatform과 Compose Multiplatform을 사용하여 개발된 크로스 플랫폼 버그 리포팅 애플리케이션입니다. Android, iOS, Web, Desktop을 지원합니다.
- 창업동아리 활동에서 MVP를 만들기 위해 진행했던, 최초의 kotlin 프로젝트.

## 주요 기능

- QR 코드 스캐닝을 통한 빠른 버그 리포팅
- 크로스 플랫폼 지원 (Android, iOS, Web, Desktop)
- 실시간 메시지 전송
- 직관적인 사용자 인터페이스

## 프로젝트 구조

* `/composeApp` - 모든 플랫폼에서 공유되는 Compose Multiplatform 코드
  - `commonMain` - 모든 플랫폼에서 공통으로 사용되는 코드
  - `androidMain` - Android 전용 코드 (카메라, ML Kit 바코드 스캐닝 포함)
  - `iosMain` - iOS 전용 코드
  - `desktopMain` - Desktop 전용 코드
  - `wasmJsMain` - Web 전용 코드

* `/iosApp` - iOS 애플리케이션 진입점

## 기술 스택

- **Kotlin Multiplatform** - 크로스 플랫폼 개발
- **Compose Multiplatform** - UI 프레임워크
- **CameraX** - Android 카메라 기능
- **ML Kit** - 바코드/QR 코드 인식
- **Kotlinx DateTime** - 날짜/시간 처리
- **Coroutines** - 비동기 처리

## 빌드 및 실행

### Android
```bash
./gradlew :composeApp:assembleDebug
```

### iOS
Xcode에서 `iosApp` 프로젝트를 열고 빌드

### Desktop
```bash
./gradlew :composeApp:run
```

### Web
```bash
./gradlew :composeApp:wasmJsBrowserDevelopmentRun
```

## 개발 환경

- **Android Studio** 또는 **IntelliJ IDEA**
- **Xcode** (iOS 개발 시)
- **JDK 11** 이상

## 라이선스

이 프로젝트는 개인 프로젝트입니다.
