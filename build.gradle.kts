buildscript {
    repositories {
        google()
        mavenCentral()
    }
}

plugins {
    id("com.android.application") version "8.5.2" apply false
    id("com.android.library") version "8.5.2" apply false

    // Kotlin 2.0
    id("org.jetbrains.kotlin.android") version "2.0.0" apply false

    // ✅ WAJIB UNTUK COMPOSE (INI YANG KURANG)
    id("org.jetbrains.kotlin.plugin.compose") version "2.0.0" apply false
}
