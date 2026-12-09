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
import java.text.SimpleDateFormat
import java.util.Date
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
        findViewById<Button>(R.id.helpButton).setOnClickListener { showHelp() }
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
            listOf("time", "समय", "टाइम", "kitne baje").any { it in command } ->
                reply("Abhi " + SimpleDateFormat("hh:mm a", Locale.getDefault()).format(Date()) + " baje hain.")
            listOf("date", "तारीख", "tarikh", "आज कौन सा दिन").any { it in command } ->
                reply("Aaj " + SimpleDateFormat("dd MMMM yyyy", Locale("hi", "IN")).format(Date()) + " hai.")
            listOf("tumhara naam", "aapka naam", "naam kya", "your name", "who are you", "kaun ho", "कौन हो", "नाम क्या").any { it in command } ->
                reply("Mera naam Royal AI hai. Main aapka voice assistant hoon.")
            listOf("kya kar sakte", "kya kar sakti", "help", "madad", "commands", "क्या कर सकते").any { it in command } -> showHelp()
            listOf("youtube", "यूट्यूब").any { it in command } -> openApp("com.google.android.youtube", "YouTube")
            listOf("whatsapp", "व्हाट्सएप").any { it in command } -> openApp("com.whatsapp", "WhatsApp")
            listOf("camera", "कैमरा").any { it in command } -> {
                try { startActivity(Intent("android.media.action.IMAGE_CAPTURE")) }
                catch (_: Exception) { reply("Camera nahi khul paaya.") }
            }
            listOf("chrome", "browser", "ब्राउज़र").any { it in command } -> openApp("com.android.chrome", "Chrome")
            listOf("hello", "नमस्ते", "namaste", "hi", "हेलो").any { it in command } ->
                reply("Namaste! Main Royal AI hoon. Aap mujhse mera naam, samay, tareekh pooch sakte hain ya YouTube, WhatsApp aur camera kholne ko keh sakte hain.")
            else -> reply("Maaf kijiye, ye command abhi mujhe samajh nahi aayi. Help dabakar supported commands suniye.")
        }
    }

    private fun showHelp() {
        reply("Aap bol sakte hain: Royal, tumhara naam kya hai; abhi kitne baje hain; aaj ki tareekh kya hai; YouTube kholo; WhatsApp kholo; camera kholo; ya Chrome kholo.")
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
