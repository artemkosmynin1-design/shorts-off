package com.shorts.off

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(32, 32, 32, 32)
        }

        val title = TextView(this).apply {
            text = "Shorts Off"
            textSize = 30f
            gravity = Gravity.CENTER
        }
        val info = TextView(this).apply {
            text = "Приложение помогает блокировать YouTube Shorts.\n\n1. Нажми кнопку ниже.\n2. Найди Shorts Off в специальных возможностях.\n3. Разреши службу.\n\nКогда YouTube откроет плеер Shorts, приложение попробует вернуться на предыдущий экран."
            textSize = 16f
            setPadding(0, 24, 0, 24)
        }
        val button = Button(this).apply {
            text = "Включить блокировку"
            setOnClickListener {
                startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))
            }
        }
        layout.addView(title)
        layout.addView(info)
        layout.addView(button)
        setContentView(layout)
    }
}
