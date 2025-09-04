package com.example.jarvis

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnStart = findViewById<Button>(R.id.btn_start)
        btnStart.setOnClickListener {
            val i = Intent(this, WakeWordService::class.java)
            startForegroundService(i)
        }

        val btnStop = findViewById<Button>(R.id.btn_stop)
        btnStop.setOnClickListener {
            val i = Intent(this, WakeWordService::class.java)
            stopService(i)
        }
    }
}
