# Keep Media3 ExoPlayer HLS classes
-keep class androidx.media3.** { *; }
-dontwarn androidx.media3.**

# CRITICAL: Preserve @JavascriptInterface methods for OpenTvNative bridge in R8 release builds
-keepattributes JavascriptInterface
-keepclassmembers class * {
    @android.webkit.JavascriptInterface <methods>;
}
-keep class com.opentv.app.MainActivity$OpenTvNativeBridge { *; }
