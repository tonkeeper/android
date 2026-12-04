package com.tonapps.tonkeeper.ui.screen.settings.security

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class LatestPasscodeObservationTest {
    @Test
    fun onlyCurrentObservationPublishes() {
        val observer = LatestPasscodeObservation()
        val first = observer.begin()
        val second = observer.begin()
        val values = mutableListOf<Boolean>()
        assertFalse(observer.publish(first) { values.add(false) })
        assertTrue(observer.publish(second) { values.add(true) })
        assertFalse(observer.publish(second) { values.add(false) })
        assertEquals(listOf(true), values)
    }

    @Test
    fun laterRequestsReplaceEarlierRequests() {
        val observer = LatestPasscodeObservation()
        val values = mutableListOf<Int>()
        repeat(100) {
            val previous = observer.begin()
            val current = observer.begin()
            assertTrue(observer.publish(current) { values.add(it) })
            assertFalse(observer.publish(previous) { values.add(-1) })
        }
        assertEquals((0 until 100).toList(), values)
    }

    @Test
    fun independentOwnersDoNotShareObservations() {
        val first = LatestPasscodeObservation()
        val second = LatestPasscodeObservation()
        val a = first.begin()
        val b = second.begin()
        assertFalse(first.publish(b) { error("unexpected publication") })
        assertTrue(first.publish(a) {})
        assertTrue(second.publish(b) {})
    }
}
