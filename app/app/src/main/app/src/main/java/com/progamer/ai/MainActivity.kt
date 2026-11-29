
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

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER
        layout.setPadding(30, 30, 30, 30)
        layout.setBackgroundColor(Color.rgb(15, 20, 35))

        val title = TextView(this)
        title.text = "PRO GAMER AI"
        title.textSize = 30f
        title.setTextColor(Color.GREEN)
        title.gravity = Gravity.CENTER

        val subtitle = TextView(this)
        subtitle.text = "AI Gaming Assistant for Android"
        subtitle.textSize = 16f
        subtitle.setTextColor(Color.WHITE)
        subtitle.gravity = Gravity.CENTER

        val start = Button(this)
        start.text = "START ASSISTANT"

        start.setOnClickListener {
            subtitle.text = "Assistant Ready"
        }

        layout.addView(title)
        layout.addView(subtitle)
        layout.addView(start)

        setContentView(layout)
    }
}
