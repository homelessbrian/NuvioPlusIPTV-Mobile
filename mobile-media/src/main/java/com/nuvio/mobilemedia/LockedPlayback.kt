/*
 * Copyright (C) 2026 ghbarker
 * Originally developed for Nuvio + IPTV
 * https://github.com/homelessbrian/NuvioPlusIPTV-Mobile
 *
 * SPDX-License-Identifier: GPL-3.0-only
 */

package com.nuvio.mobilemedia

import android.app.KeyguardManager
import android.content.Context
import android.content.Intent
import android.os.PowerManager
import androidx.core.content.ContextCompat
import androidx.media3.common.C
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer

/** A video plays on only if its switch is on, it was playing, and the pause comes from the screen going off or locking. */
internal fun carriesOnLocked(enabled: Boolean, playing: Boolean, screenOff: Boolean, locked: Boolean): Boolean =
    enabled && playing && (screenOff || locked)

/**
 * Sound only, with the phone locked, for NuTube videos and music videos. Each has its own switch, off unless turned on.
 * Leaving the app for another one still pauses, as before.
 */
internal object LockedPlayback {
    const val NUTUBE = "nutube"
    const val MUSIC_VIDEO = "music_video"

    /** What plays now with the phone locked, for [LockedPlaybackService]. */
    class Now(val player: ExoPlayer, val title: String, val by: String?)

    var now: Now? = null
        private set
    var service: LockedPlaybackService? = null

    private fun prefs(context: Context) =
        context.applicationContext.getSharedPreferences("locked_playback", Context.MODE_PRIVATE)

    fun enabled(context: Context, kind: String): Boolean = prefs(context).getBoolean(kind, false)
    fun setEnabled(context: Context, kind: String, on: Boolean) = prefs(context).edit().putBoolean(kind, on).apply()

    /** Called as the page is paused. False: pause the player as usual. */
    fun carryOn(context: Context, player: ExoPlayer, kind: String, title: String, by: String? = null): Boolean {
        val app = context.applicationContext
        val screenOff = app.getSystemService(PowerManager::class.java)?.isInteractive == false
        val locked = app.getSystemService(KeyguardManager::class.java)?.isKeyguardLocked == true
        val playing = player.playWhenReady && player.playbackState != Player.STATE_ENDED &&
            player.playbackState != Player.STATE_IDLE
        if (!carriesOnLocked(enabled(app, kind), playing, screenOff, locked)) return false
        now = Now(player, title, by)
        if (runCatching { ContextCompat.startForegroundService(app, Intent(app, LockedPlaybackService::class.java)) }.isFailure) {
            now = null
            return false
        }
        // No picture to show: stop fetching it, and keep the processor and network awake for the sound.
        showPicture(player, false)
        player.setWakeMode(C.WAKE_MODE_NETWORK)
        player.setHandleAudioBecomingNoisy(true)
        return true
    }

    /** The page is back, or the video closed. */
    fun back(player: ExoPlayer) {
        if (now?.player !== player) return
        now = null
        service?.finish()
        showPicture(player, true)
        player.setWakeMode(C.WAKE_MODE_NONE)
    }

    private fun showPicture(player: ExoPlayer, show: Boolean) {
        player.trackSelectionParameters = player.trackSelectionParameters.buildUpon()
            .setTrackTypeDisabled(C.TRACK_TYPE_VIDEO, !show).build()
    }
}
