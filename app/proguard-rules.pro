# Yakshagana-Loka ProGuard Rules

# Keep data model classes (used with potential serialization)
-keep class com.example.yakshaganaloka.data.model.** { *; }

# Compose
-dontwarn androidx.compose.**

# Coil
-dontwarn coil.**

# ExoPlayer / Media3
-keep class androidx.media3.** { *; }
-dontwarn androidx.media3.**

# Keep Kotlin metadata
-keepattributes *Annotation*
-keepattributes Signature
-keepattributes InnerClasses
