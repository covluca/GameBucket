---
sessionId: session-260801-151818-tey3
---

# Requirements

### Overview & Goals
Build "GameBucket", a gaming bucket list application for the Shipaton 2026 Influencer Award. The app allows users to save, organize, complete, rate, and share their gaming journey, featuring both mainstream and indie/custom games.

### Scope
- **In Scope**:
    - Game search via RAWG API.
    - Adding custom games (Indies/Personal).
    - Organization by status (Backlog, Playing, Completed).
    - Rating and reviewing games.
    - AI-powered recommendations.
    - Social sharing of games and lists.
    - RevenueCat integration for Ad-free and Custom Themes.
- **Out of Scope**:
    - Multiplayer features or social network (focus on sharing).
    - Direct game purchasing/launching.
    - Multi-device sync (beyond what RevenueCat/Platform provides).

### User Stories
- **As a gamer**, I want to search for games and add them to my backlog so I don't forget what to play next.
- **As an indie fan**, I want to manually add games that aren't in major databases.
- **As a completionist**, I want to mark games as finished and rate them to track my progress.
- **As a social player**, I want to share my bucket list with friends to show off my progress.
- **As a premium user**, I want to enjoy an ad-free experience and customize the app with unique themes.


# Technical Design

### Current Implementation
The project is a fresh KMP template with Compose Multiplatform, targeting Android and Web. It uses standard Android libraries but lacks a data persistence layer and specialized KMP libraries.

### Key Decisions
- **Data Persistence**: **Room Multiplatform** for local storage, ensuring offline capability and fast access.
- **Game Discovery**: **RAWG API** for rich metadata, supplemented by a **Custom Game Entry** system to support indie titles.
- **Monetization**: **RevenueCat** for entitlement management, focusing on "Ad-Free" and "UI Customization" tiers.
- **AI Logic**: A local or lightweight API-based recommendation engine that analyzes genres and tags of the user's "Highly Rated" games to suggest similar titles.

### Architecture Diagram
```mermaid
graph TD
    UI[Compose Multiplatform UI] --> VM[Shared ViewModels]
    VM --> UC[UseCases]
    UC --> Repo[GameRepository]
    Repo --> API[RAWG API / Ktor]
    Repo --> DB[Room Database]
    Repo --> Reco[Recommendation Engine]
    Repo --> RC[RevenueCat SDK]
```

### Proposed Changes
- **Shared Module**:
    - `data`: Ktor client, Room DAO/Entities, Repository implementation.
    - `domain`: UseCases (GetRecommendations, SaveGame, ShareList), Models.
    - `presentation`: ViewModels for Search, Bucket, and Settings.
    - `ui`: Common Compose components and screen layouts.
- **Android Module**:
    - MainActivity setup for Navigation.
    - RevenueCat Android initialization.
- **Web Module**:
    - Web-specific platform implementations for storage (if needed) and sharing.

### File Structure
- `shared/src/commonMain/kotlin/org/covluca/gamebucket/`
    - `data/`
        - `local/`: `GameDatabase`, `GameDao`
        - `remote/`: `RawgService`, `KtorClient`
    - `domain/`: `models/`, `usecases/`
    - `ui/`: `screens/`, `components/`, `theme/`


# Testing

### Validation Approach
- **Unit Testing**: Test the `GameRepository` with mocked API and DB to ensure data flow and custom game support.
- **UI Testing**: Use Compose Multiplatform testing to verify Search and Bucket List interactions.
- **QA Integration**: Use `android-qa-agent` to run scenarios: "Add game from search", "Add custom game", "Rate and filter list".

### Key Scenarios
- **The Backlog Loop**: Search for "Elden Ring", add to Backlog, verify it appears in the list.
- **Indie Support**: Add a game named "My Secret Indie", verify it saves correctly despite no API metadata.
- **Premium Check**: Purchase "Pro" via RevenueCat, verify ads disappear and theme selector unlocks.


# Delivery Steps

### ✓ Step 1: Project Foundation & Architecture Setup
Setup the core KMP architecture and essential dependencies.
- Update `libs.versions.toml` with Ktor, Room, Koin, Navigation, and Coil.
- Configure `shared/build.gradle.kts` for Multiplatform Room and Ktor.
- Implement the basic DI container using Koin.
- Define the `Game` and `BucketList` data models in `commonMain`.

### ✓ Step 2: Data Layer: Game Search & Persistence
Implement game discovery and local storage for the bucket list.
- Set up `RemoteDataSource` with Ktor for RAWG API integration.
- Implement `LocalDataSource` using Room to store games (API-sourced and custom).
- Create `GameRepository` to handle data fetching and persistence.
- Add "Add Custom Game" functionality to the repository.

### ✓ Step 3: UI Development: Bucket List & Search
Build the primary user interface using Compose Multiplatform.
- Implement `BucketListViewModel` to manage UI state.
- Create `BucketListScreen` to display, filter, and organize games (Backlog, Playing, Completed).
- Create `SearchScreen` for finding games via API.
- Create `GameDetailScreen` with rating and status update controls.
- Implement `AddCustomGameDialog`.

### ✓ Step 4: AI Recommendations & Social Sharing
Implement AI-based suggestions and social sharing features.
- Build a `RecommendationService` that suggests games based on user's list genres/tags.
- Implement social sharing logic (Share as Text/Image or deep link).
- Add "Rating" and "Review" components to games.

### ✓ Step 5: Monetization & Premium Features
Integrate RevenueCat for monetization and implement premium features.
- Set up RevenueCat SDK for Android and Web.
- Implement a `BillingViewModel` to handle purchases and entitlement status.
- Add premium features: Ad-free experience (simulated/actual ad slots) and Custom UI Themes.
- Create a `SettingsScreen` for subscription management and theme selection.