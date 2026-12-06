// Declare the Kotlin plugins once at the root so subprojects don't each load the
// Kotlin Gradle plugin (Kotlin 2.5 rejects that).
plugins {
    alias(libs.plugins.kotlin.jvm) apply false
    alias(libs.plugins.kotlin.spring) apply false
    alias(libs.plugins.kotlin.jpa) apply false
}

allprojects {
    group = "com.messeb.ridesaga"
    version = "0.0.1-SNAPSHOT"
}
