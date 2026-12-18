// AGP 9 has built-in Kotlin (default KGP 2.2.10). Declaring a newer KGP here
// upgrades the Kotlin compiler used by the build.
buildscript {
    repositories {
        google()
        mavenCentral()
    }
    dependencies {
        classpath("org.jetbrains.kotlin:kotlin-gradle-plugin:2.5.0")
    }
}

plugins {
    id("com.android.application") version "9.5.3" apply false
}
