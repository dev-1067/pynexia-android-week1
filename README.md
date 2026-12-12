# Pynexia Android Internship — Week 1

Four hands-on projects for **Week 1: Android UI Fundamentals, Intents & User
Input Handling**, Android Development cohort of 12 Dec 2026.

Each folder is a self-contained Android Studio project. Open the folder itself,
not this one, as the Gradle project.

| # | Project | Difficulty | What it demonstrates |
|---|---|---|---|
| 1 | [Splash Screen App](01-splash-screen-app) | Easy | Activity lifecycle, Handler delay, Intent navigation, view animations |
| 2 | [BMI Calculator](02-bmi-calculator) | Easy | Input handling, event listeners, conditional logic, dynamic calculation |
| 3 | [Sign-Up App](03-sign-up-app) | Medium | Multi-field form validation, error display, passing data through Intent extras |
| 4 | [Simple Login App](04-simple-login-app) | Easy | Credential validation, conditional navigation, back-stack handling |

## Common setup

All four projects share the same configuration:

- **Language:** Kotlin, with XML layouts
- **UI:** Material 3 components, View Binding (no `findViewById`)
- **`minSdk`** 24, **`targetSdk`** 34, **`compileSdk`** 34
- **Gradle:** Kotlin DSL (`.kts`), Android Gradle Plugin 8.5.2, Kotlin 1.9.24

## Running any project

1. Open the project folder in Android Studio (File → Open).
2. Wait for the Gradle sync to finish; it downloads the SDK pieces it needs.
3. Press Run on an emulator or a connected device.

Each project ships the Gradle wrapper, so from the command line inside a
project folder:

```
gradlew assembleDebug      # build the debug APK
gradlew test               # run the unit tests
```

Gradle 8.14, via the committed wrapper. Needs a JDK 17 and an Android SDK with
platform 34 and build-tools 34.0.0; Android Studio supplies both.

## Tests

All four projects have JUnit tests over the logic that does not depend on the
Android framework — 25 tests in total:

| Project | Tests | Covers |
|---|---|---|
| Splash Screen App | 10 | log ordering, clearing, and the rotation round trip |
| BMI Calculator | 5 | the four WHO band boundaries, and one worked example |
| Sign-Up App | 6 | name, phone, password and confirmation rules |
| Simple Login App | 4 | credential matching, including case handling |

Run them with `gradlew test` inside a project folder, or from Android Studio by
right-clicking the `test` source set.

## A note on how these are written

The logic that can be separated from the UI has been: `LifecycleLog`,
`BmiCategory`, `SignUpValidator` and `DemoAccount` are plain Kotlin with no view
references, so each rule can be read and tested on its own, and the activities
are left with the single job of moving values between the screen and those
rules — receiving a callback, carrying a Bundle, showing an error.

The validation runs every rule before returning rather than stopping at the
first failure, so a user sees all of their mistakes at once rather than fixing
them one submit at a time.

---

Devaansh Sharma — Android Development Intern, Pynexia Tech (Cohort 12 Dec 2026)
