# BMI Calculator

Week 1, project 2 of the Pynexia Android Development cohort (12 Dec 2026).

Takes a height in centimetres and a weight in kilograms and reports the Body
Mass Index with its WHO category.

## What it covers

| Requirement | Where it is implemented |
|---|---|
| Input handling | two `TextInputEditText` fields restricted to `numberDecimal` |
| Event listeners | `setOnClickListener` on calculate and reset, `doAfterTextChanged` to clear errors |
| Conditional statements | `BmiCategory.of()` maps a value onto one of four bands |
| Dynamic calculation | `bmi = weight / (height / 100) ^ 2`, formatted to one decimal |
| Health category | Underweight, Normal, Overweight, Obese, each with its own colour and note |

## Validation

Both fields are checked before the method returns, so two empty boxes produce
two errors rather than one. A value is rejected when it is empty, not a number,
or outside a plausible range (50–260 cm, 10–400 kg). The range check is what
catches a weight typed into the height box, which a plain empty check misses.

## Built with

Kotlin, XML layouts, Android Studio, View Binding, Material 3.
`minSdk 24`, `targetSdk 34`.

## How to run

1. Open the `02-bmi-calculator` folder in Android Studio.
2. Let Gradle sync.
3. Run on an emulator or a device.
