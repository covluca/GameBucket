# GameBucket

A Kotlin Multiplatform prototype for keeping a bucket list of games to play and finish.

<!-- Screenshot/GIF placeholder: capture a search, adding a game, and the resulting bucket list; avoid showing account or API information. -->

## Why I built it

GameBucket started as a Shipaton 2026 project to help players collect and organize the games they want to play, including custom entries for games that aren't in a catalog.

## My role

I worked on the project in this repository. The repository does not describe individual contributions or a team breakdown.

## The interesting part

Game search and a personal list need different data sources. The shared repository combines RAWG search through a Ktor client with a local Room-backed game list, mapping each into the app's game model. Custom games can be added to the backlog without a catalog result. A recommendation service uses genres from completed or highly rated games to find suggestions; this is a simple heuristic, not an AI model.

The project also includes a mock billing service. The WebAssembly platform module uses an in-memory database, so do not assume its list persists after a reload. This is a prototype; platform-specific features may differ.

## Tech

Kotlin Multiplatform, Compose Multiplatform, Ktor, Room, Koin and the RAWG API. The repository contains Android and web targets.

## Build or run

With a compatible JDK, Android SDK and Android Studio installed, clone the project and run the commands documented in its original README:

```sh
git clone https://github.com/covluca/GameBucket.git
cd GameBucket
./gradlew :androidApp:assembleDebug
```

For the web development server, the documented commands are:

```sh
./gradlew :webApp:wasmJsBrowserDevelopmentRun
# Alternative JS target:
./gradlew :webApp:jsBrowserDevelopmentRun
```

These commands have not been independently build-tested. Search uses the RAWG API; review and configure its API access before sharing or deploying. The repository currently has a key hard-coded in the shared app module; treat it as exposed and replace it with an appropriately restricted configuration.
