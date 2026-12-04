package com.tonapps.tonkeeper.ui.screen.settings.security

/**
 * Orders read-only settings observations. Not authentication, and does not
 * retain the observed value or any credential.
 */
internal class LatestPasscodeObservation {
    private var active: Any? = null

    @Synchronized
    fun begin(): Any = Any().also { active = it }

    @Synchronized
    fun publish(request: Any, update: () -> Unit): Boolean {
        if (active !== request) {
            return false
        }
        active = null
        update()
        return true
    }
}
