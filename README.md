JARVIS AI Assistant — Android project skeleton
----------------------------------------------
IMPORTANT NOTES:
1) This is a minimal, working skeleton of the Android project. It contains placeholder implementations
   for wake-word, speech recognition and ChatGPT integration. For production you must:
   - Integrate a proper wake-word engine (e.g. Picovoice Porcupine, Vosk, or other)
   - Host your OpenAI key on a backend and call it from the app (do NOT embed the key in the APK)
   - Use a licensed TTS voice if you require a JARVIS-like commercial voice
   - Review and remove any Marvel/Disney intellectual property if you plan to publish

2) To build:
   - Transfer this folder to a PC with Android Studio
   - Open the project via File -> Open... -> select the root folder
   - Sync Gradle, connect SDK, and Build -> Generate Signed Bundle / APK

3) If you want, I can:
   - Add a basic NodeJS backend (Express) as a proxy to OpenAI
   - Replace placeholders with more complete code (wake-word integration instructions)
   - Provide additional UI assets (Lottie animations) and sample styles

Files included:
- app/src/main/... : Kotlin sources, manifest, resources
- build.gradle, settings.gradle

Legal & voice note:
- "JARVIS" and the Iron Man voice are trademarked / copyrighted. Use only for personal experiments.
- For a commercial product, choose a different name and use licensed voice models.

Done by ChatGPT — now package ready to open in Android Studio.
