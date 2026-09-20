# Modern ProGuard rules — пустышка без обфускации
-keep class video.karandasha.** { *; }
-dontwarn **
# Для Material / AndroidX
-keep class com.google.android.material.** { *; }
-keep class androidx.** { *; }
