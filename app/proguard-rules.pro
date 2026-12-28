# Keep all game model enums and data classes used with valueOf() / JSON persistence
-keep class com.mathmonsterrpg.app.model.** { *; }
-keepclassmembers enum * {
    public static **[] values();
    public static ** valueOf(java.lang.String);
}

# Preserve line numbers in stack traces for Play Console crash reports
-keepattributes SourceFile,LineNumberTable
