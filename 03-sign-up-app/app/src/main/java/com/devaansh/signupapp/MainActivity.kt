package com.devaansh.signupapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.isVisible
import androidx.core.widget.doAfterTextChanged
import com.devaansh.signupapp.SignUpValidator.Result
import com.devaansh.signupapp.databinding.ActivityMainBinding
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout

/**
 * The sign-up form.
 *
 * Every field is validated on submit; the first invalid field is focused so the
 * user is taken straight to the problem. When everything passes, the details
 * are handed to [WelcomeActivity] as Intent extras.
 */
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.buttonSignUp.setOnClickListener { submit() }

        // Each field clears its own error the moment the user edits it.
        clearErrorWhileTyping(binding.inputName, binding.layoutName)
        clearErrorWhileTyping(binding.inputEmail, binding.layoutEmail)
        clearErrorWhileTyping(binding.inputPhone, binding.layoutPhone)
        clearErrorWhileTyping(binding.inputPassword, binding.layoutPassword)
        clearErrorWhileTyping(binding.inputConfirmPassword, binding.layoutConfirmPassword)

        binding.checkTerms.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) binding.textTermsError.isVisible = false
        }
    }

    private fun submit() {
        val name = binding.inputName.textValue()
        val email = binding.inputEmail.textValue()
        val phone = binding.inputPhone.textValue()
        val password = binding.inputPassword.textValue()
        val confirmation = binding.inputConfirmPassword.textValue()

        // Every rule runs, so the user sees all of their mistakes at once
        // instead of fixing them one submit at a time.
        val failures = listOf(
            binding.layoutName to SignUpValidator.validateName(name),
            binding.layoutEmail to SignUpValidator.validateEmail(email),
            binding.layoutPhone to SignUpValidator.validatePhone(phone),
            binding.layoutPassword to SignUpValidator.validatePassword(password),
            binding.layoutConfirmPassword to
                SignUpValidator.validateConfirmPassword(password, confirmation)
        ).onEach { (layout, result) ->
            layout.error = (result as? Result.Invalid)?.let { getString(it.messageRes) }
        }.filter { (_, result) -> result is Result.Invalid }

        val termsAccepted = binding.checkTerms.isChecked
        binding.textTermsError.isVisible = !termsAccepted

        if (failures.isNotEmpty()) {
            // Send focus to the first problem so the user is not left hunting.
            failures.first().first.editText?.requestFocus()
            return
        }
        if (!termsAccepted) return

        startActivity(
            Intent(this, WelcomeActivity::class.java)
                .putExtra(WelcomeActivity.EXTRA_NAME, name)
                .putExtra(WelcomeActivity.EXTRA_EMAIL, email)
                .putExtra(WelcomeActivity.EXTRA_PHONE, phone)
        )
    }

    private fun clearErrorWhileTyping(field: TextInputEditText, layout: TextInputLayout) {
        field.doAfterTextChanged { layout.error = null }
    }

    private fun TextInputEditText.textValue(): String = text?.toString()?.trim().orEmpty()
}
