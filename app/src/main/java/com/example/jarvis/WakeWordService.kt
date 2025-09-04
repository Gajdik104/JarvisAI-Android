package com.example.jarvis

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.Intent
import android.media.AudioFormat
import android.media.AudioRecord
import android.media.MediaRecorder
import android.os.Build
import android.os.IBinder
import android.util.Log
import androidx.core.app.NotificationCompat
import kotlinx.coroutines.*

class WakeWordService : Service() {
    private val TAG = "WakeWordService"
    private var job: Job? = null
    override fun onCreate() {
        super.onCreate()
        startForegroundWithNotification()
        // Very small, illustrative always-listening loop.
        job = CoroutineScope(Dispatchers.IO).launch {
            try {
                // This is a placeholder: production use should integrate a proper wake-word library (Porcupine/Vosk/etc.)
                while (isActive) {
                    // Sleep to avoid burning CPU in this skeleton
                    delay(2000)
                    // In real app: read audio buffer + pass to wake-word detector
                    Log.d(TAG, "Listening (placeholder)...")
                }
            } catch (e: Exception) {
                Log.e(TAG, "Wake loop error", e)
            }
        }
    }

    private fun startForegroundWithNotification() {
        val nm = getSystemService(NOTIFICATION_SERVICE) as NotificationManager
        val channelId = "jarvis_wake_channel"
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val ch = NotificationChannel(channelId, "JARVIS Wake", NotificationManager.IMPORTANCE_LOW)
            nm.createNotificationChannel(ch)
        }
        val notif: Notification = NotificationCompat.Builder(this, channelId)
            .setContentTitle("JARVIS Listening")
            .setContentText("Wake-word service running")
            .setSmallIcon(android.R.drawable.ic_btn_speak_now)
            .build()
        startForeground(1, notif)
    }

    override fun onDestroy() {
        job?.cancel()
        super.onDestroy()
    }

    override fun onBind(intent: Intent?): IBinder? = null
}
