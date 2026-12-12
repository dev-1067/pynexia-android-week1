package com.devaansh.signupapp

import com.devaansh.signupapp.SignUpValidator.Result
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Covers the rules that do not touch the Android framework.
 *
 * `validateEmail` is left out on purpose: it delegates to
 * `android.util.Patterns`, which is stubbed out in local unit tests and would
 * make the result meaningless without Robolectric.
 */
class SignUpValidatorTest {

    private fun messageOf(result: Result): Int =
        (result as Result.Invalid).messageRes

    @Test
    fun `name accepts ordinary and multi-word names`() {
        assertTrue(SignUpValidator.validateName("Devaansh Sharma") is Result.Valid)
        assertTrue(SignUpValidator.validateName("Ana") is Result.Valid)
        assertTrue(SignUpValidator.validateName("Mary-Jane O'Neill") is Result.Valid)
    }

    @Test
    fun `name rejects blanks, short names and digits`() {
        assertEquals(R.string.error_name_required, messageOf(SignUpValidator.validateName("   ")))
        assertEquals(R.string.error_name_short, messageOf(SignUpValidator.validateName("Jo")))
        assertEquals(R.string.error_name_characters, messageOf(SignUpValidator.validateName("User123")))
    }

    @Test
    fun `phone accepts ten digits starting six to nine`() {
        assertTrue(SignUpValidator.validatePhone("9876543210") is Result.Valid)
        assertTrue(SignUpValidator.validatePhone("6000000000") is Result.Valid)
    }

    @Test
    fun `phone rejects wrong length and wrong leading digit`() {
        assertEquals(R.string.error_phone_required, messageOf(SignUpValidator.validatePhone("")))
        assertEquals(R.string.error_phone_format, messageOf(SignUpValidator.validatePhone("98765")))
        assertEquals(R.string.error_phone_format, messageOf(SignUpValidator.validatePhone("98765432101")))
        assertEquals(R.string.error_phone_format, messageOf(SignUpValidator.validatePhone("5876543210")))
        assertEquals(R.string.error_phone_format, messageOf(SignUpValidator.validatePhone("98765abcde")))
    }

    @Test
    fun `password needs eight characters with a letter and a number`() {
        assertTrue(SignUpValidator.validatePassword("Secret123") is Result.Valid)
        assertEquals(R.string.error_password_required, messageOf(SignUpValidator.validatePassword("")))
        assertEquals(R.string.error_password_short, messageOf(SignUpValidator.validatePassword("Ab1")))
        assertEquals(R.string.error_password_digit, messageOf(SignUpValidator.validatePassword("OnlyLetters")))
        assertEquals(R.string.error_password_letter, messageOf(SignUpValidator.validatePassword("12345678")))
    }

    @Test
    fun `confirmation must match exactly`() {
        assertTrue(SignUpValidator.validateConfirmPassword("Secret123", "Secret123") is Result.Valid)
        assertEquals(
            R.string.error_confirm_required,
            messageOf(SignUpValidator.validateConfirmPassword("Secret123", ""))
        )
        assertEquals(
            R.string.error_confirm_mismatch,
            messageOf(SignUpValidator.validateConfirmPassword("Secret123", "secret123"))
        )
    }
}
