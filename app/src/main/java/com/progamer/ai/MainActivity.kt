package package com.progamer.ai

import android.app.Activity
import android.content.Intent
import android.graphics.Color
import android.net.Uri
import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import java.util.Locale

class MainActivity : Activity(), TextToSpeech.OnInitListener {
    private lateinit var page: LinearLayout
    private lateinit var answer: TextView
    private lateinit var coachInput: EditText
    private lateinit var screenshotPreview: ImageView
    private var tts: TextToSpeech? = null
    private var ttsReady = false
    private val pickImageCode = 410
    private val bg = Color.rgb(13, 18, 32)
    private val panel = Color.rgb(27, 36, 55)
    private val accent = Color.rgb(70, 220, 130)
    private val white = Color.WHITE

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        tts = TextToSpeech(this, this)

        val scroll = ScrollView(this)
        page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(20, 24, 20, 30)
            setBackgroundColor(bg)
        }
        scroll.addView(page)
        setContentView(scroll)

        addText("PRO GAMER AI", 28f, accent, true, Gravity.CENTER)
        addText("हिंदी गेमिंग कोच • रणनीति • अभ्यास", 15f, white, false, Gravity.CENTER)
        addText("यह ऐप सलाह और अभ्यास गाइड देता है। यह गेम को अपने-आप नहीं चलाताpackage com.progamer.ai

import android.app.Activity
import android.content.Intent
import android.graphics.Color
import android.net.Uri
import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import java.util.Locale

class MainActivity : Activity(), TextToSpeech.OnInitListener {
    private lateinit var page: LinearLayout
    private lateinit var answer: TextView
    private lateinit var coachInput: EditText
    private lateinit var screenshotPreview: ImageView
    private var tts: TextToSpeech? = null
    private var ttsReady = false
    private val pickImageCode = 410
    private val bg = Color.rgb(13, 18, 32)
    private val panel = Color.rgb(27, 36, 55)
    private val accent = Color.rgb(70, 220, 130)
    private val white = Color.WHITE

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        tts = TextToSpeech(this, this)

        val scroll = ScrollView(this)
        page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(20, 24, 20, 30)
            setBackgroundColor(bg)
        }
        scroll.addView(page)
        setContentView(scroll)

        addText("PRO GAMER AI", 28f, accent, true, Gravity.CENTER)
        addText("हिंदी गेमिंग कोच • रणनीति • अभ्यास", 15f, white, false, Gravity.CENTER)
        addText("यह ऐप सलाह और अभ्यास गाइड देता है। यह गेम को अपने-आप नहीं चलाता और न ही aim या controls में बदलाव करता है।", 13f, Color.LTGRAY, false, Gravity.CENTER)
        addGap(18)

        addSection("🎯 Survival & Defence", "• खुले मैदान में देर तक न रुकें।\n• कवर से कवर तक सुरक्षित तरीके से जाएँ।\n• लड़ाई शुरू करने से पहले आसपास की स्थिति देखें।\n• जरूरत न हो तो अनावश्यक मुकाबले से बचें।")
        addSection("🌀 Safe Zone Strategy", "• मैप पर ज़ोन की स्थिति समय-समय पर देखें।\n• ज़ोन के किनारे पर फँसने से बचने के लिए पहले से योजना बनाएँ।\n• सुरक्षित रास्ता चुनें और टीम से दूरी न बढ़ाएँ।")
        addSection("🤝 Teamwork Coach", "• टीम के साथ संवाद बनाए रखें।\n• साथी की लोकेशन और ज़रूरत समझें।\n• अकेले आगे बढ़ने के बजाय साथ में मूव करें।\n• संसाधन और जानकारी टीम के साथ साझा करें।")
        addSection("🎯 Aim Practice", "• ट्रेनिंग मोड में नियमित अभ्यास करें।\n• निशाने पर स्थिरता और सही timing पर ध्यान दें।\n• छोटी practice sessions रखें और अपनी प्रगति नोट करें।")
        addSection("⚙️ Sensitivity Guide", "• एक बार में केवल एक setting बदलें।\n• Training mode में आराम से जाँचें।\n• जो setting आपके नियंत्रण में मदद करे, उसे रखें।\n• किसी दूसरे खिलाड़ी की setting हर डिवाइस पर समान काम नहीं करती।")
        addSection("🔫 Weapon Basics", "• हथियार की दूरी और उपयोग समझें।\n• अपने खेलने के तरीके के अनुसार loadout चुनें।\n• recoil और reload timing का अभ्यास करें।")
        addSection("📋 Match Review Checklist", "मैच के बाद खुद से पूछें:\n1. क्या मैंने ज़ोन समय पर देखा?\n2. क्या मैं कवर में रहा?\n3. क्या टीम से संपर्क बना रहा?\n4. किस गलती को अगली बार सुधारूँगा?")
        addSection("📅 Daily Practice Plan", "• 5 मिनट: movement warm-up\n• 10 मिनट: aim practice\n• 5 मिनट: recoil और weapon practice\n• 5 मिनट: पिछले मैच की गलतियों की समीक्षा")

        addGap(12)
        addText("AI Coach से सवाल पूछें", 20f, accent, true)
        coachInput = EditText(this).apply {
            hint = "जैसे: ज़ोन, aim, टीम या sensitivity"
            setHintTextColor(Color.LTGRAY)
            setTextColor(white)
            textSize = 15f
            setPadding(14, 12, 14, 12)
            setBackgroundColor(panel)
        }
        page.addView(coachInput, matchWidth())
        addButton("जवाब देखें") { showCoachAnswer(coachInput.text.toString()) }
        answer = addText("आपका जवाब यहाँ दिखाई देगा।", 15f, white, false)

        addGap(14)
        addText("मैच स्क्रीनशॉट चुनें", 20f, accent, true)
        addText("स्क्रीनशॉट देखकर नीचे दी गई checklist से खुद समीक्षा करें। यह संस्करण तस्वीर का अपने-आप AI विश्लेषण नहीं करता।", 13f, Color.LTGRAY, false)
        addButton("फोन से स्क्रीनशॉट चुनें") {
            val intent = Intent(Intent.ACTION_OPEN_DOCUMENT).apply {
                addCategory(Intent.CATEGORY_OPENABLE)
                type = "image/*"
            }
            startActivityForResult(intent, pickImageCode)
        }
        screenshotPreview = ImageView(this).apply {
            adjustViewBounds = true
            scaleType = ImageView.ScaleType.FIT_CENTER
            setBackgroundColor(panel)
        }
        page.addView(screenshotPreview, LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, 520
        ))
        addButton("स्क्रीनशॉट हटाएँ") { screenshotPreview.setImageDrawable(null) }

        addGap(14)
        addText("Voice Coach", 20f, accent, true)
        addButton("हिंदी में सलाह सुनें") {
            speak("सुरक्षित कवर चुनें, ज़ोन पर ध्यान दें, टीम के साथ रहें और हर मैच के बाद अपनी गलतियों package com.progamer.ai

import android.app.Activity
import android.content.Intent
import android.graphics.Color
import android.net.Uri
import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import java.util.Locale

class MainActivity : Activity(), TextToSpeech.OnInitListener {
    private lateinit var page: LinearLayout
    private lateinit var answer: TextView
    private lateinit var coachInput: EditText
    private lateinit var screenshotPreview: ImageView
    private var tts: TextToSpeech? = null
    private var ttsReady = false
    private val pickImageCode = 410
    private val bg = Color.rgb(13, 18, 32)
    private val panel = Color.rgb(27, 36, 55)
    private val accent = Color.rgb(70, 220, 130)
    private val white = Color.WHITE

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        tts = TextToSpeech(this, this)

        val scroll = ScrollView(this)
        page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(20, 24, 20, 30)
            setBackgroundColor(bg)
        }
        scroll.addView(page)
        setContentView(scroll)

        addText("PRO GAMER AI", 28f, accent, true, Gravity.CENTER)
        addText("हिंदी गेमिंग कोच • रणनीति • अभ्यास", 15f, white, false, Gravity.CENTER)
        addText("यह ऐप सलाह और अभ्यास गाइड देता है। यह गेम को अपने-आप नहीं चलाता और न ही aim या controls में बदलाव करता है।", 13f, Color.LTGRAY, false, Gravity.CENTER)
        addGap(18)

        addSection("🎯 Survival & Defence", "• खुले मैदान में देर तक न रुकें।\n• कवर से कवर तक सुरक्षित तरीके से जाएँ।\n• लड़ाई शुरू करने से पहले आसपास की स्थिति देखें।\n• जरूरत न हो तो अनावश्यक मुकाबले से बचें।")
        addSection("🌀 Safe Zone Strategy", "• मैप पर ज़ोन की स्थिति समय-समय पर देखें।\n• ज़ोन के किनारे पर फँसने से बचने के लिए पहले से योजना बनाएँ।\n• सुरक्षित रास्ता चुनें और टीम से दूरी न बढ़ाएँ।")
        addSection("🤝 Teamwork Coach", "• टीम के साथ संवाद बनाए रखें।\n• साथी की लोकेशन और ज़रूरत समझें।\n• अकेले आगे बढ़ने के बजाय साथ में मूव करें।\n• संसाधन और जानकारी टीम के साथ साझा करें।")
        addSection("🎯 Aim Practice", "• ट्रेनिंग मोड में नियमित अभ्यास करें।\n• निशाने पर स्थिरता और सही timing पर ध्यान दें।\n• छोटी practice sessions रखें और अपनी प्रगति नोट करें।")
        addSection("⚙️ Sensitivity Guide", "• एक बार में केवल एक setting बदलें।\n• Training mode में आराम से जाँचें।\n• जो setting आपके नियंत्रण में मदद करे, उसे रखें।\n• किसी दूसरे खिलाड़ी की setting हर डिवाइस पर समान काम नहीं करती।")
        addSection("🔫 Weapon Basics", "• हथियार की दूरी और उपयोग समझें।\n• अपने खेलने के तरीके के अनुसार loadout चुनें।\n• recoil और reload timing का अभ्यास करें।")
        addSection("📋 Match Review Checklist", "मैच के बाद खुद से पूछें:\n1. क्या मैंने ज़ोन समय पर देखा?\n2. क्या मैं कवर में रहा?\n3. क्या टीम से संपर्क बना रहा?\n4. किस गलती को अगली बार सुधारूँगा?")
        addSection("📅 Daily Practice Plan", "• 5 मिनट: movement warm-up\n• 10 मिनट: aim practice\n• 5 मिनट: recoil और weapon practice\n• 5 मिनट: पिछले मैच की गलतियों की समीक्षा")

        addGap(12)
        addText("AI Coach से सवाल पूछें", 20f, accent, true)
        coachInput = EditText(this).apply {
            hint = "जैसे: ज़ोन, aim, टीम या sensitivity"
            setHintTextColor(Color.LTGRAY)
            setTextColor(white)
            textSize = 15f
            setPadding(14, 12, 14, 12)
            setBackgroundColor(panel)
        }
        page.addView(coachInput, matchWidth())
        addButton("जवाब देखें") { showCoachAnswer(coachInput.text.toString()) }
        answer = addText("आपका जवाब यहाँ दिखाई देगा।", 15f, white, false)

        addGap(14)
        addText("मैच स्क्रीनशॉट चुनें", 20f, accent, true)
        addText("स्क्रीनशॉट देखकर नीचे दी गई checklist से खुद समीक्षा करें। यह संस्करण तस्वीर का अपने-आप AI विश्लेषण नहीं करता।", 13f, Color.LTGRAY, false)
        addButton("फोन से स्क्रीनशॉट चुनें") {
            val intent = Intent(Intent.ACTION_OPEN_DOCUMENT).apply {
                addCategory(Intent.CATEGORY_OPENABLE)
                type = "image/*"
            }
            startActivityForResult(intent, pickImageCode)
        }
        screenshotPreview = ImageView(this).apply {
            adjustViewBounds = true
            scaleType = ImageView.ScaleType.FIT_CENTER
            setBackgroundColor(panel)
        }
        page.addView(screenshotPreview, LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, 520
        ))
        addButton("स्क्रीनशॉट हटाएँ") { screenshotPreview.setImageDrawable(null) }

        addGap(14)
        addText("Voice Coach", 20f, accent, true)
        addButton("हिंदी में सलाह सुनें") {
            speak("सुरक्षित कवर चुनें, ज़ोन पर ध्यान दें, टीम के साथ रहें और हर मैच के बाद अपनी गलतियों की समीक्षा करें।")
        }
        addButton("आवाज़ बंद करें") { tts?.stop() }

        addGap(18)
        addText("नोट: यह ऑफलाइन गाइड है। इसमें लाइव गेम डेटा, ऑनलाइन AI सर्वर या ऑटोमैटिक मैच पहचान शामिल नहीं है।", 12f, Color.LTGRAY, false, Gravity.CENTER)
    }

    private fun matchWidth(): LinearLayout.LayoutParams =
        LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT)

    private fun addGap(height: Int) {
        val spacer = TextView(this)
        page.addView(spacer, LinearLayout.LayoutParams(1, height))
    }

    private fun addText(
        value: String,
        size: Float,
        color: Int,
        bold: Boolean = false,
        gravity: Int = Gravity.START
    ): TextView {
        val view = TextView(this).apply {
            text = value
            textSize = size
            setTextColor(color)
            this.gravity = gravity
            if (bold) setTypeface(null, android.graphics.Typeface.BOLD)
            setPadding(2, 7, 2, 7)
        }
        page.addView(view, matchWidth())
        return view
    }

    private fun addButton(label: String, action: () -> Unit) {
        val button = Button(this).apply {
            text = label
            setOnClickListener { action() }
        }
        val params = matchWidth()
        params.topMargin = 6
        params.bottomMargin = 6
        page.addView(button, params)
    }

    private fun addSection(title: String, details: String) {
        val card = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(16, 12, 16, 12)
            setBackgroundColor(panel)
        }
        val heading = TextView(this).apply {
            text = title
            textSize = 18f
            setTextColor(accent)
            setTypeface(null, android.graphics.Typeface.BOLD)
        }
        val body = TextView(this).apply {
            text = details
            textSize = 14f
            setTextColor(white)
            setPadding(0, 8, 0, 2)
        }
        card.addView(heading)
        card.addView(body)
        val params = matchWidth()
        params.bottomMargin = 12
        page.addView(card, params)
    }

    private fun showCoachAnswer(question: String) {
        val q = question.lowercase(Locale.ROOT)
        val result = when {
            q.contains("zone") || q.contains("ज़ोन") || q.contains("जोन") ->
                "ज़ोन को बार-बार देखें, पहले से सुरक्षित रास्ता चुनें और आखिरी समय में भागने से बचें।"
            q.contains("aim") || q.contains("निशाना") ->
                "Training mode में छोटे अभ्यास करें। स्थिरता, सही timing और crosshair placement पर ध्यान दें।"
            q.contains("team") || q.contains("टीम") || q.contains("साथी") ->
                "टीम से संपर्क बनाए रखें, साथ में मूव करें और साथी की स्थिति की जानकारी साझा करें।"
            q.contains("sensitivity") || q.contains("सेंसिटिविटी") ->
                "एक बार में एक setting बदलें और Training mode में जाँचें। आरामदायक नियंत्रण को प्राथमिकता दें।"
            q.contains("weapon") || q.contains("हथियार") ->
                "हथियार की दूरी, recoil और reload timing समझें। अपने खेल के अनुसार loadout चुनें।"
            q.isBlank() -> "पहले अपना सवाल लिखें।"
            else -> "अच्छी रणनीति के लिए कवर, ज़ोन, टीमवर्क और अभ्यास पर ध्यान दें। आप zone, aim, team या sensitivity के बारे में पूछ सकते हैं।"
        }
        answer.text = result
        speak(result)
    }

    private fun speak(message: String) {
        if (ttsReady) {
            tts?.speak(message, TextToSpeech.QUEUE_FLUSH, null, "coach_message")
        } else {
            answer.text = "Voice तैयार हो रही है। कृपया थोड़ी देर बाद फिर दबाएँ।"
        }
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            val result = tts?.setLanguage(Locale("hi", "IN"))
            ttsReady = result != TextToSpeech.LANG_MISSING_DATA &&
                result != TextToSpeech.LANG_NOT_SUPPORTED
        }
    }

    @Deprecated("Deprecated in Android")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == pickImageCode && resultCode == RESULT_OK) {
            val uri: Uri? = data?.data
            if (uri != null) screenshotPreview.setImageURI(uri)
        }
    }

    override fun onDestroy() {
        tts?.stop()
        tts?.shutdown()
        super.onDestroy()
    }
}
 समीक्षा करें।")
        }
        addButton("आवाज़ बंद करें") { tts?.stop() }

        addGap(18)
        addText("नोट: यह ऑफलाइन गाइड है। इसमें लाइव गेम डेटा, ऑनलाइन AI सर्वर या ऑटोमैटिक मैच पहचान शामिल नहीं है।", 12f, Color.LTGRAY, false, Gravity.CENTER)
    }

    private fun matchWidth(): LinearLayout.LayoutParams =
        LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT)

    private fun addGap(height: Int) {
        val spacer = TextView(this)
        page.addView(spacer, LinearLayout.LayoutParams(1, height))
    }

    private fun addText(
        value: String,
        size: Float,
        color: Int,
        bold: Boolean = false,
        gravity: Int = Gravity.START
    ): TextView {
        val view = TextView(this).apply {
            text = value
            textSize = size
            setTextColor(color)
            this.gravity = gravity
            if (bold) setTypeface(null, android.graphics.Typeface.BOLD)
            setPadding(2, 7, 2, 7)
        }
        page.addView(view, matchWidth())
        return view
    }

    private fun addButton(label: String, action: () -> Unit) {
        val button = Button(this).apply {
            text = label
            setOnClickListener { action() }
        }
        val params = matchWidth()
        params.topMargin = 6
        params.bottomMargin = 6
        page.addView(button, params)
    }

    private fun addSection(title: String, details: String) {
        val card = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(16, 12, 16, 12)
            setBackgroundColor(panel)
        }
        val heading = TextView(this).apply {
            text = title
            textSize = 18f
            setTextColor(accent)
            setTypeface(null, android.graphics.Typeface.BOLD)
        }
        val body = TextView(this).apply {
            text = details
            textSize = 14f
            setTextColor(white)
            setPadding(0, 8, 0, 2)
        }
        card.addView(heading)
        card.addView(body)
        val params = matchWidth()
        params.bottomMargin = 12
        page.addView(card, params)
    }

    private fun showCoachAnswer(question: String) {
        val q = question.lowercase(Locale.ROOT)
        val result = when {
            q.contains("zone") || q.contains("ज़ोन") || q.contains("जोन") ->
                "ज़ोन को बार-बार देखें, पहले से सुरक्षित रास्ता चुनें और आखिरी समय में भागने से बचें।"
            q.contains("aim") || q.contains("निशाना") ->
                "Training mode में छोटे अभ्यास करें। स्थिरता, सही timing और crosshair placement पर ध्यान दें।"
            q.contains("team") || q.contains("टीम") || q.contains("साथी") ->
                "टीम से संपर्क बनाए रखें, साथ में मूव करें और साथी की स्थिति की जानकारी साझा करें।"
            q.contains("sensitivity") || q.contains("सेंसिटिविटी") ->
                "एक बार में एक setting बदलें और Training mode में जाँचें। आरामदायक नियंत्रण को प्राथमिकता दें।"
            q.contains("weapon") || q.contains("हथियार") ->
                "हथियार की दूरी, recoil और reload timing समझें। अपने खेल के अनुसार loadout चुनें।"
            q.isBlank() -> "पहले अपना सवाल लिखें।"
            else -> "अच्छी रणनीति के लिए कवर, ज़ोन, टीमवर्क और अभ्यास पर ध्यान दें। आप zone, aim, team या sensitivity के बारे में पूछ सकते हैं।"
        }
        answer.text = result
        speak(result)
    }

    private fun speak(message: String) {
        if (ttsReady) {
            tts?.speak(message, TextToSpeech.QUEUE_FLUSH, null, "coach_message")
        } else {
            answer.text = "Voice तैयार हो रही है। कृपया थोड़ी देर बाद फिर दबाएँ।"
        }
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            val result = tts?.setLanguage(Locale("hi", "IN"))
            ttsReady = result != TextToSpeech.LANG_MISSING_DATA &&
                result != TextToSpeech.LANG_NOT_SUPPORTED
        }
    }

    @Deprecated("Deprecated in Android")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == pickImageCode && resultCode == RESULT_OK) {
            val uri: Uri? = data?.data
            if (uri != null) screenshotPreview.setImageURI(uri)
        }
    }

    override fun onDestroy() {
        tts?.stop()
        tts?.shutdown()
        super.onDestroy()
    }
}
 और न ही aim या controls में बदलाव करता है।", 13f, Color.LTGRAY, false, Gravity.CENTER)
        addGap(18)

        addSection("🎯 Survival & Defence", "• खुले मैदान में देर तक न रुकें।\n• कवर से कवर तक सुरक्षित तरीके से जाएँ।\n• लड़ाई शुरू करने से पहले आसपास की स्थिति देखें।\n• जरूरत न हो तो अनावश्यक मुकाबले से बचें।")
        addSection("🌀 Safe Zone Strategy", "• मैप पर ज़ोन की स्थिति समय-समय पर देखें।\n• ज़ोन के किनारे पर फँसने से बचने के लिए पहले से योजना बनाएँ।\n• सुरक्षित रास्ता चुनें और टीम से दूरी न बढ़ाएँ।")
        addSection("🤝 Teamwork Coach", "• टीम के साथ संवाद बनाए रखें।\n• साथी की लोकेशन और ज़रूरत समझें।\n• अकेले आगे बढ़ने के बजाय साथ में मूव करें।\n• संसाधन और जानकारी टीम के साथ साझा करें।")
        addSection("🎯 Aim Practice", "• ट्रेनिंग मोड में नियमित अभ्यास करें।\n• निशाने पर स्थिरता और सही timing पर ध्यान दें।\n• छोटी practice sessions रखें और अपनी प्रगति नोट करें।")
        addSection("⚙️ Sensitivity Guide", "• एक बार में केवल एक setting बदलें।\n• Training mode में आराम से जाँचें।\n• जो setting आपके नियंत्रण में मदद करे, उसे रखें।\n• किसी दूसरे खिलाड़ी की setting हर डिवाइस पर समान काम नहीं करती।")
        addSection("🔫 Weapon Basics", "• हथियार की दूरी और उपयोग समझें।\n• अपने खेलने के तरीके के अनुसार loadout चुनें।\n• recoil और reload timing का अभ्यास करें।")
        addSection("📋 Match Review Checklist", "मैच के बाद खुद से पूछें:\n1. क्या मैंने ज़ोन समय पर देखा?\n2. क्या मैं कवर में रहा?\n3. क्या टीम से संपर्क बना रहा?\n4. किस गलती को अगली बार सुधारूँगा?")
        addSection("📅 Daily Practice Plan", "• 5 मिनट: movement warm-up\n• 10 मिनट: aim practice\n• 5 मिनट: recoil और weapon practice\n• 5 मिनट: पिछले मैच की गलतियों की समीक्षा")

        addGap(12)
        addText("AI Coach से सवाल पूछें", 20f, accent, true)
        coachInput = EditText(this).apply {
            hint = "जैसे: ज़ोन, aim, टीम या sensitivity"
            setHintTextColor(Color.LTGRAY)
            setTextColor(white)
            textSize = 15f
            setPadding(14, 12, 14, 12)
            setBackgroundColor(panel)
        }
        page.addView(coachInput, matchWidth())
        addButton("जवाब देखें") { showCoachAnswer(coachInput.text.toString()) }
        answer = addText("आपका जवाब यहाँ दिखाई देगा।", 15f, white, false)

        addGap(14)
        addText("मैच स्क्रीनशॉट चुनें", 20f, accent, true)
        addText("स्क्रीनशॉट देखकर नीचे दी गई checklist से खुद समीक्षा करें। यह संस्करण तस्वीर का अपने-आप AI विश्लेषण नहीं करता।", 13f, Color.LTGRAY, false)
        addButton("फोन से स्क्रीनशॉट चुनें") {
            val intent = Intent(Intent.ACTION_OPEN_DOCUMENT).apply {
                addCategory(Intent.CATEGORY_OPENABLE)
                type = "image/*"
            }
            startActivityForResult(intent, pickImageCode)
        }
        screenshotPreview = ImageView(this).apply {
            adjustViewBounds = true
            scaleType = ImageView.ScaleType.FIT_CENTER
            setBackgroundColor(panel)
        }
        page.addView(screenshotPreview, LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, 520
        ))
        addButton("स्क्रीनशॉट हटाएँ") { screenshotPreview.setImageDrawable(null) }

        addGap(14)
        addText("Voice Coach", 20f, accent, true)
        addButton("हिंदी में सलाह सुनें") {
            speak("सुरक्षित कवर चुनें, ज़ोन पर ध्यान दें, टीम के साथ रहें और हर मैच के बाद अपनी गलतियों की समीक्षा करें।")
        }
        addButton("आवाज़ बंद करें") { tts?.stop() }

        addGap(18)
        addText("नोट: यह ऑफलाइन गाइड है। इसमें लाइव गेम डेटा, ऑनलाइन AI सर्वर या ऑटोमैटिक मैच पहचान शामिल नहीं है।", 12f, Color.LTGRAY, false, Gravity.CENTER)
    }

    private fun matchWidth(): LinearLayout.LayoutParams =
        LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT)

    private fun addGap(height: Int) {
        val spacer = TextView(this)
        page.addView(spacer, LinearLayout.LayoutParams(1, height))
    }

    private fun addText(
        value: String,
        size: Float,
        color: Int,
        bold: Boolean = false,
        gravity: Int = Gravity.START
    ): TextView {
        val view = TextView(this).apply {
            text = value
            textSize = size
            setTextColor(color)
            this.gravity = gravity
            if (bold) setTypeface(null, android.graphics.Typeface.BOLD)
            setPadding(2, 7, 2, 7)
        }
        page.addView(view, matchWidth())
        return view
    }

    private fun addButton(label: String, action: () -> Unit) {
        val button = Button(this).apply {
            text = label
            setOnClickListener { action() }
        }
        val params = matchWidth()
        params.topMargin = 6
        params.bottomMargin = 6
        page.addView(button, params)
    }

    private fun addSection(title: String, details: String) {
        val card = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(16, 12, 16, 12)
            setBackgroundColor(panel)
        }
        val heading = TextView(this).apply {
            text = title
            textSize = 18f
            setTextColor(accent)
            setTypeface(null, android.graphics.Typeface.BOLD)
        }
        val body = TextView(this).apply {
            text = details
            textSize = 14f
            setTextColor(white)
            setPadding(0, 8, 0, 2)
        }
        card.addView(heading)
        card.addView(body)
        val params = matchWidth()
        params.bottomMargin = 12
        page.addView(card, params)
    }

    private fun showCoachAnswer(question: String) {
        val q = question.lowercase(Locale.ROOT)
        val result = when {
            q.contains("zone") || q.contains("ज़ोन") || q.contains("जोन") ->
                "ज़ोन को बार-बार देखें, पहले से सुरक्षित रास्ता चुनें और आखिरी समय में भागने से बचें।"
            q.contains("aim") || q.contains("निशाना") ->
                "Training mode में छोटे अभ्यास करें। स्थिरता, सही timing और crosshair placement पर ध्यान दें।"
            q.contains("team") || q.contains("टीम") || q.contains("साथी") ->
                "टीम से संपर्क बनाए रखें, साथ में मूव करें और साथी की स्थिति की जानकारी साझा करें।"
            q.contains("sensitivity") || q.contains("सेंसिटिविटी") ->
                "एक बार में एक setting बदलें और Training mode में जाँचें। आरामदायक नियंत्रण को प्राथमिकता दें।"
            q.contains("weapon") || q.contains("हथियार") ->
                "हथियार की दूरी, recoil और reload timing समझें। अपने खेल के अनुसार loadout चुनें।"
            q.isBlank() -> "पहले अपना सवाल लिखें।"
            else -> "अच्छी रणनीति के लिए कवर, ज़ोन, टीमवर्क और अभ्यास पर ध्यान दें। आप zone, aim, team या sensitivity के बारे में पूछ सकते हैं।"
        }
        answer.text = result
        speak(result)
    }

    private fun speak(message: String) {
        if (ttsReady) {
            tts?.speak(message, TextToSpeech.QUEUE_FLUSH, null, "coach_message")
        } else {
            answer.text = "Voice तैयार हो रही है। कृपया थोड़ी देर बाद फिर दबाएँ।"
        }
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            val result = tts?.setLanguage(Locale("hi", "IN"))
            ttsReady = result != TextToSpeech.LANG_MISSING_DATA &&
                result != TextToSpeech.LANG_NOT_SUPPORTED
        }
    }

    @Deprecated("Deprecated in Android")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == pickImageCode && resultCode == RESULT_OK) {
            val uri: Uri? = data?.data
            if (uri != null) screenshotPreview.setImageURI(uri)
        }
    }

    override fun onDestroy() {
        tts?.stop()
        tts?.shutdown()
        super.onDestroy()
    }
}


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
