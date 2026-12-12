package com.devaansh.splashscreenapp

import java.text.DateFormat
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * The running record of which lifecycle callbacks have fired.
 *
 * This is deliberately a plain Kotlin class with no view or framework
 * references. The ordering, the clearing and the round trip through a saved
 * state are the parts that can actually be wrong, and keeping them here means
 * they can be tested without a device. [MainActivity] is left holding only the
 * Bundle, which nothing but an Activity can supply.
 *
 * The clock and the time format are constructor parameters so a test can pin
 * both and assert on exact output.
 */
class LifecycleLog(
    private val clock: () -> Long = System::currentTimeMillis,
    private val timeFormat: DateFormat = SimpleDateFormat(TIME_PATTERN, Locale.US),
) {

    /** One callback, and when it fired. */
    data class Entry(val callback: String, val atMillis: Long)

    private val recorded = mutableListOf<Entry>()

    val size: Int get() = recorded.size

    val isEmpty: Boolean get() = recorded.isEmpty()

    /** A snapshot, oldest first. Changing it does not change the log. */
    val entries: List<Entry> get() = recorded.toList()

    /** Appends [callback] stamped with the current time. */
    fun record(callback: String): Entry =
        Entry(callback, clock()).also { recorded += it }

    fun clear() = recorded.clear()

    /**
     * One line per callback, oldest first, ready to drop into a TextView:
     * `14:32:07  onCreate()`.
     */
    fun render(): String = recorded.joinToString(separator = "\n") { entry ->
        timeFormat.format(Date(entry.atMillis)) + "  " + entry.callback + "()"
    }

    /**
     * Flattens the log into strings a Bundle can carry.
     *
     * Each entry becomes `millis|callback`. The separator is safe because the
     * only values ever recorded are lifecycle method names, which contain no
     * pipe; [restoreFrom] splits on the first one regardless, so a callback
     * holding one would still round trip.
     */
    fun toStorage(): ArrayList<String> =
        recorded.mapTo(ArrayList()) { "${it.atMillis}$SEPARATOR${it.callback}" }

    /**
     * Replaces the log with [stored], as produced by [toStorage].
     *
     * Anything malformed is skipped rather than thrown, because this runs
     * during onCreate: a corrupt saved state should cost the user their log,
     * not crash the app on the way back from a rotation.
     */
    fun restoreFrom(stored: List<String>) {
        recorded.clear()
        for (line in stored) {
            val at = line.substringBefore(SEPARATOR).toLongOrNull() ?: continue
            val callback = line.substringAfter(SEPARATOR, missingDelimiterValue = "")
            if (callback.isNotEmpty()) recorded += Entry(callback, at)
        }
    }

    companion object {
        /** Wall-clock time, to the second. */
        const val TIME_PATTERN = "HH:mm:ss"

        private const val SEPARATOR = "|"
    }
}
