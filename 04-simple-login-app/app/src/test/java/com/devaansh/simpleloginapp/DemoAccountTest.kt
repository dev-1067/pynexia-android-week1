package com.devaansh.simpleloginapp

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class DemoAccountTest {

    @Test
    fun `correct credentials are accepted`() {
        assertTrue(DemoAccount.matches(DemoAccount.EMAIL, DemoAccount.PASSWORD))
    }

    @Test
    fun `email is matched without regard to case`() {
        assertTrue(DemoAccount.matches("DEMO@Pynexia.com", DemoAccount.PASSWORD))
    }

    @Test
    fun `password is matched exactly`() {
        assertFalse(DemoAccount.matches(DemoAccount.EMAIL, DemoAccount.PASSWORD.lowercase()))
    }

    @Test
    fun `wrong email or empty input is rejected`() {
        assertFalse(DemoAccount.matches("someone@example.com", DemoAccount.PASSWORD))
        assertFalse(DemoAccount.matches("", ""))
    }
}
