package com.devaansh.splashscreenapp

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.text.SimpleDateFormat
import java.util.Locale
import java.util.TimeZone

/**
 * The log is what the whole app is for demonstrating, so the parts that can
 * silently go wrong are pinned here: the order entries come back in, that
 * clearing really empties it, and that a rotation round trip loses nothing.
 *
 * The clock is a counter rather than the wall clock, and the formatter is
 * fixed to UTC, so the expected strings are the same on every machine.
 */
class LifecycleLogTest {

    /** Hands out 0, 1000, 2000 ... so each entry lands on a distinct second. */
    private class FakeClock : () -> Long {
        private var next = 0L
        override fun invoke(): Long = next.also { next += 1_000L }
    }

    private fun newLog() = LifecycleLog(
        clock = FakeClock(),
        timeFormat = SimpleDateFormat(LifecycleLog.TIME_PATTERN, Locale.US).apply {
            timeZone = TimeZone.getTimeZone("UTC")
        },
    )

    @Test
    fun `a new log is empty`() {
        val log = newLog()
        assertTrue(log.isEmpty)
        assertEquals(0, log.size)
        assertEquals("", log.render())
    }

    @Test
    fun `entries come back in the order they were recorded`() {
        val log = newLog()
        log.record("onCreate")
        log.record("onStart")
        log.record("onResume")

        assertFalse(log.isEmpty)
        assertEquals(3, log.size)
        assertEquals(
            listOf("onCreate", "onStart", "onResume"),
            log.entries.map { it.callback },
        )
    }

    @Test
    fun `each entry is stamped with the time it was recorded`() {
        val log = newLog()
        val first = log.record("onCreate")
        val second = log.record("onStart")

        assertEquals(0L, first.atMillis)
        assertEquals(1_000L, second.atMillis)
    }

    @Test
    fun `render writes one line per callback, oldest first`() {
        val log = newLog()
        log.record("onCreate")
        log.record("onStart")

        assertEquals(
            "00:00:00  onCreate()\n00:00:01  onStart()",
            log.render(),
        )
    }

    @Test
    fun `clear empties the log`() {
        val log = newLog()
        log.record("onCreate")
        log.record("onStart")
        log.clear()

        assertTrue(log.isEmpty)
        assertEquals(0, log.size)
        assertEquals("", log.render())
    }

    @Test
    fun `a rotation round trip keeps every entry and its timestamp`() {
        val before = newLog()
        before.record("onCreate")
        before.record("onStart")
        before.record("onPause")

        // What onSaveInstanceState would put in the Bundle, then what the
        // rebuilt Activity would read back out of it in onCreate.
        val after = newLog()
        after.restoreFrom(before.toStorage())

        assertEquals(before.entries, after.entries)
        assertEquals(before.render(), after.render())
    }

    @Test
    fun `restoring replaces whatever was already there`() {
        val source = newLog()
        source.record("onCreate")
        val stored = source.toStorage()

        val target = newLog()
        target.record("onDestroy")
        target.record("onStop")
        target.restoreFrom(stored)

        assertEquals(1, target.size)
        assertEquals("onCreate", target.entries.single().callback)
    }

    @Test
    fun `restoring from an empty state leaves an empty log`() {
        val log = newLog()
        log.record("onCreate")
        log.restoreFrom(emptyList())

        assertTrue(log.isEmpty)
    }

    @Test
    fun `malformed saved entries are skipped, not thrown`() {
        val log = newLog()
        log.restoreFrom(
            listOf(
                "1000|onCreate",   // fine
                "not-a-number|onStart",
                "2000|",           // no callback name
                "no separator at all",
                "",
                "3000|onResume",   // fine
            )
        )

        assertEquals(2, log.size)
        assertEquals(listOf("onCreate", "onResume"), log.entries.map { it.callback })
        assertEquals(listOf(1_000L, 3_000L), log.entries.map { it.atMillis })
    }

    @Test
    fun `the entries list is a snapshot, not the log itself`() {
        val log = newLog()
        log.record("onCreate")
        val snapshot = log.entries

        log.record("onStart")

        assertEquals(1, snapshot.size)
        assertEquals(2, log.size)
    }
}
