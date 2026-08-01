# Lingora - Cyber Language Learning App 🚀

[![Kotlin](https://img.shields.io/badge/Kotlin-v2.2.10-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white)](https://kotlinlang.org/)
[![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-v2026.02.01-4285F4?style=for-the-badge&logo=android&logoColor=white)](https://developer.android.com/jetpack/compose)
[![Room DB](https://img.shields.io/badge/Room%20DB-v2.6.1%20(Java)-4CAF50?style=for-the-badge&logo=sqlite&logoColor=white)](https://developer.android.com/training/data-storage/room)
[![Android AGP](https://img.shields.io/badge/AGP-v9.3.1-3DDC84?style=for-the-badge&logo=android&logoColor=white)](https://developer.android.com)
[![Target SDK](https://img.shields.io/badge/Target%20SDK-API%2037-00F3FF?style=for-the-badge&logo=android&logoColor=black)](https://developer.android.com)

**Lingora** is an interactive, high-tech Language Learning Android application built for the **CodeAlpha Android Development Internship**. It combines daily flashcards, category-based learning, auto-generated quizzes, local Room SQLite persistence (with Java data layer), TextToSpeech pronunciation playback, and progress streak tracking under a modern Dark Tech neon aesthetic.

---

## 📱 App Screenshots

| Dashboard Overview | Daily Lessons & Flashcards | Dynamic Knowledge Quiz |
| :---: | :---: | :---: |
| <img src="assets/homescreen.png" width="280"/> | <img src="assets/lessons.png" width="280"/> | <img src="assets/quiz.png" width="280"/> |

| Quiz Results & XP | Custom Words Management | App Settings & System |
| :---: | :---: | :---: |
| <img src="assets/quiz_result.png" width="280"/> | <img src="assets/custom_words.png" width="280"/> | <img src="assets/settings.png" width="280"/> |

---

## 🌟 Key Features

### 1. 📚 Learning Modules
- **Interactive Flashcards**: 3D flip card animations showing target word, phonetic guide, native translation, and example usage.
- **Categorized Lessons**: Vocabulary, Grammar, and Conversational Phrases.
- **Auto-Generated Quizzes**: Multiple-choice quizzes generated dynamically from stored vocabulary with instant visual feedback and score calculation.

### 2. 🎨 Dark Tech UI & Aesthetic
- **Edge-to-Edge Design**: Cyber space background (`#0A0E17`) with glassmorphism dark slate cards.
- **Glow Accents**: Vibrant Neon Cyan (`#00F3FF`), Electric Purple (`#B026FF`), and Neon Emerald (`#00FF9D`).
- **Modern Typography & Shapes**: Sharp corners and monospace data indicators.

### 3. 💾 Data Management (Java Room DB)
- **Local Persistence**: Built using Java Room Entities (`WordEntity.java`, `UserProgressEntity.java`) and DAOs (`WordDao.java`, `UserProgressDao.java`).
- **CRUD Operations**: Full custom word dictionary management — create custom entries, edit translations, filter, and delete entries.
- **Pre-populated Content**: Pre-loaded with Spanish & French vocabulary, essential phrases, and core grammar notes.

### 4. 🔊 TextToSpeech & Behaviors
- **TTS Pronunciation Engine**: Instant audio playback using Android `TextToSpeech` API for target languages (Spanish, French, English, etc.).
- **Dynamic Progress Updates**: Mastered words increase XP points (+20 XP) and update streak counters instantly.
- **Robust Error Handling**: Input validation with Toast notifications for empty fields.

---

## 🛠️ Tech Stack & Architecture

- **Language**: Kotlin v2.2.10 (UI & Application logic) + Java 11 (Room Data Layer)
- **UI Framework**: Jetpack Compose (Compose BOM v2026.02.01, Material Design 3)
- **Database**: Room v2.6.1 (Java Entities, DAOs, Pre-populated Database Callback)
- **Build Tooling**: Android Gradle Plugin v9.3.1 (Min SDK 24, Target SDK 37)
- **Architecture**: MVVM (Model-View-ViewModel) + StateFlow & LiveData
- **Audio Engine**: Android `TextToSpeech` API
- **Navigation**: Jetpack Navigation Compose v2.8.5

---

## 📂 Project Structure

```
Lingora/
├── app/
│   ├── proguard-rules.pro                     # ProGuard rules for Room, Compose & TTS
│   ├── src/main/java/com/maheswara660/lingora/
│   │   ├── data/
│   │   │   ├── local/
│   │   │   │   ├── entity/
│   │   │   │   │   ├── WordEntity.java        # Room Java Entity for vocabulary
│   │   │   │   │   └── UserProgressEntity.java# Room Java Entity for user stats
│   │   │   │   ├── dao/
│   │   │   │   │   ├── WordDao.java           # Room Java DAO for words
│   │   │   │   │   └── UserProgressDao.java   # Room Java DAO for progress
│   │   │   │   └── LingoraDatabase.java       # Java Room Database & Callback
│   │   │   └── repository/
│   │   │       └── LingoraRepository.kt       # Repository pattern
│   │   ├── ui/
│   │   │   ├── components/
│   │   │   │   └── Components.kt              # Reusable Neon Cards, Buttons & Flashcards
│   │   │   ├── screens/
│   │   │   │   ├── DashboardScreen.kt         # Stats overview & categories
│   │   │   │   ├── LessonScreen.kt            # Flashcards & audio playback
│   │   │   │   ├── QuizScreen.kt              # Auto-generated multiple choice quiz
│   │   │   │   ├── CustomWordsScreen.kt       # CRUD custom dictionary management
│   │   │   │   └── SettingsScreen.kt          # App settings & reset progress
│   │   │   ├── theme/
│   │   │   │   ├── Color.kt                   # Neon Cyan & Electric Purple palette
│   │   │   │   └── Theme.kt                   # Dark tech Compose theme
│   │   │   └── viewmodel/
│   │   │       └── LingoraViewModel.kt        # MVVM ViewModel & Quiz engine
│   │   ├── util/
│   │   │   └── TtsManager.kt                  # TextToSpeech helper
│   │   └── MainActivity.kt                    # Edge-to-edge Compose host & Navigation
```

---

## 🚀 Building & Running

1. Clone the repository:
   ```bash
   git clone https://github.com/Maheswara660/CodeAlpha_LanguageLearningApp.git
   cd CodeAlpha_LanguageLearningApp
   ```
2. Open in **Android Studio (Ladybug / Jellyfish or newer)**.
3. Build & Run on an Android Emulator or physical device (Min SDK 24 / Android 7.0+).
4. Or build the debug APK via terminal:
   ```bash
   ./gradlew assembleDebug
   ```
   The APK will be generated at:
   `app/build/outputs/apk/debug/app-debug.apk`

---

## 📜 License

This project is created for educational and internship portfolio demonstration.