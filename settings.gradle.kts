pluginManagement {
    repositories {
        gradlePluginPortal()
        google()
        mavenCentral()
    }
    plugins {
        id("com.android.application") version "7.2.2"
        id("org.jetbrains.kotlin.android") version "1.8.0"
        id("com.google.gms.google-services") version "4.3.10"
    }
}

include(":app")
