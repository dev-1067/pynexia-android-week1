package com.devaansh.simpleloginapp

/**
 * The single hard-coded account this demo accepts.
 *
 * A real app would check credentials against a server and would never keep a
 * password in the source. This project is about input handling and navigation,
 * so the check is deliberately local and the credentials are printed on the
 * login screen for anyone reviewing the app.
 */
object DemoAccount {

    const val EMAIL = "demo@pynexia.com"
    const val PASSWORD = "Pynexia@2026"

    /** Email match is case-insensitive; the password is compared exactly. */
    fun matches(email: String, password: String): Boolean =
        email.equals(EMAIL, ignoreCase = true) && password == PASSWORD
}
