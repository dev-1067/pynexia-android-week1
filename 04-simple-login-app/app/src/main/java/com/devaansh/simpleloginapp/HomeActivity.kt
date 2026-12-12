package com.devaansh.simpleloginapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.devaansh.simpleloginapp.databinding.ActivityHomeBinding

/** The screen behind the login. Shows who is signed in and offers a log out. */
class HomeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHomeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val email = intent.getStringExtra(EXTRA_EMAIL).orEmpty()
        binding.textSignedInAs.text = email
        binding.textAvatar.text = email.take(1).uppercase()

        binding.buttonLogout.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }
    }

    companion object {
        const val EXTRA_EMAIL = "extra_email"
    }
}
