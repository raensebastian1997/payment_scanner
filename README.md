TRackerRn is an Android-only Kotlin Compose application.

The app uses MVVM:

- `androidApp/src/main/kotlin/com/isma/trackerrn/data`: local data models and repository implementations.
- `androidApp/src/main/kotlin/com/isma/trackerrn/domain`: domain models, repository contracts, and use cases.
- `androidApp/src/main/kotlin/com/isma/trackerrn/ui`: Compose screens, UI state, theme, and ViewModels.
- `androidApp/src/main/kotlin/com/isma/trackerrn/navigation`: app routes.

The Android app no longer depends on the previous shared KMP module for models,
UI, or business logic.

### Running

Use the `androidApp` run configuration in Android Studio, or run:

```bash
./gradlew :androidApp:assembleDebug
```

### Development Notes

Kotlin files in the Android app do not hot reload only from `Ctrl+S`. Use Android
Studio Live Edit/Apply Changes when available, or rerun the `androidApp`
configuration after code changes.
