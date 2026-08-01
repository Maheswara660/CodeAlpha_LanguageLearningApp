# ProGuard rules for Lingora Android App

# Keep Room Database Java Entities & DAOs
-keep class com.maheswara660.lingora.data.local.entity.** { *; }
-keep class com.maheswara660.lingora.data.local.dao.** { *; }
-keep class com.maheswara660.lingora.data.local.LingoraDatabase { *; }
-keepclassmembers class * extends androidx.room.RoomDatabase {
    <init>();
}

# Keep androidx.room generated code
-keep class * extends androidx.room.RoomDatabase
-dontwarn androidx.room.paging.**

# Keep Jetpack Compose & ViewModel
-keep class com.maheswara660.lingora.ui.** { *; }
-keep class com.maheswara660.lingora.ui.viewmodel.** { *; }

# Keep TextToSpeech & Utility classes
-keep class com.maheswara660.lingora.util.** { *; }
-keep class android.speech.tts.** { *; }

# Kotlin Coroutines & Flow
-keepclassmembers class kotlinx.coroutines.** { *; }
-dontwarn kotlinx.coroutines.**

# Material Design 3 & AndroidX
-keep class androidx.material3.** { *; }
-dontwarn androidx.material3.**
