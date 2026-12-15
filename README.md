# Reelog

A movie diary and watchlist app built with **Kotlin Multiplatform** and **Compose Multiplatform** on top of the [TMDB API](https://www.themoviedb.org/). Find films, keep a watchlist, log what you watched with a rating and a note, and see your year in numbers.

<p align="center">
  <img src="docs/screenshots/discover.jpg" width="24%" alt="Discover screen" />
  <img src="docs/screenshots/details.jpg" width="24%" alt="Film details" />
  <img src="docs/screenshots/search.jpg" width="24%" alt="Search results" />
  <img src="docs/screenshots/watchlist.jpg" width="24%" alt="Watchlist" />
</p>
<p align="center">
  <img src="docs/screenshots/diary.jpg" width="24%" alt="Watched diary grouped by month" />
  <img src="docs/screenshots/stats.jpg" width="24%" alt="Yearly stats" />
  <img src="docs/screenshots/about.jpg" width="24%" alt="About screen with theme switch" />
</p>

## Features

- **Discover**: trending films this week, films now in cinemas, and the next film from your watchlist.
- **Search**: debounced search over TMDB with loading, empty and error states.
- **Film details**: backdrop, overview, runtime, genres and rating, with watchlist and "Mark as watched" actions.
- **Watchlist**: saved offline, sortable by date added or release year.
- **Diary**: log a film with a half-star rating, a watch date and a short note. Entries are grouped by month; long-press deletes one.
- **Stats**: films watched, hours watched, average rating, top genres and films per month, for any year in your diary.
- **Light and dark theme**: follows the system or a choice saved on the About screen.

## Tech stack

| Area | Libraries |
| --- | --- |
| UI | Compose Multiplatform, Material 3, Navigation Compose, Coil 3 |
| Architecture | MVVM, StateFlow, clean architecture (data / domain / presentation) |
| Networking | Ktor Client, kotlinx.serialization |
| Persistence | Room (KMP, bundled SQLite) with auto-migrations, DataStore Preferences |
| Dependency injection | Koin |
| Dates | kotlinx-datetime |
| Testing | JUnit, Koin module verification |

## Architecture

```mermaid
flowchart LR
    UI["Compose screens"] --> VM["ViewModels (StateFlow)"]
    VM --> Domain["Domain: models, repository interfaces, pure logic"]
    Data["Data: Ktor + TMDB, Room, DataStore, mappers"] -. implements .-> Domain
    Data --> TMDB[("TMDB API")]
    Data --> DB[("Room database")]
```

Dependencies point inwards: `presentation → domain ← data`. The domain layer has no Android, Ktor or Room imports, so logic such as the yearly stats calculation is plain Kotlin and easy to test.

Each layer has its own model: TMDB responses are DTOs, Room rows are entities, and the rest of the app works with domain models. Mappers sit at the edges of the data layer.

```
shared/src/commonMain/kotlin/com/dusanstoiljkovic/reelog/
├── core/        # networking, DI modules, theme, shared UI components, settings
└── movie/
    ├── data/          # MovieApi, DTOs, Room entities and DAOs, mappers, repositories
    ├── domain/        # Movie, DiaryEntry, repository interfaces, calculateStats()
    └── presentation/  # discover, search, details, watchlist, diary, stats
```

Platform-specific code uses `expect`/`actual`: the HTTP engine (OkHttp / Darwin), the Room database location, the DataStore file path and system bar colours.

### Design decisions

- **Room for diary data, DataStore for settings.** The diary is relational and queried as `Flow`s; the theme setting is one key-value pair.
- **Schema changes through Room auto-migrations**, with exported schemas in `shared/schemas`, so existing installs keep their data.
- **Watch dates are stored as UTC midnight** of the chosen day, which matches what the date picker returns and keeps dates stable across time zones.
- **No theme flash on start.** DataStore reads asynchronously, so the theme state starts as `null` and the splash screen stays up until the saved choice is loaded.

## Getting started

1. Get a free API Read Access Token from [TMDB](https://www.themoviedb.org/settings/api).
2. Add it to `local.properties` in the project root (the file is git-ignored):

   ```properties
   TMDB_API_TOKEN=your_token_here
   ```

3. Open the project in Android Studio and run the `androidApp` configuration.

The shared code targets Android and iOS; the iOS app (`iosApp`) has not been built and tested yet.

## Tests

```bash
./gradlew :androidApp:testDebugUnitTest   # Koin dependency graph verification
./gradlew :shared:testAndroidHostTest     # shared unit tests
```

## Roadmap

- **For you**: personalised recommendations from a Ktor backend (PostgreSQL, Exposed, Flyway) that syncs the diary. In progress.
- Unit tests for stats calculation and mappers.
- iOS build.

## Privacy

Your watchlist and diary are stored only on your device. The app sends search queries and film IDs to TMDB and nothing else.

## Attribution

This product uses the TMDB API but is not endorsed or certified by TMDB. Film data and images come from [The Movie Database (TMDB)](https://www.themoviedb.org/).

## Author

Dušan Stoiljković · [GitHub](https://github.com/DusanStoiljkovic) · [LinkedIn](https://www.linkedin.com/in/dusan-stoiljkovic-508a51235/)