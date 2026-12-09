# ROYAL AI

An Android personal voice-assistant project for the user's iQOO Z7s (Android 15 target).

## Confirmed project direction
- Hindi + Hinglish + English
- User-recorded assistant voice, where technically supported
- Offline + Online AI modes
- Wake phrases: "Hello Himanshu", "Hey Himanshu", and "Hay Himanshu"
- App launching, phone/contacts actions, routines, reminders, emotional conversation modes, and future assistant features
- Preserve normal Android PIN/password/fingerprint/face unlock; never bypass device security

See **[PROJECT_REQUIREMENTS.md](PROJECT_REQUIREMENTS.md)** for the full feature list, privacy/security rules, implementation phases, and current implementation status.

## Current starter implementation
- Tap-to-listen speech input using the Android device's configured speech-recognition service
- Hindi text-to-speech foundation
- Basic commands for name, time, date, help, YouTube, WhatsApp, Camera, and Chrome
- GitHub Actions workflow to build a debug APK

## Build the APK
1. Open the **Actions** tab.
2. Select **Build Royal AI APK**.
3. Run the workflow, or push a commit to `main`.
4. Download the `Royal-AI-debug-apk` artifact from a successful run.

## Current limitations
This is still a starter app, not the complete assistant described in the requirements. A full offline/online AI model, continuous wake-word detection, custom recorded-voice TTS, broad phone controls, call/contacts features, emotional modes, and routine manager are not yet implemented. Speech recognition may require internet depending on the speech service installed and configured on the phone.

The app must not unlock the phone or bypass Android security. Use the normal PIN, password, fingerprint, or face unlock. On the lock screen, only Android-permitted functions may run.
