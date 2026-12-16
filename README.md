# PES2012 Native Android

An independent, offline-first native Android football-game foundation targeting Android 16 and ARM64 devices.

## Current status
This repository starts a clean-room Android application and native C++ foundation. It is **not** a working port of Konami's original PES 2012 executable, assets, teams, commentary, or gameplay. Those proprietary materials are not included. The project can only integrate game data/assets that the user is legally entitled to use.

## Target device
- Samsung Galaxy A53 (SM-A536E), Exynos 1280, Mali GPU
- Android 16 / API 36
- ARM64 (arm64-v8a)
- Vulkan capability probe; runtime support must be verified on the actual device

## Build
Open with Android Studio or run:
`gradle :app:assembleDebug`

The GitHub Actions workflow builds the debug APK for arm64-v8a.

## Roadmap
1. Android 16 app shell and native bridge
2. Vulkan device/instance capability detection
3. Native rendering and pitch prototype
4. Player movement, ball physics, match rules and touch controls
5. Menus, teams and legal user-provided content
6. Realistic licensed player likenesses, facial animation and coach/technical-area presentation\n7. VAR review flow: goal/offside, penalty, direct red-card and mistaken-identity reviews with replay UI\n8. Performance profiling on the Galaxy A53

A successful CI build does not prove that the APK has been tested on a physical Galaxy A53. Player likenesses, VAR logic, coach models and animations remain roadmap items until implemented and tested; menu entries only describe planned features.
