package com.progamer.ai

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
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
            setPadding(30, 30, 30, 30)
            setBackgroundColor(Color.rgb(15, 20, 35))
        }

        val title = TextView(this).apply {
            text = "PRO GAMER AI"
            textSize = 30f
            setTextColor(Color.GREEN)
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = "AI Gaming Assistant for Android"
            textSize = 16f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        val start = Button(this).apply {
            text = "START ASSISTANT"
            setOnClickListener {
                subtitle.text = "Assistant Ready"
            }
        }

        layout.addView(title)
        layout.addView(subtitle)
        layout.addView(start)
        setContentView(layout)
    }
}
