/*
 * Copyright (C) 2026 ghbarker
 * Originally developed for Nuvio + IPTV
 * https://github.com/homelessbrian/NuvioPlusIPTV-Mobile
 *
 * SPDX-License-Identifier: GPL-3.0-only
 */

package com.nuvio.mobilemedia

import org.junit.Assert.*
import org.junit.Test

class LockedPlaybackTest {
    @Test fun playsOnWhenTheScreenGoesOffOrLocks() {
        assertTrue(carriesOnLocked(enabled = true, playing = true, screenOff = true, locked = false))
        assertTrue(carriesOnLocked(enabled = true, playing = true, screenOff = false, locked = true))
    }

    @Test fun pausesAsBeforeWhenSwitchedOffPausedOrLeavingTheApp() {
        assertFalse(carriesOnLocked(enabled = false, playing = true, screenOff = true, locked = true))
        assertFalse(carriesOnLocked(enabled = true, playing = false, screenOff = true, locked = true))
        assertFalse(carriesOnLocked(enabled = true, playing = true, screenOff = false, locked = false))
    }
}
