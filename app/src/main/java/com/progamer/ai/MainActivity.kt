package com.progamer.ai

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView

class MainActivity : Activity() {

    private lateinit var content: LinearLayout
    private lateinit var answer: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val scroll = ScrollView(this)
        content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 28, 24, 32)
            setBackgroundColor(Color.rgb(13, 18, 32))
        }
        scroll.addView(content)
        setContentView(scroll)

        addText("PRO GAMER AI", 28f, Color.rgb(70, 220, 130), true, Gravity.CENTER)
        addText("Hindi Gaming Coach", 16f, Color.WHITE, false, Gravity.CENTER)
        addText(
            addText(
    "यह ऐप गेम खेलने के लिए सुरक्षित सलाह, रणनीति और अभ्यास योजना देता है। यह गेम को अपने-आप कंट्रोल नहीं करता।",
    16f, Color.WHITE, false, Gravity.CENTER
)
            "यह ऐप गेम खेलने के लिए सुरक्षित सलाह, रणनीति और अभ्यास योजना देता है। यह गेम को अपने-आप कंट्रोल नहीं करता।",
            16f, Color.WHITE, false, Gravity.CENTER
        )

        addButton("सर्वाइवल टिप्स") {
            showAnswer("1. खुले मैदान में बिना कवर के न रुकें।\n2. सुरक्षित क्षेत्र की ओर समय रहते बढ़ें।\n3. आसपास की आवाजों पर ध्यान दें।\n4. जरूरत से ज्यादा लड़ाई में न उलझें।")
        }

        addButton("सेफ ज़ोन रणनीति") {
            showAnswer("मैप देखते रहें। सुरक्षित क्षेत्र के किनारे की ओर सोच-समझकर बढ़ें। देर से भागने के बजाय पहले से रास्ता तय करें। रास्ते में कवर का उपयोग करें।")
        }

        addButton("टीमवर्क कोच") {
            showAnswer("टीम के साथ रहें। साथी को अपनी स्थिति बताएं। जरूरत पड़ने पर मदद करें। बिना बताए अकेले दूर न जाएं।")
        }

        addButton("Aim अभ्यास") {
            showAnswer("अभ्यास मोड में रोज थोड़ी देर लक्ष्य पर निशाना लगाने का अभ्यास करें। पहले स्थिर लक्ष्य, फिर धीरे-धीरे चलते लक्ष्य पर अभ्यास करें।")
        }

        addButton("Sensitivity गाइड") {
            showAnswer("Sensitivity हर फोन और खिलाड़ी के अनुसार अलग हो सकती है। एक बार में थोड़ा बदलाव करें और Training Ground में जाँचें। किसी दूसरे खिलाड़ी की सेटिंग को सीधे कॉपी करना जरूरी नहीं है।")
        }

        addButton("हथियार की जानकारी") {
            showAnswer("हथियार चुनते समय दूरी, रीकॉइल और अपनी सहजता देखें। Training Ground में अलग-अलग हथियारों का अभ्यास करें।")
        }

        addButton("मैच रिव्यू") {
            showAnswer("मैच के बाद सोचें:\n• क्या मैंने कवर लिया?\n• क्या मैं टीम के साथ था?\n• क्या मैंने सुरक्षित क्षेत्र पर ध्यान दिया?\n• अगली बार मैं क्या बेहतर कर सकता हूं?")
        }

        addButton("दैनिक अभ्यास योजना") {
            showAnswer("10 मिनट: लक्ष्य अभ्यास\n10 मिनट: मूवमेंट और कवर\n10 मिनट: मैप और सुरक्षित क्षेत्र की समझ\n5 मिनट: पिछले मैच की गलतियों की समीक्षा\nबीच में आराम जरूर करें।")
        }

        addText("अपना सवाल लिखें", 18f, Color.WHITE, true, Gravity.START)
        val question = EditText(this).apply {
            hint = "जैसे: सुरक्षित क्षेत्र में कैसे पहुंचें?"
            setHintTextColor(Color.LTGRAY)
            setTextColor(Color.WHITE)
            textSize = 16f
            setPadding(14, 12, 14, 12)
            setBackgroundColor(Color.rgb(37, 48, 68))
        }
        content.addView(question, matchWidth())

        addButton("जवाब देखें") {
            val q = question.text.toString().trim().lowercase()
            val response = when {
                q.contains("zone") || q.contains("ज़ोन") || q.contains("जोन") ->
                    "मैप देखते रहें, सुरक्षित रास्ता चुनें और समय रहते क्षेत्र की ओर बढ़ें।"
                q.contains("aim") || q.contains("निशाना") ->
                    "Training Ground में रोज थोड़ी देर लक्ष्य अभ्यास करें और सेटिंग धीरे-धीरे बदलें।"
                q.contains("team") || q.contains("टीम") ->
                    "टीम के साथ रहें, अपनी स्थिति बताएं और साथियों की मदद करें।"
                q.contains("sensitivity") || q.contains("सेंसिटिविटी") ->
                    "सेटिंग अपने फोन के अनुसार रखें। थोड़ा बदलाव करके अभ्यास में जाँचें।"
                q.isBlank() -> "कृपया पहले अपना सवाल लिखें।"
                else -> "अच्छे प्रदर्शन के लिए कवर, मैप, टीमवर्क और नियमित अभ्यास पर ध्यान दें। यह ऐप ऑफलाइन सामान्य सलाह देता है।"
            }
            showAnswer(response)
        }

        answer = TextView(this).apply {
            text = "आपका जवाब यहां दिखाई देगा।"
            textSize = 16f
            setTextColor(Color.WHITE)
            setPadding(16, 18, 16, 18)
            setBackgroundColor(Color.rgb(27, 36, 55))
        }
        content.addView(answer, matchWidth())
    }

    private fun addText(
        value: String,
        size: Float,
        color: Int,
        bold: Boolean,
        gravityValue: Int
    ) {
        val view = TextView(this).apply {
            text = value
            textSize = size
            setTextColor(color)
            gravity = gravityValue
            if (bold) setTypeface(null, android.graphics.Typeface.BOLD)
            setPadding(4, 10, 4, 10)
        }
        content.addView(view, matchWidth())
    }

    private fun addButton(label: String, action: () -> Unit) {
        val button = Button(this).apply {
            text = label
            textSize = 16f
            setOnClickListener { action() }
        }
        val params = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )
        params.setMargins(0, 8, 0, 8)
        content.addView(button, params)
    }

    private fun showAnswer(value: String) {
        answer.text = value
    }

    private fun matchWidth(): LinearLayout.LayoutParams {
        return LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )
    }
}
