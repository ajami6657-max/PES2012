# PES2012 Native Android

An independent, offline-first native Android football-game foundation targeting Android 16 and ARM64 devices.

## Current status
This is a clean-room Android application and native C++ foundation, **not** a complete port of Konami's PES 2012 executable or its proprietary assets and gameplay. Only content the user is legally entitled to use may be integrated.

## Target device
- Samsung Galaxy A53 (SM-A536E), Exynos 1280, Mali GPU
- Android 16 / API 36; ARM64 (arm64-v8a)
- Vulkan capability probe; runtime support must be verified on the actual device

## Gameplay direction
The intended match feel is **inspired by PES 2013**: responsive player control, close ball control, manual defending, varied passing and shooting, and a broadcast-style camera. This is a clean-room design target, not a copy of Konami code, animations, or proprietary assets. See `assets/gameplay/pes2013_style.json`.

## Build
Open with Android Studio or run `gradle :app:assembleDebug`. GitHub Actions builds an ARM64 debug APK.

## Roadmap
1. Android app shell and native bridge
2. Vulkan device/instance capability detection
3. Native 3D pitch, camera and lighting
4. Player locomotion, ball physics and PES 2013-inspired control feel
5. Passing, shooting, dribbling, tackling, goalkeeper behavior and match rules
6. Touch controls, tactics, replay and camera settings
7. Teams and legally usable game data/assets
8. Licensed player likenesses, facial animation and coach presentation
9. VAR review flow and replay UI
10. Performance profiling on the Galaxy A53

A successful CI build does not prove physical-device testing. The 3D match engine, player likenesses, VAR logic, coach models and animations remain unimplemented until completed and tested. Existing menu entries do not mean those systems are operational.
