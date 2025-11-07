// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    // Plugin Android
    alias(libs.plugins.android.application) apply false

    // Plugin Kotlin Android (versión que estás usando)
    id("org.jetbrains.kotlin.android") version "2.2.20" apply false

    // Plugin para Compose (nuevo sistema de compilador Compose multiplataforma)
    alias(libs.plugins.kotlin.compose.compiler) apply false

    // Plugin de servicios de Google (Firebase)
    id("com.google.gms.google-services") version "4.4.4" apply false
}

tasks.register("clean", Delete::class) {
    delete(rootProject.buildDir)
}
///