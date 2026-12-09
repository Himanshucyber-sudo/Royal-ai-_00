# ROYAL AI — Project Requirements

## Product goal
Build ROYAL AI as a personal Android voice assistant for the user's iQOO Z7s (Android 15 target). The assistant should understand Hindi, Hinglish, and English; support both offline and online AI; and provide voice-first help with phone tasks, routines, and emotionally supportive conversation.

## Confirmed user preferences
- Languages: Hindi + Hinglish + English.
- Preferred spoken assistant voice: the user's own recorded voice, where technically supported.
- AI operation: Offline + Online, with a clear offline fallback and online capability when internet is available.
- Wake phrases: "Hello Himanshu", "Hey Himanshu", and "Hay Himanshu".
- Future scope: include all useful future features from the master command plan.
- Device target: iQOO Z7s, Android 15.
- Security: the user will unlock the phone themselves. Preserve Android PIN/password/fingerprint/face authentication. Never bypass or weaken device authentication.

## Core assistant capabilities

### 1. Wake phrase and voice interaction
- Always-on / background wake phrase detection for all three confirmed phrases.
- Start listening after a recognized wake phrase and provide a spoken response.
- Support Hindi, Hinglish, and English commands.
- User-recorded voice support for spoken replies if a suitable on-device or online voice/TTS engine is available.
- Treat wake-word detection, speaker/voice recognition, and voice cloning/TTS as separate capabilities.
- Provide a visible microphone/listening indicator, a user-controlled listening switch, and clear privacy controls.
- Recover background listening after reboot only where Android permissions and device policies permit.
- Be transparent about battery use, microphone foreground-service requirements, Android background limits, and model size.

### 2. Apps and navigation
Support launching installed apps by app label/package lookup, including:
- WhatsApp, Instagram, Facebook, YouTube
- Gallery, Album, Camera, Files/File Manager
- Phone, Contacts, Messages
- Chrome/browser, Maps, Gmail, Play Store
- Settings, Calculator, Clock, Calendar, Music
- Other installed apps discovered safely from the device

Example commands: "WhatsApp kholo", "Instagram kholo", "Gallery kholo", "YouTube par [topic] search karo".

### 3. Calls, contacts, and communication
- Search contacts by name.
- Initiate a call to a selected contact, subject to runtime permission and confirmation where appropriate.
- Answer/reject/end calls only through supported Android roles/APIs and user-granted permissions.
- Speakerphone control only where Android permits it for the app's role/state.
- Open call history and contact details.
- Create a contact only after user confirmation.
- Draft messages and open the relevant app; sending or publishing requires user confirmation.
- Never silently access private messages or place calls without user intent.

### 4. Time, date, device information, and settings
- Current time, date, day, and calendar information.
- Battery status and battery-saver settings.
- Volume and brightness controls where supported.
- Flashlight toggle.
- Open Wi-Fi, Bluetooth, network, Do Not Disturb, app-permission, and other settings screens.
- Screen wake/screen-off/lock actions only through supported Android APIs and permissions.
- Never bypass lock screen or unlock authentication.

### 5. Routine, habits, alarms, and reminders
- User-configured daily schedule.
- Study, exercise, hydration, sleep, and other habit reminders.
- Alarms, timers, calendar events, and reminders.
- Daily habit check-ins and progress summaries.
- Ask before creating, changing, or deleting important reminders.

### 6. Emotional conversation modes
- Sad, Love, Happy, Angry, Lonely, Calm, and motivational conversation modes.
- Empathetic Hindi/Hinglish/English conversation.
- Jokes, quotes, encouragement, and supportive listening.
- Do not pretend to be a human or claim feelings; respond warmly and honestly.

### 7. Media and entertainment
- Open camera and gallery.
- Search/play/pause/skip media through supported apps and intents.
- Find photos/videos by user-directed gallery search where Android permissions allow.
- Capture photos/videos only after explicit user action.

### 8. AI intelligence
- Offline language model for basic conversation, commands, and help when no internet is available.
- Online AI mode when internet is available, with clear network/data awareness.
- Route simple deterministic commands locally before sending general questions to an AI model.
- Translation, explanations, maths, study help, coding help, notes, and general knowledge.
- User-approved preferences/memory with privacy controls.
- Unknown-command feedback and a path to add/test new commands.

## Security and privacy requirements
- Do not bypass PIN, password, fingerprint, or face unlock.
- On the lock screen, perform only Android-permitted actions; require unlock for protected apps/data/actions.
- Request only necessary Android permissions at the time they are needed.
- Never secretly record, upload, or store microphone audio.
- Provide an obvious listening status and a way to disable listening.
- Keep private data on-device by default where feasible; explain when online services transmit data.
- Require confirmation for calls, messages, purchases, deleting data, and other consequential actions.

## Engineering and compatibility requirements
- Android/Kotlin project with GitHub Actions APK build.
- Target the user's iQOO Z7s and Android 15, while keeping compatibility where practical.
- Keep the app stable, lightweight, and battery-aware.
- Use foreground microphone service and appropriate Android service/notification permissions for background wake-word detection.
- Verify Android version/API-level restrictions before implementing lock-screen and call controls.
- Avoid hard-coded package assumptions when app discovery is available.
- Keep offline models optional/downloadable when bundling them would make the APK too large; clearly label model download/storage requirements.

## Delivery and testing rules
- A feature is not complete merely because it is listed or code is committed.
- Mark a feature implemented only after it builds, installs, and is tested on the target phone.
- Test wake phrases individually, in quiet/noisy conditions, while unlocked and locked, and after reboot.
- Test battery use and background reliability on the iQOO device.
- Test each app, call, contact, reminder, and settings command with the required permissions.
- Never claim guaranteed 24-hour listening: Android/OEM battery management may stop background work. Measure and document actual device behavior.

## Current implementation baseline (as inspected on 2026-12-09)
- Existing starter app has a tap-to-listen speech recognition flow using Android RecognizerIntent.
- Current basic commands include name, time, date, help, YouTube, WhatsApp, Camera, and Chrome.
- Existing TextToSpeech uses the Hindi locale.
- Existing GitHub Actions workflow builds a debug APK.
- A full offline/online LLM, continuous wake-word detector, custom voice TTS, app-wide command router, call/contacts control, emotional modes, and routine manager are NOT yet implemented.
- Speech recognition may use the phone's configured recognition service and may require internet.
- Existing code does not provide reliable always-on lock-screen listening.

## Phased implementation roadmap
1. **Foundation and command architecture:** central command router, multilingual phrase normalization, app discovery, time/date/battery/flashlight, help and graceful unknown-command handling.
2. **Voice service:** foreground microphone service, wake phrase detection for all three phrases, notification/privacy switch, reboot recovery where allowed, battery testing.
3. **Apps and phone actions:** installed-app launching, contacts lookup, calling, call state/speaker controls within Android role/permission limits.
4. **Personal assistant:** reminders, alarms, daily routine, habit tracker, emotional conversation modes.
5. **Voice personalization:** collect user-approved voice samples securely and evaluate compatible custom TTS/voice options; keep wake-word recognition separate.
6. **Offline + online AI:** integrate a small on-device model suitable for device RAM/storage, then add online AI routing with explicit network handling.
7. **Hardening and release:** device testing, permission review, battery/privacy checks, APK build and installation verification.

## Status vocabulary
- Planned: documented only; not implemented.
- In progress: code is being added.
- Built: CI build succeeded.
- Installed: APK installed on target device.
- Device-tested: user tested the behavior on the iQOO Z7s and confirmed the result.

At this commit, the new requirements in this document are a plan; they do not mean the listed future features are already present in the APK.
