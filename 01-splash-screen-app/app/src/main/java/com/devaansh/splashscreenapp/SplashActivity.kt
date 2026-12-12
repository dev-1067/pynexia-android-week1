package com.devaansh.splashscreenapp

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.animation.AnimationUtils
import androidx.appcompat.app.AppCompatActivity
import com.devaansh.splashscreenapp.databinding.ActivitySplashBinding

/**
 * The first screen the app shows.
 *
 * It displays the app logo, plays a short entry animation, waits for a fixed
 * delay and then hands over to [MainActivity] through an explicit Intent.
 * The splash is removed from the back stack so pressing Back from the main
 * screen leaves the app instead of returning here.
 */
class SplashActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySplashBinding

    /** Handler bound to the main looper; used for the timed navigation. */
    private val handler = Handler(Looper.getMainLooper())

    /**
     * Held in a field rather than passed as a lambda so that the pending
     * callback can be cancelled in [onDestroy]. Without this the Intent could
     * fire after the activity has already been torn down.
     */
    private val navigateToMain = Runnable {
        startActivity(Intent(this, MainActivity::class.java))
        finish()
        crossFadeToNextScreen()
    }

    /**
     * Cross-fades into the next screen.
     *
     * API 34 replaced [overridePendingTransition] with `overrideActivityTransition`,
     * so both are kept: the new call where it exists, the old one on the older
     * devices this app still supports down to `minSdk 24`.
     */
    @Suppress("DEPRECATION")
    private fun crossFadeToNextScreen() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
            overrideActivityTransition(
                OVERRIDE_TRANSITION_OPEN,
                android.R.anim.fade_in,
                android.R.anim.fade_out,
            )
        } else {
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySplashBinding.inflate(layoutInflater)
        setContentView(binding.root)

        playEntryAnimation()
        handler.postDelayed(navigateToMain, SPLASH_DELAY_MS)
    }

    /** Scales and fades the logo in, then fades the two text lines in behind it. */
    private fun playEntryAnimation() {
        binding.imageLogo.startAnimation(
            AnimationUtils.loadAnimation(this, R.anim.logo_entry)
        )
        val textFade = AnimationUtils.loadAnimation(this, R.anim.text_fade_in)
        binding.textAppName.startAnimation(textFade)
        binding.textTagline.startAnimation(textFade)
    }

    override fun onDestroy() {
        // Drop the queued navigation so it cannot run against a dead activity.
        handler.removeCallbacks(navigateToMain)
        super.onDestroy()
    }

    private companion object {
        /** How long the splash stays on screen, in milliseconds. */
        const val SPLASH_DELAY_MS = 2500L
    }
}
