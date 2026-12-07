# OpenTV ProGuard / R8 Rules (Pure Native Compose + Media3 ExoPlayer)
-dontwarn androidx.media3.**
-keep class androidx.media3.** { *; }
-keep class com.opentv.app.model.** { *; }
-keep class go.** { *; }
-keep class dev.openhongguo.core.** { *; }
