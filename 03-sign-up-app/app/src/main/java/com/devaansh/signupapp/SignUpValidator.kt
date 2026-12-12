package com.devaansh.signupapp

import android.util.Patterns

/**
 * All the form rules in one place.
 *
 * The validator holds no Android views and no state, so each rule can be
 * reasoned about (and unit tested) on its own, and the activity is left with
 * nothing but the job of moving errors onto the screen.
 */
object SignUpValidator {

    const val MIN_NAME_LENGTH = 3
    const val MIN_PASSWORD_LENGTH = 8
    const val PHONE_LENGTH = 10

    /** Letters, spaces, hyphens and apostrophes; no digits or symbols. */
    private val NAME_PATTERN = Regex("^[\\p{L} .'-]+\$")

    /** Indian mobile numbers: ten digits starting with 6, 7, 8 or 9. */
    private val PHONE_PATTERN = Regex("^[6-9][0-9]{9}\$")

    fun validateName(input: String): Result = when {
        input.isBlank() -> Result.Invalid(R.string.error_name_required)
        input.length < MIN_NAME_LENGTH -> Result.Invalid(R.string.error_name_short)
        !NAME_PATTERN.matches(input) -> Result.Invalid(R.string.error_name_characters)
        else -> Result.Valid
    }

    fun validateEmail(input: String): Result = when {
        input.isBlank() -> Result.Invalid(R.string.error_email_required)
        !Patterns.EMAIL_ADDRESS.matcher(input).matches() -> Result.Invalid(R.string.error_email_format)
        else -> Result.Valid
    }

    fun validatePhone(input: String): Result = when {
        input.isBlank() -> Result.Invalid(R.string.error_phone_required)
        !PHONE_PATTERN.matches(input) -> Result.Invalid(R.string.error_phone_format)
        else -> Result.Valid
    }

    fun validatePassword(input: String): Result = when {
        input.isEmpty() -> Result.Invalid(R.string.error_password_required)
        input.length < MIN_PASSWORD_LENGTH -> Result.Invalid(R.string.error_password_short)
        input.none(Char::isDigit) -> Result.Invalid(R.string.error_password_digit)
        input.none(Char::isLetter) -> Result.Invalid(R.string.error_password_letter)
        else -> Result.Valid
    }

    fun validateConfirmPassword(password: String, confirmation: String): Result = when {
        confirmation.isEmpty() -> Result.Invalid(R.string.error_confirm_required)
        confirmation != password -> Result.Invalid(R.string.error_confirm_mismatch)
        else -> Result.Valid
    }

    /** The outcome of one rule: either it passed, or it failed with a message. */
    sealed interface Result {
        data object Valid : Result
        data class Invalid(val messageRes: Int) : Result
    }
}
