package com.devaansh.simpleloginapp

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.view.inputmethod.EditorInfo
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.getSystemService
import androidx.core.view.isVisible
import androidx.core.widget.doAfterTextChanged
import android.view.inputmethod.InputMethodManager
import com.devaansh.simpleloginapp.databinding.ActivityLoginBinding

/**
 * Login screen.
 *
 * The form is validated field by field first. Only once both fields are
 * well-formed are the credentials checked, so a typo in the email reads as
 * "that is not an email" rather than "wrong password".
 */
class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.buttonLogin.setOnClickListener { attemptLogin() }

        binding.inputEmail.doAfterTextChanged {
            binding.layoutEmail.error = null
            binding.textLoginError.isVisible = false
        }
        binding.inputPassword.doAfterTextChanged {
            binding.layoutPassword.error = null
            binding.textLoginError.isVisible = false
        }

        // Pressing Done on the keyboard submits, same as tapping the button.
        binding.inputPassword.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_DONE) {
                attemptLogin()
                true
            } else {
                false
            }
        }

        binding.buttonFillDemo.setOnClickListener {
            binding.inputEmail.setText(DemoAccount.EMAIL)
            binding.inputPassword.setText(DemoAccount.PASSWORD)
        }
    }

    private fun attemptLogin() {
        val email = binding.inputEmail.text?.toString()?.trim().orEmpty()
        val password = binding.inputPassword.text?.toString().orEmpty()

        val emailError = when {
            email.isEmpty() -> R.string.error_email_required
            !Patterns.EMAIL_ADDRESS.matcher(email).matches() -> R.string.error_email_format
            else -> null
        }
        val passwordError = when {
            password.isEmpty() -> R.string.error_password_required
            password.length < MIN_PASSWORD_LENGTH -> R.string.error_password_short
            else -> null
        }

        binding.layoutEmail.error = emailError?.let(::getString)
        binding.layoutPassword.error = passwordError?.let(::getString)

        if (emailError != null) {
            binding.inputEmail.requestFocus()
            return
        }
        if (passwordError != null) {
            binding.inputPassword.requestFocus()
            return
        }

        hideKeyboard()

        if (!DemoAccount.matches(email, password)) {
            // Shown as one message for the whole form: naming which half was
            // wrong would tell an attacker which emails are registered.
            binding.textLoginError.isVisible = true
            return
        }

        startActivity(
            Intent(this, HomeActivity::class.java)
                .putExtra(HomeActivity.EXTRA_EMAIL, email)
        )
        // Remove the login screen so Back from Home leaves the app.
        finish()
    }

    private fun hideKeyboard() {
        val view = currentFocus ?: return
        getSystemService<InputMethodManager>()
            ?.hideSoftInputFromWindow(view.windowToken, 0)
        view.clearFocus()
    }

    private companion object {
        const val MIN_PASSWORD_LENGTH = 6
    }
}
