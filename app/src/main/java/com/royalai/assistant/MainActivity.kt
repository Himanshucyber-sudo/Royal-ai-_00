package com.royalai.assistant

import android.Manifest
import android.app.Activity
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.speech.RecognizerIntent
import android.speech.tts.TextToSpeech
import android.widget.Button
import android.widget.TextView
import java.util.Locale

class MainActivity : Activity(), TextToSpeech.OnInitListener {
    private lateinit var status: TextView
    private lateinit var tts: TextToSpeech

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        status = findViewById(R.id.statusText)
        tts = TextToSpeech(this, this)
        findViewById<Button>(R.id.listenButton).setOnClickListener { listen() }
        findViewById<Button>(R.id.helpButton).setOnClickListener {
            reply("Namaste! Main Royal AI hoon. Mic dabakar command boliye.")
        }
        status.text = "Namaste! Main Royal AI hoon."
    }

    override fun onInit(result: Int) {
        if (result == TextToSpeech.SUCCESS) tts.language = Locale("hi", "IN")
    }

    private fun listen() {
        if (checkSelfPermission(Manifest.permission.RECORD_AUDIO) != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(arrayOf(Manifest.permission.RECORD_AUDIO), 10)
            return
        }
        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
            putExtra(RecognizerIntent.EXTRA_LANGUAGE, "hi-IN")
            putExtra(RecognizerIntent.EXTRA_PROMPT, "Royal AI ko command dein")
        }
        try { startActivityForResult(intent, 11) }
        catch (_: Exception) { reply("Speech recognition service available nahi hai.") }
    }

    @Deprecated("Deprecated by Android; kept for broad device compatibility")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == 11 && resultCode == RESULT_OK) {
            val words = data?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)?.firstOrNull().orEmpty()
            status.text = "Aapne kaha: $words"
            handleCommand(words.lowercase(Locale.getDefault()))
        }
    }

    private fun handleCommand(command: String) {
        when {
            "time" in command || "समय" in command -> reply("Abhi " + java.text.SimpleDateFormat("hh:mm a", Locale.getDefault()).format(java.util.Date()) + " baje hain.")
            "date" in command || "तारीख" in command -> reply("Aaj " + java.text.SimpleDateFormat("dd MMMM yyyy", Locale("hi", "IN")).format(java.util.Date()) + " hai.")
            "youtube" in command -> openApp("com.google.android.youtube", "YouTube")
            "whatsapp" in command -> openApp("com.whatsapp", "WhatsApp")
            "camera" in command || "कैमरा" in command -> {
                try { startActivity(Intent("android.media.action.IMAGE_CAPTURE")) }
                catch (_: Exception) { reply("Camera nahi khul paaya.") }
            }
            "hello" in command || "नमस्ते" in command || "hi" in command -> reply("Namaste! Main aapka Royal AI assistant hoon.")
            else -> reply("Ye command abhi mere starter version mein available nahi hai.")
        }
    }

    private fun openApp(packageName: String, label: String) {
        val launch = packageManager.getLaunchIntentForPackage(packageName)
        if (launch != null) startActivity(launch) else reply("$label install nahi hai.")
    }

    private fun reply(message: String) {
        status.text = message
        if (::tts.isInitialized) tts.speak(message, TextToSpeech.QUEUE_FLUSH, null, "royal_reply")
    }

    override fun onDestroy() {
        if (::tts.isInitialized) tts.shutdown()
        super.onDestroy()
    }
}
