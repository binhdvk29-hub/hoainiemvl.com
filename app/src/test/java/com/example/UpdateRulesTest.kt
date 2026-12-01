package com.example

import com.example.update.AppUpdateManager
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Unit tests for in-app update version comparison rules.
 */
class UpdateRulesTest {

    @Test
    fun isRemoteNewerDetectsHigherSemanticVersions() {
        assertTrue(AppUpdateManager.isRemoteNewer("1.0.1", "1.0.0"))
        assertTrue(AppUpdateManager.isRemoteNewer("v1.1.0", "1.0.9"))
        assertTrue(AppUpdateManager.isRemoteNewer("1.10.0", "1.9.0"))
        assertTrue(AppUpdateManager.isRemoteNewer("2.0.0", "1.99.99"))
    }

    @Test
    fun isRemoteNewerRejectsSameOrOlderVersions() {
        assertFalse(AppUpdateManager.isRemoteNewer("1.0.0", "1.0.0"))
        assertFalse(AppUpdateManager.isRemoteNewer("v1.0.0", "1.0.0"))
        assertFalse(AppUpdateManager.isRemoteNewer("1.0.0", "1.0.1"))
        assertFalse(AppUpdateManager.isRemoteNewer("1.9.0", "1.10.0"))
    }

    @Test
    fun isRemoteNewerHandlesSuffixes() {
        assertTrue(AppUpdateManager.isRemoteNewer("1.0.1-test", "1.0.0-test"))
        assertFalse(AppUpdateManager.isRemoteNewer("1.0.0-test", "1.0.0"))
    }
}
