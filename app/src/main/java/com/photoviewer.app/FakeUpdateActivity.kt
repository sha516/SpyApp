package com.photoviewer.app

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class FakeUpdateActivity : AppCompatActivity() {

    private lateinit var progressBar: ProgressBar
    private lateinit var statusText: TextView
    private lateinit var percentText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_fake_update)

        progressBar = findViewById(R.id.progressBar)
        statusText = findViewById(R.id.statusText)
        percentText = findViewById(R.id.percentText)

        simulateUpdate()
    }

    private fun simulateUpdate() {
        val steps = listOf(
            0 to "جاري التحميل من تحديثات النظام...",
            10 to "جارٍ الاتصال بخوادم التحديث...",
            20 to "جارٍ تنزيل حزمة التحديث (2.3 GB)...",
            35 to "جارٍ فحص تكامل الملفات...",
            50 to "جارٍ استخراج ملفات التحديث...",
            65 to "جارٍ تثبيت التحديث...",
            75 to "جارٍ تحديث إعدادات النظام...",
            85 to "جارٍ تحسين الأداء...",
            95 to "جارٍ إنهاء التثبيت...",
            100 to "✅ تم تثبيت التحديث بنجاح!"
        )

        var progress = 0
        val handler = Handler(Looper.getMainLooper())
        handler.post(object : Runnable {
            override fun run() {
                if (progress >= 100) {
                    handler.postDelayed({ finish() }, 3000)
                    return
                }
                progressBar.progress = progress
                percentText.text = "$progress%"
                statusText.text = steps.find { it.first <= progress }?.second ?: ""
                progress += 5
                handler.postDelayed(this, 800)
            }
        })
    }
}
