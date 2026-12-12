# Simple Login App

Week 1, project 4 of the Pynexia Android Development cohort (12 Dec 2026).

An email and password sign-in screen that validates both fields, checks them
against a demo account and moves to a home screen on success.

## What it covers

| Requirement | Where it is implemented |
|---|---|
| Text input | two `TextInputLayout` fields, email and password keyboards |
| Validation | format and length checks before any credentials check runs |
| Event listeners | button click, IME Done action, text watchers that clear errors |
| Conditional navigation | explicit `Intent` to `HomeActivity`, only on a match |
| Passing data | the signed-in email travels as an Intent extra |

## Demo account

```
demo@pynexia.com
Pynexia@2026
```

There is a "Fill these in" button on the login screen so the app can be tested
without typing them.

## Two decisions worth noting

**Validation runs before the credentials check.** A malformed email reads as
"that is not an email address" rather than "wrong password", which is the more
useful message.

**A failed sign-in says only "email or password is incorrect".** Naming which
half was wrong would confirm to an attacker which addresses have accounts.

The password is hard-coded in `DemoAccount.kt`, which no real app should do. The
brief for this project is input handling and navigation, not authentication, so
the check is local on purpose and the credentials are printed on screen for
anyone reviewing it.

## Built with

Kotlin, XML layouts, Android Studio, View Binding, Material 3.
`minSdk 24`, `targetSdk 34`.

## How to run

1. Open the `04-simple-login-app` folder in Android Studio.
2. Let Gradle sync.
3. Run on an emulator or a device.
