/*
 * Copyright (C) 2026 ghbarker
 * Originally developed for Nuvio + IPTV
 * https://github.com/homelessbrian/NuvioPlusIPTV-Mobile
 *
 * SPDX-License-Identifier: GPL-3.0-only
 */

package com.nuvio.mobilemedia

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.content.Intent
import android.os.Build
import android.os.IBinder
import androidx.core.app.NotificationCompat
import androidx.media3.common.Player
import androidx.media3.common.util.UnstableApi
import androidx.media3.session.MediaSession
import androidx.media3.session.MediaStyleNotificationHelper

/** Keeps a video's sound going while the phone is locked, with play and pause on the lock screen. */
@UnstableApi
class LockedPlaybackService : Service() {
    override fun attachBaseContext(newBase: android.content.Context) = super.attachBaseContext(newBase.inAppLanguage())

    private companion object {
        const val CHANNEL_ID = "nuvio_locked_playback"
        const val NOTIFICATION_ID = 7304
        const val ACTION_TOGGLE = "com.nuvio.mobilemedia.locked.TOGGLE"
        const val ACTION_STOP = "com.nuvio.mobilemedia.locked.STOP"
    }

    private var session: MediaSession? = null
    private var player: Player? = null
    private val listener = object : Player.Listener {
        override fun onPlayWhenReadyChanged(playWhenReady: Boolean, reason: Int) = show()
        override fun onPlaybackStateChanged(playbackState: Int) {
            if (playbackState == Player.STATE_ENDED) finish() else show()
        }
    }

    override fun onCreate() {
        super.onCreate()
        LockedPlayback.service = this
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                CHANNEL_ID, getString(R.string.music_playback_channel_name), NotificationManager.IMPORTANCE_LOW)
            channel.setShowBadge(false)
            getSystemService(NotificationManager::class.java)?.createNotificationChannel(channel)
        }
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        val now = LockedPlayback.now
        if (now != null && now.player !== player) {
            release()
            player = now.player
            session = MediaSession.Builder(this, now.player).setId(CHANNEL_ID).build()
            now.player.addListener(listener)
        }
        // Android expects this after every startForegroundService(), also when there's nothing left to play.
        startForeground(NOTIFICATION_ID, notification())
        when {
            now == null -> finish()
            intent?.action == ACTION_TOGGLE -> if (now.player.playWhenReady) now.player.pause() else now.player.play()
            intent?.action == ACTION_STOP -> { now.player.pause(); finish() }
        }
        return START_NOT_STICKY
    }

    fun finish() {
        release()
        stopForeground(STOP_FOREGROUND_REMOVE)
        stopSelf()
    }

    private fun release() {
        player?.removeListener(listener)
        player = null
        session?.release()
        session = null
    }

    override fun onTaskRemoved(rootIntent: Intent?) {
        LockedPlayback.now?.player?.pause()
        finish()
        super.onTaskRemoved(rootIntent)
    }

    override fun onDestroy() {
        release()
        if (LockedPlayback.service === this) LockedPlayback.service = null
        super.onDestroy()
    }

    override fun onBind(intent: Intent?): IBinder? = null

    private fun show() {
        if (player == null) return
        getSystemService(NotificationManager::class.java)?.notify(NOTIFICATION_ID, notification())
    }

    private fun action(action: String, request: Int): PendingIntent = PendingIntent.getService(
        this, request, Intent(this, LockedPlaybackService::class.java).setAction(action),
        PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE)

    private fun notification(): Notification {
        val now = LockedPlayback.now
        val playing = now?.player?.playWhenReady == true
        val builder = NotificationCompat.Builder(this, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_music_notification)
            .setContentTitle(now?.title)
            .setContentText(now?.by)
            .setVisibility(NotificationCompat.VISIBILITY_PUBLIC)
            .setOnlyAlertOnce(true)
            .setOngoing(playing)
            .setDeleteIntent(action(ACTION_STOP, 2))
            .addAction(
                if (playing) android.R.drawable.ic_media_pause else android.R.drawable.ic_media_play,
                getString(if (playing) R.string.music_dl_pause else R.string.music_dl_play),
                action(ACTION_TOGGLE, 1))
        packageManager.getLaunchIntentForPackage(packageName)?.let {
            it.flags = Intent.FLAG_ACTIVITY_SINGLE_TOP or Intent.FLAG_ACTIVITY_CLEAR_TOP
            builder.setContentIntent(PendingIntent.getActivity(
                this, 0, it, PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE))
        }
        session?.let { builder.setStyle(MediaStyleNotificationHelper.MediaStyle(it).setShowActionsInCompactView(0)) }
        return builder.build()
    }
}
