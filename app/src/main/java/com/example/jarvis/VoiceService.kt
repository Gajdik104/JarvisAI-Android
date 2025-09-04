package com.example.jarvis

import android.app.Service
import android.content.Intent
import android.os.IBinder
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import android.util.Log

class VoiceService : Service() {
    private val TAG = "VoiceService"
    override fun onCreate() {
        super.onCreate()
        // Placeholder: in a real app, trigger SpeechRecognizer after wake-word detection
        Log.d(TAG, "VoiceService created")
    }

    override fun onBind(intent: Intent?): IBinder? = null
}
