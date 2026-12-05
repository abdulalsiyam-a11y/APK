package com.yourpackage

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Start Accessibility Service
        startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))

        // Silent Install APK
        installApkSilently(this, "/sdcard/Download/target.apk") // Replace with your APK path
    }
}