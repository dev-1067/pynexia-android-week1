package com.devaansh.signupapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.devaansh.signupapp.databinding.ActivityWelcomeBinding

/**
 * Confirmation screen. Reads the account details out of the Intent that
 * started it and plays them back, which proves the data survived the hop
 * between activities.
 */
class WelcomeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityWelcomeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityWelcomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val name = intent.getStringExtra(EXTRA_NAME).orEmpty()
        val email = intent.getStringExtra(EXTRA_EMAIL).orEmpty()
        val phone = intent.getStringExtra(EXTRA_PHONE).orEmpty()

        binding.textGreeting.text = getString(R.string.welcome_greeting, name.substringBefore(' '))
        binding.textEmail.text = email
        binding.textPhone.text = getString(R.string.phone_with_code, phone)
        binding.textAvatar.text = name.take(1).uppercase()

        binding.buttonDone.setOnClickListener {
            // Clear the form from the back stack so Back does not reopen a
            // completed sign-up with the password still filled in.
            startActivity(
                Intent(this, MainActivity::class.java)
                    .addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP)
            )
            finish()
        }
    }

    companion object {
        const val EXTRA_NAME = "extra_name"
        const val EXTRA_EMAIL = "extra_email"
        const val EXTRA_PHONE = "extra_phone"
    }
}
