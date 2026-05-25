# AGENTS.md

## Project overview

Jet Coffe (`id.my.osa.jetcoffe`) — a single-module Android app using Jetpack Compose + Material 3. Early stage: no ViewModel, no DI, no networking, no database. Hardcoded dummy data in `model/` package.

## Build toolchain

- Gradle 9.2.1 (Kotlin DSL), AGP 9.0.1, Kotlin 2.0.21
- Gradle Daemon requires JDK 21 (see `gradle/gradle-daemon-jvm.properties`)
- Java source/target compatibility: 11
- `compileSdk = 36`, `minSdk = 24`, `targetSdk = 36`
- Compose compiler plugin: `org.jetbrains.kotlin.plugin.compose`

## Key commands

```bash
# Build debug APK
./gradlew assembleDebug

# Run unit tests
./gradlew test

# Run instrumented tests (requires connected device/emulator)
./gradlew connectedAndroidTest

# Lint check
./gradlew lint
```

No custom scripts, CI workflows, or task runners exist. No detekt/ktlint configured.

## Module layout

Single `:app` module. All source lives under `app/src/main/java/id/my/osa/jetcoffe/`.

| Path | Purpose |
|------|---------|
| `MainActivity.kt` | Entry point, `NavigationSuiteScaffold` with 3 destinations (HOME, FAVORITES, PROFILE) |
| `model/` | Data classes + hardcoded lists (`Category.kt`, `Menu.kt`) |
| `ui/theme/` | Compose theme: colors (`CoffeeBrown #886345`), typography, Material 3 dynamic color |

Only HOME screen has real content. FAVORITES and PROFILE are placeholder destinations.

## Conventions & quirks

- UI strings are in **Indonesian** (e.g. "Cari kopi pilihanmu!", currency in Rp). `strings.xml` is Indonesian, not English.
- All image assets are `.webp` format in `res/drawable/` (banner, 4 menu images, 8 category icons).
- Compose BOM manages all Compose dependency versions (`2025.07.00` in `libs.versions.toml`). Don't set individual Compose versions.
- `android.nonTransitiveRClass=true` — R class references must be fully qualified per module.
- No product flavors. Only `debug` and `release` build types.
- Release build has minification disabled and ProGuard rules fully commented out.
- No architecture patterns yet (no ViewModel, no Repository, no Navigation component library). Navigation is manual via enum state in `MainActivity`.
