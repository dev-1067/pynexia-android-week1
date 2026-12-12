# Splash Screen App

Week 1, project 1 of the Pynexia Android Development cohort (12 Dec 2026).

A branded splash screen that animates in, waits for a fixed delay and then moves
to the main activity on its own.

## What it covers

| Requirement | Where it is implemented |
|---|---|
| App logo | `res/drawable/ic_splash_logo.xml`, a vector drawable |
| Splash animation | `res/anim/logo_entry.xml` and `res/anim/text_fade_in.xml` |
| Delay | `Handler(Looper.getMainLooper()).postDelayed(...)` in `SplashActivity` |
| Automatic navigation | explicit `Intent` to `MainActivity`, then `finish()` |
| Activity lifecycle | `MainActivity` records every callback and shows them on screen |
| Screen navigation | splash is removed from the back stack with `finish()` |

## Built with

Kotlin, XML layouts, Android Studio, View Binding, Material 3.
`minSdk 24`, `targetSdk 34`.

## How to run

1. Open the `01-splash-screen-app` folder in Android Studio.
2. Let Gradle sync.
3. Run on an emulator or a device.

## Notes

The pending navigation is stored in a field and cancelled in `onDestroy()`. If it
were posted as a plain lambda it could still fire after the activity was gone and
crash the app when the user leaves during the 2.5 second delay.
