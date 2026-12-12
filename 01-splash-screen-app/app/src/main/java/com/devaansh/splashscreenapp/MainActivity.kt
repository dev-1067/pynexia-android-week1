package com.devaansh.splashscreenapp

import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import com.devaansh.splashscreenapp.databinding.ActivityMainBinding
import java.text.SimpleDateFormat
import java.util.Locale

/**
 * Home screen reached from the splash.
 *
 * Every lifecycle callback is recorded and shown on screen, which makes the
 * order of onCreate -> onStart -> onResume (and the reverse on exit) visible
 * while the app is running. The log survives a rotation through
 * [onSaveInstanceState].
 *
 * The log itself lives in [LifecycleLog], a plain class with no view
 * references, so its behaviour is unit-tested. What is left here is the part
 * only an Activity can do: receive the callbacks and carry the Bundle.
 */
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    /** Formatted with the device's locale, so the clock reads naturally. */
    private val lifecycleLog = LifecycleLog(
        timeFormat = SimpleDateFormat(LifecycleLog.TIME_PATTERN, Locale.getDefault()),
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        savedInstanceState?.getStringArrayList(KEY_LOG)?.let(lifecycleLog::restoreFrom)
        record("onCreate")

        binding.buttonClearLog.setOnClickListener {
            lifecycleLog.clear()
            render()
        }
    }

    override fun onStart() {
        super.onStart()
        record("onStart")
    }

    override fun onResume() {
        super.onResume()
        record("onResume")
    }

    override fun onPause() {
        super.onPause()
        record("onPause")
    }

    override fun onStop() {
        super.onStop()
        record("onStop")
    }

    override fun onDestroy() {
        record("onDestroy")
        super.onDestroy()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putStringArrayList(KEY_LOG, lifecycleLog.toStorage())
    }

    /** Adds one timestamped entry to the log and refreshes the view. */
    private fun record(callback: String) {
        val entry = lifecycleLog.record(callback)
        Log.d(TAG, entry.callback)
        render()
    }

    private fun render() {
        if (!::binding.isInitialized) return
        binding.textLifecycleLog.text =
            if (lifecycleLog.isEmpty) getString(R.string.log_empty)
            else lifecycleLog.render()
    }

    private companion object {
        const val TAG = "MainActivity"
        const val KEY_LOG = "lifecycle_log"
    }
}
