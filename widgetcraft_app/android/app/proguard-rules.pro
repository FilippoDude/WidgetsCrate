# Keep JNA classes
-keep class com.sun.jna.** { *; }
-dontwarn com.sun.jna.**

# Keep BouncyCastle classes
-keep class org.bouncycastle.** { *; }
-dontwarn org.bouncycastle.**

# Keep Conscrypt classes
-keep class org.conscrypt.** { *; }
-dontwarn org.conscrypt.**

# Keep OpenJSSE classes
-keep class org.openjsse.** { *; }
-dontwarn org.openjsse.**

# Keep DNSJava and other internal APIs
-keep class org.xbill.** { *; }
-dontwarn org.xbill.**

# Keep sun.net DNS classes (used internally)
-keep class sun.net.spi.nameservice.** { *; }
-dontwarn sun.net.spi.nameservice.**

# Keep Javax naming
-keep class javax.naming.** { *; }
-dontwarn javax.naming.**

# Optional: Keep everything (if you're still debugging)
# -keep class * { *; }
