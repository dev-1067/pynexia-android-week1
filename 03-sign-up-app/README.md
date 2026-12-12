# Sign-Up App

Week 1, project 3 of the Pynexia Android Development cohort (12 Dec 2026).

A registration form with per-field validation that hands the account details to
a confirmation screen through Intent extras.

## What it covers

| Requirement | Where it is implemented |
|---|---|
| Form layout | five `TextInputLayout` fields plus a terms checkbox |
| Form validation | `SignUpValidator`, one function per rule |
| Error display | `TextInputLayout.setError`, cleared again on the next keystroke |
| Intent with data | name, email and phone passed to `WelcomeActivity` as extras |
| Screen navigation | `FLAG_ACTIVITY_CLEAR_TOP` on the way back, so the filled form is not restored |

## The rules

| Field | Rule |
|---|---|
| Full name | at least 3 characters, letters and spaces only |
| Email | must match `Patterns.EMAIL_ADDRESS` |
| Mobile | 10 digits, starting with 6, 7, 8 or 9 |
| Password | at least 8 characters, with a letter and a number |
| Confirm password | must equal the password |
| Terms | must be ticked |

## Why the validator is a separate object

`SignUpValidator` touches no views and keeps no state. Each rule returns either
`Valid` or `Invalid(messageRes)`, so the activity only has to copy messages onto
the right field. It also means every rule runs on submit rather than stopping at
the first failure, so the user sees all their mistakes at once instead of fixing
them one at a time.

## Built with

Kotlin, XML layouts, Android Studio, View Binding, Material 3.
`minSdk 24`, `targetSdk 34`.

## How to run

1. Open the `03-sign-up-app` folder in Android Studio.
2. Let Gradle sync.
3. Run on an emulator or a device.
